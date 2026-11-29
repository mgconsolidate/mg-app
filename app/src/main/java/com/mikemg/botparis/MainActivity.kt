package com.mikemg.botparis

import android.app.AlertDialog
import android.graphics.Bitmap
import android.net.http.SslError
import android.os.Bundle
import android.view.KeyEvent
import android.webkit.*
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout

/**
 * MIKE MG - Bot Coupons
 * Affiche simplement la page web du bot (Render) dans une WebView plein écran.
 * Remplace BOT_URL par ton adresse .onrender.com avant de compiler.
 */
class MainActivity : ComponentActivity() {

    // >>> Mets ici le lien de ton bot (sans slash final) <<<
    private val BOT_URL = "https://paris-lo40.onrender.com"

    private lateinit var webView: WebView
    private lateinit var swipe: SwipeRefreshLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        webView = findViewById(R.id.webview)
        swipe = findViewById(R.id.swipe)

        webView.settings.javaScriptEnabled = true
        webView.settings.domStorageEnabled = true
        webView.settings.cacheMode = WebSettings.LOAD_DEFAULT

        webView.webViewClient = object : WebViewClient() {
            override fun onPageFinished(view: WebView?, url: String?) {
                swipe.isRefreshing = false
            }

            override fun onReceivedError(
                view: WebView?, request: WebResourceRequest?, error: WebResourceError?
            ) {
                swipe.isRefreshing = false
                Toast.makeText(
                    this@MainActivity,
                    "Connexion impossible. Le bot met jusqu'à une minute à se réveiller, réessaie.",
                    Toast.LENGTH_LONG
                ).show()
            }

            // Le service gratuit dort après 15 minutes : le certificat / lien peut varier,
            // on laisse passer les cas bénins sans bloquer l'appli perso.
            override fun onReceivedSslError(
                view: WebView?, handler: SslErrorHandler?, error: SslError?
            ) {
                handler?.proceed()
            }

            // Mot de passe (HTTP Basic Auth) défini par la variable MOT_DE_PASSE sur Render
            override fun onReceivedHttpAuthRequest(
                view: WebView?, handler: HttpAuthHandler?, host: String?, realm: String?
            ) {
                val champ = EditText(this@MainActivity)
                champ.hint = "Mot de passe"
                champ.transformationMethod = android.text.method.PasswordTransformationMethod.getInstance()
                val conteneur = LinearLayout(this@MainActivity)
                conteneur.setPadding(48, 24, 48, 0)
                conteneur.addView(champ)

                AlertDialog.Builder(this@MainActivity)
                    .setTitle("MIKE MG")
                    .setMessage("Entre le mot de passe du bot")
                    .setView(conteneur)
                    .setCancelable(false)
                    .setPositiveButton("Valider") { _, _ ->
                        handler?.proceed("mike", champ.text.toString())
                    }
                    .setNegativeButton("Annuler") { _, _ -> handler?.cancel() }
                    .show()
            }
        }

        webView.webChromeClient = object : WebChromeClient() {
            override fun onProgressChanged(view: WebView?, newProgress: Int) {
                if (newProgress == 100) swipe.isRefreshing = false
            }
        }

        swipe.setOnRefreshListener { webView.reload() }

        if (savedInstanceState != null) {
            webView.restoreState(savedInstanceState)
        } else {
            webView.loadUrl(BOT_URL)
        }
    }

    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        webView.saveState(outState)
    }

    // Bouton retour : revient dans l'historique de la page avant de quitter l'appli
    override fun onKeyDown(keyCode: Int, event: KeyEvent?): Boolean {
        if (keyCode == KeyEvent.KEYCODE_BACK && webView.canGoBack()) {
            webView.goBack()
            return true
        }
        return super.onKeyDown(keyCode, event)
    }
}
