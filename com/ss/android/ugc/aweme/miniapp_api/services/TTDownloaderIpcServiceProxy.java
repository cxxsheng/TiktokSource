package com.ss.android.ugc.aweme.miniapp_api.services;

import android.content.Context;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;

/* loaded from: classes35.dex */
public final class TTDownloaderIpcServiceProxy implements ITTDownloaderIpcService {
    @Override // com.ss.android.ugc.aweme.miniapp_api.services.ITTDownloaderIpcService
    public void action(String str, long j, int i, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.ITTDownloaderIpcService
    public void bind(Context context, int i, DownloadStatusChangeListener downloadStatusChangeListener, DownloadModel downloadModel) {
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.ITTDownloaderIpcService
    public void cancel(String str, boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.ITTDownloaderIpcService
    public void unbind(String str, int i) {
    }
}
