package com.huawei.secure.android.common.ssl.util;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class g {
    public static void a(String str, String str2) {
    }

    public static void a(String str, String str2, Throwable th) {
    }

    public static void b(String str, String str2) {
    }

    public static void c(String str, String str2) {
    }

    public static void d(String str, String str2) {
    }

    public static void e(String str, String str2) {
    }

    public static String a(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SecurityComp10105309: ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
