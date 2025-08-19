package com.ss.android.ugc.aweme.feed.screenshot_panel.utils;

/* loaded from: classes14.dex */
public final class ScreenshotExternalFuncKt {
    public static final int getScaledValue(int i, int i2, int i3) {
        if (i3 == 0) {
            return i;
        }
        return (int) (i / (i2 / i3));
    }
}
