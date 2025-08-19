package kotlin.collections;

import java.util.Collection;
import java.util.Iterator;
import kotlin.UByte;
import kotlin.UByteArray;
import kotlin.UInt;
import kotlin.UIntArray;
import kotlin.ULong;
import kotlin.ULongArray;
import kotlin.UShort;
import kotlin.UShortArray;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class UCollectionsKt___UCollectionsKt {
    public static final int sumOfUInt(Iterable<UInt> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<UInt> it = iterable.iterator();
        int iM2013unboximpl = 0;
        while (it.hasNext()) {
            iM2013unboximpl += it.next().m2013unboximpl();
            UInt.m1961constructorimpl(iM2013unboximpl);
        }
        return iM2013unboximpl;
    }

    public static final int sumOfUByte(Iterable<UByte> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<UByte> it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            int iM1934unboximpl = it.next().m1934unboximpl() & 255;
            UInt.m1961constructorimpl(iM1934unboximpl);
            i += iM1934unboximpl;
            UInt.m1961constructorimpl(i);
        }
        return i;
    }

    public static final long sumOfULong(Iterable<ULong> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<ULong> it = iterable.iterator();
        long jM2092unboximpl = 0;
        while (it.hasNext()) {
            jM2092unboximpl += it.next().m2092unboximpl();
            ULong.m2040constructorimpl(jM2092unboximpl);
        }
        return jM2092unboximpl;
    }

    public static final int sumOfUShort(Iterable<UShort> iterable) {
        Intrinsics.checkNotNullParameter(iterable, "<this>");
        Iterator<UShort> it = iterable.iterator();
        int i = 0;
        while (it.hasNext()) {
            int iM2197unboximpl = it.next().m2197unboximpl() & 65535;
            UInt.m1961constructorimpl(iM2197unboximpl);
            i += iM2197unboximpl;
            UInt.m1961constructorimpl(i);
        }
        return i;
    }

    public static final byte[] toUByteArray(Collection<UByte> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        byte[] bArrM1936constructorimpl = UByteArray.m1936constructorimpl(collection.size());
        Iterator<UByte> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            UByteArray.m1947setVurrAj0(bArrM1936constructorimpl, i, it.next().m1934unboximpl());
            i++;
        }
        return bArrM1936constructorimpl;
    }

    public static final int[] toUIntArray(Collection<UInt> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        int[] iArrM2015constructorimpl = UIntArray.m2015constructorimpl(collection.size());
        Iterator<UInt> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            UIntArray.m2026setVXSXFK8(iArrM2015constructorimpl, i, it.next().m2013unboximpl());
            i++;
        }
        return iArrM2015constructorimpl;
    }

    public static final long[] toULongArray(Collection<ULong> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        long[] jArrM2094constructorimpl = ULongArray.m2094constructorimpl(collection.size());
        Iterator<ULong> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            ULongArray.m2105setk8EXiF4(jArrM2094constructorimpl, i, it.next().m2092unboximpl());
            i++;
        }
        return jArrM2094constructorimpl;
    }

    public static final short[] toUShortArray(Collection<UShort> collection) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        short[] sArrM2199constructorimpl = UShortArray.m2199constructorimpl(collection.size());
        Iterator<UShort> it = collection.iterator();
        int i = 0;
        while (it.hasNext()) {
            UShortArray.m2210set01HTLdE(sArrM2199constructorimpl, i, it.next().m2197unboximpl());
            i++;
        }
        return sArrM2199constructorimpl;
    }
}
