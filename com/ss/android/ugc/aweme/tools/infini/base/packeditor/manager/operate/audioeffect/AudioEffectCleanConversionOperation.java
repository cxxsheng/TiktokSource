package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audioeffect;

import X.C712670Rqg;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioEffectCleanConversionOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        INLEMusicEditor iNLEMusicEditorLIZIZ = LJ().LIZIZ();
        AudioParams.Type type = AudioParams.Type.ORIGIN_VOICE_CONVERSION;
        AudioParams audioParamsLLILII = iNLEMusicEditorLIZIZ.LLILII(type);
        if (audioParamsLLILII != null) {
            LJ().LIZIZ().LJJJJJL(type, false);
            LJ().LIZIZ().LJJII(new C712670Rqg(audioParamsLLILII.LJIIIZ));
        }
    }
}
