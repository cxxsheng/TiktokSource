package com.huawei.secure.android.common.ssl.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* loaded from: classes52.dex */
public class i {
    public static SharedPreferences b;

    public static synchronized SharedPreferences b(Context context) {
        if (b == null) {
            if (Build.VERSION.SDK_INT >= 24) {
                b = KevaSpAopHook.getSharedPreferences(context.createDeviceProtectedStorageContext(), "aegis", 0);
            } else {
                b = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), "aegis", 0);
            }
        }
        return b;
    }

    public static void a(Context context) {
        b(context).edit().clear().apply();
    }

    public static void a(String str, Context context) {
        b(context).edit().remove(str).apply();
    }

    public static String a(String str, String str2, Context context) {
        return b(context).getString(str, str2);
    }

    public static void b(String str, long j, Context context) {
        b(context).edit().putLong(str, j).apply();
    }

    public static int a(String str, int i, Context context) {
        return b(context).getInt(str, i);
    }

    public static void b(String str, int i, Context context) {
        b(context).edit().putInt(str, i).apply();
    }

    public static long a(String str, long j, Context context) {
        return b(context).getLong(str, j);
    }

    public static void b(String str, String str2, Context context) {
        b(context).edit().putString(str, str2).apply();
    }
}
