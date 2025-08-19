package com.bytedance.android.shopping.orderlist.common.monitor.fps;

import com.bytedance.android.ec.core.monitor.MonitorScenes;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderCommonFpsMonitor {
    public final MonitorScenes LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public OrderCommonFpsMonitor(MonitorScenes monitorScenes) {
        Intrinsics.checkNotNullParameter(monitorScenes, "monitorScenes");
        this.LIZ = monitorScenes;
        this.LIZIZ = "yata";
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(32));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 794));
    }
}
