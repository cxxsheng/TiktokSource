package com.ss.android.socialbase.downloader.segment;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.IDownloadCache;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.thread.IDownloadRunnableCallback;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

/* loaded from: classes35.dex */
public class MultiSegmentWriter {
    public final IDownloadRunnableCallback callback;
    public final DownloadInfo downloadInfo;
    public BaseException exception;
    public final boolean hasSyncStrategy;
    public final boolean isMonitorRw;
    public final long minSyncLength;
    public final IBufferPool pool;
    public final DownloadSetting setting;
    public final long syncIntervalMsBg;
    public final long syncIntervalMsFg;
    public long syncTimeNs;
    public final List<SegmentOutput> outputs = new LinkedList();
    public final List<SegmentOutput> doneOutputs = new ArrayList();
    public volatile boolean threadDirty = false;
    public volatile boolean paused = false;
    public volatile boolean canceled = false;
    public boolean needSync = true;
    public volatile long lastSyncBytes = 0;
    public volatile long lastSyncTimestamp = 0;
    public final IDownloadCache downloadCache = DownloadComponentManager.getDownloadCache();
    public final AppStatusManager appStatusManager = AppStatusManager.getInstance();

    private boolean isNeedSync(long j, long j2) {
        return j > 65536 && j2 > 500;
    }

    public long getLastSyncBytes() {
        return this.lastSyncBytes;
    }

    public void cancel() {
        this.canceled = true;
        this.threadDirty = true;
    }

    public void pause() {
        this.paused = true;
        this.threadDirty = true;
    }

    private void flushAndSync() {
        long jNanoTime;
        boolean z;
        boolean z2 = this.isMonitorRw;
        if (z2) {
            jNanoTime = System.nanoTime();
        } else {
            jNanoTime = 0;
        }
        DownloadInfo downloadInfo = this.downloadInfo;
        IDownloadCache iDownloadCache = this.downloadCache;
        List<SegmentOutput> list = this.outputs;
        List<SegmentOutput> list2 = this.doneOutputs;
        Map<Long, Segment> segmentMap = iDownloadCache.getSegmentMap(downloadInfo.getId());
        if (segmentMap == null) {
            segmentMap = new HashMap<>(4);
        }
        synchronized (this) {
            flush(list);
            try {
                if (this.needSync) {
                    sync(list);
                }
                z = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.segment.MultiSegmentWriter", "flushAndSync", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                z = false;
            }
            updateSegmentToMap(list, segmentMap);
            if (list2.size() > 0) {
                close(list2);
                list.removeAll(list2);
                list2.clear();
            }
        }
        if (z) {
            downloadInfo.updateRealDownloadTime(true);
            iDownloadCache.updateSegments(downloadInfo.getId(), segmentMap);
            iDownloadCache.updateDownloadInfo(downloadInfo);
            this.lastSyncBytes = downloadInfo.getCurBytes();
        }
        if (z2) {
            this.syncTimeNs += System.nanoTime() - jNanoTime;
        }
    }

    private void outputDone(IOutput iOutput) {
        synchronized (this) {
            this.doneOutputs.add((SegmentOutput) iOutput);
        }
    }

    public void assignOutput(SegmentOutput segmentOutput) {
        synchronized (this) {
            this.outputs.add(segmentOutput);
        }
    }

    private void close(List<SegmentOutput> list) {
        Iterator<SegmentOutput> it = list.iterator();
        while (it.hasNext()) {
            it.next().close();
        }
    }

    private void flush(List<SegmentOutput> list) {
        Iterator<SegmentOutput> it = list.iterator();
        while (it.hasNext()) {
            it.next().flush();
        }
    }

    private void sync(List<SegmentOutput> list) {
        Iterator<SegmentOutput> it = list.iterator();
        while (it.hasNext()) {
            it.next().sync();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:77:0x0101, code lost:
    
        if (r8 <= 0) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x0104, code lost:
    
        r4.onProgress((long) r8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0108, code lost:
    
        r5 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x0109, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, "c.s.a.soc26.dow.segment.MultiSegmentWriter", "loopAndWrite", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01f2 A[Catch: all -> 0x048a, TryCatch #45 {all -> 0x048a, blocks: (B:143:0x01e3, B:145:0x01f2, B:147:0x01f6, B:149:0x01fc, B:150:0x021a, B:152:0x0221, B:185:0x02cb, B:186:0x02d8, B:188:0x02db, B:225:0x038f, B:227:0x039e, B:229:0x03a2, B:231:0x03a8, B:232:0x03c6, B:233:0x03c8, B:235:0x03cb), top: B:319:0x0034, inners: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02db A[Catch: all -> 0x048a, TRY_LEAVE, TryCatch #45 {all -> 0x048a, blocks: (B:143:0x01e3, B:145:0x01f2, B:147:0x01f6, B:149:0x01fc, B:150:0x021a, B:152:0x0221, B:185:0x02cb, B:186:0x02d8, B:188:0x02db, B:225:0x038f, B:227:0x039e, B:229:0x03a2, B:231:0x03a8, B:232:0x03c6, B:233:0x03c8, B:235:0x03cb), top: B:319:0x0034, inners: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:195:0x02f5  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0052 A[Catch: all -> 0x00eb, BaseException -> 0x00ed, StreamClosedException -> 0x00f0, TRY_ENTER, TRY_LEAVE, TryCatch #37 {StreamClosedException -> 0x00f0, BaseException -> 0x00ed, all -> 0x00eb, blocks: (B:16:0x0048, B:19:0x0052), top: B:369:0x0048 }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x039e A[Catch: all -> 0x048a, TryCatch #45 {all -> 0x048a, blocks: (B:143:0x01e3, B:145:0x01f2, B:147:0x01f6, B:149:0x01fc, B:150:0x021a, B:152:0x0221, B:185:0x02cb, B:186:0x02d8, B:188:0x02db, B:225:0x038f, B:227:0x039e, B:229:0x03a2, B:231:0x03a8, B:232:0x03c6, B:233:0x03c8, B:235:0x03cb), top: B:319:0x0034, inners: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:235:0x03cb A[Catch: all -> 0x048a, TRY_LEAVE, TryCatch #45 {all -> 0x048a, blocks: (B:143:0x01e3, B:145:0x01f2, B:147:0x01f6, B:149:0x01fc, B:150:0x021a, B:152:0x0221, B:185:0x02cb, B:186:0x02d8, B:188:0x02db, B:225:0x038f, B:227:0x039e, B:229:0x03a2, B:231:0x03a8, B:232:0x03c6, B:233:0x03c8, B:235:0x03cb), top: B:319:0x0034, inners: #30 }] */
    /* JADX WARN: Removed duplicated region for block: B:242:0x03e5  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x014e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:325:0x026b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:335:0x03e0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:339:0x0415 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:341:0x02f0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:347:0x0325 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x005f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0068 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12 */
    /* JADX WARN: Type inference failed for: r8v13 */
    /* JADX WARN: Type inference failed for: r8v14, types: [int] */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16, types: [int] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v19 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v21 */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v7, types: [int] */
    /* JADX WARN: Type inference failed for: r8v9, types: [int] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void loopAndWrite(com.ss.android.socialbase.downloader.segment.IInput r34) {
        /*
            Method dump skipped, instructions count: 1336
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.socialbase.downloader.segment.MultiSegmentWriter.loopAndWrite(com.ss.android.socialbase.downloader.segment.IInput):void");
    }

    private void checkAndSync(long j, boolean z) {
        long j2;
        long j3 = j - this.lastSyncTimestamp;
        if (this.hasSyncStrategy) {
            if (this.appStatusManager.isAppForeground()) {
                j2 = this.syncIntervalMsFg;
            } else {
                j2 = this.syncIntervalMsBg;
            }
            if (j3 > j2) {
                flushAndSync();
                this.lastSyncTimestamp = j;
                return;
            }
            return;
        }
        long curBytes = this.downloadInfo.getCurBytes() - this.lastSyncBytes;
        if (!z && !isNeedSync(curBytes, j3)) {
            return;
        }
        flushAndSync();
        this.lastSyncTimestamp = j;
    }

    private void updateSegmentToMap(List<SegmentOutput> list, Map<Long, Segment> map) {
        Iterator<SegmentOutput> it = list.iterator();
        while (it.hasNext()) {
            Segment segment = it.next().getSegment();
            Segment segment2 = map.get(Long.valueOf(segment.getStartOffset()));
            if (segment2 == null) {
                map.put(Long.valueOf(segment.getStartOffset()), new Segment(segment));
            } else {
                segment2.setCurrentOffset(segment.getCurrentOffset());
                segment2.setEndOffset(segment.getEndOffset());
            }
        }
    }

    public MultiSegmentWriter(DownloadInfo downloadInfo, IDownloadRunnableCallback iDownloadRunnableCallback, IBufferPool iBufferPool) {
        boolean z;
        this.downloadInfo = downloadInfo;
        this.callback = iDownloadRunnableCallback;
        this.pool = iBufferPool;
        DownloadSetting downloadSettingObtain = DownloadSetting.obtain(downloadInfo.getId());
        this.setting = downloadSettingObtain;
        if (downloadSettingObtain.optInt("sync_strategy", 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        this.hasSyncStrategy = z;
        if (z) {
            long jOptInt = downloadSettingObtain.optInt("sync_interval_ms_fg", 5000);
            long jOptInt2 = downloadSettingObtain.optInt("sync_interval_ms_bg", 1000);
            this.syncIntervalMsFg = Math.max(jOptInt, 500L);
            this.syncIntervalMsBg = Math.max(jOptInt2, 500L);
            this.minSyncLength = downloadSettingObtain.optLong("sync_min_length", 10485760L);
        } else {
            this.syncIntervalMsFg = 0L;
            this.syncIntervalMsBg = 0L;
            this.minSyncLength = 0L;
        }
        this.isMonitorRw = downloadSettingObtain.optInt("monitor_rw") == 1;
    }
}
