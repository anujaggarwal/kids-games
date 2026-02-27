package com.anuj.callblocker

import android.app.role.RoleManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var statusText: TextView
    private lateinit var activateButton: Button
    private lateinit var roleManager: RoleManager

    private val roleRequestLauncher =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { _ ->
            updateUI()
        }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        statusText = findViewById(R.id.statusText)
        activateButton = findViewById(R.id.activateButton)
        roleManager = getSystemService(RoleManager::class.java)

        activateButton.setOnClickListener {
            requestCallScreeningRole()
        }

        updateUI()
    }

    override fun onResume() {
        super.onResume()
        updateUI()
    }

    private fun updateUI() {
        val isActive = roleManager.isRoleHeld(RoleManager.ROLE_CALL_SCREENING)
        if (isActive) {
            statusText.text = "\u2705 Call Blocker Active"
            activateButton.isEnabled = false
            activateButton.text = "Already Active"
        } else {
            statusText.text = "\u26A0\uFE0F Tap below to activate"
            activateButton.isEnabled = true
            activateButton.text = "Activate Call Blocker"
        }
    }

    private fun requestCallScreeningRole() {
        val intent = roleManager.createRequestRoleIntent(RoleManager.ROLE_CALL_SCREENING)
        roleRequestLauncher.launch(intent)
    }
}
