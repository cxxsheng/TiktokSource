package com.bytedance.android.livesdk.utils;

/* loaded from: classes23.dex */
public final class IsNotNullOrEmptyKt {
    public static final boolean isNotNullOrEmpty(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }
}
