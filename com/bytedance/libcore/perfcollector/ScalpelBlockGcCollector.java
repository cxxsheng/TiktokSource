package com.bytedance.libcore.perfcollector;

import X.C1274580jAD;
import X.C1274860jAf;
import com.bytedance.libcore.perfconfig.ScalpelPerfConfigItem;
import com.bytedance.libcore.perfconfig.ScalpelPerfDataConfig;
import com.bytedance.scalpel.protos.GCRecord;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.LongRange;

/* loaded from: classes21.dex */
public final class ScalpelBlockGcCollector extends C1274580jAD {
    public static final ScalpelBlockGcCollector LIZIZ = new ScalpelBlockGcCollector();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(155));
    public static final CopyOnWriteArrayList<GCRecord> LIZLLL = new CopyOnWriteArrayList<>();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(156));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(157));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(159));

    @Override // X.C1274580jAD, X.InterfaceC1273570j8a
    public final void init() {
        ((C1274860jAf) LJI.getValue()).init();
    }

    @Override // X.C1274580jAD
    public final ScalpelPerfConfigItem LIZIZ(String threadName) {
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        return ((ScalpelPerfDataConfig) LIZJ.getValue()).getMainThreadConfig();
    }

    public static List LJFF(long j, long j2) {
        ArrayList arrayList = new ArrayList();
        Iterator<GCRecord> it = LIZLLL.iterator();
        while (it.hasNext()) {
            GCRecord next = it.next();
            LongRange longRange = new LongRange(j, j2);
            long first = longRange.getFirst();
            long last = longRange.getLast();
            Long l = next.timeInfo.startWallTime;
            Intrinsics.checkNotNullExpressionValue(l, "_blockGcInfo.timeInfo.startWallTime");
            long jLongValue = l.longValue();
            if (first > jLongValue || jLongValue > last) {
                long first2 = longRange.getFirst();
                long last2 = longRange.getLast();
                Long l2 = next.timeInfo.endWallTime;
                Intrinsics.checkNotNullExpressionValue(l2, "_blockGcInfo.timeInfo.endWallTime");
                long jLongValue2 = l2.longValue();
                if (first2 > jLongValue2 || jLongValue2 > last2) {
                }
            }
            arrayList.add(next);
        }
        return arrayList;
    }
}
