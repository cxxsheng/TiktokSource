package com.bytedance.apm.util;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public final class Preconditions {
    public Preconditions() {
        throw new AssertionError();
    }

    public static String checkNotEmptySafely(String str, String str2) {
        TextUtils.isEmpty(str);
        return str;
    }

    public static String checkNotEmpty(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(" must not be empty");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public static <T> T checkNotNull(T t2, String str) {
        if (t2 != null) {
            return t2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" must not be null");
        throw new NullPointerException(StringBuilderCache.release(sb));
    }
}
