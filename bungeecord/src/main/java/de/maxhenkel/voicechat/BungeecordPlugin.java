package de.maxhenkel.voicechat;

import net.md_5.bungee.api.plugin.Plugin;

public class BungeecordPlugin extends Plugin {

    private SimpleVoiceChatBungeecord simpleVoiceChatBungeecord;

    /**
     * @return the voice chat proxy, or <code>null</code> while the plugin is disabled
     */
    public VoiceProxy getVoiceProxy() {
        return simpleVoiceChatBungeecord;
    }

    @Override
    public void onEnable() {
        simpleVoiceChatBungeecord = new SimpleVoiceChatBungeecord(this);
        getProxy().getPluginManager().registerListener(this, simpleVoiceChatBungeecord);
        simpleVoiceChatBungeecord.onProxyInitialization();
    }

    @Override
    public void onDisable() {
        if (simpleVoiceChatBungeecord == null) {
            return;
        }
        getProxy().getPluginManager().unregisterListener(simpleVoiceChatBungeecord);
        simpleVoiceChatBungeecord.onProxyShutdown();
        simpleVoiceChatBungeecord = null;
    }
}
