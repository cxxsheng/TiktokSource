package com.tt.miniapp.streamloader;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes4.dex */
public class InputStreamWrapper extends InputStream {
    public volatile InputStream mWrappedStream;

    @Override // java.io.InputStream
    public int available() {
        waitForStreamSet();
        return this.mWrappedStream.available();
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        waitForStreamSet();
        this.mWrappedStream.close();
    }

    @Override // java.io.InputStream
    public boolean markSupported() {
        waitForStreamSet();
        return this.mWrappedStream.markSupported();
    }

    @Override // java.io.InputStream
    public synchronized void reset() {
        waitForStreamSet();
        this.mWrappedStream.reset();
    }

    private void waitForStreamSet() {
        if (this.mWrappedStream != null) {
            return;
        }
        synchronized (this) {
            while (this.mWrappedStream == null) {
                try {
                    wait();
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.str11.inp15", "wafostr1se", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
    }

    @Override // java.io.InputStream
    public int read() {
        waitForStreamSet();
        return this.mWrappedStream.read();
    }

    @Override // java.io.InputStream
    public synchronized void mark(int i) {
        waitForStreamSet();
        this.mWrappedStream.mark(i);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        waitForStreamSet();
        return this.mWrappedStream.read(bArr);
    }

    public void setInputStream(InputStream inputStream) {
        if (inputStream == null) {
            return;
        }
        this.mWrappedStream = inputStream;
        synchronized (this) {
            notifyAll();
        }
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        waitForStreamSet();
        return this.mWrappedStream.skip(j);
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) {
        waitForStreamSet();
        return this.mWrappedStream.read(bArr, i, i2);
    }
}
