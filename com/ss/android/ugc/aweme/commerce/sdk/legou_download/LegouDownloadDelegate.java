package com.ss.android.ugc.aweme.commerce.sdk.legou_download;

import X.C12O4;
import X.C12O5;
import X.C12OF;
import X.C12ON;
import X.C19789512Oc;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.appdownload.api.service.IAppDownloadService;
import com.ss.android.ugc.aweme.commerce.sdk.legou_download.task.LegouAppTaskBuilder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LegouDownloadDelegate {
    public volatile LegouAppTaskBuilder LIZ;
    public final C19789512Oc LIZIZ = new C19789512Oc();
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(399));

    public final void LIZ(DownloadInfo downloadInfo) {
        LegouAppTaskBuilder legouAppTaskBuilder = this.LIZ;
        if (legouAppTaskBuilder != null) {
            if (downloadInfo != null) {
                C12ON.LIZ = System.currentTimeMillis();
                C12ON.LIZIZ = System.currentTimeMillis() - downloadInfo.getDownloadFinishTimeStamp();
                Object objLIZIZ = LegouKVUtils.LIZIZ("LEGOU_INSTALL_APK_KEY", "");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(downloadInfo.getId());
                sb.append('+');
                sb.append(downloadInfo.getDownloadFinishTimeStamp());
                String strRelease = StringBuilderCache.release(sb);
                if (Intrinsics.areEqual(objLIZIZ, strRelease)) {
                    LegouKVUtils.LIZJ(Integer.valueOf(((Number) LegouKVUtils.LIZIZ("LEGOU_INSTALL_FREQUENCY", 0)).intValue() + 1), "LEGOU_INSTALL_FREQUENCY");
                } else {
                    LegouKVUtils.LIZJ(strRelease, "LEGOU_INSTALL_APK_KEY");
                    LegouKVUtils.LIZJ(1, "LEGOU_INSTALL_FREQUENCY");
                }
            }
            ((IAppDownloadService) this.LIZJ.getValue()).startInstall(legouAppTaskBuilder.LIZJ());
            APKDownloadStatus aPKDownloadStatus = APKDownloadStatus.install;
            C12O5 c12o5LIZ = C12ON.LIZ();
            String str = C12OF.LIZ;
            C12O4.LJ(aPKDownloadStatus, downloadInfo, c12o5LIZ, C12OF.LIZIZ, null, null);
            return;
        }
        APKDownloadStatus aPKDownloadStatus2 = APKDownloadStatus.InstallError;
        C12O5 c12o5LIZ2 = C12ON.LIZ();
        String str2 = C12OF.LIZ;
        C12O4.LJ(aPKDownloadStatus2, downloadInfo, c12o5LIZ2, C12OF.LIZIZ, new BaseException() { // from class: com.ss.android.ugc.aweme.commerce.sdk.legou_download.LegouAPKInstallError$DownloadTaskNull
            {
                StartInstallStatus.DOWNLOAD_TASK_NULL.getValue();
            }
        }, null);
    }
}
