package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class RemoveFilterBySlotOperation extends BaseFilterOperation {
    public final String LIZLLL;

    public RemoveFilterBySlotOperation(String slotId) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        this.LIZLLL = slotId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(slotId);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrackSlot nLETrackSlotLJJJJZ = nleModel.LJJJLL().LJJJJZ(this.LIZLLL);
        if (nLETrackSlotLJJJJZ != null) {
            BaseFilterOperation.LJIIIZ(nLETrackSlotLJJJJZ);
        }
    }
}
