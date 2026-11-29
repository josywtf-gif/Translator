package com.josywtf.translator.translation

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

/**
 * User-enabled service used to inspect visible UI text for translation.
 *
 * The service intentionally does not modify the target app, inject code,
 * bypass protections, or transmit accessibility content.
 */
class TranslatorAccessibilityService : AccessibilityService() {
    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        // Translation and overlay rendering are implemented in a later stage.
        // Keep this handler lightweight; never retain full UI trees.
    }

    override fun onInterrupt() = Unit
}
