package com.bytedance.minigame.nativegame.download;

/* loaded from: classes4.dex */
public interface StarkDownloadListenerProxy {
    void onFailed(String str, int i, long j);

    void onProgress(int i, long j, long j2);

    void onServiceCreated();

    void onSuccess(int i, long j);
}
