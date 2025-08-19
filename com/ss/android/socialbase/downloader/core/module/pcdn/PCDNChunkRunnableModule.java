package com.ss.android.socialbase.downloader.core.module.pcdn;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.core.DownloadSingleResponseHandler;
import com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule;
import com.ss.android.socialbase.downloader.core.module.pcdn.PCDNBandwidthSampler;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.Future;

/* loaded from: classes35.dex */
public class PCDNChunkRunnableModule extends BaseDownloadNetworkModule implements Runnable, PCDNBandwidthSampler.LowSpeedListener {
    public CallbackRunnable _d_p;
    public int mChunkRetryCount;
    public IDownloadChunkCallback mDownloadChunkCallback;
    public Future mFuture;
    public IDownloadHttpConnection mHttpConnection;
    public boolean mIsStop;
    public PCDNChunkUrlPolicy mOuterPcdnChunkUrlPolicy;
    public PCDNBandwidthSampler mPcdnBandwidthSampler;
    public PCDNChunk mPcdnChunk;
    public PCDNChunkAllocater mPcdnChunkAllocater;
    public PCDNChunkProgressManager mPcdnChunkProgressManager;
    public PCDNChunkUrlPolicy mPcdnChunkUrlPolicy;
    public PCDNRetryPolicy mPcdnRetryPolicy;
    public PCDNStats mPcdnStats;
    public DownloadSingleResponseHandler mSingleResponseHandler;

    public interface IDownloadChunkCallback {
        void onError(Throwable th);
    }

    public Future getFuture() {
        return this.mFuture;
    }

    private boolean checkStop() {
        if (!checkTaskFinishByUser() && !this.mIsStop) {
            return false;
        }
        return true;
    }

    private void cancelThread() {
        try {
            this.mFuture.cancel(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.pcdn.PCDNChunkRunnableModule", "cancelThread", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void cancel() {
        this.mIsStop = true;
        DownloadSingleResponseHandler downloadSingleResponseHandler = this.mSingleResponseHandler;
        if (downloadSingleResponseHandler != null) {
            downloadSingleResponseHandler.cancel();
        } else {
            closeConnection(this.mHttpConnection);
        }
        cancelThread();
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void pause() {
        this.mIsStop = true;
        DownloadSingleResponseHandler downloadSingleResponseHandler = this.mSingleResponseHandler;
        if (downloadSingleResponseHandler != null) {
            downloadSingleResponseHandler.pause();
        } else {
            closeConnection(this.mHttpConnection);
        }
        cancelThread();
    }

    @Override // com.ss.android.socialbase.downloader.core.module.pcdn.PCDNBandwidthSampler.LowSpeedListener
    public void onLowSpeed() {
        PCDNChunkUrlPolicy pCDNChunkUrlPolicy;
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("PCDNChunkRunnableModule", this.mDownloadInfo, "onLowSpeed", "Run");
        }
        PCDNRetryPolicy pCDNRetryPolicy = this.mPcdnRetryPolicy;
        if (pCDNRetryPolicy != null && pCDNRetryPolicy.canRetry(false) && (pCDNChunkUrlPolicy = this.mPcdnChunkUrlPolicy) != null && pCDNChunkUrlPolicy.switchToCdn()) {
            if (Logger.debugScene(this.mDownloadInfo)) {
                Logger.taskDebug("PCDNChunkRunnableModule", this.mDownloadInfo, "onLowSpeed", "Run switch cdn");
            }
            closeConnection(this.mHttpConnection);
        }
    }

    private void downloadChunk() {
        PCDNChunkUrlPolicy pCDNChunkUrlPolicy = this.mOuterPcdnChunkUrlPolicy;
        if (pCDNChunkUrlPolicy != null && !pCDNChunkUrlPolicy.isPCDN()) {
            this.mPcdnChunkUrlPolicy = this.mOuterPcdnChunkUrlPolicy.copy();
        } else {
            this.mPcdnChunkUrlPolicy = new PCDNChunkUrlPolicy(this.mDownloadInfo.getPcdnUrls(), this.mDownloadInfo.getCdnUrls());
        }
        this.mPcdnRetryPolicy = new PCDNRetryPolicy(this.mChunkRetryCount);
        do {
            Throwable thDoDownload = doDownload(this.mPcdnChunkUrlPolicy.obtainUrl(), this.mPcdnChunkUrlPolicy.isPCDN());
            if (thDoDownload != null) {
                if (!this.mPcdnRetryPolicy.canRetry(true)) {
                    if (!checkStop()) {
                        this.mDownloadChunkCallback.onError(thDoDownload);
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
        } while (!checkStop());
    }

    @Override // java.lang.Runnable
    public void run() throws SecurityException, IllegalArgumentException {
        Process.setThreadPriority(10);
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("PCDNChunkRunnableModule", this.mDownloadInfo, "run", "Run");
        }
        this.mPcdnBandwidthSampler.startSampling();
        while (!checkStop()) {
            PCDNChunk pCDNChunkObtainPCDNChunk = this.mPcdnChunkAllocater.obtainPCDNChunk();
            this.mPcdnChunk = pCDNChunkObtainPCDNChunk;
            if (pCDNChunkObtainPCDNChunk == null) {
                return;
            } else {
                downloadChunk();
            }
        }
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("PCDNChunkRunnableModule", this.mDownloadInfo, "run", "Run End");
        }
    }

    public void setFuture(Future future) {
        this.mFuture = future;
    }

    @Override // com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule, com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback
    public boolean onProgress(long j) {
        if (this.mPcdnChunkUrlPolicy.isPCDN()) {
            this.mPcdnBandwidthSampler.addPcdnSample(j);
        }
        return this.mPcdnChunkProgressManager.onProgress(this.mPcdnChunk.mIndex, j);
    }

    private Throwable doDownload(String str, boolean z) {
        if (Logger.debugScene(this.mDownloadInfo)) {
            DownloadInfo downloadInfo = this.mDownloadInfo;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Before Url:");
            sb.append(str);
            sb.append(" isPcdn:");
            sb.append(z);
            sb.append(" index:");
            sb.append(this.mPcdnChunk.mIndex);
            Logger.taskDebug("PCDNChunkRunnableModule", downloadInfo, "doDownload", StringBuilderCache.release(sb));
        }
        this.mPcdnStats.beforeDownload(str, z);
        PCDNChunk pCDNChunk = this.mPcdnChunk;
        List<HttpHeader> listBuildRequestHeader = buildRequestHeader(pCDNChunk.mStartOffset, pCDNChunk.mEndOffset, true);
        PCDNChunk pCDNChunk2 = this.mPcdnChunk;
        long j = pCDNChunk2.mEndOffset;
        long j2 = pCDNChunk2.mStartOffset;
        long j3 = 1 + (j - j2);
        try {
            IDownloadHttpConnection iDownloadHttpConnectionSendRequest = sendRequest(str, listBuildRequestHeader, j2);
            this.mHttpConnection = iDownloadHttpConnectionSendRequest;
            DownloadSingleResponseHandler downloadSingleResponseHandler = new DownloadSingleResponseHandler(this.mCommonParams, iDownloadHttpConnectionSendRequest, this.mPcdnChunk.mStartOffset, j3, this);
            this.mSingleResponseHandler = downloadSingleResponseHandler;
            downloadSingleResponseHandler.handleResponse();
            this.mPcdnChunkProgressManager.onDownloadChunkFinish(this.mPcdnChunk.mIndex);
            th = null;
        } catch (Throwable th) {
            th = th;
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.pcdn.PCDNChunkRunnableModule", "doDownload", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            this.mPcdnChunkUrlPolicy.onError();
            if (Logger.debugScene(this.mDownloadInfo)) {
                DownloadInfo downloadInfo2 = this.mDownloadInfo;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("OnError index:");
                sb2.append(this.mPcdnChunk.mIndex);
                Logger.taskDebug("PCDNChunkRunnableModule", downloadInfo2, "doDownload", StringBuilderCache.release(sb2));
            }
        }
        this.mPcdnStats.afterDownload(str, this.mPcdnChunk.mStartOffset, z, checkStop(), this.mHttpConnection, this.mSingleResponseHandler, th);
        DownloadSingleResponseHandler downloadSingleResponseHandler2 = this.mSingleResponseHandler;
        if (downloadSingleResponseHandler2 != null) {
            this.mPcdnChunk.mStartOffset = downloadSingleResponseHandler2.getCurOffset();
        }
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("PCDNChunkRunnableModule", this.mDownloadInfo, "doDownload", "After Url:" + str + " isPcdn:" + z + " index:" + this.mPcdnChunk.mIndex);
        }
        return th;
    }

    public PCDNChunkRunnableModule(PCDNChunkProgressManager pCDNChunkProgressManager, PCDNChunkAllocater pCDNChunkAllocater, PCDNBandwidthSampler pCDNBandwidthSampler, PCDNStats pCDNStats, PCDNChunkUrlPolicy pCDNChunkUrlPolicy, int i, IDownloadChunkCallback iDownloadChunkCallback) {
        this.mPcdnChunkProgressManager = pCDNChunkProgressManager;
        this.mPcdnChunkAllocater = pCDNChunkAllocater;
        this.mPcdnBandwidthSampler = pCDNBandwidthSampler;
        pCDNBandwidthSampler.register(this);
        this.mPcdnStats = pCDNStats;
        this.mOuterPcdnChunkUrlPolicy = pCDNChunkUrlPolicy;
        this.mChunkRetryCount = i;
        this.mDownloadChunkCallback = iDownloadChunkCallback;
    }
}
