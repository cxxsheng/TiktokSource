package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment;

import X.C712930Rr6;
import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SlotAdjustmentRemoveOperation extends BaseOperation {
    public final String LIZLLL;

    public SlotAdjustmentRemoveOperation() {
        this(null);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LJIIJ().T0(536870912L);
    }

    public SlotAdjustmentRemoveOperation(String str) {
        this.LIZLLL = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(str);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        String str = this.LIZLLL;
        if (str != null && str.length() != 0) {
            NLETrackSlot nLETrackSlotLJJJJZ = nleModel.LJJJLL().LJJJJZ(this.LIZLLL);
            if (nLETrackSlotLJJJJZ != null) {
                LJIIIIZZ(nLETrackSlotLJJJJZ);
                return;
            }
            return;
        }
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            Intrinsics.checkNotNull(next);
            LJIIIIZZ(next);
        }
    }

    public final void LJIIIIZZ(NLETrackSlot nLETrackSlot) {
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
            NLERefactoredComposerFilter nLERefactoredComposerFilter2 = (NLERefactoredComposerFilter) it2.next();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clearAllAdjustmentFilter: ");
            sb.append(nLERefactoredComposerFilter2.getUUID());
            LJFF(StringBuilderCache.release(sb));
            nLETrackSlot.LJJLL(nLERefactoredComposerFilter2);
        }
    }
}
