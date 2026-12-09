package com.orion.store.data

import android.content.Context
import kotlinx.serialization.json.*
import java.util.concurrent.ConcurrentHashMap

/** Descrições pt-BR do catálogo principal, mantendo o catálogo remoto sem alterações. */
object DescriptionTranslations {
    private val values = ConcurrentHashMap<String, String>()
    @Volatile private var loaded = false

    fun init(context: Context) {
        if (loaded) return
        synchronized(this) {
            if (loaded) return
            runCatching {
                val raw = context.assets.open("descriptions_pt_br.json").bufferedReader().use { it.readText() }
                values.putAll(Json.parseToJsonElement(raw).jsonObject.mapValues { it.value.jsonPrimitive.content })
            }
            loaded = true
        }
    }

    fun get(id: String, fallback: String): String = values[id]?.takeIf { it.isNotBlank() } ?: fallback
}

fun AppItem.localizedDescription(): String = DescriptionTranslations.get(id, description)
