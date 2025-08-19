package com.huawei.hms.common.internal.safeparcel;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import android.util.SparseLongArray;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.List;

/* loaded from: classes43.dex */
public class SafeParcelWriter {
    public static int beginObjectHeader(Parcel parcel) {
        return getStartPosition(parcel, 20293);
    }

    public static void finishObjectHeader(Parcel parcel, int i) {
        handleDataOver(parcel, i);
    }

    public static int getStartPosition(Parcel parcel, int i) {
        parcel.writeInt(i | (-65536));
        parcel.writeInt(0);
        return parcel.dataPosition();
    }

    public static void handleDataOver(Parcel parcel, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.setDataPosition(i - 4);
        parcel.writeInt(iDataPosition - i);
        parcel.setDataPosition(iDataPosition);
    }

    public static void writeByte(Parcel parcel, int i, byte b) {
        setHeader(parcel, i, 4);
        parcel.writeInt(b);
    }

    public static void writeChar(Parcel parcel, int i, char c) {
        setHeader(parcel, i, 4);
        parcel.writeInt(c);
    }

    public static void writeFloat(Parcel parcel, int i, float f) {
        setHeader(parcel, i, 4);
        parcel.writeFloat(f);
    }

    public static void writeInt(Parcel parcel, int i, int i2) {
        setHeader(parcel, i, 4);
        parcel.writeInt(i2);
    }

    public static void writeShort(Parcel parcel, int i, short s) {
        setHeader(parcel, i, 4);
        parcel.writeInt(s);
    }

    public static void writeBoolean(Parcel parcel, int i, boolean z) {
        setHeader(parcel, i, 4);
        if (z) {
            parcel.writeInt(1);
        } else {
            parcel.writeInt(0);
        }
    }

    public static void writeDouble(Parcel parcel, int i, double d) {
        setHeader(parcel, i, 8);
        parcel.writeDouble(d);
    }

    public static void writeLong(Parcel parcel, int i, long j) {
        setHeader(parcel, i, 8);
        parcel.writeLong(j);
    }

    public static void setHeader(Parcel parcel, int i, int i2) {
        if (i2 >= 65535) {
            parcel.writeInt(i | (-65536));
            parcel.writeInt(i2);
        } else {
            parcel.writeInt(i | (i2 << 16));
        }
    }

    public static <P extends Parcelable> void setSizeOfData(Parcel parcel, P p, int i) {
        int iDataPosition = parcel.dataPosition();
        parcel.writeInt(1);
        int iDataPosition2 = parcel.dataPosition();
        p.writeToParcel(parcel, i);
        int iDataPosition3 = parcel.dataPosition();
        parcel.setDataPosition(iDataPosition);
        parcel.writeInt(iDataPosition3 - iDataPosition2);
        parcel.setDataPosition(iDataPosition3);
    }

    public static void writeBigInteger(Parcel parcel, int i, BigInteger bigInteger, boolean z) {
        if (bigInteger != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeByteArray(bigInteger.toByteArray());
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeBooleanArray(Parcel parcel, int i, boolean[] zArr, boolean z) {
        if (zArr != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeBooleanArray(zArr);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeBooleanObject(Parcel parcel, int i, Boolean bool, boolean z) {
        if (bool != null) {
            setHeader(parcel, i, 4);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeBundle(Parcel parcel, int i, Bundle bundle, boolean z) {
        if (bundle != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeBundle(bundle);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeByteArray(Parcel parcel, int i, byte[] bArr, boolean z) {
        if (bArr != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeByteArray(bArr);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeByteArrayArray(Parcel parcel, int i, byte[][] bArr, boolean z) {
        if (bArr != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeInt(bArr.length);
            for (byte[] bArr2 : bArr) {
                parcel.writeByteArray(bArr2);
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeCharArray(Parcel parcel, int i, char[] cArr, boolean z) {
        if (cArr != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeCharArray(cArr);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeDoubleArray(Parcel parcel, int i, double[] dArr, boolean z) {
        if (dArr != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeDoubleArray(dArr);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeDoubleObject(Parcel parcel, int i, Double d, boolean z) {
        if (d != null) {
            setHeader(parcel, i, 8);
            parcel.writeDouble(d.doubleValue());
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeFloatArray(Parcel parcel, int i, float[] fArr, boolean z) {
        if (fArr != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeFloatArray(fArr);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeFloatObject(Parcel parcel, int i, Float f, boolean z) {
        if (f != null) {
            setHeader(parcel, i, 4);
            parcel.writeFloat(f.floatValue());
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeIBinder(Parcel parcel, int i, IBinder iBinder, boolean z) {
        if (iBinder != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeStrongBinder(iBinder);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeIBinderArray(Parcel parcel, int i, IBinder[] iBinderArr, boolean z) {
        if (iBinderArr != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeBinderArray(iBinderArr);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeIBinderList(Parcel parcel, int i, List<IBinder> list, boolean z) {
        if (list != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeBinderList(list);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeIntArray(Parcel parcel, int i, int[] iArr, boolean z) {
        if (iArr != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeIntArray(iArr);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeIntegerObject(Parcel parcel, int i, Integer num, boolean z) {
        if (num != null) {
            setHeader(parcel, i, 4);
            parcel.writeInt(num.intValue());
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeList(Parcel parcel, int i, List list, boolean z) {
        if (list != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeList(list);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeLongArray(Parcel parcel, int i, long[] jArr, boolean z) {
        if (jArr != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeLongArray(jArr);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeLongObject(Parcel parcel, int i, Long l, boolean z) {
        if (l != null) {
            setHeader(parcel, i, 8);
            parcel.writeLong(l.longValue());
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeParcel(Parcel parcel, int i, Parcel parcel2, boolean z) {
        if (parcel2 != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.appendFrom(parcel2, 0, parcel2.dataSize());
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeSparseBooleanArray(Parcel parcel, int i, SparseBooleanArray sparseBooleanArray, boolean z) {
        if (sparseBooleanArray != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeSparseBooleanArray(sparseBooleanArray);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeString(Parcel parcel, int i, String str, boolean z) {
        if (str != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeString(str);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeStringArray(Parcel parcel, int i, String[] strArr, boolean z) {
        if (strArr != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeStringArray(strArr);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeStringList(Parcel parcel, int i, List<String> list, boolean z) {
        if (list != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeStringList(list);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static void writeBigDecimal(Parcel parcel, int i, BigDecimal bigDecimal, boolean z) {
        if (bigDecimal != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeByteArray(bigDecimal.unscaledValue().toByteArray());
            parcel.writeInt(bigDecimal.scale());
            handleDataOver(parcel, startPosition);
            return;
        }
        if (!z) {
            return;
        }
        setHeader(parcel, i, 0);
    }

    public static void writeBigDecimalArray(Parcel parcel, int i, BigDecimal[] bigDecimalArr, boolean z) {
        if (bigDecimalArr != null) {
            int startPosition = getStartPosition(parcel, i);
            int length = bigDecimalArr.length;
            parcel.writeInt(length);
            for (int i2 = 0; i2 < length; i2++) {
                parcel.writeByteArray(bigDecimalArr[i2].unscaledValue().toByteArray());
                parcel.writeInt(bigDecimalArr[i2].scale());
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeBigIntegerArray(Parcel parcel, int i, BigInteger[] bigIntegerArr, boolean z) {
        if (bigIntegerArr != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeInt(bigIntegerArr.length);
            for (BigInteger bigInteger : bigIntegerArr) {
                parcel.writeByteArray(bigInteger.toByteArray());
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeBooleanList(Parcel parcel, int i, List<Boolean> list, boolean z) {
        if (list != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(list.get(i2).booleanValue() ? 1 : 0);
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeByteArraySparseArray(Parcel parcel, int i, SparseArray<byte[]> sparseArray, boolean z) {
        if (sparseArray != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                parcel.writeByteArray(sparseArray.valueAt(i2));
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeDoubleList(Parcel parcel, int i, List<Double> list, boolean z) {
        if (list != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeDouble(list.get(i2).doubleValue());
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeDoubleSparseArray(Parcel parcel, int i, SparseArray<Double> sparseArray, boolean z) {
        if (sparseArray != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                parcel.writeDouble(sparseArray.valueAt(i2).doubleValue());
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeFloatList(Parcel parcel, int i, List<Float> list, boolean z) {
        if (list != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeFloat(list.get(i2).floatValue());
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeFloatSparseArray(Parcel parcel, int i, SparseArray<Float> sparseArray, boolean z) {
        if (sparseArray != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                parcel.writeFloat(sparseArray.valueAt(i2).floatValue());
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeIBinderSparseArray(Parcel parcel, int i, SparseArray<IBinder> sparseArray, boolean z) {
        if (sparseArray != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                parcel.writeStrongBinder(sparseArray.valueAt(i2));
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeIntegerList(Parcel parcel, int i, List<Integer> list, boolean z) {
        if (list != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(list.get(i2).intValue());
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeLongList(Parcel parcel, int i, List<Long> list, boolean z) {
        if (list != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeLong(list.get(i2).longValue());
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeParcelArray(Parcel parcel, int i, Parcel[] parcelArr, boolean z) {
        if (parcelArr != null) {
            int startPosition = getStartPosition(parcel, i);
            int length = parcelArr.length;
            parcel.writeInt(length);
            for (int i2 = 0; i2 < length; i2++) {
                Parcel parcel2 = parcelArr[i2];
                if (parcel2 == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(parcel2.dataSize());
                    Parcel parcel3 = parcelArr[i2];
                    parcel.appendFrom(parcel3, 0, parcel3.dataSize());
                }
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeParcelList(Parcel parcel, int i, List<Parcel> list, boolean z) {
        if (list != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                Parcel parcel2 = list.get(i2);
                if (parcel2 == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(parcel2.dataSize());
                    parcel.appendFrom(parcel2, 0, parcel2.dataSize());
                }
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeParcelSparseArray(Parcel parcel, int i, SparseArray<Parcel> sparseArray, boolean z) {
        if (sparseArray != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                Parcel parcelValueAt = sparseArray.valueAt(i2);
                if (parcelValueAt == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(parcelValueAt.dataSize());
                    parcel.appendFrom(parcelValueAt, 0, parcelValueAt.dataSize());
                }
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeSparseIntArray(Parcel parcel, int i, SparseIntArray sparseIntArray, boolean z) {
        if (sparseIntArray != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = sparseIntArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseIntArray.keyAt(i2));
                parcel.writeInt(sparseIntArray.valueAt(i2));
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeSparseLongArray(Parcel parcel, int i, SparseLongArray sparseLongArray, boolean z) {
        if (sparseLongArray != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = sparseLongArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseLongArray.keyAt(i2));
                parcel.writeLong(sparseLongArray.valueAt(i2));
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeStringSparseArray(Parcel parcel, int i, SparseArray<String> sparseArray, boolean z) {
        if (sparseArray != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                parcel.writeString(sparseArray.valueAt(i2));
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static <T extends Parcelable> void writeTypedList(Parcel parcel, int i, List<T> list, boolean z) {
        if (list != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = list.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                T t2 = list.get(i2);
                if (t2 != null) {
                    setSizeOfData(parcel, t2, 0);
                } else {
                    parcel.writeInt(0);
                }
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static <T extends Parcelable> void writeTypedSparseArray(Parcel parcel, int i, SparseArray<T> sparseArray, boolean z) {
        if (sparseArray != null) {
            int startPosition = getStartPosition(parcel, i);
            int size = sparseArray.size();
            parcel.writeInt(size);
            for (int i2 = 0; i2 < size; i2++) {
                parcel.writeInt(sparseArray.keyAt(i2));
                T tValueAt = sparseArray.valueAt(i2);
                if (tValueAt != null) {
                    setSizeOfData(parcel, tValueAt, 0);
                } else {
                    parcel.writeInt(0);
                }
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }

    public static void writeParcelable(Parcel parcel, int i, Parcelable parcelable, int i2, boolean z) {
        if (parcelable != null) {
            int startPosition = getStartPosition(parcel, i);
            parcelable.writeToParcel(parcel, i2);
            handleDataOver(parcel, startPosition);
        } else {
            if (!z) {
                return;
            }
            setHeader(parcel, i, 0);
        }
    }

    public static <P extends Parcelable> void writeTypedArray(Parcel parcel, int i, P[] pArr, int i2, boolean z) {
        if (pArr != null) {
            int startPosition = getStartPosition(parcel, i);
            parcel.writeInt(startPosition);
            for (P p : pArr) {
                if (p != null) {
                    setSizeOfData(parcel, p, i2);
                } else {
                    parcel.writeInt(0);
                }
            }
            handleDataOver(parcel, startPosition);
            return;
        }
        if (z) {
            setHeader(parcel, i, 0);
        }
    }
}
