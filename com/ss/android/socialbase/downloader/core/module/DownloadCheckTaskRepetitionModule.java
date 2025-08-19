package com.ss.android.socialbase.downloader.core.module;

import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.logger.Logger;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes35.dex */
public class DownloadCheckTaskRepetitionModule extends AbsDownloadModule {
    public static Object mLock = new Object();
    public static Set mDownloadingIdSet = new HashSet();

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public IDownloadModule init(DownloadCommonParams downloadCommonParams) {
        if (downloadCommonParams.mSetting.optInt("fix_task_repetition") > 0) {
            super.init(downloadCommonParams);
            return this;
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) {
        int id = this.mDownloadInfo.getId();
        synchronized (mLock) {
            if (mDownloadingIdSet.contains(Integer.valueOf(id))) {
                Logger.taskError("DownloadCheckTaskRepetitionModule", id, "proceed", "Repetitive task");
                return;
            }
            mDownloadingIdSet.add(Integer.valueOf(id));
            try {
                iDownloadModuleChain.proceed();
                synchronized (mLock) {
                    mDownloadingIdSet.remove(Integer.valueOf(id));
                }
            } catch (Throwable th) {
                synchronized (mLock) {
                    mDownloadingIdSet.remove(Integer.valueOf(id));
                    throw th;
                }
            }
        }
    }
}
