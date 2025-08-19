package com.ss.android.ugc.aweme.utils;

import kotlin.Deprecated;

/* loaded from: classes.dex */
public final class StringUtilsKt {
    @Deprecated(message = "use Extensions.kt")
    public static final boolean isNonNullOrEmpty(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }
}
