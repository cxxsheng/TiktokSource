package com.ss.android.socialbase.downloader.core.module;

import android.text.TextUtils;
import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class DownloadMimeTypeInterceptModule extends AbsDownloadModule {
    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public IDownloadModule init(DownloadCommonParams downloadCommonParams) {
        if (!checkModuleEnabled(downloadCommonParams.mDownloadInfo)) {
            return null;
        }
        super.init(downloadCommonParams);
        return this;
    }

    public static boolean checkModuleEnabled(DownloadInfo downloadInfo) {
        if (!downloadInfo.isFastDownload() && DownloadComponentManager.getDownloadInterceptor() != null && !downloadInfo.isIgnoreInterceptor()) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0020, code lost:
    
        if (r5 != false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean checkGlobalIntercept(com.ss.android.socialbase.downloader.model.DownloadInfo r7) {
        /*
            boolean r0 = checkModuleEnabled(r7)
            r6 = 0
            if (r0 != 0) goto L8
            return r6
        L8:
            r2 = 1
            com.ss.android.socialbase.downloader.depend.IDownloadInterceptor r1 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getDownloadInterceptor()     // Catch: java.lang.Throwable -> L26
            boolean r5 = r1.intercepte()     // Catch: java.lang.Throwable -> L26
            if (r5 != 0) goto L22
            boolean r0 = r1 instanceof com.ss.android.socialbase.downloader.depend.AbsDownloadInterceptor     // Catch: java.lang.Throwable -> L1e
            if (r0 == 0) goto L36
            com.ss.android.socialbase.downloader.depend.AbsDownloadInterceptor r1 = (com.ss.android.socialbase.downloader.depend.AbsDownloadInterceptor) r1     // Catch: java.lang.Throwable -> L1e
            boolean r5 = r1.intercept(r7)     // Catch: java.lang.Throwable -> L1e
            goto L20
        L1e:
            r4 = move-exception
            goto L28
        L20:
            if (r5 == 0) goto L36
        L22:
            r7.setInterceptFlag(r2)
            return r5
        L26:
            r4 = move-exception
            r5 = 0
        L28:
            java.lang.String r3 = "c.s.a.soc26.dow.co.mod.DownloadMimeTypeInterceptModule"
            java.lang.String r2 = "checkGlobalIntercept"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L3a
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L3a
        L36:
            r7.setInterceptFlag(r6)
            return r5
        L3a:
            r0 = move-exception
            r7.setInterceptFlag(r6)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.core.module.DownloadMimeTypeInterceptModule.checkGlobalIntercept(com.ss.android.socialbase.downloader.model.DownloadInfo):boolean");
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) throws BaseException {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadMimeTypeInterceptModule", this.mDownloadInfo, "proceed", "Run");
        }
        if (!TextUtils.isEmpty(this.mDownloadInfo.getMimeType()) && checkGlobalIntercept(this.mDownloadInfo)) {
            throw new BaseException(1083, "download global intercept mimeType");
        }
        iDownloadModuleChain.proceed();
    }
}
