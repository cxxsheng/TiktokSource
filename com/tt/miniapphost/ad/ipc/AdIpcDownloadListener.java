package com.tt.miniapphost.ad.ipc;

/* loaded from: classes40.dex */
public interface AdIpcDownloadListener {
    void onDownloadActive(AdIpcDownloadModel adIpcDownloadModel, int i);

    void onDownloadFailed(AdIpcDownloadModel adIpcDownloadModel);

    void onDownloadFinished(AdIpcDownloadModel adIpcDownloadModel);

    void onDownloadPaused(AdIpcDownloadModel adIpcDownloadModel, int i);

    void onDownloadStart();

    void onIdle();

    void onInstalled(AdIpcDownloadModel adIpcDownloadModel);
}
