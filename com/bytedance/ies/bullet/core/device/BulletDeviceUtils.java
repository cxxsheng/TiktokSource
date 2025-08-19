package com.bytedance.ies.bullet.core.device;

import X.C10MN;
import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ConfigurationInfo;
import android.graphics.Point;
import android.os.Build;
import android.os.LocaleList;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.android.anniex.base.depend.DeviceDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.AbiUtil;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.settings.CommonConfig;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletDeviceUtils {
    public static final BulletDeviceUtils INSTANCE = new BulletDeviceUtils();
    public static final List<String> LIZ = CollectionsKt__CollectionsJVMKt.listOf("PFJM10");
    public static boolean LIZIZ;
    public static float LIZJ;
    public static int LIZLLL;

    public final String getModel() {
        String MODEL = Build.MODEL;
        Intrinsics.checkNotNullExpressionValue(MODEL, "MODEL");
        return MODEL;
    }

    public static String LJ() {
        Locale locale;
        if (Build.VERSION.SDK_INT >= 24) {
            locale = LocaleList.getDefault().get(0);
        } else {
            locale = Locale.getDefault();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(locale.getLanguage());
        sb.append('-');
        sb.append(locale.getCountry());
        return StringBuilderCache.release(sb);
    }

    public final boolean is32() {
        try {
            String hostAbi = AbiUtil.getHostAbi();
            Intrinsics.checkNotNullExpressionValue(hostAbi, "getHostAbi()");
            if (TextUtils.isEmpty(hostAbi)) {
                return false;
            }
            if (Intrinsics.areEqual("arm64-v8a", AbiUtil.getHostAbi())) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.dev.bul3", "is3", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public static Display LIZJ(Context context) {
        WindowManager windowManager;
        Intrinsics.checkNotNullParameter(context, "context");
        if (context instanceof Activity) {
            windowManager = ((Activity) context).getWindowManager();
        } else {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            windowManager = (WindowManager) systemService;
        }
        if (windowManager != null) {
            return windowManager.getDefaultDisplay();
        }
        return null;
    }

    public final int getScreenWidth(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Display displayLIZJ = LIZJ(context);
        int i = 0;
        if (displayLIZJ == null) {
            return 0;
        }
        try {
            Point point = new Point();
            displayLIZJ.getSize(point);
            i = point.x;
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.dev.bul3", "gscrwid1", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return i;
        }
    }

    public static float LIZIZ(Context context) {
        Object objCreateFailure;
        float f;
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (LIZIZ) {
                f = LIZJ;
            } else {
                f = context.getResources().getDisplayMetrics().density;
            }
            objCreateFailure = Float.valueOf(f);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.co.dev.bul3", "gden", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Float f2 = (Float) objCreateFailure;
        if (f2 != null) {
            return f2.floatValue();
        }
        return 0.0f;
    }

    public static int LIZLLL(Context context) {
        Object objCreateFailure;
        try {
            Intrinsics.checkNotNull(context);
            Object systemService = context.getSystemService("activity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.app.ActivityManager");
            ConfigurationInfo deviceConfigurationInfo = ((ActivityManager) systemService).getDeviceConfigurationInfo();
            Intrinsics.checkNotNull(deviceConfigurationInfo);
            objCreateFailure = Integer.valueOf(deviceConfigurationInfo.reqGlEsVersion);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.co.dev.bul3", "gglesve", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    public static Pair LJFF(Context context) {
        WindowManager windowManager;
        Display defaultDisplay;
        Intrinsics.checkNotNullParameter(context, "context");
        Object obj = null;
        try {
            Object systemService = context.getSystemService("window");
            if (systemService != null && (systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null && (defaultDisplay = windowManager.getDefaultDisplay()) != null) {
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                return new Pair(Integer.valueOf(point.x), Integer.valueOf(point.y));
            }
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            return new Pair(Integer.valueOf(displayMetrics.widthPixels), Integer.valueOf(displayMetrics.heightPixels));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.bul.co.dev.bul3", "gscri", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj = objCreateFailure;
            }
            return (Pair) obj;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIIIIZZ(android.content.Context r11) {
        /*
            com.bytedance.android.anniex.base.depend.ApplicationDepend r0 = com.bytedance.android.anniex.base.depend.AnnieXRuntime.LIZ()
            boolean r0 = r0.LJI()
            r2 = 0
            if (r0 == 0) goto Lc
            return r2
        Lc:
            if (r11 == 0) goto L79
            java.lang.String r0 = "accessibility"
            java.lang.Object r8 = r11.getSystemService(r0)
            if (r8 == 0) goto L79
            boolean r0 = r8 instanceof android.view.accessibility.AccessibilityManager
            if (r0 == 0) goto L79
            android.view.accessibility.AccessibilityManager r8 = (android.view.accessibility.AccessibilityManager) r8
            if (r8 == 0) goto L79
            r1 = 101307(0x18bbb, float:1.41961E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8)
            r3 = 1
            if (r0 != 0) goto L74
            java.lang.Object[] r9 = new java.lang.Object[r3]
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r9[r2] = r0
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r1, r8, r9)
            if (r0 != 0) goto L74
            com.bytedance.helios.statichook.api.HeliosApiHook r4 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r4.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r11 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "(I)Ljava/util/List;"
            r11.<init>(r2, r0)
            r0 = -756075004(0xffffffffd2ef3604, float:-5.13701708E11)
            r11.setHashTokenValue(r0)
            r11.psm = r2
            r5 = 101307(0x18bbb, float:1.41961E-40)
            java.lang.String r6 = "android/view/accessibility/AccessibilityManager"
            java.lang.String r7 = "getEnabledAccessibilityServiceList"
            java.lang.String r10 = "java.util.List"
            com.bytedance.helios.statichook.api.Result r1 = r4.preInvoke(r5, r6, r7, r8, r9, r10, r11)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L74
            java.lang.Object r0 = r1.getReturnValue()
            java.util.List r0 = (java.util.List) r0
        L63:
            if (r0 == 0) goto L79
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L79
            boolean r0 = r8.isTouchExplorationEnabled()
            if (r0 == 0) goto L79
            return r3
        L74:
            java.util.List r0 = r8.getEnabledAccessibilityServiceList(r3)
            goto L63
        L79:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.core.device.BulletDeviceUtils.LJIIIIZZ(android.content.Context):boolean");
    }

    public final int getScreenHeight(Context context) {
        CommonConfig commonConfig;
        Intrinsics.checkNotNullParameter(context, "context");
        Display displayLIZJ = LIZJ(context);
        int i = 0;
        if (displayLIZJ == null) {
            return 0;
        }
        try {
            Point point = new Point();
            IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
            if (iBulletSettingsService != null && (commonConfig = (CommonConfig) iBulletSettingsService.obtainSettings(CommonConfig.class)) != null && Intrinsics.areEqual(commonConfig.LLJLLIL(), Boolean.TRUE)) {
                displayLIZJ.getRealSize(point);
                BulletLogger.INSTANCE.printLog("use real size for screenHeight in global props", LogLevel.I, "");
            } else {
                displayLIZJ.getSize(point);
                BulletLogger.INSTANCE.printLog("use size for screenHeight in global props", LogLevel.I, "");
            }
            i = point.y;
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.bul.co.dev.bul3", "gscrhe", "java/lang/Exception", ProfileManager.VERSION);
            e.getMessage();
            return i;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJII(android.content.Context r12) {
        /*
            Method dump skipped, instructions count: 382
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.bullet.core.device.BulletDeviceUtils.LJII(android.content.Context):int");
    }

    public static float LIZ(Context context, float f) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (f * LIZIZ(context)) + 0.5f;
    }

    public static int LJIIIZ(Context context, double d) {
        Intrinsics.checkNotNullParameter(context, "context");
        return (int) ((d / LIZIZ(context)) + 0.5f);
    }

    public static Map LJI(int i, Context context) {
        String str;
        Object obj;
        if (context == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (i == 2) {
            str = "landscape";
        } else {
            str = "portrait";
        }
        linkedHashMap.put("screenOrientation", str);
        if (AnnieXRuntime.LIZIZ().LJ()) {
            String strLIZJ = AnnieXRuntime.LIZIZ().LIZJ();
            if (strLIZJ.length() > 0) {
                linkedHashMap.put("screenFoldState", strLIZJ);
            }
            String strLIZLLL = AnnieXRuntime.LIZIZ().LIZLLL();
            if (strLIZLLL.length() > 0) {
                linkedHashMap.put("screenFoldType", strLIZLLL);
            }
        }
        INSTANCE.getClass();
        if (LJFF(context) != null) {
            linkedHashMap.put("screenWidth", Integer.valueOf(LJIIIZ(context, ((Number) r3.getFirst()).intValue())));
            linkedHashMap.put("screenHeight", Integer.valueOf(LJIIIZ(context, ((Number) r3.getSecond()).intValue())));
        }
        Map<String, Object> containerProps = PropsUtilsKt.getContainerProps(context);
        if (containerProps != null) {
            linkedHashMap.putAll(containerProps);
        }
        Map<String, Object> pageCommonProps = PropsUtilsKt.getPageCommonProps(context);
        Object obj2 = pageCommonProps.get("contentWidth");
        if (obj2 != null) {
            linkedHashMap.put("contentWidth", obj2);
        }
        Object obj3 = pageCommonProps.get("contentHeight");
        if (obj3 != null) {
            linkedHashMap.put("contentHeight", obj3);
        }
        DeviceDepend deviceDependLIZIZ = AnnieXRuntime.LIZIZ();
        deviceDependLIZIZ.getClass();
        if ((deviceDependLIZIZ instanceof C10MN) && AnnieXRuntime.LIZIZ().LIZIZ().length() > 0 && (obj = pageCommonProps.get(AnnieXRuntime.LIZIZ().LIZIZ())) != null) {
            linkedHashMap.put(AnnieXRuntime.LIZIZ().LIZIZ(), obj);
        }
        return linkedHashMap;
    }
}
