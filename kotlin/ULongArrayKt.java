package kotlin;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ULongArrayKt {
    /* renamed from: ulongArrayOf-QwZRm1k, reason: not valid java name */
    public static final long[] m2111ulongArrayOfQwZRm1k(long... elements) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        return elements;
    }

    public static final long[] ULongArray(int i, Function1<? super Integer, ULong> init) {
        Intrinsics.checkNotNullParameter(init, "init");
        long[] jArr = new long[i];
        for (int i2 = 0; i2 < i; i2++) {
            jArr[i2] = init.invoke(Integer.valueOf(i2)).m2092unboximpl();
        }
        ULongArray.m2095constructorimpl(jArr);
        return jArr;
    }
}
