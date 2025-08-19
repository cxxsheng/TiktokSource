package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import com.ss.android.ugc.aweme.servicimpl.aicreation.model.InspirationRecommendRequest;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AIGCUgcFusionToolsUIComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIGCUgcFusionToolsUIComponent$sceneActions$1$3(Object obj) {
        super(0, obj, AIGCUgcFusionToolsUIComponent.class, "onClickDeleteCreateObject", "onClickDeleteCreateObject()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AIGCUgcFusionToolsUIComponent aIGCUgcFusionToolsUIComponent = (AIGCUgcFusionToolsUIComponent) this.receiver;
        aIGCUgcFusionToolsUIComponent.getClass();
        aIGCUgcFusionToolsUIComponent.setState(AFLambdaS362S0000000_9.get$arr$(223));
        aIGCUgcFusionToolsUIComponent.u0().dA(new InspirationRecommendRequest(InspirationRecommendRequest.Part.ALL, null));
    }
}
