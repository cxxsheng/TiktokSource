package com.bytedance.unisus.proto;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.unicorn.BufferPool;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.text.Charsets;

/* loaded from: classes30.dex */
public final class ProtoKt {
    public static final boolean getBoolean(ByteBuffer byteBuffer) {
        if (byteBuffer.get() == ((byte) 1)) {
            return true;
        }
        return false;
    }

    public static final byte[] getByteArray(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byte[] bArr = new byte[iLimit];
        byteBuffer.get(bArr, 0, iLimit);
        return bArr;
    }

    public static final double[] getDoubleArray(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit() / 8;
        double[] dArr = new double[iLimit];
        byteBuffer.asDoubleBuffer().get(dArr, 0, iLimit);
        return dArr;
    }

    public static final float[] getFloatArray(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit() / 4;
        float[] fArr = new float[iLimit];
        byteBuffer.asFloatBuffer().get(fArr, 0, iLimit);
        return fArr;
    }

    public static final int[] getIntArray(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit() / 4;
        int[] iArr = new int[iLimit];
        byteBuffer.asIntBuffer().get(iArr, 0, iLimit);
        return iArr;
    }

    public static final long[] getLongArray(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit() / 8;
        long[] jArr = new long[iLimit];
        byteBuffer.asLongBuffer().get(jArr, 0, iLimit);
        return jArr;
    }

    public static final String getString(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit();
        byte[] bArr = new byte[iLimit];
        byteBuffer.get(bArr, 0, iLimit);
        return new String(bArr, Charsets.UTF_8);
    }

    public static final String getU16String(ByteBuffer byteBuffer) {
        int iLimit = byteBuffer.limit() / 2;
        char[] cArr = new char[iLimit];
        byteBuffer.asCharBuffer().get(cArr, 0, iLimit);
        return new String(cArr);
    }

    public static final Object readAny(ByteBuffer byteBuffer) {
        Deserializer deserializer = new Deserializer(byteBuffer);
        ByteBuffer buffer = deserializer.getBuffer();
        if (buffer.position() < buffer.limit()) {
            int id = deserializer.readId();
            buffer.position();
            int i = id & 7;
            boolean z = true;
            if (i != 0 && i != 1) {
                if (i != 2) {
                    if (i != 5) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("An operation is not implemented: ");
                        sb.append("unreachable");
                        throw new NotImplementedError(StringBuilderCache.release(sb));
                    }
                } else {
                    int varLen = deserializer.readVarLen();
                    buffer.position();
                    buffer = buffer.slice();
                    buffer.order(ByteOrder.LITTLE_ENDIAN);
                    buffer.limit(varLen);
                }
            }
            switch (id) {
                case 8:
                    if (buffer.get() != ((byte) 1)) {
                        z = false;
                    }
                    return Boolean.valueOf(z);
                case 21:
                    return Integer.valueOf(buffer.getInt());
                case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                    return Long.valueOf(buffer.getLong());
                case 53:
                    return Float.valueOf(buffer.getFloat());
                case 57:
                    return Double.valueOf(buffer.getDouble());
                case 66:
                    int iLimit = buffer.limit();
                    byte[] bArr = new byte[iLimit];
                    buffer.get(bArr, 0, iLimit);
                    return new String(bArr, Charsets.UTF_8);
                case 82:
                    int iLimit2 = buffer.limit();
                    byte[] bArr2 = new byte[iLimit2];
                    buffer.get(bArr2, 0, iLimit2);
                    return bArr2;
                case 98:
                    int iLimit3 = buffer.limit() / 4;
                    int[] iArr = new int[iLimit3];
                    buffer.asIntBuffer().get(iArr, 0, iLimit3);
                    return iArr;
                case 106:
                    int iLimit4 = buffer.limit() / 8;
                    long[] jArr = new long[iLimit4];
                    buffer.asLongBuffer().get(jArr, 0, iLimit4);
                    return jArr;
                case 114:
                    int iLimit5 = buffer.limit() / 4;
                    float[] fArr = new float[iLimit5];
                    buffer.asFloatBuffer().get(fArr, 0, iLimit5);
                    return fArr;
                case 122:
                    int iLimit6 = buffer.limit() / 8;
                    double[] dArr = new double[iLimit6];
                    buffer.asDoubleBuffer().get(dArr, 0, iLimit6);
                    return dArr;
                default:
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("unknown variant id ");
                    sb2.append(id);
                    throw new IllegalStateException(StringBuilderCache.release(sb2));
            }
        }
        throw new IllegalStateException("should not reach here");
    }

    public static final void Serializer(Serializable serializable, Function1<? super ByteBuffer, Unit> function1) {
        ByteBuffer byteBufferAlloc = BufferPool.alloc();
        try {
            Serializer serializer = new Serializer(byteBufferAlloc);
            serializable._serialize(serializer);
            function1.invoke(serializer.crop());
        } finally {
            InlineMarker.finallyStart(1);
            BufferPool.release(byteBufferAlloc);
            InlineMarker.finallyEnd(1);
        }
    }

    public static final /* synthetic */ <T extends Deserializable> T read(ByteBuffer byteBuffer, T t2) {
        ByteBuffer byteBufferSlice;
        Deserializer deserializer = new Deserializer(byteBuffer);
        ByteBuffer buffer = deserializer.getBuffer();
        int iLimit = buffer.limit();
        int iPosition = buffer.position();
        while (iPosition < iLimit) {
            int id = deserializer.readId();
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
                        int varLen = deserializer.readVarLen();
                        iPosition = buffer.position() + varLen;
                        byteBufferSlice = buffer.slice();
                        byteBufferSlice.order(ByteOrder.LITTLE_ENDIAN);
                        byteBufferSlice.limit(varLen);
                        t2._parse(id, byteBufferSlice);
                        buffer.position(iPosition);
                    }
                } else {
                    iPosition = iPosition2 + 8;
                }
            } else {
                iPosition = iPosition2 + 1;
            }
            byteBufferSlice = buffer;
            t2._parse(id, byteBufferSlice);
            buffer.position(iPosition);
        }
        return t2;
    }
}
