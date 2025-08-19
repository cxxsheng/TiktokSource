package com.sina.weibo.sdk.utils;

import android.app.AlertDialog;
import android.content.Context;
import android.content.res.Resources;
import android.widget.Toast;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class UIUtils {
    public static int dip2px(int i, Context context) {
        return (int) ((i * context.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static void showAlert(Context context, int i, int i2) {
        if (context != null) {
            showAlert(context, context.getString(i), context.getString(i2));
        }
    }

    public static void showToast(Context context, CharSequence charSequence, int i) {
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, charSequence, i));
        }
    }

    public static void showToastInCenter(Context context, int i, int i2) throws Resources.NotFoundException {
        if (context != null) {
            Toast toastMakeText = Toast.makeText(context, i, i2);
            toastMakeText.setGravity(17, 0, 0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(toastMakeText);
        }
    }

    public static void showAlert(Context context, String str, String str2) {
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new AlertDialog.Builder(context).setTitle(str).setMessage(str2).create());
        }
    }

    public static void showToast(Context context, int i, int i2) {
        if (context != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, i, i2));
        }
    }
}
