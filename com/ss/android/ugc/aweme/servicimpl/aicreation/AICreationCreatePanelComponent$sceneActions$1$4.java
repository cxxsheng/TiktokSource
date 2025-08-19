package com.ss.android.ugc.aweme.servicimpl.aicreation;

import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationCreatePanelComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function0<Unit> {
    public AICreationCreatePanelComponent$sceneActions$1$4(Object obj) {
        super(0, obj, AICreationCreatePanelComponent.class, "clearSelectedKeywords", "clearSelectedKeywords()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AICreationCreatePanelComponent aICreationCreatePanelComponent = (AICreationCreatePanelComponent) this.receiver;
        aICreationCreatePanelComponent.n.setValue(CollectionsKt__CollectionsKt.emptyList());
        aICreationCreatePanelComponent.setState(AFLambdaS362S0000000_9.get$arr$(213));
    }
}
