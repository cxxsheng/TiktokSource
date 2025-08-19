package com.ss.android.socialbase.downloader.core.module;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;

/* loaded from: classes35.dex */
public class CheckExternalPublicPathModule extends AbsDownloadModule {
    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public IDownloadModule init(DownloadCommonParams downloadCommonParams) {
        if (downloadCommonParams.mSetting.optInt("run_cleaner_background_delay_time_s") > 0 && downloadCommonParams.mSetting.optInt("remove_external_public_dir_task_for_q") > 0 && DownloadFileUtils.isAtLeastAndroidQ()) {
            super.init(downloadCommonParams);
            return this;
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) throws BaseException {
        if (!TextUtils.isEmpty(this.mDownloadInfo.getSavePath()) && !DownloadFileUtils.isMediaUri(this.mDownloadInfo.getSavePath()) && DownloadFileUtils.isFilePathInExternalPublicDir(this.mDownloadInfo.getSavePath())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("External Public Path Error:");
            sb.append(this.mDownloadInfo.getSavePath());
            throw new BaseException(1094, StringBuilderCache.release(sb));
        }
        iDownloadModuleChain.proceed();
    }
}
