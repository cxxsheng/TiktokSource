package com.tt.miniapp.monitor.performance.until;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* loaded from: classes12.dex */
public final class FpsUtil {
    public static final FpsUtil INSTANCE = new FpsUtil();
    public static final Lazy timeList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(959));

    private final ArrayList<Pair<Integer, IntRange>> getTimeList() {
        return (ArrayList) timeList$delegate.getValue();
    }

    @JvmStatic
    public static final int predictedFps(List<Long> frameIntervalList) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(frameIntervalList, "frameIntervalList");
        Long l = (Long) FpsUtilKt.compactMinOrNull(frameIntervalList);
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        Iterator<Pair<Integer, IntRange>> it = INSTANCE.getTimeList().iterator();
        while (it.hasNext()) {
            Pair<Integer, IntRange> next = it.next();
            int first = next.getSecond().getFirst();
            if (jLongValue <= r0.getLast() && first <= jLongValue) {
                return next.getFirst().intValue();
            }
        }
        return -1;
    }
}
