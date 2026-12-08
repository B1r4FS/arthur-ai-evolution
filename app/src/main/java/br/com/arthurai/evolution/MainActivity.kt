package br.com.arthurai.evolution

import android.app.Activity
import android.os.Bundle
import android.speech.tts.TextToSpeech
import android.webkit.*
import android.view.View
import java.util.Locale

class MainActivity : Activity() {
    private lateinit var web: WebView
    private var tts: TextToSpeech? = null
    private var ready = false
    private val base = "https://appassets.androidplatform.net/"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        web = WebView(this)
        web.setBackgroundColor(0xff101b2b.toInt())
        web.setOnApplyWindowInsetsListener { v, insets ->
            @Suppress("DEPRECATION")
            v.setPadding(insets.systemWindowInsetLeft, insets.systemWindowInsetTop, insets.systemWindowInsetRight, insets.systemWindowInsetBottom)
            insets
        }
        web.settings.apply { javaScriptEnabled = true; domStorageEnabled = true; allowFileAccess = false; allowContentAccess = false; mixedContentMode = WebSettings.MIXED_CONTENT_NEVER_ALLOW }
        web.webViewClient = object : WebViewClient() {
            override fun shouldOverrideUrlLoading(view: WebView, request: WebResourceRequest) = true
            override fun shouldInterceptRequest(view: WebView, request: WebResourceRequest): WebResourceResponse {
                val url = request.url.toString()
                val path = url.removePrefix(base).substringBefore('?')
                val mime = mapOf("index.html" to "text/html", "style.css" to "text/css", "engine.js" to "application/javascript", "app.js" to "application/javascript", "icon.svg" to "image/svg+xml", "manifest.webmanifest" to "application/manifest+json")
                if (url.startsWith(base) && mime.containsKey(path)) {
                    return WebResourceResponse(mime[path], "UTF-8", assets.open(path))
                }
                return WebResourceResponse("text/plain", "UTF-8", 404, "Not Found", emptyMap(), "Blocked".byteInputStream())
            }
        }
        web.addJavascriptInterface(object {
            @JavascriptInterface fun speak(text: String) { runOnUiThread { if (ready) tts?.speak(text.take(500), TextToSpeech.QUEUE_FLUSH, null, "arthur") } }
        }, "ArthurNative")
        tts = TextToSpeech(this) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val voice = tts?.voices?.firstOrNull { it.locale.language == "pt" && it.locale.country == "BR" && !it.isNetworkConnectionRequired }
                if (voice != null) { tts?.voice = voice; ready = true }
            }
        }
        setContentView(web)
        web.loadUrl(base + "index.html")
    }
    override fun onPause() { super.onPause(); web.onPause(); tts?.stop() }
    override fun onResume() { super.onResume(); if (::web.isInitialized) web.onResume() }
    override fun onDestroy() { tts?.shutdown(); web.removeJavascriptInterface("ArthurNative"); web.destroy(); super.onDestroy() }
}
