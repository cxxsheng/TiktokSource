package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter;

import X.C712910Rr4;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment.SlotAdjustmentRemoveOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment.SlotAdjustmentUpdateOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.adjustment.SlotAdjustmentVisibleOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.NewFilterFetcher;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AdjustmentEditorImpl implements IAdjustmentEditor {
    public Function1<? super BaseOperation, Unit> LIZ;
    public final ConcurrentHashMap<String, List<C712910Rr4>> LIZIZ = new ConcurrentHashMap<>();
    public boolean LIZJ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor
    public final ConcurrentHashMap<String, List<C712910Rr4>> LJJLIIIJLJLI() {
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

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor
    public final void LJJJ() {
        this.LIZIZ.clear();
        LLJILJIL().invoke(new SlotAdjustmentRemoveOperation(null));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor
    public final void LJJJJLI(boolean z) {
        if (z == this.LIZJ) {
            return;
        }
        this.LIZJ = z;
        LLJILJIL().invoke(new SlotAdjustmentVisibleOperation(z, null));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor
    public final void LJFF(NLEModel nleModel) {
        String str;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        this.LIZIZ.clear();
        Iterator<C712910Rr4> it = new NewFilterFetcher().LIZIZ(nleModel).iterator();
        while (it.hasNext()) {
            C712910Rr4 next = it.next();
            if (next.LIZ == FilterParamsNewType.ADJUSTMENT && (str = next.LIZIZ) != null) {
                Intrinsics.checkNotNull(str);
                LLJILJILJ(str, next);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor
    public final void LJIL(String slotId) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        List<C712910Rr4> list = this.LIZIZ.get(slotId);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((C712910Rr4) it.next()).LJIIIZ = 0.0f;
            }
        }
        LLJILJIL().invoke(new SlotAdjustmentRemoveOperation(slotId));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor
    public final void LJJLIIIJILLIZJL(C712910Rr4 filterParams) {
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
        ArrayList arrayList = new ArrayList();
        Set<String> setKeySet = this.LIZIZ.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            arrayList.add(C712910Rr4.LIZ(filterParams, (String) it.next()));
        }
        LLJILJIL().invoke(new SlotAdjustmentUpdateOperation(null, filterParams));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor
    public final List<C712910Rr4> LJJLIL(String slotId) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        List<C712910Rr4> list = this.LIZIZ.get(slotId);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                it.next();
            }
        }
        List<C712910Rr4> list2 = this.LIZIZ.get(slotId);
        if (list2 == null) {
            return new ArrayList();
        }
        return list2;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor
    public final void LJLL(String str, boolean z) {
        if (str == null || z == this.LIZJ) {
            return;
        }
        this.LIZJ = z;
        LLJILJIL().invoke(new SlotAdjustmentVisibleOperation(z, str));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor
    public final void LLIIIZ(String slotId, C712910Rr4 filterParams) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
        LLJILJILJ(slotId, C712910Rr4.LIZ(filterParams, slotId));
        LLJILJIL().invoke(new SlotAdjustmentUpdateOperation(slotId, filterParams));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor
    public final void LLILLL(List<String> slotId, C712910Rr4 filterParams) {
        Intrinsics.checkNotNullParameter(slotId, "slotId");
        Intrinsics.checkNotNullParameter(filterParams, "filterParams");
        ArrayList arrayList = new ArrayList();
        for (String str : slotId) {
            C712910Rr4 c712910Rr4LIZ = C712910Rr4.LIZ(filterParams, str);
            arrayList.add(c712910Rr4LIZ);
            LLJILJILJ(str, c712910Rr4LIZ);
        }
        LLJILJIL().invoke(new SlotAdjustmentUpdateOperation(null, filterParams));
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003d  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007b A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLJILJILJ(java.lang.String r5, X.C712910Rr4 r6) {
        /*
            r4 = this;
            java.lang.String r0 = "slotId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "filter"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<X.0Rr4>> r0 = r4.LIZIZ
            boolean r0 = r0.containsKey(r5)
            if (r0 != 0) goto L1c
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<X.0Rr4>> r1 = r4.LIZIZ
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.put(r5, r0)
        L1c:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<X.0Rr4>> r0 = r4.LIZIZ
            java.lang.Object r3 = r0.get(r5)
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L63
            boolean r0 = r3 instanceof java.util.Collection
            if (r0 == 0) goto L7d
            r0 = r3
            java.util.Collection r0 = (java.util.Collection) r0
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L7d
        L33:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<X.0Rr4>> r0 = r4.LIZIZ
            java.lang.Object r0 = r0.get(r5)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L40
            r0.add(r6)
        L40:
            java.util.Iterator r3 = r3.iterator()
        L44:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L7b
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0Rr4 r0 = (X.C712910Rr4) r0
            java.lang.String r1 = r0.LJFF
            java.lang.String r0 = r6.LJFF
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L44
        L5b:
            X.0Rr4 r2 = (X.C712910Rr4) r2
            if (r2 == 0) goto L63
            float r0 = r6.LJIIIZ
            r2.LJIIIZ = r0
        L63:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<X.0Rr4>> r0 = r4.LIZIZ
            java.lang.Object r0 = r0.get(r5)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L98
            java.util.Iterator r1 = r0.iterator()
        L71:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L98
            r1.next()
            goto L71
        L7b:
            r2 = 0
            goto L5b
        L7d:
            java.util.Iterator r2 = r3.iterator()
        L81:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L33
            java.lang.Object r0 = r2.next()
            X.0Rr4 r0 = (X.C712910Rr4) r0
            java.lang.String r1 = r6.LJFF
            java.lang.String r0 = r0.LJFF
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L81
            goto L40
        L98:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.AdjustmentEditorImpl.LLJILJILJ(java.lang.String, X.0Rr4):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0157  */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.IAdjustmentEditor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LLILZIL(com.bytedance.ies.nle.editor_jni.NLETrackSlot r14, com.bytedance.ies.nle.editor_jni.NLETrackSlot r15) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter.AdjustmentEditorImpl.LLILZIL(com.bytedance.ies.nle.editor_jni.NLETrackSlot, com.bytedance.ies.nle.editor_jni.NLETrackSlot):boolean");
    }
}
