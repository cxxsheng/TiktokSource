package kotlin;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class HacksKt {
    public static final long getUl(double d) {
        return (long) d;
    }

    public static final long getUl(float f) {
        return (long) f;
    }

    public static final long getUl(int i) {
        return i;
    }

    public static final long getUl(long j) {
        return j;
    }

    public static /* synthetic */ void getUl$annotations(double d) {
    }

    public static /* synthetic */ void getUl$annotations(float f) {
    }

    public static /* synthetic */ void getUl$annotations(int i) {
    }

    public static /* synthetic */ void getUl$annotations(long j) {
    }

    public static /* synthetic */ void getUl$annotations(Number number) {
    }

    public static final <K, V> K component1(Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.checkNotNullParameter(entry, "<this>");
        return entry.getKey();
    }

    public static final <K, V> V component2(Map.Entry<? extends K, ? extends V> entry) {
        Intrinsics.checkNotNullParameter(entry, "<this>");
        return entry.getValue();
    }

    public static final long getUl(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return number.longValue();
    }
}
