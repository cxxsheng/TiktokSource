package com.ss.android.ugc.aweme.discover.commodity.kiwifruit.viewmodel;

import X.AbstractC383770EuS;
import X.C0EYH;
import X.InterfaceC383790EuU;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class KiwiBehaviorStateHandlerImpl extends AbstractC383770EuS implements InterfaceC383790EuU {
    public final MutableSharedFlow<C0EYH> LIZIZ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public final MutableStateFlow<Integer> LIZJ = StateFlowKt.MutableStateFlow(0);
    public final MutableStateFlow<Integer> LIZLLL = StateFlowKt.MutableStateFlow(0);

    @Override // X.InterfaceC383790EuU
    public final MutableSharedFlow LJI() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC383790EuU
    public final MutableStateFlow<Integer> getCurrentState() {
        return this.LIZJ;
    }

    @Override // X.AbstractC383770EuS
    public final void LJIIIIZZ() {
        BuildersKt__Builders_commonKt.launch$default(LJIIIZ(), null, null, new KiwiBehaviorStateHandlerImpl$closeKiwiMode$1(this, null), 3, null);
    }

    @Override // X.InterfaceC383790EuU
    public final void LIZLLL(int i) {
        BuildersKt__Builders_commonKt.launch$default(LJIIIZ(), null, null, new KiwiBehaviorStateHandlerImpl$updateBehaviorState$1(this, i, null), 3, null);
    }

    @Override // X.InterfaceC383790EuU
    public final void LJFF(int i) {
        BuildersKt__Builders_commonKt.launch$default(LJIIIZ(), null, null, new KiwiBehaviorStateHandlerImpl$setBehaviorActivityRange$1(this, i, null), 3, null);
    }

    @Override // X.InterfaceC383790EuU
    public final void LJII(int i, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(LJIIIZ(), null, null, new KiwiBehaviorStateHandlerImpl$setBehaviorState$1(this, i, z, null), 3, null);
    }
}
