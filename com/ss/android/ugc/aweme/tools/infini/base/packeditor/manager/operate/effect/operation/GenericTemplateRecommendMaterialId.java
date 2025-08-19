package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.effect.operation;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class GenericTemplateRecommendMaterialId extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        ArrayList<NLETrackSlot> arrayListLJJLIIJ;
        NLETrackSlot next;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJJZ = nleModel.LJJJJZ();
        if (nLETrackLJJJJZ != null && (arrayListLJJLIIJ = nLETrackLJJJJZ.LJJLIIJ()) != null) {
            Iterator<NLETrackSlot> it = arrayListLJJLIIJ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getUUID(), (Object) null)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NLETrackSlot nLETrackSlot = next;
            if (nLETrackSlot != null) {
                nLETrackSlot.setExtra(null, null);
            }
        }
    }
}
