package com.ss.android.ugc.aweme.shortvideo.ui.common.components.actionbar;

import X.C0TMB;
import X.C759010TjE;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes11.dex */
public /* synthetic */ class ActionBarComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public ActionBarComponent$sceneActions$1$3(Object obj) {
        super(0, obj, ActionBarComponent.class, "onCancelEditClick", "onCancelEditClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        ActionBarComponent actionBarComponent = (ActionBarComponent) this.receiver;
        C0TMB c0tmb = (C0TMB) actionBarComponent.e.getValue(actionBarComponent, ActionBarComponent.f12591t[3]);
        if (c0tmb != null) {
            c0tmb.TF(C759010TjE.LIZ);
        }
    }
}
