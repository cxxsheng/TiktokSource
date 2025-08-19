package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audioeffect;

import X.C712670Rqg;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioEffectAddConversionOperation extends BaseOperation {
    public final String LIZLLL;

    public final void LJIIIIZZ() {
        float f;
        C712670Rqg c712670RqgLIZIZ = LJ().LIZIZ().LIZIZ();
        if (c712670RqgLIZIZ != null) {
            f = c712670RqgLIZIZ.LIZ;
        } else {
            f = 0.0f;
        }
        LJ().LIZIZ().LJJII(new C712670Rqg(0.0f));
        AudioParams audioParams = new AudioParams(AudioParams.Type.ORIGIN_VOICE_CONVERSION);
        audioParams.LIZJ = this.LIZLLL;
        audioParams.LJFF = 0L;
        audioParams.LJI = LJ().LIZJ().getDuration();
        audioParams.LJII = 0L;
        audioParams.LJIIIIZZ = LJ().LIZJ().getDuration();
        audioParams.LJIIIZ = f;
        LJ().LIZIZ().LLILLJJLI(audioParams, true, false);
    }

    public AudioEffectAddConversionOperation(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZLLL = path;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        AudioParams audioParamsLLILII = LJ().LIZIZ().LLILII(AudioParams.Type.ORIGIN_VOICE_CONVERSION);
        LJ().LIZ().LLZLLLL();
        if (audioParamsLLILII == null) {
            LJIIIIZZ();
        } else {
            LJ().LIZ().LJJIJIL();
            LJIIIIZZ();
        }
    }
}
