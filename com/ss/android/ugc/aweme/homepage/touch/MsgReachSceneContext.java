package com.ss.android.ugc.aweme.homepage.touch;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class MsgReachSceneContext {
    public final MsgReachGlobalContext LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;

    public MsgReachSceneContext(MsgReachGlobalContext globalContext, String tabId) {
        Intrinsics.checkNotNullParameter(globalContext, "globalContext");
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        this.LIZ = globalContext;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 406));
    }
}
