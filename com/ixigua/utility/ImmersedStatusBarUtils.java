package com.ixigua.utility;

import X.C1479870oVK;
import android.app.Activity;
import android.graphics.Color;
import android.os.Build;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

/* loaded from: classes25.dex */
public class ImmersedStatusBarUtils {
    public static Field LIZ;
    public static Field LIZIZ;
    public static Field LIZJ;
    public static Method LIZLLL;

    public static boolean canUseTransparentStateBar() {
        return true;
    }

    public static void disableLayoutFullscreen(Activity activity) {
        Window window;
        if (activity != null && (window = activity.getWindow()) != null && isLayoutFullscreen(activity)) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView) & (-1025));
        }
    }

    public static boolean isLayoutFullscreen(Activity activity) {
        if (activity == null || (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow())) & 1024) != 1024) {
            return false;
        }
        return true;
    }

    public static void setStatusBarDarkMode(Activity activity) {
        Window window;
        if (activity != null && (window = activity.getWindow()) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) != null) {
            SystemUiUtils.clearSystemUiFlags(window, 8192);
            LIZIZ(window, false);
            LIZ(window, false);
        }
    }

    public static void setStatusBarLightMode(Activity activity) {
        Window window;
        if (activity != null && (window = activity.getWindow()) != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) != null) {
            SystemUiUtils.appendSystemUiFlags(window, 9216);
            LIZIZ(window, true);
            LIZ(window, true);
        }
    }

    public static void enterFullScreen(Activity activity) {
        Window window;
        int i;
        if (activity == null || (window = activity.getWindow()) == null) {
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
            if (window.getAttributes() != null && (window.getAttributes().flags & 1024) == 1024) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 1024);
            }
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
            if (i2 >= 27) {
                i = 5140;
            } else {
                i = 5124;
            }
            if (iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility != i) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, i);
            }
        }
    }

    public static void setDarkNavigationBarColor(Window window, int i) {
        if (Build.VERSION.SDK_INT >= 27) {
            SystemUiUtils.clearSystemUiFlags(window, 16);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, i);
        }
    }

    public static void setStatusBarColor(Activity activity, int i) {
        Window window;
        if (activity != null && (window = activity.getWindow()) != null && window.getStatusBarColor() != i) {
            window.setStatusBarColor(i);
        }
    }

    public static void LIZ(Window window, boolean z) {
        int i;
        if (window != null) {
            boolean z2 = C1479870oVK.LIZ;
            if (!"flyme".equalsIgnoreCase(Build.USER)) {
                String str = Build.DISPLAY;
                if (TextUtils.isEmpty(str) || !str.toLowerCase().contains("flyme")) {
                    return;
                }
            }
            try {
                WindowManager.LayoutParams attributes = window.getAttributes();
                if (LIZIZ == null) {
                    Field declaredField = WindowManager.LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                    LIZIZ = declaredField;
                    declaredField.setAccessible(true);
                }
                if (LIZ == null) {
                    Field declaredField2 = WindowManager.LayoutParams.class.getDeclaredField("meizuFlags");
                    LIZ = declaredField2;
                    declaredField2.setAccessible(true);
                }
                int i2 = LIZIZ.getInt(null);
                int i3 = LIZ.getInt(attributes);
                if (z) {
                    i = i3 | i2;
                } else {
                    i = i3 & (~i2);
                }
                LIZ.setInt(attributes, i);
                window.setAttributes(attributes);
            } catch (Throwable unused) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(android.view.Window r8, boolean r9) {
        /*
            if (r8 == 0) goto L6a
            boolean r0 = X.C1479870oVK.LIZIZ     // Catch: java.lang.Throwable -> L6a
            r4 = 1
            if (r0 != 0) goto L16
            java.lang.String r0 = "miui.os.Build"
            java.lang.Class r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L6a
            if (r0 == 0) goto L14
            X.C1479870oVK.LIZ = r4     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L6a
            X.C1479870oVK.LIZIZ = r4     // Catch: java.lang.Exception -> L14 java.lang.Throwable -> L6a
            goto L1a
        L14:
            X.C1479870oVK.LIZIZ = r4     // Catch: java.lang.Throwable -> L6a
        L16:
            boolean r0 = X.C1479870oVK.LIZ     // Catch: java.lang.Throwable -> L6a
            if (r0 == 0) goto L6a
        L1a:
            java.lang.Class r7 = r8.getClass()     // Catch: java.lang.Throwable -> L6a
            java.lang.String r0 = "android.view.MiuiWindowManager$LayoutParams"
            java.lang.Class r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Throwable -> L6a
            java.lang.reflect.Field r0 = com.ixigua.utility.ImmersedStatusBarUtils.LIZJ     // Catch: java.lang.Throwable -> L6a
            r6 = 0
            r5 = 2
            if (r0 == 0) goto L2e
            java.lang.reflect.Method r0 = com.ixigua.utility.ImmersedStatusBarUtils.LIZLLL     // Catch: java.lang.Throwable -> L6a
            if (r0 != 0) goto L4c
        L2e:
            java.lang.String r0 = "EXTRA_FLAG_STATUS_BAR_DARK_MODE"
            java.lang.reflect.Field r0 = r3.getField(r0)     // Catch: java.lang.Throwable -> L6a
            com.ixigua.utility.ImmersedStatusBarUtils.LIZJ = r0     // Catch: java.lang.Throwable -> L6a
            r0.setAccessible(r4)     // Catch: java.lang.Throwable -> L6a
            java.lang.String r2 = "setExtraFlags"
            java.lang.Class[] r1 = new java.lang.Class[r5]     // Catch: java.lang.Throwable -> L6a
            java.lang.Class r0 = java.lang.Integer.TYPE     // Catch: java.lang.Throwable -> L6a
            r1[r6] = r0     // Catch: java.lang.Throwable -> L6a
            r1[r4] = r0     // Catch: java.lang.Throwable -> L6a
            java.lang.reflect.Method r0 = r7.getMethod(r2, r1)     // Catch: java.lang.Throwable -> L6a
            com.ixigua.utility.ImmersedStatusBarUtils.LIZLLL = r0     // Catch: java.lang.Throwable -> L6a
            r0.setAccessible(r4)     // Catch: java.lang.Throwable -> L6a
        L4c:
            java.lang.reflect.Field r0 = com.ixigua.utility.ImmersedStatusBarUtils.LIZJ     // Catch: java.lang.Throwable -> L6a
            int r3 = r0.getInt(r3)     // Catch: java.lang.Throwable -> L6a
            java.lang.reflect.Method r2 = com.ixigua.utility.ImmersedStatusBarUtils.LIZLLL     // Catch: java.lang.Throwable -> L6a
            java.lang.Object[] r1 = new java.lang.Object[r5]     // Catch: java.lang.Throwable -> L6a
            if (r9 == 0) goto L5a
            r0 = r3
            goto L5b
        L5a:
            r0 = 0
        L5b:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> L6a
            r1[r6] = r0     // Catch: java.lang.Throwable -> L6a
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Throwable -> L6a
            r1[r4] = r0     // Catch: java.lang.Throwable -> L6a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r8, r1)     // Catch: java.lang.Throwable -> L6a
        L6a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ixigua.utility.ImmersedStatusBarUtils.LIZIZ(android.view.Window, boolean):void");
    }

    public static void adjustStatusBarTextColorBasedOnStatusColor(Activity activity, int i) {
        Window window;
        if (activity != null && (window = activity.getWindow()) != null) {
            if (1.0d - ((((Color.red(i) * 0.299d) + (Color.green(i) * 0.587d)) + (Color.blue(i) * 0.114d)) / 255.0d) < 0.22d) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) != null) {
                    SystemUiUtils.appendSystemUiFlags(window, 9216);
                    LIZIZ(window, true);
                    LIZ(window, true);
                    return;
                }
                return;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) == null) {
                return;
            }
            SystemUiUtils.clearSystemUiFlags(window, 8192);
            LIZIZ(window, false);
            LIZ(window, false);
        }
    }

    public static void setStatusBarColorAdjustTextColor(Window window, int i) {
        if (window != null) {
            if (window.getStatusBarColor() != i) {
                window.setStatusBarColor(i);
            }
            if (1.0d - ((((Color.red(i) * 0.299d) + (Color.green(i) * 0.587d)) + (Color.blue(i) * 0.114d)) / 255.0d) < 0.22d) {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) != null) {
                    SystemUiUtils.appendSystemUiFlags(window, 9216);
                    LIZIZ(window, true);
                    LIZ(window, true);
                    return;
                }
                return;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window) == null) {
                return;
            }
            SystemUiUtils.clearSystemUiFlags(window, 8192);
            LIZIZ(window, false);
            LIZ(window, false);
        }
    }
}
