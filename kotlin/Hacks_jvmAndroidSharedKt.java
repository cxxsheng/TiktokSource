package kotlin;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Hacks_jvmAndroidSharedKt {
    public static final long dec(long j) {
        return j - 1;
    }

    public static final double div(long j, double d) {
        return j / d;
    }

    public static final float div(long j, float f) {
        return j / f;
    }

    public static final long inc(long j) {
        return j + 1;
    }

    public static final double minus(long j, double d) {
        return j - d;
    }

    public static final float minus(long j, float f) {
        return j - f;
    }

    public static final long minus(long j, byte b) {
        return j - b;
    }

    public static final long minus(long j, int i) {
        return j - i;
    }

    public static final long minus(long j, long j2) {
        return j - j2;
    }

    public static final long minus(long j, short s) {
        return j - s;
    }

    public static final double plus(long j, double d) {
        return j + d;
    }

    public static final float plus(long j, float f) {
        return j + f;
    }

    public static final long plus(long j, byte b) {
        return j + b;
    }

    public static final long plus(long j, int i) {
        return j + i;
    }

    public static final long plus(long j, long j2) {
        return j + j2;
    }

    public static final long plus(long j, short s) {
        return j + s;
    }

    public static final double rem(long j, double d) {
        return j % d;
    }

    public static final float rem(long j, float f) {
        return j % f;
    }

    public static final double times(long j, double d) {
        return j * d;
    }

    public static final float times(long j, float f) {
        return j * f;
    }

    public static final long times(long j, byte b) {
        return j * b;
    }

    public static final long times(long j, int i) {
        return j * i;
    }

    public static final long times(long j, long j2) {
        return j * j2;
    }

    public static final long times(long j, short s) {
        return j * s;
    }

    public static final int compareTo(long j, long j2) {
        return Intrinsics.compare(j, j2);
    }

    public static final int compareTo(long j, short s) {
        return Intrinsics.compare(j, s);
    }

    public static final long div(long j, int i) {
        return j / i;
    }

    public static final <T> T get(List<? extends T> list, int i) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return list.get(i);
    }

    public static final long rem(long j, short s) {
        return j % s;
    }

    public static final int compareTo(long j, byte b) {
        return Intrinsics.compare(j, b);
    }

    public static final long div(long j, short s) {
        return j / s;
    }

    public static final long rem(long j, int i) {
        return j % i;
    }

    public static final int compareTo(long j, int i) {
        return Intrinsics.compare(j, i);
    }

    public static final long div(long j, byte b) {
        return j / b;
    }

    public static final long rem(long j, byte b) {
        return j % b;
    }

    public static final int compareTo(long j, double d) {
        return Double.compare(j, d);
    }

    public static final long div(long j, long j2) {
        return j / j2;
    }

    public static final long rem(long j, long j2) {
        return j % j2;
    }

    public static final int compareTo(long j, float f) {
        return Float.compare(j, f);
    }

    public static final <T> T set(List<T> list, int i, T t2) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        return list.set(i, t2);
    }

    public static final <K, V> void set(Map<K, V> map, K k, V v) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        map.put(k, v);
    }
}
