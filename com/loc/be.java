package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Arrays;

/* loaded from: classes41.dex */
public final class be {
    public static byte[] a;
    public static byte[] b;
    public String c;

    public be(String str) {
        this.c = t.a(TextUtils.isDigitsOnly(str) ? "SPUtil" : str);
    }

    public static int a(Context context, String str, String str2, int i) {
        try {
            return KevaSpAopHook.getSharedPreferences(context, str, 0).getInt(str2, i);
        } catch (Throwable th) {
            aw.b(th, "csp", "giv");
            return i;
        }
    }

    public static long a(Context context, String str, String str2, long j) {
        try {
            return KevaSpAopHook.getSharedPreferences(context, str, 0).getLong(str2, j);
        } catch (Throwable th) {
            aw.b(th, "csp", "glv");
            return j;
        }
    }

    public static SharedPreferences.Editor a(Context context, String str) {
        if (context != null) {
            try {
                if (!TextUtils.isEmpty(str)) {
                    return KevaSpAopHook.getSharedPreferences(context, str, 0).edit();
                }
            } catch (Throwable th) {
                at.a(th, "sp", "ge");
            }
        }
        return null;
    }

    public static String a(Context context, String str, String str2) {
        if (context == null) {
            return "";
        }
        try {
            return y.a(b(context, y.d(KevaSpAopHook.getSharedPreferences(context, str, 0).getString(str2, ""))));
        } catch (Throwable unused) {
            return "";
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        try {
            SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, str, 0).edit();
            editorEdit.putString(str2, y.g(a(context, y.a(str3))));
            a(editorEdit);
        } catch (Throwable unused) {
        }
    }

    public static void a(SharedPreferences.Editor editor) {
        if (editor == null) {
            return;
        }
        try {
            editor.apply();
        } catch (Throwable th) {
            at.a(th, "sp", "cm");
        }
    }

    public static void a(SharedPreferences.Editor editor, String str) {
        if (editor != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                editor.remove(str);
            } catch (Throwable th) {
                at.a(th, "sp", "rk");
            }
        }
    }

    public static void a(SharedPreferences.Editor editor, String str, int i) {
        try {
            editor.putInt(str, i);
        } catch (Throwable th) {
            aw.b(th, "csp", "putPrefsInt");
        }
    }

    public static void a(SharedPreferences.Editor editor, String str, long j) {
        if (editor == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            editor.putLong(str, j);
        } catch (Throwable th) {
            aw.b(th, "csp", "plv");
        }
    }

    public static void a(SharedPreferences.Editor editor, String str, String str2) {
        if (editor != null) {
            try {
                if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
                    return;
                }
                editor.putString(str, str2);
            } catch (Throwable th) {
                at.a(th, "sp", "ps");
            }
        }
    }

    public static void a(SharedPreferences.Editor editor, String str, boolean z) {
        try {
            editor.putBoolean(str, z);
        } catch (Throwable th) {
            aw.b(th, "csp", "setPrefsStr");
        }
    }

    public static boolean a(Context context, String str, String str2, boolean z) {
        try {
            return KevaSpAopHook.getSharedPreferences(context, str, 0).getBoolean(str2, z);
        } catch (Throwable th) {
            aw.b(th, "csp", "gbv");
            return z;
        }
    }

    public static byte[] a(Context context) {
        if (context == null) {
            return new byte[0];
        }
        byte[] bArr = a;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bytes = m.f(context).getBytes();
        a = bytes;
        return bytes;
    }

    public static byte[] a(Context context, byte[] bArr) {
        try {
            return q.b(a(context), bArr, b(context));
        } catch (Throwable unused) {
            return new byte[0];
        }
    }

    public static String b(Context context, String str, String str2, String str3) {
        if (context == null) {
            return null;
        }
        try {
            return KevaSpAopHook.getSharedPreferences(context, str, 0).getString(str2, str3);
        } catch (Throwable th) {
            aw.b(th, "csp", "gsv");
            return str3;
        }
    }

    public static byte[] b(Context context) {
        byte[] bArr = b;
        if (bArr != null && bArr.length > 0) {
            return bArr;
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(a(context), 0, a(context).length / 2);
        b = bArrCopyOfRange;
        return bArrCopyOfRange;
    }

    public static byte[] b(Context context, byte[] bArr) {
        try {
            return q.a(a(context), bArr, b(context));
        } catch (Exception unused) {
            return new byte[0];
        }
    }
}
