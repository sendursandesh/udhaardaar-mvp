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
        val screenTitle: String,
        val description: String,
        val accentKey: String,
        val activity: Class<out Activity>
    )

    val primaryRoutes = listOf(
        Route("CREDIT", "01", "Credit & Udhaar", "Register Financial Relationship", "Lend • borrow • trade", "BLUE", V62CreditRegistrationActivity::class.java),
        Route("CREDIT_INTELLIGENCE", "02", "Credit Intelligence", "Credit Intelligence", "Score • exposure • behaviour", "TEAL", V62CreditIntelligenceActivity::class.java),
        Route("REPAYMENT", "03", "Repayment Centre", "Repayment Centre", "Schedule • collect • history", "GREEN", V62RepaymentActivity::class.java),
        Route("ASSET_VAULT", "04", "Asset Vault", "Asset & Liability Vault", "Property • bank • lifecycle", "TEAL", V62AssetVaultActivity::class.java),
        Route("INSURANCE", "05", "Insurance & Protection", "Insurance & Protection", "Policies • verify • alerts", "GREEN", V62InsuranceActivity::class.java),
        Route("RENTAL", "06", "Rental / Lease", "Rental & Lease", "Landlord • tenant • dues", "GOLD", V62RentalLeaseActivity::class.java),
        Route("TTMM", "07", "TTMM Shared Money", "TTMM", "Group money • settle", "BLUE", V62TTMMActivity::class.java),
        Route("MIS", "08", "MIS & Analytics", "MIS & Financial Intelligence", "Charts • tables • risk", "TEAL", V62MISActivity::class.java),
        Route("LEGACY", "09", "Legacy • Legal • AI", "Legacy • Legal • AI", "Will • claims • advice", "RED", V62LegacyLegalAIActivity::class.java),
        Route("FINANCIAL_CENTRE", "10", "Financial Centre", "Financial Centre", "Formal • QR • ChargeCheck • funding", "GOLD", V62ExtendedModulesActivity::class.java)
    )

    fun route(key: String): Route? = primaryRoutes.firstOrNull { it.key == key }
    fun activity(key: String): Class<out Activity>? = route(key)?.activity
}
