package com.ss.android.downloadlib.addownload.model;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes35.dex */
public class InstalledAppManager {
    public static volatile InstalledAppManager sInstance;
    public final LinkedList<AppInfo> mApkList = new LinkedList<>();
    public static final String[] PKG_NAME_FUZZY_MATCH_EXCLUDES = {"com", "android", "ss"};
    public static final int[] INSTALL_FINISH_HIJACK_ERROR_CODES = {3101, 3102, 3103, 3201, 3202, 3203};

    /* renamed from: com_ss_android_downloadlib_addownload_model_InstalledAppManager_-786346232_android_content_pm_PackageInfo_packageName, reason: not valid java name */
    public static String m770x15a2fea5(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101321, packageInfo)) {
            return packageInfo.packageName;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101321, packageInfo, objArr)) {
            return packageInfo.packageName;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "Ljava/lang/String;");
        extraInfo.setHashTokenValue(-786346232);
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

    public static InstalledAppManager getInstance() {
        if (sInstance == null) {
            synchronized (InstalledAppManager.class) {
                if (sInstance == null) {
                    sInstance = new InstalledAppManager();
                }
            }
        }
        return sInstance;
    }

    public AppInfo peek() {
        AppInfo appInfoPeek;
        checkExpireTime();
        synchronized (this.mApkList) {
            appInfoPeek = this.mApkList.peek();
        }
        return appInfoPeek;
    }

    private void checkExpireTime() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.mApkList) {
            Iterator<AppInfo> it = this.mApkList.iterator();
            while (it.hasNext() && jCurrentTimeMillis - it.next().installedTime > 1800000) {
                it.remove();
            }
        }
    }

    public void add(String str) {
        AppInfo appInfoCreateApkInfo;
        checkExpireTime();
        if (!TextUtils.isEmpty(str) && (appInfoCreateApkInfo = createApkInfo(str)) != null) {
            synchronized (this.mApkList) {
                this.mApkList.add(appInfoCreateApkInfo);
            }
        }
    }

    private AppInfo createApkInfo(String str) {
        try {
            PackageManager packageManager = GlobalInfo.getContext().getPackageManager();
            PackageInfo packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, str, 0);
            if (packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo != null) {
                return new AppInfo(str, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionCode, packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.versionName, (String) packageManager.getApplicationLabel(packageInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo.applicationInfo), System.currentTimeMillis());
            }
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.add1.mo.InstalledAppManager", "createApkInfo", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }

    public AppInfo get(String str) {
        checkExpireTime();
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.mApkList) {
            Iterator<AppInfo> it = this.mApkList.iterator();
            while (it.hasNext()) {
                AppInfo next = it.next();
                if (str.equals(next.pkgName)) {
                    return next;
                }
            }
            return null;
        }
    }

    public AppInfo getLatestInstalledApp(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel == null) {
            return null;
        }
        checkExpireTime();
        synchronized (this.mApkList) {
            Iterator<AppInfo> it = this.mApkList.iterator();
            while (it.hasNext()) {
                AppInfo next = it.next();
                if (next.installedTime > nativeDownloadModel.getJumpInstallTime()) {
                    return next;
                }
            }
            return null;
        }
    }

    public void remove(String str) {
        checkExpireTime();
        if (TextUtils.isEmpty(str)) {
            return;
        }
        synchronized (this.mApkList) {
            Iterator<AppInfo> it = this.mApkList.iterator();
            while (it.hasNext()) {
                if (str.equals(it.next().pkgName)) {
                    it.remove();
                    return;
                }
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:38:0x00a4, code lost:
    
        r4[1] = r2;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.util.Pair<com.ss.android.downloadlib.addownload.model.InstalledAppManager.AppInfo, java.lang.Integer> checkIfHijackedByAnotherInstalledApp(com.ss.android.downloadad.api.model.NativeDownloadModel r16) {
        /*
            Method dump skipped, instructions count: 364
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.model.InstalledAppManager.checkIfHijackedByAnotherInstalledApp(com.ss.android.downloadad.api.model.NativeDownloadModel):android.util.Pair");
    }

    public static boolean isPkgNameFuzzyMatched(String str, String str2) {
        String[] strArrSplit;
        String[] strArrSplit2;
        try {
            strArrSplit = str.split("\\.");
            strArrSplit2 = str2.split("\\.");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.add1.mo.InstalledAppManager", "isPkgNameFuzzyMatched", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (strArrSplit.length == 0 || strArrSplit2.length == 0) {
            return false;
        }
        int i = 0;
        int i2 = 0;
        for (String str3 : strArrSplit) {
            String[] strArr = PKG_NAME_FUZZY_MATCH_EXCLUDES;
            int length = strArr.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    String str4 = strArr[i3];
                    if (str4.equals(str3)) {
                        if (i < strArrSplit2.length && str4.equals(strArrSplit2[i])) {
                            i++;
                        }
                    } else {
                        i3++;
                    }
                } else {
                    int i4 = i;
                    while (i < strArrSplit2.length) {
                        if (str3.equals(strArrSplit2[i])) {
                            if (i == i4) {
                                i4++;
                            }
                            i2++;
                            if (i2 >= 2) {
                                return true;
                            }
                        }
                        i++;
                    }
                    i = i4;
                }
            }
        }
        return false;
    }

    public static class AppInfo {
        public final String appName;
        public final long installedTime;
        public final String pkgName;
        public final int versionCode;
        public final String versionName;

        public AppInfo(String str, int i, String str2, String str3, long j) {
            String lowerCase;
            this.pkgName = str;
            this.versionCode = i;
            if (str2 != null) {
                lowerCase = str2.toLowerCase();
            } else {
                lowerCase = null;
            }
            this.versionName = lowerCase;
            this.appName = str3 != null ? str3.toLowerCase() : null;
            this.installedTime = j;
        }
    }
}
