package com.bytedance.framwork.core.sdklib.apm6;

import X.C1284070jPW;
import com.GlobalProxyLancet;
import com.bytedance.apm6.util.ListUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.framwork.core.sdklib.apm6.safety.Logger;
import com.bytedance.framwork.core.sdklib.thread.AsyncEventManager;
import com.bytedance.framwork.core.sdklib.thread.IMonitorTimeTask;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes21.dex */
public class LogReporter implements IMonitorTimeTask {
    public boolean isInited;
    public long lastFlushTime;
    public volatile PersistentBuffer persistentBuffer;
    public volatile long interval = 60000;
    public volatile long onceReportMaxSizeBytes = Config.DEFAULT_MAX_FILE_LENGTH;
    public C1284070jPW<LogFile> limitedQueue = new C1284070jPW<>(10);

    public static class InnerHolder {
        public static final LogReporter instance = new LogReporter();
    }

    public static LogReporter getInstance() {
        return InnerHolder.instance;
    }

    public long getOnceReportMaxSizeBytes() {
        return this.onceReportMaxSizeBytes;
    }

    private void flushBuffer() {
        try {
            if (this.persistentBuffer != null) {
                this.persistentBuffer.flush();
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.LogReporter", "flushBuffer", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("APM-SDK", "flushBuffer", th);
        }
    }

    public synchronized void forceReport() {
        try {
            reportFile();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.LogReporter", "for2r", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("APM-SDK", "forceReport", th);
        }
    }

    public synchronized void init() {
        if (this.isInited) {
            return;
        }
        this.isInited = true;
        AsyncEventManager.getInstance().addTimeTask(this);
    }

    private void report() {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            flushBuffer();
            reportMemory();
            if (SDKContext.isReportEnableInCurProcess()) {
                reportFile();
            }
            if (SDKContext.isDebugMode()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LogReporter One Loop Cost:");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                Logger.d("APM-SDK", StringBuilderCache.release(sb));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.framwork.co.sdklib.apm6.LogReporter", "r", "java/lang/Throwable", ProfileManager.VERSION);
            Logger.e("APM-SDK", "report", th);
        }
    }

    private void reportMemory() {
        if (this.limitedQueue.LIZ()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (!this.limitedQueue.LIZ()) {
            arrayList.add(this.limitedQueue.LIZIZ());
            LogFile logFileLIZIZ = this.limitedQueue.LIZIZ();
            if (logFileLIZIZ != null) {
                int totalBytes = logFileLIZIZ.getTotalBytes();
                if (i != 0 && i + totalBytes >= this.onceReportMaxSizeBytes) {
                    LogSender.getInstance().sendLog(arrayList);
                    arrayList.clear();
                    arrayList.add(logFileLIZIZ);
                    i = totalBytes;
                } else {
                    i += totalBytes;
                    arrayList.add(logFileLIZIZ);
                }
            }
        }
        LogSender.getInstance().sendLog(arrayList);
    }

    private void reportFile() {
        ArrayList arrayList = new ArrayList();
        if (this.persistentBuffer != null) {
            List<File> listListReportFiles = this.persistentBuffer.listReportFiles();
            if (!ListUtils.LIZIZ(listListReportFiles)) {
                arrayList.addAll(listListReportFiles);
            }
        }
        if (ListUtils.LIZIZ(arrayList)) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            File file = (File) arrayList.get(i2);
            if (!file.exists()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("reportFile file is not exist:");
                sb.append(file.getAbsolutePath());
                Logger.e("APM-SDK", StringBuilderCache.release(sb));
            } else {
                LogFile logFileFromFile = LogFile.fromFile(file);
                if (logFileFromFile == null) {
                    if (SDKContext.isDebugMode()) {
                        Logger.d("APM-SDK", "logFile invalid. delete now.");
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                } else {
                    int totalBytes = logFileFromFile.getTotalBytes();
                    if (i != 0 && i + totalBytes >= this.onceReportMaxSizeBytes) {
                        LogSender.getInstance().sendLog(arrayList2);
                        return;
                    } else {
                        i += totalBytes;
                        arrayList2.add(logFileFromFile);
                    }
                }
            }
        }
        if (!ListUtils.LIZIZ(arrayList2)) {
            LogSender.getInstance().sendLog(arrayList2);
        }
    }

    public void setPersistentBuffer(PersistentBuffer persistentBuffer) {
        this.persistentBuffer = persistentBuffer;
    }

    public void saveLogFileInMemory(LogFile logFile) {
        if (logFile == null) {
            return;
        }
        this.limitedQueue.LIZJ(logFile);
    }

    public void setOnceReportMaxSizeBytes(long j) {
        if (j <= 0) {
            return;
        }
        this.onceReportMaxSizeBytes = j;
    }

    @Override // com.bytedance.framwork.core.sdklib.thread.IMonitorTimeTask
    public void onTimeEvent(long j) {
        if (j - this.lastFlushTime >= this.interval) {
            report();
            this.lastFlushTime = System.currentTimeMillis();
            if (SDKContext.isDebugMode()) {
                Logger.d("APM-SDK", "onTimeEvent");
            }
        }
    }

    public synchronized void setLoopInterval(long j) {
        if (SDKContext.isDebugMode()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setLoopInterval:");
            sb.append(j);
            Logger.d("APM-SDK", StringBuilderCache.release(sb));
        }
        if (j > 0 && this.interval != j) {
            this.interval = Math.min(j, this.interval);
        }
    }
}
