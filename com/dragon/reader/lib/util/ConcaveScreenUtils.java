package com.dragon.reader.lib.util;

import android.content.Context;
import android.content.res.Resources;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;

/* loaded from: classes35.dex */
public class ConcaveScreenUtils {
    public static boolean LIZ;
    public static boolean LIZIZ;
    public static float LIZJ;
    public static boolean LIZLLL;
    public static boolean LJ;

    public static boolean LIZIZ() {
        if (!LJ) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build");
                LIZLLL = true;
            } catch (Exception e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            LJ = true;
        }
        boolean zEquals = false;
        if (LIZLLL) {
            try {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
                zEquals = ProfileManager.VERSION.equals((String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod(FetchV3Method.METHOD_GET, String.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{"ro.miui.notch"}));
                return zEquals;
            } catch (Exception e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        return zEquals;
    }

    public static final int LIZ(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (context == null || (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android")) <= 0) {
            return 0;
        }
        return context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
    }

    public static boolean isConcaveDevice(Context context) throws Resources.NotFoundException {
        boolean zBooleanValue;
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier;
        if (context != null && !LIZ) {
            String str = Build.BRAND;
            LIZJ = LIZ(context);
            boolean z = false;
            dimensionPixelSize = 0;
            int dimensionPixelSize = 0;
            boolean zHasSystemFeature = false;
            z = false;
            z = false;
            if (!str.equalsIgnoreCase("Honor") && !str.equalsIgnoreCase("huawei")) {
                if (str.equalsIgnoreCase("Xiaomi")) {
                    boolean zLIZIZ = LIZIZ();
                    LIZIZ = zLIZIZ;
                    if (zLIZIZ) {
                        if (LIZIZ() && (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android")) > 0) {
                            dimensionPixelSize = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                        }
                        LIZJ = dimensionPixelSize;
                    }
                } else if (str.equalsIgnoreCase("OPPO")) {
                    context.getResources().getConfiguration();
                    try {
                        zHasSystemFeature = context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
                    } catch (Throwable th) {
                        try {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                        } catch (Throwable unused) {
                        }
                    }
                    LIZIZ = zHasSystemFeature;
                } else if (str.equalsIgnoreCase("vivo")) {
                    try {
                        clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.util.FtFeature");
                    } catch (Exception e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    if (!((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("isFeatureSupport", Integer.TYPE), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{32})).booleanValue()) {
                        try {
                            if (context.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism")) {
                            }
                        } catch (Throwable th2) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                            } catch (Throwable unused2) {
                            }
                        }
                        LIZIZ = z;
                    }
                    z = true;
                    LIZIZ = z;
                }
            } else {
                try {
                    Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(context.getClassLoader(), "com.huawei.android.util.HwNotchSizeUtil");
                    zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getMethod("hasNotchInScreen", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, new Object[0])).booleanValue();
                } catch (Exception e2) {
                    ReaderLog.e("isHWConcaveScreen error = %s", e2);
                    zBooleanValue = false;
                }
                LIZIZ = zBooleanValue;
                if (zBooleanValue) {
                    int[] iArr = {0, 0};
                    try {
                        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(context.getClassLoader(), "com.huawei.android.util.HwNotchSizeUtil");
                        iArr = (int[]) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass2.getMethod("getNotchSize", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass2, new Object[0]);
                    } catch (Exception e3) {
                        ReaderLog.e("getNotchSize error = %s", e3);
                    }
                    int i = iArr[1];
                    if (i <= 0) {
                        i = (int) ((context.getResources().getDisplayMetrics().density * 28.0f) + 0.5f);
                    }
                    LIZJ = i;
                }
            }
            LIZ = true;
        }
        return LIZIZ;
    }

    public static float getConcaveHeight(Context context, boolean z) {
        if (context == null) {
            return 0.0f;
        }
        if (LIZ) {
            if (z) {
                return LIZJ / context.getResources().getDisplayMetrics().density;
            }
            return LIZJ;
        }
        if (z) {
            return LIZ(context) / context.getResources().getDisplayMetrics().density;
        }
        return LIZ(context);
    }
}
