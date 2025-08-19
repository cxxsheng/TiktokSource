package com.ss.android.ugc.aweme.servicimpl.aicreation.lora;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationCreateLoraPanelComponentNew$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public AICreationCreateLoraPanelComponentNew$sceneActions$1$2(Object obj) {
        super(0, obj, AICreationCreateLoraPanelComponentNew.class, "clickGoToCamera", "clickGoToCamera()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AICreationCreateLoraPanelComponentNew aICreationCreateLoraPanelComponentNew = (AICreationCreateLoraPanelComponentNew) this.receiver;
        if (aICreationCreateLoraPanelComponentNew.getState().LIZ) {
            aICreationCreateLoraPanelComponentNew.x0();
        } else {
            aICreationCreateLoraPanelComponentNew.z0(new ALambdaS840S0100000_9(aICreationCreateLoraPanelComponentNew, 128));
        }
    }
}
