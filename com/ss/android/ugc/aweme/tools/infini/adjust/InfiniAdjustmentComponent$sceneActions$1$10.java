package com.ss.android.ugc.aweme.tools.infini.adjust;

import X.AbstractC1368080lb1;
import X.C1368090lb2;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniAdjustmentComponent$sceneActions$1$10 extends FunctionReferenceImpl implements Function1<AbstractC1368080lb1, Unit> {
    public InfiniAdjustmentComponent$sceneActions$1$10(Object obj) {
        super(1, obj, InfiniAdjustmentComponent.class, "onComparePressed", "onComparePressed(Lcom/ss/android/ugc/aweme/tools/infini/adjust/CompareTouchEvent;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1368080lb1 abstractC1368080lb1) {
        invoke2(abstractC1368080lb1);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(AbstractC1368080lb1 p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniAdjustmentComponent infiniAdjustmentComponent = (InfiniAdjustmentComponent) this.receiver;
        if (infiniAdjustmentComponent.getState().LJIIL.LIZ.booleanValue()) {
            C1368090lb2 c1368090lb2 = C1368090lb2.LIZ;
            boolean zAreEqual = Intrinsics.areEqual(p0, c1368090lb2);
            infiniAdjustmentComponent.x = zAreEqual;
            if (zAreEqual) {
                infiniAdjustmentComponent.pause();
            }
            if (infiniAdjustmentComponent.x && !Intrinsics.areEqual(infiniAdjustmentComponent.D, c1368090lb2)) {
                CreativeMonitorExperiment.LJII("filter_compare", new ALambdaS901S0100000_17(infiniAdjustmentComponent, 276));
            }
            infiniAdjustmentComponent.D = p0;
            infiniAdjustmentComponent.Z0();
        }
    }
}
