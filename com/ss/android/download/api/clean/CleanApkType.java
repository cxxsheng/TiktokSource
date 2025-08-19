package com.ss.android.download.api.clean;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.appdownloader.util.package_info.PackageInfoUtils;
import java.io.File;

/* loaded from: classes41.dex */
public class CleanApkType extends CleanType {
    public static String com_ss_android_download_api_clean_CleanApkType_133566771_android_content_pm_PackageInfo_packageName(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(133566771);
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

    @Override // com.ss.android.download.api.clean.CleanFolder, com.ss.android.download.api.clean.CleanFile
    public String getClassifyType() {
        return "clean_apk_type";
    }

    public void addCleanItem(Context context, CleanFile cleanFile) {
        if (cleanFile != null && context != null) {
            ApkCleanFile apkCleanFile = new ApkCleanFile();
            apkCleanFile.setFolderName(cleanFile.getFolderName());
            apkCleanFile.setName(cleanFile.getName());
            apkCleanFile.setAbsolutePath(cleanFile.getAbsolutePath());
            try {
                PackageInfo packageInfo = PackageInfoUtils.getPackageInfo(context, new File(cleanFile.getAbsolutePath()), 0);
                if (packageInfo != null && !TextUtils.isEmpty(com_ss_android_download_api_clean_CleanApkType_133566771_android_content_pm_PackageInfo_packageName(packageInfo))) {
                    ApkInfo apkInfo = new ApkInfo();
                    apkInfo.setAppName(cleanFile.getName());
                    apkInfo.setPackageName(com_ss_android_download_api_clean_CleanApkType_133566771_android_content_pm_PackageInfo_packageName(packageInfo));
                    apkInfo.setVersion(packageInfo.versionName);
                    apkCleanFile.setApkInfo(apkInfo);
                    boolean zAddCleanFile = apkCleanFile.addCleanFile(cleanFile);
                    apkCleanFile.setParent(this);
                    if (zAddCleanFile) {
                        this.cleanFolders.add(apkCleanFile);
                        this.size += cleanFile.getSize();
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.do.api.cle.CleanApkType", "addCleanItem", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }
}
