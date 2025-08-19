package com.ss.android.ugc.aweme.tools.infini.aienhance.panel;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class AiEnhancePanelComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public AiEnhancePanelComponent$sceneActions$1$4(Object obj) {
        super(1, obj, AiEnhancePanelComponent.class, "onAdjustBarChange", "onAdjustBarChange(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        AiEnhancePanelComponent aiEnhancePanelComponent = (AiEnhancePanelComponent) this.receiver;
        aiEnhancePanelComponent.n = i;
        aiEnhancePanelComponent.t0().JZ(i / 100.0f);
    }
}
