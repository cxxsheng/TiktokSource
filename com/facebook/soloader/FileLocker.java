package com.facebook.soloader;

import com.GlobalProxyLancet;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.channels.FileLock;

/* loaded from: classes32.dex */
public final class FileLocker implements Closeable {
    public FileLock mLock;
    public FileOutputStream mLockFileOutputStream;

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        try {
            FileLock fileLock = this.mLock;
            if (fileLock != null) {
                fileLock.release();
            }
        } finally {
            this.mLockFileOutputStream.close();
        }
    }

    public static FileLocker lock(File file) {
        return new FileLocker(file, false);
    }

    public static FileLocker tryLock(File file) throws IOException {
        FileLocker fileLocker = new FileLocker(file, true);
        if (fileLocker.mLock == null) {
            fileLocker.close();
            return null;
        }
        return fileLocker;
    }

    public FileLocker(File file, boolean z) throws IOException {
        init(file, z);
    }

    private void init(File file, boolean z) throws IOException {
        FileLock fileLockTryLock;
        FileOutputStream fileOutputStream = new FileOutputStream(file);
        this.mLockFileOutputStream = fileOutputStream;
        try {
            if (z) {
                try {
                    fileLockTryLock = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream).tryLock();
                } catch (IOException unused) {
                    fileLockTryLock = null;
                }
            } else {
                fileLockTryLock = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_getChannel(fileOutputStream).lock();
            }
            if (fileLockTryLock == null) {
            }
            this.mLock = fileLockTryLock;
        } finally {
            this.mLockFileOutputStream.close();
        }
    }
}
