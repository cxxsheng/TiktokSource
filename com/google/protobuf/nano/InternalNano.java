package com.google.protobuf.nano;

import androidx.core.view.MotionEventCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.protobuf.nano.MapFactories;
import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes49.dex */
public final class InternalNano {
    public static final Charset UTF_8 = Charset.forName("UTF-8");
    public static final Charset ISO_8859_1 = Charset.forName("ISO-8859-1");
    public static final Object LAZY_INIT_LOCK = new Object();

    public static boolean equals(Object[] objArr, Object[] objArr2) {
        int length = objArr == null ? 0 : objArr.length;
        int length2 = objArr2 == null ? 0 : objArr2.length;
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i >= length || objArr[i] != null) {
                while (i2 < length2 && objArr2[i2] == null) {
                    i2++;
                }
                boolean z = i >= length;
                boolean z2 = i2 >= length2;
                if (z) {
                    if (z2) {
                        return true;
                    }
                } else {
                    if (z != z2 || !objArr[i].equals(objArr2[i2])) {
                        return false;
                    }
                    i++;
                    i2++;
                }
            } else {
                i++;
            }
        }
    }

    public static byte[] bytesDefaultValue(String str) {
        return str.getBytes(ISO_8859_1);
    }

    public static byte[] copyFromUtf8(String str) {
        return str.getBytes(UTF_8);
    }

    public static int hashCode(int[] iArr) {
        if (iArr != null && iArr.length != 0) {
            return Arrays.hashCode(iArr);
        }
        return 0;
    }

    public static int hashCodeForMap(Object obj) {
        if (obj instanceof byte[]) {
            return Arrays.hashCode((byte[]) obj);
        }
        return obj.hashCode();
    }

    public static String stringDefaultValue(String str) {
        return new String(str.getBytes(ISO_8859_1), UTF_8);
    }

    public static int hashCode(long[] jArr) {
        if (jArr != null && jArr.length != 0) {
            return Arrays.hashCode(jArr);
        }
        return 0;
    }

    public static int hashCode(double[] dArr) {
        if (dArr != null && dArr.length != 0) {
            return Arrays.hashCode(dArr);
        }
        return 0;
    }

    public static int hashCode(float[] fArr) {
        if (fArr != null && fArr.length != 0) {
            return Arrays.hashCode(fArr);
        }
        return 0;
    }

    public static Object primitiveDefaultValue(int i) {
        switch (i) {
            case 1:
                return Double.valueOf(0.0d);
            case 2:
                return Float.valueOf(0.0f);
            case 3:
            case 4:
            case 6:
            case 16:
            case 18:
                return 0L;
            case 5:
            case 7:
            case 13:
            case 14:
            case 15:
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return 0;
            case 8:
                return Boolean.FALSE;
            case 9:
                return "";
            case 10:
            case 11:
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Type: ");
                sb.append(i);
                sb.append(" is not a primitive type.");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            case 12:
                return WireFormatNano.EMPTY_BYTES;
        }
    }

    public static int hashCode(boolean[] zArr) {
        if (zArr != null && zArr.length != 0) {
            return Arrays.hashCode(zArr);
        }
        return 0;
    }

    public static <K, V> int hashCode(Map<K, V> map) {
        int iHashCodeForMap = 0;
        if (map == null) {
            return 0;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            iHashCodeForMap += hashCodeForMap(entry.getValue()) ^ hashCodeForMap(entry.getKey());
        }
        return iHashCodeForMap;
    }

    public static int hashCode(Object[] objArr) {
        int length;
        if (objArr == null) {
            length = 0;
        } else {
            length = objArr.length;
        }
        int iHashCode = 0;
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            if (obj != null) {
                iHashCode = (iHashCode * 31) + obj.hashCode();
            }
        }
        return iHashCode;
    }

    public static int hashCode(byte[][] bArr) {
        int length;
        if (bArr == null) {
            length = 0;
        } else {
            length = bArr.length;
        }
        int iHashCode = 0;
        for (int i = 0; i < length; i++) {
            byte[] bArr2 = bArr[i];
            if (bArr2 != null) {
                iHashCode = (iHashCode * 31) + Arrays.hashCode(bArr2);
            }
        }
        return iHashCode;
    }

    public static void cloneUnknownFieldData(ExtendableMessageNano extendableMessageNano, ExtendableMessageNano extendableMessageNano2) {
        FieldArray fieldArray = extendableMessageNano.unknownFieldData;
        if (fieldArray != null) {
            extendableMessageNano2.unknownFieldData = fieldArray.m688clone();
        }
    }

    public static boolean equals(float[] fArr, float[] fArr2) {
        if (fArr != null && fArr.length != 0) {
            return Arrays.equals(fArr, fArr2);
        }
        if (fArr2 != null && fArr2.length != 0) {
            return false;
        }
        return true;
    }

    public static boolean equals(int[] iArr, int[] iArr2) {
        if (iArr != null && iArr.length != 0) {
            return Arrays.equals(iArr, iArr2);
        }
        if (iArr2 != null && iArr2.length != 0) {
            return false;
        }
        return true;
    }

    public static boolean equalsMapValue(Object obj, Object obj2) {
        if (obj != null && obj2 != null) {
            if ((obj instanceof byte[]) && (obj2 instanceof byte[])) {
                return Arrays.equals((byte[]) obj, (byte[]) obj2);
            }
            return obj.equals(obj2);
        }
        throw new IllegalStateException("keys and values in maps cannot be null");
    }

    public static boolean equals(long[] jArr, long[] jArr2) {
        if (jArr != null && jArr.length != 0) {
            return Arrays.equals(jArr, jArr2);
        }
        if (jArr2 != null && jArr2.length != 0) {
            return false;
        }
        return true;
    }

    public static boolean equals(double[] dArr, double[] dArr2) {
        if (dArr != null && dArr.length != 0) {
            return Arrays.equals(dArr, dArr2);
        }
        if (dArr2 != null && dArr2.length != 0) {
            return false;
        }
        return true;
    }

    public static boolean equals(boolean[] zArr, boolean[] zArr2) {
        if (zArr != null && zArr.length != 0) {
            return Arrays.equals(zArr, zArr2);
        }
        if (zArr2 != null && zArr2.length != 0) {
            return false;
        }
        return true;
    }

    public static <K, V> boolean equals(Map<K, V> map, Map<K, V> map2) {
        if (map == map2) {
            return true;
        }
        if (map == null) {
            if (map2.size() == 0) {
                return true;
            }
            return false;
        }
        if (map2 == null) {
            if (map.size() == 0) {
                return true;
            }
            return false;
        }
        if (map.size() != map2.size()) {
            return false;
        }
        for (Map.Entry<K, V> entry : map.entrySet()) {
            if (!map2.containsKey(entry.getKey()) || !equalsMapValue(entry.getValue(), map2.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public static boolean equals(byte[][] bArr, byte[][] bArr2) {
        int length;
        int length2;
        boolean z;
        boolean z2;
        if (bArr == null) {
            length = 0;
        } else {
            length = bArr.length;
        }
        if (bArr2 == null) {
            length2 = 0;
        } else {
            length2 = bArr2.length;
        }
        int i = 0;
        int i2 = 0;
        while (true) {
            if (i < length && bArr[i] == null) {
                i++;
            } else {
                while (i2 < length2 && bArr2[i2] == null) {
                    i2++;
                }
                if (i >= length) {
                    z = true;
                } else {
                    z = false;
                }
                if (i2 >= length2) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z) {
                    if (z2) {
                        return true;
                    }
                } else {
                    if (z != z2 || !Arrays.equals(bArr[i], bArr2[i2])) {
                        return false;
                    }
                    i++;
                    i2++;
                }
            }
        }
    }

    public static <K, V> int computeMapFieldSize(Map<K, V> map, int i, int i2, int i3) {
        int iComputeTagSize = CodedOutputByteBufferNano.computeTagSize(i);
        int iComputeRawVarint32Size = 0;
        for (Map.Entry<K, V> entry : map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            if (key != null && value != null) {
                int iComputeFieldSize = CodedOutputByteBufferNano.computeFieldSize(1, i2, key) + CodedOutputByteBufferNano.computeFieldSize(2, i3, value);
                iComputeRawVarint32Size += iComputeTagSize + iComputeFieldSize + CodedOutputByteBufferNano.computeRawVarint32Size(iComputeFieldSize);
            } else {
                throw new IllegalStateException("keys and values in maps cannot be null");
            }
        }
        return iComputeRawVarint32Size;
    }

    public static <K, V> void serializeMapField(CodedOutputByteBufferNano codedOutputByteBufferNano, Map<K, V> map, int i, int i2, int i3) throws IOException {
        for (Map.Entry<K, V> entry : map.entrySet()) {
            K key = entry.getKey();
            V value = entry.getValue();
            if (key != null && value != null) {
                int iComputeFieldSize = CodedOutputByteBufferNano.computeFieldSize(1, i2, key) + CodedOutputByteBufferNano.computeFieldSize(2, i3, value);
                codedOutputByteBufferNano.writeTag(i, 2);
                codedOutputByteBufferNano.writeRawVarint32(iComputeFieldSize);
                codedOutputByteBufferNano.writeField(1, i2, key);
                codedOutputByteBufferNano.writeField(2, i3, value);
            } else {
                throw new IllegalStateException("keys and values in maps cannot be null");
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> mergeMapEntry(CodedInputByteBufferNano codedInputByteBufferNano, Map<K, V> map, MapFactories.MapFactory mapFactory, int i, int i2, V v, int i3, int i4) {
        Map<K, V> mapForMap = mapFactory.forMap(map);
        int iPushLimit = codedInputByteBufferNano.pushLimit(codedInputByteBufferNano.readRawVarint32());
        Object objPrimitiveDefaultValue = null;
        while (true) {
            int tag = codedInputByteBufferNano.readTag();
            if (tag == 0) {
                break;
            }
            if (tag == i3) {
                objPrimitiveDefaultValue = codedInputByteBufferNano.readPrimitiveField(i);
            } else if (tag == i4) {
                if (i2 == 11) {
                    codedInputByteBufferNano.readMessage(v);
                } else {
                    v = (V) codedInputByteBufferNano.readPrimitiveField(i2);
                }
            } else if (!codedInputByteBufferNano.skipField(tag)) {
                break;
            }
        }
        codedInputByteBufferNano.checkLastTagWas(0);
        codedInputByteBufferNano.popLimit(iPushLimit);
        if (objPrimitiveDefaultValue == null) {
            objPrimitiveDefaultValue = primitiveDefaultValue(i);
        }
        if (v == 0) {
            v = primitiveDefaultValue(i2);
        }
        mapForMap.put(objPrimitiveDefaultValue, v);
        return mapForMap;
    }
}
