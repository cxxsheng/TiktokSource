package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment;

import X.C712870Rr0;
import X.C712910Rr4;
import X.C712930Rr6;
import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegment;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegmentItem;
import com.bytedance.ies.nle.editor_jni.NLEStringFloatPair;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SlotAdjustmentUpdateOperation extends BaseOperation {
    public final String LIZLLL;
    public final C712910Rr4 LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LJIIJ().T0(536870912L);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        boolean z;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        String str = this.LIZLLL;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it.hasNext()) {
                NLETrackSlot next = it.next();
                Intrinsics.checkNotNull(next);
                LJIIIIZZ(next, this.LJ);
            }
            return;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
        Iterator<NLETrackSlot> it2 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
        while (it2.hasNext()) {
            NLETrackSlot next2 = it2.next();
            if (Intrinsics.areEqual(next2.getUUID(), this.LIZLLL)) {
                Intrinsics.checkNotNull(next2);
                LJIIIIZZ(next2, this.LJ);
            }
        }
    }

    public SlotAdjustmentUpdateOperation(String str, C712910Rr4 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = str;
        this.LJ = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    public final void LJIIIIZZ(NLETrackSlot slot, C712910Rr4 params) {
        String str;
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addOrUpdateAdjustmentToSlot: ");
        sb.append(slot.getUUID());
        sb.append(" resId: ");
        sb.append(params.LJI);
        sb.append(" filterId: ");
        sb.append(params.LJFF);
        sb.append(" intensity: ");
        sb.append(params.LJIIIZ);
        sb.append(" path: ");
        sb.append(params.LJ);
        LJFF(StringBuilderCache.release(sb));
        String str2 = params.LJFF;
        if (str2 != null && str2.length() != 0 && (str = params.LJ) != null && str.length() != 0 && Math.abs(params.LJIIIZ) <= 1.0f) {
            String str3 = params.LJ;
            if (str3 == null) {
                str3 = "";
            }
            ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJLLLLLLLZ = slot.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getRefactoredComposerFilters(...)");
            Pair pairLJ = C712870Rr0.LJ(str3, arrayListLJJLIIIJLLLLLLLZ);
            if (pairLJ == null) {
                LJFF("addOrUpdateAdjustmentToSlot add new filter");
                NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItemLIZLLL = C712870Rr0.LIZLLL(params);
                NLERefactoredComposerFilter nLERefactoredComposerFilter = new NLERefactoredComposerFilter();
                NLERefactoredComposerSegment nLERefactoredComposerSegment = new NLERefactoredComposerSegment();
                nLERefactoredComposerSegment.LIZ(nLERefactoredComposerSegmentItemLIZLLL);
                nLERefactoredComposerFilter.LJJJJI(nLERefactoredComposerSegment);
                nLERefactoredComposerFilter.setExtra("filter_type", params.LIZ.name());
                slot.LJJJJ(nLERefactoredComposerFilter);
                return;
            }
            Object obj = null;
            if (pairLJ.getSecond() != null) {
                LJFF("addOrUpdateAdjustmentToSlot update segment");
                Object second = pairLJ.getSecond();
                Intrinsics.checkNotNull(second);
                NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem = (NLERefactoredComposerSegmentItem) second;
                Intrinsics.checkNotNullParameter(nLERefactoredComposerSegmentItem, "<this>");
                ArrayList<NLEStringFloatPair> arrayListLIZIZ = nLERefactoredComposerSegmentItem.LIZIZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLIZIZ, "getAttributeLists(...)");
                Iterator<NLEStringFloatPair> it = arrayListLIZIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    NLEStringFloatPair next = it.next();
                    if (Intrinsics.areEqual(next.LIZJ(), "Filter_intensity")) {
                        obj = next;
                        break;
                    }
                }
                NLEStringFloatPair nLEStringFloatPair = (NLEStringFloatPair) obj;
                if (nLEStringFloatPair == null) {
                    return;
                }
                nLEStringFloatPair.LJFF(params.LJIIIZ);
                return;
            }
            LJFF("addOrUpdateAdjustmentToSlot add new segment");
            NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItemLIZLLL2 = C712870Rr0.LIZLLL(params);
            ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJLLLLLLLZ2 = slot.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getRefactoredComposerFilters(...)");
            Iterator<NLERefactoredComposerFilter> it2 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                NLERefactoredComposerFilter next2 = it2.next();
                NLERefactoredComposerFilter nLERefactoredComposerFilter2 = next2;
                Intrinsics.checkNotNull(nLERefactoredComposerFilter2);
                if (C712930Rr6.LIZ(nLERefactoredComposerFilter2) == FilterParamsNewType.ADJUSTMENT) {
                    obj = next2;
                    break;
                }
            }
            NLERefactoredComposerFilter nLERefactoredComposerFilter3 = (NLERefactoredComposerFilter) obj;
            if (nLERefactoredComposerFilter3 == null) {
                return;
            }
            nLERefactoredComposerFilter3.LJJJJ().LIZ(nLERefactoredComposerSegmentItemLIZLLL2);
            return;
        }
        LJFF("addOrUpdateAdjustmentToSlot: data is invalid!");
    }
}
