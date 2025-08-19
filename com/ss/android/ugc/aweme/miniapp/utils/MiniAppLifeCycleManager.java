package com.ss.android.ugc.aweme.miniapp.utils;

/* loaded from: classes30.dex */
public final class MiniAppLifeCycleManager {
    public static final MiniAppLifeCycleManager INSTANCE = new MiniAppLifeCycleManager();
    public static String LIZ;
    public static long LIZIZ;

    public final String getCurrentForegroundMiniAppId() {
        return LIZ;
    }

    public final long getLastTimeReceiveMiniAppLifecycleClose() {
        return LIZIZ;
    }

    public final void setCurrentForegroundMiniAppId(String str) {
        LIZ = str;
    }

    public final void setLastTimeReceiveMiniAppLifecycleClose(long j) {
        LIZIZ = j;
    }
}
