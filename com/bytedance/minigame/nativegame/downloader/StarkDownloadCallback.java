package com.bytedance.minigame.nativegame.downloader;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class StarkDownloadCallback {
    public void onFailed(String url, String errMsg) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(errMsg, "errMsg");
    }

    public void onProgress(String url, int i, long j, long j2) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    public void onSuccess(String url, String filePath) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
    }
}
