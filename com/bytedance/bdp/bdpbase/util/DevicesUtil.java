package com.bytedance.bdp.bdpbase.util;

import android.app.Activity;
import android.content.Context;
import android.os.BatteryManager;
import android.os.Build;
import android.os.LocaleList;
import android.os.PowerManager;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.Window;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.InputStreamReader;
import java.lang.reflect.Method;
import java.util.Locale;

/* loaded from: classes35.dex */
public class DevicesUtil {
    public static String LIZ = null;
    public static String LIZIZ = null;
    public static boolean LIZJ = false;
    public static boolean LIZLLL = false;
    public static int LJ = 0;
    public static int LJFF = 0;
    public static volatile float LJI = -1.0f;
    public static String version;

    /* loaded from: classes4.dex */
    public enum NotchResult {
        RET_FALSE,
        RET_TRUE,
        RET_FAIL
    }

    public static String getPlatform() {
        return "Android";
    }

    public static String getBrand() {
        return Build.BRAND;
    }

    public static String getMiuiVersion() {
        return LIZ;
    }

    public static String getModel() {
        return Build.MODEL;
    }

    public static String getSystem() {
        return Build.VERSION.RELEASE;
    }

    public static boolean isHuawei() {
        String str = Build.MANUFACTURER;
        if (str != null && str.contains("HUAWEI")) {
            return true;
        }
        return false;
    }

    public static boolean isMiui() {
        if (!LIZLLL) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("miui.os.Build");
                LIZJ = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.dev9", "ismiu", "java/lang/Exception", ProfileManager.VERSION);
            }
            LIZLLL = true;
        }
        return LIZJ;
    }

    public static String getLanguage() {
        Locale locale;
        if (Build.VERSION.SDK_INT >= 24) {
            locale = LocaleList.getDefault().get(0);
        } else {
            locale = Locale.getDefault();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(locale.getLanguage());
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(locale.getCountry());
        return StringBuilderCache.release(sb);
    }

    public static boolean isHyperOs() {
        if (LIZIZ == null) {
            try {
                LIZIZ = getProp("ro.mi.os.version.name");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.dev9", "initHyperVersion", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String str = LIZIZ;
            if (str == null) {
                str = "";
            }
            LIZIZ = str;
        }
        String str2 = LIZIZ;
        if (str2 != null && !str2.isEmpty()) {
            return true;
        }
        return false;
    }

    public static boolean isMiuiV12() {
        if (LIZ == null) {
            try {
                LIZ = getProp("ro.miui.ui.version.name");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.dev9", "initMiuiVersion12", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String str = LIZ;
            if (str == null) {
                str = "";
            }
            LIZ = str;
        }
        return "V12".equalsIgnoreCase(LIZ);
    }

    public static int getScreenHeight(Context context) {
        DisplayMetrics displayMetrics = getDisplayMetrics(context);
        if (displayMetrics != null) {
            return displayMetrics.heightPixels;
        }
        return 0;
    }

    public static int getScreenWidth(Context context) {
        DisplayMetrics displayMetrics = getDisplayMetrics(context);
        if (displayMetrics != null) {
            return displayMetrics.widthPixels;
        }
        return 0;
    }

    public static boolean isScreenPortrait(Context context) {
        int screenRotation = getScreenRotation(context);
        if (screenRotation != 0 && screenRotation != 2) {
            return false;
        }
        return true;
    }

    public static int getCurrentBattery(Context context) {
        try {
            return ((BatteryManager) context.getSystemService("batterymanager")).getIntProperty(4);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.dev9", "getCurrentBattery", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public static float getFontSize(Context context) {
        return context.getResources().getConfiguration().fontScale * UIUtils.sp2px(context, 12.0f);
    }

    public static int getRefreshRate(Context context) {
        WindowManager windowManager;
        int i = LJ;
        if (i > 0) {
            return i;
        }
        if (context == null || (windowManager = (WindowManager) context.getSystemService("window")) == null) {
            return 0;
        }
        int refreshRate = (int) windowManager.getDefaultDisplay().getRefreshRate();
        LJ = refreshRate;
        return refreshRate;
    }

    public static int getScreenRotation(Context context) {
        return ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRotation();
    }

    public static boolean isScreenOn(Context context) {
        try {
            return ((PowerManager) context.getSystemService("power")).isInteractive();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.dev9", "isscro", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public static DisplayMetrics getDisplayMetrics(Context context) {
        DisplayMetrics displayMetrics;
        DisplayMetrics displayMetrics2 = null;
        try {
            displayMetrics = new DisplayMetrics();
        } catch (Exception e) {
            e = e;
        }
        try {
            ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getRealMetrics(displayMetrics);
            return displayMetrics;
        } catch (Exception e2) {
            e = e2;
            displayMetrics2 = displayMetrics;
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.dev9", "gdis1met2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return displayMetrics2;
        }
    }

    public static float getPixelRadio(Context context) {
        if (LJI != -1.0f) {
            return LJI;
        }
        try {
            Display defaultDisplay = ((WindowManager) context.getSystemService("window")).getDefaultDisplay();
            if (defaultDisplay != null) {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                defaultDisplay.getMetrics(displayMetrics);
                LJI = displayMetrics.density;
                return LJI;
            }
            return 1.0f;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.dev9", "getPixelRadio", "java/lang/Exception", ProfileManager.VERSION);
            return 1.0f;
        }
    }

    public static String getScreenOrientation(Activity activity) {
        if (activity == null) {
            return "";
        }
        int rotation = activity.getWindowManager().getDefaultDisplay().getRotation();
        if (rotation != 0) {
            if (rotation != 1) {
                if (rotation != 2) {
                    if (rotation != 3) {
                        return "";
                    }
                    return "landscaperight";
                }
                return "portraitupsidedown";
            }
            return "landscapeleft";
        }
        return "portrait";
    }

    public static String getVersion(Context context) {
        if (TextUtils.isEmpty(version) && context != null) {
            try {
                version = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionName;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.dev9", "gve", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return version;
    }

    public static boolean hasNotchInScreen(Context context) {
        boolean zBooleanValue = false;
        try {
            if (isHuawei()) {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass(ClassLoaderUtil.getApplicationClassLoader(), "com.huawei.android.util.HwNotchSizeUtil");
                zBooleanValue = ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass.getMethod("hasNotchInScreen", new Class[0]), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_loadClass, new Object[0])).booleanValue();
                return zBooleanValue;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.dev9", "hasNotchInScreen", "java/lang/Exception", ProfileManager.VERSION);
        }
        return zBooleanValue;
    }

    /* JADX WARN: Not initialized variable reg: 5, insn: 0x004a: MOVE (r6 I:??[OBJECT, ARRAY]) = (r5 I:??[OBJECT, ARRAY]) (LINE:17104970), block:B:17:0x004a */
    public static String getProp(String str) throws Throwable {
        BufferedReader bufferedReader;
        Closeable closeable;
        Closeable closeable2 = null;
        try {
            try {
                Runtime runtime = Runtime.getRuntime();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getprop ");
                sb.append(str);
                bufferedReader = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb)).getInputStream()), 1024);
                try {
                    String line = bufferedReader.readLine();
                    bufferedReader.close();
                    IOUtils.close(bufferedReader);
                    return line;
                } catch (Exception e) {
                    e = e;
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.dev9", "gpro4", "java/lang/Exception", ProfileManager.VERSION);
                    IOUtils.close(bufferedReader);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                closeable2 = closeable;
                IOUtils.close(closeable2);
                throw th;
            }
        } catch (Exception e2) {
            e = e2;
            bufferedReader = null;
        } catch (Throwable th2) {
            th = th2;
            IOUtils.close(closeable2);
            throw th;
        }
    }

    public static int getStatusBarHeight(Context context) {
        int iDip2Px;
        int i = LJFF;
        if (i > 0) {
            return i;
        }
        if (ConcaveScreenUtils.isOVConcaveScreen(context)) {
            int iDip2Px2 = (int) UIUtils.dip2Px(context, 27.0f);
            LJFF = iDip2Px2;
            return iDip2Px2;
        }
        if (ConcaveScreenUtils.isHWConcaveScreen(context)) {
            int hWConcaveScreenHeight = ConcaveScreenUtils.getHWConcaveScreenHeight(context);
            LJFF = hWConcaveScreenHeight;
            return hWConcaveScreenHeight;
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier <= 0 || (iDip2Px = context.getResources().getDimensionPixelOffset(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier)) == 0) {
            iDip2Px = (int) UIUtils.dip2Px(context, 25.0f);
        }
        LJFF = iDip2Px;
        return iDip2Px;
    }

    public static void setFullScreenWindowLayoutInDisplayCutout(Window window) {
        if (window == null) {
            return;
        }
        WindowManager.LayoutParams attributes = window.getAttributes();
        try {
            if (isHuawei()) {
                Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.huawei.android.view.LayoutParamsEx");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("addHwFlags", Integer.TYPE), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(WindowManager.LayoutParams.class).newInstance(attributes), new Object[]{Integer.valueOf(LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP)});
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.bdp.uti.dev9", "setFullScreenWindowLayoutInDisplayCutout", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00bf, code lost:
    
        if (r0 == false) goto L42;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.bdp.bdpbase.util.DevicesUtil.NotchResult tryCheckNotchInScreenInTop(android.app.Activity r9) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.bdpbase.util.DevicesUtil.tryCheckNotchInScreenInTop(android.app.Activity):com.bytedance.bdp.bdpbase.util.DevicesUtil$NotchResult");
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
            CatcherTrace.reportThrowable(th, "c.b.bd.bdp.uti.dev9", "semiustabardarmod1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }
}
