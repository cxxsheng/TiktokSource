package com.ss.android.ugc.aweme.servicimpl.aicreation.lora.custom;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationLoraCustomPanelComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public AICreationLoraCustomPanelComponent$sceneActions$1$2(Object obj) {
        super(0, obj, AICreationLoraCustomPanelComponent.class, "refreshKeywords", "refreshKeywords()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ((AICreationLoraCustomPanelComponent) this.receiver).A0();
    }
}
