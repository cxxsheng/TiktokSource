package com.bytedance.bdp.appbase.base.thread;

import android.os.HandlerThread;

/* loaded from: classes4.dex */
public class HandlerThreadUtil {
    public static HandlerThread getBackgroundHandlerThread() {
        return PlatformHandlerThread.getBackgroundHandlerThread();
    }

    public static HandlerThread getDefaultHandlerThread() {
        return PlatformHandlerThread.getDefaultHandlerThread();
    }
}
