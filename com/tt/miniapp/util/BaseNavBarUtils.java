package com.tt.miniapp.util;

import android.app.Activity;
import android.view.Window;
import com.GlobalProxyLancet;

/* loaded from: classes4.dex */
public class BaseNavBarUtils {
    public static void hideNavigation(Activity activity) {
        setFullscreen(activity);
    }

    public static void setFullscreen(Activity activity) {
        if (activity != null && activity.getWindow() != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()) != null) {
            Window window = activity.getWindow();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), 4358);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, 134217728);
        }
    }
}
