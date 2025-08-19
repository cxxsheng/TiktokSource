package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import X.C711440Roh;
import X.C712840Rqx;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEPoint;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.vesdk.VEUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioUpdateOperation extends BaseOperation {
    public final AudioParams LIZLLL;

    public AudioUpdateOperation(AudioParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        String str = this.LIZLLL.LJ;
        Intrinsics.checkNotNull(str);
        NLETrackSlot nLETrackSlotLIZ = C711440Roh.LIZ(nleModel, str);
        if (nLETrackSlotLIZ != null) {
            LJIIIIZZ(nLETrackSlotLIZ, this.LIZLLL);
        }
    }

    public static void LJIIIIZZ(NLETrackSlot slot, AudioParams params) {
        int iLIZJ;
        long j;
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(params, "params");
        slot.deepCloneWithUUID("adc");
        NLESegmentAudio nLESegmentAudioDynamicCast = NLESegmentAudio.dynamicCast((NLENode) slot.LJJLIIIJILLIZJL());
        if (nLESegmentAudioDynamicCast != null) {
            nLESegmentAudioDynamicCast.setTimeClipStart(params.LJFF * 1000);
            nLESegmentAudioDynamicCast.setTimeClipEnd(params.LJI * 1000);
            nLESegmentAudioDynamicCast.setVolume(params.LJIIIZ);
            nLESegmentAudioDynamicCast.setSpeed(params.LJIIJJI);
            nLESegmentAudioDynamicCast.getAVFile().LJIILJJIL(params.LIZJ);
            nLESegmentAudioDynamicCast.getAVFile().LJIILLIIL(params.LIZIZ);
            NLEResourceNode resource = nLESegmentAudioDynamicCast.getResource();
            String str = params.LIZJ;
            if (str == null) {
                str = "";
            }
            VEUtils.VEAudioFileInfo audioFileInfo = VEUtils.getAudioFileInfo(str);
            if (audioFileInfo != null) {
                j = audioFileInfo.duration;
            } else {
                j = 0;
            }
            resource.LJIIJJI(j * 1000);
            List<NLEPoint> list = params.LJIILIIL;
            if (list != null) {
                nLESegmentAudioDynamicCast.clearCurveSpeedPoint();
                Iterator<NLEPoint> it = list.iterator();
                while (it.hasNext()) {
                    nLESegmentAudioDynamicCast.addCurveSpeedPoint(it.next());
                }
            }
            Integer num = params.LJIILL;
            if (num != null) {
                nLESegmentAudioDynamicCast.setRepeatCount(num.intValue());
            }
        }
        slot.LJJJJIZL();
        List<C712840Rqx> list2 = params.LJIILJJIL;
        if (list2 != null) {
            Iterator it2 = ((ArrayList) list2).iterator();
            while (it2.hasNext()) {
                it2.next().getClass();
                if (!Intrinsics.areEqual((Object) null, NLEEditorJniJNI.NLEFilterName_getAUDIO_VOLUME_FILTER())) {
                    Intrinsics.areEqual((Object) null, NLEEditorJniJNI.NLEFilterName_getAUDIO_FADE_FILTER());
                }
                slot.LJJJI(null);
            }
        }
        slot.LJJIJLIJ(params.LJII * 1000);
        long j2 = params.LJIIIIZZ;
        long j3 = -2;
        if (j2 != -2) {
            j3 = j2 * 1000;
        }
        slot.LJJIII(j3);
        Integer num2 = params.LJIILLIIL;
        if (num2 != null) {
            iLIZJ = num2.intValue();
        } else {
            iLIZJ = slot.LIZJ();
        }
        slot.LJJIIJ(iLIZJ);
    }
}
