package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment;

import X.C712870Rr0;
import X.C712930Rr6;
import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class IsolateTrackAdjustmentRemoveOperation extends BaseOperation {
    public final FilterParams LIZLLL;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LJIIJ().T0(536870912L);
    }

    public IsolateTrackAdjustmentRemoveOperation(FilterParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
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
                nleModel.LJJJLL().LJJZZIII(nLERefactoredComposerFilter2);
                return;
            }
            return;
        }
        NLETrack nLETrackLJJJJI = nleModel.LJJJJI("FilterTrackType", this.LIZLLL.LIZ.name());
        if (nLETrackLJJJJI == null) {
            return;
        }
        nleModel.LJJLIIIJLLLLLLLZ(nLETrackLJJJJI);
    }
}
