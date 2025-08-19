package com.bytedance.bdp.appbase.settings.dao;

import X.C492300JCf;
import android.os.SystemClock;
import android.util.Log;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.monitor.BdpAppMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes4.dex */
public final class LockObject {
    public static final C492300JCf Companion = new C492300JCf();
    public static final ConcurrentHashMap<String, LockObject> lockMap = new ConcurrentHashMap<>();
    public FileLock fileLock;
    public final File lockFile;
    public long obtainLockTimeStamp;
    public RandomAccessFile raf;
    public final ReentrantLock threadLock = new ReentrantLock();

    public final void checkThread() {
        if (this.threadLock.isHeldByCurrentThread()) {
        } else {
            throw new IllegalStateException("Check thread fail: not held by current thread");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void unlock() {
        FileChannel channel;
        checkThread();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.obtainLockTimeStamp;
        try {
            if (this.threadLock.getHoldCount() == 1) {
                try {
                    FileLock fileLock = this.fileLock;
                    if (fileLock != null) {
                        fileLock.release();
                    }
                    RandomAccessFile randomAccessFile = this.raf;
                    if (randomAccessFile != null && (channel = randomAccessFile.getChannel()) != null) {
                        channel.close();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.da.loc21", "unl1", "java/lang/Exception", ProfileManager.VERSION);
                    BdpAppMonitor.reportError(null, "LockObject", "ReleaseFileLock", Log.getStackTraceString(e));
                }
            }
            this.threadLock.unlock();
            if (jElapsedRealtime > 500) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("UseTooMuchTimeInLock: ");
                sb.append(jElapsedRealtime);
                BdpAppMonitor.reportError(null, "LockObject", StringBuilderCache.release(sb), Log.getStackTraceString(new Throwable()));
            }
        } finally {
            this.fileLock = null;
            this.raf = null;
        }
    }

    public LockObject(File file) {
        this.lockFile = file;
    }

    public final boolean tryLock(long j, boolean z) throws IOException {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        try {
            if (!this.threadLock.tryLock(j, TimeUnit.MILLISECONDS)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("GetLockWaitTimeout: ");
                sb.append(j);
                BdpAppMonitor.reportError(null, "LockObject", StringBuilderCache.release(sb), Log.getStackTraceString(new Throwable()));
                return false;
            }
            if (this.threadLock.getHoldCount() == 1) {
                try {
                    if (!this.lockFile.exists()) {
                        this.lockFile.createNewFile();
                    }
                    if (!this.lockFile.exists()) {
                        this.threadLock.unlock();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("CreateLockFileFail: ");
                        sb2.append(this.lockFile.getAbsolutePath());
                        BdpAppMonitor.reportError(null, "LockObject", StringBuilderCache.release(sb2), Log.getStackTraceString(new Throwable()));
                        return false;
                    }
                    RandomAccessFile randomAccessFile = new RandomAccessFile(this.lockFile, "rw");
                    this.raf = randomAccessFile;
                    this.fileLock = randomAccessFile.getChannel().lock(0L, Long.MAX_VALUE, z);
                    this.obtainLockTimeStamp = SystemClock.elapsedRealtime();
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.app.set1.da.loc21", "trloc2", "java/lang/Exception", ProfileManager.VERSION);
                    this.threadLock.unlock();
                    BdpLogger.e("LockObject", "LockFileLockFail", e);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("LockFileLockFail: ");
                    sb3.append(this.lockFile.getAbsolutePath());
                    BdpAppMonitor.reportError(null, "LockObject", StringBuilderCache.release(sb3), Log.getStackTraceString(e));
                    return false;
                }
            }
            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
            if (jElapsedRealtime2 > 200) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("LockUseTooMuchTime: ");
                sb4.append(jElapsedRealtime2);
                BdpAppMonitor.reportError(null, "LockObject", StringBuilderCache.release(sb4), Log.getStackTraceString(new Throwable()));
            }
            return true;
        } catch (InterruptedException e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.app.set1.da.loc21", "trloc2", "java/lang/InterruptedException", ProfileManager.VERSION);
            BdpAppMonitor.reportError(null, "LockObject", "GetThreadLockFailed: interrupted", Log.getStackTraceString(e2));
            return false;
        }
    }
}
