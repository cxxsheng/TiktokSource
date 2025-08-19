package com.bytedance.unitm.util;

import android.content.Context;
import android.util.Log;
import android.widget.Toast;
import com.GlobalProxyLancet;

/* loaded from: classes36.dex */
public class TLog {
    public static boolean sDebug = Log.isLoggable("unitm", 3);

    public static void d(String str, String str2) {
    }

    public static void e(String str, String str2) {
    }

    public static void i(String str, String str2) {
    }

    public static void v(String str, String str2) {
    }

    public static void w(String str, String str2) {
    }

    public static void d(String str) {
        d("unitm", str);
    }

    public static void e(String str) {
        e("unitm", str);
    }

    public static void i(String str) {
        i("unitm", str);
    }

    public static void v(String str) {
        v("unitm", str);
    }

    public static void w(String str) {
        w("unitm", str);
    }

    public static void toast(Context context, String str) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, str, 1));
    }
}
