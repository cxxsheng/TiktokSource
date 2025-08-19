package kotlin.sequences;

import java.util.Iterator;
import kotlin.UByte;
import kotlin.UInt;
import kotlin.ULong;
import kotlin.UShort;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public class USequencesKt___USequencesKt {
    public static final int sumOfUInt(Sequence<UInt> sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Iterator<UInt> it = sequence.iterator();
        int iM2013unboximpl = 0;
        while (it.hasNext()) {
            iM2013unboximpl += it.next().m2013unboximpl();
            UInt.m1961constructorimpl(iM2013unboximpl);
        }
        return iM2013unboximpl;
    }

    public static final int sumOfUByte(Sequence<UByte> sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Iterator<UByte> it = sequence.iterator();
        int i = 0;
        while (it.hasNext()) {
            int iM1934unboximpl = it.next().m1934unboximpl() & 255;
            UInt.m1961constructorimpl(iM1934unboximpl);
            i += iM1934unboximpl;
            UInt.m1961constructorimpl(i);
        }
        return i;
    }

    public static final long sumOfULong(Sequence<ULong> sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Iterator<ULong> it = sequence.iterator();
        long jM2092unboximpl = 0;
        while (it.hasNext()) {
            jM2092unboximpl += it.next().m2092unboximpl();
            ULong.m2040constructorimpl(jM2092unboximpl);
        }
        return jM2092unboximpl;
    }

    public static final int sumOfUShort(Sequence<UShort> sequence) {
        Intrinsics.checkNotNullParameter(sequence, "<this>");
        Iterator<UShort> it = sequence.iterator();
        int i = 0;
        while (it.hasNext()) {
            int iM2197unboximpl = it.next().m2197unboximpl() & 65535;
            UInt.m1961constructorimpl(iM2197unboximpl);
            i += iM2197unboximpl;
            UInt.m1961constructorimpl(i);
        }
        return i;
    }
}
