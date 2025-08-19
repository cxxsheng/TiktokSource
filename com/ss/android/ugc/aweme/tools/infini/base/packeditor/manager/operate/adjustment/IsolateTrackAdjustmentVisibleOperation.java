package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment;

import X.C712870Rr0;
import X.C712930Rr6;
import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegment;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegmentItem;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class IsolateTrackAdjustmentVisibleOperation extends BaseOperation {
    public final boolean LIZLLL;

    public IsolateTrackAdjustmentVisibleOperation(boolean z) {
        this.LIZLLL = z;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LJIIJ().T0(536870912L);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ;
        NLETrackSlot nLETrackSlot;
        ArrayList<NLERefactoredComposerSegmentItem> arrayListLIZLLL;
        NLERefactoredComposerFilter next;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (C712870Rr0.LIZIZ(nleModel)) {
            ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJJI = nleModel.LJJJLL().LJJLIIIJJI();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJJI, "getRefactoredComposerFilters(...)");
            Iterator<NLERefactoredComposerFilter> it = arrayListLJJLIIIJJI.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    NLERefactoredComposerFilter nLERefactoredComposerFilter = next;
                    Intrinsics.checkNotNull(nLERefactoredComposerFilter);
                    if (C712930Rr6.LIZ(nLERefactoredComposerFilter) == FilterParamsNewType.ADJUSTMENT) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            NLERefactoredComposerFilter nLERefactoredComposerFilter2 = next;
            if (nLERefactoredComposerFilter2 != null) {
                ArrayList<NLERefactoredComposerSegmentItem> arrayListLIZLLL2 = nLERefactoredComposerFilter2.LJJJJ().LIZLLL();
                Intrinsics.checkNotNullExpressionValue(arrayListLIZLLL2, "getRefactoredComposerSegmentItemLists(...)");
                Iterator<NLERefactoredComposerSegmentItem> it2 = arrayListLIZLLL2.iterator();
                while (it2.hasNext()) {
                    it2.next().LJI(this.LIZLLL);
                }
                return;
            }
            return;
        }
        NLETrack nLETrackLJJJJI = nleModel.LJJJJI("FilterTrackType", "ADJUSTMENT");
        if (nLETrackLJJJJI != null && (arrayListLJJLIIIJLLLLLLLZ = nLETrackLJJJJI.LJJLIIIJLLLLLLLZ()) != null && (nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ)) != null && (arrayListLIZLLL = NLERefactoredComposerSegment.LIZIZ(nLETrackSlot.LJJLIIIJILLIZJL()).LIZLLL()) != null) {
            Iterator<NLERefactoredComposerSegmentItem> it3 = arrayListLIZLLL.iterator();
            while (it3.hasNext()) {
                it3.next().LJI(this.LIZLLL);
            }
        }
    }
}
