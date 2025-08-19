package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audioeffect;

import X.InterfaceC732090Sgu;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioEffectUpdateConversationOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        INLEMusicEditor iNLEMusicEditorLIZIZ = LJ().LIZIZ();
        AudioParams.Type type = AudioParams.Type.ORIGIN_VOICE_CONVERSION;
        AudioParams audioParamsLLILII = iNLEMusicEditorLIZIZ.LLILII(type);
        if (audioParamsLLILII != null) {
            LJ().LIZIZ().LJJJJJL(type, false);
            audioParamsLLILII.LJFF = ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.first((List) LJ().LIZJ().LLJ())).LJJIJ().getResourceStartTime();
            audioParamsLLILII.LJI = ((InterfaceC732090Sgu) CollectionsKt___CollectionsKt.last((List) LJ().LIZJ().LLJ())).LJJIJ().getResourceEndTime();
            audioParamsLLILII.LJII = 0L;
            audioParamsLLILII.LJIIIIZZ = -2L;
            LJ().LIZIZ().LLILLJJLI(audioParamsLLILII, true, false);
        }
    }
}
