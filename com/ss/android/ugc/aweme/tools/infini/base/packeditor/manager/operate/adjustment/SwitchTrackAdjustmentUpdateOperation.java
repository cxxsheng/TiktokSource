package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment;

import X.C712860Rqz;
import X.C712870Rr0;
import X.C712930Rr6;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegment;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegmentItem;
import com.bytedance.ies.nle.editor_jni.NLESegment;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SwitchTrackAdjustmentUpdateOperation extends BaseOperation {
    public final FilterParams.AdjustmentTrackType LIZLLL;

    public SwitchTrackAdjustmentUpdateOperation(FilterParams.AdjustmentTrackType toTrackType) {
        Intrinsics.checkNotNullParameter(toTrackType, "toTrackType");
        this.LIZLLL = toTrackType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(toTrackType);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        NLERefactoredComposerFilter next;
        NLETrackSlot nLETrackSlot;
        NLESegment nLESegmentLJJLIIIJILLIZJL;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        int i = C712860Rqz.LIZ[this.LIZLLL.ordinal()];
        if (i != 1) {
            if (i == 2) {
                LJFF("SwitchTrackAdjustmentUpdateOperation MAIN_TRACK");
                if (C712870Rr0.LIZIZ(nleModel)) {
                    return;
                }
                LJFF("SwitchTrackAdjustmentUpdateOperation isolateToMain");
                NLETrack nLETrackLJJJJI = nleModel.LJJJJI("FilterTrackType", "ADJUSTMENT");
                if (nLETrackLJJJJI != null) {
                    NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
                    NLERefactoredComposerFilter nLERefactoredComposerFilter = new NLERefactoredComposerFilter();
                    nLERefactoredComposerFilter.LJJJJI(new NLERefactoredComposerSegment());
                    ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJJI.LJJLIIIJLLLLLLLZ();
                    if (arrayListLJJLIIIJLLLLLLLZ != null && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ)) != null && (nLESegmentLJJLIIIJILLIZJL = nLETrackSlot.LJJLIIIJILLIZJL()) != null) {
                        ArrayList<NLERefactoredComposerSegmentItem> arrayListLIZLLL = NLERefactoredComposerSegment.LIZIZ(nLESegmentLJJLIIIJILLIZJL).LIZLLL();
                        Intrinsics.checkNotNullExpressionValue(arrayListLIZLLL, "getRefactoredComposerSegmentItemLists(...)");
                        Iterator<NLERefactoredComposerSegmentItem> it = arrayListLIZLLL.iterator();
                        while (it.hasNext()) {
                            nLERefactoredComposerFilter.LJJJJ().LIZ(it.next());
                        }
                    }
                    nLERefactoredComposerFilter.setExtra("filter_type", "ADJUSTMENT");
                    nLETrackLJJJLL.LJJJIL(nLERefactoredComposerFilter);
                    nleModel.LJJLIIIJLLLLLLLZ(nLETrackLJJJJI);
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        LJFF("SwitchTrackAdjustmentUpdateOperation ISOLATE_TRACK");
        if (!C712870Rr0.LIZIZ(nleModel)) {
            return;
        }
        LJFF("SwitchTrackAdjustmentUpdateOperation mainToIsolate");
        ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJJI = nleModel.LJJJLL().LJJLIIIJJI();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJJI, "getRefactoredComposerFilters(...)");
        Iterator<NLERefactoredComposerFilter> it2 = arrayListLJJLIIIJJI.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                NLERefactoredComposerFilter nLERefactoredComposerFilter2 = next;
                Intrinsics.checkNotNull(nLERefactoredComposerFilter2);
                if (C712930Rr6.LIZ(nLERefactoredComposerFilter2) == FilterParamsNewType.ADJUSTMENT) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLERefactoredComposerFilter nLERefactoredComposerFilter3 = next;
        if (nLERefactoredComposerFilter3 != null) {
            NLETrack nLETrackLIZ = C712870Rr0.LIZ(nleModel);
            ArrayList<NLERefactoredComposerSegmentItem> arrayListLIZLLL2 = nLERefactoredComposerFilter3.LJJJJ().LIZLLL();
            Intrinsics.checkNotNullExpressionValue(arrayListLIZLLL2, "getRefactoredComposerSegmentItemLists(...)");
            Iterator<NLERefactoredComposerSegmentItem> it3 = arrayListLIZLLL2.iterator();
            while (it3.hasNext()) {
                NLERefactoredComposerSegmentItem next2 = it3.next();
                ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ2 = nLETrackLIZ.LJJLIIIJLLLLLLLZ();
                Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getSlots(...)");
                NLETrackSlot nLETrackSlot2 = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ2);
                if (nLETrackSlot2 != null) {
                    NLERefactoredComposerSegment.LIZIZ(nLETrackSlot2.LJJLIIIJILLIZJL()).LIZ(next2);
                }
            }
            nleModel.LJJJLL().LJJLIIIJJI().remove(nLERefactoredComposerFilter3);
        }
    }
}
