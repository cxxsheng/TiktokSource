package com.cmic.sso.sdk.e;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;

/* loaded from: classes3.dex */
public class k {
    public static Context a;

    public static long a(String str, long j) {
        return KevaSpAopHook.getSharedPreferences(a, "ssoconfigs", 0).getLong(d.a(str), j);
    }

    /* loaded from: classes41.dex */
    public static class a {
        public final SharedPreferences.Editor a;

        public void a() {
            this.a.apply();
        }

        public void b() {
            this.a.commit();
        }

        public void c() {
            this.a.clear();
        }

        public a(SharedPreferences.Editor editor) {
            this.a = editor;
        }

        public void a(String str) {
            this.a.remove(d.a(str));
        }

        public void a(String str, long j) {
            this.a.putLong(d.a(str), j);
        }

        public void a(String str, int i) {
            this.a.putInt(d.a(str), i);
        }

        public void a(String str, String str2) {
            this.a.putString(d.a(str), str2);
        }
    }

    public static a a() {
        return new a(KevaSpAopHook.getSharedPreferences(a, "ssoconfigs", 0).edit());
    }

    public static void a(Context context) {
        a = context.getApplicationContext();
    }

    public static a b(String str) {
        return new a(KevaSpAopHook.getSharedPreferences(a, str, 0).edit());
    }

    public static void a(Map<String, Object> map) {
        if (map != null && !map.isEmpty()) {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(a, "ssoconfigs", 0).edit();
            for (String str : map.keySet()) {
                Object obj = map.get(str);
                String strA = d.a(str);
                if (obj instanceof String) {
                    editorEdit.putString(strA, (String) obj);
                } else if (obj instanceof Integer) {
                    editorEdit.putInt(strA, ((Integer) obj).intValue());
                } else if (obj instanceof Long) {
                    editorEdit.putLong(strA, ((Long) obj).longValue());
                } else if (obj instanceof Boolean) {
                    editorEdit.putBoolean(strA, ((Boolean) obj).booleanValue());
                }
            }
            editorEdit.commit();
        }
    }

    public static void a(String str) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(a, "ssoconfigs", 0);
        sharedPreferences.edit().remove(d.a(str)).commit();
    }

    public static String b(String str, String str2) {
        return KevaSpAopHook.getSharedPreferences(a, "ssoconfigs", 0).getString(d.a(str), str2);
    }

    public static void a(String str, String str2) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(a, "ssoconfigs", 0);
        sharedPreferences.edit().putString(d.a(str), str2).commit();
    }

    public static int a(String str, int i) {
        return KevaSpAopHook.getSharedPreferences(a, "ssoconfigs", 0).getInt(d.a(str), i);
    }

    public static long a(String str, String str2, long j) {
        return KevaSpAopHook.getSharedPreferences(a, str, 0).getLong(d.a(str2), j);
    }

    public static int a(String str, String str2, int i) {
        return KevaSpAopHook.getSharedPreferences(a, str, 0).getInt(d.a(str2), i);
    }

    public static String a(String str, String str2, String str3) {
        return KevaSpAopHook.getSharedPreferences(a, str, 0).getString(d.a(str2), str3);
    }
}
