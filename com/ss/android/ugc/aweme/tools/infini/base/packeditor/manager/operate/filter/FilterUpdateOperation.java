package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter;

import X.C712320Rq7;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLEStringFloatPair;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;

/* loaded from: classes10.dex */
public final class FilterUpdateOperation extends BaseOperation {
    public final FilterParams LIZLLL;

    public FilterUpdateOperation(FilterParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v0, types: [T, com.bytedance.ies.nle.editor_jni.NLETrack] */
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.ies.nle.editor_jni.NLEModel r16) {
        /*
            Method dump skipped, instructions count: 771
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterUpdateOperation.LIZJ(com.bytedance.ies.nle.editor_jni.NLEModel):void");
    }

    public final void LJIIIIZZ(NLESegmentComposerFilter filter, C712320Rq7 node) {
        Intrinsics.checkNotNullParameter(filter, "filter");
        Intrinsics.checkNotNullParameter(node, "node");
        String[] strArr = new String[1];
        String str = node.LIZ;
        if (str == null) {
            str = "";
        }
        strArr[0] = str;
        filter.LJIJJ(CollectionsKt__CollectionsKt.arrayListOf(strArr));
        for (Map.Entry<String, Float> entry : node.LIZIZ.entrySet()) {
            String key = entry.getKey();
            float fFloatValue = entry.getValue().floatValue();
            ArrayList<NLEStringFloatPair> arrayListLJIILLIIL = filter.LJIILLIIL();
            if (arrayListLJIILLIIL != null) {
                Iterator<NLEStringFloatPair> it = arrayListLJIILLIIL.iterator();
                while (it.hasNext()) {
                    NLEStringFloatPair next = it.next();
                    if (Intrinsics.areEqual(next.LIZJ(), key)) {
                        next.LJFF(fFloatValue);
                        break;
                    }
                }
            }
            NLEStringFloatPair nLEStringFloatPair = new NLEStringFloatPair();
            nLEStringFloatPair.LJ(key);
            nLEStringFloatPair.LJFF(fFloatValue);
            filter.LJIILIIL(nLEStringFloatPair);
        }
        if (this.LIZLLL.LIZLLL) {
            filter.LJIJJLI();
            filter.LJIL(((Number) new PropertyReference0Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterUpdateOperation$updateSlot$2
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return 1;
                }
            }.get()).intValue());
        }
    }
}
