package com.bytedance.ies.fluent2.rxjava;

import X.InterfaceC2180401AEx;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class FluentRxNetManager<Item, Response, RequestParam> {
    public final InterfaceC2180401AEx<Item, Response, RequestParam> LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public FluentRxNetManager(InterfaceC2180401AEx<Item, Response, RequestParam> netManager) {
        Intrinsics.checkNotNullParameter(netManager, "netManager");
        this.LIZ = netManager;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 33));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 32));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 30));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 31));
    }
}
