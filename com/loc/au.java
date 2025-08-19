package com.loc;

import O.O;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.RejectedExecutionException;

/* loaded from: classes41.dex */
public final class au {
    public static final String a = "/a/";
    public static final String b = "b";
    public static final String c = "c";
    public static final String d = "d";
    public static String e = "s";
    public static final String f = "g";
    public static final String g = "h";
    public static final String h = "e";
    public static final String i = "f";
    public static final String j = "j";
    public static final String k = "k";
    public static long l;

    /* renamed from: m, reason: collision with root package name */
    public static Vector<x> f8220m = new Vector<>();

    public static String a(Context context, String str) {
        return KevaSpAopHook.getSharedPreferences(context, "AMSKLG_CFG", 0).getString(str, "");
    }

    public static List<x> a() {
        Vector<x> vector;
        try {
            synchronized (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                vector = f8220m;
            }
            return vector;
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return f8220m;
        }
    }

    public static void a(final Context context) {
        try {
            if (System.currentTimeMillis() - l < 60000) {
                return;
            }
            l = System.currentTimeMillis();
            ct.a().b(new cu() { // from class: com.loc.au.1
                public CallbackRunnable _d_p;

                @Override // com.loc.cu
                public final void a() {
                    try {
                        ax.b(context);
                        ax.d(context);
                        ax.c(context);
                        cc.a(context);
                        ca.a(context);
                    } catch (RejectedExecutionException unused) {
                    } catch (Throwable th) {
                        aw.b(th, "Lg", "proL");
                    }
                }
            });
        } catch (Throwable th) {
            aw.b(th, "Lg", "proL");
        }
    }

    public static void a(Context context, String str, String str2) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "AMSKLG_CFG", 0).edit();
        editorEdit.putString(str, str2);
        editorEdit.apply();
    }

    public static void a(x xVar) {
        try {
            synchronized (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                if (xVar == null) {
                    return;
                }
                if (f8220m.contains(xVar)) {
                    return;
                }
                f8220m.add(xVar);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean a(String[] strArr, String str) {
        if (strArr != null && str != null) {
            try {
                String[] strArrSplit = str.split("\n");
                for (String str2 : strArrSplit) {
                    String strTrim = str2.trim();
                    if (!TextUtils.isEmpty(strTrim) && strTrim.startsWith("at ") && strTrim.contains("uncaughtException")) {
                        return false;
                    }
                }
                for (String str3 : strArrSplit) {
                    if (b(strArr, str3.trim())) {
                        return true;
                    }
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return false;
    }

    public static void b(Context context, String str) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "AMSKLG_CFG", 0).edit();
        editorEdit.remove(str);
        editorEdit.apply();
    }

    public static boolean b(String[] strArr, String str) {
        if (strArr != null && str != null) {
            try {
                for (String str2 : strArr) {
                    str = str.trim();
                    if (str.startsWith("at ")) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str2);
                        sb.append(".");
                        if (str.contains(StringBuilderCache.release(sb)) && str.endsWith(")") && !str.contains("uncaughtException")) {
                            return true;
                        }
                    }
                }
            } catch (Throwable th) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
        return false;
    }

    public static String c(Context context, String str) {
        new StringBuilder();
        return O.C(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath(), a, str);
    }
}
