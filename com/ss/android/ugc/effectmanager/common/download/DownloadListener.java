package com.ss.android.ugc.effectmanager.common.download;

/* loaded from: classes41.dex */
public interface DownloadListener {
    void onFinish(DownloadResult downloadResult);

    void onProgress(int i, long j);

    void onStart();
}
