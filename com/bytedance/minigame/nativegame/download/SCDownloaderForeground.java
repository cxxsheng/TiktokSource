package com.bytedance.minigame.nativegame.download;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.nativegame.download.SCDownloadManager;
import com.minigame.merge.miniapphost.ubasicbase.stark.download.impl.ParcelDownloadData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SCDownloaderForeground {
    public static final Companion Companion = new Companion();
    public String mTaskKey = "";

    public static final class Companion {
    }

    public final String getMTaskKey() {
        return this.mTaskKey;
    }

    public final void pauseTask() {
        SCDownloadManager.INSTANCE.pauseDownload(this.mTaskKey);
    }

    public final void setMTaskKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mTaskKey = str;
    }

    public void startDownload(ParcelDownloadData parcelDownloadData, final StarkDownloadListenerProxy listener) {
        Intrinsics.checkNotNullParameter(parcelDownloadData, "parcelDownloadData");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mTaskKey = parcelDownloadData.a;
        SCDownloadManager.INSTANCE.createAndStartDownloadTask(parcelDownloadData, new SCDownloadManager.StarkDownloadListener() { // from class: com.bytedance.minigame.nativegame.download.SCDownloaderForeground.startDownload.1
            @Override // com.bytedance.minigame.nativegame.download.SCDownloadManager.StarkDownloadListener
            public void downloadCancel() {
                BdpLogger.i("SCDownloaderForeground", "downloadCancel");
            }

            @Override // com.bytedance.minigame.nativegame.download.SCDownloadManager.StarkDownloadListener
            public void downloadPause() {
                BdpLogger.i("SCDownloaderForeground", "downloadPause");
            }

            @Override // com.bytedance.minigame.nativegame.download.SCDownloadManager.StarkDownloadListener
            public void downloadStart() {
                BdpLogger.i("SCDownloaderForeground", "downloadStart");
            }

            @Override // com.bytedance.minigame.nativegame.download.SCDownloadManager.StarkDownloadListener
            public void onSuccess(int i, long j, long j2) {
                listener.onSuccess(i, j);
                BdpLogger.i("SCDownloaderForeground", "onSuccess");
            }

            @Override // com.bytedance.minigame.nativegame.download.SCDownloadManager.StarkDownloadListener
            public void onProgress(int i, long j, long j2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onProgress:");
                sb.append(i);
                BdpLogger.i("SCDownloaderForeground", StringBuilderCache.release(sb));
                listener.onProgress(i, j, j2);
            }

            @Override // com.bytedance.minigame.nativegame.download.SCDownloadManager.StarkDownloadListener
            public void onFailed(String errMsg, int i, long j, long j2) {
                Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                BdpLogger.i("SCDownloaderForeground", "onFailed");
                listener.onFailed(errMsg, i, j);
            }
        });
    }
}
