package com.bytedance.locallife.dito.core;

import X.InterfaceC1911430zjO;
import com.bytedance.locallife.dito.core.viewmodel.DitoDataCenter;
import com.bytedance.locallife.dito.core.viewmodel.DitoViewModel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public abstract class AbsDitoPlugin implements InterfaceC1911430zjO {
    public DitoViewModel a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS868S0100000_37(this, 164));
    public DitoFragment c;

    public final DitoDataCenter LJ() {
        return (DitoDataCenter) this.b.getValue();
    }

    public final DitoViewModel LJI() {
        DitoViewModel ditoViewModel = this.a;
        if (ditoViewModel != null) {
            return ditoViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public void LJII() {
        LJI().l.LIZIZ(new ArrayList());
    }

    @Override // X.InterfaceC1911430zjO
    public String getName() {
        String name = getClass().getName();
        Intrinsics.checkNotNullExpressionValue(name, "this::class.java.name");
        return name;
    }

    public final DitoFragment LJFF() {
        DitoFragment ditoFragment = this.c;
        if (ditoFragment != null) {
            return ditoFragment;
        }
        if (this.a != null) {
            this.c = LJI().a;
        }
        return this.c;
    }

    @Override // X.InterfaceC1911430zjO
    public void LIZJ(DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(ditoViewModel, "ditoViewModel");
        this.a = ditoViewModel;
        DitoViewModel viewModel = LJI();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = viewModel;
        LJII();
    }
}
