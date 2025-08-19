package com.ss.android.ugc.aweme.tools.infini.progressbar;

import X.C1373100lj7;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniPlayControlComponentV2$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniPlayControlComponentV2$sceneActions$1$3(Object obj) {
        super(0, obj, InfiniPlayControlComponentV2.class, "onClickControlBtn", "onClickControlBtn()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniPlayControlComponentV2 infiniPlayControlComponentV2 = (InfiniPlayControlComponentV2) this.receiver;
        infiniPlayControlComponentV2.getClass();
        CreativeMonitorExperiment.LJII("play_control_icon_click", new ALambdaS893S0100000_9(infiniPlayControlComponentV2, 979));
        if (infiniPlayControlComponentV2.getState().LJ) {
            infiniPlayControlComponentV2.u0().mj(C1373100lj7.LIZIZ);
            infiniPlayControlComponentV2.setState(AFLambdaS387S0000000_29.get$arr$(331));
        } else {
            infiniPlayControlComponentV2.resume();
        }
    }
}
