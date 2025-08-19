package com.bytedance.ies.ugc.aweme.dito.core;

import X.InterfaceC1911420zjN;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class AbsDitoPlugin implements InterfaceC1911420zjN {
    public DitoViewModel a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 81));
    public DitoFragment c;

    public List<AbsDitoPlugin> LIZLLL() {
        return new ArrayList();
    }

    public final DitoDataCenter LIZ() {
        return (DitoDataCenter) this.b.getValue();
    }

    public final DitoViewModel LJ() {
        DitoViewModel ditoViewModel = this.a;
        if (ditoViewModel != null) {
            return ditoViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public void LJFF() {
        LJ().f7658m.LIZIZ(LIZLLL());
    }

    @Override // X.InterfaceC1911420zjN
    public String getName() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        return name;
    }

    public final DitoFragment LIZIZ() {
        DitoFragment ditoFragment = this.c;
        if (ditoFragment != null) {
            return ditoFragment;
        }
        if (this.a != null) {
            this.c = LJ().a;
        }
        return this.c;
    }

    @Override // X.InterfaceC1911420zjN
    public void LIZJ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        this.a = ditoViewModel;
        DitoViewModel viewModel = LJ();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        LJFF();
    }
}
