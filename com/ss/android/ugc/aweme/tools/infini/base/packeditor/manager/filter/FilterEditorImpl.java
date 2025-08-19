package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter;

import X.C712910Rr4;
import X.C712920Rr5;
import X.C712930Rr6;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegment;
import com.bytedance.ies.nle.editor_jni.NLERefactoredComposerSegmentItem;
import com.bytedance.ies.nle.editor_jni.NLEResourceNode;
import com.bytedance.ies.nle.editor_jni.NLEStringFloatPair;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.ApplyAllFilterOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterUpdateWithSlotOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterVisibleOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.NewFilterFetcher;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.RemoveAllFilterOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.RemoveFilterBySlotOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class FilterEditorImpl implements IFilterEditor {
    public Function1<? super BaseOperation, Unit> LIZ;
    public final ArrayList<C712910Rr4> LIZIZ = new ArrayList<>();

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor
    public final List<C712910Rr4> LJJIIJZLJL() {
        return this.LIZIZ;
    }

    public final Function1<BaseOperation, Unit> LLJILJIL() {
        Function1 function1 = this.LIZ;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor
    public final void LLIIJI() {
        this.LIZIZ.clear();
        LLJILJIL().invoke(new RemoveAllFilterOperation());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor
    public final void LJJJIL(List<C712910Rr4> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ.clear();
        this.LIZIZ.addAll(params);
        LLJILJIL().invoke(new ApplyAllFilterOperation(params));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor
    public final void LJFF(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        this.LIZIZ.clear();
        Iterator<C712910Rr4> it = new NewFilterFetcher().LIZIZ(nleModel).iterator();
        while (it.hasNext()) {
            C712910Rr4 next = it.next();
            if (C712920Rr5.LIZ[next.LIZ.ordinal()] == 1) {
                this.LIZIZ.add(next);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor
    public final void LJLJJLL(C712910Rr4 params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Iterator<C712910Rr4> it = this.LIZIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C712910Rr4 next = it.next();
            if (Intrinsics.areEqual(next.LIZIZ, params.LIZIZ)) {
                if (next != null) {
                    this.LIZIZ.remove(next);
                }
            }
        }
        this.LIZIZ.add(params);
        LLJILJIL().invoke(new FilterUpdateWithSlotOperation(params));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor
    public final Float LJLLLLLL(String id) {
        C712910Rr4 next;
        Intrinsics.checkNotNullParameter(id, "id");
        Iterator<C712910Rr4> it = this.LIZIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZIZ, id)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C712910Rr4 c712910Rr4 = next;
        if (c712910Rr4 == null) {
            return null;
        }
        return Float.valueOf(c712910Rr4.LJIIIZ);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor
    public final void LL(String slotId) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Iterator<C712910Rr4> it = this.LIZIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C712910Rr4 next = it.next();
            if (Intrinsics.areEqual(next.LIZIZ, slotId)) {
                if (next != null) {
                    this.LIZIZ.remove(next);
                }
            }
        }
        LLJILJIL().invoke(new RemoveFilterBySlotOperation(slotId));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor
    public void LJJJJ(String clipId, boolean z) {
        Intrinsics.checkNotNullParameter(clipId, "clipId");
        LLJILJIL().invoke(new FilterVisibleOperation(z, clipId));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IFilterEditor
    public final boolean LJJL(NLETrackSlot pre, NLETrackSlot nLETrackSlot) {
        NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem;
        NLERefactoredComposerSegmentItem nLERefactoredComposerSegmentItem2;
        String strLJFF;
        String strLJFF2;
        String strLJ;
        String strLJ2;
        Float fValueOf;
        NLERefactoredComposerSegment nLERefactoredComposerSegmentLJJJJ;
        ArrayList<NLERefactoredComposerSegmentItem> arrayListLIZLLL;
        NLERefactoredComposerSegment nLERefactoredComposerSegmentLJJJJ2;
        ArrayList<NLERefactoredComposerSegmentItem> arrayListLIZLLL2;
        Intrinsics.checkNotNullParameter(pre, "pre");
        Intrinsics.checkNotNullParameter(nLETrackSlot, "new");
        if (pre.LJJLIIIJLLLLLLLZ() == null && nLETrackSlot.LJJLIIIJLLLLLLLZ() == null) {
            return false;
        }
        if (pre.LJJLIIIJLLLLLLLZ() == null || nLETrackSlot.LJJLIIIJLLLLLLLZ() == null) {
            return true;
        }
        ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJLLLLLLLZ = pre.LJJLIIIJLLLLLLLZ();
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
        ArrayList<NLERefactoredComposerFilter> arrayListLJJLIIIJLLLLLLLZ2 = nLETrackSlot.LJJLIIIJLLLLLLLZ();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ2, "getRefactoredComposerFilters(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<NLERefactoredComposerFilter> it2 = arrayListLJJLIIIJLLLLLLLZ2.iterator();
        while (it2.hasNext()) {
            NLERefactoredComposerFilter next2 = it2.next();
            NLERefactoredComposerFilter nLERefactoredComposerFilter2 = next2;
            Intrinsics.checkNotNull(nLERefactoredComposerFilter2);
            if (C712930Rr6.LIZ(nLERefactoredComposerFilter2) == FilterParamsNewType.COLOR) {
                arrayList2.add(next2);
            }
        }
        if (arrayList.isEmpty() && arrayList2.isEmpty()) {
            return false;
        }
        if (arrayList.size() != arrayList2.size()) {
            return true;
        }
        NLERefactoredComposerFilter nLERefactoredComposerFilter3 = (NLERefactoredComposerFilter) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        Float fValueOf2 = null;
        if (nLERefactoredComposerFilter3 != null && (nLERefactoredComposerSegmentLJJJJ2 = nLERefactoredComposerFilter3.LJJJJ()) != null && (arrayListLIZLLL2 = nLERefactoredComposerSegmentLJJJJ2.LIZLLL()) != null) {
            nLERefactoredComposerSegmentItem = (NLERefactoredComposerSegmentItem) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLIZLLL2);
        } else {
            nLERefactoredComposerSegmentItem = null;
        }
        NLERefactoredComposerFilter nLERefactoredComposerFilter4 = (NLERefactoredComposerFilter) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList2);
        if (nLERefactoredComposerFilter4 != null && (nLERefactoredComposerSegmentLJJJJ = nLERefactoredComposerFilter4.LJJJJ()) != null && (arrayListLIZLLL = nLERefactoredComposerSegmentLJJJJ.LIZLLL()) != null) {
            nLERefactoredComposerSegmentItem2 = (NLERefactoredComposerSegmentItem) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLIZLLL);
        } else {
            nLERefactoredComposerSegmentItem2 = null;
        }
        if (nLERefactoredComposerSegmentItem == null) {
            if (nLERefactoredComposerSegmentItem2 != null) {
                return true;
            }
        } else if (nLERefactoredComposerSegmentItem2 != null) {
            NLEResourceNode resource = nLERefactoredComposerSegmentItem.getResource();
            if (resource != null) {
                strLJFF = resource.LJFF();
            } else {
                strLJFF = null;
            }
            NLEResourceNode resource2 = nLERefactoredComposerSegmentItem2.getResource();
            if (resource2 != null) {
                strLJFF2 = resource2.LJFF();
            } else {
                strLJFF2 = null;
            }
            if (Intrinsics.areEqual(strLJFF, strLJFF2)) {
                NLEResourceNode resource3 = nLERefactoredComposerSegmentItem.getResource();
                if (resource3 != null) {
                    strLJ = resource3.LJ();
                } else {
                    strLJ = null;
                }
                NLEResourceNode resource4 = nLERefactoredComposerSegmentItem2.getResource();
                if (resource4 != null) {
                    strLJ2 = resource4.LJ();
                } else {
                    strLJ2 = null;
                }
                if (Intrinsics.areEqual(strLJ, strLJ2)) {
                    ArrayList<NLEStringFloatPair> arrayListLIZIZ = nLERefactoredComposerSegmentItem.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLIZIZ, "getAttributeLists(...)");
                    NLEStringFloatPair nLEStringFloatPair = (NLEStringFloatPair) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLIZIZ);
                    if (nLEStringFloatPair != null) {
                        fValueOf = Float.valueOf(nLEStringFloatPair.LIZLLL());
                    } else {
                        fValueOf = null;
                    }
                    ArrayList<NLEStringFloatPair> arrayListLIZIZ2 = nLERefactoredComposerSegmentItem2.LIZIZ();
                    Intrinsics.checkNotNullExpressionValue(arrayListLIZIZ2, "getAttributeLists(...)");
                    NLEStringFloatPair nLEStringFloatPair2 = (NLEStringFloatPair) CollectionsKt___CollectionsKt.firstOrNull((List) arrayListLIZIZ2);
                    if (nLEStringFloatPair2 != null) {
                        fValueOf2 = Float.valueOf(nLEStringFloatPair2.LIZLLL());
                    }
                    if (!Intrinsics.areEqual(fValueOf, fValueOf2)) {
                        return true;
                    }
                } else {
                    return true;
                }
            } else {
                return true;
            }
        } else {
            return true;
        }
        return false;
    }
}
