package com.tt.miniapp.util;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.View;
import com.GlobalProxyLancet;

/* loaded from: classes4.dex */
public class VideoUtils {
    public static int sdkVersion = Build.VERSION.SDK_INT;

    public static int timeToPercent(int i, int i2) {
        if (i2 > 0) {
            return (int) (((i * 100.0f) / i2) + 0.5f);
        }
        return 0;
    }

    public static Activity getViewAttachedActivity(View view) {
        Activity activitySafeCastActivity;
        if (view == null) {
            return null;
        }
        Activity activitySafeCastActivity2 = safeCastActivity(view.getContext());
        if (activitySafeCastActivity2 != null) {
            return activitySafeCastActivity2;
        }
        View rootView = view.getRootView();
        if (rootView == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.content);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (activitySafeCastActivity = safeCastActivity(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext())) != null) {
            return activitySafeCastActivity;
        }
        return safeCastActivity(rootView.getContext());
    }

    public static Activity safeCastActivity(Context context) {
        if (context == null) {
            return null;
        }
        if (Activity.class.isInstance(context)) {
            return (Activity) context;
        }
        if (!ContextWrapper.class.isInstance(context)) {
            return null;
        }
        return safeCastActivity(((ContextWrapper) context).getBaseContext());
    }

    public static void showOrHideNaviBar(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(view, 0);
            return;
        }
        int i = sdkVersion;
        if (i >= 19) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(view, 3846);
        } else if (i >= 16) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(view, 5);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(view, 1);
        }
    }

    public static String formatTime(int i, String str) {
        int iMax = Math.max(i, 0);
        int i2 = iMax / 3600000;
        int i3 = iMax / 60000;
        int i4 = i3 % 60;
        int i5 = (iMax / 1000) % 60;
        if ("%d:%02d:%02d".equals(str)) {
            return String.format(str, Integer.valueOf(i2), Integer.valueOf(i4), Integer.valueOf(i5));
        }
        return String.format(str, Integer.valueOf(i3), Integer.valueOf(i5));
    }
}
