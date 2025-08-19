package com.ss.android.ugc.aweme.tools.infini.beauty;

import X.C1391640mD1;
import X.InterfaceC1391590mCw;
import com.ss.android.ugc.aweme.api.IntensityChangeState;
import com.ss.android.ugc.aweme.property.BeautyArchitectureTransformation;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniBeautyPanelComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function3<C1391640mD1, Integer, IntensityChangeState, Unit> {
    public InfiniBeautyPanelComponent$sceneActions$1$5(Object obj) {
        super(3, obj, InfiniBeautyPanelComponent.class, "changeIntensity", "changeIntensity(Lcom/ss/android/ugc/aweme/data/CXItemBeauty;ILcom/ss/android/ugc/aweme/api/IntensityChangeState;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(C1391640mD1 c1391640mD1, Integer num, IntensityChangeState intensityChangeState) {
        invoke(c1391640mD1, num.intValue(), intensityChangeState);
        return Unit.INSTANCE;
    }

    public final void invoke(C1391640mD1 p0, int i, IntensityChangeState p2) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        Intrinsics.checkNotNullParameter(p2, "p2");
        InfiniBeautyPanelComponent infiniBeautyPanelComponent = (InfiniBeautyPanelComponent) this.receiver;
        infiniBeautyPanelComponent.getClass();
        if (BeautyArchitectureTransformation.LIZ()) {
            infiniBeautyPanelComponent.u0().LIZJ().LIZ(p0.LJI(), i, p2);
            if (p2 == IntensityChangeState.CHANGE_START) {
                infiniBeautyPanelComponent.j = p0.LJ.LJII.LIZIZ;
                return;
            } else {
                if (p2 != IntensityChangeState.CHANGE_FINISH) {
                    return;
                }
                infiniBeautyPanelComponent.bM0().LJIILJJIL(p0.LJ(infiniBeautyPanelComponent.x0()), p0, infiniBeautyPanelComponent.j, i);
                return;
            }
        }
        ((InterfaceC1391590mCw) infiniBeautyPanelComponent.o.getValue()).si(p0.LJI(), i, p2);
    }
}
