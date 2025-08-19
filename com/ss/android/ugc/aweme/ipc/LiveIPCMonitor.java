package com.ss.android.ugc.aweme.ipc;

/* loaded from: classes4.dex */
public class LiveIPCMonitor {
    public static boolean isAppForeground;

    public static boolean isAppForeground() {
        return isAppForeground;
    }

    public static void onAppEnterBackGround(boolean z) {
        if (z) {
            isAppForeground = false;
        } else {
            isAppForeground = true;
        }
    }
}
