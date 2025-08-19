package com.bytedance.gamecp.cloudgame_impl.providerv2.dispatcher;

import X.C127V;
import X.C12C0;
import X.InterfaceC197468127r;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CGRuntimeProviderDispatcher {
    public final C12C0 LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final C127V LIZ() {
        return (C127V) this.LJ.getValue();
    }

    public final InterfaceC197468127r LIZIZ() {
        return (InterfaceC197468127r) this.LIZLLL.getValue();
    }

    public CGRuntimeProviderDispatcher(C12C0 providers) {
        Intrinsics.checkNotNullParameter(providers, "providers");
        this.LIZ = providers;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 340));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 339));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 342));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 341));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS870S0100000_39(this, 338));
    }
}
