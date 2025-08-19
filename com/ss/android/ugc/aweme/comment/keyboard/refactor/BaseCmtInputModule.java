package com.ss.android.ugc.aweme.comment.keyboard.refactor;

import X.C1048990dIM;
import X.C1055690dTA;
import X.InterfaceC1049000dIN;
import X.InterfaceC1058160dX9;
import X.InterfaceC1058400dXX;
import X.InterfaceC1061170dc0;
import X.InterfaceC374110Ees;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public class BaseCmtInputModule<S extends InterfaceC374110Ees, VM extends StateViewModel<S>> extends UIModule<S, VM> {
    public final C1055690dTA e;
    public InterfaceC1061170dc0 f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public InterfaceC1058400dXX j;
    public final Lazy k;
    public final Lazy l;

    @Override // X.InterfaceC1038770d1s
    public void JU(S s) {
        Intrinsics.checkNotNullParameter(s, "s");
    }

    public final InterfaceC1058160dX9 LJJIIJZLJL() {
        return (InterfaceC1058160dX9) this.g.getValue();
    }

    public final InterfaceC1049000dIN LJJIIZI() {
        return (InterfaceC1049000dIN) this.i.getValue();
    }

    public final InterfaceC1058400dXX LJJIIJ() {
        if (this.j == null) {
            C1048990dIM c1048990dIM = InterfaceC1058400dXX.D1;
            C1055690dTA c1055690dTA = this.e;
            c1048990dIM.getClass();
            this.j = C1048990dIM.LIZ(c1055690dTA);
        }
        return this.j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseCmtInputModule(C1055690dTA inputContext, VM viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = inputContext;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 307));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 306));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 308));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 310));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 309));
    }
}
