package com.kroegerama.openapi.kmp.gen.companion

import io.ktor.client.HttpClient
import io.ktor.client.HttpClientConfig
import io.ktor.client.engine.js.Js
import io.ktor.client.engine.js.JsClientEngineConfig

public actual typealias PlatformHttpClientEngineConfig = JsClientEngineConfig

public actual fun createPlatformHttpClient(
    decorator: HttpClientConfig<PlatformHttpClientEngineConfig>.() -> Unit
): HttpClient = HttpClient(Js) {
    decorator()
}

public actual val platformUserAgent: String
    get() = "wasmJs"
