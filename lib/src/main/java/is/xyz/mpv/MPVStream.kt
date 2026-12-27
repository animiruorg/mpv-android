package `is`.xyz.mpv

import eu.kanade.tachiyomi.animesource.model.MPVStreamable
import java.util.concurrent.ConcurrentHashMap

object MPVStream {
    private val streams = ConcurrentHashMap<String, (String) -> MPVStreamable>()

    fun registerStream(scheme: String, factory: (String) -> MPVStreamable) { streams[scheme] = factory }
    fun unregisterStream(scheme: String) { streams.remove(scheme) }

    @JvmStatic
    fun openStream(uri: String): MPVStreamable? = streams[uri.substringBefore("://")]?.invoke(uri)
}
