package com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel;

import X.AbstractC383730EuO;
import X.C0EYI;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class KiwiBehaviorStateHandlerImpl extends AbstractC383730EuO {
    public final MutableSharedFlow<C0EYI> LIZIZ = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7, null);
    public final MutableStateFlow<Integer> LIZJ = StateFlowKt.MutableStateFlow(0);
    public final MutableStateFlow<Integer> LIZLLL = StateFlowKt.MutableStateFlow(0);

    @Override // X.AbstractC383730EuO
    public final void LIZ() {
        BuildersKt__Builders_commonKt.launch$default(LIZJ(), null, null, new KiwiBehaviorStateHandlerImpl$closeKiwiMode$1(this, null), 3, null);
    }

    public final void LJ(int i) {
        BuildersKt__Builders_commonKt.launch$default(LIZJ(), null, null, new KiwiBehaviorStateHandlerImpl$setBehaviorActivityRange$1(this, i, null), 3, null);
    }

    public final void LJI(int i) {
        BuildersKt__Builders_commonKt.launch$default(LIZJ(), null, null, new KiwiBehaviorStateHandlerImpl$updateBehaviorState$1(this, i, null), 3, null);
    }

    public final void LJFF(int i, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(LIZJ(), null, null, new KiwiBehaviorStateHandlerImpl$setBehaviorState$1(this, i, z, null), 3, null);
    }
}
