package com.ss.android.ugc.aweme.tools.infini.previewactionbar;

import X.C2274291DtI;
import com.bytedance.als.LogicComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniPreviewActionBarComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public InfiniPreviewActionBarComponent$sceneActions$1$1(Object obj) {
        super(0, obj, InfiniPreviewActionBarComponent.class, "onBackClick", "onBackClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        LogicComponent logicComponent = (LogicComponent) this.receiver;
        logicComponent.getClass();
        C2274291DtI.LJ(logicComponent).finish();
    }
}
