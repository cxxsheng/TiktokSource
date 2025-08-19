package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.beauty;

import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BeautyAddOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
        if (nLETrackLJJJLL != null) {
            ArrayList<NLEFilter> arrayListLJJLI = nLETrackLJJJLL.LJJLI();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLI, "getFilters(...)");
            Iterator<NLEFilter> it = arrayListLJJLI.iterator();
            while (it.hasNext()) {
                NLESegmentComposerFilter nLESegmentComposerFilterLJIILL = NLESegmentComposerFilter.LJIILL(it.next().LJJJJ());
                if (nLESegmentComposerFilterLJIILL != null) {
                    nLESegmentComposerFilterLJIILL.LIZJ().LJFF();
                    throw null;
                }
            }
            new NLEFilter();
            new NLESegmentComposerFilter();
            new NLEResourceNode().LJIJ(NLEResType.BEAUTY);
            throw null;
        }
    }
}
