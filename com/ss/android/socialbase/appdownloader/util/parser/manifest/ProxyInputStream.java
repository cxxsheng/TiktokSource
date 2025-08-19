package com.ss.android.socialbase.appdownloader.util.parser.manifest;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes35.dex */
public abstract class ProxyInputStream extends FilterInputStream {
    public void afterRead(int i) {
    }

    public void beforeRead(int i) {
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return ((FilterInputStream) this).in.markSupported();
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int available() throws IOException {
        try {
            return super.available();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.manifest.ProxyInputStream", "ava", "java/io/IOException", ProfileManager.VERSION);
            handleIOException(e);
            return 0;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (((FilterInputStream) this).in != null) {
            try {
                ((FilterInputStream) this).in.close();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.manifest.ProxyInputStream", "clo", "java/io/IOException", ProfileManager.VERSION);
                handleIOException(e);
            }
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        try {
            ((FilterInputStream) this).in.reset();
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.manifest.ProxyInputStream", "res6", "java/io/IOException", ProfileManager.VERSION);
            handleIOException(e);
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read() throws IOException {
        int i = 1;
        try {
            beforeRead(1);
            int i2 = ((FilterInputStream) this).in.read();
            if (i2 == -1) {
                i = -1;
            }
            afterRead(i);
            return i2;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.manifest.ProxyInputStream", "rea", "java/io/IOException", ProfileManager.VERSION);
            handleIOException(e);
            return -1;
        }
    }

    public ProxyInputStream(InputStream inputStream) {
        super(inputStream);
    }

    public void handleIOException(IOException iOException) throws IOException {
        throw iOException;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        ((FilterInputStream) this).in.mark(i);
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public long skip(long j) throws IOException {
        try {
            return ((FilterInputStream) this).in.skip(j);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.manifest.ProxyInputStream", "sk", "java/io/IOException", ProfileManager.VERSION);
            handleIOException(e);
            return 0L;
        }
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr) throws IOException {
        int length;
        if (bArr == null) {
            length = 0;
        } else {
            try {
                length = bArr.length;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.manifest.ProxyInputStream", "rea", "java/io/IOException", ProfileManager.VERSION);
                handleIOException(e);
                return -1;
            }
        }
        beforeRead(length);
        int i = ((FilterInputStream) this).in.read(bArr);
        afterRead(i);
        return i;
    }

    @Override // java.io.FilterInputStream, java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        try {
            beforeRead(i2);
            int i3 = ((FilterInputStream) this).in.read(bArr, i, i2);
            afterRead(i3);
            return i3;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.soc26.app16.uti.par.manifest.ProxyInputStream", "rea", "java/io/IOException", ProfileManager.VERSION);
            handleIOException(e);
            return -1;
        }
    }
}
