package com.ixigua.utility;

import android.app.Activity;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;

/* loaded from: classes11.dex */
public final class SystemUiUtils {
    public static void appendSystemUiFlags(Activity activity, int i) {
        if (activity == null) {
            return;
        }
        appendSystemUiFlags(activity.getWindow(), i);
    }

    public static void appendSystemUiFlags(Window window, int i) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (window == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) {
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & i) == i) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i | iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility);
    }

    public static void clearSystemUiFlags(Window window, int i) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        if (window == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) {
            return;
        }
        int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        if ((iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & i) == 0) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, (~i) & iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility);
    }
}
