package com.bytedance.libcore.perfcollector;

import X.C1274580jAD;
import X.C1274860jAf;
import com.bytedance.libcore.perfconfig.ScalpelPerfConfigItem;
import com.bytedance.libcore.perfconfig.ScalpelPerfDataConfig;
import com.bytedance.scalpel.protos.LockInfo;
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
public final class ScalpelLockPerfCollector extends C1274580jAD {
    public static final ScalpelLockPerfCollector LIZIZ = new ScalpelLockPerfCollector();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(179));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(181));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(176));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(178));
    public static C1274860jAf LJI = new C1274860jAf(AFLambdaS325S0000000_27.get$arr$(180));

    @Override // X.C1274580jAD, X.InterfaceC1273570j8a
    public final void init() {
        ((C1274860jAf) LJFF.getValue()).init();
    }

    @Override // X.C1274580jAD
    public final ScalpelPerfConfigItem LIZIZ(String threadName) {
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        if (Intrinsics.areEqual(threadName, "main")) {
            return ((ScalpelPerfDataConfig) LIZLLL.getValue()).getMainThreadConfig();
        }
        return ((ScalpelPerfDataConfig) LIZLLL.getValue()).getSubThreadConfig();
    }

    public static List LJFF(long j, long j2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((CopyOnWriteArrayList) LIZJ.getValue()).iterator();
        while (it.hasNext()) {
            LockInfo lockInfo = (LockInfo) it.next();
            LongRange longRange = new LongRange(j, j2);
            long first = longRange.getFirst();
            long last = longRange.getLast();
            Long l = lockInfo.timeInfo.startWallTime;
            Intrinsics.checkNotNullExpressionValue(l, "_lockInfo.timeInfo.startWallTime");
            long jLongValue = l.longValue();
            if (first > jLongValue || jLongValue > last) {
                long first2 = longRange.getFirst();
                long last2 = longRange.getLast();
                Long l2 = lockInfo.timeInfo.endWallTime;
                Intrinsics.checkNotNullExpressionValue(l2, "_lockInfo.timeInfo.endWallTime");
                long jLongValue2 = l2.longValue();
                if (first2 > jLongValue2 || jLongValue2 > last2) {
                }
            }
            arrayList.add(lockInfo);
        }
        return arrayList;
    }
}
