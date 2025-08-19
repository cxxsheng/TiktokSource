package com.bytedance.bdp.bdpbase.util;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* loaded from: classes35.dex */
public class ConcaveScreenUtils {
    public static int LIZ = -1;
    public static int LIZIZ = -1;
    public static int LIZJ = -1;
    public static int LIZLLL = -1;

    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static boolean isVivoConcaveScreen() {
        ?? r5;
        int i = LIZ;
        boolean zBooleanValue = false;
        if (i != -1) {
            if (i == 1) {
                return true;
            }
            return false;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.FtFeature");
            zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("isFeatureSupport", Integer.TYPE), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{32})).booleanValue();
            r5 = zBooleanValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.con17", "isvivcon19scr", "java/lang/Exception", ProfileManager.VERSION);
            r5 = zBooleanValue;
        }
        LIZ = r5;
        return r5;
    }

    public static int getHWConcaveScreenWidht(Context context) {
        return LIZ(context)[0];
    }

    public static boolean isOVConcaveScreen(Context context) {
        if (!isVivoConcaveScreen() && !isOppoConcaveScreen(context)) {
            return false;
        }
        return true;
    }

    public static boolean isVivoAndHWConcaveScreen(Context context) {
        if (!isVivoConcaveScreen() && !isHWConcaveScreen(context)) {
            return false;
        }
        return true;
    }

    public static void preload(Context context) {
        isVivoConcaveScreen();
        isOppoConcaveScreen(context);
        isHWConcaveScreen(context);
        getHWConcaveScreenHeight(context);
    }

    public static int getHWConcaveScreenHeight(Context context) {
        int i = LIZLLL;
        if (i != -1) {
            return i;
        }
        int iDip2Px = LIZ(context)[1];
        if (iDip2Px <= 0) {
            iDip2Px = (int) UIUtils.dip2Px(context, 28.0f);
        }
        LIZLLL = iDip2Px;
        return iDip2Px;
    }

    public static boolean isOppoConcaveScreen(Context context) {
        int i = LIZIZ;
        if (i != -1) {
            if (i == 1) {
                return true;
            }
            return false;
        }
        boolean zIsOppoConcaveScreen = isOppoConcaveScreen(context, true);
        LIZIZ = zIsOppoConcaveScreen ? 1 : 0;
        return zIsOppoConcaveScreen;
    }

    public static int[] LIZ(Context context) {
        int[] iArr = {0, 0};
        if (context == null) {
            return iArr;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(ClassLoaderUtil.getApplicationClassLoader(), "com.huawei.android.util.HwNotchSizeUtil");
            return (int[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getMethod("getNotchSize", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, new Object[0]);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.con17", "gnot3si", "java/lang/Exception", ProfileManager.VERSION);
            return iArr;
        } catch (Throwable unused) {
            return iArr;
        }
    }

    /* JADX WARN: Type inference failed for: r5v3, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    public static boolean isHWConcaveScreen(Context context) {
        ?? r5;
        int i = LIZJ;
        boolean zBooleanValue = false;
        if (i != -1) {
            if (i != 1) {
                return false;
            }
            return true;
        }
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(ClassLoaderUtil.getApplicationClassLoader(), "com.huawei.android.util.HwNotchSizeUtil");
            zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getMethod("hasNotchInScreen", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, new Object[0])).booleanValue();
            r5 = zBooleanValue;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.con17", "ishwcon19scr", "java/lang/Exception", ProfileManager.VERSION);
            r5 = zBooleanValue;
        }
        LIZJ = r5;
        return r5;
    }

    public static boolean isOVConcaveScreen(Context context, boolean z) {
        if (!isVivoConcaveScreen() && !isOppoConcaveScreen(context, z)) {
            return false;
        }
        return true;
    }

    public static boolean isOppoConcaveScreen(Context context, boolean z) {
        try {
            if (TextUtils.equals("oppo", Build.BRAND.toLowerCase()) && context != null) {
                boolean zHasSystemFeature = context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
                if (zHasSystemFeature) {
                    if (z) {
                        if (context == null) {
                            return false;
                        }
                        DisplayMetrics displayMetrics = new DisplayMetrics();
                        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
                        if (displayMetrics.heightPixels < 2280) {
                            return false;
                        }
                        return true;
                    }
                    return zHasSystemFeature;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.bdp.uti.con17", "isoppcon19scr", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return false;
    }
}
