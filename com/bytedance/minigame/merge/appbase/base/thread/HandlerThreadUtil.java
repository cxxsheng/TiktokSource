package com.bytedance.minigame.merge.appbase.base.thread;

import android.os.HandlerThread;

/* loaded from: classes30.dex */
public class HandlerThreadUtil {
    public static HandlerThread getBackgroundHandlerThread() {
        if (PlatformHandlerThread.getBackgroundHandler().getLooper() == null) {
            return PlatformHandlerThread.getNewHandlerThread("background-handler");
        }
        return PlatformHandlerThread.getBackgroundHandlerThread();
    }

    public static HandlerThread getDefaultHandlerThread() {
        if (PlatformHandlerThread.getDefaultHandlerThread().getLooper() == null) {
            return PlatformHandlerThread.getNewHandlerThread("platform-handler");
        }
        return PlatformHandlerThread.getDefaultHandlerThread();
    }

    public static HandlerThread getNewHandlerThread(String str) {
        return PlatformHandlerThread.getNewHandlerThread(str);
    }

    public static HandlerThread getNewHandlerThread(String str, int i) {
        return PlatformHandlerThread.getNewHandlerThread(str, i, null);
    }
}
