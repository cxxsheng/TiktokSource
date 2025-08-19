package com.bytedance.crash.general;

import X.C0HKA;
import X.C1265410ivQ;
import Y.AComparatorS64S0000000_10;
import android.content.pm.PackageInfo;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.FilenameFilter;
import java.io.Serializable;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AppInfo implements Serializable {
    public static final long serialVersionUID = 1;
    public Map<String, Object> mAppExtension;
    public int mAppVersionCode;
    public String mAppVersionName;
    public String mBitWide;
    public String mDisplayName;
    public long mLastUpdateTime;
    public String mNpthBytraceId;
    public int mNpthVersionCode;
    public String mNpthVersionName;
    public String mPackageName;
    public String mReleaseBuild;

    /* renamed from: com_bytedance_crash_general_AppInfo_-1680725135_android_content_pm_PackageInfo_lastUpdateTime, reason: not valid java name */
    public static long m395x732e36b6(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101326, packageInfo)) {
            return packageInfo.lastUpdateTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101326, packageInfo, objArr)) {
            return packageInfo.lastUpdateTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-1680725135);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.lastUpdateTime;
        heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public static File[] getSortedFilesArray(File file) {
        File[] fileArrListFiles = file.listFiles(new FilenameFilter() { // from class: X.0IGo
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str) {
                return str.endsWith(".aif");
            }
        });
        if (fileArrListFiles != null) {
            Arrays.sort(fileArrListFiles, new AComparatorS64S0000000_10(3));
        }
        return fileArrListFiles;
    }

    public static void clear(File file) {
        File[] sortedFilesArray = getSortedFilesArray(file);
        if (sortedFilesArray != null) {
            if (sortedFilesArray.length > 3) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                for (int i = 3; i < sortedFilesArray.length; i++) {
                    long lastUpdateTime = getLastUpdateTime(sortedFilesArray[i]);
                    if (lastUpdateTime < 0 || jCurrentTimeMillis - lastUpdateTime > 1209600000) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(sortedFilesArray[i]);
                    }
                }
            }
        }
    }

    public static long getLastUpdateTime(File file) {
        try {
            return Long.parseLong(file.getName().substring(0, r2.length() - 4));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.gen.AppInfo", "getLastUpdateTime", "java/lang/Throwable", ProfileManager.VERSION);
            return -1L;
        }
    }

    public void putTo(JSONObject jSONObject) throws JSONException {
        C1265410ivQ.LJIIIZ(jSONObject, "package", this.mPackageName);
        C1265410ivQ.LJIIIZ(jSONObject, "display_name", this.mDisplayName);
        C1265410ivQ.LJIIIZ(jSONObject, Constants.EXTRA_KEY_APP_VERSION, this.mAppVersionName);
        C1265410ivQ.LJIIIZ(jSONObject, "version_code", Integer.valueOf(this.mAppVersionCode));
        C1265410ivQ.LJIIIZ(jSONObject, "verify_info", this.mBitWide);
        C1265410ivQ.LJIIIZ(jSONObject, "release_build", this.mReleaseBuild);
        C1265410ivQ.LJIIIZ(jSONObject, "bytrace_id", this.mNpthBytraceId);
        C1265410ivQ.LJIIIZ(jSONObject, "sdk_version", Integer.valueOf(this.mNpthVersionCode));
        C1265410ivQ.LJIIIZ(jSONObject, "sdk_version_name", this.mNpthVersionName);
        C1265410ivQ.LJIIIZ(jSONObject, "last_update_time", Long.valueOf(this.mLastUpdateTime));
        Map<String, Object> map = this.mAppExtension;
        if (map != null) {
            for (String str : map.keySet()) {
                C1265410ivQ.LJIIIZ(jSONObject, str, this.mAppExtension.get(str));
            }
        }
    }

    public static AppInfo findAppInfo(File file, long j) {
        AppInfo appInfo;
        File[] sortedFilesArray = getSortedFilesArray(file);
        if (sortedFilesArray != null) {
            for (File file2 : sortedFilesArray) {
                try {
                    appInfo = (AppInfo) C0HKA.LIZ(file2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.gen.AppInfo", "findAppInfo", "java/lang/Throwable", ProfileManager.VERSION);
                }
                if (appInfo != null && j > appInfo.mLastUpdateTime) {
                    return appInfo;
                }
            }
            return null;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.crash.general.AppInfo get(android.content.Context r8, java.io.File r9) {
        /*
            java.lang.String r7 = r8.getPackageName()
            r5 = 0
            android.content.pm.PackageManager r1 = r8.getPackageManager()     // Catch: java.lang.Throwable -> L32
            r0 = 0
            android.content.pm.PackageInfo r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(r1, r7, r0)     // Catch: java.lang.Throwable -> L32
            java.io.File r3 = new java.io.File     // Catch: java.lang.Throwable -> L36
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L36
            long r0 = m395x732e36b6(r4)     // Catch: java.lang.Throwable -> L36
            r2.append(r0)     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = ".aif"
            r2.append(r0)     // Catch: java.lang.Throwable -> L36
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)     // Catch: java.lang.Throwable -> L36
            r3.<init>(r9, r0)     // Catch: java.lang.Throwable -> L36
            java.lang.Object r0 = X.C0HKA.LIZ(r3)     // Catch: java.lang.Throwable -> L30
            com.bytedance.crash.general.AppInfo r0 = (com.bytedance.crash.general.AppInfo) r0     // Catch: java.lang.Throwable -> L30
            if (r0 == 0) goto L43
            return r0
        L30:
            r6 = move-exception
            goto L38
        L32:
            r6 = move-exception
            r3 = r5
            r4 = r3
            goto L38
        L36:
            r6 = move-exception
            r3 = r5
        L38:
            java.lang.String r5 = "c.b.cr.gen.AppInfo"
            java.lang.String r2 = "g"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r5, r2, r1, r0)
        L43:
            com.bytedance.crash.general.AppInfo r2 = new com.bytedance.crash.general.AppInfo
            r2.<init>()
            r2.mPackageName = r7
            boolean r0 = com.bytedance.crash.jni.NativeBridge.LJJIJIIJI()
            if (r0 == 0) goto La3
            java.lang.String r0 = "64"
        L52:
            r2.mBitWide = r0
            java.lang.String r0 = X.C467920IGl.LIZ()
            r2.mReleaseBuild = r0
            r0 = 4020163(0x3d57c3, float:5.633448E-39)
            r2.mNpthVersionCode = r0
            java.lang.String r0 = X.C284240AyJ.LIZ
            r2.mNpthVersionName = r0
            X.0IGp r0 = X.C467960IGp.LIZJ()
            java.lang.String r0 = r0.LIZLLL
            r2.mNpthBytraceId = r0
            X.0IGl r0 = X.C467920IGl.LIZIZ
            if (r0 != 0) goto L76
            X.0IGl r0 = new X.0IGl
            r0.<init>()
            X.C467920IGl.LIZIZ = r0
        L76:
            X.0IGl r0 = X.C467920IGl.LIZIZ
            java.util.Map<java.lang.String, java.lang.Object> r0 = r0.LIZ
            r2.mAppExtension = r0
            if (r4 == 0) goto L9a
            long r0 = m395x732e36b6(r4)
            r2.mLastUpdateTime = r0
            int r0 = r4.versionCode
            r2.mAppVersionCode = r0
            java.lang.String r0 = r4.versionName
            r2.mAppVersionName = r0
            android.content.pm.ApplicationInfo r0 = r4.applicationInfo
            if (r0 == 0) goto L9a
            int r0 = r0.labelRes
            if (r0 <= 0) goto L9a
            java.lang.String r0 = r8.getString(r0)
            r2.mDisplayName = r0
        L9a:
            if (r3 == 0) goto La2
            clear(r9)
            X.C0HKA.LIZIZ(r3, r2)
        La2:
            return r2
        La3:
            java.lang.String r0 = "32"
            goto L52
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.crash.general.AppInfo.get(android.content.Context, java.io.File):com.bytedance.crash.general.AppInfo");
    }
}
