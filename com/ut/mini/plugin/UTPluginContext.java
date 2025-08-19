package com.ut.mini.plugin;

import android.content.Context;

/* loaded from: classes41.dex */
public class UTPluginContext {
    public boolean U;
    public boolean V;
    public Context mContext;

    public void enableRealtimeDebug() {
        this.V = true;
    }

    public Context getContext() {
        return this.mContext;
    }

    public boolean isDebugLogEnable() {
        return this.U;
    }

    public boolean isRealtimeDebugEnable() {
        return this.V;
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public void setDebugLogFlag(boolean z) {
        this.U = z;
    }
}
