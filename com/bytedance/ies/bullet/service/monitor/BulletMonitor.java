package com.bytedance.ies.bullet.service.monitor;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletMonitor {
    public static final BulletMonitor INSTANCE = new BulletMonitor();
    public static Function0<? extends AbsBulletMonitorCallback> LIZ = AFLambdaS329S0000000_31.get$arr$(164);

    public final void setMonitor(Function0<? extends AbsBulletMonitorCallback> func) {
        Intrinsics.checkNotNullParameter(func, "func");
        LIZ = func;
    }
}
