package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.beauty;

import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BeautyClearOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        ArrayList<NLEFilter> arrayListLJJLI;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
        if (nLETrackLJJJLL != null && (arrayListLJJLI = nLETrackLJJJLL.LJJLI()) != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<NLEFilter> it = arrayListLJJLI.iterator();
            while (it.hasNext()) {
                NLEFilter next = it.next();
                if (Intrinsics.areEqual(next.getExtra("extra_filter_type"), "filter_type_infini_beauty")) {
                    arrayList.add(next);
                }
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                nleModel.LJJJLL().LJJZZI((NLEFilter) it2.next());
            }
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it3 = arrayListLJJLIIIJL.iterator();
        while (it3.hasNext()) {
            NLETrack next2 = it3.next();
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = next2.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            ArrayList arrayList2 = new ArrayList();
            Iterator<NLETrackSlot> it4 = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it4.hasNext()) {
                NLETrackSlot next3 = it4.next();
                if (Intrinsics.areEqual(next3.getExtra("extra_filter_type"), "filter_type_infini_beauty")) {
                    arrayList2.add(next3);
                }
            }
            Iterator it5 = arrayList2.iterator();
            while (it5.hasNext()) {
                next2.LJL((NLETrackSlot) it5.next());
            }
        }
    }
}
