package com.bytedance.common.utility;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Build;
import android.provider.Settings;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.ViewConfiguration;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.util.HoneyCombMR2V13Compat;
import com.bytedance.common.utility.device.SystemPropertiesUtils;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes3.dex */
public final class DeviceUtils {
    public static final Map<String, String> SYSTEM_PROPERTIES_CACHE = new HashMap();
    public static boolean deviceDataHasInit = false;
    public static int displayMetricsHeightPixels = 0;
    public static int displayMetricsWidthPixels = 0;
    public static Boolean isCoolpad = null;
    public static Boolean isEmui = null;
    public static int mIsFoldableScreen = -1;
    public static int sEmuiLevel = -1;
    public static boolean sIsMiui;
    public static boolean sIsMiuiInited;
    public static String sMiuiVersion;
    public static String sName;
    public static int sStatusBarHeight;
    public static String sVersion;

    public static boolean isOppo() {
        return check("OPPO");
    }

    public static boolean isSmartisan() {
        return check("SMARTISAN");
    }

    public static String getManufacturer() {
        String str = Build.MANUFACTURER;
        if (str == null) {
            return "";
        }
        return str.trim();
    }

    public static String getName() throws Throwable {
        if (sName == null) {
            check("");
        }
        return sName;
    }

    public static String getVersion() throws Throwable {
        if (sVersion == null) {
            check("");
        }
        return sVersion;
    }

    public static boolean isFlyme() {
        return Build.DISPLAY.startsWith("Flyme");
    }

    public static boolean isFlyme2() {
        return Build.DISPLAY.startsWith("Flyme 2");
    }

    public static boolean isFlyme4() {
        return Build.DISPLAY.startsWith("Flyme OS 4");
    }

    public static boolean isFlyme5() {
        return Build.DISPLAY.startsWith("Flyme 5");
    }

    public static boolean isFlyme6() {
        return Build.DISPLAY.startsWith("Flyme 6");
    }

    public static boolean isFlyme7() {
        return Build.DISPLAY.startsWith("Flyme 7");
    }

    public static boolean isMiuiV6() {
        initMiuiVersion();
        return "V6".equals(sMiuiVersion);
    }

    public static boolean isMiuiV7() {
        initMiuiVersion();
        return "V7".equals(sMiuiVersion);
    }

    public static boolean isMiuiV8() {
        initMiuiVersion();
        return "V8".equals(sMiuiVersion);
    }

    public static boolean isMiuiV9() {
        initMiuiVersion();
        return "V9".equals(sMiuiVersion);
    }

    public static boolean isOnePlusLOLLIPOP() {
        if (Build.BRAND.equals("ONEPLUS")) {
            return true;
        }
        return false;
    }

    public static boolean isSumsungV5() {
        if (isSamsung()) {
            return true;
        }
        return false;
    }

    public static void initMiuiVersion() {
        if (sMiuiVersion == null) {
            String systemProperty = SystemPropertiesUtils.getSystemProperty("ro.miui.ui.version.name");
            sMiuiVersion = systemProperty;
            if (systemProperty == null) {
                systemProperty = "";
            }
            sMiuiVersion = systemProperty;
        }
    }

    public static boolean isHuawei() {
        String str = Build.MANUFACTURER;
        if (str != null && str.toUpperCase(Locale.getDefault()).contains("HUAWEI")) {
            return true;
        }
        return false;
    }

    public static boolean isMeizu() {
        String str = Build.BRAND;
        if (str == null || str.toLowerCase(Locale.ENGLISH).indexOf("meizu") <= -1) {
            return false;
        }
        return true;
    }

    public static boolean isMeizuMx3() {
        if (isMeizu()) {
            return "mx3".equalsIgnoreCase(Build.DEVICE);
        }
        return false;
    }

    public static boolean isQiku() {
        if (!check("QIKU") && !check("360")) {
            return false;
        }
        return true;
    }

    public static boolean isSamsung() {
        if (!"samsung".equalsIgnoreCase(Build.BRAND) && !"samsung".equalsIgnoreCase(Build.MANUFACTURER)) {
            return false;
        }
        return true;
    }

    public static boolean isSumsungCorePrime() {
        if (isSamsung() && Build.DISPLAY.contains("G3608ZMU1AOA4")) {
            return true;
        }
        return false;
    }

    public static int getEmuiLevel() {
        int i = sEmuiLevel;
        if (i > -1) {
            return i;
        }
        try {
            sEmuiLevel = Integer.parseInt(SystemPropertiesUtils.getSystemProperty("ro.build.hw_emui_api_level"));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.dev30", "getEmuiLevel", "java/lang/Exception", ProfileManager.VERSION);
            sEmuiLevel = 0;
        }
        return sEmuiLevel;
    }

    public static double getEmuiVersion() {
        try {
            String systemProperty = getSystemProperty("ro.build.version.emui");
            return Double.parseDouble(systemProperty.substring(systemProperty.indexOf("_") + 1));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.dev30", "gemuve", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return 4.0d;
        }
    }

    public static boolean isCoolpad() {
        Boolean bool = isCoolpad;
        if (bool != null) {
            return bool.booleanValue();
        }
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str)) {
            isCoolpad = Boolean.valueOf(str.toLowerCase(Locale.getDefault()).contains("coolpad"));
        } else {
            isCoolpad = Boolean.FALSE;
        }
        return isCoolpad.booleanValue();
    }

    public static boolean isFoldableScreen() {
        int i = mIsFoldableScreen;
        if (i > -1) {
            if (i <= 0) {
                return false;
            }
            return true;
        }
        mIsFoldableScreen = 0;
        if (isSamsung() && checkSamsungFoldableList(Build.DEVICE)) {
            mIsFoldableScreen = 1;
        } else if (isHuawei() && checkHuaweiFoldableList(Build.DEVICE)) {
            mIsFoldableScreen = 1;
        }
        if (mIsFoldableScreen <= 0) {
            return false;
        }
        return true;
    }

    public static boolean isHtcOs() {
        String str;
        String str2;
        String str3 = Build.BRAND;
        if (str3 != null && str3.toLowerCase(Locale.getDefault()).contains("htc") && (str = Build.MANUFACTURER) != null && str.toLowerCase(Locale.getDefault()).contains("htc") && (str2 = Build.MODEL) != null && str2.toLowerCase(Locale.getDefault()).contains("htc")) {
            return true;
        }
        return false;
    }

    public static boolean isHuawei_Os_3x() {
        if (!isHuawei()) {
            return false;
        }
        String systemProperty = getSystemProperty("ro.build.version.emui");
        if (!"EmotionUI 3".equals(systemProperty) && !"EmotionUI_3.1".contains(systemProperty) && !"EmotionUI_3.0".contains(systemProperty)) {
            return false;
        }
        return true;
    }

    public static boolean isInstallXposed() throws Exception {
        try {
            throw new Exception("hook");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.dev30", "isInstallXposed", "java/lang/Exception", ProfileManager.VERSION);
            for (StackTraceElement stackTraceElement : e.getStackTrace()) {
                if (stackTraceElement.getClassName().contains("de.robv.android.xposed")) {
                    return true;
                }
            }
            return false;
        }
    }

    public static boolean isLG() {
        String str;
        if (("lge".equalsIgnoreCase(Build.BRAND) || "lge".equalsIgnoreCase(Build.MANUFACTURER)) && (str = Build.MODEL) != null && str.toLowerCase(Locale.getDefault()).contains("lg")) {
            return true;
        }
        return false;
    }

    public static boolean isLenovo() {
        String str = Build.BRAND;
        if (!"lenovo".equalsIgnoreCase(str)) {
            String str2 = Build.MANUFACTURER;
            if (!"lenovo".equalsIgnoreCase(str2) && !"motorola".equalsIgnoreCase(str) && !"motorola".equalsIgnoreCase(str2)) {
                return false;
            }
        }
        return true;
    }

    public static boolean isMiui() {
        if (!sIsMiuiInited) {
            try {
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build") != null) {
                    sIsMiui = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.com.uti1.dev30", "ismiu", "java/lang/Exception", ProfileManager.VERSION);
            }
            sIsMiuiInited = true;
        }
        return sIsMiui;
    }

    public static boolean isSumsungV4_4_4() {
        if (isSamsung()) {
            String str = Build.VERSION.RELEASE;
            if (str.startsWith("4.4.4")) {
                return true;
            }
            if (str.startsWith("4.4.2") && Build.DEVICE.startsWith("klte")) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0055: IF  (r7 I:??[int, boolean, OBJECT, ARRAY, byte, short, char]) == (0 ??[int, boolean, OBJECT, ARRAY, byte, short, char])  -> B:40:? (LINE:327765), block:B:22:0x0055 */
    public static long getTotalMemory() throws IOException {
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        try {
            try {
                bufferedReader = new BufferedReader(new FileReader("/proc/meminfo"), 8192);
                try {
                    long j = Integer.parseInt(bufferedReader.readLine().split("\\s+")[1]) * 1024;
                    try {
                        bufferedReader.close();
                        return j;
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.com.uti1.dev30", "gtotmem2", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return j;
                    }
                } catch (Exception e2) {
                    e = e2;
                    CatcherTrace.reportThrowable(e, "c.b.com.uti1.dev30", "gtotmem2", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            return 0L;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.b.com.uti1.dev30", "gtotmem2", "java/io/IOException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                            return 0L;
                        }
                    }
                    return 0L;
                }
            } catch (Throwable th) {
                if (bufferedReader2 != null) {
                    try {
                        bufferedReader2.close();
                        throw th;
                    } catch (IOException e4) {
                        CatcherTrace.reportThrowable(e4, "c.b.com.uti1.dev30", "gtotmem2", "java/io/IOException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e5) {
            e = e5;
            bufferedReader = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static boolean hasSmartBar() {
        if (!isMeizu()) {
            return false;
        }
        try {
            return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Build").getMethod("hasSmartBar", new Class[0]), null, new Object[0])).booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.dev30", "hasSmartBar", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            String str = Build.DEVICE;
            if (str.equals("mx") || str.equals("m9")) {
                return false;
            }
            return true;
        }
    }

    public static boolean isEmui() {
        Boolean bool = isEmui;
        if (bool != null) {
            return bool.booleanValue();
        }
        boolean z = false;
        try {
            Method declaredMethod = Build.class.getDeclaredMethod("getString", String.class);
            declaredMethod.setAccessible(true);
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{"ro.build.version.emui"});
            if ((objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke instanceof String) && !StringUtils.isEmpty((String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)) {
                if (!"unknown".equals((String) objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke)) {
                    z = true;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.uti1.dev30", "isEmui", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        isEmui = Boolean.valueOf(z);
        return z;
    }

    public static boolean isVivo() {
        String str = Build.BRAND;
        if (!TextUtils.isEmpty(str) && str.toLowerCase(Locale.getDefault()).contains("vivo")) {
            return true;
        }
        String str2 = Build.MODEL;
        if (!TextUtils.isEmpty(str2) && str2.toLowerCase(Locale.getDefault()).contains("vivo")) {
            return true;
        }
        String str3 = Build.MANUFACTURER;
        if (!TextUtils.isEmpty(str3) && str3.toLowerCase(Locale.getDefault()).contains("vivo")) {
            return true;
        }
        return false;
    }

    public static String getSystemProperty(String str) {
        return SystemPropertiesUtils.getSystemProperty(str);
    }

    public static int getEquipmentHeight(Context context) {
        if (!deviceDataHasInit || isFoldableScreenV2(context)) {
            initDeviceData(context);
        }
        return displayMetricsHeightPixels;
    }

    public static int getEquipmentWidth(Context context) {
        if (!deviceDataHasInit || isFoldableScreenV2(context)) {
            initDeviceData(context);
        }
        return displayMetricsWidthPixels;
    }

    public static boolean hasVirtualButtons(Context context) {
        return !ViewConfiguration.get(context).hasPermanentMenuKey();
    }

    public static void setNoScreenCap(Activity activity) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setFlags(activity.getWindow(), 8192, 8192);
    }

    public static boolean checkSamsungFoldableList(String str) {
        if (TextUtils.equals(str, "winner") || TextUtils.equals(str, "zodiac")) {
            return true;
        }
        return false;
    }

    public static String getDeviceType(Context context) {
        String systemPropertyInSp = getSystemPropertyInSp(context, "ro.build.characteristics");
        if (TextUtils.isEmpty(systemPropertyInSp) || !systemPropertyInSp.equals("tablet")) {
            return "phone";
        }
        return systemPropertyInSp;
    }

    public static int getNavigationBarHeight(Context context) {
        if (hasNavBar((Activity) context)) {
            return getInternalDimensionSize(context, "navigation_bar_height");
        }
        return 0;
    }

    public static boolean isPad(Context context) {
        if (context != null && context.getResources() != null && context.getResources().getConfiguration() != null) {
            return "tablet".equals(getDeviceType(context));
        }
        return false;
    }

    public static boolean checkHuaweiFoldableList(String str) {
        if (TextUtils.equals(str, "HWTAH") || TextUtils.equals(str, "unknownRLI") || TextUtils.equals(str, "unknownRHA") || TextUtils.equals(str, "HWTAH-C")) {
            return true;
        }
        return false;
    }

    public static int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int orientation = windowManager.getDefaultDisplay().getOrientation();
        if (orientation != 1 && orientation != 3) {
            return displayMetrics.heightPixels;
        }
        return displayMetrics.widthPixels;
    }

    public static int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int orientation = windowManager.getDefaultDisplay().getOrientation();
        if (orientation != 1 && orientation != 3) {
            return displayMetrics.widthPixels;
        }
        return displayMetrics.heightPixels;
    }

    public static int getStatusBarHeight(Context context) {
        int iDip2Px;
        int i = sStatusBarHeight;
        if (i > 0) {
            return i;
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier <= 0 || (iDip2Px = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier)) == 0) {
            iDip2Px = (int) UIUtils.dip2Px(context, 25.0f);
        }
        sStatusBarHeight = iDip2Px;
        return iDip2Px;
    }

    public static void initDeviceData(Context context) {
        if (context == null) {
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        if (windowManager == null) {
            return;
        }
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        int orientation = windowManager.getDefaultDisplay().getOrientation();
        if (orientation != 1 && orientation != 3) {
            displayMetricsWidthPixels = displayMetrics.widthPixels;
            displayMetricsHeightPixels = displayMetrics.heightPixels;
        } else {
            displayMetricsWidthPixels = displayMetrics.heightPixels;
            displayMetricsHeightPixels = displayMetrics.widthPixels;
        }
        deviceDataHasInit = true;
    }

    public static boolean isFoldableScreenV2(Context context) {
        int i = mIsFoldableScreen;
        if (i > -1) {
            if (i <= 0) {
                return false;
            }
            return true;
        }
        mIsFoldableScreen = 0;
        if (isSamsung() && checkSamsungFoldableList(Build.DEVICE)) {
            mIsFoldableScreen = 1;
        } else if (isHuawei() && (checkHuaweiFoldableList(Build.DEVICE) || isHwFoldableDevice(context))) {
            mIsFoldableScreen = 1;
        }
        if (mIsFoldableScreen <= 0) {
            return false;
        }
        return true;
    }

    public static boolean isHwFoldableDevice(Context context) {
        if (context != null) {
            try {
                if (context.getPackageManager() != null) {
                    if (context.getPackageManager().hasSystemFeature("com.huawei.hardware.sensor.posture")) {
                        return true;
                    }
                    return false;
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.uti1.dev30", "ishwfol6dev", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            }
        }
        return false;
    }

    public static boolean isWifiProxy(Context context) throws NumberFormatException {
        String property = System.getProperty("http.proxyHost");
        String property2 = System.getProperty("http.proxyPort");
        if (property2 == null) {
            property2 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        int i = Integer.parseInt(property2);
        if (!TextUtils.isEmpty(property) && i != -1) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0052: MOVE (r8 I:??[OBJECT, ARRAY]) = (r3 I:??[OBJECT, ARRAY]) (LINE:17104978), block:B:18:0x0052 */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getProp(java.lang.String r9) throws java.lang.Throwable {
        /*
            java.lang.String r7 = "1"
            java.lang.String r6 = "java/io/IOException"
            java.lang.String r5 = "gpro4"
            java.lang.String r4 = "c.b.com.uti1.dev30"
            r8 = 0
            java.lang.Runtime r2 = java.lang.Runtime.getRuntime()     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4b
            java.lang.String r0 = "getprop "
            r1.append(r0)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4b
            r1.append(r9)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4b
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4b
            java.lang.Process r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(r2, r0)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4b
            java.io.BufferedReader r3 = new java.io.BufferedReader     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4b
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4b
            java.io.InputStream r1 = r0.getInputStream()     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4b
            java.lang.String r0 = "UTF-8"
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4b
            r0 = 1024(0x400, float:1.435E-42)
            r3.<init>(r2, r0)     // Catch: java.lang.Throwable -> L49 java.io.IOException -> L4b
            java.lang.String r1 = r3.readLine()     // Catch: java.io.IOException -> L47 java.lang.Throwable -> L51
            r3.close()     // Catch: java.io.IOException -> L47 java.lang.Throwable -> L51
            r3.close()     // Catch: java.io.IOException -> L3e
            goto L46
        L3e:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
            return r1
        L46:
            return r1
        L47:
            r0 = move-exception
            goto L4d
        L49:
            r1 = move-exception
            goto L53
        L4b:
            r0 = move-exception
            r3 = r8
        L4d:
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)     // Catch: java.lang.Throwable -> L51
            goto L61
        L51:
            r1 = move-exception
            r8 = r3
        L53:
            if (r8 == 0) goto L60
            r8.close()     // Catch: java.io.IOException -> L59
            throw r1
        L59:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L60:
            throw r1
        L61:
            if (r3 == 0) goto L6e
            r3.close()     // Catch: java.io.IOException -> L67
            return r8
        L67:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r4, r5, r6, r7)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)
        L6e:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.utility.DeviceUtils.getProp(java.lang.String):java.lang.String");
    }

    public static boolean hasNavBar(Activity activity) {
        if (Settings.Global.getInt(activity.getContentResolver(), "force_fsg_nav_bar", 0) != 0) {
            return false;
        }
        if (isEmui()) {
            if (!isHuawei_Os_3x()) {
                if (Settings.Global.getInt(activity.getContentResolver(), "navigationbar_is_min", 0) != 0) {
                    return false;
                }
            } else if (Settings.System.getInt(activity.getContentResolver(), "navigationbar_is_min", 0) != 0) {
                return false;
            }
        }
        Display defaultDisplay = activity.getWindowManager().getDefaultDisplay();
        DisplayMetrics displayMetrics = new DisplayMetrics();
        defaultDisplay.getRealMetrics(displayMetrics);
        int i = displayMetrics.heightPixels;
        int i2 = displayMetrics.widthPixels;
        DisplayMetrics displayMetrics2 = new DisplayMetrics();
        defaultDisplay.getMetrics(displayMetrics2);
        int i3 = displayMetrics2.heightPixels;
        if (i2 - displayMetrics2.widthPixels <= 0 && i - i3 <= 0) {
            return false;
        }
        return true;
    }

    public static boolean check(String str) throws Throwable {
        String str2 = sName;
        if (str2 != null) {
            return str2.equals(str);
        }
        String prop = getProp("ro.miui.ui.version.name");
        sVersion = prop;
        if (!TextUtils.isEmpty(prop)) {
            sName = "MIUI";
        } else {
            String prop2 = getProp("ro.build.version.emui");
            sVersion = prop2;
            if (!TextUtils.isEmpty(prop2)) {
                sName = "EMUI";
            } else {
                String prop3 = getProp("ro.build.version.opporom");
                sVersion = prop3;
                if (!TextUtils.isEmpty(prop3)) {
                    sName = "OPPO";
                } else {
                    String prop4 = getProp("ro.vivo.os.version");
                    sVersion = prop4;
                    if (!TextUtils.isEmpty(prop4)) {
                        sName = "VIVO";
                    } else {
                        String prop5 = getProp("ro.smartisan.version");
                        sVersion = prop5;
                        if (!TextUtils.isEmpty(prop5)) {
                            sName = "SMARTISAN";
                        } else {
                            String prop6 = getProp("ro.gn.sv.version");
                            sVersion = prop6;
                            if (!TextUtils.isEmpty(prop6)) {
                                sName = "QIONEE";
                            } else {
                                String prop7 = getProp("ro.lenovo.lvp.version");
                                sVersion = prop7;
                                if (!TextUtils.isEmpty(prop7)) {
                                    sName = "LENOVO";
                                } else if (getManufacturer().toLowerCase(Locale.getDefault()).contains("samsung")) {
                                    sName = "samsung";
                                } else if (getManufacturer().toLowerCase(Locale.getDefault()).contains("zte")) {
                                    sName = "zte";
                                } else {
                                    String str3 = Build.DISPLAY;
                                    sVersion = str3;
                                    if (str3.toUpperCase(Locale.getDefault()).contains("FLYME")) {
                                        sName = "FLYME";
                                    } else {
                                        sVersion = "unknown";
                                        sName = Build.MANUFACTURER.toUpperCase(Locale.getDefault());
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        return sName.equals(str);
    }

    public static boolean isLargeScreenPad(Display display, Context context) {
        Point point = new Point();
        HoneyCombMR2V13Compat.getDisplaySize(display, point);
        return isLargeScreenPad(context, point.x, point.y);
    }

    public static int getInternalDimensionSize(Context context, String str) throws Resources.NotFoundException {
        try {
            int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem(), str, "dimen", "android");
            if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier <= 0) {
                return 0;
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            int dimensionPixelSize2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
            if (dimensionPixelSize2 >= dimensionPixelSize) {
                return dimensionPixelSize2;
            }
            return Math.round((dimensionPixelSize * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) / context.getResources().getDisplayMetrics().density);
        } catch (Resources.NotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.uti1.dev30", "gint1dimsi", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
            return 0;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0043 A[Catch: all -> 0x0045, DONT_GENERATE, PHI: r6
      0x0043: PHI (r6v5 java.lang.String) = 
      (r6v1 java.lang.String)
      (r6v2 java.lang.String)
      (r6v3 java.lang.String)
      (r6v4 java.lang.String)
      (r6v4 java.lang.String)
     binds: [B:5:0x000d, B:12:0x0038, B:7:0x0020, B:9:0x002a, B:10:0x002c] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {, blocks: (B:4:0x0003, B:6:0x000f, B:8:0x0022, B:10:0x002c, B:13:0x0043, B:12:0x0038), top: B:18:0x0003, inners: #1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String getSystemPropertyInSp(android.content.Context r7, java.lang.String r8) {
        /*
            java.util.Map<java.lang.String, java.lang.String> r5 = com.bytedance.common.utility.DeviceUtils.SYSTEM_PROPERTIES_CACHE
            monitor-enter(r5)
            java.lang.Object r6 = r5.get(r8)     // Catch: java.lang.Throwable -> L45
            java.lang.String r6 = (java.lang.String) r6     // Catch: java.lang.Throwable -> L45
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r6)     // Catch: java.lang.Throwable -> L45
            if (r0 == 0) goto L43
            java.lang.String r1 = "system_properties_cache"
            r0 = 0
            android.content.SharedPreferences r1 = com.ss.android.ugc.aweme.keva.KevaSpAopHook.getSharedPreferences(r7, r1, r0)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L45
            r0 = 0
            java.lang.String r6 = r1.getString(r8, r0)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L45
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r6)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L45
            if (r0 == 0) goto L43
            java.lang.String r6 = getSystemProperty(r8)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L45
            boolean r0 = com.bytedance.common.utility.StringUtils.isEmpty(r6)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L45
            if (r0 != 0) goto L43
            android.content.SharedPreferences$Editor r0 = r1.edit()     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L45
            r0.putString(r8, r6)     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L45
            r0.apply()     // Catch: java.lang.Exception -> L37 java.lang.Throwable -> L45
            goto L43
        L37:
            r4 = move-exception
            java.lang.String r3 = "c.b.com.uti1.dev30"
            java.lang.String r2 = "gsyspro1insp"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L45
        L43:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L45
            return r6
        L45:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L45
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.utility.DeviceUtils.getSystemPropertyInSp(android.content.Context, java.lang.String):java.lang.String");
    }

    public static void setMiuiStatusBarDarkMode(boolean z, Window window) {
        int i;
        try {
            Class<?> cls = window.getClass();
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.MiuiWindowManager$LayoutParams");
            int i2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName);
            Class<?> cls2 = Integer.TYPE;
            Method method = cls.getMethod("setExtraFlags", cls2, cls2);
            Object[] objArr = new Object[2];
            if (z) {
                i = i2;
            } else {
                i = 0;
            }
            objArr[0] = Integer.valueOf(i);
            objArr[1] = Integer.valueOf(i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, window, objArr);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.uti1.dev30", "semiustabardarmod1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static boolean isLargeScreenPad(Context context, int i, int i2) throws Resources.NotFoundException {
        if (isFoldableScreenV2(context)) {
            return false;
        }
        Resources resources = context.getResources();
        int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.__res_0x7f070847);
        int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.__res_0x7f070846);
        if (i < dimensionPixelSize || i2 < dimensionPixelSize2) {
            return false;
        }
        return true;
    }
}
