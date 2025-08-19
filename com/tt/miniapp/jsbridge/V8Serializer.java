package com.tt.miniapp.jsbridge;

import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.TmpBufPool;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.xiaomi.camera.sdk.BuildConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.CharBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Vector;
import java.util.concurrent.atomic.AtomicReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.json.JSONStringer;

/* loaded from: classes4.dex */
public class V8Serializer {
    public static AtomicReference<char[]> CHAR_ARRAY_BUF = new AtomicReference<>();

    public static char[] allocCharBuf() {
        char[] andSet = CHAR_ARRAY_BUF.getAndSet(null);
        if (andSet == null) {
            return new char[2048];
        }
        return andSet;
    }

    public static class Deserializer {
        public final ByteBuffer buffer;
        public final Vector<Object> objects = new Vector<>();
        public static final Object END_OBJECT_TAG = new Object();
        public static final Object END_ARRAY_TAG = new Object();
        public static final Object END_SPARSE_ARRAY_TAG = new Object();

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        public Object readValue() throws JSONException {
            switch (this.buffer.get()) {
                case 0:
                    return readValue();
                case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                    int iNextVarint = nextVarint(this.buffer);
                    byte[] bArrObtainBytes = TmpBufPool.obtainBytes(iNextVarint);
                    this.buffer.get(bArrObtainBytes, 0, iNextVarint);
                    String str = new String(bArrObtainBytes, 0, iNextVarint, StandardCharsets.ISO_8859_1);
                    TmpBufPool.recycleBytes(bArrObtainBytes);
                    return str;
                case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                    skipVarint(this.buffer);
                    skipVarint(this.buffer);
                    return END_ARRAY_TAG;
                case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                case 95:
                    return null;
                case 48:
                    return JSONObject.NULL;
                case 64:
                    skipVarint(this.buffer);
                    skipVarint(this.buffer);
                    return END_SPARSE_ARRAY_TAG;
                case 65:
                    JSONArray jSONArray = new JSONArray();
                    this.objects.add(jSONArray);
                    int iNextVarint2 = nextVarint(this.buffer);
                    for (int i = 0; i < iNextVarint2; i++) {
                        jSONArray.put(readValue());
                    }
                    while (readValue() != END_ARRAY_TAG) {
                    }
                    return jSONArray;
                case 66:
                    int iNextVarint3 = nextVarint(this.buffer);
                    byte[] bArr = new byte[iNextVarint3];
                    this.buffer.get(bArr, 0, iNextVarint3);
                    this.objects.add(bArr);
                    return bArr;
                case 70:
                    return Boolean.FALSE;
                case 73:
                    long jNextVarlong = nextVarlong(this.buffer);
                    return Integer.valueOf((-(((int) jNextVarlong) & 1)) ^ ((int) (jNextVarlong >> 1)));
                case 78:
                    return Double.valueOf(this.buffer.getDouble());
                case 84:
                    return Boolean.TRUE;
                case 85:
                    return Long.valueOf(nextVarlong(this.buffer));
                case 92:
                    this.buffer.get();
                    int iNextVarint32 = nextVarint(this.buffer);
                    byte[] bArr2 = new byte[iNextVarint32];
                    this.buffer.get(bArr2, 0, iNextVarint32);
                    this.objects.add(bArr2);
                    return bArr2;
                case 94:
                    return this.objects.get(nextVarint(this.buffer));
                case 97:
                    JSONArray jSONArray2 = new JSONArray();
                    this.objects.add(jSONArray2);
                    int iNextVarint4 = nextVarint(this.buffer);
                    while (true) {
                        Object value = readValue();
                        if (value == END_SPARSE_ARRAY_TAG) {
                            for (int length = jSONArray2.length(); length < iNextVarint4; length++) {
                                jSONArray2.put((Object) null);
                            }
                            return jSONArray2;
                        }
                        Object value2 = readValue();
                        if (value instanceof Integer) {
                            jSONArray2.put(((Integer) value).intValue(), value2);
                        }
                    }
                case 99:
                    int iNextVarint5 = nextVarint(this.buffer) >> 1;
                    if (iNextVarint5 == 0) {
                        return "";
                    }
                    char[] cArrObtainChars = TmpBufPool.obtainChars(iNextVarint5);
                    this.buffer.asCharBuffer().get(cArrObtainChars, 0, iNextVarint5);
                    ByteBuffer byteBuffer = this.buffer;
                    byteBuffer.position(byteBuffer.position() + (iNextVarint5 << 1));
                    String str2 = new String(cArrObtainChars, 0, iNextVarint5);
                    TmpBufPool.recycleChars(cArrObtainChars);
                    return str2;
                case 110:
                    Double dValueOf = Double.valueOf(this.buffer.getDouble());
                    this.objects.add(dValueOf);
                    return dValueOf;
                case 111:
                    JSONObject jSONObject = new JSONObject();
                    this.objects.add(jSONObject);
                    while (true) {
                        Object value3 = readValue();
                        if (value3 == END_OBJECT_TAG) {
                            return jSONObject;
                        }
                        if (!(value3 instanceof String)) {
                            value3 = String.valueOf(value3);
                        }
                        jSONObject.put((String) value3, readValue());
                    }
                case 115:
                    Object value4 = readValue();
                    this.objects.add(value4);
                    return value4;
                case 120:
                    this.objects.add(Boolean.FALSE);
                    return Boolean.FALSE;
                case BuildConfig.VERSION_CODE /* 121 */:
                    this.objects.add(Boolean.TRUE);
                    return Boolean.TRUE;
                case 123:
                    skipVarint(this.buffer);
                    return END_OBJECT_TAG;
                default:
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unsupported tag type ");
                    ByteBuffer byteBuffer2 = this.buffer;
                    sb.append((char) byteBuffer2.get(byteBuffer2.position() - 1));
                    throw new JSONException(StringBuilderCache.release(sb));
            }
        }

        public static void skipVarint(ByteBuffer byteBuffer) {
            while (byteBuffer.get() < 0) {
            }
        }

        public Deserializer(ByteBuffer byteBuffer) {
            this.buffer = byteBuffer;
        }

        public static int nextVarint(ByteBuffer byteBuffer) {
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

        public static long nextVarlong(ByteBuffer byteBuffer) {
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

    public static class Serializer extends JSONStringer {
        public ByteBuffer buffer;
        public int capacity;
        public final Vector<Object> objectsWritten = new Vector<>();

        @Override // org.json.JSONStringer
        public JSONStringer array() {
            return this;
        }

        @Override // org.json.JSONStringer
        public JSONStringer endArray() {
            return this;
        }

        @Override // org.json.JSONStringer
        public JSONStringer endObject() {
            return this;
        }

        @Override // org.json.JSONStringer
        public JSONStringer object() {
            return this;
        }

        @Override // org.json.JSONStringer
        public JSONStringer key(String str) {
            writeString(str);
            return this;
        }

        private boolean isObjectWritten(Object obj) {
            int iIndexOf = this.objectsWritten.indexOf(obj);
            if (iIndexOf != -1) {
                ensureCapacity(6);
                this.buffer.put((byte) 94);
                putVarint(iIndexOf);
                return true;
            }
            this.objectsWritten.add(obj);
            return false;
        }

        private void putVarint(int i) {
            while (i > 127) {
                this.buffer.put((byte) ((i & NitaOptAB.OPEN_ALL) | 128));
                i >>= 7;
            }
            this.buffer.put((byte) i);
        }

        private void putVarlong(long j) {
            while (j > 127) {
                this.buffer.put((byte) ((127 & j) | 128));
                j >>= 7;
            }
            this.buffer.put((byte) j);
        }

        private void writeDouble(double d) {
            ensureCapacity(9);
            this.buffer.put((byte) 78);
            this.buffer.putDouble(d);
        }

        private void writeInt(int i) {
            ensureCapacity(6);
            this.buffer.put((byte) 73);
            putVarlong(((i >> 31) ^ (i << 1)) & 4294967295L);
        }

        private void ensureCapacity(int i) {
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

        private boolean writeOneByte(String str) {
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

        private void writeString(String str) {
            int i;
            int length = str.length();
            if (length <= 32 && writeOneByte(str)) {
                return;
            }
            int i2 = length << 1;
            ensureCapacity(i2 + 7);
            if (i2 > 268435455) {
                i = 5;
            } else if (i2 > 2097151) {
                i = 4;
            } else if (i2 > 16383) {
                i = 3;
            } else if (i2 > 127) {
                i = 2;
            } else {
                i = 1;
            }
            if (((this.buffer.position() + i + 1) & 1) != 0) {
                this.buffer.put((byte) 0);
            }
            this.buffer.put((byte) 99);
            putVarint(i2);
            CharBuffer charBufferAsCharBuffer = this.buffer.asCharBuffer();
            char[] cArrAllocCharBuf = V8Serializer.allocCharBuf();
            int length2 = 0;
            while (cArrAllocCharBuf.length + length2 < length) {
                str.getChars(length2, cArrAllocCharBuf.length + length2, cArrAllocCharBuf, 0);
                charBufferAsCharBuffer.put(cArrAllocCharBuf, 0, cArrAllocCharBuf.length);
                length2 += cArrAllocCharBuf.length;
            }
            str.getChars(length2, length, cArrAllocCharBuf, 0);
            charBufferAsCharBuffer.put(cArrAllocCharBuf, 0, length - length2);
            V8Serializer.releaseCharBuf(cArrAllocCharBuf);
            ByteBuffer byteBuffer = this.buffer;
            byteBuffer.position(byteBuffer.position() + i2);
        }

        @Override // org.json.JSONStringer
        public JSONStringer value(Object obj) throws JSONException {
            byte b;
            if (obj != null && obj != JSONObject.NULL) {
                Class<?> cls = obj.getClass();
                if (cls == JSONObject.class) {
                    if (isObjectWritten(obj)) {
                        return this;
                    }
                    ensureCapacity(1);
                    this.buffer.put((byte) 111);
                    super.value(obj);
                    ensureCapacity(6);
                    this.buffer.put((byte) 123);
                    putVarint(((JSONObject) obj).length());
                    return this;
                }
                if (cls == JSONArray.class) {
                    if (isObjectWritten(obj)) {
                        return this;
                    }
                    int length = ((JSONArray) obj).length();
                    ensureCapacity(6);
                    this.buffer.put((byte) 65);
                    putVarint(length);
                    super.value(obj);
                    ByteBuffer byteBuffer = this.buffer;
                    byteBuffer.put((byte) 36);
                    byteBuffer.put((byte) 0);
                    putVarint(length);
                    return this;
                }
                if (cls == Boolean.class) {
                    ensureCapacity(1);
                    ByteBuffer byteBuffer2 = this.buffer;
                    if (((Boolean) obj).booleanValue()) {
                        b = 84;
                    } else {
                        b = 70;
                    }
                    byteBuffer2.put(b);
                    return this;
                }
                if (cls == Short.class) {
                    writeInt(((Short) obj).shortValue());
                    return this;
                }
                if (cls == Integer.class) {
                    writeInt(((Integer) obj).intValue());
                    return this;
                }
                if (cls == Float.class) {
                    writeDouble(((Float) obj).floatValue());
                    return this;
                }
                if (cls == Double.class) {
                    writeDouble(((Double) obj).doubleValue());
                    return this;
                }
                if (cls == Long.class) {
                    long jLongValue = ((Long) obj).longValue();
                    if (jLongValue <= 2147483647L && jLongValue >= -2147483648L) {
                        writeInt((int) jLongValue);
                        return this;
                    }
                    writeDouble(r6.longValue());
                    return this;
                }
                if (cls == String.class) {
                    writeString((String) obj);
                    return this;
                }
                if (cls == byte[].class) {
                    if (isObjectWritten(obj)) {
                        return this;
                    }
                    byte[] bArr = (byte[]) obj;
                    ensureCapacity(bArr.length + 6);
                    this.buffer.put((byte) 66);
                    putVarint(bArr.length);
                    this.buffer.put(bArr);
                    return this;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unsupported object type ");
                sb.append(obj.getClass());
                BdpLogger.e("V8Serializer", StringBuilderCache.release(sb));
                writeString(obj.toString());
                return this;
            }
            ensureCapacity(1);
            this.buffer.put((byte) 48);
            return this;
        }

        public Serializer(ByteBuffer byteBuffer, int i) throws JSONException {
            this.capacity = byteBuffer.capacity();
            this.buffer = byteBuffer;
            byteBuffer.clear();
            byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
            byteBuffer.put((byte) -1);
            byteBuffer.put((byte) 13);
            byteBuffer.put((byte) i);
            try {
                super.object();
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.j.v8s1", "<i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void releaseCharBuf(char[] cArr) {
        AtomicReference<char[]> atomicReference = CHAR_ARRAY_BUF;
        while (!atomicReference.compareAndSet(null, cArr) && atomicReference.get() == null) {
        }
    }

    public static Object deserialize(ByteBuffer byteBuffer) throws JSONException {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        byteBuffer.rewind();
        Object value = new Deserializer(byteBuffer).readValue();
        if (byteBuffer.remaining() == 0) {
            return value;
        }
        throw new JSONException("residue on buffer");
    }

    public static Object deserializeParam(ByteBuffer byteBuffer) {
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        byteBuffer.rewind();
        byteBuffer.get();
        byteBuffer.get();
        return new Deserializer(byteBuffer).readValue();
    }

    public static Object[] deserializeParams(ByteBuffer byteBuffer) {
        if (byteBuffer == null) {
            return null;
        }
        byteBuffer.order(ByteOrder.LITTLE_ENDIAN);
        byteBuffer.rewind();
        byteBuffer.get();
        byteBuffer.get();
        Deserializer deserializer = new Deserializer(byteBuffer);
        int i = byteBuffer.get();
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            try {
                objArr[i2] = deserializer.readValue();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.j.v8s", "des2p", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("V8Serializer", e);
            }
        }
        return objArr;
    }

    public static ByteBuffer serialize(ByteBuffer byteBuffer, JSONObject jSONObject) {
        Serializer serializer = new Serializer(byteBuffer, 1);
        serializer.value(jSONObject);
        return serializer.buffer;
    }

    public static ByteBuffer serialize(ByteBuffer byteBuffer, Object... objArr) throws JSONException {
        Serializer serializer = new Serializer(byteBuffer, objArr.length);
        for (Object obj : objArr) {
            serializer.value(obj);
        }
        return serializer.buffer;
    }
}
