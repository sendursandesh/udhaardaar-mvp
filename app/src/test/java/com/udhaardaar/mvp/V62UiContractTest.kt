package com.udhaardaar.mvp

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class V62UiContractTest {
    @Test fun primaryModuleLabelsAreCompleteAndUnique() {
        val routes = V62ModuleRegistry.primaryRoutes
        assertEquals("V6.2 must expose exactly ten primary home modules", 10, routes.size)
        assertEquals((1..10).map { it.toString().padStart(2, '0') }, routes.map { it.number })
        assertEquals(routes.size, routes.map { it.key }.toSet().size)
        assertEquals(routes.size, routes.map { it.title }.toSet().size)
        assertEquals(routes.size, routes.map { it.activity }.toSet().size)
        routes.forEach { route ->
            assertTrue("Blank module key: ${route.number}", route.key.isNotBlank())
            assertTrue("Blank module title: ${route.key}", route.title.isNotBlank())
            assertTrue("Blank module description: ${route.key}", route.description.isNotBlank())
            assertTrue("Unknown accent key: ${route.key}", route.accentKey in setOf("BLUE", "TEAL", "GREEN", "GOLD", "RED"))
            assertNotNull("Missing destination: ${route.key}", route.activity)
            assertEquals(route, V62ModuleRegistry.route(route.key))
            assertEquals(route.activity, V62ModuleRegistry.activity(route.key))
        }
    }

    @Test fun unknownModuleKeysDoNotResolveToAnUnrelatedScreen() {
        assertNull(V62ModuleRegistry.route("UNKNOWN_MODULE"))
        assertNull(V62ModuleRegistry.activity("UNKNOWN_MODULE"))
    }

    @Test fun allRequiredVisibleHomeTitlesAreNonBlank() {
        val required = listOf(
            "Credit & Udhaar", "Credit Intelligence", "Repayment Centre",
            "Asset Vault", "Insurance & Protection", "Rental / Lease",
            "TTMM Shared Money", "MIS & Analytics", "Legacy • Legal • AI",
            "Financial Centre"
        )
        assertFalse(required.any { it.isBlank() })
        assertEquals(required, V62ModuleRegistry.primaryRoutes.map { it.title })
    }
}
