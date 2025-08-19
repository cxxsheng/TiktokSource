package com.ss.android.ugc.aweme.tools.infini.adjust;

import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class InfiniAdjustmentComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniAdjustmentComponent$sceneActions$1$2(Object obj) {
        super(0, obj, InfiniAdjustmentComponent.class, "onFilterTabClicked", "onFilterTabClicked()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        InfiniAdjustmentComponent infiniAdjustmentComponent = (InfiniAdjustmentComponent) this.receiver;
        if (!infiniAdjustmentComponent.x) {
            infiniAdjustmentComponent.HA(false, InfiniFilterApi.ShowPanelFrom.EDIT_PAGE);
            InfiniFilterApi infiniFilterApiE0 = infiniAdjustmentComponent.E0();
            if (infiniFilterApiE0 != null) {
                infiniFilterApiE0.Sy(true, infiniFilterApiE0.LJJLIIIJLJLI());
            }
        }
    }
}
