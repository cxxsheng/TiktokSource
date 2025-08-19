package com.ss.android.download.api.config;

import com.ss.android.download.api.download.DownloadModel;

/* loaded from: classes35.dex */
public interface DownloadPushFactory {
    boolean pushMarketDownloadRetainMessage(DownloadModel downloadModel);

    boolean pushNonSubjectiveUnInstalledMessage(DownloadModel downloadModel);

    boolean pushNonSubjectiveUnfinishedMessage(DownloadModel downloadModel);

    boolean pushOrderDownloadRetainMessage(DownloadModel downloadModel, int i);

    boolean pushUnInstalledMessage(DownloadModel downloadModel);

    boolean pushUnfinishedMessage(DownloadModel downloadModel);
}
