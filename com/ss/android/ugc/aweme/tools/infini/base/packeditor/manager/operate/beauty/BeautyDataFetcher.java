package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.beauty;

import X.C712260Rq1;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLELokiResourceProtocol;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLEStringFloatPair;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseFetcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class BeautyDataFetcher extends BaseFetcher<List<BeautyParams>> {
    public static List LIZIZ(NLESegmentComposerFilter nLESegmentComposerFilter) throws NumberFormatException {
        boolean z;
        float f;
        ArrayList arrayList = new ArrayList();
        ArrayList<NLEStringFloatPair> arrayListLJIILLIIL = nLESegmentComposerFilter.LJIILLIIL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJIILLIIL, "getEffectNodeKeyValuePairs(...)");
        Iterator<NLEStringFloatPair> it = arrayListLJIILLIIL.iterator();
        while (it.hasNext()) {
            NLEStringFloatPair next = it.next();
            String extra = next.getExtra("extra_beauty_default_value");
            Intrinsics.checkNotNull(extra);
            boolean z2 = false;
            if (extra.length() > 0) {
                z = true;
            } else {
                z = false;
            }
            NLELokiResourceProtocol nLELokiResourceProtocol = null;
            if (z) {
                f = Float.parseFloat(extra);
            } else {
                f = 0.0f;
            }
            BeautyParams beautyParams = new BeautyParams();
            String strLIZJ = next.LIZJ();
            Intrinsics.checkNotNullExpressionValue(strLIZJ, "getFirst(...)");
            beautyParams.setTag(new C712260Rq1(strLIZJ, next.LIZLLL(), f));
            String strLJ = nLESegmentComposerFilter.LIZJ().LJ();
            Intrinsics.checkNotNullExpressionValue(strLJ, "getResourceFile(...)");
            beautyParams.setResourcePath(strLJ);
            String extra2 = next.getExtra("extra_beauty_effect_id");
            Intrinsics.checkNotNull(extra2);
            if (extra2.length() > 0) {
                z2 = true;
            }
            if (!Boolean.valueOf(z2).booleanValue()) {
                long jNLELokiResourceProtocol_NLELokiResourceProtocolWithURS = NLEEditorJniJNI.NLELokiResourceProtocol_NLELokiResourceProtocolWithURS(nLESegmentComposerFilter.LIZJ().LJFF());
                if (jNLELokiResourceProtocol_NLELokiResourceProtocolWithURS != 0) {
                    nLELokiResourceProtocol = new NLELokiResourceProtocol(jNLELokiResourceProtocol_NLELokiResourceProtocolWithURS, true);
                }
                extra2 = nLELokiResourceProtocol.LIZJ();
                Intrinsics.checkNotNullExpressionValue(extra2, "getEffectId(...)");
            }
            beautyParams.setEffectId(extra2);
            arrayList.add(beautyParams);
        }
        return arrayList;
    }
}
