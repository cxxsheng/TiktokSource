package com.ss.android.ugc.aweme.download.component_api.service;

import X.AbstractC19577011bp;
import X.AbstractC19577611bv;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;

/* loaded from: classes35.dex */
public interface IBaseDownloadService {
    void cancel(int i);

    int getDownloadId(String str, String str2);

    DownloadInfo getDownloadInfo(int i);

    DownloadInfo getDownloadInfo(String str, String str2);

    AbsDownloadTask getDownloadTask(int i);

    AbstractC19577611bv getPageLifeMonitor(int i);

    AbstractC19577011bp getViewLifeMonitor(int i);

    void restart(int i);

    AbsDownloadTask with(String str);

    AbsDownloadTask with(String str, Object obj);
}
