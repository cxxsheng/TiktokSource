package com.ss.android.ugc.aweme.commercialize.button.newbuttonlabel.controllers;

import X.AbstractC215261196a;
import X.C146D;
import X.C1573440qwF;
import X.C196U;
import X.InterfaceC215275196o;
import X.InterfaceC951730alU;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class VisibleDurationMonitorController extends AbstractC215261196a {
    public final Lazy f;

    @Override // X.AbstractC215261196a
    public final void LJFF() {
        C1573440qwF c1573440qwF = (C1573440qwF) this.f.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZJ();
        }
    }

    @Override // X.AbstractC215261196a
    public final void LJIIIIZZ(InterfaceC951730alU interfaceC951730alU) {
        C1573440qwF c1573440qwF = (C1573440qwF) this.f.getValue();
        if (c1573440qwF != null) {
            c1573440qwF.LIZIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VisibleDurationMonitorController(C146D provider, C196U buttonData, InterfaceC215275196o nativeButtonComponentView) {
        super(provider, buttonData, nativeButtonComponentView);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(provider, 194));
    }
}
