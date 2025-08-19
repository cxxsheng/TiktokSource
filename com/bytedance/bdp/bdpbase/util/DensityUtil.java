package com.bytedance.bdp.bdpbase.util;

import android.content.Context;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes4.dex */
public class DensityUtil {
    public static int LIZ = -1;
    public static int LIZIZ = 0;
    public static int LIZJ = 0;
    public static float LIZLLL = -1.0f;

    public static float getScreenDensity(Context context) {
        float f = LIZLLL;
        if (f >= 0.0f) {
            return f;
        }
        try {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            float f2 = displayMetrics.density;
            LIZLLL = f2;
            return f2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.DensityUtil", "getScreenDensity", "java/lang/Exception", ProfileManager.VERSION);
            return 2.0f;
        }
    }

    public static int getStatusBarHeight(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (LIZ < 0 && context != null && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android")) > 0) {
            LIZ = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return LIZ;
    }

    public static int getScreenHeight(Context context) {
        if (LIZJ == 0 || LIZIZ == 0) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                LIZJ = displayMetrics.widthPixels;
                LIZIZ = displayMetrics.heightPixels;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.DensityUtil", "gscrhe", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (context.getResources().getConfiguration().orientation == 1) {
            int i = LIZJ;
            int i2 = LIZIZ;
            if (i <= i2) {
                return i2;
            }
            return i;
        }
        int i3 = LIZJ;
        int i4 = LIZIZ;
        if (i3 >= i4) {
            return i4;
        }
        return i3;
    }

    public static int getScreenWidth(Context context) {
        if (LIZJ == 0 || LIZIZ == 0) {
            try {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
                LIZJ = displayMetrics.widthPixels;
                LIZIZ = displayMetrics.heightPixels;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.DensityUtil", "gscrwid1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        if (context.getResources().getConfiguration().orientation == 1) {
            int i = LIZJ;
            int i2 = LIZIZ;
            if (i >= i2) {
                return i2;
            }
            return i;
        }
        int i3 = LIZJ;
        int i4 = LIZIZ;
        if (i3 <= i4) {
            return i4;
        }
        return i3;
    }

    public static int dip2px(Context context, float f) {
        return (int) ((f * getScreenDensity(context)) + 0.5f);
    }

    public static int px2dip(Context context, float f) {
        return (int) ((f / getScreenDensity(context)) + 0.5f);
    }
}
