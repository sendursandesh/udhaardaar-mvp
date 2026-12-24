package com.udhaardaar.mvp

import android.app.Activity

/**
 * Single source of truth for V6.2 home-card names, descriptions and destinations.
 * Home cards and route tests consume this registry so labels and destinations cannot drift.
 */
object V62ModuleRegistry {
    data class Route(
        val key: String,
        val number: String,
        val title: String,
        val description: String,
        val accent: Int,
        val activity: Class<out Activity>
    )

    val primaryRoutes = listOf(
        Route("CREDIT", "01", "Credit & Udhaar", "Lend • borrow • trade", ArthSaathiV62Design.BLUE, V62CreditRegistrationActivity::class.java),
        Route("CREDIT_INTELLIGENCE", "02", "Credit Intelligence", "Score • exposure • behaviour", ArthSaathiV62Design.TEAL, V62CreditIntelligenceActivity::class.java),
        Route("REPAYMENT", "03", "Repayment Centre", "Schedule • collect • history", ArthSaathiV62Design.GREEN, V62RepaymentActivity::class.java),
        Route("ASSET_VAULT", "04", "Asset Vault", "Property • bank • lifecycle", ArthSaathiV62Design.TEAL, V62AssetVaultActivity::class.java),
        Route("INSURANCE", "05", "Insurance & Protection", "Policies • verify • alerts", ArthSaathiV62Design.GREEN, V62InsuranceActivity::class.java),
        Route("RENTAL", "06", "Rental / Lease", "Landlord • tenant • dues", ArthSaathiV62Design.GOLD, V62RentalLeaseActivity::class.java),
        Route("TTMM", "07", "TTMM Shared Money", "Group money • settle", ArthSaathiV62Design.BLUE, V62TTMMActivity::class.java),
        Route("MIS", "08", "MIS & Analytics", "Charts • tables • risk", ArthSaathiV62Design.TEAL, V62MISActivity::class.java),
        Route("LEGACY", "09", "Legacy • Legal • AI", "Will • claims • advice", ArthSaathiV62Design.RED, V62LegacyLegalAIActivity::class.java),
        Route("FINANCIAL_CENTRE", "10", "Financial Centre", "Formal • QR • ChargeCheck • funding", ArthSaathiV62Design.GOLD, V62ExtendedModulesActivity::class.java)
    )

    fun route(key: String): Route? = primaryRoutes.firstOrNull { it.key == key }
    fun activity(key: String): Class<out Activity>? = route(key)?.activity
}
