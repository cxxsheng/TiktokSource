package com.ss.android.ugc.aweme.tools.infini.aienhance.animation;

import com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class AiEnhanceAnimationComponent$sceneActions$1$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public AiEnhanceAnimationComponent$sceneActions$1$1(Object obj) {
        super(0, obj, AiEnhanceAnimationComponent.class, "onSwipeAnimationEnd", "onSwipeAnimationEnd()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        AiEnhanceAnimationComponent aiEnhanceAnimationComponent = (AiEnhanceAnimationComponent) this.receiver;
        aiEnhanceAnimationComponent.getClass();
        AIEnhancePerfHelper.LIZ("Swipe Animation End", null);
        aiEnhanceAnimationComponent.setState(AFLambdaS387S0000000_29.get$arr$(244));
        aiEnhanceAnimationComponent.h.LJFF(new Object());
    }
}
