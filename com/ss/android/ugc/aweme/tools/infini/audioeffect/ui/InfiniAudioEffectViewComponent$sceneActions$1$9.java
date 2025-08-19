package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import X.C0S06;
import X.C0SFF;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$9 extends FunctionReferenceImpl implements Function1<Effect, Boolean> {
    public InfiniAudioEffectViewComponent$sceneActions$1$9(Object obj) {
        super(1, obj, InfiniAudioEffectViewComponent.class, "isUseVoiceConversion", "isUseVoiceConversion(Lcom/ss/android/ugc/effectmanager/effect/model/Effect;)Z", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Boolean invoke(Effect p0) {
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniAudioEffectViewComponent infiniAudioEffectViewComponent = (InfiniAudioEffectViewComponent) this.receiver;
        infiniAudioEffectViewComponent.getClass();
        if (C0SFF.LIZ(p0) && !C0S06.LIZIZ((CreationData) infiniAudioEffectViewComponent.h.getValue(infiniAudioEffectViewComponent, InfiniAudioEffectViewComponent.o[3]))) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
