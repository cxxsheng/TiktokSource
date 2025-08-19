package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class GenericTemplateFullScreenOperation extends BaseOperation {
    public final boolean LIZLLL;

    public GenericTemplateFullScreenOperation() {
        this(true);
    }

    public GenericTemplateFullScreenOperation(boolean z) {
        this.LIZLLL = z;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLETrackSlot nLETrackSlotLJJLIIIJL;
        NLESegmentVideo nLESegmentVideoDynamicCast;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
        if (nLETrackLJJJLL.LJJLIIIJLLLLLLLZ().size() > 0 && (nLETrackSlotLJJLIIIJL = nLETrackLJJJLL.LJJLIIIJL(0)) != null && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackSlotLJJLIIIJL.LJJLIIIJILLIZJL())) != null) {
            if (nLESegmentVideoDynamicCast.getCanvasStyle() == null) {
                nLESegmentVideoDynamicCast.setCanvasStyle(new NLEStyCanvas());
                return;
            }
            NLEStyCanvas nLEStyCanvasLIZ = NLEStyCanvas.LIZ(nLESegmentVideoDynamicCast.getCanvasStyle());
            Intrinsics.checkNotNullExpressionValue(nLEStyCanvasLIZ, "dynamicCast(...)");
            C712020Rpd.LJIJI(nLEStyCanvasLIZ, !this.LIZLLL);
        }
    }
}
