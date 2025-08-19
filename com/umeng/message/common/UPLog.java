package com.umeng.message.common;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class UPLog {
    public static boolean a;
    public static Boolean b;

    public static void b(int i, String str, String str2) {
    }

    public static void f(Object... objArr) {
    }

    public static boolean isEnable() {
        return a;
    }

    public static boolean isRT() {
        if (b == null) {
            b = Boolean.valueOf(UPushDeviceConfig.isPropEquals("debug.upush.rtlog", ProfileManager.VERSION));
        }
        return b.booleanValue();
    }

    public static void setEnable(boolean z) {
        a = z;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "UPush";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UPush.");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String a(Object... objArr) {
        if (objArr != null && objArr.length != 0) {
            if (objArr.length == 1) {
                return String.valueOf(objArr[0]);
            }
            StringBuilder sb = new StringBuilder();
            for (Object obj : objArr) {
                if (obj != null) {
                    sb.append(obj);
                }
            }
            return sb.toString();
        }
        return "";
    }

    public static void d(String str, Object... objArr) {
        if (isEnable()) {
            a(3, str, a(objArr));
        }
    }

    public static void e(String str, Object... objArr) {
        if (isEnable()) {
            a(6, str, a(objArr));
        }
    }

    public static void i(String str, Object... objArr) {
        if (isEnable()) {
            a(4, str, a(objArr));
        }
    }

    public static void w(String str, Object... objArr) {
        if (isEnable()) {
            a(5, str, a(objArr));
        }
    }

    public static void a(int i, String str, String str2) {
        if (str2 == null) {
            return;
        }
        while (str2.length() > 3072) {
            b(i, str, str2.substring(0, 3072));
            str2 = str2.substring(3072);
        }
        if (str2.length() > 0) {
            b(i, str, str2);
        }
    }
}
