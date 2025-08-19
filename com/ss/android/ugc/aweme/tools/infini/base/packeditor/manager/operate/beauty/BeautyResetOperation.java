package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.beauty;

import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLEStringFloatPair;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BeautyResetOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) throws NumberFormatException {
        ArrayList<NLEStringFloatPair> arrayListLJIILLIIL;
        float f;
        ArrayList<NLEFilter> arrayListLJJLI;
        ArrayList<NLEStringFloatPair> arrayListLJIILLIIL2;
        float f2;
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
                NLESegmentComposerFilter nLESegmentComposerFilterLJIILL = NLESegmentComposerFilter.LJIILL(((NLEFilter) it2.next()).LJJJJ());
                if (nLESegmentComposerFilterLJIILL != null && (arrayListLJIILLIIL2 = nLESegmentComposerFilterLJIILL.LJIILLIIL()) != null) {
                    Iterator<NLEStringFloatPair> it3 = arrayListLJIILLIIL2.iterator();
                    while (it3.hasNext()) {
                        NLEStringFloatPair next2 = it3.next();
                        if (next2.hasExtra("extra_beauty_default_value")) {
                            String extra = next2.getExtra("extra_beauty_default_value");
                            Intrinsics.checkNotNullExpressionValue(extra, "getExtra(...)");
                            f2 = Float.parseFloat(extra);
                        } else {
                            f2 = 0.0f;
                        }
                        next2.LJFF(f2);
                    }
                }
            }
        }
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLETrack> it4 = arrayListLJJLIIIJL.iterator();
        while (it4.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it4.next().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList2, arrayListLJJLIIIJLLLLLLLZ);
        }
        ArrayList arrayList3 = new ArrayList();
        Iterator it5 = arrayList2.iterator();
        while (it5.hasNext()) {
            Object next3 = it5.next();
            if (Intrinsics.areEqual(((NLENode) next3).getExtra("extra_filter_type"), "filter_type_infini_beauty")) {
                arrayList3.add(next3);
            }
        }
        Iterator it6 = arrayList3.iterator();
        while (it6.hasNext()) {
            NLESegmentComposerFilter nLESegmentComposerFilterLJIILL2 = NLESegmentComposerFilter.LJIILL(((NLETrackSlot) it6.next()).LJJLIIIJILLIZJL());
            if (nLESegmentComposerFilterLJIILL2 != null && (arrayListLJIILLIIL = nLESegmentComposerFilterLJIILL2.LJIILLIIL()) != null) {
                Iterator<NLEStringFloatPair> it7 = arrayListLJIILLIIL.iterator();
                while (it7.hasNext()) {
                    NLEStringFloatPair next4 = it7.next();
                    if (next4.hasExtra("extra_beauty_default_value")) {
                        String extra2 = next4.getExtra("extra_beauty_default_value");
                        Intrinsics.checkNotNullExpressionValue(extra2, "getExtra(...)");
                        f = Float.parseFloat(extra2);
                    } else {
                        f = 0.0f;
                    }
                    next4.LJFF(f);
                }
            }
        }
    }
}
