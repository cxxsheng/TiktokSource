package com.bytedance.minigame.nativegame.downloader;

import java.util.List;

/* loaded from: classes44.dex */
public interface StarkDownloadListener {
    void onFailed(List<UcDownloadTask> list, String str, int i, long j);

    void onProgress(List<UcDownloadTask> list, int i, long j, long j2);

    void onSuccess(List<UcDownloadTask> list, int i, long j);
}
