package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import X.C712670Rqg;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes10.dex */
public final class EffectMusicVolumeUpdateOperation extends BaseOperation {
    public final float LIZLLL;
    public final boolean LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Float f;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        LJ().LIZIZ().LJJII(new C712670Rqg(0.0f));
        LJ().LIZ().LJJIJIIJI(0.0f);
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        for (NLETrackSlot nLETrackSlot : SequencesKt___SequencesKt.flatMapIterable(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(arrayListLJJLIIIJL), AFLambdaS373S0000000_17.get$arr$(143)), AFLambdaS373S0000000_17.get$arr$(144))) {
            NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentAudioDynamicCast != null) {
                if (this.LJ && this.LIZLLL != 0.0f) {
                    INLEMusicEditor iNLEMusicEditorLIZIZ = LJ().LIZIZ();
                    String uuid = nLETrackSlot.getUUID();
                    Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
                    AudioParams audioParams = iNLEMusicEditorLIZIZ.get(uuid);
                    if (audioParams != null && (f = audioParams.LJIIJ) != null) {
                        nLESegmentAudioDynamicCast.setVolume(f.floatValue());
                    } else {
                        nLESegmentAudioDynamicCast.setVolume(this.LIZLLL);
                    }
                } else {
                    nLESegmentAudioDynamicCast.setVolume(this.LIZLLL);
                }
            }
        }
    }

    public EffectMusicVolumeUpdateOperation(float f, boolean z) {
        this.LIZLLL = f;
        this.LJ = z;
    }
}
