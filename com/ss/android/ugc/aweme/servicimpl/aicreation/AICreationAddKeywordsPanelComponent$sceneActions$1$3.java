package com.ss.android.ugc.aweme.servicimpl.aicreation;

import com.bytedance.als.ui.UIStateComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS20S0010000_9;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes2.dex */
public /* synthetic */ class AICreationAddKeywordsPanelComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<Boolean, Unit> {
    public AICreationAddKeywordsPanelComponent$sceneActions$1$3(Object obj) {
        super(1, obj, AICreationAddKeywordsPanelComponent.class, "enableOrDisableFinishButton", "enableOrDisableFinishButton(Z)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
        invoke(bool.booleanValue());
        return Unit.INSTANCE;
    }

    public final void invoke(boolean z) {
        UIStateComponent uIStateComponent = (UIStateComponent) this.receiver;
        uIStateComponent.getClass();
        uIStateComponent.setState(new ALambdaS20S0010000_9(z, 5));
    }
}
