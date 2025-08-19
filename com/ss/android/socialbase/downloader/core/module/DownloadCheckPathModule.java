package com.ss.android.socialbase.downloader.core.module;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFile;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.io.File;

/* loaded from: classes35.dex */
public class DownloadCheckPathModule extends AbsDownloadModule {
    private void checkSavePathValid() throws InterruptedException, BaseException {
        DownloadFile downloadFile = new DownloadFile(this.mDownloadInfo.getSavePath(), this.mDownloadInfo.getName());
        int i = 0;
        if (downloadFile.isTypeError()) {
            this.mDownloadCache.removeDownloadTaskData(this.mDownloadInfo.getId());
            if (DownloadFileUtils.isExternalDownloadEnabled() && DownloadFileUtils.isMediaUri(this.mDownloadInfo.getSavePath())) {
                DownloadFileUtils.setEnableExternalDownload(false);
                this.mDownloadInfo.setSavePath(DownloadDirUtils.getDefaultDataPath());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("download savePath error:");
            sb.append(this.mDownloadInfo.getSavePath());
            sb.append(" extra:");
            sb.append(downloadFile.getExtraMsg());
            throw new BaseException(1081, StringBuilderCache.release(sb));
        }
        if (downloadFile.isTypeMediaStore()) {
            return;
        }
        File file = new File(this.mDownloadInfo.getSavePath());
        if (!file.exists()) {
            if (file.mkdirs() || file.exists()) {
                return;
            }
            do {
                int i2 = i + 1;
                if (i < 3) {
                    try {
                        Thread.sleep(10L);
                        i = i2;
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.co.mod.DownloadCheckPathModule", "checkSavePathValid", "java/lang/InterruptedException", ProfileManager.VERSION);
                    }
                }
                if (!file.exists()) {
                    if (DownloadUtils.getAvailableSpaceBytes(this.mDownloadInfo.getSavePath()) < 16384) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("download savePath directory can not created:");
                        sb2.append(this.mDownloadInfo.getSavePath());
                        throw new BaseException(1006, StringBuilderCache.release(sb2));
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("download savePath directory can not created:");
                    sb3.append(this.mDownloadInfo.getSavePath());
                    throw new BaseException(1030, StringBuilderCache.release(sb3));
                }
                return;
            } while (!file.mkdirs());
            return;
        }
        if (!file.isDirectory()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
            if (!file.mkdirs() && !file.exists()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("download savePath is not directory:path=");
                sb4.append(this.mDownloadInfo.getSavePath());
                throw new BaseException(1031, StringBuilderCache.release(sb4));
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) throws InterruptedException, BaseException {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadCheckPathModule", this.mDownloadInfo, "proceed", "Run");
        }
        try {
            checkSavePathValid();
            iDownloadModuleChain.proceed();
        } catch (BaseException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.co.mod.DownloadCheckPathModule", "pro26", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
            if (this.mSetting.optInt("save_path_invalid_downgrade") > 0) {
                this.mDownloadInfo.setSavePath(DownloadDirUtils.getDefaultDataPath());
            }
            throw e;
        }
    }
}
