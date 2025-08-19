package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter;

import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FilterRemoveOperation extends BaseOperation {
    public final FilterParams LIZLLL;

    public FilterRemoveOperation(FilterParams params) {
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
        NLETrack nLETrackLJJJJI = nleModel.LJJJJI("FilterTrackType", this.LIZLLL.LIZ.name());
        if (nLETrackLJJJJI != null) {
            nleModel.LJJLIIIJLLLLLLLZ(nLETrackLJJJJI);
        }
    }
}
