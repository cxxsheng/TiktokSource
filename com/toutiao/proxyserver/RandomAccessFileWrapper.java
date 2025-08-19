package com.toutiao.proxyserver;

import X.C20146313lS;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.RandomAccessFile;

/* loaded from: classes36.dex */
public final class RandomAccessFileWrapper {
    public final RandomAccessFile LIZ;

    public static class FileException extends Exception {
        public FileException() {
        }

        public FileException(Throwable th) {
            super(th);
        }
    }

    public final void LIZ() {
        RandomAccessFile randomAccessFile = this.LIZ;
        TransmitHandler transmitHandler = C20146313lS.LIZ;
        if (randomAccessFile != null) {
            try {
                randomAccessFile.getFD().sync();
            } catch (Throwable unused) {
            }
            try {
                randomAccessFile.close();
            } catch (Throwable unused2) {
            }
        }
    }

    public RandomAccessFileWrapper(File file, String str) throws FileException {
        try {
            this.LIZ = new RandomAccessFile(file, str);
        } catch (FileNotFoundException e) {
            throw new FileException(e);
        }
    }
}
