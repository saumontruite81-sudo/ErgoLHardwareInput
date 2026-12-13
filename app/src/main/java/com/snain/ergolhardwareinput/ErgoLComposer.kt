package com.snain.ergolhardwareinput

/** Only the active composition marker is retained, never typed text. */
internal class ErgoLComposer {
    private var pending: String? = null

    fun reset() { pending = null }

    fun cancel(): Boolean {
        val wasPending = pending != null
        reset()
        return wasPending
    }

    /** Returns text to commit, or null while awaiting another key. */
    fun accept(value: String, isDead: Boolean): String? {
        val previous = pending
        if (previous != null) {
            val combined = ErgoLDeadKeys.combine(previous, value)
            if (combined != null) {
                if (combined in ErgoLDeadKeys.combinations) {
                    pending = combined
                    return null
                }
                reset()
                return combined
            }
            // Unsupported combination: keep the new printable character.
            // A different dead key starts a fresh composition.
        }
        pending = if (isDead) value else null
        return if (isDead) null else value
    }
}
