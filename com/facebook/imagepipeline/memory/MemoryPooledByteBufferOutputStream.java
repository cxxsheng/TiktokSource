package com.facebook.imagepipeline.memory;

import X.AbstractC1888620z8b;
import X.AbstractC1889670zAI;
import X.InterfaceC1889120z9P;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.references.CloseableReference;
import java.io.IOException;

/* loaded from: classes32.dex */
public final class MemoryPooledByteBufferOutputStream extends AbstractC1888620z8b {
    public final AbstractC1889670zAI a;
    public CloseableReference<InterfaceC1889120z9P> b;
    public int c;

    @Override // X.AbstractC1888620z8b
    public int size() {
        return this.c;
    }

    public static class InvalidStreamException extends RuntimeException {
        public InvalidStreamException() {
            super("OutputStream no longer valid");
        }
    }

    @Override // X.AbstractC1888620z8b, java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        CloseableReference.closeSafely(this.b);
        this.b = null;
        this.c = -1;
        super.close();
    }

    @Override // X.AbstractC1888620z8b
    public MemoryPooledByteBuffer toByteBuffer() {
        if (CloseableReference.isValid(this.b)) {
            return new MemoryPooledByteBuffer(this.b, this.c);
        }
        throw new InvalidStreamException();
    }

    public MemoryPooledByteBufferOutputStream(AbstractC1889670zAI abstractC1889670zAI) {
        this(abstractC1889670zAI, abstractC1889670zAI.i[0]);
    }

    @Override // java.io.OutputStream
    public void write(int i) throws IOException {
        write(new byte[]{(byte) i});
    }

    public MemoryPooledByteBufferOutputStream(AbstractC1889670zAI abstractC1889670zAI, int i) {
        boolean z;
        if (i > 0) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z);
        Preconditions.checkNotNull(abstractC1889670zAI);
        AbstractC1889670zAI abstractC1889670zAI2 = abstractC1889670zAI;
        this.a = abstractC1889670zAI2;
        this.c = 0;
        this.b = CloseableReference.of(abstractC1889670zAI2.get(i), abstractC1889670zAI2);
    }

    @Override // java.io.OutputStream
    public void write(byte[] bArr, int i, int i2) throws Throwable {
        if (i >= 0 && i2 >= 0 && i + i2 <= bArr.length) {
            if (CloseableReference.isValid(this.b)) {
                int i3 = this.c + i2;
                if (CloseableReference.isValid(this.b)) {
                    if (i3 > this.b.get().getSize()) {
                        InterfaceC1889120z9P interfaceC1889120z9P = this.a.get(i3);
                        this.b.get().copy(0, interfaceC1889120z9P, 0, this.c);
                        this.b.close();
                        this.b = CloseableReference.of(interfaceC1889120z9P, this.a);
                    }
                    this.b.get().write(this.c, bArr, i, i2);
                    this.c += i2;
                    return;
                }
                throw new InvalidStreamException();
            }
            throw new InvalidStreamException();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("length=");
        sb.append(bArr.length);
        sb.append("; regionStart=");
        sb.append(i);
        sb.append("; regionLength=");
        sb.append(i2);
        throw new ArrayIndexOutOfBoundsException(StringBuilderCache.release(sb));
    }
}
