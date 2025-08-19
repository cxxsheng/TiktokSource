package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.beauty;

import X.C712260Rq1;
import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLELokiResourceProtocol;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLEStringFloatPair;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BeautyUpdateOperation extends BaseOperation {
    public final List<BeautyParams> LIZLLL;
    public final List<BeautyParams> LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLEFilter next;
        float fLIZLLL;
        NLEFilter next2;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        for (BeautyParams beautyParams : this.LIZLLL) {
            ArrayList<NLEFilter> arrayListLJJLI = nleModel.LJJJLL().LJJLI();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLI, "getFilters(...)");
            Iterator<NLEFilter> it = arrayListLJJLI.iterator();
            while (true) {
                if (it.hasNext()) {
                    next2 = it.next();
                    NLEFilter nLEFilter = next2;
                    NLESegmentComposerFilter nLESegmentComposerFilterLJIILL = NLESegmentComposerFilter.LJIILL(nLEFilter.LJJJJ());
                    if (Intrinsics.areEqual(nLEFilter.getExtra("extra_filter_type"), "filter_type_infini_beauty") && nLESegmentComposerFilterLJIILL != null && Intrinsics.areEqual(nLESegmentComposerFilterLJIILL.LIZJ().LJ(), beautyParams.getResourcePath())) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            NLEFilter nLEFilter2 = next2;
            if (nLEFilter2 != null) {
                NLESegmentComposerFilter nLESegmentComposerFilterLJIILL2 = NLESegmentComposerFilter.LJIILL(nLEFilter2.LJJJJ());
                ArrayList<NLEStringFloatPair> arrayListLJIILLIIL = nLESegmentComposerFilterLJIILL2.LJIILLIIL();
                Intrinsics.checkNotNullExpressionValue(arrayListLJIILLIIL, "getEffectNodeKeyValuePairs(...)");
                Iterator<NLEStringFloatPair> it2 = arrayListLJIILLIIL.iterator();
                while (it2.hasNext()) {
                    NLEStringFloatPair next3 = it2.next();
                    if (Intrinsics.areEqual(beautyParams.getTag().LIZ, next3.LIZJ())) {
                        nLESegmentComposerFilterLJIILL2.LJIJI(next3);
                    }
                }
            }
        }
        for (BeautyParams beautyParams2 : this.LJ) {
            NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
            if (nLETrackLJJJLL != null) {
                ArrayList<NLEFilter> arrayListLJJLI2 = nLETrackLJJJLL.LJJLI();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLI2, "getFilters(...)");
                Iterator<NLEFilter> it3 = arrayListLJJLI2.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        next = it3.next();
                        NLESegmentComposerFilter nLESegmentComposerFilterLJIILL3 = NLESegmentComposerFilter.LJIILL(next.LJJJJ());
                        if (nLESegmentComposerFilterLJIILL3 != null && Intrinsics.areEqual(nLESegmentComposerFilterLJIILL3.LIZJ().LJ(), beautyParams2.getResourcePath())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                NLEFilter nLEFilter3 = next;
                if (nLEFilter3 == null) {
                    NLEFilter nLEFilter4 = new NLEFilter();
                    NLESegmentComposerFilter nLESegmentComposerFilter = new NLESegmentComposerFilter();
                    NLEResourceNode nLEResourceNode = new NLEResourceNode();
                    nLEResourceNode.LJIJ(NLEResType.BEAUTY);
                    nLEResourceNode.LJIILJJIL(beautyParams2.getResourcePath());
                    nLEResourceNode.LJIILL(new NLELokiResourceProtocol(beautyParams2.getEffectId()).LIZIZ());
                    nLESegmentComposerFilter.LJIIIZ(nLEResourceNode);
                    C712260Rq1 tag = beautyParams2.getTag();
                    NLEStringFloatPair nLEStringFloatPair = new NLEStringFloatPair();
                    nLEStringFloatPair.LJ(tag.LIZ);
                    nLEStringFloatPair.LJFF(tag.LIZIZ);
                    nLEStringFloatPair.setExtra("extra_beauty_default_value", String.valueOf(tag.LIZJ));
                    nLEStringFloatPair.setExtra("extra_beauty_effect_id", beautyParams2.getEffectId());
                    nLESegmentComposerFilter.LJIILIIL(nLEStringFloatPair);
                    nLESegmentComposerFilter.LJIIL();
                    nLEFilter4.LJJJJI(nLESegmentComposerFilter);
                    nLEFilter4.LJJIJLIJ(0L);
                    nLEFilter4.LJJIII(-2L);
                    nLEFilter4.setExtra("extra_filter_type", "filter_type_infini_beauty");
                    nLETrackLJJJLL.LJJJI(nLEFilter4);
                } else {
                    NLESegmentComposerFilter nLESegmentComposerFilterLJIILL4 = NLESegmentComposerFilter.LJIILL(nLEFilter3.LJJJJ());
                    ArrayList<NLEStringFloatPair> arrayListLJIILLIIL2 = nLESegmentComposerFilterLJIILL4.LJIILLIIL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJIILLIIL2, "getEffectNodeKeyValuePairs(...)");
                    Iterator<NLEStringFloatPair> it4 = arrayListLJIILLIIL2.iterator();
                    while (it4.hasNext()) {
                        NLEStringFloatPair next4 = it4.next();
                        if (Intrinsics.areEqual(beautyParams2.getTag().LIZ, next4.LIZJ())) {
                            fLIZLLL = beautyParams2.getTag().LIZIZ;
                        } else {
                            fLIZLLL = next4.LIZLLL();
                        }
                        next4.LJFF(fLIZLLL);
                    }
                    ArrayList<NLEStringFloatPair> arrayListLJIILLIIL3 = nLESegmentComposerFilterLJIILL4.LJIILLIIL();
                    Intrinsics.checkNotNullExpressionValue(arrayListLJIILLIIL3, "getEffectNodeKeyValuePairs(...)");
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayListLJIILLIIL3, 10));
                    Iterator<NLEStringFloatPair> it5 = arrayListLJIILLIIL3.iterator();
                    while (it5.hasNext()) {
                        arrayList.add(it5.next().LIZJ());
                    }
                    C712260Rq1 tag2 = beautyParams2.getTag();
                    if (!arrayList.contains(tag2.LIZ)) {
                        NLEStringFloatPair nLEStringFloatPair2 = new NLEStringFloatPair();
                        nLEStringFloatPair2.LJ(tag2.LIZ);
                        nLEStringFloatPair2.LJFF(tag2.LIZIZ);
                        nLEStringFloatPair2.setExtra("extra_beauty_default_value", String.valueOf(tag2.LIZJ));
                        nLEStringFloatPair2.setExtra("extra_beauty_effect_id", beautyParams2.getEffectId());
                        nLESegmentComposerFilterLJIILL4.LJIILIIL(nLEStringFloatPair2);
                    }
                }
            }
        }
    }

    public BeautyUpdateOperation(List<BeautyParams> oldParamsList, List<BeautyParams> newParamsList) {
        Intrinsics.checkNotNullParameter(oldParamsList, "oldParamsList");
        Intrinsics.checkNotNullParameter(newParamsList, "newParamsList");
        this.LIZLLL = oldParamsList;
        this.LJ = newParamsList;
    }
}
