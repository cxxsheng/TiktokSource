package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.beauty;

import com.bytedance.ies.nle.editor_jni.NLEFilter;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.beauty.BeautyClearOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.beauty.BeautyDataFetcher;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.beauty.BeautyParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.beauty.BeautyResetOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.beauty.BeautyUpdateOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes10.dex */
public class NLEBeautyEditorImpl implements INLEBeautyEditor {
    public Function1<? super BaseOperation, Unit> LIZ;
    public final List<BeautyParams> LIZIZ = new ArrayList();

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.beauty.INLEBeautyEditor
    public final List<BeautyParams> LJJLIIIJJI() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.beauty.INLEBeautyEditor
    public final void LJJLIIIJL() {
        ((ArrayList) this.LIZIZ).clear();
        Function1<? super BaseOperation, Unit> function1 = this.LIZ;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
            function1 = null;
        }
        function1.invoke(new BeautyClearOperation());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.beauty.INLEBeautyEditor
    public final void LJJZ() {
        Function1<? super BaseOperation, Unit> function1 = this.LIZ;
        if (function1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
            function1 = null;
        }
        function1.invoke(new BeautyResetOperation());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor
    public final void LJFF(NLEModel nleModel) {
        ArrayList<NLEFilter> arrayListLJJLI;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        ((ArrayList) this.LIZIZ).clear();
        List<BeautyParams> list = this.LIZIZ;
        new BeautyDataFetcher();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        NLETrack nLETrackLJJJLL = nleModel.LJJJLL();
        if (nLETrackLJJJLL != null && (arrayListLJJLI = nLETrackLJJJLL.LJJLI()) != null) {
            ArrayList arrayList3 = new ArrayList();
            Iterator<NLEFilter> it = arrayListLJJLI.iterator();
            while (it.hasNext()) {
                NLEFilter next = it.next();
                if (Intrinsics.areEqual(next.getExtra("extra_filter_type"), "filter_type_infini_beauty")) {
                    arrayList3.add(next);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                NLEFilter nLEFilter = (NLEFilter) it2.next();
                NLESegmentComposerFilter nLESegmentComposerFilterLJIILL = NLESegmentComposerFilter.LJIILL(nLEFilter.LJJJJ());
                if (nLESegmentComposerFilterLJIILL != null) {
                    Intrinsics.checkNotNull(nLEFilter);
                    arrayList2.addAll(BeautyDataFetcher.LIZIZ(nLESegmentComposerFilterLJIILL));
                }
            }
        }
        arrayList.addAll(arrayList2);
        ArrayList arrayList4 = new ArrayList();
        ArrayList<NLETrack> arrayListLJJLIIIJL = nleModel.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        ArrayList arrayList5 = new ArrayList();
        Iterator<NLETrack> it3 = arrayListLJJLIIIJL.iterator();
        while (it3.hasNext()) {
            ArrayList<NLETrackSlot> arrayListLJJLIIIJLLLLLLLZ = it3.next().LJJLIIIJLLLLLLLZ();
            Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJLLLLLLLZ, "getSlots(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList5, arrayListLJJLIIIJLLLLLLLZ);
        }
        ArrayList arrayList6 = new ArrayList();
        Iterator it4 = arrayList5.iterator();
        while (it4.hasNext()) {
            Object next2 = it4.next();
            if (Intrinsics.areEqual(((NLENode) next2).getExtra("extra_filter_type"), "filter_type_infini_beauty")) {
                arrayList6.add(next2);
            }
        }
        Iterator it5 = arrayList6.iterator();
        while (it5.hasNext()) {
            NLETrackSlot nLETrackSlot = (NLETrackSlot) it5.next();
            NLESegmentComposerFilter nLESegmentComposerFilterLJIILL2 = NLESegmentComposerFilter.LJIILL(nLETrackSlot.LJJLIIIJILLIZJL());
            if (nLESegmentComposerFilterLJIILL2 != null) {
                Intrinsics.checkNotNull(nLETrackSlot);
                arrayList4.addAll(BeautyDataFetcher.LIZIZ(nLESegmentComposerFilterLJIILL2));
            }
        }
        arrayList.addAll(arrayList4);
        ((ArrayList) list).addAll(arrayList);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.beauty.INLEBeautyEditor
    public final void LJJIJ(List<BeautyParams> oldParamsList, List<BeautyParams> newParamsList) {
        Function1<? super BaseOperation, Unit> function1;
        Object next;
        Intrinsics.checkNotNullParameter(oldParamsList, "oldParamsList");
        Intrinsics.checkNotNullParameter(newParamsList, "newParamsList");
        Iterator<T> it = oldParamsList.iterator();
        while (true) {
            function1 = null;
            if (!it.hasNext()) {
                break;
            }
            BeautyParams beautyParams = (BeautyParams) it.next();
            ArrayList arrayList = (ArrayList) this.LIZIZ;
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (it2.hasNext()) {
                    Object next2 = it2.next();
                    BeautyParams beautyParams2 = (BeautyParams) next2;
                    if (Intrinsics.areEqual(beautyParams2.getEffectId(), beautyParams.getEffectId()) && Intrinsics.areEqual(beautyParams2.getTag().LIZ, beautyParams.getTag().LIZ)) {
                        function1 = next2;
                        break;
                    }
                }
            }
            TypeIntrinsics.asMutableCollection(arrayList).remove(function1);
        }
        for (BeautyParams beautyParams3 : newParamsList) {
            ArrayList arrayList2 = (ArrayList) this.LIZIZ;
            Iterator it3 = arrayList2.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    BeautyParams beautyParams4 = (BeautyParams) next;
                    if (!Intrinsics.areEqual(beautyParams4.getEffectId(), beautyParams3.getEffectId()) || !Intrinsics.areEqual(beautyParams4.getTag().LIZ, beautyParams3.getTag().LIZ)) {
                    }
                } else {
                    next = null;
                    break;
                }
            }
            TypeIntrinsics.asMutableCollection(arrayList2).remove(next);
            ((ArrayList) this.LIZIZ).add(beautyParams3);
        }
        Function1<? super BaseOperation, Unit> function12 = this.LIZ;
        if (function12 != null) {
            function1 = function12;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
        }
        function1.invoke(new BeautyUpdateOperation(oldParamsList, newParamsList));
    }
}
