package com.ss.android.socialbase.downloader.core.module;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;

/* loaded from: classes35.dex */
public class DownloadLoadCacheModule extends AbsDownloadModule {
    private void checkFileName() throws BaseException {
        if (this.mSetting.optInt("fix_vulnerability_file_name", 1) > 0 && !TextUtils.isEmpty(this.mDownloadInfo.getName()) && this.mDownloadInfo.getName().contains("..")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("File name error:");
            sb.append(this.mDownloadInfo.getName());
            throw new BaseException(1093, StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void doLoadCache() {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.core.module.DownloadLoadCacheModule.doLoadCache():void");
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public IDownloadModule init(DownloadCommonParams downloadCommonParams) {
        if (downloadCommonParams.mDownloadInfo.isFastDownload()) {
            return null;
        }
        super.init(downloadCommonParams);
        return this;
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) throws BaseException {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadLoadCacheModule", this.mDownloadInfo, "proceed", "Run");
        }
        checkFileName();
        doLoadCache();
        if (checkTaskFinishByUser()) {
            return;
        }
        iDownloadModuleChain.proceed();
    }
}
