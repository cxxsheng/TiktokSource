package com.ss.android.socialbase.appdownloader.ah;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import java.io.File;

/* loaded from: classes35.dex */
public class V4DevicePlan extends AbsDevicePlan {
    public static String V4_REQUIRE_PATH_1;
    public static String V4_REQUIRE_PATH_2;

    static {
        try {
            V4_REQUIRE_PATH_1 = DownloadDirUtils.getExtPublicDownloadPath();
            V4_REQUIRE_PATH_2 = DownloadDirUtils.getExternalStorageDirectory(false).getAbsolutePath() + "/Android/data";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.app16.ah.V4DevicePlan", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.globalError("V4DevicePlan", "init", "Error:" + th);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x00a5  */
    @Override // com.ss.android.socialbase.appdownloader.ah.IAhDevicePlan
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.content.Intent getJumpIntent() {
        /*
            r9 = this;
            com.ss.android.socialbase.downloader.setting.DownloadSetting r1 = r9.mSetting
            java.lang.String r0 = "s"
            java.lang.String r2 = r1.optString(r0)
            com.ss.android.socialbase.downloader.setting.DownloadSetting r1 = r9.mSetting
            java.lang.String r0 = "bq"
            java.lang.String r0 = r1.optString(r0)
            java.lang.String r5 = com.ss.android.socialbase.appdownloader.util.DecryptUtils.decrypt(r0, r2)
            com.ss.android.socialbase.downloader.setting.DownloadSetting r1 = r9.mSetting
            java.lang.String r0 = "bp_1"
            java.lang.String r0 = r1.optString(r0)
            java.lang.String r7 = com.ss.android.socialbase.appdownloader.util.DecryptUtils.decrypt(r0, r2)
            com.ss.android.socialbase.downloader.setting.DownloadSetting r1 = r9.mSetting
            java.lang.String r0 = "bp_2"
            java.lang.String r0 = r1.optString(r0)
            java.lang.String r8 = com.ss.android.socialbase.appdownloader.util.DecryptUtils.decrypt(r0, r2)
            java.lang.String r0 = r9.mJumpPath
            int r1 = checkSavePathLocation(r0)
            java.lang.String r3 = "/"
            java.lang.String r6 = ""
            r2 = 1
            if (r1 != r2) goto L72
            java.lang.String r1 = r9.mJumpPath     // Catch: java.lang.Exception -> L52
            java.lang.String r0 = com.ss.android.socialbase.appdownloader.ah.V4DevicePlan.V4_REQUIRE_PATH_1     // Catch: java.lang.Exception -> L52
            java.lang.String r6 = r1.replace(r0, r6)     // Catch: java.lang.Exception -> L52
            boolean r0 = r6.startsWith(r3)     // Catch: java.lang.Exception -> L52
            if (r0 == 0) goto L4b
            java.lang.String r6 = r6.substring(r2)     // Catch: java.lang.Exception -> L52
        L4b:
            java.lang.String r0 = "%2f"
            java.lang.String r6 = r6.replace(r3, r0)     // Catch: java.lang.Exception -> L52
            goto L5e
        L52:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.soc26.app16.ah.V4DevicePlan"
            java.lang.String r0 = "getJumpIntent"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L5e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r7)
            r0.append(r6)
            java.lang.String r0 = r0.toString()
            android.net.Uri r2 = android.net.Uri.parse(r0)
            goto Laf
        L72:
            r0 = 2
            if (r1 != r0) goto La5
            java.lang.String r1 = com.ss.android.socialbase.appdownloader.ah.V4DevicePlan.V4_REQUIRE_PATH_2
            if (r1 == 0) goto La5
            java.lang.String r0 = r9.mJumpPath
            java.lang.String r0 = r0.replace(r1, r6)
            java.lang.String[] r6 = r0.split(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto La5
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r8)
            int r3 = r6.length
            r2 = 0
        L90:
            if (r2 >= r3) goto La7
            r1 = r6[r2]
            int r0 = r1.length()
            if (r0 == 0) goto La2
            java.lang.String r0 = "%2F"
            r4.append(r0)
            r4.append(r1)
        La2:
            int r2 = r2 + 1
            goto L90
        La5:
            r2 = 0
            goto Laf
        La7:
            java.lang.String r0 = r4.toString()
            android.net.Uri r2 = android.net.Uri.parse(r0)
        Laf:
            android.content.Intent r1 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r1.<init>(r0)
            r1.setDataAndType(r2, r5)
            r0 = 268435456(0x10000000, float:2.5243549E-29)
            r1.addFlags(r0)
            r0 = 32768(0x8000, float:4.5918E-41)
            r1.addFlags(r0)
            r0 = 1073741824(0x40000000, float:2.0)
            r1.addFlags(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.appdownloader.ah.V4DevicePlan.getJumpIntent():android.content.Intent");
    }

    public static int checkSavePathLocation(String str) {
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        String str2 = V4_REQUIRE_PATH_1;
        if (str2 != null && str.startsWith(str2)) {
            return 1;
        }
        String str3 = V4_REQUIRE_PATH_2;
        if (str3 == null || !str.startsWith(str3)) {
            return 0;
        }
        return 2;
    }

    public static boolean isSavePathCorrect(DownloadInfo downloadInfo) {
        File parentFile;
        if (downloadInfo == null) {
            return false;
        }
        DownloadFile downloadFile = new DownloadFile(downloadInfo.getSavePath(), downloadInfo.getName());
        if (downloadFile.getFile() == null || (parentFile = downloadFile.getFile().getParentFile()) == null) {
            return false;
        }
        String absolutePath = parentFile.getAbsolutePath();
        if (TextUtils.isEmpty(absolutePath) || checkSavePathLocation(absolutePath) <= 0) {
            return false;
        }
        return true;
    }

    public V4DevicePlan(Context context, DownloadSetting downloadSetting, String str) {
        super(context, downloadSetting, str);
    }
}
