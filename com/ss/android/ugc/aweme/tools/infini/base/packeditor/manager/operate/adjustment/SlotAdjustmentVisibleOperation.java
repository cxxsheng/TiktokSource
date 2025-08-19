package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment;

import X.C712930Rr6;
import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegmentItem;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SlotAdjustmentVisibleOperation extends BaseOperation {
    public final boolean LIZLLL;
    public final String LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LJIIJ().T0(536870912L);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        String str = this.LJ;
        if (str != null && str.length() != 0) {
            NLETrackSlot nLETrackSlotLJJJJZ = nleModel.LJJJLL().LJJJJZ(this.LJ);
            if (nLETrackSlotLJJJJZ != null) {
                LJIIIIZZ(nLETrackSlotLJJJJZ, this.LIZLLL);
                return;
            }
            return;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            if (next != null) {
                LJIIIIZZ(next, this.LIZLLL);
            }
        }
    }

    public SlotAdjustmentVisibleOperation(boolean z, String str) {
        this.LIZLLL = z;
        this.LJ = str;
    }

    public static void LJIIIIZZ(NLETrackSlot nLETrackSlot, boolean z) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJLLLLLLLZ = nLETrackSlot.LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getRefactoredComposerFilters(...)");
        ArrayList arrayList = new ArrayList();
        Iterator<NLERefactoredComposerFilter> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLERefactoredComposerFilter next = it.next();
            NLERefactoredComposerFilter nLERefactoredComposerFilter = next;
            Intrinsics.checkNotNull(nLERefactoredComposerFilter);
            if (C712930Rr6.LIZ(nLERefactoredComposerFilter) == FilterParamsNewType.ADJUSTMENT) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ArrayList<NLERefactoredComposerSegmentItem> arrayListLIZLLL = ((NLERefactoredComposerFilter) it2.next()).LJJJJ().LIZLLL();
            Intrinsics.checkNotNullExpressionValue(arrayListLIZLLL, "getRefactoredComposerSegmentItemLists(...)");
            Iterator<NLERefactoredComposerSegmentItem> it3 = arrayListLIZLLL.iterator();
            while (it3.hasNext()) {
                it3.next().LJI(z);
            }
        }
    }
}
