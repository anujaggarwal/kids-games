package com.anuj.callblocker

import android.telecom.Call
import android.telecom.CallScreeningService

class KolkataCallBlockerService : CallScreeningService() {

    companion object {
        private val KOLKATA_PREFIXES = listOf("033", "+9133", "9133")
    }

    override fun onScreenCall(callDetails: Call.Details) {
        val handle = callDetails.handle
        val number = handle?.schemeSpecificPart?.replace("[\\s\\-()]".toRegex(), "") ?: ""

        val isKolkata = KOLKATA_PREFIXES.any { prefix -> number.startsWith(prefix) }

        if (isKolkata) {
            val response = CallResponse.Builder()
                .setDisallowCall(true)
                .setRejectCall(true)
                .setSkipCallLog(false)
                .setSkipNotification(true)
                .build()
            respondToCall(callDetails, response)
        } else {
            val response = CallResponse.Builder()
                .setDisallowCall(false)
                .setRejectCall(false)
                .setSkipCallLog(false)
                .setSkipNotification(false)
                .build()
            respondToCall(callDetails, response)
        }
    }
}
