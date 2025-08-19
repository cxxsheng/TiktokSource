package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioEnableOperation extends BaseOperation {
    public AudioEnableOperation() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" enable: ");
        sb.append(true);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJLIIL = nleModel.LJJJLIIL();
        if (nLETrackLJJJLIIL != null) {
            ArrayList<NLETrackSlot> arrayListLJJLIIJ = nLETrackLJJJLIIL.LJJLIIJ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIJ, "getSortedSlots(...)");
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            while (it.hasNext()) {
                NLESegmentVideo nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) it.next().LJJLIIIJILLIZJL());
                if (nLESegmentVideoDynamicCast != null) {
                    nLESegmentVideoDynamicCast.setEnableAudio(nLESegmentVideoDynamicCast.getEnable());
                }
            }
        }
    }
}
