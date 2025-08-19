package com.ss.android.socialbase.appdownloader.util;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppUtils;
import com.ss.android.socialbase.downloader.constants.DownloadConstants;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.io.BufferedReader;
import java.io.InputStreamReader;

/* loaded from: classes3.dex */
public class RomUtils {
    public static String KEY_VERSION_OPPO = "";
    public static String MARKET_PKG_NAME_OPPO = "";
    public static final String[] PACKAGE_INSTALLERS = {"com.google.android.packageinstaller", "com.android.packageinstaller", "com.samsung.android.packageinstaller", "com.miui.packageinstaller"};
    public static String ROM_OPPO;
    public static Boolean isHarmony;
    public static String sMarketPackageName;
    public static String sMiuiVersion;
    public static String sName;
    public static String sPackageInstaller;
    public static String sVersion;

    public static boolean isFlyme() {
        return check("FLYME");
    }

    public static boolean isGionee() {
        return check("QIONEE");
    }

    public static boolean isLenovo() {
        return check("LENOVO");
    }

    public static boolean isMagicui() {
        return check("MAGICUI");
    }

    public static boolean isMiui() {
        return check("MIUI");
    }

    public static boolean isNubia() {
        return check("NUBIA");
    }

    public static boolean isOnePlus() {
        return check("ONEPLUS");
    }

    public static boolean isSamsung() {
        return check("SAMSUNG");
    }

    public static boolean isSmartisan() {
        return check("SMARTISAN");
    }

    public static boolean isVivo() {
        return check("VIVO");
    }

    public static boolean isZTE() {
        return check("ZTE");
    }

    public static String getDisplay() {
        String str = Build.DISPLAY;
        if (str == null) {
            return "";
        }
        return str.trim();
    }

    public static String getManufacturer() {
        String str = Build.MANUFACTURER;
        if (str == null) {
            return "";
        }
        return str.trim();
    }

    public static String getMarketPackageName() {
        if (sMarketPackageName == null) {
            check("");
        }
        return sMarketPackageName;
    }

    public static String getName() {
        if (sName == null) {
            check("");
        }
        return sName;
    }

    public static String getOs() {
        if (isHarmony()) {
            return "harmony";
        }
        return "android";
    }

    public static String getVersion() {
        if (sVersion == null) {
            check("");
        }
        return sVersion;
    }

    public static boolean isMiuiV10() {
        initMiuiVersion();
        return "V10".equals(sMiuiVersion);
    }

    public static boolean isMiuiV11() {
        initMiuiVersion();
        return "V11".equals(sMiuiVersion);
    }

    public static boolean isMiuiV12() {
        initMiuiVersion();
        return "V12".equals(sMiuiVersion);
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

    public static boolean isOppo() {
        ensureOPPO();
        return check(ROM_OPPO);
    }

    public static boolean isEmui() {
        if (!check("EMUI") && !check("MAGICUI")) {
            return false;
        }
        return true;
    }

    public static boolean isHarmony() {
        if (isHarmony == null) {
            isHarmony = Boolean.valueOf(HarmonyUtils.getOsBrand().equals("harmony"));
        }
        return isHarmony.booleanValue();
    }

    public static boolean isQiku() {
        if (!check("QIKU") && !check("360")) {
            return false;
        }
        return true;
    }

    public static boolean aboveMiuiV12() {
        initMiuiVersion();
        if (!isMiui()) {
            return false;
        }
        if (!TextUtils.isEmpty(sMiuiVersion) && "V12".compareTo(sMiuiVersion.toUpperCase()) > 0) {
            return false;
        }
        return true;
    }

    public static void initMiuiVersion() {
        if (sMiuiVersion == null) {
            try {
                sMiuiVersion = getProp("ro.miui.ui.version.name");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.rom4", "initMiuiVersion", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            String str = sMiuiVersion;
            if (str == null) {
                str = "";
            }
            sMiuiVersion = str;
        }
    }

    public static boolean isHonorDevice() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("honor")) {
            String str2 = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith("honor")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static boolean isHuaWeiDevice() {
        String str = Build.BRAND;
        if (TextUtils.isEmpty(str) || !str.toLowerCase().startsWith("huawei")) {
            String str2 = Build.MANUFACTURER;
            if (!TextUtils.isEmpty(str2) && str2.toLowerCase().startsWith("huawei")) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void ensureOPPO() {
        if (TextUtils.isEmpty(ROM_OPPO)) {
            DownloadComponentManager.ensureOPPO();
            ROM_OPPO = DownloadConstants.UPPER_OPPO;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ro.build.version.");
            sb.append(DownloadConstants.LOWER_OPPO);
            sb.append("rom");
            KEY_VERSION_OPPO = StringBuilderCache.release(sb);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("com.");
            sb2.append(DownloadConstants.LOWER_OPPO);
            sb2.append(".market");
            MARKET_PKG_NAME_OPPO = StringBuilderCache.release(sb2);
        }
    }

    public static String getProp(String str) {
        try {
            return getPropByReflect(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.rom4", "gpro4", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return getPropByCmd(str);
        }
    }

    public static String getPropByReflect(String str) {
        return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties").getMethod(FetchV3Method.METHOD_GET, String.class), null, new Object[]{str});
    }

    public static String getSysPackageInstaller(Context context) {
        if (TextUtils.isEmpty(sPackageInstaller)) {
            sPackageInstaller = getValidPackageInstaller(context);
        }
        return sPackageInstaller;
    }

    public static String getPropByCmd(String str) {
        BufferedReader bufferedReader;
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getprop ");
            sb.append(str);
            bufferedReader = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb)).getInputStream()), 1024);
            try {
                String line = bufferedReader.readLine();
                bufferedReader.close();
                DownloadUtils.safeClose(bufferedReader);
                return line;
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.rom4", "getPropByCmd", "java/lang/Throwable", ProfileManager.VERSION);
                    DownloadUtils.safeClose(bufferedReader);
                    return null;
                } catch (Throwable th2) {
                    DownloadUtils.safeClose(bufferedReader);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
    }

    public static String getValidPackageInstaller(Context context) {
        if (context != null) {
            PackageManager packageManager = context.getPackageManager();
            for (String str : PACKAGE_INSTALLERS) {
                if (packageManager != null) {
                    try {
                        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 0) != null) {
                            AppDownloadUtils.addStats("getValidPackageInstaller_1", "Get:" + str);
                            return str;
                        }
                        continue;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.rom4", "getValidPackageInstaller", "java/lang/Exception", ProfileManager.VERSION);
                        AppDownloadUtils.addStats("getValidPackageInstaller_2", "Error:" + e);
                    }
                }
            }
        }
        AppDownloadUtils.addStats("getValidPackageInstaller_3", "Not get");
        return null;
    }

    public static boolean check(String str) {
        String str2;
        ensureOPPO();
        String str3 = sName;
        if (str3 != null) {
            return str3.equals(str);
        }
        String prop = getProp("ro.miui.ui.version.name");
        sVersion = prop;
        if (!TextUtils.isEmpty(prop)) {
            sName = "MIUI";
            sMarketPackageName = "com.xiaomi.market";
            sMiuiVersion = sVersion;
        } else {
            String prop2 = getProp("ro.build.version.emui");
            sVersion = prop2;
            if (!TextUtils.isEmpty(prop2)) {
                if (isHonorDevice()) {
                    str2 = "MAGICUI";
                } else {
                    str2 = "EMUI";
                }
                sName = str2;
                if (TextUtils.equals(str2, "MAGICUI")) {
                    sMarketPackageName = "com.hihonor.appmarket";
                } else {
                    sMarketPackageName = "com.huawei.appmarket";
                }
            } else {
                String prop3 = getProp("ro.build.version.magic");
                sVersion = prop3;
                if (!TextUtils.isEmpty(prop3)) {
                    sName = "MAGICUI";
                    sMarketPackageName = "com.hihonor.appmarket";
                } else {
                    String prop4 = getProp(KEY_VERSION_OPPO);
                    sVersion = prop4;
                    if (!TextUtils.isEmpty(prop4)) {
                        sName = ROM_OPPO;
                        if (AppUtils.getAppVersionCode(MARKET_PKG_NAME_OPPO) > -1) {
                            sMarketPackageName = MARKET_PKG_NAME_OPPO;
                        } else {
                            sMarketPackageName = "com.heytap.market";
                        }
                    } else {
                        String prop5 = getProp("ro.vivo.os.version");
                        sVersion = prop5;
                        if (!TextUtils.isEmpty(prop5)) {
                            sName = "VIVO";
                            sMarketPackageName = "com.bbk.appstore";
                        } else {
                            String prop6 = getProp("ro.smartisan.version");
                            sVersion = prop6;
                            if (!TextUtils.isEmpty(prop6)) {
                                sName = "SMARTISAN";
                                sMarketPackageName = "com.smartisanos.appstore";
                            } else {
                                String prop7 = getProp("ro.gn.sv.version");
                                sVersion = prop7;
                                if (!TextUtils.isEmpty(prop7)) {
                                    sName = "QIONEE";
                                    sMarketPackageName = "com.gionee.aora.market";
                                } else {
                                    String prop8 = getProp("ro.lenovo.lvp.version");
                                    sVersion = prop8;
                                    if (!TextUtils.isEmpty(prop8)) {
                                        sName = "LENOVO";
                                        sMarketPackageName = "com.lenovo.leos.appstore";
                                    } else if (getManufacturer().toUpperCase().contains("SAMSUNG")) {
                                        sName = "SAMSUNG";
                                        sMarketPackageName = "com.sec.android.app.samsungapps";
                                    } else if (getManufacturer().toUpperCase().contains("ZTE")) {
                                        sName = "ZTE";
                                        sMarketPackageName = "zte.com.market";
                                    } else if (getManufacturer().toUpperCase().contains("NUBIA")) {
                                        sName = "NUBIA";
                                        sMarketPackageName = "cn.nubia.neostore";
                                    } else if (getDisplay().toUpperCase().contains("FLYME")) {
                                        sName = "FLYME";
                                        sMarketPackageName = "com.meizu.mstore";
                                        sVersion = getDisplay();
                                    } else if (getManufacturer().toUpperCase().contains("ONEPLUS")) {
                                        sName = "ONEPLUS";
                                        sVersion = getProp("ro.rom.version");
                                        if (AppUtils.getAppVersionCode(MARKET_PKG_NAME_OPPO) > -1) {
                                            sMarketPackageName = MARKET_PKG_NAME_OPPO;
                                        } else {
                                            sMarketPackageName = "com.heytap.market";
                                        }
                                    } else {
                                        sName = getManufacturer().toUpperCase();
                                        sMarketPackageName = "";
                                        sVersion = "";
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
}
