package com.bytedance.commerce.base.util;

import android.app.Application;
import android.content.res.Resources;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ScreenUtil {
    public static final ScreenUtil INSTANCE = new ScreenUtil();
    public static int LIZ;
    public static int LIZIZ;

    public final int getScreenHeight() {
        int i = LIZ;
        if (i > 0) {
            return i;
        }
        LIZIZ();
        int i2 = LIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public final int getScreenWidth() {
        int i = LIZIZ;
        if (i > 0) {
            return i;
        }
        LIZIZ();
        int i2 = LIZIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static int LIZ() {
        Resources resources = ApplicationUtil.INSTANCE.getApplication().getResources();
        Intrinsics.checkExpressionValueIsNotNull(resources, "ApplicationUtil.application.resources");
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            return resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        return 0;
    }

    public static void LIZIZ() {
        Application application = ApplicationUtil.INSTANCE.getApplication();
        try {
            Object systemService = application.getSystemService("window");
            if (!(systemService instanceof WindowManager)) {
                systemService = null;
            }
            WindowManager windowManager = (WindowManager) systemService;
            if (windowManager != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                if (defaultDisplay != null) {
                    Point point = new Point();
                    defaultDisplay.getRealSize(point);
                    LIZ = point.y;
                    LIZIZ = point.x;
                    return;
                }
                return;
            }
            Resources resources = application.getResources();
            Intrinsics.checkExpressionValueIsNotNull(resources, "context.resources");
            DisplayMetrics displayMetrics = resources.getDisplayMetrics();
            LIZ = displayMetrics.heightPixels;
            LIZIZ = displayMetrics.widthPixels;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com2.ba.uti.scr49", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0070 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int getNavigationBarHeight() throws android.content.res.Resources.NotFoundException {
        /*
            r9 = this;
            java.lang.String r5 = "1"
            com.bytedance.commerce.base.context.ApplicationUtil r0 = com.bytedance.commerce.base.context.ApplicationUtil.INSTANCE
            android.app.Application r0 = r0.getApplication()
            android.content.res.Resources r2 = r0.getResources()
            java.lang.String r1 = "bool"
            java.lang.String r0 = "config_showNavigationBar"
            java.lang.String r4 = "android"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(r2, r0, r1, r4)
            r8 = 0
            if (r0 <= 0) goto L1e
            boolean r7 = r2.getBoolean(r0)
            goto L1f
        L1e:
            r7 = 0
        L1f:
            java.lang.String r0 = "android.os.SystemProperties"
            java.lang.Class r6 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(r0)     // Catch: java.lang.Exception -> L61
            java.lang.String r2 = "get"
            r3 = 1
            java.lang.Class[] r1 = new java.lang.Class[r3]     // Catch: java.lang.Exception -> L61
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            r1[r8] = r0     // Catch: java.lang.Exception -> L61
            java.lang.reflect.Method r2 = r6.getMethod(r2, r1)     // Catch: java.lang.Exception -> L61
            java.lang.Object[] r1 = new java.lang.Object[r3]     // Catch: java.lang.Exception -> L61
            java.lang.String r0 = "qemu.hw.mainkeys"
            r1[r8] = r0     // Catch: java.lang.Exception -> L61
            java.lang.Object r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(r2, r6, r1)     // Catch: java.lang.Exception -> L61
            boolean r0 = r2 instanceof java.lang.String     // Catch: java.lang.Exception -> L61
            if (r0 != 0) goto L41
            r2 = 0
        L41:
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Exception -> L61
            if (r2 == 0) goto L6e
            int r1 = r2.hashCode()     // Catch: java.lang.Exception -> L61
            r0 = 48
            if (r1 == r0) goto L58
            r0 = 49
            if (r1 != r0) goto L6e
            boolean r0 = r2.equals(r5)     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L6e
            return r8
        L58:
            java.lang.String r0 = "0"
            boolean r0 = r2.equals(r0)     // Catch: java.lang.Exception -> L61
            if (r0 == 0) goto L6e
            goto L71
        L61:
            r3 = move-exception
            java.lang.String r2 = "java/lang/Exception"
            java.lang.String r1 = "c.b.com2.ba.uti.scr49"
            java.lang.String r0 = "chdevhanavbar"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r1, r0, r2, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r3)
        L6e:
            if (r7 != 0) goto L71
            return r8
        L71:
            com.bytedance.commerce.base.context.ApplicationUtil r0 = com.bytedance.commerce.base.context.ApplicationUtil.INSTANCE
            android.app.Application r0 = r0.getApplication()
            android.content.res.Resources r2 = r0.getResources()
            java.lang.String r1 = "navigation_bar_height"
            java.lang.String r0 = "dimen"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(r2, r1, r0, r4)
            if (r0 <= 0) goto L89
            int r8 = r2.getDimensionPixelSize(r0)
        L89:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.commerce.base.util.ScreenUtil.getNavigationBarHeight():int");
    }
}
