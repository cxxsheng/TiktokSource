package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter;

import X.C712910Rr4;
import X.C712930Rr6;
import X.C712940Rr7;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegmentItem;
import com.bytedance.ies.nle.editor_jni.NLEStringFloatPair;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseFetcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class NewFilterFetcher extends BaseFetcher<ArrayList<C712910Rr4>> {
    public static final /* synthetic */ int LIZ = 0;

    public final ArrayList<C712910Rr4> LIZIZ(NLEModel nleModel) {
        float fLIZLLL;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ArrayList<C712910Rr4> arrayList = new ArrayList<>();
        ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = nleModel.LJJJLL().LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
        Iterator<NLETrackSlot> it = arrayListLJJLIIIJLLLLLLLZ.iterator();
        while (it.hasNext()) {
            NLETrackSlot next = it.next();
            ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJLLLLLLLZ2 = next.LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getRefactoredComposerFilters(...)");
            Iterator<NLERefactoredComposerFilter> it2 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
            while (it2.hasNext()) {
                NLERefactoredComposerFilter next2 = it2.next();
                Intrinsics.checkNotNull(next2);
                FilterParamsNewType filterParamsNewTypeLIZ = C712930Rr6.LIZ(next2);
                ArrayList<NLERefactoredComposerSegmentItem> arrayListLIZLLL = next2.LJJJJ().LIZLLL();
                Intrinsics.checkNotNullExpressionValue(arrayListLIZLLL, "getRefactoredComposerSegmentItemLists(...)");
                Iterator<NLERefactoredComposerSegmentItem> it3 = arrayListLIZLLL.iterator();
                while (it3.hasNext()) {
                    NLERefactoredComposerSegmentItem next3 = it3.next();
                    C712910Rr4 c712910Rr4 = new C712910Rr4(filterParamsNewTypeLIZ, 2046);
                    c712910Rr4.LJ = next3.getResource().LJ();
                    String strLJFF = next3.getResource().LJFF();
                    Intrinsics.checkNotNullExpressionValue(strLJFF, "getResourceId(...)");
                    c712910Rr4.LJFF = C712940Rr7.LIZ(strLJFF);
                    c712910Rr4.LIZIZ = next.getUUID();
                    ArrayList<NLEStringFloatPair> arrayListLIZIZ = next3.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLIZIZ, "getAttributeLists(...)");
                    NLEStringFloatPair nLEStringFloatPair = (NLEStringFloatPair) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLIZIZ);
                    if (nLEStringFloatPair != null) {
                        fLIZLLL = nLEStringFloatPair.LIZLLL();
                    } else {
                        fLIZLLL = 0.8f;
                    }
                    c712910Rr4.LJIIIZ = fLIZLLL;
                    c712910Rr4.LIZJ = next3.LJ();
                    c712910Rr4.LIZLLL = next3.LIZLLL();
                    c712910Rr4.LJIIJ = next3.getExtra("adjustment");
                    arrayList.add(c712910Rr4);
                }
            }
        }
        return arrayList;
    }
}
