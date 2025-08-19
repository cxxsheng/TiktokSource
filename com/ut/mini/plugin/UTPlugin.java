package com.ut.mini.plugin;

/* loaded from: classes41.dex */
public abstract class UTPlugin {
    public UTPluginContext a;

    public void a(UTPluginContext uTPluginContext) {
        this.a = uTPluginContext;
    }

    public final void deliverMsgToSDK(int i, Object obj) {
        UTPluginMgr.getInstance().dispatchPluginMsg(i, obj);
    }

    public final UTPluginContext getPluginContext() {
        return this.a;
    }

    public void onPluginContextValueUpdate(int i) {
    }

    public abstract void onPluginMsgArrivedFromSDK(int i, Object obj);

    public void onRegistered() {
    }

    public void onUnRegistered() {
    }

    public abstract int[] returnRequiredMsgIds();

    public String[] returnRequiredOnlineConfNames() {
        return null;
    }
}
