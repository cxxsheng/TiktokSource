package com.bytedance.unisus.proto;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes30.dex */
public final class Serializer {
    public ByteBuffer buffer;
    public int capacity;

    public final ByteBuffer getBuffer() {
        return this.buffer;
    }

    public final /* synthetic */ <T> void invoke(int i, T[] tArr, Function1<? super T, Byte> function1) {
        ensureCapacity(tArr.length + 6);
        int i2 = (i << 3) | 2;
        if (i2 > 127) {
            getBuffer().put((byte) (i2 | 128));
            getBuffer().put((byte) (i2 >> 7));
        } else {
            getBuffer().put((byte) i2);
        }
        writeVarLen(tArr.length);
        for (T t2 : tArr) {
            getBuffer().put(function1.invoke(t2).byteValue());
        }
    }

    public final void invoke(int i, String str) {
        if (str.length() < 42) {
            ensureCapacity((str.length() * 3) + 3);
            int i2 = (i << 3) | 2;
            if (i2 > 127) {
                getBuffer().put((byte) (i2 | 128));
                getBuffer().put((byte) (i2 >> 7));
            } else {
                getBuffer().put((byte) i2);
            }
            int iPosition = this.buffer.position();
            this.buffer.position(iPosition + 1);
            int length = str.length();
            char c = 0;
            for (int i3 = 0; i3 < length; i3++) {
                char cCharAt = str.charAt(i3);
                if (cCharAt < 128) {
                    this.buffer.put((byte) cCharAt);
                } else if (cCharAt < 2048) {
                    this.buffer.put((byte) (((cCharAt >> 6) & 31) | 192));
                    this.buffer.put((byte) ((cCharAt & '?') | 128));
                } else if (cCharAt < 55296 || cCharAt > 57343) {
                    this.buffer.put((byte) (((cCharAt >> '\f') & 15) | 224));
                    this.buffer.put((byte) (((cCharAt >> 6) & 63) | 128));
                    this.buffer.put((byte) ((cCharAt & '?') | 128));
                } else if (cCharAt < 56320) {
                    c = cCharAt;
                } else {
                    int i4 = ((cCharAt & 1023) | ((c & 1023) << 10)) + LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
                    this.buffer.put((byte) (((i4 >> 18) & 7) | ReportExperiment.MASK_REPORT));
                    this.buffer.put((byte) (((i4 >> 12) & 63) | 128));
                    this.buffer.put((byte) (((i4 >> 6) & 63) | 128));
                    this.buffer.put((byte) ((i4 & 63) | 128));
                }
            }
            this.buffer.put(iPosition, (byte) ((this.buffer.position() - iPosition) - 1));
            return;
        }
        byte[] bytes = str.getBytes(Charsets.UTF_8);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        ensureCapacity(bytes.length + 6);
        int i5 = (i << 3) | 2;
        if (i5 > 127) {
            getBuffer().put((byte) (i5 | 128));
            getBuffer().put((byte) (i5 >> 7));
        } else {
            getBuffer().put((byte) i5);
        }
        writeVarLen(bytes.length);
        this.buffer.put(bytes, 0, bytes.length);
    }

    public final void invoke(int i, byte[] bArr) {
        int length = bArr.length;
        ensureCapacity(length + 6);
        int i2 = (i << 3) | 2;
        if (i2 > 127) {
            getBuffer().put((byte) (i2 | 128));
            getBuffer().put((byte) (i2 >> 7));
        } else {
            getBuffer().put((byte) i2);
        }
        writeVarLen(length);
        getBuffer().put(bArr, 0, bArr.length);
    }

    public final void invoke(int i, int[] iArr) {
        int length = iArr.length * 4;
        ensureCapacity(length + 6);
        int i2 = (i << 3) | 2;
        if (i2 > 127) {
            getBuffer().put((byte) (i2 | 128));
            getBuffer().put((byte) (i2 >> 7));
        } else {
            getBuffer().put((byte) i2);
        }
        writeVarLen(length);
        getBuffer().asIntBuffer().put(iArr, 0, iArr.length);
        getBuffer().position(getBuffer().position() + length);
    }

    public final void invoke(int i, float[] fArr) {
        int length = fArr.length * 4;
        ensureCapacity(length + 6);
        int i2 = (i << 3) | 2;
        if (i2 > 127) {
            getBuffer().put((byte) (i2 | 128));
            getBuffer().put((byte) (i2 >> 7));
        } else {
            getBuffer().put((byte) i2);
        }
        writeVarLen(length);
        getBuffer().asFloatBuffer().put(fArr, 0, fArr.length);
        getBuffer().position(getBuffer().position() + length);
    }

    public final void invoke(int i, long[] jArr) {
        int length = jArr.length * 8;
        ensureCapacity(length + 6);
        int i2 = (i << 3) | 2;
        if (i2 > 127) {
            getBuffer().put((byte) (i2 | 128));
            getBuffer().put((byte) (i2 >> 7));
        } else {
            getBuffer().put((byte) i2);
        }
        writeVarLen(length);
        getBuffer().asLongBuffer().put(jArr, 0, jArr.length);
        getBuffer().position(getBuffer().position() + length);
    }

    public final void invoke(int i, double[] dArr) {
        int length = dArr.length * 8;
        ensureCapacity(length + 6);
        int i2 = (i << 3) | 2;
        if (i2 > 127) {
            getBuffer().put((byte) (i2 | 128));
            getBuffer().put((byte) (i2 >> 7));
        } else {
            getBuffer().put((byte) i2);
        }
        writeVarLen(length);
        getBuffer().asDoubleBuffer().put(dArr, 0, dArr.length);
        getBuffer().position(getBuffer().position() + length);
    }

    public final void invoke(int i, Function0<Unit> function0) {
        ensureCapacity(6);
        int i2 = (i << 3) | 2;
        if (i2 > 127) {
            getBuffer().put((byte) (i2 | 128));
            getBuffer().put((byte) (i2 >> 7));
        } else {
            getBuffer().put((byte) i2);
        }
        int iPosition = this.buffer.position();
        int i3 = iPosition + 2;
        this.buffer.position(i3);
        function0.invoke();
        int iPosition2 = (this.buffer.position() - iPosition) - 2;
        if (iPosition2 < 16384) {
            this.buffer.put(iPosition, (byte) ((iPosition2 & NitaOptAB.OPEN_ALL) | 128));
            this.buffer.put(iPosition + 1, (byte) (iPosition2 >> 7));
            return;
        }
        this.buffer.position(i3);
        byte[] bArr = new byte[iPosition2];
        this.buffer.get(bArr, 0, iPosition2);
        this.buffer.position(iPosition);
        ensureCapacity(iPosition2 + 4);
        writeVarLen(iPosition2);
        this.buffer.put(bArr);
    }

    public final ByteBuffer crop() {
        ByteBuffer byteBuffer = this.buffer;
        byteBuffer.flip();
        ByteBuffer byteBufferSlice = byteBuffer.slice();
        Intrinsics.checkExpressionValueIsNotNull(byteBufferSlice, "buffer.apply { flip() }.slice()");
        return byteBufferSlice;
    }

    public final void serialize(Serializable serializable) {
        serializable._serialize(this);
    }

    public final void setBuffer(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
    }

    public Serializer(ByteBuffer byteBuffer) {
        this.buffer = byteBuffer;
        this.capacity = byteBuffer.capacity();
        this.buffer.clear();
        this.buffer.order(ByteOrder.LITTLE_ENDIAN);
    }

    public final void writeVarLen(int i) {
        while (i > 127) {
            this.buffer.put((byte) (i | 128));
            i >>= 7;
        }
        this.buffer.put((byte) i);
    }

    public final void ensureCapacity(int i) {
        int i2;
        int iPosition = i + this.buffer.position();
        if (iPosition > this.capacity) {
            do {
                i2 = this.capacity << 1;
                this.capacity = i2;
            } while (iPosition > i2);
            this.buffer.flip();
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(this.capacity);
            byteBufferAllocateDirect.put(this.buffer);
            this.buffer = byteBufferAllocateDirect;
            byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
        }
    }

    public final void writeId(int i) {
        if (i > 127) {
            getBuffer().put((byte) (i | 128));
            getBuffer().put((byte) (i >> 7));
        } else {
            getBuffer().put((byte) i);
        }
    }

    public final void invoke(int i, Serializable serializable) {
        invoke(i, (Function0<Unit>) new ALambdaS536S0200000_11(this, serializable, 70));
    }

    public final void invoke(int i, final Object obj) {
        invoke(i, new Function0<Unit>() { // from class: com.bytedance.unisus.proto.Serializer.invoke.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                byte b;
                Object obj2 = obj;
                if (obj2 instanceof Boolean) {
                    Serializer serializer = Serializer.this;
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    serializer.ensureCapacity(3);
                    serializer.getBuffer().put((byte) 8);
                    ByteBuffer buffer = serializer.getBuffer();
                    if (zBooleanValue) {
                        b = (byte) 1;
                    } else {
                        b = (byte) 0;
                    }
                    buffer.put(b);
                } else if (obj2 instanceof Integer) {
                    Serializer serializer2 = Serializer.this;
                    int iIntValue = ((Number) obj2).intValue();
                    serializer2.ensureCapacity(6);
                    serializer2.getBuffer().put((byte) 21);
                    serializer2.getBuffer().putInt(iIntValue);
                } else if (obj2 instanceof Long) {
                    Serializer serializer3 = Serializer.this;
                    long jLongValue = ((Number) obj2).longValue();
                    serializer3.ensureCapacity(10);
                    serializer3.getBuffer().put((byte) 33);
                    serializer3.getBuffer().putLong(jLongValue);
                } else if (obj2 instanceof Float) {
                    Serializer serializer4 = Serializer.this;
                    float fFloatValue = ((Number) obj2).floatValue();
                    serializer4.ensureCapacity(6);
                    serializer4.getBuffer().put((byte) 53);
                    serializer4.getBuffer().putFloat(fFloatValue);
                } else if (obj2 instanceof Double) {
                    Serializer serializer5 = Serializer.this;
                    double dDoubleValue = ((Number) obj2).doubleValue();
                    serializer5.ensureCapacity(10);
                    serializer5.getBuffer().put((byte) 57);
                    serializer5.getBuffer().putDouble(dDoubleValue);
                } else if (obj2 instanceof String) {
                    Serializer.this.invoke(8, (String) obj2);
                } else if (obj2 instanceof byte[]) {
                    Serializer serializer6 = Serializer.this;
                    byte[] bArr = (byte[]) obj2;
                    int length = bArr.length;
                    serializer6.ensureCapacity(length + 6);
                    serializer6.getBuffer().put((byte) 82);
                    serializer6.writeVarLen(length);
                    serializer6.getBuffer().put(bArr, 0, bArr.length);
                } else if (obj2 instanceof int[]) {
                    Serializer serializer7 = Serializer.this;
                    int[] iArr = (int[]) obj2;
                    int length2 = iArr.length * 4;
                    serializer7.ensureCapacity(length2 + 6);
                    serializer7.getBuffer().put((byte) 98);
                    serializer7.writeVarLen(length2);
                    serializer7.getBuffer().asIntBuffer().put(iArr, 0, iArr.length);
                    serializer7.getBuffer().position(serializer7.getBuffer().position() + length2);
                } else if (obj2 instanceof long[]) {
                    Serializer serializer8 = Serializer.this;
                    long[] jArr = (long[]) obj2;
                    int length3 = jArr.length * 8;
                    serializer8.ensureCapacity(length3 + 6);
                    serializer8.getBuffer().put((byte) 106);
                    serializer8.writeVarLen(length3);
                    serializer8.getBuffer().asLongBuffer().put(jArr, 0, jArr.length);
                    serializer8.getBuffer().position(serializer8.getBuffer().position() + length3);
                } else if (obj2 instanceof float[]) {
                    Serializer serializer9 = Serializer.this;
                    float[] fArr = (float[]) obj2;
                    int length4 = fArr.length * 4;
                    serializer9.ensureCapacity(length4 + 6);
                    serializer9.getBuffer().put((byte) 114);
                    serializer9.writeVarLen(length4);
                    serializer9.getBuffer().asFloatBuffer().put(fArr, 0, fArr.length);
                    serializer9.getBuffer().position(serializer9.getBuffer().position() + length4);
                } else if (obj2 instanceof double[]) {
                    Serializer serializer10 = Serializer.this;
                    double[] dArr = (double[]) obj2;
                    int length5 = dArr.length * 8;
                    serializer10.ensureCapacity(length5 + 6);
                    serializer10.getBuffer().put((byte) 122);
                    serializer10.writeVarLen(length5);
                    serializer10.getBuffer().asDoubleBuffer().put(dArr, 0, dArr.length);
                    serializer10.getBuffer().position(serializer10.getBuffer().position() + length5);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("value for variant not accepted: ");
                    sb.append(obj);
                    throw new IllegalArgumentException(StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        });
    }

    public final void invoke(int i, double d) {
        ensureCapacity(10);
        int i2 = (i << 3) | 1;
        if (i2 > 127) {
            getBuffer().put((byte) (i2 | 128));
            getBuffer().put((byte) (i2 >> 7));
        } else {
            getBuffer().put((byte) i2);
        }
        getBuffer().putDouble(d);
    }

    public final void invoke(int i, long j) {
        ensureCapacity(10);
        int i2 = (i << 3) | 1;
        if (i2 > 127) {
            getBuffer().put((byte) (i2 | 128));
            getBuffer().put((byte) (i2 >> 7));
        } else {
            getBuffer().put((byte) i2);
        }
        getBuffer().putLong(j);
    }

    public final void u16(int i, String str) {
        int i2;
        int length = str.length();
        int i3 = length << 1;
        ensureCapacity(i3 + 7);
        int i4 = (i << 3) | 2;
        if (i4 > 127) {
            getBuffer().put((byte) (i4 | 128));
            getBuffer().put((byte) (i4 >> 7));
        } else {
            getBuffer().put((byte) i4);
        }
        writeVarLen(i3);
        int iPosition = this.buffer.position();
        int i5 = i3 + iPosition;
        if ((iPosition & 1) != 0) {
            ByteBuffer byteBuffer = this.buffer;
            i2 = 1;
            int i6 = iPosition - 1;
            byteBuffer.put(i6, (byte) (byteBuffer.get(i6) | 128));
            this.buffer.put((byte) 0);
        } else {
            i2 = 0;
        }
        int i7 = i5 + i2;
        CharBuffer charBufferAsCharBuffer = this.buffer.asCharBuffer();
        char[] cArr = new char[2048];
        int i8 = 0;
        while (true) {
            int i9 = i8 + 2048;
            if (i9 < length) {
                str.getChars(i8, i9, cArr, 0);
                charBufferAsCharBuffer.put(cArr, 0, 2048);
                i8 = i9;
            } else {
                str.getChars(i8, length, cArr, 0);
                charBufferAsCharBuffer.put(cArr, 0, length - i8);
                this.buffer.position(i7);
                return;
            }
        }
    }

    public final void invoke(int i, float f) {
        ensureCapacity(6);
        int i2 = (i << 3) | 5;
        if (i2 > 127) {
            getBuffer().put((byte) (i2 | 128));
            getBuffer().put((byte) (i2 >> 7));
        } else {
            getBuffer().put((byte) i2);
        }
        getBuffer().putFloat(f);
    }

    public final void invoke(int i, int i2) {
        ensureCapacity(6);
        int i3 = (i << 3) | 5;
        if (i3 > 127) {
            getBuffer().put((byte) (i3 | 128));
            getBuffer().put((byte) (i3 >> 7));
        } else {
            getBuffer().put((byte) i3);
        }
        getBuffer().putInt(i2);
    }

    public final void invoke(int i, boolean z) {
        byte b;
        ensureCapacity(3);
        int i2 = i << 3;
        if (i2 > 127) {
            getBuffer().put((byte) (i2 | 128));
            getBuffer().put((byte) (i2 >> 7));
        } else {
            getBuffer().put((byte) i2);
        }
        ByteBuffer buffer = getBuffer();
        if (z) {
            b = (byte) 1;
        } else {
            b = (byte) 0;
        }
        buffer.put(b);
    }

    public final void invoke(int i, byte b) {
        ensureCapacity(3);
        int i2 = i << 3;
        if (i2 > 127) {
            getBuffer().put((byte) (i2 | 128));
            getBuffer().put((byte) (i2 >> 7));
        } else {
            getBuffer().put((byte) i2);
        }
        getBuffer().put(b);
    }
}
