package com.bytedance.unisus.unicorn;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.unicorn.Serializer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes4.dex */
public final class V8Serializer implements Serializer {
    public static char[] CHAR_ARRAY_BUF;
    public static final Companion Companion = new Companion();
    public ByteBuffer buffer;
    public int capacity;

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(String str) {
        int i;
        int length = str.length();
        if (length <= 32 && writeOneByte(str)) {
            return;
        }
        int i2 = length << 1;
        ensureCapacity(i2 + 7);
        if (i2 > 268435455) {
            i = 5;
        } else {
            i = i2 > 2097151 ? 4 : i2 > 16383 ? 3 : i2 > 127 ? 2 : 1;
        }
        if (((this.buffer.position() + i + 1) & 1) != 0) {
            this.buffer.put((byte) 0);
        }
        this.buffer.put((byte) 99);
        putVarint(i2);
        CharBuffer charBufferAsCharBuffer = this.buffer.asCharBuffer();
        Intrinsics.checkExpressionValueIsNotNull(charBufferAsCharBuffer, "buffer.asCharBuffer()");
        char[] cArrAllocCharBuf = Companion.allocCharBuf();
        int i3 = 0;
        while (true) {
            int i4 = i3 + 2048;
            if (i4 < length) {
                str.getChars(i3, i4, cArrAllocCharBuf, 0);
                charBufferAsCharBuffer.put(cArrAllocCharBuf, 0, 2048);
                i3 = i4;
            } else {
                str.getChars(i3, length, cArrAllocCharBuf, 0);
                charBufferAsCharBuffer.put(cArrAllocCharBuf, 0, length - i3);
                Companion.releaseCharBuf(cArrAllocCharBuf);
                ByteBuffer byteBuffer = this.buffer;
                byteBuffer.position(byteBuffer.position() + i2);
                return;
            }
        }
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(boolean[] zArr) {
        int length = zArr.length;
        ensureCapacity(length + 13);
        ByteBuffer byteBuffer = this.buffer;
        byteBuffer.put((byte) 65);
        putVarint(length);
        for (boolean z : zArr) {
            byteBuffer.put(z ? (byte) 84 : (byte) 70);
        }
        byteBuffer.put((byte) 36);
        byteBuffer.put((byte) 0);
        putVarint(length);
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(double[] dArr) {
        int length = dArr.length;
        ensureCapacity((length * 9) + 13);
        ByteBuffer byteBuffer = this.buffer;
        byteBuffer.put((byte) 65);
        putVarint(length);
        for (double d : dArr) {
            byteBuffer.put((byte) 78);
            byteBuffer.putDouble(d);
        }
        byteBuffer.put((byte) 36);
        byteBuffer.put((byte) 0);
        putVarint(length);
    }

    public final void value(Function1<ObjectSerializer, Unit>[] function1Arr) {
        int length = function1Arr.length;
        ensureCapacity(13);
        this.buffer.put((byte) 65);
        putVarint(length);
        for (Function1<ObjectSerializer, Unit> function1 : function1Arr) {
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(function1, 1);
            Function1<ObjectSerializer, Unit> function12 = function1;
            if (function12 == null) {
                Intrinsics.throwNpe();
            }
            value((Function1<? super ObjectSerializer, Unit>) function12);
        }
        ensureCapacity(7);
        ByteBuffer byteBuffer = this.buffer;
        byteBuffer.put((byte) 36);
        byteBuffer.put((byte) 0);
        putVarint(length);
    }

    public final ByteBuffer crop() {
        this.buffer.flip();
        return this.buffer;
    }

    public static final class Deserializer {
        public final ByteBuffer buffer;
        public final Vector<Object> objects;
        public static final Companion Companion = new Companion();
        public static final Object END_OBJECT_TAG = new Object();
        public static final Object END_ARRAY_TAG = new Object();
        public static final Object END_SPARSE_ARRAY_TAG = new Object();

        public final int readUint() {
            return Companion.nextVarint(this.buffer);
        }

        public final Object readValue() {
            int i = 0;
            switch (this.buffer.get()) {
                case 0:
                    return readValue();
                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                    int iNextVarint = Companion.nextVarint(this.buffer);
                    byte[] bArr = new byte[iNextVarint];
                    this.buffer.get(bArr, 0, iNextVarint);
                    Charset charset = StandardCharsets.ISO_8859_1;
                    Intrinsics.checkExpressionValueIsNotNull(charset, "StandardCharsets.ISO_8859_1");
                    return new String(bArr, charset);
                case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                    Companion companion = Companion;
                    companion.skipVarint(this.buffer);
                    companion.skipVarint(this.buffer);
                    return END_ARRAY_TAG;
                case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                case 48:
                case 95:
                    return null;
                case 64:
                    Companion companion2 = Companion;
                    companion2.skipVarint(this.buffer);
                    companion2.skipVarint(this.buffer);
                    return END_SPARSE_ARRAY_TAG;
                case 65:
                    int iNextVarint2 = Companion.nextVarint(this.buffer);
                    Object[] objArr = new Object[iNextVarint2];
                    for (int i2 = 0; i2 < iNextVarint2; i2++) {
                        objArr[i2] = null;
                    }
                    this.objects.add(objArr);
                    while (i < iNextVarint2) {
                        objArr[i] = readValue();
                        i++;
                    }
                    while (readValue() != END_ARRAY_TAG) {
                    }
                    return objArr;
                case 66:
                    int iNextVarint3 = Companion.nextVarint(this.buffer);
                    byte[] bArr2 = new byte[iNextVarint3];
                    this.buffer.get(bArr2, 0, iNextVarint3);
                    this.objects.add(bArr2);
                    return bArr2;
                case 70:
                    return Boolean.FALSE;
                case 73:
                    int iNextVarlong = (int) Companion.nextVarlong(this.buffer);
                    return Double.valueOf((-(iNextVarlong & 1)) ^ (iNextVarlong >> 1));
                case 78:
                    return Double.valueOf(this.buffer.getDouble());
                case 84:
                    return Boolean.TRUE;
                case 85:
                    return Double.valueOf(Companion.nextVarlong(this.buffer));
                case 94:
                    return this.objects.get(Companion.nextVarint(this.buffer));
                case 97:
                    int iNextVarint4 = Companion.nextVarint(this.buffer);
                    Object[] objArr2 = new Object[iNextVarint4];
                    while (i < iNextVarint4) {
                        objArr2[i] = null;
                        i++;
                    }
                    this.objects.add(objArr2);
                    while (true) {
                        Object value = readValue();
                        if (value != END_SPARSE_ARRAY_TAG) {
                            Object value2 = readValue();
                            if (value instanceof Integer) {
                                objArr2[((Integer) value).intValue()] = value2;
                            }
                        } else {
                            return objArr2;
                        }
                    }
                case 99:
                    int iNextVarint5 = Companion.nextVarint(this.buffer) >> 1;
                    if (iNextVarint5 == 0) {
                        return "";
                    }
                    char[] cArr = new char[iNextVarint5];
                    this.buffer.asCharBuffer().get(cArr, 0, iNextVarint5);
                    ByteBuffer byteBuffer = this.buffer;
                    byteBuffer.position(byteBuffer.position() + (iNextVarint5 << 1));
                    return new String(cArr, 0, iNextVarint5);
                case 110:
                    double d = this.buffer.getDouble();
                    this.objects.add(Double.valueOf(d));
                    return Double.valueOf(d);
                case 111:
                    HashMap map = new HashMap();
                    this.objects.add(map);
                    while (true) {
                        Object value3 = readValue();
                        if (value3 != END_OBJECT_TAG) {
                            if (value3 != null) {
                                map.put(value3, readValue());
                            } else {
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                            }
                        } else {
                            return map;
                        }
                    }
                case 115:
                    Object value4 = readValue();
                    this.objects.add(value4);
                    return value4;
                case 120:
                    Vector<Object> vector = this.objects;
                    Boolean bool = Boolean.FALSE;
                    vector.add(bool);
                    return bool;
                case com.xiaomi.camera.sdk.BuildConfig.VERSION_CODE /* 121 */:
                    Vector<Object> vector2 = this.objects;
                    Boolean bool2 = Boolean.TRUE;
                    vector2.add(bool2);
                    return bool2;
                case 123:
                    Companion.skipVarint(this.buffer);
                    return END_OBJECT_TAG;
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unsupported tag type ");
                    sb.append((char) this.buffer.get(r1.position() - 1));
                    throw new RuntimeException(StringBuilderCache.release(sb));
            }
        }

        public static final class Companion {
            public final void skipVarint(ByteBuffer byteBuffer) {
                while (byteBuffer.get() < 0) {
                }
            }

            public final int nextVarint(ByteBuffer byteBuffer) {
                byte b = byteBuffer.get();
                if (b >= 0) {
                    return b;
                }
                int i = (b & Byte.MAX_VALUE) | (byteBuffer.get() << 7);
                if (i > 0) {
                    return i;
                }
                int i2 = (i & 16383) | (byteBuffer.get() << 14);
                if (i2 > 0) {
                    return i2;
                }
                int i3 = (i2 & 2097151) | (byteBuffer.get() << 21);
                if (i3 > 0) {
                    return i3;
                }
                return (byteBuffer.get() << 28) | (i3 & 268435455);
            }

            public final long nextVarlong(ByteBuffer byteBuffer) {
                long j = byteBuffer.get();
                if (j >= 0) {
                    return j;
                }
                long j2 = (j & 127) | (byteBuffer.get() << 7);
                if (j2 > 0) {
                    return j2;
                }
                long j3 = (j2 & 16383) | (byteBuffer.get() << 14);
                if (j3 > 0) {
                    return j3;
                }
                long j4 = (j3 & 2097151) | (byteBuffer.get() << 21);
                if (j4 > 0) {
                    return j4;
                }
                long j5 = (j4 & 268435455) | (byteBuffer.get() << 28);
                if (j5 > 0) {
                    return j5;
                }
                long j6 = (j5 & 34359738367L) | (byteBuffer.get() << 35);
                if (j6 > 0) {
                    return j6;
                }
                long j7 = (j6 & 4398046511103L) | (byteBuffer.get() << 42);
                if (j7 > 0) {
                    return j7;
                }
                long j8 = (j7 & 35184372088831L) | (byteBuffer.get() << 49);
                if (j8 > 0) {
                    return j8;
                }
                return (j8 & 72057594037927935L) | (byteBuffer.get() << 56);
            }
        }

        public Deserializer(ByteBuffer byteBuffer, boolean z) {
            int i;
            this.buffer = byteBuffer;
            if (z) {
                i = 0;
            } else {
                i = 2;
            }
            byteBuffer.position(i);
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            this.objects = new Vector<>();
        }
    }

    private final void beginJsObject() {
        ensureCapacity(1);
        this.buffer.put((byte) 111);
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void valueNull() {
        ensureCapacity(1);
        this.buffer.put((byte) 48);
    }

    public static final class Companion {
        public final char[] allocCharBuf() {
            char[] cArr;
            synchronized (this) {
                cArr = V8Serializer.CHAR_ARRAY_BUF;
                if (cArr != null) {
                    V8Serializer.CHAR_ARRAY_BUF = null;
                } else {
                    cArr = new char[2048];
                }
            }
            return cArr;
        }

        public final void releaseCharBuf(char[] cArr) {
            V8Serializer.CHAR_ARRAY_BUF = cArr;
        }
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(Object obj) {
        Serializer.DefaultImpls.value(this, obj);
    }

    private final void endJsObject(int i) {
        ensureCapacity(6);
        this.buffer.put((byte) 123);
        putVarint(i);
    }

    public final void putVarint(int i) {
        while (i > 127) {
            this.buffer.put((byte) (i | 128));
            i >>= 7;
        }
        this.buffer.put((byte) i);
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(boolean z) {
        byte b;
        ensureCapacity(1);
        ByteBuffer byteBuffer = this.buffer;
        if (z) {
            b = 84;
        } else {
            b = 70;
        }
        byteBuffer.put(b);
    }

    private final boolean writeOneByte(String str) {
        int length = str.length();
        int iPosition = this.buffer.position();
        ensureCapacity(length + 6);
        ByteBuffer byteBuffer = this.buffer;
        byteBuffer.put((byte) 34);
        byteBuffer.put((byte) length);
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (cCharAt > 255) {
                this.buffer.position(iPosition);
                return false;
            }
            this.buffer.put((byte) cCharAt);
        }
        return true;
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

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(Function1<? super ObjectSerializer, Unit> function1) {
        ensureCapacity(1);
        this.buffer.put((byte) 111);
        V8ObjectSerializer v8ObjectSerializer = new V8ObjectSerializer(this);
        function1.invoke(v8ObjectSerializer);
        int i = v8ObjectSerializer.keys;
        ensureCapacity(6);
        this.buffer.put((byte) 123);
        putVarint(i);
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(int i) {
        ensureCapacity(9);
        this.buffer.put((byte) 73);
        putVarint((i >> 31) ^ (i << 1));
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(double d) {
        ensureCapacity(9);
        this.buffer.put((byte) 78);
        this.buffer.putDouble(d);
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(byte[] bArr) {
        ensureCapacity(bArr.length + 6);
        this.buffer.put((byte) 66);
        putVarint(bArr.length);
        this.buffer.put(bArr);
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(Map<?, ?> map) {
        this.buffer.put((byte) 59);
        int i = 0;
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            value(entry.getKey());
            value(entry.getValue());
            i += 2;
        }
        this.buffer.put((byte) 58);
        putVarint(i);
    }

    @Override // com.bytedance.unisus.unicorn.Serializer
    public void value(Object[] objArr) {
        if (Intrinsics.areEqual(objArr.getClass().getComponentType(), String.class)) {
            int length = objArr.length;
            ensureCapacity(13);
            this.buffer.put((byte) 65);
            putVarint(length);
            for (Object obj : objArr) {
                String str = (String) obj;
                if (str == null) {
                    valueNull();
                } else {
                    value(str);
                }
            }
            ensureCapacity(7);
            ByteBuffer byteBuffer = this.buffer;
            byteBuffer.put((byte) 36);
            byteBuffer.put((byte) 0);
            putVarint(length);
            return;
        }
        int length2 = objArr.length;
        ensureCapacity(13);
        this.buffer.put((byte) 65);
        putVarint(length2);
        for (Object obj2 : objArr) {
            value(obj2);
        }
        ensureCapacity(7);
        ByteBuffer byteBuffer2 = this.buffer;
        byteBuffer2.put((byte) 36);
        byteBuffer2.put((byte) 0);
        putVarint(length2);
    }

    public V8Serializer(ByteBuffer byteBuffer, int i) {
        this.buffer = byteBuffer;
        this.capacity = byteBuffer.capacity();
        this.buffer.clear();
        this.buffer.order(ByteOrder.LITTLE_ENDIAN);
        this.buffer.put((byte) -1);
        this.buffer.put((byte) 13);
        this.buffer.put((byte) i);
    }

    private final /* synthetic */ <T> void array(Object[] objArr, Function1<? super T, Unit> function1) {
        int length = objArr.length;
        ensureCapacity(13);
        this.buffer.put((byte) 65);
        putVarint(length);
        for (Object obj : objArr) {
            Intrinsics.reifiedOperationMarker(1, "T?");
            function1.invoke(obj);
        }
        ensureCapacity(7);
        ByteBuffer byteBuffer = this.buffer;
        byteBuffer.put((byte) 36);
        byteBuffer.put((byte) 0);
        putVarint(length);
    }
}
