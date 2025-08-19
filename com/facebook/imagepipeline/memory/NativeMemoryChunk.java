package com.facebook.imagepipeline.memory;

import X.C1776710wE6;
import X.C1889140z9R;
import X.InterfaceC1889120z9P;
import com.facebook.common.internal.Preconditions;
import java.io.Closeable;
import java.nio.ByteBuffer;

/* loaded from: classes32.dex */
public class NativeMemoryChunk implements InterfaceC1889120z9P, Closeable {
    public boolean mIsClosed;
    public final long mNativePtr;
    public final int mSize;

    public static native long nativeAllocate(int i);

    public static native void nativeCopyFromByteArray(long j, byte[] bArr, int i, int i2);

    public static native void nativeCopyToByteArray(long j, byte[] bArr, int i, int i2);

    public static native void nativeFree(long j);

    public static native void nativeMemcpy(long j, long j2, int i);

    public static native byte nativeReadByte(long j);

    @Override // X.InterfaceC1889120z9P
    public ByteBuffer getByteBuffer() {
        return null;
    }

    static {
        C1776710wE6.load();
    }

    @Override // X.InterfaceC1889120z9P
    public long getNativePtr() {
        return this.mNativePtr;
    }

    @Override // X.InterfaceC1889120z9P
    public int getSize() {
        return this.mSize;
    }

    @Override // X.InterfaceC1889120z9P
    public long getUniqueId() {
        return this.mNativePtr;
    }

    public NativeMemoryChunk() {
        this.mIsClosed = true;
    }

    @Override // X.InterfaceC1889120z9P
    public synchronized boolean isClosed() {
        return this.mIsClosed;
    }

    @Override // X.InterfaceC1889120z9P, java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() {
        if (!this.mIsClosed) {
            this.mIsClosed = true;
            nativeFree(this.mNativePtr);
        }
    }

    public void finalize() throws Throwable {
        if (isClosed()) {
            return;
        }
        try {
            close();
        } finally {
            super.finalize();
        }
    }

    public NativeMemoryChunk(int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        this.mSize = i;
        this.mNativePtr = nativeAllocate(i);
        this.mIsClosed = false;
    }

    @Override // X.InterfaceC1889120z9P
    public synchronized byte read(int i) {
        boolean z;
        boolean z2;
        boolean z3 = true;
        if (!isClosed()) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        if (i >= 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Preconditions.checkArgument(z2);
        if (i >= this.mSize) {
            z3 = false;
        }
        Preconditions.checkArgument(z3);
        return nativeReadByte(this.mNativePtr + i);
    }

    private void doCopy(int i, InterfaceC1889120z9P interfaceC1889120z9P, int i2, int i3) {
        if (interfaceC1889120z9P instanceof NativeMemoryChunk) {
            Preconditions.checkState(!isClosed());
            Preconditions.checkState(!interfaceC1889120z9P.isClosed());
            C1889140z9R.LIZ(i, interfaceC1889120z9P.getSize(), i2, i3, this.mSize);
            nativeMemcpy(interfaceC1889120z9P.getNativePtr() + i2, this.mNativePtr + i, i3);
            return;
        }
        throw new IllegalArgumentException("Cannot copy two incompatible MemoryChunks");
    }

    @Override // X.InterfaceC1889120z9P
    public void copy(int i, InterfaceC1889120z9P interfaceC1889120z9P, int i2, int i3) {
        Preconditions.checkNotNull(interfaceC1889120z9P);
        if (interfaceC1889120z9P.getUniqueId() == getUniqueId()) {
            Preconditions.checkArgument(false);
        }
        if (interfaceC1889120z9P.getUniqueId() < getUniqueId()) {
            synchronized (interfaceC1889120z9P) {
                synchronized (this) {
                    doCopy(i, interfaceC1889120z9P, i2, i3);
                }
            }
        } else {
            synchronized (this) {
                synchronized (interfaceC1889120z9P) {
                    doCopy(i, interfaceC1889120z9P, i2, i3);
                }
            }
        }
    }

    @Override // X.InterfaceC1889120z9P
    public synchronized int read(int i, byte[] bArr, int i2, int i3) {
        boolean z;
        int iMin;
        Preconditions.checkNotNull(bArr);
        if (!isClosed()) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        iMin = Math.min(Math.max(0, this.mSize - i), i3);
        C1889140z9R.LIZ(i, bArr.length, i2, iMin, this.mSize);
        nativeCopyToByteArray(this.mNativePtr + i, bArr, i2, iMin);
        return iMin;
    }

    @Override // X.InterfaceC1889120z9P
    public synchronized int write(int i, byte[] bArr, int i2, int i3) {
        boolean z;
        int iMin;
        Preconditions.checkNotNull(bArr);
        if (!isClosed()) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkState(z);
        iMin = Math.min(Math.max(0, this.mSize - i), i3);
        C1889140z9R.LIZ(i, bArr.length, i2, iMin, this.mSize);
        nativeCopyFromByteArray(this.mNativePtr + i, bArr, i2, iMin);
        return iMin;
    }
}
