package com.ss.android.ugc.aweme.legoImp.task.scalpel;

import X.C1272790j7K;
import X.C1272820j7N;
import X.C1273100j7p;
import X.InterfaceC1273120j7r;
import X.InterfaceC1273900j97;
import com.bytedance.libcore.context.SAppContext;
import com.bytedance.scalpel.slowlaunch.SlowLaunchTracer;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.init.ScalpelAppContext;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.init.ScalpelNetworkContext;
import com.ss.android.ugc.aweme.legoImp.task.scalpel.launch.ScalpelSlowLaunchConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScalpelSLowLaunchInitHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1286));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1287));

    public static void LIZ(ScalpelSlowLaunchConfig config) {
        InterfaceC1273900j97 interfaceC1273900j97;
        Intrinsics.checkNotNullParameter(config, "config");
        boolean zLIZLLL = config.LIZLLL();
        ScalpelInitializer.LIZ();
        SlowLaunchTracer slowLaunchTracer = SlowLaunchTracer.LIZIZ;
        ScalpelAppContext appContext = (ScalpelAppContext) ScalpelInitializer.LIZJ.getValue();
        ScalpelNetworkContext networkContext = (ScalpelNetworkContext) ScalpelInitializer.LIZLLL.getValue();
        InterfaceC1273120j7r interfaceC1273120j7r = (InterfaceC1273120j7r) ScalpelInitializer.LJI.getValue();
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(networkContext, "networkContext");
        if (!SlowLaunchTracer.LIZJ) {
            SAppContext.LIZIZ = appContext;
            C1272790j7K.LIZ = networkContext;
            C1273100j7p.LIZIZ = interfaceC1273120j7r;
            if (!config.LIZLLL() && (interfaceC1273900j97 = C1272820j7N.LIZ) != null) {
                interfaceC1273900j97.LIZIZ();
            }
            slowLaunchTracer.LJFF(config);
        }
        if (!zLIZLLL) {
            slowLaunchTracer.LIZJ("cold_boot_application_attach_duration");
            Object listener = LIZIZ.getValue();
            Intrinsics.checkNotNullParameter(listener, "listener");
            ((List) SlowLaunchTracer.LJ.getValue()).add(listener);
        }
    }
}
