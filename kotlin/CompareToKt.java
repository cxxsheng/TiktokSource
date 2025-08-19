package kotlin;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class CompareToKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <T> int compareTo(Comparable<? super T> comparable, T t2) {
        Intrinsics.checkNotNullParameter(comparable, "<this>");
        return comparable.compareTo(t2);
    }
}
