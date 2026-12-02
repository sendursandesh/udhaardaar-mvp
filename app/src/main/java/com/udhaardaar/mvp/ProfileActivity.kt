package com.udhaardaar.mvp

import android.app.Activity
import android.content.Intent
import android.graphics.BitmapFactory
import android.graphics.Color
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.os.Bundle
import android.view.Gravity
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

/** Account-owned profile editor. Photo URI is persisted with read permission. */
class ProfileActivity : AppCompatActivity() {
    private val prefs by lazy { getSharedPreferences("udhaardaar_accounts", MODE_PRIVATE) }
    private val d get() = resources.displayMetrics.density
    private fun dp(v: Int) = (v * d).toInt()
    private lateinit var avatar: ImageView
    private lateinit var name: EditText
    private lateinit var mobile: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        mobile = prefs.getString("current_mobile", "") ?: ""
        if (!prefs.getBoolean("logged_in", false) || mobile.isBlank()) {
            startActivity(Intent(this, LoginActivity::class.java)); finish(); return
        }
        render()
    }

    private fun render() {
        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(20), dp(18), dp(20), dp(24))
            setBackgroundColor(ArthSaathiV62Design.BG)
        }
        root.addView(ArthSaathiV62Design.title(this, "My Profile", "Your identity • Your financial records"))
        avatar = ImageView(this).apply {
            scaleType = ImageView.ScaleType.CENTER_CROP
            background = GradientDrawable().apply { shape = GradientDrawable.OVAL; setColor(Color.LTGRAY); setStroke(dp(2), ArthSaathiV62Design.GOLD) }
            clipToOutline = true
            contentDescription = "Profile photograph"
            setOnClickListener { choosePhoto() }
        }
        root.addView(avatar, LinearLayout.LayoutParams(dp(116), dp(116)).apply { topMargin = dp(18) })
        root.addView(ArthSaathiV62Design.button(this, "CHANGE PROFILE PHOTO", ArthSaathiV62Design.TEAL) { choosePhoto() },
            LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(8) })
        name = ArthSaathiV62Design.input(this, "Full name")
        name.setText(prefs.getString("name_$mobile", "") ?: "")
        root.addView(name, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(18) })
        root.addView(ArthSaathiV62Design.text(this, "Registered mobile number: $mobile", 12f, ArthSaathiV62Design.MUTED),
            LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(10) })
        root.addView(ArthSaathiV62Design.button(this, "SAVE PROFILE", ArthSaathiV62Design.GOLD_DEEP) {
            val value = name.text.toString().trim()
            if (value.length < 2) { name.error = "Enter your name"; return@button }
            prefs.edit().putString("name_$mobile", value).apply()
            Toast.makeText(this, "Profile saved", Toast.LENGTH_SHORT).show()
            finish()
        }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(18) })
        root.addView(ArthSaathiV62Design.button(this, "LOG OUT", ArthSaathiV62Design.NAVY) {
            prefs.edit().putBoolean("logged_in", false).remove("current_mobile").apply()
            val i = Intent(this, LoginActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK)
            startActivity(i); finish()
        }, LinearLayout.LayoutParams(-1, -2).apply { topMargin = dp(10) })
        loadPhoto()
        setContentView(ScrollView(this).apply { isFillViewport = true; addView(root) })
    }

    private fun choosePhoto() {
        val i = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
            addCategory(Intent.CATEGORY_OPENABLE); type = "image/*"
            addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION or Intent.FLAG_GRANT_PERSISTABLE_URI_PERMISSION)
        }
        startActivityForResult(i, 62)
    }

    @Deprecated("Legacy result callback retained for minSdk compatibility")
    override fun onActivityResult(requestCode: Int, resultCode: Int, data: Intent?) {
        super.onActivityResult(requestCode, resultCode, data)
        if (requestCode == 62 && resultCode == Activity.RESULT_OK) {
            val uri: Uri = data?.data ?: return
            runCatching { contentResolver.takePersistableUriPermission(uri, Intent.FLAG_GRANT_READ_URI_PERMISSION) }
            prefs.edit().putString("profile_photo_$mobile", uri.toString()).apply()
            loadPhoto()
        }
    }

    private fun loadPhoto() {
        val raw = prefs.getString("profile_photo_$mobile", null)
        if (raw.isNullOrBlank()) {
            avatar.setImageResource(R.drawable.arthsaathi_logo)
            return
        }
        runCatching {
            contentResolver.openInputStream(Uri.parse(raw)).use { stream ->
                avatar.setImageBitmap(BitmapFactory.decodeStream(stream))
            }
        }.onFailure {
            avatar.setImageResource(R.drawable.arthsaathi_logo)
            Toast.makeText(this, "Saved photo is unavailable. Please select it again.", Toast.LENGTH_LONG).show()
        }
    }
}
