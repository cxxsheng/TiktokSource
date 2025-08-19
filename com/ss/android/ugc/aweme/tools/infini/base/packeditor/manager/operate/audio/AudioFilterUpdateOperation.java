package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import X.C712610Rqa;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudioLoudnessBalanceFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentAudioVolumeFilter;
import com.bytedance.ies.nle.editor_jni.NLESegmentFilter;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioFilterUpdateOperation extends BaseOperation {
    public final C712610Rqa LIZLLL;

    public AudioFilterUpdateOperation(C712610Rqa params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLEFilter nLEFilter;
        long jLongValue;
        float fFloatValue;
        ArrayList<NLEFilter> arrayListLJJLI;
        NLEFilter next;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJLIIIJJIZ = nleModel.LJJLIIIJJIZ(this.LIZLLL.LIZIZ);
        String uuid = null;
        if (nLETrackLJJLIIIJJIZ != null && (arrayListLJJLI = nLETrackLJJLIIIJJIZ.LJJLI()) != null) {
            Iterator<NLEFilter> it = arrayListLJJLI.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getUUID(), this.LIZLLL.LIZJ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            nLEFilter = next;
        } else {
            nLEFilter = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 1.find theFilter ");
        if (nLEFilter != null) {
            uuid = nLEFilter.getUUID();
        }
        sb.append(uuid);
        LJFF(StringBuilderCache.release(sb));
        if (nLEFilter == null) {
            LJFF(" 1.find theFilter null ");
            return;
        }
        String str = this.LIZLLL.LIZ;
        Intrinsics.checkNotNull(str);
        if (Intrinsics.areEqual(str, NLEEditorJniJNI.NLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER())) {
            NLESegmentAudioLoudnessBalanceFilter nLESegmentAudioLoudnessBalanceFilter = new NLESegmentAudioLoudnessBalanceFilter();
            nLESegmentAudioLoudnessBalanceFilter.LJIIJ(NLEEditorJniJNI.NLEFilterName_getAUDIO_LOUDNESS_BALANCE_FILTER());
            Double d = this.LIZLLL.LJII;
            Intrinsics.checkNotNull(d);
            nLESegmentAudioLoudnessBalanceFilter.LJIIZILJ(d.doubleValue());
            Double d2 = this.LIZLLL.LJIIIIZZ;
            Intrinsics.checkNotNull(d2);
            nLESegmentAudioLoudnessBalanceFilter.LJIJ(d2.doubleValue());
            Double d3 = this.LIZLLL.LJIIIZ;
            Intrinsics.checkNotNull(d3);
            nLESegmentAudioLoudnessBalanceFilter.LJIJI(d3.doubleValue());
            nLEFilter.LJJJJI(nLESegmentAudioLoudnessBalanceFilter);
            return;
        }
        if (Intrinsics.areEqual(str, NLEEditorJniJNI.NLEFilterName_getAUDIO_DSP_FILTER())) {
            NLESegmentFilter nLESegmentFilter = new NLESegmentFilter();
            nLESegmentFilter.LJIIJ(NLEEditorJniJNI.NLEFilterName_getAUDIO_DSP_FILTER());
            NLEResourceNode nLEResourceNode = new NLEResourceNode();
            nLEResourceNode.LJIJ(NLEResType.FILTER);
            nLEResourceNode.LJIILJJIL(this.LIZLLL.LJIIJ);
            nLESegmentFilter.LJIIIZ(nLEResourceNode);
            nLEFilter.LJJJJI(nLESegmentFilter);
            return;
        }
        if (Intrinsics.areEqual(str, NLEEditorJniJNI.NLEFilterName_getAUDIO_VOLUME_FILTER())) {
            NLESegmentAudioVolumeFilter nLESegmentAudioVolumeFilterLJIILIIL = NLESegmentAudioVolumeFilter.LJIILIIL(nLEFilter.LJJJJ());
            if (nLESegmentAudioVolumeFilterLJIILIIL == null) {
                nLESegmentAudioVolumeFilterLJIILIIL = new NLESegmentAudioVolumeFilter();
            }
            nLESegmentAudioVolumeFilterLJIILIIL.LJIIJ(NLEEditorJniJNI.NLEFilterName_getAUDIO_VOLUME_FILTER());
            NLEResourceNode nLEResourceNode2 = new NLEResourceNode();
            nLEResourceNode2.LJIJ(NLEResType.FILTER);
            nLESegmentAudioVolumeFilterLJIILIIL.LJIIIZ(nLEResourceNode2);
            Float f = this.LIZLLL.LJI;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            nLESegmentAudioVolumeFilterLJIILIIL.setVolume(fFloatValue);
            nLEFilter.LJJJJI(nLESegmentAudioVolumeFilterLJIILIIL);
            return;
        }
        Long l = this.LIZLLL.LJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        nLEFilter.LJJIJLIJ(jLongValue * 1000);
        Long l2 = this.LIZLLL.LJFF;
        long jLongValue2 = -2;
        if (l2 != null && l2.longValue() != -2) {
            Long l3 = this.LIZLLL.LJFF;
            Intrinsics.checkNotNull(l3);
            jLongValue2 = l3.longValue() * 1000;
        }
        nLEFilter.LJJIII(jLongValue2);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(" 1.update filter  startTime:");
        sb2.append(jLongValue);
        sb2.append(" endTime:");
        sb2.append(jLongValue2);
        sb2.append(' ');
        LJFF(StringBuilderCache.release(sb2));
        if (nLEFilter.LJJJJ() == null) {
            nLEFilter.LJJJJI(new NLESegmentFilter());
        }
        NLESegmentFilter nLESegmentFilterLJJJJ = nLEFilter.LJJJJ();
        if (nLESegmentFilterLJJJJ.LIZJ() == null) {
            nLESegmentFilterLJJJJ.LJIIIZ(new NLEResourceNode());
        }
        NLEResourceNode nLEResourceNodeLIZJ = nLESegmentFilterLJJJJ.LIZJ();
        nLEResourceNodeLIZJ.LJIJ(NLEResType.FILTER);
        nLEResourceNodeLIZJ.LJIILJJIL(this.LIZLLL.LIZLLL);
        nLESegmentFilterLJJJJ.LJIIJ(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER());
    }
}
