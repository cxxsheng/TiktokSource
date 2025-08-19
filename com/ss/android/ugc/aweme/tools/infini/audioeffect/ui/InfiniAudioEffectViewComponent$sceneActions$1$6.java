package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVEApiComponentProxy;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function1<Effect, Unit> {
    public InfiniAudioEffectViewComponent$sceneActions$1$6(Object obj) {
        super(1, obj, InfiniVEApiComponentProxy.class, "changeEffect", "changeEffect(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Effect effect) {
        invoke2(effect);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Effect effect) {
        ((InfiniVEApiComponentProxy) this.receiver).Kb(effect);
    }
}
