package de.maxhenkel.voicechat;

/**
 * Provides the host of a backend's voice chat server for backends whose game address has no IP address,
 * such as backends that the proxy reaches through a Unix domain socket.
 * <p>
 * Register it with {@link VoiceProxy#addBackendHostResolver(BackendHostResolver)}.
 * The proxy calls it on its network threads whenever a player connects to a backend and when listing backends,
 * so implementations must be thread safe and must not block.
 */
@FunctionalInterface
public interface BackendHostResolver {

    /**
     * @param serverName the name the backend is registered under on the proxy
     * @return the hostname or IP address of the backend's voice chat server, without a port,
     * or <code>null</code> if this resolver does not know the backend
     */
    String resolve(String serverName);

}
