package com.bytedance.apm6.consumer.slardar;

import X.AbstractRunnableC1267520iyp;
import X.C1267510iyo;
import X.C1284070jPW;
import X.C1284320jPv;
import X.C1284350jPy;
import X.C444010HMm;
import com.GlobalProxyLancet;
import com.bytedance.apm6.consumer.slardar.persistent.LogFile;
import com.bytedance.apm6.consumer.slardar.persistent.PersistentBuffer;
import com.bytedance.apm6.consumer.slardar.send.LogSender;
import com.bytedance.apm6.consumer.slardar.weedout.WeedOutStrategy;
import com.bytedance.apm6.foundation.context.ApmContext;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.clientreport.data.Config;
import java.io.File;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/* loaded from: classes21.dex */
public class LogReporter implements WeedOutStrategy {
    public volatile AbstractRunnableC1267520iyp asyncTask;
    public volatile PersistentBuffer persistentBuffer;
    public volatile long interval = 60000;
    public volatile long onceReportMaxSizeBytes = Config.DEFAULT_MAX_FILE_LENGTH;
    public C1284070jPW<LogFile> limitedQueue = new C1284070jPW<>(10);

    public static class InnerHolder {
        public static final LogReporter instance = new LogReporter();
    }

    @Override // com.bytedance.apm6.consumer.slardar.weedout.WeedOutStrategy
    public String getName() {
        return "first_log_dir";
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
            CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.LogReporter", "flushBuffer", "java/lang/Throwable", ProfileManager.VERSION);
            C1284320jPv.LIZJ(Constants.TAG, "flushBuffer", th);
        }
    }

    public void uploadRemainLogs() {
        if (!ApmContext.LJIIIIZZ()) {
            return;
        }
        C1267510iyo.LIZ(AsyncTaskManagerType.IO).LJ(new AbstractRunnableC1267520iyp() { // from class: com.bytedance.apm6.consumer.slardar.LogReporter.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                String[] list = LogReporter.this.persistentBuffer.list();
                if (list != null) {
                    while (list.length > 0) {
                        LogReporter.this.report();
                    }
                }
            }
        });
    }

    @Override // com.bytedance.apm6.consumer.slardar.weedout.WeedOutStrategy
    public long getSize() {
        String[] list = this.persistentBuffer.list();
        long length = 0;
        if (list != null && list.length != 0) {
            for (String str : list) {
                length += new File(DiskEnvironmentHelper.getFlushDirectory(), str).length();
            }
        }
        return length;
    }

    public synchronized void init() {
        this.asyncTask = new AbstractRunnableC1267520iyp(0L, this.interval) { // from class: com.bytedance.apm6.consumer.slardar.LogReporter.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LogReporter.this.report();
            }
        };
        AsyncTaskManagerType asyncTaskManagerType = AsyncTaskManagerType.IO;
        C1267510iyo.LIZ(asyncTaskManagerType).LJ(this.asyncTask);
        if (ApmContext.LJIIIIZZ()) {
            C1267510iyo.LIZ(asyncTaskManagerType).LJ(new AbstractRunnableC1267520iyp(ImSdkSlowDbOpCostLimitSettings.DEFAULT) { // from class: com.bytedance.apm6.consumer.slardar.LogReporter.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LogReporter.this.moveInactiveSubProcessData();
                }
            });
        }
    }

    public void report() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        flushBuffer();
        reportMemory();
        if (ApmContext.LJIIIIZZ()) {
            reportFile();
        }
        if (C1284350jPy.LIZ()) {
            String str = Constants.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LogReporter One Loop Cost:");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            C1284320jPv.LIZ(str, StringBuilderCache.release(sb));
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
                    LogSender.getInstance().sendLog(arrayList, 0);
                    arrayList.clear();
                    arrayList.add(logFileLIZIZ);
                    i = totalBytes;
                } else {
                    i += totalBytes;
                    arrayList.add(logFileLIZIZ);
                }
            }
        }
        LogSender.getInstance().sendLog(arrayList, 0);
    }

    private void reportFile() {
        if (this.persistentBuffer != null) {
            String[] list = this.persistentBuffer.list();
            if (list != null && list.length != 0) {
                List listAsList = Arrays.asList(list);
                Collections.sort(listAsList, new Comparator<String>() { // from class: com.bytedance.apm6.consumer.slardar.LogReporter.5
                    @Override // java.util.Comparator
                    public int compare(String str, String str2) {
                        return String.CASE_INSENSITIVE_ORDER.compare(str, str2);
                    }
                });
                if (C1284350jPy.LIZ()) {
                    String str = Constants.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reportFile: parsing ");
                    sb.append(listAsList.size());
                    sb.append(" files. fileNameList");
                    sb.append(listAsList);
                    C1284320jPv.LIZ(str, StringBuilderCache.release(sb));
                }
                ArrayList arrayList = new ArrayList();
                int i = 0;
                for (int i2 = 0; i2 < listAsList.size(); i2++) {
                    File file = new File(DiskEnvironmentHelper.getFlushDirectory(), (String) listAsList.get(i2));
                    if (file.exists()) {
                        LogFile logFileFromFile = LogFile.fromFile(file);
                        if (logFileFromFile == null) {
                            if (C1284350jPy.LIZ()) {
                                C1284320jPv.LIZ(Constants.TAG, "logFile invalid. delete now.");
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                        } else {
                            int totalBytes = logFileFromFile.getTotalBytes();
                            if (i != 0 && i + totalBytes >= this.onceReportMaxSizeBytes) {
                                LogSender.getInstance().sendLog(arrayList, listAsList.size() - arrayList.size());
                                return;
                            } else {
                                i += totalBytes;
                                arrayList.add(logFileFromFile);
                            }
                        }
                    }
                }
                LogSender.getInstance().sendLog(arrayList, 0);
                return;
            }
            return;
        }
        C1284320jPv.LIZIZ(Constants.TAG, "persistentBuffer is null");
    }

    public void moveInactiveSubProcessData() {
        File[] fileArrListFiles;
        File subProcessPersistentDirectory = DiskEnvironmentHelper.getSubProcessPersistentDirectory();
        if (!subProcessPersistentDirectory.exists() || (fileArrListFiles = subProcessPersistentDirectory.listFiles()) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            if (file != null && file.exists() && file.length() > 0) {
                try {
                    if (Long.parseLong(file.getName().split("_")[0]) < ApmContext.LIZIZ()) {
                        FileChannel channel = null;
                        try {
                            channel = new RandomAccessFile(file, "rw").getChannel();
                            FileLock fileLockTryLock = channel.tryLock(0L, Long.MAX_VALUE, false);
                            if (fileLockTryLock != null && fileLockTryLock.isValid()) {
                                File file2 = new File(DiskEnvironmentHelper.getFlushDirectory(), DiskEnvironmentHelper.generateFlushFileName());
                                boolean zRenameFile = IOUtils.renameFile(file.getAbsolutePath(), file2.getAbsolutePath());
                                if (C1284350jPy.LIZ()) {
                                    String str = Constants.TAG;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("moveInactiveSubProcessData: src:");
                                    sb.append(file.getAbsolutePath());
                                    sb.append(" dst:");
                                    sb.append(file2.getAbsolutePath());
                                    sb.append(" isSuccess:");
                                    sb.append(zRenameFile);
                                    C1284320jPv.LIZ(str, StringBuilderCache.release(sb));
                                }
                                fileLockTryLock.release();
                            } else if (C1284350jPy.LIZ()) {
                                C1284320jPv.LIZ(Constants.TAG, "moveInactiveSubProcessData isValid is not true ");
                            }
                        } finally {
                            try {
                            } finally {
                            }
                        }
                    } else {
                        continue;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.apm6.con37.slardar.LogReporter", "moveInactiveSubProcessData", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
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

    private long getCreateTime(File file) {
        String name = file.getName();
        int iIndexOf = name.indexOf("_");
        if (iIndexOf == -1) {
            return -1L;
        }
        try {
            return Long.parseLong(name.substring(0, iIndexOf));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.apm6.con37.slardar.LogReporter", "getCreateTime", "java/lang/Exception", ProfileManager.VERSION);
            return -1L;
        }
    }

    @Override // com.bytedance.apm6.consumer.slardar.weedout.WeedOutStrategy
    public void doWeedOut(long j) {
        String[] list;
        if (this.persistentBuffer != null && (list = this.persistentBuffer.list()) != null && list.length != 0) {
            for (String str : list) {
                File file = new File(DiskEnvironmentHelper.getFlushDirectory(), str);
                long createTime = getCreateTime(file);
                if (createTime == -1) {
                    C444010HMm.LIZ(file);
                } else if (createTime <= j) {
                    C444010HMm.LIZ(file);
                }
            }
        }
    }

    public synchronized void setLoopInterval(long j) {
        if (C1284350jPy.LIZ()) {
            String str = Constants.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setLoopInterval:");
            sb.append(this.interval);
            C1284320jPv.LIZ(str, StringBuilderCache.release(sb));
        }
        if (j > 0 && this.interval != j) {
            this.interval = j;
            if (this.asyncTask == null) {
                return;
            }
            AsyncTaskManagerType asyncTaskManagerType = AsyncTaskManagerType.IO;
            C1267510iyo.LIZ(asyncTaskManagerType).LIZJ(this.asyncTask);
            this.asyncTask = new AbstractRunnableC1267520iyp(this.interval, this.interval) { // from class: com.bytedance.apm6.consumer.slardar.LogReporter.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LogReporter.this.report();
                }
            };
            C1267510iyo.LIZ(asyncTaskManagerType).LJ(this.asyncTask);
        }
    }
}
