package com.bytedance.scalpel.slowlaunch;

import com.bytedance.scalpel.protos.LaunchStepInfo;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class SlowLaunchBusiness {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(252));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(253));

    public final ConcurrentHashMap<String, LaunchStepInfo> LIZ() {
        return (ConcurrentHashMap) this.LIZ.getValue();
    }
}
