package com.ss.android.ugc.aweme.homepage.dialog.monitor;

import X.C855960XbD;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class PopViewMonitorDataManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(426));

    public static void LIZ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Iterator it = ((ConcurrentLinkedDeque) LIZ.getValue()).iterator();
        while (it.hasNext()) {
            C855960XbD c855960XbD = (C855960XbD) it.next();
            if (Intrinsics.areEqual(c855960XbD.LIZ, taskId)) {
                ((ConcurrentLinkedDeque) LIZ.getValue()).remove(c855960XbD);
            }
        }
    }
}
