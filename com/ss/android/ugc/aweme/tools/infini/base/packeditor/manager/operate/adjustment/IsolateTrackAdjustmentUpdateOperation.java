package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment;

import X.C712020Rpd;
import X.C712870Rr0;
import X.C712880Rr1;
import X.C712930Rr6;
import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegment;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegmentItem;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class IsolateTrackAdjustmentUpdateOperation extends BaseOperation {
    public final FilterParams LIZLLL;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LJIIJ().T0(536870912L);
    }

    public IsolateTrackAdjustmentUpdateOperation(FilterParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        boolean z;
        NLETrack next;
        String str;
        Pair pairLJ;
        String str2;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        C712880Rr1 c712880Rr1 = this.LIZLLL.LIZIZ;
        if (c712880Rr1 != null && c712880Rr1.LJFF) {
            z = true;
        } else {
            z = false;
        }
        Object obj = null;
        if (z) {
            ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJJI = nleModel.LJJJLL().LJJLIIIJJI();
            if (arrayListLJJLIIIJJI != null) {
                C712880Rr1 c712880Rr12 = this.LIZLLL.LIZIZ;
                if (c712880Rr12 == null || (str2 = c712880Rr12.LIZJ) == null) {
                    str2 = "";
                }
                pairLJ = C712870Rr0.LJ(str2, arrayListLJJLIIIJJI);
            } else {
                pairLJ = null;
            }
            LJFF("IsolateTrackAdjustmentUpdateOperation add in main track");
            if (pairLJ != null && pairLJ.getSecond() != null) {
                LJFF("IsolateTrackAdjustmentUpdateOperation update segment");
                Object second = pairLJ.getSecond();
                Intrinsics.checkNotNull(second);
                C712870Rr0.LJFF((NLERefactoredComposerSegmentItem) second, this.LIZLLL);
                return;
            }
            LJFF("IsolateTrackAdjustmentUpdateOperation add new filter");
            NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
            Intrinsics.checkNotNullExpressionValue(nLETrackLJJJLL, "getMainTrack(...)");
            FilterParams params = this.LIZLLL;
            Intrinsics.checkNotNullParameter(params, "params");
            NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItemLIZJ = C712870Rr0.LIZJ(params);
            ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJJI2 = nLETrackLJJJLL.LJJLIIIJJI();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJJI2, "getRefactoredComposerFilters(...)");
            Iterator<NLERefactoredComposerFilter> it = arrayListLJJLIIIJJI2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                NLERefactoredComposerFilter next2 = it.next();
                NLERefactoredComposerFilter nLERefactoredComposerFilter = next2;
                Intrinsics.checkNotNull(nLERefactoredComposerFilter);
                if (C712930Rr6.LIZ(nLERefactoredComposerFilter) == FilterParamsNewType.ADJUSTMENT) {
                    obj = next2;
                    break;
                }
            }
            NLERefactoredComposerFilter nLERefactoredComposerFilter2 = (NLERefactoredComposerFilter) obj;
            if (nLERefactoredComposerFilter2 == null) {
                NLERefactoredComposerFilter nLERefactoredComposerFilter3 = new NLERefactoredComposerFilter();
                NLERefactoredComposerSegment nLERefactoredComposerSegment = new NLERefactoredComposerSegment();
                nLERefactoredComposerSegment.LIZ(nLERefactoredComposerSegmentItemLIZJ);
                nLERefactoredComposerFilter3.LJJJJI(nLERefactoredComposerSegment);
                nLERefactoredComposerFilter3.setExtra("filter_type", "ADJUSTMENT");
                nLETrackLJJJLL.LJJJIL(nLERefactoredComposerFilter3);
                return;
            }
            NLERefactoredComposerSegment nLERefactoredComposerSegmentLJJJJ = nLERefactoredComposerFilter2.LJJJJ();
            if (nLERefactoredComposerSegmentLJJJJ == null) {
                return;
            }
            nLERefactoredComposerSegmentLJJJJ.LIZ(nLERefactoredComposerSegmentItemLIZJ);
            return;
        }
        LJFF("IsolateTrackAdjustmentUpdateOperation  add in isolate track");
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        Iterator<NLETrack> it2 = arrayListLJJLIIIJL.iterator();
        while (true) {
            if (it2.hasNext()) {
                next = it2.next();
                NLETrack nLETrack = next;
                Intrinsics.checkNotNull(nLETrack);
                if (Intrinsics.areEqual(C712020Rpd.LJFF(nLETrack), this.LIZLLL.LIZ.name()) && !nLETrack.LJJLIIIJ()) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        NLETrack nLETrackLIZ = next;
        if (nLETrackLIZ == null) {
            nLETrackLIZ = C712870Rr0.LIZ(nleModel);
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nLETrackLIZ.LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        NLETrackSlot nLETrackSlot = (NLETrackSlot) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLJJLIIIJLLLLLLLZ);
        if (nLETrackSlot == null) {
            return;
        }
        ArrayList<NLERefactoredComposerSegmentItem> arrayListLIZLLL = NLERefactoredComposerSegment.LIZIZ(nLETrackSlot.LJJLIIIJILLIZJL()).LIZLLL();
        Intrinsics.checkNotNullExpressionValue(arrayListLIZLLL, "getRefactoredComposerSegmentItemLists(...)");
        Iterator<NLERefactoredComposerSegmentItem> it3 = arrayListLIZLLL.iterator();
        while (true) {
            if (!it3.hasNext()) {
                break;
            }
            NLERefactoredComposerSegmentItem next3 = it3.next();
            String strLJ = next3.getResource().LJ();
            C712880Rr1 c712880Rr13 = this.LIZLLL.LIZIZ;
            if (c712880Rr13 != null) {
                str = c712880Rr13.LIZJ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(strLJ, str)) {
                obj = next3;
                break;
            }
        }
        NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem = (NLERefactoredComposerSegmentItem) obj;
        if (nLERefactoredComposerSegmentItem != null) {
            C712870Rr0.LJFF(nLERefactoredComposerSegmentItem, this.LIZLLL);
        } else {
            NLERefactoredComposerSegment.LIZIZ(nLETrackSlot.LJJLIIIJILLIZJL()).LIZ(C712870Rr0.LIZJ(this.LIZLLL));
        }
    }
}
