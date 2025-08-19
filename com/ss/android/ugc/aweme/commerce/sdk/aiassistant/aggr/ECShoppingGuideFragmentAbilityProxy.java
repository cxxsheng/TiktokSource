package com.ss.android.ugc.aweme.commerce.sdk.aiassistant.aggr;

import X.AbstractC20844716ao;
import X.C2326511FvK;
import X.C2326521FvL;
import X.InterfaceC2325711Fu2;
import X.InterfaceC2326571FvQ;
import android.os.Bundle;
import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ECShoppingGuideFragmentAbilityProxy implements InterfaceC2326571FvQ {
    public final ShoppingAIGuideAggrFragmentViewModel a;
    public final boolean b;
    public final AbstractC20844716ao c;
    public final Lazy d;

    @Override // X.InterfaceC2326571FvQ
    public final AbstractC20844716ao V1() {
        return this.c;
    }

    @Override // X.InterfaceC2326571FvQ
    public final Keva f() {
        return (Keva) this.d.getValue();
    }

    @Override // X.InterfaceC2326571FvQ
    public final C2326511FvK f0() {
        return C2326521FvL.LIZ((Keva) this.d.getValue());
    }

    @Override // X.InterfaceC2326571FvQ
    public final Bundle getArguments() {
        InterfaceC2326571FvQ interfaceC2326571FvQ = this.a.b;
        if (interfaceC2326571FvQ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ability");
            interfaceC2326571FvQ = null;
        }
        return interfaceC2326571FvQ.getArguments();
    }

    @Override // X.InterfaceC2326571FvQ
    public final Bundle kc() {
        InterfaceC2326571FvQ interfaceC2326571FvQ = this.a.b;
        if (interfaceC2326571FvQ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ability");
            interfaceC2326571FvQ = null;
        }
        return interfaceC2326571FvQ.kc();
    }

    @Override // X.InterfaceC2326571FvQ
    public final InterfaceC2325711Fu2 c2() {
        String string;
        Bundle arguments = getArguments();
        String string2 = null;
        if (this.b && arguments != null) {
            string = arguments.getString("biz_query_param");
        } else {
            string = null;
        }
        AbstractC20844716ao abstractC20844716ao = this.c;
        if (arguments != null) {
            string2 = arguments.getString("param_extra");
        }
        return abstractC20844716ao.LIZIZ(string2, this.c.LJ, string, this.a.Yk1().getContext());
    }

    public ECShoppingGuideFragmentAbilityProxy(ShoppingAIGuideAggrFragmentViewModel viewModel, boolean z, AbstractC20844716ao agent) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(agent, "agent");
        this.a = viewModel;
        this.b = z;
        this.c = agent;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS873S0100000_42(this, 132));
    }
}
