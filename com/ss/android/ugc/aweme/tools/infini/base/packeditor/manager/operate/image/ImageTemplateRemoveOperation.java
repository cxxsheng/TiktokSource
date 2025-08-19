package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.image;

import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ImageTemplateRemoveOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLETrack next;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
        if (nLETrackLJJJLL.LJJLIIIJLLLLLLLZ() != null && nLETrackLJJJLL.LJJLIIIJLLLLLLLZ().size() > 0 && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackLJJJLL.LJJLIIIJL(0).LJJLIIIJILLIZJL())) != null) {
            if (nLESegmentVideoDynamicCast.getCanvasStyle() == null) {
                nLESegmentVideoDynamicCast.setCanvasStyle(new NLEStyCanvas());
            } else {
                NLEStyCanvas nLEStyCanvasLIZ = NLEStyCanvas.LIZ(nLESegmentVideoDynamicCast.getCanvasStyle());
                Intrinsics.checkNotNullExpressionValue(nLEStyCanvasLIZ, "dynamicCast(...)");
                C712020Rpd.LJIJI(nLEStyCanvasLIZ, true);
            }
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (next.LJJLJ() == NLETrackType.IMAGE_TEMPLATE_EFFECT) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrack = next;
        if (nLETrack != null) {
            nleModel.LJJLIIIJLLLLLLLZ(nLETrack);
        }
    }
}
