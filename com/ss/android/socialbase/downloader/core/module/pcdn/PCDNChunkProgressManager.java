package com.ss.android.socialbase.downloader.core.module.pcdn;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.IDownloadCache;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes35.dex */
public class PCDNChunkProgressManager {
    public Map<Integer, ChunkCacheItem> mCacheDownloadedSize = new HashMap();
    public int mChunkProgressIndex;
    public IDownloadCache mDownloadCache;
    public DownloadInfo mDownloadInfo;
    public IDownloadRunnableCallback mDownloadRunnableCallback;

    public class ChunkCacheItem {
        public long downloadSize;
        public boolean isFinished;

        public ChunkCacheItem() {
        }
    }

    public void onDownloadChunkFinish(int i) {
        synchronized (this) {
            int i2 = this.mChunkProgressIndex;
            if (i != i2) {
                if (this.mCacheDownloadedSize.containsKey(Integer.valueOf(i))) {
                    ChunkCacheItem chunkCacheItem = this.mCacheDownloadedSize.get(Integer.valueOf(i));
                    chunkCacheItem.isFinished = true;
                    this.mCacheDownloadedSize.put(Integer.valueOf(i), chunkCacheItem);
                }
                return;
            }
            this.mChunkProgressIndex = i2 + 1;
            long j = 0;
            while (true) {
                ChunkCacheItem chunkCacheItem2 = this.mCacheDownloadedSize.get(Integer.valueOf(this.mChunkProgressIndex));
                if (chunkCacheItem2 == null) {
                    break;
                }
                j += chunkCacheItem2.downloadSize;
                if (!chunkCacheItem2.isFinished) {
                    chunkCacheItem2.downloadSize = 0L;
                    this.mCacheDownloadedSize.put(Integer.valueOf(this.mChunkProgressIndex), chunkCacheItem2);
                    break;
                } else {
                    this.mCacheDownloadedSize.remove(Integer.valueOf(this.mChunkProgressIndex));
                    this.mChunkProgressIndex++;
                }
            }
            if (j <= 0) {
                return;
            }
            try {
                this.mDownloadRunnableCallback.onProgress(j);
                this.mDownloadInfo.updateRealDownloadTime(true);
                this.mDownloadCache.updateDownloadInfo(this.mDownloadInfo);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.pcdn.PCDNChunkProgressManager", "onDownloadChunkFinish", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public boolean onProgress(int i, long j) {
        synchronized (this) {
            if (i == this.mChunkProgressIndex) {
                return this.mDownloadRunnableCallback.onProgress(j);
            }
            ChunkCacheItem chunkCacheItem = this.mCacheDownloadedSize.get(Integer.valueOf(i));
            if (chunkCacheItem == null) {
                chunkCacheItem = new ChunkCacheItem();
            }
            chunkCacheItem.downloadSize += j;
            this.mCacheDownloadedSize.put(Integer.valueOf(i), chunkCacheItem);
            return false;
        }
    }

    public PCDNChunkProgressManager(IDownloadRunnableCallback iDownloadRunnableCallback, IDownloadCache iDownloadCache, DownloadInfo downloadInfo) {
        this.mDownloadRunnableCallback = iDownloadRunnableCallback;
        this.mDownloadCache = iDownloadCache;
        this.mDownloadInfo = downloadInfo;
    }
}
