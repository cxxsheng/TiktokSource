package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS20S0010000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AIGCUgcFusionToolsUIComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public AIGCUgcFusionToolsUIComponent$sceneActions$1$5(Object obj) {
        super(1, obj, AIGCUgcFusionToolsUIComponent.class, "showQuickSelector", "showQuickSelector(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = (AIGCUgcFusionToolsUIComponent) this.receiver;
        aIGCUgcFusionToolsUIComponent.getClass();
        aIGCUgcFusionToolsUIComponent.setState(new ALambdaS20S0010000_9(z, 7));
        aIGCUgcFusionToolsUIComponent.W0("click_close");
    }
}
