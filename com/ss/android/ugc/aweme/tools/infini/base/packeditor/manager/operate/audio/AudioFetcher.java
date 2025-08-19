package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import com.bytedance.ies.nle.editor_jni.NLEPoint;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceAV;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudio;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseFetcher;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioFetcher extends BaseFetcher<LinkedList<AudioParams>> {
    public static void LIZIZ(AudioParams audioParams, NLESegmentAudio nLESegmentAudio, NLETrackSlot nLETrackSlot) {
        String extra;
        String strLJ;
        NLEResType nLEResTypeLJIIIIZZ;
        String strLJI;
        NLEResourceAV aVFile = nLESegmentAudio.getAVFile();
        String str = "";
        if (aVFile == null || (extra = aVFile.getExtra("BusinessId")) == null) {
            extra = "";
        }
        audioParams.LIZLLL = extra;
        audioParams.LJ = nLETrackSlot.getUUID();
        long j = 1000;
        audioParams.LJFF = nLESegmentAudio.getTimeClipStart() / j;
        audioParams.LJI = nLESegmentAudio.getTimeClipEnd() / j;
        audioParams.LJIIIZ = nLESegmentAudio.getVolume();
        NLEResourceAV aVFile2 = nLESegmentAudio.getAVFile();
        if (aVFile2 != null) {
            strLJ = aVFile2.LJ();
        } else {
            strLJ = null;
        }
        audioParams.LIZJ = strLJ;
        audioParams.LJII = nLETrackSlot.LJIIJJI() / j;
        audioParams.LJIIJJI = nLESegmentAudio.getSpeed();
        long jLIZIZ = -2;
        if (nLETrackSlot.LIZIZ() != -2) {
            jLIZIZ = nLETrackSlot.LIZIZ() / j;
        }
        audioParams.LJIIIIZZ = jLIZIZ;
        if (((Boolean) EnableSoundEffectResourceNpeFix.LIZ.getValue()).booleanValue()) {
            NLEResourceNode resource = nLESegmentAudio.getResource();
            if (resource == null || (nLEResTypeLJIIIIZZ = resource.LJIIIIZZ()) == null) {
                nLEResTypeLJIIIIZZ = NLEResType.AUDIO;
            }
            Intrinsics.checkNotNullParameter(nLEResTypeLJIIIIZZ, "<set-?>");
            audioParams.LJIIZILJ = nLEResTypeLJIIIIZZ;
            NLEResourceNode resource2 = nLESegmentAudio.getResource();
            if (resource2 != null && (strLJI = resource2.LJI()) != null) {
                str = strLJI;
            }
            audioParams.LIZIZ = str;
        }
        if (nLESegmentAudio.getCurveSpeedPoints() != null && nLESegmentAudio.getCurveSpeedPoints().size() > 0) {
            audioParams.LJIILIIL = new ArrayList();
            int size = nLESegmentAudio.getCurveSpeedPoints().size();
            for (int i = 0; i < size; i++) {
                List<NLEPoint> list = audioParams.LJIILIIL;
                Intrinsics.checkNotNull(list);
                NLEPoint nLEPoint = nLESegmentAudio.getCurveSpeedPoints().get(i);
                Intrinsics.checkNotNullExpressionValue(nLEPoint, "get(...)");
                list.add(nLEPoint);
            }
        }
    }
}
