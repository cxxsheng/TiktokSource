package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import X.C712020Rpd;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETimeSpaceNode;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class GenericTemplateFitMainTrackOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLETimeSpaceNode nLETimeSpaceNode;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
        if (nLETrackLJJJLL != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJLL.LJJLIIIJLLLLLLLZ()) != null && (nLETimeSpaceNode = (NLETimeSpaceNode) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ)) != null) {
            long duration = nLETimeSpaceNode.getDuration();
            ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
            if (arrayListLJJLIIIJL != null) {
                Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
                while (it.hasNext()) {
                    NLETrack next = it.next();
                    Intrinsics.checkNotNull(next);
                    String strLJII = C712020Rpd.LJII(next);
                    if (strLJII != null && strLJII.length() != 0) {
                        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = next.LJJLIIIJLLLLLLLZ();
                        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                        NLETimeSpaceNode nLETimeSpaceNode2 = (NLETimeSpaceNode) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ2);
                        if (nLETimeSpaceNode2 != null) {
                            nLETimeSpaceNode2.LJJII(duration);
                        }
                    }
                }
            }
        }
    }
}
