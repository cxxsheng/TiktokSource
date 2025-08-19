package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.beauty;

import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BeautyRemoveOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLEResourceNode nLEResourceNodeLIZJ;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<NLEFilter> arrayListLJJLI = nleModel.LJJJLL().LJJLI();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLI, "getFilters(...)");
        Iterator<NLEFilter> it = arrayListLJJLI.iterator();
        while (it.hasNext()) {
            NLEFilter next = it.next();
            if (Intrinsics.areEqual(next.getExtra("extra_filter_type"), "filter_type_infini_beauty") && next.LJJJJ() != null) {
                next.LJJJJ().LIZJ().LJFF();
                throw null;
            }
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it2 = arrayListLJJLIIIJL.iterator();
        while (it2.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it2.next().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            if (!(arrayListLJJLIIIJLLLLLLLZ instanceof Collection) || !arrayListLJJLIIIJLLLLLLLZ.isEmpty()) {
                Iterator<NLETrackSlot> it3 = arrayListLJJLIIIJLLLLLLLZ.iterator();
                while (it3.hasNext()) {
                    NLETrackSlot next2 = it3.next();
                    if (Intrinsics.areEqual(next2.getExtra("extra_filter_type"), "filter_type_infini_beauty") && next2.LJJLIIIJILLIZJL() != null) {
                        NLESegmentComposerFilter nLESegmentComposerFilterLJIILL = NLESegmentComposerFilter.LJIILL(next2.LJJLIIIJILLIZJL());
                        if (nLESegmentComposerFilterLJIILL != null && (nLEResourceNodeLIZJ = nLESegmentComposerFilterLJIILL.LIZJ()) != null) {
                            nLEResourceNodeLIZJ.LJFF();
                            throw null;
                        }
                        throw null;
                    }
                }
            }
        }
    }
}
