package com.lynx.react.bridge.mapbuffer;

import X.AbstractC2295361EmB;
import X.InterfaceC2292051Egq;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.mapbuffer.MapBuffer;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Iterator;

/* loaded from: classes46.dex */
public class ReadableMapBuffer extends AbstractC2295361EmB implements MapBuffer {
    @Override // X.AbstractC2295361EmB
    public final int LIZ(int i) {
        return (i * 12) + 8;
    }

    @Override // java.lang.Iterable
    public final Iterator<InterfaceC2292051Egq> iterator() {
        return new Iterator<InterfaceC2292051Egq>(this) { // from class: X.1Eh3
            public final C2292191Eh4 a;

            @Override // java.util.Iterator
            public final boolean hasNext() {
                return this.a.hasNext();
            }

            /* JADX WARN: Type inference failed for: r0v1, types: [X.1Egq, java.lang.Object] */
            @Override // java.util.Iterator
            public final InterfaceC2292051Egq next() {
                return this.a.next();
            }

            {
                this.getClass();
                this.a = new C2292191Eh4(this);
            }
        };
    }

    @Override // com.lynx.react.bridge.mapbuffer.MapBuffer
    public final boolean contains(int i) {
        if (LJ(i) != -1) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.react.bridge.mapbuffer.MapBuffer
    public final double getDouble(int i) {
        return this.a.getDouble(LJI(i, MapBuffer.DataType.DOUBLE));
    }

    @Override // com.lynx.react.bridge.mapbuffer.MapBuffer
    public final int getInt(int i) {
        return this.a.getInt(LJI(i, MapBuffer.DataType.INT));
    }

    @Override // com.lynx.react.bridge.mapbuffer.MapBuffer
    public final long getLong(int i) {
        return this.a.getLong(LJI(i, MapBuffer.DataType.LONG));
    }

    @Override // com.lynx.react.bridge.mapbuffer.MapBuffer
    public final ReadableMapBuffer LJIILL(int i) {
        return new ReadableMapBuffer(ByteBuffer.wrap(LIZLLL(LJI(i, MapBuffer.DataType.ARRAY))), -1);
    }

    @Override // com.lynx.react.bridge.mapbuffer.MapBuffer
    public final boolean getBoolean(int i) {
        if (this.a.getInt(LJI(i, MapBuffer.DataType.BOOL)) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.lynx.react.bridge.mapbuffer.MapBuffer
    public final String getString(int i) {
        return new String(LIZLLL(LJI(i, MapBuffer.DataType.STRING)), Charset.defaultCharset());
    }

    @Override // com.lynx.react.bridge.mapbuffer.MapBuffer
    public final MapBuffer.DataType getType(int i) {
        return MapBuffer.DataType.values()[this.a.getShort((LJ(i) * 12) + 8 + 2)];
    }

    public final int LJ(int i) {
        int i2 = this.b - 1;
        int i3 = 0;
        while (i3 <= i2) {
            int i4 = (i3 + i2) >> 1;
            short s = this.a.getShort((i4 * 12) + 8);
            if (s < i) {
                i3 = i4 + 1;
            } else if (s > i) {
                i2 = i4 - 1;
            } else {
                return i4;
            }
        }
        return -1;
    }

    public ReadableMapBuffer(ByteBuffer byteBuffer, int i) {
        super(byteBuffer, i, 4);
    }

    public static ReadableMapBuffer fromByteBufferWithCount(byte[] bArr, int i) {
        if (bArr == null) {
            return null;
        }
        return new ReadableMapBuffer(ByteBuffer.wrap(bArr), i);
    }

    public final int LJI(int i, MapBuffer.DataType dataType) {
        int iLJ = LJ(i);
        if (iLJ == -1) {
            return -1;
        }
        int i2 = (iLJ * 12) + 8;
        MapBuffer.DataType dataType2 = MapBuffer.DataType.values()[this.a.getShort(i2 + 2)];
        if (dataType2 == dataType) {
            return i2 + 4;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected ");
        sb.append(dataType);
        sb.append(" for key: ");
        sb.append(i);
        sb.append(", found ");
        sb.append(dataType2);
        sb.append(" instead.");
        throw new RuntimeException(StringBuilderCache.release(sb));
    }
}
