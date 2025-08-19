package com.ttnet.org.chromium.base;

import android.app.UiModeManager;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.compat.ApiHelperForP;
import com.ttnet.org.chromium.build.BuildConfig;
import java.util.Locale;

/* loaded from: classes3.dex */
public class BuildInfo {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public static ApplicationInfo sBrowserApplicationInfo;
    public static PackageInfo sBrowserPackageInfo;
    public static String sFirebaseAppId = "";
    public static boolean sInitialized;
    public String abiString;
    public String androidBuildFingerprint;
    public String hostPackageLabel;
    public long hostVersionCode;
    public String installerPackageName;
    public boolean isAutomotive;
    public boolean isTV;
    public String packageName;
    public String resourcesVersion;
    public long versionCode;
    public String versionName;
    public String gmsVersionCode = "";
    public String customThemes = "";

    public static class Holder {
        public static BuildInfo sInstance = new BuildInfo();
    }

    public static String com_ttnet_org_chromium_base_BuildInfo_2130313907_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(2130313907);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String str = packageInfo.packageName;
        heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, str, extraInfo, true);
        return str;
    }

    public static String getFirebaseAppId() {
        return sFirebaseAppId;
    }

    public static BuildInfo getInstance() {
        return Holder.sInstance;
    }

    public ApplicationInfo getBrowserApplicationInfo() {
        return sBrowserApplicationInfo;
    }

    public static String[] getAll() {
        return getInstance().getAllProperties();
    }

    public static boolean isAtLeastT() {
        if (Build.VERSION.SDK_INT >= 32 && isAtLeastPreReleaseCodename("Tiramisu", Build.VERSION.CODENAME)) {
            return true;
        }
        return false;
    }

    public static boolean isDebugAndroid() {
        String str = Build.TYPE;
        if (!"eng".equals(str) && !"userdebug".equals(str)) {
            return false;
        }
        return true;
    }

    public static boolean targetsAtLeastT() {
        if (ContextUtils.getApplicationContext().getApplicationInfo().targetSdkVersion >= 33) {
            return true;
        }
        return false;
    }

    public BuildInfo() {
        this.hostPackageLabel = "";
        this.packageName = "";
        this.versionName = "";
        this.installerPackageName = "";
        this.abiString = "";
        this.androidBuildFingerprint = "";
        this.resourcesVersion = "";
        sInitialized = true;
        try {
            Context applicationContext = ContextUtils.getApplicationContext();
            String packageName = applicationContext.getPackageName();
            PackageManager packageManager = applicationContext.getPackageManager();
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, packageName, 0);
            long jPackageVersionCode = packageVersionCode(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo);
            this.hostVersionCode = jPackageVersionCode;
            PackageInfo packageInfo = sBrowserPackageInfo;
            if (packageInfo != null) {
                this.packageName = com_ttnet_org_chromium_base_BuildInfo_2130313907_android_content_pm_PackageInfo_packageName(packageInfo);
                this.versionCode = packageVersionCode(sBrowserPackageInfo);
                this.versionName = nullToEmpty(sBrowserPackageInfo.versionName);
                sBrowserApplicationInfo = sBrowserPackageInfo.applicationInfo;
                sBrowserPackageInfo = null;
            } else {
                this.packageName = packageName;
                this.versionCode = jPackageVersionCode;
                this.versionName = nullToEmpty(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName);
                sBrowserApplicationInfo = applicationContext.getApplicationInfo();
            }
            this.hostPackageLabel = nullToEmpty(packageManager.getApplicationLabel(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo));
            this.installerPackageName = nullToEmpty(packageManager.getInstallerPackageName(this.packageName));
            String string = "Not Enabled";
            if (BuildConfig.R_STRING_PRODUCT_VERSION != 0) {
                try {
                    string = ContextUtils.getApplicationContext().getString(BuildConfig.R_STRING_PRODUCT_VERSION);
                } catch (Exception unused) {
                    string = "Not found";
                }
            }
            this.resourcesVersion = string;
            this.abiString = TextUtils.join(", ", Build.SUPPORTED_ABIS);
            String str = Build.FINGERPRINT;
            this.androidBuildFingerprint = str.substring(0, Math.min(str.length(), 128));
            UiModeManager uiModeManager = (UiModeManager) applicationContext.getSystemService("uimode");
            this.isTV = uiModeManager != null && uiModeManager.getCurrentModeType() == 4;
            this.isAutomotive = applicationContext.getPackageManager().hasSystemFeature("android.hardware.type.automotive");
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("NameNotFoundException: ");
            sb.append(e);
            Log.e("BuildInfo", StringBuilderCache.release(sb), new Object[0]);
        }
    }

    public String[] getAllProperties() {
        String str;
        String str2;
        String str3;
        String packageName = ContextUtils.getApplicationContext().getPackageName();
        String[] strArr = new String[28];
        strArr[0] = Build.BRAND;
        strArr[1] = Build.DEVICE;
        strArr[2] = Build.ID;
        strArr[3] = Build.MANUFACTURER;
        strArr[4] = Build.MODEL;
        strArr[5] = String.valueOf(Build.VERSION.SDK_INT);
        strArr[6] = Build.TYPE;
        strArr[7] = Build.BOARD;
        strArr[8] = packageName;
        strArr[9] = String.valueOf(this.hostVersionCode);
        strArr[10] = this.hostPackageLabel;
        strArr[11] = this.packageName;
        strArr[12] = String.valueOf(this.versionCode);
        strArr[13] = this.versionName;
        strArr[14] = this.androidBuildFingerprint;
        strArr[15] = this.gmsVersionCode;
        strArr[16] = this.installerPackageName;
        strArr[17] = this.abiString;
        strArr[18] = sFirebaseAppId;
        strArr[19] = this.customThemes;
        strArr[20] = this.resourcesVersion;
        strArr[21] = String.valueOf(ContextUtils.getApplicationContext().getApplicationInfo().targetSdkVersion);
        boolean zIsDebugAndroid = isDebugAndroid();
        String str4 = ProfileManager.VERSION;
        if (!zIsDebugAndroid) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        strArr[22] = str;
        if (!this.isTV) {
            str2 = "0";
        } else {
            str2 = ProfileManager.VERSION;
        }
        strArr[23] = str2;
        strArr[24] = Build.VERSION.INCREMENTAL;
        strArr[25] = Build.HARDWARE;
        if (!isAtLeastT()) {
            str3 = "0";
        } else {
            str3 = ProfileManager.VERSION;
        }
        strArr[26] = str3;
        if (!this.isAutomotive) {
            str4 = "0";
        }
        strArr[27] = str4;
        return strArr;
    }

    public static void setBrowserPackageInfo(PackageInfo packageInfo) {
        sBrowserPackageInfo = packageInfo;
    }

    public static void setFirebaseAppId(String str) {
        sFirebaseAppId = str;
    }

    public static String nullToEmpty(CharSequence charSequence) {
        if (charSequence == null) {
            return "";
        }
        return charSequence.toString();
    }

    public static long packageVersionCode(PackageInfo packageInfo) {
        if (Build.VERSION.SDK_INT >= 28) {
            return ApiHelperForP.getLongVersionCode(packageInfo);
        }
        return packageInfo.versionCode;
    }

    public static boolean isAtLeastPreReleaseCodename(String str, String str2) {
        if ("REL".equals(str2)) {
            return false;
        }
        Locale locale = Locale.ROOT;
        if (str2.toUpperCase(locale).compareTo(str.toUpperCase(locale)) < 0) {
            return false;
        }
        return true;
    }
}
