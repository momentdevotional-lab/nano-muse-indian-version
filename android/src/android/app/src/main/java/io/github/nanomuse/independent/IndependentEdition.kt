package io.github.nanomuse.independent

import java.net.URI

/** Runtime policy for the independently operated Android edition. */
object IndependentEdition {
    /** No relay is selected until the person configures one they operate or trust. */
    const val DEFAULT_RELAY_BASE = ""

    /** These public services belong to the upstream project and are never used by this edition. */
    private const val UPSTREAM_DOMAIN = "nanomuse.cn"

    /** Public feeds, release checks and repository nudges are not part of this independent build. */
    const val communityFeedEnabled = false
    const val upstreamUpdatesEnabled = false
    const val upstreamPromptsEnabled = false

    /**
     * Returns a normalized, explicitly configured relay URL, or null when none is configured
     * or when it points at the upstream project's infrastructure.
     */
    fun relayBase(configured: String?): String? {
        val raw = configured?.trim()?.trimEnd('/')?.takeIf { it.isNotEmpty() } ?: return null
        val withScheme = if (raw.contains("://")) raw else "https://$raw"
        val uri = runCatching { URI(withScheme) }.getOrNull() ?: return null
        val scheme = uri.scheme?.lowercase() ?: return null
        if (scheme != "http" && scheme != "https") return null
        val host = uri.host?.lowercase()?.trimEnd('.')?.takeIf { it.isNotBlank() } ?: return null
        if (isUpstreamHost(host)) return null
        val shownHost = if (host.contains(':') && !host.startsWith("[")) "[$host]" else host
        val port = if (uri.port > 0) ":${uri.port}" else ""
        val path = uri.rawPath.orEmpty().trimEnd('/')
        return "$scheme://$shownHost$port$path"
    }

    fun isAllowedRelay(url: String): Boolean = relayBase(url) != null

    fun isUpstreamHost(host: String): Boolean {
        val normalized = host.trim().lowercase().trimEnd('.').removePrefix("[").removeSuffix("]")
        return normalized == UPSTREAM_DOMAIN || normalized.endsWith(".$UPSTREAM_DOMAIN")
    }
}
