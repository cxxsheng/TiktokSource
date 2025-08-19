package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter;

import X.C712910Rr4;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ApplyAllFilterOperation extends BaseFilterOperation {
    public final List<C712910Rr4> LIZLLL;

    public ApplyAllFilterOperation(List<C712910Rr4> paramsList) {
        Intrinsics.checkNotNullParameter(paramsList, "paramsList");
        this.LIZLLL = paramsList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(paramsList);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        C712910Rr4 c712910Rr4 = this.LIZLLL.get(0);
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            Intrinsics.checkNotNull(next);
            LJIIIIZZ(next, c712910Rr4);
        }
    }
}
