package com.bytedance.minigame.common;

import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.channels.FileLock;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UnityGameFileLockHelper {
    public static final UnityGameFileLockHelper INSTANCE = new UnityGameFileLockHelper();
    public static final HashMap<String, AtomicBoolean> lockMap = new HashMap<>();

    @JvmStatic
    public static final AtomicBoolean getLock(String str) {
        AtomicBoolean atomicBoolean;
        HashMap<String, AtomicBoolean> map = lockMap;
        synchronized (map) {
            atomicBoolean = map.get(str);
            if (atomicBoolean == null) {
                atomicBoolean = new AtomicBoolean(false);
                map.put(str, atomicBoolean);
            }
        }
        return atomicBoolean;
    }

    @JvmStatic
    public static final File getLockFile(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str2);
        sb.append(".lock");
        return new File(str, StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final void lockToRun(String parentDir, String appId, Runnable runnable) throws IOException {
        Intrinsics.checkNotNullParameter(parentDir, "parentDir");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        lockToRun(parentDir, appId, runnable, false);
    }

    @JvmStatic
    public static final <T> T lockToRunWithResult(String parentDir, String appId, Callable<T> result) {
        Intrinsics.checkNotNullParameter(parentDir, "parentDir");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(result, "result");
        return (T) lockToRunWithResult(parentDir, appId, false, result);
    }

    @JvmStatic
    public static final boolean lockToRun(String parentDir, String appId, Runnable runnable, boolean z) throws IOException {
        RandomAccessFile randomAccessFile;
        Intrinsics.checkNotNullParameter(parentDir, "parentDir");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        File lockFile = getLockFile(parentDir, appId);
        FileLock fileLockLock = null;
        if (!lockFile.exists()) {
            File parentFile = lockFile.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            if (!lockFile.createNewFile()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("plugin meta file{");
                sb.append(lockFile.getName());
                sb.append("} create failed");
                String strRelease = StringBuilderCache.release(sb);
                if (BdpTrace.ENABLE) {
                    BdpTrace.appendTrace(strRelease, null);
                }
                throw new IOException(strRelease);
            }
        }
        AtomicBoolean lock = getLock(appId);
        synchronized (lock) {
            if (!lock.compareAndSet(false, true)) {
                runnable.run();
                return true;
            }
            try {
                randomAccessFile = new RandomAccessFile(lockFile, "rw");
                try {
                    if (z) {
                        fileLockLock = randomAccessFile.getChannel().tryLock();
                        if (fileLockLock == null) {
                            lock.set(false);
                            IOUtils.close(randomAccessFile);
                            return false;
                        }
                    } else {
                        fileLockLock = randomAccessFile.getChannel().lock();
                    }
                    runnable.run();
                    lock.set(false);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    IOUtils.close(randomAccessFile);
                    return true;
                } catch (Throwable th) {
                    th = th;
                    lock.set(false);
                    if (fileLockLock != null) {
                        fileLockLock.release();
                    }
                    IOUtils.close(randomAccessFile);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = null;
            }
        }
    }

    @JvmStatic
    public static final <T> T lockToRunWithResult(String parentDir, String appId, boolean z, Callable<T> result) throws IOException {
        RandomAccessFile randomAccessFile;
        FileLock fileLockLock;
        Intrinsics.checkNotNullParameter(parentDir, "parentDir");
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(result, "result");
        File lockFile = getLockFile(parentDir, appId);
        FileLock fileLock = null;
        if (!lockFile.exists()) {
            File parentFile = lockFile.getParentFile();
            if (parentFile != null) {
                parentFile.mkdirs();
            }
            if (!lockFile.createNewFile()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("plugin meta file{");
                sb.append(lockFile.getName());
                sb.append("} create failed");
                String strRelease = StringBuilderCache.release(sb);
                if (BdpTrace.ENABLE) {
                    BdpTrace.appendTrace(strRelease, null);
                }
                throw new IOException(strRelease);
            }
        }
        AtomicBoolean lock = getLock(appId);
        synchronized (lock) {
            if (!lock.compareAndSet(false, true)) {
                return result.call();
            }
            try {
                randomAccessFile = new RandomAccessFile(lockFile, "rw");
                try {
                    if (z) {
                        fileLockLock = randomAccessFile.getChannel().tryLock();
                        if (fileLockLock == null) {
                            throw new IOException("try lock failed");
                        }
                    } else {
                        fileLockLock = randomAccessFile.getChannel().lock();
                    }
                    FileLock fileLock2 = fileLockLock;
                    T tCall = result.call();
                    lock.set(false);
                    if (fileLock2 != null) {
                        fileLock2.release();
                    }
                    IOUtils.close(randomAccessFile);
                    return tCall;
                } catch (Throwable th) {
                    th = th;
                    lock.set(false);
                    if (0 != 0) {
                        fileLock.release();
                    }
                    IOUtils.close(randomAccessFile);
                    throw th;
                }
            } catch (Throwable th2) {
                th = th2;
                randomAccessFile = null;
            }
        }
    }
}
