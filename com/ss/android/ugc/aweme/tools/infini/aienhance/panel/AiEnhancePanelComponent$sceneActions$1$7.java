package com.ss.android.ugc.aweme.tools.infini.aienhance.panel;

import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceMob;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class AiEnhancePanelComponent$sceneActions$1$7 extends FunctionReferenceImpl implements Function0<Unit> {
    public AiEnhancePanelComponent$sceneActions$1$7(Object obj) {
        super(0, obj, AiEnhancePanelComponent.class, "onCompareEnd", "onCompareEnd()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AiEnhancePanelComponent aiEnhancePanelComponent = (AiEnhancePanelComponent) this.receiver;
        aiEnhancePanelComponent.t0().JZ(aiEnhancePanelComponent.n / 100.0f);
        AIEnhanceMob.LIZJ(aiEnhancePanelComponent.getCreationData(), aiEnhancePanelComponent.n);
    }
}
