package com.ss.android.socialbase.downloader.core.module.pcdn;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.core.IDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule;
import com.ss.android.socialbase.downloader.core.module.DownloadCommonParams;
import com.ss.android.socialbase.downloader.core.module.pcdn.PCDNChunkRunnableModule;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadFileExistException;
import com.ss.android.socialbase.downloader.exception.DownloadPCDNException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadPCDNSegmentModule extends BaseDownloadNetworkModule implements PCDNChunkRunnableModule.IDownloadChunkCallback {
    public int mChunkRetryCount;
    public List<PCDNChunkRunnableModule> mChunkRunnables = new CopyOnWriteArrayList();
    public int mChunkThreadCount;
    public IDownloadHttpConnection mConnection;
    public Throwable mError;
    public long mMaxChunkLength;
    public PCDNBandwidthSampler mPcdnBandwidthSampler;
    public PCDNChunkAllocater mPcdnChunkAllocater;
    public PCDNChunkProgressManager mPcdnChunkProgressManager;
    public PCDNChunkUrlPolicy mPcdnChunkUrlPolicy;
    public long mPcdnDegradeBandWidthLimit;
    public int mPcdnDegradeSampleCount;
    public PCDNStats mPcdnStats;

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void cancel() {
        closeConnection(this.mConnection);
        Iterator<PCDNChunkRunnableModule> it = this.mChunkRunnables.iterator();
        while (it.hasNext()) {
            it.next().cancel();
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void pause() {
        closeConnection(this.mConnection);
        Iterator<PCDNChunkRunnableModule> it = this.mChunkRunnables.iterator();
        while (it.hasNext()) {
            it.next().pause();
        }
    }

    private void checkTotalSize() throws Throwable {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadPCDNSegmentModule", this.mDownloadInfo, "checkTotalSize", "Run");
        }
        long totalBytes = this.mDownloadInfo.getTotalBytes();
        if (totalBytes <= 0 || this.mCommonParams.mNeedCheckIfModified) {
            fetchTotalSize();
            totalBytes = this.mDownloadInfo.getTotalBytes();
        }
        if (totalBytes > 0) {
            checkMaxBytes(totalBytes, this.mDownloadInfo.getMaxBytes());
            if (Logger.debugScene(this.mDownloadInfo)) {
                DownloadInfo downloadInfo = this.mDownloadInfo;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TotalSize: ");
                sb.append(totalBytes);
                Logger.taskDebug("DownloadPCDNSegmentModule", downloadInfo, "checkTotalSize", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        throw new BaseException(1090, "pcdn content-length empty");
    }

    private void init() {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadPCDNSegmentModule", this.mDownloadInfo, "init", "Run");
        }
        DownloadCommonParams downloadCommonParams = this.mCommonParams;
        this.mPcdnChunkProgressManager = new PCDNChunkProgressManager(this, downloadCommonParams.mDownloadCache, downloadCommonParams.mDownloadInfo);
        this.mPcdnChunkAllocater = new PCDNChunkAllocater(this.mCommonParams.mDownloadInfo, this.mMaxChunkLength);
        this.mPcdnBandwidthSampler = new PCDNBandwidthSampler(this.mCommonParams.mDownloadInfo.getId(), this.mPcdnDegradeBandWidthLimit, this.mPcdnDegradeSampleCount);
        if (this.mPcdnStats == null) {
            this.mPcdnStats = new PCDNStats(this.mDownloadInfo, this.mChunkRetryCount);
        }
        this.mChunkRunnables.clear();
        this.mError = null;
    }

    private void doDownload() throws Throwable {
        Throwable th;
        long firstOffset = DownloadHelper.getFirstOffset(this.mDownloadInfo) + this.mDownloadInfo.getStartOffset();
        int iCeil = (int) Math.ceil(((this.mDownloadInfo.getTotalBytes() - firstOffset) * 1.0d) / this.mMaxChunkLength);
        int i = this.mChunkThreadCount;
        if (iCeil < i) {
            i = iCeil;
        }
        if (Logger.debugScene(this.mDownloadInfo)) {
            DownloadInfo downloadInfo = this.mDownloadInfo;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("StartOffset:");
            sb.append(firstOffset);
            sb.append(" chunkCount:");
            sb.append(iCeil);
            sb.append(" threadCount:");
            sb.append(i);
            Logger.taskDebug("DownloadPCDNSegmentModule", downloadInfo, "doDownload", StringBuilderCache.release(sb));
        }
        for (int i2 = 0; i2 < i; i2++) {
            PCDNChunkRunnableModule pCDNChunkRunnableModule = new PCDNChunkRunnableModule(this.mPcdnChunkProgressManager, this.mPcdnChunkAllocater, this.mPcdnBandwidthSampler, this.mPcdnStats, this.mPcdnChunkUrlPolicy, this.mChunkRetryCount, this);
            pCDNChunkRunnableModule.init(this.mCommonParams);
            pCDNChunkRunnableModule.setFuture(DownloadComponentManager.getChunkDownloadThreadExecutorService().submit(pCDNChunkRunnableModule));
            this.mChunkRunnables.add(pCDNChunkRunnableModule);
        }
        Iterator<PCDNChunkRunnableModule> it = this.mChunkRunnables.iterator();
        while (it.hasNext()) {
            try {
                it.next().getFuture().get();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.soc26.dow.co.mod.pcdn.DownloadPCDNSegmentModule", "doDownload", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadPCDNSegmentModule", this.mDownloadInfo, "doDownload", "ChunkRunnable End");
        }
        this.mPcdnBandwidthSampler.stopSampling();
        this.mPcdnStats.collectPCDNStats();
        if (!checkTaskFinishByUser() && (th = this.mError) != null) {
            if (th instanceof BaseException) {
                throw th;
            }
            throw new BaseException(1000, this.mError);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x009b A[Catch: all -> 0x0111, TRY_LEAVE, TryCatch #3 {all -> 0x0111, blocks: (B:5:0x0031, B:18:0x008c, B:20:0x009b, B:44:0x0109, B:46:0x010b, B:47:0x0110), top: B:59:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0109 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void fetchTotalSize() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 324
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.core.module.pcdn.DownloadPCDNSegmentModule.fetchTotalSize():void");
    }

    @Override // com.ss.android.socialbase.downloader.core.module.pcdn.PCDNChunkRunnableModule.IDownloadChunkCallback
    public void onError(Throwable th) {
        this.mError = th;
        cancel();
    }

    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public IDownloadModule init(DownloadCommonParams downloadCommonParams) {
        JSONObject jSONObjectOptJSONObject = downloadCommonParams.mSetting.optJSONObject("pcdn_config");
        if (jSONObjectOptJSONObject != null) {
            if ((downloadCommonParams.mDownloadInfo.getPcdnUrls() == null || downloadCommonParams.mDownloadInfo.getPcdnUrls().isEmpty()) && (downloadCommonParams.mDownloadInfo.getCdnUrls() == null || downloadCommonParams.mDownloadInfo.getCdnUrls().isEmpty())) {
                return null;
            }
            initImpl(jSONObjectOptJSONObject);
            super.init(downloadCommonParams);
            return this;
        }
        return null;
    }

    private void initImpl(JSONObject jSONObject) {
        this.mMaxChunkLength = jSONObject.optLong("max_chunk_length");
        this.mChunkThreadCount = jSONObject.optInt("thread_count");
        this.mChunkRetryCount = jSONObject.optInt("chunk_retry_count");
        this.mPcdnDegradeBandWidthLimit = jSONObject.optLong("pcdn_degrade_bandwidth_limit");
        int iOptInt = jSONObject.optInt("pcdn_degrade_sample_count");
        this.mPcdnDegradeSampleCount = iOptInt;
        if (this.mMaxChunkLength <= 0) {
            this.mMaxChunkLength = 2097152L;
        }
        if (this.mChunkThreadCount <= 0) {
            this.mChunkThreadCount = 3;
        }
        if (this.mChunkThreadCount > 6) {
            this.mChunkThreadCount = 6;
        }
        if (this.mChunkRetryCount > 20) {
            this.mChunkRetryCount = 20;
        }
        if (iOptInt < 3) {
            this.mPcdnDegradeSampleCount = 3;
        }
    }

    @Override // com.ss.android.socialbase.downloader.core.module.BaseDownloadNetworkModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) throws DownloadPCDNException, DownloadFileExistException {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadPCDNSegmentModule", this.mDownloadInfo, "proceed", "Run");
        }
        if (hasRunNetworkProceed(iDownloadModuleChain, true)) {
            return;
        }
        try {
            checkTotalSize();
            if (checkTaskFinishByUser()) {
                return;
            }
            init();
            doDownload();
            iDownloadModuleChain.proceed();
        } catch (DownloadFileExistException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.co.mod.pcdn.DownloadPCDNSegmentModule", "pro26", "com/ss/android/socialbase/downloader/exception/DownloadFileExistException", ProfileManager.VERSION);
            throw e;
        } catch (BaseException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.soc26.dow.co.mod.pcdn.DownloadPCDNSegmentModule", "pro26", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
            throw new DownloadPCDNException(e2.getErrorCode(), e2.getErrorMessage());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.co.mod.pcdn.DownloadPCDNSegmentModule", "pro26", "java/lang/Throwable", ProfileManager.VERSION);
            throw new DownloadPCDNException(1000, th.getMessage());
        }
    }
}
