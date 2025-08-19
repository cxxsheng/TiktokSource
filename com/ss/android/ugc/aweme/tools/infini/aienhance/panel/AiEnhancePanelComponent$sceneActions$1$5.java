package com.ss.android.ugc.aweme.tools.infini.aienhance.panel;

import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhanceMob;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class AiEnhancePanelComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function2<Integer, Integer, Unit> {
    public AiEnhancePanelComponent$sceneActions$1$5(Object obj) {
        super(2, obj, AiEnhancePanelComponent.class, "onAdjustBarFreeze", "onAdjustBarFreeze(II)V", 0);
    }

    public final void invoke(int i, int i2) {
        AiEnhancePanelComponent aiEnhancePanelComponent = (AiEnhancePanelComponent) this.receiver;
        aiEnhancePanelComponent.getClass();
        AIEnhanceMob.LIZ(aiEnhancePanelComponent.getCreationData(), i, i2);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2) {
        invoke(num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }
}
