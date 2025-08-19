package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function0<String> {
    public InfiniAudioEffectViewComponent$sceneActions$1$11(Object obj) {
        super(0, obj, InfiniAudioEffectViewComponent.class, "getCurrentEffectId", "getCurrentEffectId()Ljava/lang/String;", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public final String invoke() {
        InfiniAudioEffectData infiniAudioEffectData = ((InfiniAudioEffectViewComponent) this.receiver).t0().d;
        if (infiniAudioEffectData != null) {
            return infiniAudioEffectData.getUploadId();
        }
        return null;
    }
}
