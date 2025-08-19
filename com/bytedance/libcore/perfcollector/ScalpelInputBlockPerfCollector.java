package com.bytedance.libcore.perfcollector;

import X.C1274580jAD;
import X.C1274860jAf;
import X.InterfaceC1273880j95;
import com.bytedance.libcore.datastore.PerfInfoType;
import com.bytedance.libcore.perfconfig.ScalpelPerfConfigItem;
import com.bytedance.libcore.perfconfig.ScalpelPerfDataConfig;
import com.squareup.wire.Message;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS63S0200100_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ScalpelInputBlockPerfCollector extends C1274580jAD implements InterfaceC1273880j95 {
    public static final ScalpelInputBlockPerfCollector LIZIZ = new ScalpelInputBlockPerfCollector();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(170));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(166));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(169));
    public static final C1274860jAf LJFF = new C1274860jAf(AFLambdaS325S0000000_27.get$arr$(167));

    @Override // X.C1274580jAD, X.InterfaceC1273570j8a
    public final void init() {
        ((C1274860jAf) LJ.getValue()).init();
    }

    @Override // X.C1274580jAD
    public final ScalpelPerfConfigItem LIZIZ(String threadName) {
        Intrinsics.checkNotNullParameter(threadName, "threadName");
        return ((ScalpelPerfDataConfig) LIZJ.getValue()).getMainThreadConfig();
    }

    @Override // X.InterfaceC1273880j95
    public final void LIZ(long j, PerfInfoType dataType, Message<?, ?> message) {
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        Intrinsics.checkNotNullParameter(message, "message");
        LIZJ(new ALambdaS63S0200100_27(j, (long) dataType, (PerfInfoType) message, (Message<?, ?>) 1));
    }
}
