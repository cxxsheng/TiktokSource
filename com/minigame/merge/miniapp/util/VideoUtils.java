package com.minigame.merge.miniapp.util;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.View;
import com.GlobalProxyLancet;

/* loaded from: classes4.dex */
public final class VideoUtils {
    public static final int LIZ = Build.VERSION.SDK_INT;

    public static int LJ(int i, int i2) {
        if (i2 > 0) {
            return (int) (((i * 100.0f) / i2) + 0.5f);
        }
        return 0;
    }

    public static Activity LIZIZ(View view) {
        Activity activityLIZJ;
        if (view == null) {
            return null;
        }
        Activity activityLIZJ2 = LIZJ(view.getContext());
        if (activityLIZJ2 != null) {
            return activityLIZJ2;
        }
        View rootView = view.getRootView();
        if (rootView == null) {
            return null;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.content);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (activityLIZJ = LIZJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext())) != null) {
            return activityLIZJ;
        }
        return LIZJ(rootView.getContext());
    }

    public static Activity LIZJ(Context context) {
        if (context == null) {
            return null;
        }
        if (Activity.class.isInstance(context)) {
            return (Activity) context;
        }
        if (!ContextWrapper.class.isInstance(context)) {
            return null;
        }
        return LIZJ(((ContextWrapper) context).getBaseContext());
    }

    public static void LIZLLL(View view, boolean z) {
        if (view == null) {
            return;
        }
        if (z) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(view, 0);
            return;
        }
        int i = LIZ;
        if (i >= 19) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(view, 3846);
        } else if (i >= 16) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(view, 5);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(view, 1);
        }
    }

    public static String LIZ(int i, String str) {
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
