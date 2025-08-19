package com.ss.android.socialbase.appdownloader.util.package_info;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.io.File;

/* loaded from: classes3.dex */
public class PackageInfoUtilsImpl {
    /* renamed from: com_ss_android_socialbase_appdownloader_util_package_info_PackageInfoUtilsImpl_-319795776_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static void m795xe723fada(PackageInfo packageInfo, String str) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            packageInfo.packageName = str;
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            packageInfo.packageName = str;
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-319795776);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            resultPreInvoke.getReturnValue();
        } else {
            packageInfo.packageName = str;
            heliosApiHook.postInvoke(101321, "android/content/pm/PackageInfo", "packageName", packageInfo, objArr, null, extraInfo, true);
        }
    }

    public static String getPackage(int i) {
        return (i >>> 24) == 1 ? "android:" : "";
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00bc, code lost:
    
        r18 = r7.getInputStream(r12);
        r13 = null;
     */
    /* JADX WARN: Removed duplicated region for block: B:171:0x00d5 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:181:0x01b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.pm.PackageInfo getPackageInfo(java.io.File r18) {
        /*
            Method dump skipped, instructions count: 558
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.util.package_info.PackageInfoUtilsImpl.getPackageInfo(java.io.File):android.content.pm.PackageInfo");
    }

    public static String getAttributeValue(AXmlResourceParser aXmlResourceParser, int i) {
        int attributeValueType = aXmlResourceParser.getAttributeValueType(i);
        int attributeValueData = aXmlResourceParser.getAttributeValueData(i);
        if (attributeValueType == 3) {
            return aXmlResourceParser.getAttributeValue(i);
        }
        if (attributeValueType == 2) {
            return String.format("?%s%08X", getPackage(attributeValueData), Integer.valueOf(attributeValueData));
        }
        if (attributeValueType >= 16 && attributeValueType <= 31) {
            return String.valueOf(attributeValueData);
        }
        return String.format("<0x%X, type 0x%02X>", Integer.valueOf(attributeValueData), Integer.valueOf(attributeValueType));
    }

    public static String getAppNameByPackageInfo(Context context, PackageInfo packageInfo, String str) {
        ApplicationInfo applicationInfo;
        if (packageInfo != null && (applicationInfo = packageInfo.applicationInfo) != null) {
            applicationInfo.sourceDir = str;
            applicationInfo.publicSourceDir = str;
            try {
                return applicationInfo.loadLabel(context.getPackageManager()).toString();
            } catch (OutOfMemoryError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.pac4.PackageInfoUtilsImpl", "getAppNameByPackageInfo", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                Logger.globalError("PackageInfoUtilsImpl", "getAppNameByPackageInfo", " Error:" + e);
                return null;
            }
        }
        return null;
    }

    public static PackageInfo getPackageInfoByPackageManager(Context context, File file, int i) {
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                Logger.globalError("PackageInfoUtilsImpl", "getPackageInfoByPackageManager", "PackageManager is null");
                AppDownloadUtils.addStats("getPackageInfoByPackageManager_1", "PackageManager is null");
                return null;
            }
            PackageInfo packageArchiveInfo = packageManager.getPackageArchiveInfo(file.getPath(), i);
            AppDownloadUtils.addStats("getPackageInfoByPackageManager_2", AppDownloadUtils.getPackageInfoLog(packageArchiveInfo));
            return packageArchiveInfo;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.pac4.PackageInfoUtilsImpl", "getPackageInfoByPackageManager", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.globalError("PackageInfoUtilsImpl", "getPackageInfoByPackageManager", "Error:" + th);
            AppDownloadUtils.addStats("getPackageInfoByPackageManager_3", "Error:" + th);
            return null;
        }
    }

    public static PackageInfo getPackageInfo(Context context, File file, int i) {
        String absolutePath;
        PackageInfo packageInfoByPackageManager;
        StringBuilder sb = new StringBuilder("ApkFile:");
        if (file != null) {
            absolutePath = file.getAbsolutePath();
        } else {
            absolutePath = "null";
        }
        sb.append(absolutePath);
        AppDownloadUtils.addStats("getPackageInfo_1", sb.toString());
        int iOptInt = DownloadSetting.obtainGlobal().optInt("parse_package_info_by_read_file_mode");
        if (iOptInt == 1) {
            try {
                PackageInfo packageInfo = getPackageInfo(file);
                AppDownloadUtils.addStats("getPackageInfo_2", AppDownloadUtils.getPackageInfoLog(packageInfo));
                return packageInfo;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.uti.pac4.PackageInfoUtilsImpl", "gpaci", "java/lang/Throwable", ProfileManager.VERSION);
                AppDownloadUtils.addStats("getPackageInfo_3", "Error:" + th);
                return null;
            }
        }
        if (iOptInt == 2) {
            try {
                AppDownloadUtils.addStats("getPackageInfo_4", AppDownloadUtils.getPackageInfoLog(getPackageInfo(file)));
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.soc26.app16.uti.pac4.PackageInfoUtilsImpl", "gpaci", "java/lang/Throwable", ProfileManager.VERSION);
                AppDownloadUtils.addStats("getPackageInfo_5", "packageInfo:" + th2);
                PackageInfo packageInfoByPackageManager2 = getPackageInfoByPackageManager(context, file, i);
                AppDownloadUtils.addStats("getPackageInfo_6", AppDownloadUtils.getPackageInfoLog(packageInfoByPackageManager2));
                return packageInfoByPackageManager2;
            }
        }
        if (Build.VERSION.SDK_INT <= 29) {
            try {
                packageInfoByPackageManager = getPackageInfo(file);
                AppDownloadUtils.addStats("getPackageInfo_7", AppDownloadUtils.getPackageInfoLog(packageInfoByPackageManager));
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.soc26.app16.uti.pac4.PackageInfoUtilsImpl", "gpaci", "java/lang/Throwable", ProfileManager.VERSION);
                AppDownloadUtils.addStats("getPackageInfo_8", "Error:" + th3);
                packageInfoByPackageManager = getPackageInfoByPackageManager(context, file, i);
                AppDownloadUtils.addStats("getPackageInfo_9", AppDownloadUtils.getPackageInfoLog(packageInfoByPackageManager));
            }
        } else {
            packageInfoByPackageManager = getPackageInfoByPackageManager(context, file, i);
            AppDownloadUtils.addStats("getPackageInfo_10", AppDownloadUtils.getPackageInfoLog(packageInfoByPackageManager));
            if (packageInfoByPackageManager == null) {
                try {
                    packageInfoByPackageManager = getPackageInfo(file);
                    AppDownloadUtils.addStats("getPackageInfo_11", AppDownloadUtils.getPackageInfoLog(packageInfoByPackageManager));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.pac4.PackageInfoUtilsImpl", "gpaci", "java/lang/Exception", ProfileManager.VERSION);
                    AppDownloadUtils.addStats("getPackageInfo_12", "Error:" + e);
                }
            }
        }
        AppDownloadUtils.addStats("getPackageInfo_13", AppDownloadUtils.getPackageInfoLog(packageInfoByPackageManager));
        return packageInfoByPackageManager;
    }
}
