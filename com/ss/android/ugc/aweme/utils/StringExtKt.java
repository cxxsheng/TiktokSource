package com.ss.android.ugc.aweme.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class StringExtKt {
    public static final boolean isNotNullOrEmpty(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final boolean LIZIZ(String str, String str2) {
        if (str != null) {
            return Intrinsics.areEqual(str, str2);
        }
        return false;
    }

    public static final String LIZ(int i, String str) {
        if (str == null) {
            return "";
        }
        if (str.length() > i) {
            String strSubstring = str.substring(0, i);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return str;
    }
}
