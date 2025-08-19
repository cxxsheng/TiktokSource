package com.ss.android.ugc.asve.editor.nlepro.operate.filter;

import X.AbstractC712450RqK;
import X.C712290Rq4;
import com.bytedance.ies.nle.editor_jni.NLESegmentComposerFilter;
import com.bytedance.ies.nle.editor_jni.NLEStringFloatPair;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class FilterUpdateOperation extends AbstractC712450RqK {
    public final FilterParams LIZIZ;

    public FilterUpdateOperation(FilterParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZIZ = params;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" 0.init ");
        sb.append(params);
        LJFF(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0094 A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.bytedance.ies.nle.editor_jni.NLETrack] */
    @Override // X.AbstractC712450RqK
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(com.bytedance.ies.nle.editor_jni.NLEEditor r16) {
        /*
            Method dump skipped, instructions count: 778
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.asve.editor.nlepro.operate.filter.FilterUpdateOperation.LIZJ(com.bytedance.ies.nle.editor_jni.NLEEditor):void");
    }

    public static void LJII(NLESegmentComposerFilter filter, C712290Rq4 node) {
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
    }
}
