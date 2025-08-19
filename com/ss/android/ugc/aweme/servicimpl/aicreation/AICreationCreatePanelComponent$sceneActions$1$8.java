package com.ss.android.ugc.aweme.servicimpl.aicreation;

import X.C2274291DtI;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationCreatePanelComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function0<Unit> {
    public AICreationCreatePanelComponent$sceneActions$1$8(Object obj) {
        super(0, obj, AICreationCreatePanelComponent.class, "clickBack", "clickBack()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AICreationCreatePanelComponent aICreationCreatePanelComponent = (AICreationCreatePanelComponent) this.receiver;
        if (Intrinsics.areEqual(aICreationCreatePanelComponent.z0().LIZ, "video_edit_page_tray")) {
            C2274291DtI.LJ(aICreationCreatePanelComponent).setResult(102);
            C2274291DtI.LJ(aICreationCreatePanelComponent).finish();
        } else {
            C2274291DtI.LJ(aICreationCreatePanelComponent).finish();
        }
    }
}
