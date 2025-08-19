package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audioeffect;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioEffectVolumeConversationOperation extends BaseOperation {
    public final float LIZLLL;

    public AudioEffectVolumeConversationOperation(float f) {
        this.LIZLLL = f;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        AudioParams audioParamsLLILII = LJ().LIZIZ().LLILII(AudioParams.Type.ORIGIN_VOICE_CONVERSION);
        if (audioParamsLLILII != null) {
            audioParamsLLILII.LJIIIZ = this.LIZLLL;
            LJ().LIZIZ().LJLLLL(audioParamsLLILII);
        }
    }
}
