package com.bytedance.commerce.base.string;

/* loaded from: classes.dex */
public final class StringUtilKt {
    public static final boolean isNotNullOrEmpty(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }
}
