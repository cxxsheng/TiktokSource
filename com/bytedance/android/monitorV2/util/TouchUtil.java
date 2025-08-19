package com.bytedance.android.monitorV2.util;

import android.view.MotionEvent;

/* loaded from: classes32.dex */
public class TouchUtil {
    public static long lastTouchDownTime;

    public static long getLastTouchTime() {
        if (lastTouchDownTime == 0) {
            lastTouchDownTime = System.currentTimeMillis();
        }
        return lastTouchDownTime;
    }

    public static void touch(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0) {
            lastTouchDownTime = System.currentTimeMillis();
        }
    }
}
