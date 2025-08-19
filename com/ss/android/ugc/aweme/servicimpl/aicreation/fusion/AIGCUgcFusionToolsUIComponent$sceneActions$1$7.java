package com.ss.android.ugc.aweme.servicimpl.aicreation.fusion;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AIGCUgcFusionToolsUIComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function0<Unit> {
    public AIGCUgcFusionToolsUIComponent$sceneActions$1$7(Object obj) {
        super(0, obj, AIGCUgcFusionToolsUIComponent.class, "onQuickSelectorLoadMore", "onQuickSelectorLoadMore()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((AIGCUgcFusionToolsUIComponent) this.receiver).U0("create_role_material_more", true);
    }
}
