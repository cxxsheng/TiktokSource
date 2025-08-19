package com.ss.android.ugc.asve.editor.nlepro.operate.audio;

import X.AbstractC712450RqK;
import X.C712550RqU;
import com.bytedance.ies.nle.editor_jni.NLEEditor;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudioLoudnessBalanceFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudioVolumeFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentFilter;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioFilterAddOperation extends AbstractC712450RqK {
    public final String LIZIZ;
    public final C712550RqU LIZJ;

    @Override // X.AbstractC712450RqK
    public final void LIZJ(NLEEditor nleEditor) {
        String uuid;
        NLEFilter nLEFilter;
        float fFloatValue;
        long jLongValue;
        Intrinsics.checkNotNullParameter(nleEditor, "nleEditor");
        NLETrack nLETrackLJJLIIIJJIZ = nleEditor.LJIIIZ().LJJLIIIJJIZ(this.LIZIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.find track ");
        if (nLETrackLJJLIIIJJIZ != null) {
            uuid = nLETrackLJJLIIIJJIZ.getUUID();
        } else {
            uuid = null;
        }
        sb.append(uuid);
        LJFF(StringBuilderCache.release(sb));
        if (nLETrackLJJLIIIJJIZ == null) {
            LJFF(" 1.find track null ");
            return;
        }
        C712550RqU c712550RqU = this.LIZJ;
        ALambdaS490S0200000_17 aLambdaS490S0200000_17 = new ALambdaS490S0200000_17(this, nLETrackLJJLIIIJJIZ, 1);
        String str = c712550RqU.LIZ;
        Intrinsics.checkNotNull(str);
        if (Intrinsics.areEqual(str, NLEEditorJniJNI.NLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER())) {
            LJFF(" 2.add filter AUDIO_LOUDNESS_BALANCE_FILTER ");
            nLEFilter = new NLEFilter();
            NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilter = new NLESegmentAudioLoudnessBalanceFilter();
            nLESegmentAudioLoudnessBalanceFilter.LJIIJ(NLEEditorJniJNI.NLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER());
            Double d = c712550RqU.LJII;
            Intrinsics.checkNotNull(d);
            nLESegmentAudioLoudnessBalanceFilter.LJIIZILJ(d.doubleValue());
            Double d2 = c712550RqU.LJIIIIZZ;
            Intrinsics.checkNotNull(d2);
            nLESegmentAudioLoudnessBalanceFilter.LJIJ(d2.doubleValue());
            Double d3 = c712550RqU.LJIIIZ;
            Intrinsics.checkNotNull(d3);
            nLESegmentAudioLoudnessBalanceFilter.LJIJI(d3.doubleValue());
            nLEFilter.LJJJJI(nLESegmentAudioLoudnessBalanceFilter);
        } else if (Intrinsics.areEqual(str, NLEEditorJniJNI.NLEFilterName_getAUDIO_DSP_FILTER())) {
            LJFF(" 2.add filter AUDIO_DSP_FILTER ");
            nLEFilter = new NLEFilter();
            NLESegmentFilter nLESegmentFilter = new NLESegmentFilter();
            nLESegmentFilter.LJIIJ(NLEEditorJniJNI.NLEFilterName_getAUDIO_DSP_FILTER());
            NLEResourceNode nLEResourceNode = new NLEResourceNode();
            nLEResourceNode.LJIJ(NLEResType.FILTER);
            nLEResourceNode.LJIILJJIL(c712550RqU.LJIIJ);
            nLESegmentFilter.LJIIIZ(nLEResourceNode);
            nLEFilter.LJJJJI(nLESegmentFilter);
        } else if (Intrinsics.areEqual(str, NLEEditorJniJNI.NLEFilterName_getAUDIO_VOLUME_FILTER())) {
            nLEFilter = new NLEFilter();
            NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilter = new NLESegmentAudioVolumeFilter();
            nLESegmentAudioVolumeFilter.LJIIJ(NLEEditorJniJNI.NLEFilterName_getAUDIO_VOLUME_FILTER());
            NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
            nLEResourceNode2.LJIJ(NLEResType.FILTER);
            nLESegmentAudioVolumeFilter.LJIIIZ(nLEResourceNode2);
            Float f = c712550RqU.LJI;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            nLESegmentAudioVolumeFilter.setVolume(fFloatValue);
            nLEFilter.LJJJJI(nLESegmentAudioVolumeFilter);
        } else {
            LJFF(" 2.add filter AUDIO_COMMON_FILTER ");
            nLEFilter = new NLEFilter();
            NLESegmentFilter nLESegmentFilter2 = new NLESegmentFilter();
            nLESegmentFilter2.LJIIJ(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER());
            NLEResourceNode nLEResourceNode3 = new NLEResourceNode();
            nLEResourceNode3.LJIJ(NLEResType.FILTER);
            nLEResourceNode3.LJIILJJIL(c712550RqU.LIZLLL);
            nLESegmentFilter2.LJIIIZ(nLEResourceNode3);
            nLEFilter.LJJJJI(nLESegmentFilter2);
        }
        Long l = c712550RqU.LJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        nLEFilter.LJJIJLIJ(jLongValue * 1000);
        Long l2 = c712550RqU.LJFF;
        long jLongValue2 = -2;
        if (l2 != null && l2.longValue() != -2) {
            Long l3 = c712550RqU.LJFF;
            Intrinsics.checkNotNull(l3);
            jLongValue2 = l3.longValue() * 1000;
        }
        nLEFilter.LJJIII(jLongValue2);
        LJFF(" 3.add filter startTime:" + jLongValue + " endTime:" + jLongValue2 + ' ');
        nLETrackLJJLIIIJJIZ.LJJJI(nLEFilter);
        aLambdaS490S0200000_17.invoke(nLEFilter);
    }

    public AudioFilterAddOperation(String trackUuid, C712550RqU params) {
        Intrinsics.checkNotNullParameter(trackUuid, "trackUuid");
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = trackUuid;
        this.LIZJ = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }
}
