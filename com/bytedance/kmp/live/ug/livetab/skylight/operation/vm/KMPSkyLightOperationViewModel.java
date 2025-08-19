package com.bytedance.kmp.live.ug.livetab.skylight.operation.vm;

import X.AbstractC384490Evc;
import X.C384470Eva;
import X.C384540Evh;
import X.C384960EwN;
import Y.AObserverS240S0100000_8;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class KMPSkyLightOperationViewModel extends AbstractC384490Evc implements ICommonOperationViewModel {
    public final MutableStateFlow<C384540Evh> LIZIZ;
    public boolean LIZJ;
    public Function0<Unit> LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public final AObserverS240S0100000_8 LJI;

    @Override // X.AbstractC384500Evd
    public final String LIZ() {
        return "SkyLightOperationViewModel";
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final MutableStateFlow<C384540Evh> t2() {
        return this.LIZIZ;
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final Function0<Unit> u2() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final boolean y2() {
        return this.LIZJ;
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final void z2() {
        ICommonOperationViewModel.DefaultImpls.LIZIZ(this);
    }

    @Override // X.AbstractC384490Evc
    public final void LIZJ() {
        this.LIZ.LJ.removeObserver(this.LJI);
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final void w2(int i) {
        ICommonOperationViewModel.DefaultImpls.LIZJ(this, i);
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final void x2(C384960EwN c384960EwN) {
        ICommonOperationViewModel.DefaultImpls.LIZ(this, c384960EwN);
    }

    @Override // X.AbstractC384490Evc
    public final void LJ(boolean z) {
        if (z) {
            if (this.LJ) {
                this.LJ = false;
            } else {
                ICommonOperationViewModel.DefaultImpls.LIZIZ(this);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KMPSkyLightOperationViewModel(C384470Eva context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZIZ = StateFlowKt.MutableStateFlow(new C384540Evh(0));
        this.LIZJ = true;
        this.LIZLLL = new ALambdaS839S0100000_8(context, 114);
        this.LJ = true;
        this.LJFF = true;
        AObserverS240S0100000_8 aObserverS240S0100000_8 = new AObserverS240S0100000_8(this, 3);
        this.LJI = aObserverS240S0100000_8;
        context.LJ.observeForever(aObserverS240S0100000_8);
    }

    @Override // com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel
    public final void v2(int i, int i2) {
        ICommonOperationViewModel.DefaultImpls.LJFF(this, i, i2);
    }
}
