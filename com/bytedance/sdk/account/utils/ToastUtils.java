package com.bytedance.sdk.account.utils;

import android.content.Context;
import android.widget.Toast;
import com.GlobalProxyLancet;

/* loaded from: classes31.dex */
public class ToastUtils {
    public static void showToast(Context context, int i) {
        showToast(context, i, 0);
    }

    public static void showToast(Context context, String str) {
        showToast(context, str, 0);
    }

    public static void showToast(Context context, int i, int i2) {
        if (context == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context.getApplicationContext(), i, i2));
    }

    public static void showToast(Context context, String str, int i) {
        if (context == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context.getApplicationContext(), str, i));
    }
}
