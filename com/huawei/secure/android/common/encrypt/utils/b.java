package com.huawei.secure.android.common.encrypt.utils;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class b {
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
        sb.append("SecurityComp10105306: ");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }
}
