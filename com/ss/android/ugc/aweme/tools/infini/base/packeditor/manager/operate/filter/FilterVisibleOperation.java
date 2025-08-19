package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter;

import X.C712930Rr6;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegmentItem;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FilterVisibleOperation extends BaseFilterOperation {
    public final boolean LIZLLL;
    public final String LJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrackSlot nLETrackSlotLJJJJZ = nleModel.LJJJLL().LJJJJZ(this.LJ);
        if (nLETrackSlotLJJJJZ != null) {
            boolean z = this.LIZLLL;
            ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJLLLLLLLZ = nLETrackSlotLJJJJZ.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getRefactoredComposerFilters(...)");
            ArrayList arrayList = new ArrayList();
            Iterator<NLERefactoredComposerFilter> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
            while (it.hasNext()) {
                NLERefactoredComposerFilter next = it.next();
                NLERefactoredComposerFilter nLERefactoredComposerFilter = next;
                Intrinsics.checkNotNull(nLERefactoredComposerFilter);
                if (C712930Rr6.LIZ(nLERefactoredComposerFilter) == FilterParamsNewType.COLOR) {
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

    public FilterVisibleOperation(boolean z, String clipId) {
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        this.LIZLLL = z;
        this.LJ = clipId;
    }
}
