package com.ss.android.ugc.aweme.minigame_api.merge.services;

import android.content.Context;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;

/* loaded from: classes35.dex */
public final class MergeMiniGameTTDownloaderIpcServiceProxy implements IMergeMiniGameTTDownloaderIpcService {
    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameTTDownloaderIpcService
    public void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameTTDownloaderIpcService
    public void bind(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameTTDownloaderIpcService
    public void cancel(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.minigame_api.merge.services.IMergeMiniGameTTDownloaderIpcService
    public void unbind(String str, int i) {
    }
}
