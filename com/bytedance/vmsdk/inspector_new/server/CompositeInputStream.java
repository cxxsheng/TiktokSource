package com.bytedance.vmsdk.inspector_new.server;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes21.dex */
public class CompositeInputStream extends InputStream {
    public int mCurrentIndex;
    public final InputStream[] mStreams;

    @Override // java.io.InputStream
    public boolean markSupported() {
        return false;
    }

    @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        closeAll(this.mCurrentIndex);
    }

    @Override // java.io.InputStream
    public void reset() {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.InputStream
    public int available() {
        return this.mStreams[this.mCurrentIndex].available();
    }

    private boolean tryMoveToNextStream() {
        int i = this.mCurrentIndex;
        if (i + 1 < this.mStreams.length) {
            this.mCurrentIndex = i + 1;
            return true;
        }
        return false;
    }

    @Override // java.io.InputStream
    public int read() throws IOException {
        int i;
        do {
            i = this.mStreams[this.mCurrentIndex].read();
            if (i != -1) {
                break;
            }
        } while (tryMoveToNextStream());
        return i;
    }

    @Override // java.io.InputStream
    public void mark(int i) {
        throw new UnsupportedOperationException();
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr) {
        return read(bArr, 0, bArr.length);
    }

    @Override // java.io.InputStream
    public long skip(long j) {
        int i = read(new byte[(int) j]);
        if (i >= 0) {
            return i;
        }
        return -1L;
    }

    public CompositeInputStream(InputStream[] inputStreamArr) {
        if (inputStreamArr != null && inputStreamArr.length >= 2) {
            this.mStreams = inputStreamArr;
            this.mCurrentIndex = 0;
            return;
        }
        throw new IllegalArgumentException("Streams must be non-null and have more than 1 entry");
    }

    private void closeAll(int i) throws IOException {
        IOException iOException = null;
        int i2 = 0;
        while (true) {
            InputStream[] inputStreamArr = this.mStreams;
            if (i2 < inputStreamArr.length) {
                try {
                    inputStreamArr[i2].close();
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.b.vms.ins15.ser4.CompositeInputStream", "cloal", "java/io/IOException", ProfileManager.VERSION);
                    if (i2 == i || iOException == null) {
                        iOException = e;
                    }
                }
                i2++;
            } else {
                return;
            }
        }
    }

    @Override // java.io.InputStream
    public int read(byte[] bArr, int i, int i2) throws IOException {
        int i3;
        do {
            i3 = this.mStreams[this.mCurrentIndex].read(bArr, i, i2);
            if (i3 != -1) {
                break;
            }
        } while (tryMoveToNextStream());
        return i3;
    }
}
