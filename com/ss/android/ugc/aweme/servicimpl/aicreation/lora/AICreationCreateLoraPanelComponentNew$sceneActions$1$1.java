package com.ss.android.ugc.aweme.servicimpl.aicreation.lora;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationCreateLoraPanelComponentNew$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AICreationCreateLoraPanelComponentNew$sceneActions$1$1(Object obj) {
        super(0, obj, AICreationCreateLoraPanelComponentNew.class, "clickGoToAlbum", "clickGoToAlbum()V", 0);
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
            aICreationCreateLoraPanelComponentNew.u0();
        } else {
            aICreationCreateLoraPanelComponentNew.z0(new ALambdaS840S0100000_9(aICreationCreateLoraPanelComponentNew, NitaOptAB.OPEN_ALL));
        }
    }
}
