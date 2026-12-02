package com.example.androidtogithubsender

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.net.Uri
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.Button
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private lateinit var statusText: TextView
    private lateinit var detailsText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        buildScreen()
    }

    private fun buildScreen() {
        val page = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), dp(14), dp(12), dp(12))
            setBackgroundColor(Color.rgb(245, 246, 248))
        }

        val title = TextView(this).apply {
            text = "Android To GitHub Sender"
            textSize = 21f
            setTextColor(Color.rgb(35, 39, 45))
            gravity = Gravity.CENTER
            setPadding(0, dp(10), 0, dp(16))
        }
        page.addView(title)

        val topBar = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }

        topBar.addView(makeButton("Account Info") { showAccountInfo() }, weightedParams())
        topBar.addView(makeButton("Sign in") { openGitHubSignIn() }, weightedParams())
        topBar.addView(makeButton("Sign up") { openGitHubSignUp() }, weightedParams())
        page.addView(topBar)

        statusText = TextView(this).apply {
            text = "Account status: Not connected"
            textSize = 17f
            setTextColor(Color.rgb(40, 48, 58))
            setPadding(dp(4), dp(28), dp(4), dp(10))
        }
        page.addView(statusText)

        detailsText = TextView(this).apply {
            text = "Connect your GitHub account to get started.\n\nThis first version contains the account entry screen only. It does not yet upload projects or request access to your repositories."
            textSize = 14f
            setTextColor(Color.rgb(85, 91, 100))
            setPadding(dp(4), dp(4), dp(4), dp(12))
        }
        page.addView(detailsText)

        val scroll = ScrollView(this).apply { addView(page) }
        setContentView(scroll)
    }

    private fun makeButton(label: String, action: () -> Unit): Button {
        return Button(this).apply {
            text = label
            textSize = 11f
            isAllCaps = false
            setOnClickListener { action() }
        }
    }

    private fun weightedParams() = LinearLayout.LayoutParams(0, dp(48), 1f).apply {
        marginEnd = dp(3)
    }

    private fun showAccountInfo() {
        statusText.text = "Account status: Not connected"
        detailsText.text = "No GitHub account is connected in this version.\n\nSign in opens GitHub's official sign-in page in your browser. Returning from that page does not by itself authorize this app or provide an API token."
        Toast.makeText(this, "No account is connected yet", Toast.LENGTH_SHORT).show()
    }

    private fun openGitHubSignIn() {
        openWebPage("https://github.com/login")
    }

    private fun openGitHubSignUp() {
        openWebPage("https://github.com/signup")
    }

    private fun openWebPage(address: String) {
        try {
            startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(address)))
        } catch (_: Exception) {
            Toast.makeText(this, "Could not open the browser", Toast.LENGTH_LONG).show()
        }
    }

    private fun dp(value: Int): Int =
        (value * resources.displayMetrics.density).toInt()
}
