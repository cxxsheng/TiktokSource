package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter;

import X.C712910Rr4;
import X.C712930Rr6;
import X.C725320SQl;
import com.bytedance.ies.nle.editor_jni.NLELokiResourceProtocol;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegment;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegmentItem;
import com.bytedance.ies.nle.editor_jni.NLEResType;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLEStringFloatPair;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public abstract class BaseFilterOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZ(C725320SQl nleSession) {
        Intrinsics.checkNotNullParameter(nleSession, "nleSession");
        nleSession.LJIIJ().T0(536870912L);
    }

    public static void LJIIIZ(NLETrackSlot nLETrackSlot) {
        Intrinsics.checkNotNullParameter(nLETrackSlot, "<this>");
        ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJLLLLLLLZ = nLETrackSlot.LJJLIIIJLLLLLLLZ();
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
            nLETrackSlot.LJJLL((NLERefactoredComposerFilter) it2.next());
        }
    }

    public final void LJIIIIZZ(NLETrackSlot slot, C712910Rr4 params) {
        Intrinsics.checkNotNullParameter(slot, "slot");
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addFilterToSlot: resId: ");
        sb.append(params.LJFF);
        sb.append(" intensity: ");
        sb.append(params.LJIIIZ);
        sb.append(" path: ");
        sb.append(params.LJ);
        LJFF(StringBuilderCache.release(sb));
        String str = params.LJ;
        if (str == null) {
            str = "";
        }
        ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJLLLLLLLZ = slot.LJJLIIIJLLLLLLLZ();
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
        while (true) {
            NLEStringFloatPair nLEStringFloatPair = null;
            if (it2.hasNext()) {
                NLERefactoredComposerFilter nLERefactoredComposerFilter2 = (NLERefactoredComposerFilter) it2.next();
                ArrayList<NLERefactoredComposerSegmentItem> arrayListLIZLLL = nLERefactoredComposerFilter2.LJJJJ().LIZLLL();
                Intrinsics.checkNotNullExpressionValue(arrayListLIZLLL, "getRefactoredComposerSegmentItemLists(...)");
                Iterator<NLERefactoredComposerSegmentItem> it3 = arrayListLIZLLL.iterator();
                while (true) {
                    if (it3.hasNext()) {
                        NLERefactoredComposerSegmentItem next2 = it3.next();
                        if (Intrinsics.areEqual(next2.getResource().LJ(), str)) {
                            if (next2 != null) {
                                Pair pair = new Pair(nLERefactoredComposerFilter2, next2);
                                LJFF("update");
                                NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem = (NLERefactoredComposerSegmentItem) pair.getSecond();
                                Intrinsics.checkNotNullParameter(nLERefactoredComposerSegmentItem, "<this>");
                                ArrayList<NLEStringFloatPair> arrayListLIZIZ = nLERefactoredComposerSegmentItem.LIZIZ();
                                Intrinsics.checkNotNullExpressionValue(arrayListLIZIZ, "getAttributeLists(...)");
                                Iterator<NLEStringFloatPair> it4 = arrayListLIZIZ.iterator();
                                while (true) {
                                    if (!it4.hasNext()) {
                                        break;
                                    }
                                    NLEStringFloatPair next3 = it4.next();
                                    if (Intrinsics.areEqual(next3.LIZJ(), params.LJIIIIZZ)) {
                                        nLEStringFloatPair = next3;
                                        break;
                                    }
                                }
                                NLEStringFloatPair nLEStringFloatPair2 = nLEStringFloatPair;
                                if (nLEStringFloatPair2 != null) {
                                    nLEStringFloatPair2.LJFF(params.LJIIIZ);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
            } else {
                LJFF("add new");
                LJIIIZ(slot);
                NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem2 = new NLERefactoredComposerSegmentItem();
                NLEResourceNode nLEResourceNode = new NLEResourceNode();
                nLEResourceNode.LJIILL(new NLELokiResourceProtocol(params.LJFF).LIZIZ());
                nLEResourceNode.LJIJ(NLEResType.COMPOSER);
                nLEResourceNode.LJIILJJIL(params.LJ);
                nLEResourceNode.setExtra("ResId", params.LJFF);
                nLERefactoredComposerSegmentItem2.LJII(nLEResourceNode);
                nLERefactoredComposerSegmentItem2.LJIIIIZZ(-2L);
                nLERefactoredComposerSegmentItem2.LJFF(-2L);
                NLEStringFloatPair nLEStringFloatPair3 = new NLEStringFloatPair();
                nLEStringFloatPair3.LJ(params.LJIIIIZZ);
                nLEStringFloatPair3.LJFF(params.LJIIIZ);
                nLERefactoredComposerSegmentItem2.LIZ(nLEStringFloatPair3);
                NLERefactoredComposerFilter nLERefactoredComposerFilter3 = new NLERefactoredComposerFilter();
                NLERefactoredComposerSegment nLERefactoredComposerSegment = new NLERefactoredComposerSegment();
                nLERefactoredComposerSegment.LIZ(nLERefactoredComposerSegmentItem2);
                nLERefactoredComposerSegment.LJ();
                nLERefactoredComposerFilter3.LJJJJI(nLERefactoredComposerSegment);
                nLERefactoredComposerFilter3.setExtra("filter_type", params.LIZ.name());
                slot.LJJJJ(nLERefactoredComposerFilter3);
                return;
            }
        }
    }
}
