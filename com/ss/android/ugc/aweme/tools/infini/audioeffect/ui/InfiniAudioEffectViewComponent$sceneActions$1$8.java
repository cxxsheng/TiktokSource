package com.ss.android.ugc.aweme.tools.infini.audioeffect.ui;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniAudioEffectData;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniAudioEffectViewComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function0<Boolean> {
    public InfiniAudioEffectViewComponent$sceneActions$1$8(Object obj) {
        super(0, obj, InfiniAudioEffectViewComponent.class, "checkHasInitialParam", "checkHasInitialParam()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        String effectPath;
        InfiniAudioEffectData infiniAudioEffectData = ((InfiniAudioEffectViewComponent) this.receiver).t0().d;
        if (infiniAudioEffectData != null) {
            effectPath = infiniAudioEffectData.getEffectPath();
        } else {
            effectPath = null;
        }
        return Boolean.valueOf(!TextUtils.isEmpty(effectPath));
    }
}
