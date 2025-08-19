package com.bytedance.vmsdk.inspector_new.server;

import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.InputStream;

/* loaded from: classes40.dex */
public class LeakyBufferedInputStream extends BufferedInputStream {
    public boolean mLeaked;
    public boolean mMarked;

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public boolean markSupported() {
        return true;
    }

    private void throwIfLeaked() {
        if (!this.mLeaked) {
        } else {
            throw new IllegalStateException();
        }
    }

    private void throwIfMarked() {
        if (!this.mMarked) {
        } else {
            throw new IllegalStateException();
        }
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void reset() {
        throwIfLeaked();
        this.mMarked = false;
        super.reset();
    }

    private byte[] clearBufferLocked() {
        int i = ((BufferedInputStream) this).count - ((BufferedInputStream) this).pos;
        byte[] bArr = new byte[i];
        System.arraycopy(((BufferedInputStream) this).buf, ((BufferedInputStream) this).pos, bArr, 0, i);
        ((BufferedInputStream) this).pos = 0;
        ((BufferedInputStream) this).count = 0;
        return bArr;
    }

    public synchronized InputStream leakBufferAndStream() {
        throwIfLeaked();
        throwIfMarked();
        this.mLeaked = true;
        return new CompositeInputStream(new InputStream[]{new ByteArrayInputStream(clearBufferLocked()), ((BufferedInputStream) this).in});
    }

    @Override // java.io.BufferedInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized void mark(int i) {
        throwIfLeaked();
        this.mMarked = true;
        super.mark(i);
    }

    public LeakyBufferedInputStream(InputStream inputStream, int i) {
        super(inputStream, i);
    }
}
