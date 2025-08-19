package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import com.bytedance.als.ui.UISlotComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AIGCUgcFusionToolsImagePreviewUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIGCUgcFusionToolsImagePreviewUIComponent$sceneActions$1$2(Object obj) {
        super(0, obj, AIGCUgcFusionToolsImagePreviewUIComponent.class, "onClosePreview", "onClosePreview()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        UISlotComponent uISlotComponent = (UISlotComponent) this.receiver;
        uISlotComponent.getClass();
        uISlotComponent.setState(AFLambdaS362S0000000_9.get$arr$(218));
        uISlotComponent.hide();
    }
}
