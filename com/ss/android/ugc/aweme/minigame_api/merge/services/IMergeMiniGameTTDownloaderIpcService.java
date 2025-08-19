package com.ss.android.ugc.aweme.minigame_api.merge.services;

import android.content.Context;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;

/* loaded from: classes35.dex */
public interface IMergeMiniGameTTDownloaderIpcService {
    void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController);

    void bind(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel);

    void cancel(String str, boolean z);

    void unbind(String str, int i);
}
