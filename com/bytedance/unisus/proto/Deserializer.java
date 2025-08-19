package com.bytedance.unisus.proto;

import com.bytedance.memoryx.StringBuilderCache;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes4.dex */
public final class Deserializer {
    public final ByteBuffer buffer;

    public final ByteBuffer getBuffer() {
        return this.buffer;
    }

    public final int readId() {
        byte b = this.buffer.get();
        if (b < 0) {
            return (b & Byte.MAX_VALUE) | (this.buffer.get() << 7);
        }
        return b;
    }

    public final int readVarLen() {
        byte b = this.buffer.get();
        int i = 0;
        int i2 = 0;
        while (b < 0) {
            i |= (b & Byte.MAX_VALUE) << i2;
            i2 += 7;
            b = this.buffer.get();
        }
        return (b << i2) | i;
    }

    public Deserializer(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void read(Function2<? super Integer, ? super ByteBuffer, Unit> function2) {
        ByteBuffer byteBufferSlice;
        ByteBuffer buffer = getBuffer();
        int iLimit = buffer.limit();
        int iPosition = buffer.position();
        while (iPosition < iLimit) {
            int id = readId();
            int iPosition2 = buffer.position();
            int i = id & 7;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 5) {
                            iPosition = iPosition2 + 4;
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("An operation is not implemented: ");
                            sb.append("unreachable");
                            throw new NotImplementedError(StringBuilderCache.release(sb));
                        }
                    } else {
                        int varLen = readVarLen();
                        iPosition = buffer.position() + varLen;
                        byteBufferSlice = buffer.slice();
                        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferSlice.limit(varLen);
                        function2.invoke(Integer.valueOf(id), byteBufferSlice);
                        buffer.position(iPosition);
                    }
                } else {
                    iPosition = iPosition2 + 8;
                }
            } else {
                iPosition = iPosition2 + 1;
            }
            byteBufferSlice = buffer;
            function2.invoke(Integer.valueOf(id), byteBufferSlice);
            buffer.position(iPosition);
        }
    }

    public final /* synthetic */ <T> T readIf(int i, Function1<? super ByteBuffer, ? extends T> function1) {
        int id;
        int iPosition;
        ByteBuffer byteBufferSlice;
        ByteBuffer buffer = getBuffer();
        if (buffer.position() >= buffer.limit() || (id = readId()) != i) {
            return null;
        }
        int iPosition2 = buffer.position();
        int i2 = id & 7;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 5) {
                        iPosition = iPosition2 + 4;
                    } else {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("An operation is not implemented: ");
                        sb.append("unreachable");
                        throw new NotImplementedError(StringBuilderCache.release(sb));
                    }
                } else {
                    int varLen = readVarLen();
                    iPosition = buffer.position() + varLen;
                    byteBufferSlice = buffer.slice();
                    byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                    byteBufferSlice.limit(varLen);
                    T tInvoke = function1.invoke(byteBufferSlice);
                    buffer.position(iPosition);
                    return tInvoke;
                }
            } else {
                iPosition = iPosition2 + 8;
            }
        } else {
            iPosition = iPosition2 + 1;
        }
        byteBufferSlice = buffer;
        T tInvoke2 = function1.invoke(byteBufferSlice);
        buffer.position(iPosition);
        return tInvoke2;
    }
}
