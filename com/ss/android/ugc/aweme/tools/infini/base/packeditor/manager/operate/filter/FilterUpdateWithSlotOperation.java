package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter;

import X.C712910Rr4;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FilterUpdateWithSlotOperation extends BaseFilterOperation {
    public final C712910Rr4 LIZLLL;

    public FilterUpdateWithSlotOperation(C712910Rr4 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrackSlot nLETrackSlotLJJJJZ = nleModel.LJJJLL().LJJJJZ(this.LIZLLL.LIZIZ);
        if (nLETrackSlotLJJJJZ != null) {
            LJIIIIZZ(nLETrackSlotLJJJJZ, this.LIZLLL);
        }
    }
}
