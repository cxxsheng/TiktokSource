package com.ss.android.ugc.aweme.tools.infini.text;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelBottomAreaComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public InfiniEditTextPanelBottomAreaComponent$sceneActions$1$8(Object obj) {
        super(1, obj, InfiniEditTextPanelBottomAreaComponent.class, "showOrHideTextTemplateInput", "showOrHideTextTemplateInput(Z)V", 0);
    }

    public final void invoke(boolean z) {
        ((InfiniEditTextPanelBottomAreaComponent) this.receiver).N0().ZY0(z);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }
}
