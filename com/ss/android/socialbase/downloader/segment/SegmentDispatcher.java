package com.ss.android.socialbase.downloader.segment;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.exception.DownloadHttpException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.socialbase.downloader.model.HttpResponse;
import com.ss.android.socialbase.downloader.monitor.DownloadMonitorHelper;
import com.ss.android.socialbase.downloader.network.DownloadDnsManager;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.thread.DownloadWatchDog;
import com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.socialbase.downloader.utils.DownloadStenographer;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public class SegmentDispatcher implements ISegmentCallback, DownloadDnsManager.Callback {
    public final BufferQueue bufferQueue;
    public volatile boolean canceled;
    public long connectTimeout;
    public final boolean debug;
    public final DownloadInfo downloadInfo;
    public final DownloadTask downloadTask;
    public BaseException failedException;
    public HttpResponse firstBackupUrlHttpResponse;
    public final IDownloadRunnableCallback hostCallback;
    public volatile boolean isAllContentDownloaded;
    public long lastReconnectTime;
    public HttpResponse mainUrlHttpResponse;
    public volatile boolean paused;
    public float poorSpeedRatio;
    public long readTimeout;
    public int reconnectCount;
    public final DownloadStenographer stenographer;
    public final SegmentStrategy strategy;
    public long totalLength;
    public int urlIndex;
    public final DownloadWatchDog watchDog;
    public final MultiSegmentWriter writer;
    public final List<SegmentReader> readers = new ArrayList();
    public final List<UrlRecord> urlRecords = new ArrayList();
    public volatile boolean needWaitDnsResolve = true;
    public final LinkedList<Segment> toDispatchSegments = new LinkedList<>();
    public final List<Segment> dispatchedSegments = new ArrayList();
    public final Object firstConnectionLock = new Object();
    public volatile boolean allReaderFailed = false;
    public final DownloadWatchDog.IWatcher connectWatcher = new DownloadWatchDog.IWatcher() { // from class: com.ss.android.socialbase.downloader.segment.SegmentDispatcher.1
        public int watchTimes;

        @Override // com.ss.android.socialbase.downloader.thread.DownloadWatchDog.IWatcher
        public long onScheduleWatch() {
            if (SegmentDispatcher.this.canceled || SegmentDispatcher.this.paused) {
                return -1L;
            }
            synchronized (SegmentDispatcher.this) {
                SegmentDispatcher segmentDispatcher = SegmentDispatcher.this;
                if (segmentDispatcher.mainUrlHttpResponse != null || segmentDispatcher.firstBackupUrlHttpResponse != null) {
                    return -1L;
                }
                long j = segmentDispatcher.connectTimeout;
                if (j <= 0) {
                    return -1L;
                }
                this.watchTimes++;
                SegmentReader segmentReaderFindEarliestConnectTimeoutReader = segmentDispatcher.findEarliestConnectTimeoutReader(false, System.currentTimeMillis(), j);
                if (segmentReaderFindEarliestConnectTimeoutReader != null) {
                    if (Logger.debug()) {
                        Logger.taskDebug("SegmentDispatcher", SegmentDispatcher.this.downloadInfo.getId(), "onScheduleWatch", "connectWatcher: switchUrl and reconnect");
                    }
                    SegmentDispatcher.this.trySwitchNextUrlForReader(segmentReaderFindEarliestConnectTimeoutReader);
                    segmentReaderFindEarliestConnectTimeoutReader.reconnect();
                    return ((this.watchTimes / SegmentDispatcher.this.urlRecords.size()) + 1) * j;
                }
                return j;
            }
        }
    };
    public final DownloadWatchDog.IWatcher readWatcher = new DownloadWatchDog.IWatcher() { // from class: com.ss.android.socialbase.downloader.segment.SegmentDispatcher.2
        @Override // com.ss.android.socialbase.downloader.thread.DownloadWatchDog.IWatcher
        public long onScheduleWatch() {
            return SegmentDispatcher.this.scheduleWatchRead();
        }
    };

    public static String com_ss_android_socialbase_downloader_segment_SegmentDispatcher_2074974470_java_net_InetAddress_getHostAddress(InetAddress inetAddress) {
        if (HeliosOptimize.shouldSkip(102400, inetAddress)) {
            return inetAddress.getHostAddress();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(102400, inetAddress, objArr)) {
            return inetAddress.getHostAddress();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(2074974470);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String hostAddress = inetAddress.getHostAddress();
        heliosApiHook.postInvoke(102400, "java/net/InetAddress", "getHostAddress", inetAddress, objArr, hostAddress, extraInfo, true);
        return hostAddress;
    }

    private void switchToNextUrl() {
        synchronized (this) {
            this.urlIndex++;
        }
    }

    private long getTotalReadBytes() {
        Iterator<SegmentReader> it = this.readers.iterator();
        long readBytes = 0;
        while (it.hasNext()) {
            readBytes += it.next().getReadBytes();
        }
        return readBytes;
    }

    private void initWatchDog2() {
        if (this.readTimeout > 0) {
            this.lastReconnectTime = System.currentTimeMillis();
            this.watchDog.addWatcher(this.readWatcher, 0L);
        }
    }

    private boolean isAllReaderFailedLocked() {
        Iterator<SegmentReader> it = this.readers.iterator();
        while (it.hasNext()) {
            if (!it.next().isFailed()) {
                return false;
            }
        }
        return true;
    }

    private void initWatchDog() {
        SegmentStrategy segmentStrategy = this.strategy;
        this.connectTimeout = segmentStrategy.getConnectTimeout();
        this.readTimeout = segmentStrategy.getReadTimeout();
        this.poorSpeedRatio = segmentStrategy.getPoorSpeedRatio();
        int i = this.reconnectCount;
        if (i > 0) {
            this.watchDog.addWatcher(this.connectWatcher, i);
        }
    }

    private Segment obtainLeastCompetitorSegment() {
        int competitor;
        Segment segment = null;
        int i = UserPublishActiveness.INVALID_VALUE;
        for (Segment segment2 : this.dispatchedSegments) {
            if (getRemainReadBytes(segment2) > 0 && (competitor = segment2.getCompetitor()) < i) {
                segment = segment2;
                i = competitor;
            }
        }
        return segment;
    }

    private UrlRecord obtainUrl() {
        UrlRecord urlRecord;
        synchronized (this) {
            int size = this.urlIndex % this.urlRecords.size();
            if (this.strategy.urlBalance()) {
                this.urlIndex++;
            }
            urlRecord = this.urlRecords.get(size);
        }
        return urlRecord;
    }

    private void onComplete() {
        if (Logger.debug()) {
            Logger.taskDebug("SegmentDispatcher", this.downloadInfo.getId(), "onComplete", "Run");
        }
        this.bufferQueue.close();
        synchronized (this.firstConnectionLock) {
            this.firstConnectionLock.notify();
        }
    }

    private void waitFirstConnection() throws BaseException {
        BaseException baseException;
        synchronized (this.firstConnectionLock) {
            if (this.mainUrlHttpResponse == null && this.firstBackupUrlHttpResponse == null) {
                this.firstConnectionLock.wait();
            }
        }
        if (this.mainUrlHttpResponse == null && this.firstBackupUrlHttpResponse == null && (baseException = this.failedException) != null) {
            throw baseException;
        }
    }

    public void cancel() {
        if (Logger.debug()) {
            Logger.taskDebug("SegmentDispatcher", this.downloadInfo.getId(), "cancel", "Run");
        }
        this.canceled = true;
        synchronized (this) {
            Iterator<SegmentReader> it = this.readers.iterator();
            while (it.hasNext()) {
                it.next().close();
            }
        }
        this.writer.cancel();
        this.bufferQueue.close();
    }

    public void pause() {
        if (Logger.debug()) {
            Logger.taskDebug("SegmentDispatcher", this.downloadInfo.getId(), "pause", "Run");
        }
        this.paused = true;
        synchronized (this) {
            Iterator<SegmentReader> it = this.readers.iterator();
            while (it.hasNext()) {
                it.next().close();
            }
        }
        this.writer.pause();
        this.bufferQueue.close();
    }

    public long scheduleWatchRead() {
        if (!this.canceled && !this.paused) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            synchronized (this) {
                markProgress(jCurrentTimeMillis);
                long readTimeout = this.strategy.getReadTimeout();
                if (readTimeout > 0) {
                    long j = this.lastReconnectTime;
                    if (j > 0 && jCurrentTimeMillis - j > readTimeout && findPoorReadThreadAndReconnect(jCurrentTimeMillis, readTimeout)) {
                        this.lastReconnectTime = jCurrentTimeMillis;
                        this.reconnectCount++;
                    }
                }
            }
            return 2000L;
        }
        return -1L;
    }

    private void dispatchReadThread() {
        int threadCount;
        int i = 1;
        if (this.totalLength > 0 && !this.needWaitDnsResolve) {
            threadCount = this.strategy.getThreadCount();
            int segmentMinInitSize = (int) (this.totalLength / this.strategy.getSegmentMinInitSize());
            if (threadCount > segmentMinInitSize) {
                threadCount = segmentMinInitSize;
            }
        } else {
            threadCount = 1;
        }
        if (Logger.debug()) {
            int id = this.downloadInfo.getId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TotalLength = ");
            sb.append(this.totalLength);
            sb.append(", threadCount = ");
            sb.append(threadCount);
            Logger.taskDebug("SegmentDispatcher", id, "dispatchReadThread", StringBuilderCache.release(sb));
        }
        if (threadCount > 0) {
            i = threadCount;
        }
        synchronized (this) {
            while (this.readers.size() < i) {
                if (!this.paused && !this.canceled) {
                    dispatchReadThreadOnce(obtainUrl());
                    if (this.strategy.segmentOneByOne()) {
                        break;
                    }
                } else {
                    return;
                }
            }
        }
    }

    private void initDns() {
        List<String> backUpUrls;
        int ipStrategy = this.strategy.getIpStrategy();
        if (ipStrategy <= 0) {
            this.needWaitDnsResolve = false;
            dispatchReadThread();
            return;
        }
        DownloadDnsManager downloadDnsManager = DownloadDnsManager.getInstance();
        downloadDnsManager.resolveDnsAsync(this.downloadInfo.getUrl(), this, 2000L);
        if (ipStrategy > 2 && (backUpUrls = this.downloadInfo.getBackUpUrls()) != null) {
            for (String str : backUpUrls) {
                if (!TextUtils.isEmpty(str)) {
                    downloadDnsManager.resolveDnsAsync(str, this, 2000L);
                }
            }
        }
    }

    private void initUrlRecords() {
        this.urlRecords.add(new UrlRecord(this.downloadInfo.getUrl(), true));
        List<String> backUpUrls = this.downloadInfo.getBackUpUrls();
        if (backUpUrls != null) {
            for (String str : backUpUrls) {
                if (!TextUtils.isEmpty(str)) {
                    this.urlRecords.add(new UrlRecord(str, false));
                }
            }
        }
        this.strategy.updateUrlCount(this.urlRecords.size());
    }

    private boolean isAllContentDownloaded() {
        long j = this.totalLength;
        if (j <= 0) {
            this.isAllContentDownloaded = false;
            return false;
        }
        synchronized (this) {
            long firstOffset = SegmentUtils.getFirstOffset(this.dispatchedSegments);
            if (Logger.debug()) {
                int id = this.downloadInfo.getId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FirstOffset: ");
                sb.append(firstOffset);
                Logger.taskDebug("SegmentDispatcher", id, "isAllContentDownloaded", StringBuilderCache.release(sb));
            }
            if (firstOffset >= j) {
                this.isAllContentDownloaded = true;
                return true;
            }
            this.isAllContentDownloaded = false;
            return false;
        }
    }

    private void clearCoveredSegmentLocked() {
        int size;
        if (this.totalLength <= 0 || (size = this.dispatchedSegments.size()) <= 1) {
            return;
        }
        ArrayList arrayList = null;
        int i = 0;
        for (int i2 = 1; i2 < size; i2++) {
            Segment segment = this.dispatchedSegments.get(i);
            Segment segment2 = this.dispatchedSegments.get(i2);
            if (segment.getCurrentOffsetRead() > segment2.getStartOffset() && segment2.getDownloadBytes() <= 0 && segment2.owner == null) {
                if (arrayList == null) {
                    arrayList = new ArrayList(1);
                }
                arrayList.add(segment2);
                if (this.debug && Logger.debug()) {
                    int id = this.downloadInfo.getId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("covered = ");
                    sb.append(segment2);
                    sb.append(", prev = ");
                    sb.append(segment);
                    Logger.taskDebug("SegmentDispatcher", id, "clearCoveredSegmentLocked", StringBuilderCache.release(sb));
                }
            } else if (segment2.getCurrentOffsetRead() > segment.getCurrentOffsetRead()) {
                i++;
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                this.dispatchedSegments.remove(next);
                for (SegmentReader segmentReader : this.readers) {
                    if (segmentReader.curSegment == next) {
                        if (this.debug && Logger.debug()) {
                            int id2 = this.downloadInfo.getId();
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("reconnect, segment = ");
                            sb2.append(next);
                            sb2.append(", threadIndex = ");
                            sb2.append(segmentReader.threadIndex);
                            Logger.taskDebug("SegmentDispatcher", id2, "clearCoveredSegmentLocked", StringBuilderCache.release(sb2));
                        }
                        segmentReader.reconnect(true);
                    }
                }
            }
        }
    }

    private Segment obtainSegmentWhenNoNewSegment() {
        int i = 0;
        while (true) {
            Segment segmentObtainLeastCompetitorSegment = obtainLeastCompetitorSegment();
            if (segmentObtainLeastCompetitorSegment == null) {
                return null;
            }
            SegmentReader segmentReader = segmentObtainLeastCompetitorSegment.owner;
            if (segmentReader == null) {
                return segmentObtainLeastCompetitorSegment;
            }
            if (segmentObtainLeastCompetitorSegment.getCompetitor() >= 2) {
                return null;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            markProgress(jCurrentTimeMillis);
            if (jCurrentTimeMillis - segmentReader.readStartTime > 2000 && isDownloadSpeedPoor(segmentReader, jCurrentTimeMillis - 2000, jCurrentTimeMillis, 500L, 1.0d)) {
                if (this.debug && Logger.debug()) {
                    int id = this.downloadInfo.getId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IsDownloadSpeedPoor segment = ");
                    sb.append(segmentObtainLeastCompetitorSegment);
                    sb.append(", owner.threadIndex = ");
                    sb.append(segmentReader.threadIndex);
                    Logger.taskDebug("SegmentDispatcher", id, "obtainSegmentWhenNoNewSegment", StringBuilderCache.release(sb));
                }
                return segmentObtainLeastCompetitorSegment;
            }
            int i2 = i + 1;
            if (i > 2) {
                if (this.debug && Logger.debug()) {
                    int id2 = this.downloadInfo.getId();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("WaitCount > 2, return segment = ");
                    sb2.append(segmentObtainLeastCompetitorSegment);
                    Logger.taskDebug("SegmentDispatcher", id2, "obtainSegmentWhenNoNewSegment", StringBuilderCache.release(sb2));
                }
                return segmentObtainLeastCompetitorSegment;
            }
            try {
                synchronized (this) {
                    wait(500L);
                }
                i = i2;
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.segment.SegmentDispatcher", "obtainSegmentWhenNoNewSegment", "java/lang/InterruptedException", ProfileManager.VERSION);
                return null;
            }
        }
    }

    private void writeSegments() throws BaseException {
        try {
            this.writer.loopAndWrite(this.bufferQueue);
        } catch (StreamClosedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.dow.segment.SegmentDispatcher", "writeSegments", "com/ss/android/socialbase/downloader/segment/StreamClosedException", ProfileManager.VERSION);
        } catch (BaseException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.soc26.dow.segment.SegmentDispatcher", "writeSegments", "com/ss/android/socialbase/downloader/exception/BaseException", ProfileManager.VERSION);
            int id = this.downloadInfo.getId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DispatchSegments: loopAndWrite e = ");
            sb.append(e2);
            Logger.taskError("SegmentDispatcher", id, "writeSegments", StringBuilderCache.release(sb));
            onError(e2);
            throw e2;
        }
        if (!this.paused && !this.canceled) {
            try {
                synchronized (this) {
                    while (!this.toDispatchSegments.isEmpty()) {
                        Segment segmentPoll = this.toDispatchSegments.poll();
                        if (segmentPoll != null) {
                            arrangeSegmentLocked(this.dispatchedSegments, segmentPoll, true);
                        }
                    }
                    checkDownloadedBytesLocked(this.dispatchedSegments);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.segment.SegmentDispatcher", "writeSegments", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            if (this.allReaderFailed && this.failedException != null) {
                int id2 = this.downloadInfo.getId();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("DispatchSegments: failedException = ");
                sb2.append(this.failedException);
                Logger.taskError("SegmentDispatcher", id2, "writeSegments", StringBuilderCache.release(sb2));
                throw this.failedException;
            }
            if (this.downloadInfo.getCurBytes() != this.downloadInfo.getTotalBytes()) {
                DownloadMonitorHelper.monitorSegmentsError(this.downloadInfo, this.dispatchedSegments);
            }
            if (Logger.debug()) {
                Logger.taskDebug("SegmentDispatcher", this.downloadInfo.getId(), "writeSegments", "DispatchSegments::download finished");
            }
        }
    }

    private long getRemainReadBytes(Segment segment) {
        long remainReadBytes = segment.getRemainReadBytes();
        if (remainReadBytes == -1) {
            long j = this.totalLength;
            if (j > 0) {
                return j - segment.getCurrentOffsetRead();
            }
            return remainReadBytes;
        }
        return remainReadBytes;
    }

    private int indexOfUrl(String str) {
        int size = this.urlRecords.size();
        for (int i = 0; i < size; i++) {
            if (TextUtils.equals(this.urlRecords.get(i).url, str)) {
                return i;
            }
        }
        return -1;
    }

    public boolean trySwitchNextUrlForReader(SegmentReader segmentReader) {
        synchronized (this) {
            UrlRecord urlRecordFindNextUrlLocked = findNextUrlLocked(segmentReader);
            if (urlRecordFindNextUrlLocked == null) {
                return false;
            }
            return segmentReader.switchUrlRecord(urlRecordFindNextUrlLocked);
        }
    }

    private void dispatchReadThreadOnce(UrlRecord urlRecord) {
        SegmentReader segmentReader = new SegmentReader(this.downloadTask, this.downloadInfo, this, this.bufferQueue, urlRecord, this.readers.size());
        this.readers.add(segmentReader);
        segmentReader.setFuture(DownloadComponentManager.getChunkDownloadThreadExecutorService().submit(segmentReader));
    }

    private UrlRecord findNextUrlLocked(SegmentReader segmentReader) {
        UrlRecord next;
        Iterator<UrlRecord> it = this.urlRecords.iterator();
        UrlRecord urlRecord = null;
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next != segmentReader.urlRecord && !next.isCurrentFailed()) {
                    if (urlRecord == null) {
                        urlRecord = next;
                    }
                    if (next.getCurrentUsers() <= 0) {
                        break;
                    }
                }
            } else {
                next = null;
                break;
            }
        }
        if (this.strategy.urlBalance()) {
            if (next != null) {
                return next;
            }
            if (this.strategy.urlBalanceStrictly()) {
                return null;
            }
        }
        return urlRecord;
    }

    private int indexOfSegmentLocked(long j) {
        int size = this.dispatchedSegments.size();
        for (int i = 0; i < size; i++) {
            Segment segment = this.dispatchedSegments.get(i);
            if (segment.getStartOffset() == j) {
                return i;
            }
            if (segment.getStartOffset() > j) {
                return -1;
            }
        }
        return -1;
    }

    private void markProgress(long j) {
        this.stenographer.markProgress(this.downloadInfo.getCurBytes(), j);
        Iterator<SegmentReader> it = this.readers.iterator();
        while (it.hasNext()) {
            it.next().markProgress(j);
        }
    }

    private void onError(BaseException baseException) {
        int id = this.downloadInfo.getId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Exception: ");
        sb.append(baseException);
        Logger.taskError("SegmentDispatcher", id, "onError", StringBuilderCache.release(sb));
        this.failedException = baseException;
        this.bufferQueue.close();
        synchronized (this) {
            Iterator<SegmentReader> it = this.readers.iterator();
            while (it.hasNext()) {
                it.next().close();
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.segment.ISegmentCallback
    public void onReaderRun(SegmentReader segmentReader) {
        if (this.debug && Logger.debug()) {
            int id = this.downloadInfo.getId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ThreadIndex = ");
            sb.append(segmentReader.threadIndex);
            Logger.taskDebug("SegmentDispatcher", id, "onReaderRun", StringBuilderCache.release(sb));
        }
    }

    private void checkDownloadedBytesLocked(List<Segment> list) {
        long downloadedBytes = SegmentUtils.getDownloadedBytes(list);
        if (Logger.debug()) {
            int id = this.downloadInfo.getId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetCurBytes = ");
            sb.append(this.downloadInfo.getCurBytes());
            sb.append(", totalBytes = ");
            sb.append(this.downloadInfo.getTotalBytes());
            sb.append(", downloadedBytes = ");
            sb.append(downloadedBytes);
            Logger.taskDebug("SegmentDispatcher", id, "checkDownloadedBytesLocked", StringBuilderCache.release(sb));
        }
        if (downloadedBytes > this.downloadInfo.getTotalBytes() && this.downloadInfo.getTotalBytes() > 0) {
            downloadedBytes = this.downloadInfo.getTotalBytes();
        }
        if (this.downloadInfo.getCurBytes() != this.downloadInfo.getTotalBytes() && this.downloadInfo.getCurBytes() != downloadedBytes) {
            this.downloadInfo.setCurBytes(downloadedBytes);
        }
    }

    @Override // com.ss.android.socialbase.downloader.segment.ISegmentCallback
    public void onReaderExit(SegmentReader segmentReader) {
        if (Logger.debug()) {
            int id = this.downloadInfo.getId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ThreadIndex = ");
            sb.append(segmentReader.threadIndex);
            Logger.taskDebug("SegmentDispatcher", id, "onReaderExit", StringBuilderCache.release(sb));
        }
        synchronized (this) {
            segmentReader.setExited(true);
            this.readers.remove(segmentReader);
            clearCoveredSegmentLocked();
            if (this.readers.isEmpty()) {
                onComplete();
            } else if (isAllContentDownloaded()) {
                if (Logger.debug()) {
                    Logger.taskDebug("SegmentDispatcher", this.downloadInfo.getId(), "onReaderExit", "allContentDownloaded");
                }
                Iterator<SegmentReader> it = this.readers.iterator();
                while (it.hasNext()) {
                    it.next().close();
                }
                onComplete();
            }
        }
    }

    private void initSegments(List<Segment> list) {
        long totalBytes = this.downloadInfo.getTotalBytes();
        this.totalLength = totalBytes;
        if (totalBytes <= 0) {
            this.totalLength = this.downloadInfo.getExpectFileLength();
            if (Logger.debug()) {
                int id = this.downloadInfo.getId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GetExpectFileLength: ");
                sb.append(this.totalLength);
                Logger.taskDebug("SegmentDispatcher", id, "initSegments", StringBuilderCache.release(sb));
            }
        }
        synchronized (this) {
            this.toDispatchSegments.clear();
            if (list != null && !list.isEmpty()) {
                Iterator<Segment> it = list.iterator();
                while (it.hasNext()) {
                    arrangeSegmentLocked(this.toDispatchSegments, new Segment(it.next()), false);
                }
                fixSegmentsLocked(this.toDispatchSegments);
                checkDownloadedBytesLocked(this.toDispatchSegments);
            } else {
                long startOffset = this.downloadInfo.getStartOffset();
                long endOffset = this.downloadInfo.getEndOffset();
                if (startOffset < 0) {
                    startOffset = 0;
                }
                if (endOffset > 0 && endOffset < startOffset) {
                    int id2 = this.downloadInfo.getId();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("DownloadInfo.getEndOffset invalid, start = ");
                    sb2.append(startOffset);
                    sb2.append(", end = ");
                    sb2.append(endOffset);
                    Logger.taskError("SegmentDispatcher", id2, "initSegments", StringBuilderCache.release(sb2));
                    endOffset = -1;
                }
                arrangeSegmentLocked(this.toDispatchSegments, new Segment(startOffset, endOffset), false);
            }
            if (Logger.debug()) {
                Logger.taskDebug("SegmentDispatcher", this.downloadInfo.getId(), "initSegments", "TotalLength: " + this.totalLength);
            }
        }
    }

    private void validateHttpResponse(HttpResponse httpResponse) throws BaseException {
        HttpResponse httpResponse2 = this.mainUrlHttpResponse;
        if (httpResponse2 == null && (httpResponse2 = this.firstBackupUrlHttpResponse) == null) {
            return;
        }
        long totalLength = httpResponse.getTotalLength();
        long totalLength2 = httpResponse2.getTotalLength();
        if (totalLength != totalLength2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Total len not equals,len=");
            sb.append(totalLength);
            sb.append(",sLen=");
            sb.append(totalLength2);
            sb.append(",code=");
            sb.append(httpResponse.responseCode);
            sb.append(",sCode=");
            sb.append(httpResponse2.responseCode);
            sb.append(",range=");
            sb.append(httpResponse.getContentRange());
            sb.append(",sRange = ");
            sb.append(httpResponse2.getContentRange());
            sb.append(",url = ");
            sb.append(httpResponse.url);
            sb.append(",sUrl=");
            sb.append(httpResponse2.url);
            String strRelease = StringBuilderCache.release(sb);
            Logger.taskError("SegmentDispatcher", this.downloadInfo.getId(), "validateHttpResponse", strRelease);
            if (totalLength > 0 && totalLength2 > 0) {
                throw new BaseException(1074, strRelease);
            }
        }
        String etag = httpResponse.getEtag();
        String etag2 = httpResponse2.getEtag();
        if (!TextUtils.equals(etag, etag2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Etag not equals with main url, etag = ");
            sb2.append(etag);
            sb2.append(", mainEtag = ");
            sb2.append(etag2);
            String strRelease2 = StringBuilderCache.release(sb2);
            Logger.taskError("SegmentDispatcher", this.downloadInfo.getId(), "validateHttpResponse", strRelease2);
            if (!TextUtils.isEmpty(etag) && !TextUtils.isEmpty(etag2) && !etag.equalsIgnoreCase(etag2)) {
                throw new BaseException(1074, strRelease2);
            }
        }
    }

    public boolean downloadSegments(List<Segment> list) {
        try {
            initUrlRecords();
            initSegments(list);
            dispatchReadThread();
            initWatchDog();
            initDns();
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                waitFirstConnection();
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                this.downloadInfo.increaseAllConnectTime(jCurrentTimeMillis2);
                this.downloadInfo.setFirstSpeedTime(jCurrentTimeMillis2);
                if (!this.paused && !this.canceled) {
                    initWatchDog2();
                    writeSegments();
                    return true;
                }
                if (!this.paused && !this.canceled) {
                    if (Logger.debug()) {
                        Logger.taskDebug("SegmentDispatcher", this.downloadInfo.getId(), "downloadSegments", "Finally pause");
                    }
                    pause();
                }
                this.watchDog.release();
                return true;
            } catch (Throwable th) {
                long jCurrentTimeMillis3 = System.currentTimeMillis() - jCurrentTimeMillis;
                this.downloadInfo.increaseAllConnectTime(jCurrentTimeMillis3);
                this.downloadInfo.setFirstSpeedTime(jCurrentTimeMillis3);
                throw th;
            }
        } finally {
            if (!this.paused && !this.canceled) {
                if (Logger.debug()) {
                    Logger.taskDebug("SegmentDispatcher", this.downloadInfo.getId(), "downloadSegments", "Finally pause");
                }
                pause();
            }
            this.watchDog.release();
        }
    }

    private void fixSegmentsLocked(List<Segment> list) {
        Segment segment = list.get(0);
        long startOffset = this.downloadInfo.getStartOffset();
        if (startOffset < 0) {
            startOffset = 0;
        }
        long startOffset2 = segment.getStartOffset();
        if (startOffset2 > startOffset) {
            Segment segment2 = new Segment(startOffset, startOffset2 - 1);
            if (Logger.debug()) {
                int id = this.downloadInfo.getId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("First = ");
                sb.append(segment);
                sb.append(", add new first = ");
                sb.append(segment2);
                Logger.taskDebug("SegmentDispatcher", id, "fixSegmentsLocked", StringBuilderCache.release(sb));
            }
            arrangeSegmentLocked(list, segment2, true);
        }
        Iterator<Segment> it = list.iterator();
        if (it.hasNext()) {
            Segment next = it.next();
            while (it.hasNext()) {
                Segment next2 = it.next();
                if (next.getEndOffset() < next2.getStartOffset() - 1) {
                    if (Logger.debug()) {
                        int id2 = this.downloadInfo.getId();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Segment = ");
                        sb2.append(next);
                        sb2.append(", new end = ");
                        sb2.append(next2.getStartOffset() - 1);
                        Logger.taskDebug("SegmentDispatcher", id2, "fixSegmentsLocked", StringBuilderCache.release(sb2));
                    }
                    next.setEndOffset(next2.getStartOffset() - 1);
                }
                next = next2;
            }
        }
        Segment segment3 = list.get(list.size() - 1);
        long endOffset = this.downloadInfo.getEndOffset();
        if (endOffset > 0 && endOffset > startOffset) {
            segment3.setEndOffset(endOffset);
            return;
        }
        long totalBytes = this.downloadInfo.getTotalBytes();
        if (totalBytes <= 0 || (segment3.getEndOffset() != -1 && segment3.getEndOffset() < totalBytes - 1)) {
            if (Logger.debug()) {
                int id3 = this.downloadInfo.getId();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Last segment = ");
                sb3.append(segment3);
                sb3.append(", new end=-1");
                Logger.taskDebug("SegmentDispatcher", id3, "fixSegmentsLocked", StringBuilderCache.release(sb3));
            }
            segment3.setEndOffset(-1L);
        }
    }

    @Override // com.ss.android.socialbase.downloader.segment.ISegmentCallback
    public void applySegment(SegmentReader segmentReader, Segment segment) {
        synchronized (this) {
            applySegmentLocked(segmentReader, segment);
        }
    }

    @Override // com.ss.android.socialbase.downloader.segment.ISegmentCallback
    public void unObtainSegment(SegmentReader segmentReader, Segment segment) {
        synchronized (this) {
            segment.decreaseCompetitor();
        }
    }

    @Override // com.ss.android.socialbase.downloader.segment.ISegmentCallback
    public IOutput createOutput(SegmentReader segmentReader, Segment segment) {
        IOutput stub;
        synchronized (this) {
            SegmentOutput segmentOutput = new SegmentOutput(this.downloadInfo, this.bufferQueue, segment, this.hostCallback);
            this.writer.assignOutput(segmentOutput);
            stub = segmentOutput.getStub();
        }
        return stub;
    }

    private long getUnconfirmedRemainBytes(int i, int i2) {
        Segment segment;
        Segment segment2 = this.dispatchedSegments.get(i);
        long remainReadBytes = getRemainReadBytes(segment2);
        int i3 = i + 1;
        if (i3 < i2 && (segment = this.dispatchedSegments.get(i3)) != null) {
            long startOffset = segment.getStartOffset() - segment2.getCurrentOffsetRead();
            if (remainReadBytes == -1) {
                return startOffset;
            }
            return Math.min(remainReadBytes, startOffset);
        }
        return remainReadBytes;
    }

    @Override // com.ss.android.socialbase.downloader.segment.ISegmentCallback
    public Segment obtainSegment(SegmentReader segmentReader, UrlRecord urlRecord) {
        if (!this.canceled && !this.paused) {
            synchronized (this) {
                Segment segmentObtainSegmentLocked = obtainSegmentLocked(segmentReader, urlRecord);
                if (segmentObtainSegmentLocked != null) {
                    segmentObtainSegmentLocked.increaseCompetitor();
                    if (segmentObtainSegmentLocked.getCompetitor() > 1) {
                        return new Segment(segmentObtainSegmentLocked);
                    }
                }
                return segmentObtainSegmentLocked;
            }
        }
        return null;
    }

    @Override // com.ss.android.socialbase.downloader.segment.ISegmentCallback
    public void unApplySegment(SegmentReader segmentReader, Segment segment) {
        synchronized (this) {
            if (segment.owner == segmentReader) {
                if (Logger.debug()) {
                    int id = this.downloadInfo.getId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Segment: ");
                    sb.append(segment);
                    Logger.taskDebug("SegmentDispatcher", id, "unApplySegment", StringBuilderCache.release(sb));
                }
                segment.setCurrentOffsetRead(segmentReader.getCurSegmentReadOffset());
                segment.owner = null;
                segmentReader.updateReadBytes();
            }
        }
    }

    private void addIpListLocked(String str, List<UrlRecord> list) {
        int iIndexOfUrl;
        if (this.debug) {
            for (UrlRecord urlRecord : list) {
                if (Logger.debug()) {
                    int id = this.downloadInfo.getId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("UrlRecord: ");
                    sb.append(urlRecord);
                    Logger.taskDebug("SegmentDispatcher", id, "addIpListLocked", StringBuilderCache.release(sb));
                }
            }
        }
        int ipStrategy = this.strategy.getIpStrategy();
        if ((ipStrategy == 1 || ipStrategy == 3) && (iIndexOfUrl = indexOfUrl(str)) >= 0 && iIndexOfUrl < this.urlRecords.size()) {
            this.urlRecords.addAll(iIndexOfUrl + 1, list);
        } else {
            this.urlRecords.addAll(list);
        }
    }

    private float getDownloadRatio(SegmentReader segmentReader, UrlRecord urlRecord) {
        long readBytes = segmentReader.getReadBytes();
        int size = this.readers.size();
        if (size <= 1) {
            size = this.strategy.getThreadCount();
        }
        float f = 1.0f;
        if (readBytes <= 0) {
            float mainRatio = this.strategy.getMainRatio();
            if (mainRatio <= 0.0f || mainRatio >= 1.0f) {
                mainRatio = 1.0f / size;
            }
            if (segmentReader.threadIndex == 0) {
                return mainRatio;
            }
            if (size > 1) {
                f = 1.0f - mainRatio;
                size--;
            }
        } else {
            long totalReadBytes = getTotalReadBytes();
            if (totalReadBytes > readBytes) {
                return readBytes / totalReadBytes;
            }
        }
        return f / size;
    }

    private Segment obtainSegmentLocked(SegmentReader segmentReader, UrlRecord urlRecord) {
        while (!this.toDispatchSegments.isEmpty()) {
            Segment segmentPoll = this.toDispatchSegments.poll();
            if (segmentPoll != null) {
                arrangeSegmentLocked(this.dispatchedSegments, segmentPoll, true);
                if (getRemainReadBytes(segmentPoll) > 0 || this.totalLength <= 0) {
                    return segmentPoll;
                }
            }
        }
        clearCoveredSegmentLocked();
        Segment segmentObtainChildSegmentFromMaxRemain = obtainChildSegmentFromMaxRemain(segmentReader, urlRecord);
        if (segmentObtainChildSegmentFromMaxRemain != null && getRemainReadBytes(segmentObtainChildSegmentFromMaxRemain) > 0) {
            arrangeSegmentLocked(this.dispatchedSegments, segmentObtainChildSegmentFromMaxRemain, true);
            return segmentObtainChildSegmentFromMaxRemain;
        }
        Segment segmentObtainSegmentWhenNoNewSegment = obtainSegmentWhenNoNewSegment();
        if (segmentObtainSegmentWhenNoNewSegment != null) {
            return segmentObtainSegmentWhenNoNewSegment;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037 A[Catch: all -> 0x004b, TryCatch #0 {, blocks: (B:11:0x0020, B:12:0x0023, B:14:0x0037, B:15:0x0046, B:16:0x0049), top: B:22:0x0020 }] */
    @Override // com.ss.android.socialbase.downloader.network.DownloadDnsManager.Callback
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onDnsResolved(java.lang.String r6, java.util.List<java.net.InetAddress> r7) {
        /*
            r5 = this;
            boolean r0 = r5.paused
            if (r0 != 0) goto L4e
            boolean r0 = r5.canceled
            if (r0 != 0) goto L4e
            java.util.List r0 = r5.assembleIpAddress(r6, r7)     // Catch: java.lang.Throwable -> Ld
            goto L1d
        Ld:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.soc26.dow.segment.SegmentDispatcher"
            java.lang.String r2 = "onDnsResolved"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
            r0 = 0
        L1d:
            monitor-enter(r5)
            if (r0 == 0) goto L23
            r5.addIpListLocked(r6, r0)     // Catch: java.lang.Throwable -> L4b
        L23:
            r0 = 0
            r5.needWaitDnsResolve = r0     // Catch: java.lang.Throwable -> L4b
            com.ss.android.socialbase.downloader.segment.SegmentStrategy r1 = r5.strategy     // Catch: java.lang.Throwable -> L4b
            java.util.List<com.ss.android.socialbase.downloader.segment.UrlRecord> r0 = r5.urlRecords     // Catch: java.lang.Throwable -> L4b
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L4b
            r1.updateUrlCount(r0)     // Catch: java.lang.Throwable -> L4b
            boolean r0 = com.ss.android.socialbase.downloader.logger.Logger.debug()     // Catch: java.lang.Throwable -> L4b
            if (r0 == 0) goto L46
            java.lang.String r3 = "SegmentDispatcher"
            com.ss.android.socialbase.downloader.model.DownloadInfo r0 = r5.downloadInfo     // Catch: java.lang.Throwable -> L4b
            int r2 = r0.getId()     // Catch: java.lang.Throwable -> L4b
            java.lang.String r1 = "onDnsResolved"
            java.lang.String r0 = "DispatchReadThread"
            com.ss.android.socialbase.downloader.logger.Logger.taskDebug(r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L4b
        L46:
            r5.dispatchReadThread()     // Catch: java.lang.Throwable -> L4b
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L4b
            return
        L4b:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L4b
            throw r0
        L4e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.segment.SegmentDispatcher.onDnsResolved(java.lang.String, java.util.List):void");
    }

    private List<UrlRecord> assembleIpAddress(String str, List<InetAddress> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            int i = 0;
            for (InetAddress inetAddress : list) {
                if (inetAddress != null) {
                    String strCom_ss_android_socialbase_downloader_segment_SegmentDispatcher_2074974470_java_net_InetAddress_getHostAddress = com_ss_android_socialbase_downloader_segment_SegmentDispatcher_2074974470_java_net_InetAddress_getHostAddress(inetAddress);
                    if (!TextUtils.isEmpty(strCom_ss_android_socialbase_downloader_segment_SegmentDispatcher_2074974470_java_net_InetAddress_getHostAddress)) {
                        if (this.debug && Logger.debug()) {
                            int id = this.downloadInfo.getId();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("Ip: ");
                            sb.append(strCom_ss_android_socialbase_downloader_segment_SegmentDispatcher_2074974470_java_net_InetAddress_getHostAddress);
                            Logger.taskDebug("SegmentDispatcher", id, "assembleIpAddress", StringBuilderCache.release(sb));
                        }
                        UrlRecord urlRecord = new UrlRecord(str, strCom_ss_android_socialbase_downloader_segment_SegmentDispatcher_2074974470_java_net_InetAddress_getHostAddress);
                        LinkedList linkedList = (LinkedList) linkedHashMap.get(urlRecord.ipFamily);
                        if (linkedList == null) {
                            linkedList = new LinkedList();
                            linkedHashMap.put(urlRecord.ipFamily, linkedList);
                        }
                        linkedList.add(urlRecord);
                        i++;
                    }
                }
            }
            if (i > 0) {
                ArrayList arrayList = new ArrayList();
                do {
                    Iterator it = linkedHashMap.entrySet().iterator();
                    z = false;
                    while (it.hasNext()) {
                        LinkedList linkedList2 = (LinkedList) ((Map.Entry) it.next()).getValue();
                        if (linkedList2 != null && !linkedList2.isEmpty()) {
                            arrayList.add(linkedList2.pollFirst());
                            i--;
                            z = true;
                        }
                    }
                    if (i <= 0) {
                        break;
                    }
                } while (z);
                return arrayList;
            }
        }
        return null;
    }

    private boolean findPoorReadThreadAndReconnect(long j, long j2) {
        long j3 = j - j2;
        long recentDownloadSpeed = this.stenographer.getRecentDownloadSpeed(j3, j);
        int size = this.readers.size();
        if (size > 0) {
            recentDownloadSpeed /= size;
        }
        SegmentReader segmentReaderFindPoorReadThread = findPoorReadThread(j3, j, (long) Math.max(10.0f, recentDownloadSpeed * this.poorSpeedRatio), size / 2);
        if (segmentReaderFindPoorReadThread != null) {
            trySwitchNextUrlForReader(segmentReaderFindPoorReadThread);
            if (Logger.debug()) {
                int id = this.downloadInfo.getId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HandlePoorReadThread: reconnect for poor speed, threadIndex = ");
                sb.append(segmentReaderFindPoorReadThread.threadIndex);
                Logger.taskDebug("SegmentDispatcher", id, "findPoorReadThreadAndReconnect", StringBuilderCache.release(sb));
            }
            segmentReaderFindPoorReadThread.reconnect();
            return true;
        }
        SegmentReader segmentReaderFindEarliestConnectTimeoutReader = findEarliestConnectTimeoutReader(true, j, j2);
        if (segmentReaderFindEarliestConnectTimeoutReader != null) {
            trySwitchNextUrlForReader(segmentReaderFindEarliestConnectTimeoutReader);
            if (Logger.debug()) {
                int id2 = this.downloadInfo.getId();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("handlePoorReadThread: reconnect for connect timeout, threadIndex = ");
                sb2.append(segmentReaderFindEarliestConnectTimeoutReader.threadIndex);
                Logger.taskDebug("SegmentDispatcher", id2, "findPoorReadThreadAndReconnect", StringBuilderCache.release(sb2));
            }
            segmentReaderFindEarliestConnectTimeoutReader.reconnect();
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x009c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.ss.android.socialbase.downloader.segment.Segment obtainChildSegmentFromMaxRemain(com.ss.android.socialbase.downloader.segment.SegmentReader r30, com.ss.android.socialbase.downloader.segment.UrlRecord r31) {
        /*
            Method dump skipped, instructions count: 504
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.segment.SegmentDispatcher.obtainChildSegmentFromMaxRemain(com.ss.android.socialbase.downloader.segment.SegmentReader, com.ss.android.socialbase.downloader.segment.UrlRecord):com.ss.android.socialbase.downloader.segment.Segment");
    }

    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x026e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void applySegmentLocked(com.ss.android.socialbase.downloader.segment.SegmentReader r23, com.ss.android.socialbase.downloader.segment.Segment r24) throws com.ss.android.socialbase.downloader.segment.SegmentApplyException {
        /*
            Method dump skipped, instructions count: 871
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.segment.SegmentDispatcher.applySegmentLocked(com.ss.android.socialbase.downloader.segment.SegmentReader, com.ss.android.socialbase.downloader.segment.Segment):void");
    }

    private void arrangeSegmentLocked(List<Segment> list, Segment segment, boolean z) {
        long startOffset = segment.getStartOffset();
        int size = list.size();
        int i = 0;
        while (i < size && startOffset >= list.get(i).getStartOffset()) {
            i++;
        }
        list.add(i, segment);
        if (z) {
            segment.setIndex(size);
        }
    }

    public SegmentReader findEarliestConnectTimeoutReader(boolean z, long j, long j2) {
        SegmentReader segmentReader = null;
        for (SegmentReader segmentReader2 : this.readers) {
            if (segmentReader2.threadIndex != 0 || z) {
                if (segmentReader2.connectStartTime > 0 && segmentReader2.connectEndTime <= 0 && j - segmentReader2.connectStartTime > j2 && (segmentReader == null || segmentReader2.connectStartTime < segmentReader.connectStartTime)) {
                    segmentReader = segmentReader2;
                }
            }
        }
        return segmentReader;
    }

    public SegmentDispatcher(DownloadTask downloadTask, DownloadInfo downloadInfo, SegmentStrategy segmentStrategy, IDownloadRunnableCallback iDownloadRunnableCallback) {
        this.downloadTask = downloadTask;
        this.downloadInfo = downloadInfo;
        this.strategy = segmentStrategy;
        BufferQueue bufferQueue = new BufferQueue(segmentStrategy.getBufferCount(), segmentStrategy.getBufferSize());
        this.bufferQueue = bufferQueue;
        this.hostCallback = iDownloadRunnableCallback;
        this.writer = new MultiSegmentWriter(downloadInfo, iDownloadRunnableCallback, bufferQueue);
        this.watchDog = new DownloadWatchDog();
        this.stenographer = new DownloadStenographer();
        this.debug = DownloadSetting.obtain(downloadInfo.getId()).optInt("debug") == 1;
    }

    @Override // com.ss.android.socialbase.downloader.segment.ISegmentCallback
    public void onSegmentConnected(SegmentReader segmentReader, Segment segment, UrlRecord urlRecord, HttpResponse httpResponse) {
        synchronized (this) {
            if (!this.canceled && !this.paused) {
                checkSegmentHttpResponseLocked(segmentReader, segment, urlRecord, httpResponse);
                segmentReader.setFailed(false);
                if (this.totalLength <= 0) {
                    long totalBytes = this.downloadInfo.getTotalBytes();
                    this.totalLength = totalBytes;
                    if (totalBytes <= 0) {
                        this.totalLength = httpResponse.getTotalLength();
                    }
                    dispatchReadThread();
                } else if (this.strategy.segmentOneByOne()) {
                    dispatchReadThread();
                }
            } else {
                throw new StreamClosedException("connected");
            }
        }
    }

    @Override // com.ss.android.socialbase.downloader.segment.ISegmentCallback
    public void onSegmentFailed(SegmentReader segmentReader, UrlRecord urlRecord, Segment segment, BaseException baseException) {
        synchronized (this) {
            int id = this.downloadInfo.getId();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Segment: ");
            sb.append(segment);
            sb.append(" e:");
            sb.append(baseException);
            Logger.taskError("SegmentDispatcher", id, "onSegmentFailed", StringBuilderCache.release(sb));
            segmentReader.setFailed(true);
            if (segmentReader.threadIndex == 0) {
                this.failedException = baseException;
            }
            if (isAllReaderFailedLocked()) {
                if (this.failedException == null) {
                    this.failedException = baseException;
                }
                this.allReaderFailed = true;
                onError(this.failedException);
            }
        }
    }

    private SegmentReader findPoorReadThread(long j, long j2, long j3, int i) {
        long j4 = Long.MAX_VALUE;
        int i2 = 0;
        SegmentReader segmentReader = null;
        for (SegmentReader segmentReader2 : this.readers) {
            if (segmentReader2.readStartTime > 0) {
                i2++;
                if (segmentReader2.readStartTime < j) {
                    long recentDownloadSpeed = segmentReader2.getRecentDownloadSpeed(j, j2);
                    if (this.debug && Logger.debug()) {
                        int id = this.downloadInfo.getId();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Speed = ");
                        sb.append(recentDownloadSpeed);
                        sb.append(", threadIndex = ");
                        sb.append(segmentReader2.threadIndex);
                        Logger.taskDebug("SegmentDispatcher", id, "findPoorReadThread", StringBuilderCache.release(sb));
                    }
                    if (recentDownloadSpeed >= 0 && recentDownloadSpeed < j4) {
                        j4 = recentDownloadSpeed;
                        segmentReader = segmentReader2;
                    }
                }
            }
        }
        if (segmentReader != null && i2 >= i && j4 < j3) {
            if (Logger.debug()) {
                int id2 = this.downloadInfo.getId();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MinSpeed = ");
                sb2.append(j4);
                sb2.append(", threadIndex = ");
                sb2.append(segmentReader.threadIndex);
                Logger.taskDebug("SegmentDispatcher", id2, "findPoorReadThread", StringBuilderCache.release(sb2));
            }
            return segmentReader;
        }
        return null;
    }

    private void checkSegmentHttpResponseLocked(SegmentReader segmentReader, Segment segment, UrlRecord urlRecord, HttpResponse httpResponse) throws BaseException {
        SegmentReader segmentReader2 = segment.owner;
        if (segmentReader2 != null && segmentReader2 != segmentReader) {
            throw new SegmentApplyException(1, "segment already has an owner");
        }
        if (segmentReader.getStartOffsetInConnection() == segment.getCurrentOffsetRead()) {
            if (!httpResponse.acceptPartial()) {
                if (segment.getCurrentOffsetRead() <= 0) {
                    int id = this.downloadInfo.getId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Segment.getCurrentOffsetRead = ");
                    sb.append(segment.getCurrentOffsetRead());
                    Logger.taskError("SegmentDispatcher", id, "checkSegmentHttpResponseLocked", StringBuilderCache.release(sb));
                    if (!httpResponse.isResponseDataFromBegin()) {
                        int i = httpResponse.responseCode;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("2: response code error : ");
                        sb2.append(httpResponse.responseCode);
                        sb2.append(" segment=");
                        sb2.append(segment);
                        throw new DownloadHttpException(1004, i, StringBuilderCache.release(sb2));
                    }
                } else {
                    int i2 = httpResponse.responseCode;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("1: response code error : ");
                    sb3.append(httpResponse.responseCode);
                    sb3.append(" segment=");
                    sb3.append(segment);
                    throw new DownloadHttpException(1004, i2, StringBuilderCache.release(sb3));
                }
            }
            IDownloadRunnableCallback iDownloadRunnableCallback = this.hostCallback;
            if (iDownloadRunnableCallback != null) {
                iDownloadRunnableCallback.checkMaxBytes(httpResponse.getTotalLength(), this.downloadInfo.getMaxBytes());
            }
            if (urlRecord.isMainUrl) {
                if (this.mainUrlHttpResponse == null) {
                    this.mainUrlHttpResponse = httpResponse;
                    synchronized (this.firstConnectionLock) {
                        this.firstConnectionLock.notify();
                    }
                    IDownloadRunnableCallback iDownloadRunnableCallback2 = this.hostCallback;
                    if (iDownloadRunnableCallback2 != null) {
                        iDownloadRunnableCallback2.handleFirstConnection(urlRecord.url, httpResponse.connection, segment.getCurrentOffsetRead());
                    }
                    long totalLength = httpResponse.getTotalLength();
                    if (totalLength > 0) {
                        for (Segment segment2 : this.dispatchedSegments) {
                            if (segment2.getEndOffset() <= 0 || segment2.getEndOffset() > totalLength - 1) {
                                segment2.setEndOffset(totalLength - 1);
                            }
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            validateHttpResponse(httpResponse);
            if (this.firstBackupUrlHttpResponse == null) {
                this.firstBackupUrlHttpResponse = httpResponse;
                if (this.downloadInfo.getTotalBytes() <= 0) {
                    long totalLength2 = httpResponse.getTotalLength();
                    if (Logger.debug()) {
                        int id2 = this.downloadInfo.getId();
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("Len=");
                        sb4.append(totalLength2);
                        sb4.append(",url=");
                        sb4.append(urlRecord.url);
                        Logger.taskDebug("SegmentDispatcher", id2, "checkSegmentHttpResponseLocked", StringBuilderCache.release(sb4));
                    }
                    this.downloadInfo.setTotalBytes(totalLength2);
                }
                synchronized (this.firstConnectionLock) {
                    this.firstConnectionLock.notify();
                }
                return;
            }
            return;
        }
        throw new SegmentApplyException(5, "applySegment");
    }

    private boolean isDownloadSpeedPoor(SegmentReader segmentReader, long j, long j2, long j3, double d) {
        long j4;
        if (segmentReader.readStartTime > 0) {
            long recentDownloadSpeed = this.stenographer.getRecentDownloadSpeed(j, j2);
            int size = this.readers.size();
            if (size > 0) {
                j4 = recentDownloadSpeed / size;
            } else {
                j4 = recentDownloadSpeed;
            }
            long recentDownloadSpeed2 = segmentReader.getRecentDownloadSpeed(j, j2);
            if (recentDownloadSpeed2 < j3 || recentDownloadSpeed2 < j4 * d) {
                if (Logger.debug()) {
                    int id = this.downloadInfo.getId();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TotalSpeed = ");
                    sb.append(recentDownloadSpeed);
                    sb.append(", threadAvgSpeed = ");
                    sb.append(j4);
                    sb.append(", poorSpeed = ");
                    sb.append(j3);
                    sb.append(", speed = ");
                    sb.append(recentDownloadSpeed2);
                    sb.append(",threadIndex = ");
                    sb.append(segmentReader.threadIndex);
                    Logger.taskDebug("SegmentDispatcher", id, "isDownloadSpeedPoor", StringBuilderCache.release(sb));
                    return true;
                }
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.socialbase.downloader.segment.ISegmentCallback
    public boolean onSegmentRetry(SegmentReader segmentReader, UrlRecord urlRecord, Segment segment, BaseException baseException, int i, int i2) {
        int errorCode = baseException.getErrorCode();
        boolean z = false;
        if (errorCode == 1083) {
            onError(baseException);
            return false;
        }
        if (errorCode == 1047 || errorCode == 1074 || errorCode == 1055) {
            z = true;
        }
        if (DownloadHelper.isResponseCodeError(baseException) || z || i >= i2) {
            trySwitchNextUrlForReader(segmentReader);
        }
        return true;
    }
}
