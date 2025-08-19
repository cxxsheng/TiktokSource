package com.ss.android.socialbase.downloader.depend;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public abstract class AbsDownloadExtListener extends AbsDownloadListener implements IDownloadExtListener {
    public static final String TAG = "AbsDownloadExtListener";

    public void onWaitingDownloadCompleteHandler(DownloadInfo downloadInfo) {
        if (Logger.debugScene(downloadInfo) && downloadInfo != null) {
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Name:");
            sb.append(downloadInfo.getName());
            Logger.taskDebug(str, downloadInfo, "onWaitingDownloadCompleteHandler", StringBuilderCache.release(sb));
        }
    }
}
