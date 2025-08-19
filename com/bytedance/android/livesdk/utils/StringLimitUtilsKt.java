package com.bytedance.android.livesdk.utils;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class StringLimitUtilsKt {
    public static final String ellipsis(String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (str.length() <= i) {
            return str;
        }
        return StringLimitUtils.ellipsisString$default(str, i, null, 4, null);
    }
}
