package com.ss.android.ugc.effectmanager.common.download;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public class DownloadListenerAdapter implements DownloadListener {
    @Override // com.ss.android.ugc.effectmanager.common.download.DownloadListener
    public void onFinish(DownloadResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
    }

    @Override // com.ss.android.ugc.effectmanager.common.download.DownloadListener
    public void onProgress(int i, long j) {
    }

    @Override // com.ss.android.ugc.effectmanager.common.download.DownloadListener
    public void onStart() {
    }
}
