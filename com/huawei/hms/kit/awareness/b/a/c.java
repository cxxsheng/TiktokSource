package com.huawei.hms.kit.awareness.b.a;

import com.bytedance.memoryx.StringBuilderCache;
import java.text.MessageFormat;

/* loaded from: classes30.dex */
public class c {
    public static String a(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(str);
        sb.append("] ");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static String a(String str, Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            try {
                return MessageFormat.format(str, objArr);
            } catch (IllegalArgumentException e) {
                d("LogsUtil", e.getMessage(), new Object[0]);
            }
        }
        return str;
    }

    public static void a(String str, String str2, Object... objArr) {
    }

    public static void b(String str, String str2, Object... objArr) {
    }

    public static void c(String str, String str2, Object... objArr) {
    }

    public static void d(String str, String str2, Object... objArr) {
    }
}
