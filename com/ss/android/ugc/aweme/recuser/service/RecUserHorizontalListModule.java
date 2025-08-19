package com.ss.android.ugc.aweme.recuser.service;

import X.C105F;
import X.C105I;
import X.C987803mr;
import X.InterfaceC192314105l;
import X.InterfaceC19329010cv;
import android.view.View;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecUserHorizontalListModule implements C105F {
    public final C105I LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    @Override // X.C105F
    public final void LIZ() {
        ((InterfaceC192314105l) this.LIZJ.getValue()).LIZ();
    }

    @Override // X.C105F
    public final View view() {
        return ((InterfaceC192314105l) this.LIZJ.getValue()).getView();
    }

    @Override // X.C105F
    public final void LIZIZ(C987803mr c987803mr) {
        ((InterfaceC19329010cv) this.LIZIZ.getValue()).LJIIIIZZ(c987803mr, false, false);
    }

    public RecUserHorizontalListModule(C105I param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZ = param;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 693));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 692));
    }
}
