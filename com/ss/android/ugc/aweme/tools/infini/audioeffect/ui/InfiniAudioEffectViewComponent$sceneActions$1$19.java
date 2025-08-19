package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$19 extends FunctionReferenceImpl implements Function0<Boolean> {
    public InfiniAudioEffectViewComponent$sceneActions$1$19(Object obj) {
        super(0, obj, InfiniAudioEffectViewComponent.class, "hasVoiceConversion", "hasVoiceConversion()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        InfiniAudioEffectData audioEffectData;
        InfiniAudioEffectViewComponent infiniAudioEffectViewComponent = (InfiniAudioEffectViewComponent) this.receiver;
        while (true) {
            boolean z = false;
            for (InfiniPackData infiniPackData : ((CreationData) infiniAudioEffectViewComponent.h.getValue(infiniAudioEffectViewComponent, InfiniAudioEffectViewComponent.o[3])).getEditorData().getPackData()) {
                if (z || ((audioEffectData = infiniPackData.getAudioEffectData()) != null && audioEffectData.m971isVoiceConversion())) {
                    z = true;
                }
            }
            return Boolean.valueOf(z);
        }
    }
}
