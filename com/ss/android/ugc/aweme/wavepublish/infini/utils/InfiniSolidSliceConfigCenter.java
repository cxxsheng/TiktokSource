package com.ss.android.ugc.aweme.wavepublish.infini.utils;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.ranges.ClosedRange;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes11.dex */
public final class InfiniSolidSliceConfigCenter {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(838));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(839));

    public static int LIZ(Long l) {
        int iIntValue;
        int i;
        if (l == null || l.longValue() <= 0 || (iIntValue = ((Number) LIZ.getValue()).intValue()) <= 0) {
            return 0;
        }
        int i2 = (iIntValue & 31) * 1024;
        if (l.longValue() <= i2) {
            return 0;
        }
        if (RangesKt___RangesKt.intRangeContains((ClosedRange<Integer>) new IntRange(i2, 102400), l.longValue())) {
            i = iIntValue >> 5;
        } else if (RangesKt___RangesKt.intRangeContains((ClosedRange<Integer>) new IntRange(102400, 204800), l.longValue())) {
            i = iIntValue >> 10;
        } else if (RangesKt___RangesKt.intRangeContains((ClosedRange<Integer>) new IntRange(204800, 512000), l.longValue())) {
            i = iIntValue >> 15;
        } else if (RangesKt___RangesKt.intRangeContains((ClosedRange<Integer>) new IntRange(512000, 1048576), l.longValue())) {
            i = iIntValue >> 20;
        } else {
            i = iIntValue >> 25;
        }
        int i3 = i & 31;
        if (i3 > 0) {
            return i3 * 512;
        }
        return 0;
    }

    public static int LIZIZ(Long l) {
        int iIntValue;
        int i;
        if (l == null || l.longValue() <= 0 || (iIntValue = ((Number) LIZIZ.getValue()).intValue()) <= 0) {
            return 0;
        }
        int i2 = (iIntValue & 31) * 1024;
        if (l.longValue() <= i2) {
            return 0;
        }
        if (RangesKt___RangesKt.intRangeContains((ClosedRange<Integer>) new IntRange(i2, 102400), l.longValue())) {
            i = iIntValue >> 5;
        } else if (RangesKt___RangesKt.intRangeContains((ClosedRange<Integer>) new IntRange(102400, 204800), l.longValue())) {
            i = iIntValue >> 10;
        } else if (RangesKt___RangesKt.intRangeContains((ClosedRange<Integer>) new IntRange(204800, 512000), l.longValue())) {
            i = iIntValue >> 15;
        } else if (RangesKt___RangesKt.intRangeContains((ClosedRange<Integer>) new IntRange(512000, 1048576), l.longValue())) {
            i = iIntValue >> 20;
        } else {
            i = iIntValue >> 25;
        }
        int i3 = i & 31;
        if (i3 <= 0) {
            return 0;
        }
        return i3;
    }
}
