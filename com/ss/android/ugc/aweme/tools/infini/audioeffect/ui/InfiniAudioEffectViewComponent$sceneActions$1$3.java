package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import com.ss.android.ugc.aweme.tools.infini.audioeffect.effect.InfiniVEApiComponentProxy;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
    public InfiniAudioEffectViewComponent$sceneActions$1$3(Object obj) {
        super(1, obj, InfiniVEApiComponentProxy.class, "checkEffectExist", "checkEffectExist(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Effect effect) {
        return Boolean.valueOf(((InfiniVEApiComponentProxy) this.receiver).LLZZ(effect));
    }
}
