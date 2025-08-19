package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentEffect;
import com.bytedance.ies.nle.editor_jni.NLESegmentVideo;
import com.bytedance.ies.nle.editor_jni.NLEStyCanvas;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RemoveEffectOperation extends BaseOperation {
    public final String[] LIZLLL;

    public RemoveEffectOperation(String[] uuids) {
        Intrinsics.checkNotNullParameter(uuids, "uuids");
        this.LIZLLL = uuids;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLESegmentVideo nLESegmentVideoDynamicCast;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
        if (nLETrackLJJJLL != null && nLETrackLJJJLL.LJJLIIIJLLLLLLLZ() != null && nLETrackLJJJLL.LJJLIIIJLLLLLLLZ().size() > 0 && (nLESegmentVideoDynamicCast = NLESegmentVideo.dynamicCast((NLENode) nLETrackLJJJLL.LJJLIIIJL(0).LJJLIIIJILLIZJL())) != null) {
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
        while (it.hasNext()) {
            NLETrack next = it.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it2.hasNext()) {
                NLETrackSlot next2 = it2.next();
                if (NLESegmentEffect.LIZLLL(next2.LJJLIIIJILLIZJL()) != null && ArraysKt___ArraysKt.contains(this.LIZLLL, next2.getUUID())) {
                    next2.LJLIIL(null);
                    next.LJL(next2);
                    nleModel.LJJLIIIJLLLLLLLZ(next);
                }
            }
        }
    }
}
