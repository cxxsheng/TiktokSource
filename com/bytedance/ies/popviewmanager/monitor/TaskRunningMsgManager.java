package com.bytedance.ies.popviewmanager.monitor;

import X.C548990LYg;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TaskRunningMsgManager {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS310S0000000_13.get$arr$(32));
    public final AtomicInteger LIZIZ = new AtomicInteger(0);
    public long LIZJ = -1;

    public final ConcurrentHashMap<String, C548990LYg> LIZIZ() {
        return (ConcurrentHashMap) this.LIZ.getValue();
    }

    public final long LIZJ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        C548990LYg c548990LYg = LIZIZ().get(taskId);
        if (c548990LYg != null) {
            return c548990LYg.LIZ;
        }
        return 0L;
    }

    public final void LIZ(String taskId) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        C548990LYg c548990LYg = LIZIZ().get(taskId);
        if (c548990LYg != null) {
            c548990LYg.LIZIZ = System.currentTimeMillis();
            return;
        }
        ConcurrentHashMap<String, C548990LYg> concurrentHashMapLIZIZ = LIZIZ();
        C548990LYg c548990LYg2 = new C548990LYg();
        c548990LYg2.LIZIZ = System.currentTimeMillis();
        concurrentHashMapLIZIZ.put(taskId, c548990LYg2);
    }
}
