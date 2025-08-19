package com.ut.mini.plugin;

/* loaded from: classes41.dex */
public abstract class UTPluginMsgDispatchDelegate {
    public Object g;

    public UTPluginMsgDispatchDelegate(Object obj) {
        this.g = obj;
    }

    public Object getDispatchObject(UTPlugin uTPlugin) {
        return this.g;
    }

    public final Object getMsgObj() {
        return this.g;
    }

    public boolean isMatchPlugin(UTPlugin uTPlugin) {
        return true;
    }
}
