package com.ss.android.socialbase.downloader.segment;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.NetworkFailoverStrategy;
import com.ss.android.socialbase.downloader.downloader.NetworkRetryStrategy;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.HttpResponse;
import com.ss.android.socialbase.downloader.network.IDownloadHttpConnection;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadStenographer;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Future;

/* loaded from: classes35.dex */
public class SegmentReader implements Runnable {
    public CallbackRunnable _d_p;
    public volatile boolean changeSegment;
    public volatile boolean closed;
    public volatile long connectEndTime;
    public volatile long connectStartTime;
    public String curHostIp;
    public String curHostRealIp;
    public int curRetryCount;
    public volatile Segment curSegment;
    public String curUrl;
    public final DownloadInfo downloadInfo;
    public final DownloadTask downloadTask;
    public volatile long endOffsetInConnection;
    public boolean exited;
    public boolean failed;
    public BaseException failedException;
    public NetworkFailoverStrategy failoverStrategy;
    public Future future;
    public final ISegmentCallback host;
    public IDownloadHttpConnection httpConnection;
    public HttpResponse httpResponse;
    public boolean httpsToHttpRetryUsed;
    public long lastConnectStartTime;
    public boolean mCanSleep;
    public final IBufferPool pool;
    public volatile long readBytes;
    public volatile long readEndTime;
    public volatile long readStartTime;
    public volatile boolean reconnect;
    public int retryCount;
    public NetworkRetryStrategy retryStrategy;
    public int segmentApplyRetryTimes;
    public volatile long segmentNewEndOffset;
    public final DownloadSetting setting;
    public long startOffsetInConnection;
    public DownloadStenographer stenographer;
    public int switchUrlTimes;
    public Thread thread;
    public volatile boolean threadDirty;
    public final int threadIndex;
    public UrlRecord urlRecord;
    public final List<Segment> succeedSegments = new ArrayList();
    public volatile long curSegmentReadOffset = -1;

    public int getCurRetryCount() {
        return this.curRetryCount;
    }

    public long getCurSegmentReadOffset() {
        return this.curSegmentReadOffset;
    }

    public BaseException getFailedException() {
        return this.failedException;
    }

    public int getRetryCount() {
        return this.retryCount;
    }

    public long getStartOffsetInConnection() {
        return this.startOffsetInConnection;
    }

    public boolean isExited() {
        return this.exited;
    }

    public boolean isFailed() {
        return this.failed;
    }

    private void initParams() {
        this.httpsToHttpRetryUsed = false;
        resetRetryTimes();
    }

    public void reconnect() {
        reconnect(false);
    }

    private long refreshSegmentEndOffset() {
        long j = this.segmentNewEndOffset;
        this.segmentNewEndOffset = 0L;
        if (j <= 0) {
            return Long.MAX_VALUE;
        }
        return j;
    }

    public long getReadBytes() {
        long readingBytes;
        synchronized (this.host) {
            readingBytes = this.readBytes + getReadingBytes();
        }
        return readingBytes;
    }

    private void releaseDownload() {
        this.lastConnectStartTime = this.connectStartTime;
        this.connectStartTime = -1L;
        this.connectEndTime = -1L;
        this.readStartTime = -1L;
        this.readEndTime = -1L;
        closeConnection();
    }

    private void resetRetryTimes() {
        int backUpUrlRetryCount;
        if (this.urlRecord.isMainUrl) {
            backUpUrlRetryCount = this.downloadInfo.getRetryCount();
        } else {
            backUpUrlRetryCount = this.downloadInfo.getBackUpUrlRetryCount();
        }
        this.retryCount = backUpUrlRetryCount;
        this.curRetryCount = 0;
        this.retryStrategy.reset();
    }

    public long getReadingBytes() {
        synchronized (this.host) {
            long j = this.curSegmentReadOffset;
            long j2 = this.startOffsetInConnection;
            if (j2 < 0 || j <= j2) {
                return 0L;
            }
            return j - j2;
        }
    }

    private void closeConnection() {
        IDownloadHttpConnection iDownloadHttpConnection = this.httpConnection;
        if (iDownloadHttpConnection != null) {
            try {
                if (Logger.debug()) {
                    int id = this.downloadInfo.getId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Thread: ");
                    sb.append(this.threadIndex);
                    Logger.taskDebug("SegmentReader", id, "closeConnection", StringBuilderCache.release(sb));
                }
                iDownloadHttpConnection.end();
                iDownloadHttpConnection.cancel();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.segment.SegmentReader", "closeConnection", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void updateReadBytes() {
        UrlRecord urlRecord = this.urlRecord;
        try {
            synchronized (this.host) {
                long readingBytes = getReadingBytes();
                if (readingBytes > 0) {
                    this.readBytes += readingBytes;
                    urlRecord.increaseDownloadBytes(readingBytes);
                }
                this.curSegmentReadOffset = -1L;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.segment.SegmentReader", "updateReadBytes", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void close() {
        if (Logger.debug()) {
            int id = this.downloadInfo.getId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ThreadIndex: ");
            sb.append(this.threadIndex);
            Logger.taskDebug("SegmentReader", id, "close", StringBuilderCache.release(sb));
        }
        synchronized (this) {
            this.closed = true;
            this.threadDirty = true;
        }
        closeConnection();
        Future future = this.future;
        if (future != null) {
            this.future = null;
            try {
                future.cancel(true);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.segment.SegmentReader", "clo", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x00f4, code lost:
    
        r12.curSegment = null;
        r0 = r12.host;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void run() throws java.lang.SecurityException, java.lang.IllegalArgumentException {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.segment.SegmentReader.run():void");
    }

    public void setExited(boolean z) {
        this.exited = z;
    }

    public void setFailed(boolean z) {
        this.failed = z;
    }

    public void setFuture(Future future) {
        this.future = future;
    }

    private void doConnect(Segment segment) throws Throwable {
        createConnection(segment);
        this.host.onSegmentConnected(this, segment, this.urlRecord, this.httpResponse);
        this.urlRecord.recordSucceed();
    }

    public boolean adjustSegmentEndOffset(long j) {
        long j2 = this.endOffsetInConnection;
        if (j <= 0 && j2 > 0) {
            return false;
        }
        if (j > j2 && j2 > 0) {
            return false;
        }
        this.segmentNewEndOffset = j;
        this.threadDirty = true;
        return true;
    }

    public boolean switchUrlRecord(UrlRecord urlRecord) {
        int i = this.switchUrlTimes;
        if (i >= 30) {
            return false;
        }
        this.switchUrlTimes = i + 1;
        UrlRecord urlRecord2 = this.urlRecord;
        if (urlRecord2 != null) {
            urlRecord2.recordUnUse(this);
        }
        urlRecord.recordUse(this);
        this.urlRecord = urlRecord;
        resetRetryTimes();
        return true;
    }

    private boolean checkCanUseHttpsToHttpRetry(BaseException baseException) {
        if (!DownloadHelper.isHttpsError(baseException)) {
            return false;
        }
        String str = this.urlRecord.url;
        if (TextUtils.isEmpty(str) || !str.startsWith("https") || !this.downloadInfo.isNeedHttpsToHttpRetry() || this.httpsToHttpRetryUsed) {
            return false;
        }
        this.httpsToHttpRetryUsed = true;
        resetRetryTimes();
        return true;
    }

    public long getCurSegmentDownloadSpeed(long j) {
        long j2 = this.readStartTime;
        if (j2 <= 0) {
            return -1L;
        }
        long j3 = j - j2;
        if (j3 <= 0) {
            return -1L;
        }
        long j4 = this.curSegmentReadOffset;
        long j5 = this.startOffsetInConnection;
        if (j5 < 0 || j4 < j5) {
            return 0L;
        }
        return (j4 - j5) / j3;
    }

    public void markProgress(long j) {
        long j2 = this.curSegmentReadOffset;
        DownloadStenographer downloadStenographer = this.stenographer;
        if (j2 >= 0 && downloadStenographer != null) {
            if (Logger.debug()) {
                int id = this.downloadInfo.getId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("CurSegmentReadOffset = ");
                sb.append(j2);
                sb.append(", threadIndex = ");
                sb.append(this.threadIndex);
                Logger.taskDebug("SegmentReader", id, "markProgress", StringBuilderCache.release(sb));
            }
            downloadStenographer.markProgress(j2, j);
        }
    }

    public void reconnect(boolean z) {
        if (Logger.debug()) {
            int id = this.downloadInfo.getId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ThreadIndex: ");
            sb.append(this.threadIndex);
            Logger.taskDebug("SegmentReader", id, "reconnect", StringBuilderCache.release(sb));
        }
        synchronized (this) {
            this.changeSegment = z;
            this.reconnect = true;
            this.threadDirty = true;
        }
        closeConnection();
        Thread thread = this.thread;
        if (thread != null) {
            try {
                if (Logger.debug()) {
                    int id2 = this.downloadInfo.getId();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Interrupt ThreadIndex: ");
                    sb2.append(this.threadIndex);
                    Logger.taskDebug("SegmentReader", id2, "reconnect", StringBuilderCache.release(sb2));
                }
                thread.interrupt();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.segment.SegmentReader", "reconnect", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x009e A[EDGE_INSN: B:52:0x009e->B:33:0x009e BREAK  A[LOOP:0: B:46:0x000d->B:28:0x0090], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean download(com.ss.android.socialbase.downloader.segment.Segment r11) {
        /*
            r10 = this;
            java.lang.String r6 = "java/lang/Throwable"
            java.lang.String r5 = "download"
            java.lang.String r4 = "1"
            java.lang.String r3 = "dow"
            java.lang.String r2 = "c.s.a.soc26.dow.segment.SegmentReader"
            r10.initParams()
        Ld:
            r10.doConnect(r11)     // Catch: java.lang.Throwable -> L15 com.ss.android.socialbase.downloader.segment.SegmentApplyException -> La2
            r10.loopAndRead(r11)     // Catch: java.lang.Throwable -> L15 com.ss.android.socialbase.downloader.segment.SegmentApplyException -> La2
            goto L95
        L15:
            r7 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r2, r3, r6, r4)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r8 = "SegmentReader"
            com.ss.android.socialbase.downloader.model.DownloadInfo r0 = r10.downloadInfo     // Catch: java.lang.Throwable -> Lab
            int r1 = r0.getId()     // Catch: java.lang.Throwable -> Lab
            java.lang.StringBuilder r9 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> Lab
            java.lang.String r0 = "e = "
            r9.append(r0)     // Catch: java.lang.Throwable -> Lab
            r9.append(r7)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r0 = ", threadIndex = "
            r9.append(r0)     // Catch: java.lang.Throwable -> Lab
            int r0 = r10.threadIndex     // Catch: java.lang.Throwable -> Lab
            r9.append(r0)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r0 = ", reconnect = "
            r9.append(r0)     // Catch: java.lang.Throwable -> Lab
            boolean r0 = r10.reconnect     // Catch: java.lang.Throwable -> Lab
            r9.append(r0)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r0 = ", closed = "
            r9.append(r0)     // Catch: java.lang.Throwable -> Lab
            boolean r0 = r10.closed     // Catch: java.lang.Throwable -> Lab
            r9.append(r0)     // Catch: java.lang.Throwable -> Lab
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r9)     // Catch: java.lang.Throwable -> Lab
            com.ss.android.socialbase.downloader.logger.Logger.taskError(r8, r1, r5, r0)     // Catch: java.lang.Throwable -> Lab
            boolean r0 = r10.closed     // Catch: java.lang.Throwable -> Lab
            r1 = 0
            if (r0 == 0) goto L58
            goto L9a
        L58:
            boolean r0 = r10.reconnect     // Catch: java.lang.Throwable -> Lab
            if (r0 == 0) goto L76
            r10.reconnect = r1     // Catch: java.lang.Throwable -> Lab
            java.lang.Thread.interrupted()     // Catch: java.lang.Throwable -> L62
            goto L69
        L62:
            r0 = move-exception
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, r2, r3, r6, r4)     // Catch: java.lang.Throwable -> Lab
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r0)     // Catch: java.lang.Throwable -> Lab
        L69:
            boolean r0 = r10.changeSegment     // Catch: java.lang.Throwable -> Lab
            if (r0 == 0) goto L90
            r10.changeSegment = r1     // Catch: java.lang.Throwable -> Lab
            com.ss.android.socialbase.downloader.segment.SegmentApplyException r1 = new com.ss.android.socialbase.downloader.segment.SegmentApplyException     // Catch: java.lang.Throwable -> Lab
            r0 = 5
            r1.<init>(r0, r5)     // Catch: java.lang.Throwable -> Lab
            throw r1     // Catch: java.lang.Throwable -> Lab
        L76:
            boolean r0 = r7 instanceof com.ss.android.socialbase.downloader.exception.BaseException     // Catch: java.lang.Throwable -> Lab
            if (r0 == 0) goto L85
            com.ss.android.socialbase.downloader.exception.BaseException r7 = (com.ss.android.socialbase.downloader.exception.BaseException) r7     // Catch: java.lang.Throwable -> Lab
            if (r7 == 0) goto L9e
        L7e:
            boolean r0 = r10.handleFailedAndCheckRetry(r11, r7)     // Catch: java.lang.Throwable -> Lab
            if (r0 == 0) goto L9e
            goto L90
        L85:
            com.ss.android.socialbase.downloader.utils.DownloadHelper.parseException(r7, r5)     // Catch: com.ss.android.socialbase.downloader.exception.BaseException -> L89 java.lang.Throwable -> Lab
            goto L9e
        L89:
            r7 = move-exception
            java.lang.String r0 = "com/ss/android/socialbase/downloader/exception/BaseException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r7, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> Lab
            goto L7e
        L90:
            r10.releaseDownload()
            goto Ld
        L95:
            r10.releaseDownload()
            r0 = 1
            return r0
        L9a:
            r10.releaseDownload()
            return r1
        L9e:
            r10.releaseDownload()
            return r1
        La2:
            r1 = move-exception
            java.lang.String r0 = "com/ss/android/socialbase/downloader/segment/SegmentApplyException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r2, r3, r0, r4)     // Catch: java.lang.Throwable -> Lab
            r10.failedException = r1     // Catch: java.lang.Throwable -> Lab
            throw r1     // Catch: java.lang.Throwable -> Lab
        Lab:
            r0 = move-exception
            r10.releaseDownload()
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.segment.SegmentReader.download(com.ss.android.socialbase.downloader.segment.Segment):boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x00b7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00db A[Catch: all -> 0x0132, BaseException -> 0x0137, TRY_ENTER, TRY_LEAVE, TryCatch #13 {BaseException -> 0x0137, all -> 0x0132, blocks: (B:14:0x00b7, B:16:0x00bd, B:18:0x00c3, B:22:0x00db, B:25:0x0125), top: B:107:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0125 A[Catch: all -> 0x0132, BaseException -> 0x0137, TRY_ENTER, TryCatch #13 {BaseException -> 0x0137, all -> 0x0132, blocks: (B:14:0x00b7, B:16:0x00bd, B:18:0x00c3, B:22:0x00db, B:25:0x0125), top: B:107:0x00b7 }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0140  */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void createConnection(com.ss.android.socialbase.downloader.segment.Segment r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 549
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.segment.SegmentReader.createConnection(com.ss.android.socialbase.downloader.segment.Segment):void");
    }

    /*  JADX ERROR: JadxRuntimeException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Can't find top splitter block for handler:B:92:0x01b5
        	at jadx.core.utils.BlockUtils.getTopSplitterForHandler(BlockUtils.java:1178)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.collectHandlerRegions(ExcHandlersRegionMaker.java:53)
        	at jadx.core.dex.visitors.regions.maker.ExcHandlersRegionMaker.process(ExcHandlersRegionMaker.java:38)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:27)
        */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:285:0x014c A[EDGE_INSN: B:285:0x014c->B:66:0x014c BREAK  A[LOOP:0: B:275:0x00f4->B:80:0x0178], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0162 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0163 A[Catch: all -> 0x0266, BaseException -> 0x0268, TryCatch #35 {BaseException -> 0x0268, all -> 0x0266, blocks: (B:69:0x0152, B:103:0x01c6, B:72:0x0163, B:74:0x0169, B:76:0x016f, B:104:0x01cd, B:105:0x01d1), top: B:270:0x0152 }] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v15, types: [com.ss.android.socialbase.downloader.segment.Buffer] */
    /* JADX WARN: Type inference failed for: r7v18 */
    /* JADX WARN: Type inference failed for: r7v27, types: [long] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void loopAndRead(com.ss.android.socialbase.downloader.segment.Segment r30) {
        /*
            Method dump skipped, instructions count: 1148
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.segment.SegmentReader.loopAndRead(com.ss.android.socialbase.downloader.segment.Segment):void");
    }

    public long getRecentDownloadSpeed(long j, long j2) {
        DownloadStenographer downloadStenographer = this.stenographer;
        if (downloadStenographer == null) {
            return -1L;
        }
        return downloadStenographer.getRecentDownloadSpeed(j, j2);
    }

    private Buffer probeFirstBuffer(IBufferPool iBufferPool, InputStream inputStream) throws Throwable {
        int i;
        Buffer bufferObtain = iBufferPool.obtain();
        try {
            i = inputStream.read(bufferObtain.data);
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (i != -1) {
                bufferObtain.size = i;
                if (i == -1) {
                    iBufferPool.recycle(bufferObtain);
                }
                return bufferObtain;
            }
            throw new BaseException(1073, "probe");
        } catch (Throwable th2) {
            th = th2;
            if (i != -1) {
                throw th;
            }
            iBufferPool.recycle(bufferObtain);
            throw th;
        }
    }

    private boolean handleFailedAndCheckRetry(Segment segment, BaseException baseException) {
        int id = this.downloadInfo.getId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Exception = ");
        sb.append(baseException);
        sb.append(", curRetryCount = ");
        sb.append(this.curRetryCount);
        sb.append(", retryCount = ");
        sb.append(this.retryCount);
        Logger.taskError("SegmentReader", id, "handleFailedAndCheckRetry", StringBuilderCache.release(sb));
        this.failedException = baseException;
        this.urlRecord.recordFailed();
        if (!this.host.onSegmentRetry(this, this.urlRecord, segment, baseException, this.curRetryCount, this.retryCount)) {
            return false;
        }
        int i = this.curRetryCount;
        if (i < this.retryCount) {
            this.curRetryCount = i + 1;
            return true;
        }
        this.failoverStrategy.handleError(baseException);
        if (this.retryStrategy.canRetry(baseException)) {
            this.retryStrategy.doRetry();
            this.downloadInfo.setCurNetworkRetryCount(this.retryStrategy.getTotalRetryCount());
            return true;
        }
        if (checkCanUseHttpsToHttpRetry(baseException)) {
            return true;
        }
        this.host.onSegmentFailed(this, this.urlRecord, segment, baseException);
        return false;
    }

    public SegmentReader(DownloadTask downloadTask, DownloadInfo downloadInfo, SegmentDispatcher segmentDispatcher, IBufferPool iBufferPool, UrlRecord urlRecord, int i) {
        this.downloadTask = downloadTask;
        this.downloadInfo = downloadInfo;
        this.host = segmentDispatcher;
        this.pool = iBufferPool;
        this.setting = DownloadSetting.obtain(downloadInfo.getId());
        this.urlRecord = urlRecord;
        this.threadIndex = i;
        this.retryStrategy = new NetworkRetryStrategy(downloadInfo);
        this.failoverStrategy = new NetworkFailoverStrategy(downloadInfo);
    }
}
