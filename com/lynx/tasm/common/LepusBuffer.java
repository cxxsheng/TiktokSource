package com.lynx.tasm.common;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import java.io.ByteArrayOutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class LepusBuffer implements MessageCodec {
    public static final LepusBuffer INSTANCE = new LepusBuffer();
    public static final boolean LITTLE_ENDIAN;
    public static final Charset UTF8;

    public void setDebug(boolean z) {
    }

    public static final class ExposedByteArrayOutputStream extends ByteArrayOutputStream {
        public byte[] buffer() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    static {
        boolean z;
        if (ByteOrder.nativeOrder() == ByteOrder.LITTLE_ENDIAN) {
            z = true;
        } else {
            z = false;
        }
        LITTLE_ENDIAN = z;
        UTF8 = Charset.forName("UTF8");
    }

    public static byte[] readBytes(ByteBuffer byteBuffer) {
        byte[] bArr = new byte[readSize(byteBuffer)];
        byteBuffer.get(bArr);
        return bArr;
    }

    public final Object readValue(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            return readValueOfType(byteBuffer.get(), byteBuffer);
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    public static int readSize(ByteBuffer byteBuffer) {
        if (byteBuffer.hasRemaining()) {
            int i = byteBuffer.get() & 255;
            if (i < 254) {
                return i;
            }
            if (i == 254) {
                return byteBuffer.getChar();
            }
            return byteBuffer.getInt();
        }
        throw new IllegalArgumentException("Message corrupted");
    }

    @Override // com.lynx.tasm.common.MessageCodec
    public Object decodeMessage(ByteBuffer byteBuffer) {
        TraceEvent.beginSection("LepusBuffer::DecodeMessage");
        if (byteBuffer == null) {
            TraceEvent.endSection("LepusBuffer::DecodeMessage");
            return null;
        }
        try {
            byteBuffer.order(ByteOrder.nativeOrder());
            Object value = readValue(byteBuffer);
            if (!byteBuffer.hasRemaining()) {
                TraceEvent.endSection("LepusBuffer::DecodeMessage");
                return value;
            }
            throw new IllegalArgumentException("Message corrupted");
        } catch (IllegalArgumentException e) {
            LynxError lynxError = new LynxError(e.toString(), -3);
            if (LynxEnv.inst().getLynxViewClient() != null) {
                LynxEnv.inst().getLynxViewClient().onReceivedError(lynxError);
            }
            TraceEvent.endSection("LepusBuffer::DecodeMessage");
            return null;
        }
    }

    @Override // com.lynx.tasm.common.MessageCodec
    public ByteBuffer encodeMessage(Object obj) {
        TraceEvent.beginSection("LepusBuffer::EncodeMessage");
        if (obj == null) {
            TraceEvent.endSection("LepusBuffer::EncodeMessage");
            return null;
        }
        ExposedByteArrayOutputStream exposedByteArrayOutputStream = new ExposedByteArrayOutputStream();
        try {
            writeValue(exposedByteArrayOutputStream, obj);
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(exposedByteArrayOutputStream.size());
            byteBufferAllocateDirect.put(exposedByteArrayOutputStream.buffer(), 0, exposedByteArrayOutputStream.size());
            TraceEvent.endSection("LepusBuffer::EncodeMessage");
            return byteBufferAllocateDirect;
        } catch (IllegalArgumentException e) {
            LynxError lynxError = new LynxError(e.toString(), -3);
            LynxEnv.inst().getLynxViewClient().onReceivedError(lynxError);
            LLog.e("LepusBuffer", lynxError.toString());
            TraceEvent.endSection("LepusBuffer::EncodeMessage");
            return null;
        }
    }

    public static void writeDouble(ByteArrayOutputStream byteArrayOutputStream, double d) {
        writeLong(byteArrayOutputStream, Double.doubleToLongBits(d));
    }

    public static void writeBytes(ByteArrayOutputStream byteArrayOutputStream, byte[] bArr) {
        writeSize(byteArrayOutputStream, bArr.length);
        byteArrayOutputStream.write(bArr, 0, bArr.length);
    }

    public void writeValue(ByteArrayOutputStream byteArrayOutputStream, Object obj) {
        recursiveWriteValue(byteArrayOutputStream, obj, new LinkedList<>());
    }

    public static void readAlignment(ByteBuffer byteBuffer, int i) {
        int iPosition = byteBuffer.position() % i;
        if (iPosition != 0) {
            byteBuffer.position((byteBuffer.position() + i) - iPosition);
        }
    }

    public static boolean shallowContains(Collection<Object> collection, Object obj) {
        if (obj == null) {
            return false;
        }
        Iterator<Object> it = collection.iterator();
        while (it.hasNext()) {
            if (obj == it.next()) {
                return true;
            }
        }
        return false;
    }

    public static void writeAlignment(ByteArrayOutputStream byteArrayOutputStream, int i) {
        int size = byteArrayOutputStream.size() % i;
        if (size != 0) {
            for (int i2 = 0; i2 < i - size; i2++) {
                byteArrayOutputStream.write(0);
            }
        }
    }

    public static void writeChar(ByteArrayOutputStream byteArrayOutputStream, int i) {
        if (LITTLE_ENDIAN) {
            byteArrayOutputStream.write(i);
            byteArrayOutputStream.write(i >>> 8);
        } else {
            byteArrayOutputStream.write(i >>> 8);
            byteArrayOutputStream.write(i);
        }
    }

    public static void writeSize(ByteArrayOutputStream byteArrayOutputStream, int i) {
        if (i < 254) {
            byteArrayOutputStream.write(i);
        } else if (i <= 65535) {
            byteArrayOutputStream.write(254);
            writeChar(byteArrayOutputStream, i);
        } else {
            byteArrayOutputStream.write(255);
            writeInt(byteArrayOutputStream, i);
        }
    }

    public static void writeInt(ByteArrayOutputStream byteArrayOutputStream, int i) {
        if (LITTLE_ENDIAN) {
            byteArrayOutputStream.write(i);
            byteArrayOutputStream.write(i >>> 8);
            byteArrayOutputStream.write(i >>> 16);
            byteArrayOutputStream.write(i >>> 24);
            return;
        }
        byteArrayOutputStream.write(i >>> 24);
        byteArrayOutputStream.write(i >>> 16);
        byteArrayOutputStream.write(i >>> 8);
        byteArrayOutputStream.write(i);
    }

    public static void writeLong(ByteArrayOutputStream byteArrayOutputStream, long j) {
        if (LITTLE_ENDIAN) {
            byteArrayOutputStream.write((byte) j);
            byteArrayOutputStream.write((byte) (j >>> 8));
            byteArrayOutputStream.write((byte) (j >>> 16));
            byteArrayOutputStream.write((byte) (j >>> 24));
            byteArrayOutputStream.write((byte) (j >>> 32));
            byteArrayOutputStream.write((byte) (j >>> 40));
            byteArrayOutputStream.write((byte) (j >>> 48));
            byteArrayOutputStream.write((byte) (j >>> 56));
            return;
        }
        byteArrayOutputStream.write((byte) (j >>> 56));
        byteArrayOutputStream.write((byte) (j >>> 48));
        byteArrayOutputStream.write((byte) (j >>> 40));
        byteArrayOutputStream.write((byte) (j >>> 32));
        byteArrayOutputStream.write((byte) (j >>> 24));
        byteArrayOutputStream.write((byte) (j >>> 16));
        byteArrayOutputStream.write((byte) (j >>> 8));
        byteArrayOutputStream.write((byte) j);
    }

    public Object readValueOfType(byte b, ByteBuffer byteBuffer) {
        if (b != 100) {
            int i = 0;
            switch (b) {
                case 0:
                    return null;
                case 1:
                    return Boolean.TRUE;
                case 2:
                    return Boolean.FALSE;
                case 3:
                    readAlignment(byteBuffer, 8);
                    return Integer.valueOf(byteBuffer.getInt());
                case 4:
                    readAlignment(byteBuffer, 8);
                    return Long.valueOf(byteBuffer.getLong());
                case 5:
                    readAlignment(byteBuffer, 8);
                    return Double.valueOf(byteBuffer.getDouble());
                case 6:
                    return new String(readBytes(byteBuffer), UTF8);
                case 7:
                    int size = readSize(byteBuffer);
                    ArrayList arrayList = new ArrayList(size);
                    while (i < size) {
                        arrayList.add(readValue(byteBuffer));
                        i++;
                    }
                    return arrayList;
                case 8:
                    int size2 = readSize(byteBuffer);
                    HashMap map = new HashMap();
                    while (i < size2) {
                        map.put(readValue(byteBuffer), readValue(byteBuffer));
                        i++;
                    }
                    return map;
                default:
                    throw new IllegalArgumentException("Message corrupted");
            }
        }
        return null;
    }

    private void recursiveWriteValue(ByteArrayOutputStream byteArrayOutputStream, Object obj, LinkedList<Object> linkedList) {
        int i;
        if (obj != null && !obj.equals(null)) {
            if (obj instanceof Boolean) {
                if (((Boolean) obj).booleanValue()) {
                    i = 1;
                } else {
                    i = 2;
                }
                byteArrayOutputStream.write(i);
                return;
            }
            if (obj instanceof Number) {
                if (!(obj instanceof Integer) && !(obj instanceof Short) && !(obj instanceof Byte)) {
                    if (obj instanceof Long) {
                        byteArrayOutputStream.write(4);
                        writeLong(byteArrayOutputStream, ((Long) obj).longValue());
                        return;
                    }
                    if (!(obj instanceof Float) && !(obj instanceof Double)) {
                        byteArrayOutputStream.write(0);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unsupported Number type: ");
                        sb.append(obj.getClass());
                        sb.append(" value: ");
                        sb.append(obj);
                        LLog.e("LepusBuffer", StringBuilderCache.release(sb));
                        return;
                    }
                    byteArrayOutputStream.write(5);
                    writeAlignment(byteArrayOutputStream, 8);
                    writeDouble(byteArrayOutputStream, ((Number) obj).doubleValue());
                    return;
                }
                byteArrayOutputStream.write(3);
                writeInt(byteArrayOutputStream, ((Number) obj).intValue());
                return;
            }
            if (obj instanceof String) {
                byteArrayOutputStream.write(6);
                writeBytes(byteArrayOutputStream, ((String) obj).getBytes(UTF8));
                return;
            }
            if (obj instanceof List) {
                List list = (List) obj;
                if (!list.isEmpty() && shallowContains(linkedList, obj)) {
                    byteArrayOutputStream.write(0);
                    LLog.DTHROW(new IllegalArgumentException("writeValue has cycle array!"));
                    return;
                }
                linkedList.addLast(obj);
                byteArrayOutputStream.write(7);
                writeSize(byteArrayOutputStream, list.size());
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    recursiveWriteValue(byteArrayOutputStream, it.next(), linkedList);
                }
                linkedList.removeLast();
                return;
            }
            if (obj instanceof Map) {
                Map map = (Map) obj;
                if (!map.isEmpty() && shallowContains(linkedList, obj)) {
                    byteArrayOutputStream.write(0);
                    LLog.DTHROW(new IllegalArgumentException("writeValue has cycle dict!"));
                    return;
                }
                linkedList.addLast(obj);
                byteArrayOutputStream.write(8);
                writeSize(byteArrayOutputStream, map.size());
                for (Map.Entry entry : map.entrySet()) {
                    recursiveWriteValue(byteArrayOutputStream, entry.getKey(), linkedList);
                    recursiveWriteValue(byteArrayOutputStream, entry.getValue(), linkedList);
                }
                linkedList.removeLast();
                return;
            }
            if (obj instanceof JSONObject) {
                JSONObject jSONObject = (JSONObject) obj;
                if (jSONObject.length() > 0 && shallowContains(linkedList, obj)) {
                    byteArrayOutputStream.write(0);
                    LLog.DTHROW(new IllegalArgumentException("writeValue has cycle JSONObject!"));
                    return;
                }
                linkedList.addLast(obj);
                byteArrayOutputStream.write(8);
                writeSize(byteArrayOutputStream, jSONObject.length());
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    recursiveWriteValue(byteArrayOutputStream, next, linkedList);
                    recursiveWriteValue(byteArrayOutputStream, jSONObject.opt(next), linkedList);
                }
                linkedList.removeLast();
                return;
            }
            if (obj instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) obj;
                if (jSONArray.length() > 0 && shallowContains(linkedList, obj)) {
                    byteArrayOutputStream.write(0);
                    LLog.DTHROW(new IllegalArgumentException("writeValue has cycle JSONArray!"));
                    return;
                }
                linkedList.addLast(obj);
                byteArrayOutputStream.write(7);
                writeSize(byteArrayOutputStream, jSONArray.length());
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    recursiveWriteValue(byteArrayOutputStream, jSONArray.opt(i2), linkedList);
                }
                linkedList.removeLast();
                return;
            }
            if (obj instanceof byte[]) {
                byteArrayOutputStream.write(9);
                writeBytes(byteArrayOutputStream, (byte[]) obj);
                return;
            }
            if (obj instanceof TemplateData) {
                TemplateData templateData = (TemplateData) obj;
                templateData.flush();
                byteArrayOutputStream.write(10);
                writeLong(byteArrayOutputStream, templateData.getNativePtr());
                return;
            }
            byteArrayOutputStream.write(0);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Unsupported type: ");
            sb2.append(obj.getClass());
            sb2.append(" value: ");
            sb2.append(obj);
            LLog.e("LepusBuffer", StringBuilderCache.release(sb2));
            return;
        }
        byteArrayOutputStream.write(0);
    }
}
