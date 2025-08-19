package com.ss.android.ugc.aweme.feed.danmaku.ultra.compat;

import X.C0XAI;
import X.C0XAQ;
import com.bytedance.common.ultra.danmaku.features.IDanmakuGuideFeature;
import com.bytedance.common.ultra.danmaku.model.IDanmakuItem;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes14.dex */
public final class DanmakuGuideGenerator implements IDanmakuGuideFeature.Generator {
    public final Function0<C0XAI> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public DanmakuGuideGenerator(Function0<? extends C0XAI> modelProvider) {
        Intrinsics.checkNotNullParameter(modelProvider, "modelProvider");
        this.LIZ = modelProvider;
    }

    public static final void LIZ(List list, Ref.IntRef intRef, C0XAQ c0xaq) {
        Iterator it = list.iterator();
        int i = 0;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (((IDanmakuItem) it.next()).getShowTime() >= c0xaq.getShowTime()) {
                if (i >= 0) {
                    list.add(i, c0xaq);
                }
            } else {
                i++;
            }
        }
        list.add(c0xaq);
        intRef.element++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02fb  */
    /* JADX WARN: Type inference failed for: r10v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r10v1, types: [java.lang.Iterable, java.util.List] */
    /* JADX WARN: Type inference failed for: r10v2, types: [java.util.ArrayList] */
    @Override // com.bytedance.common.ultra.danmaku.features.IDanmakuGuideFeature.Generator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int generateGuideDanmakus(long r38, long r40, java.util.List<com.bytedance.common.ultra.danmaku.model.IDanmakuItem> r42) {
        /*
            Method dump skipped, instructions count: 966
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.danmaku.ultra.compat.DanmakuGuideGenerator.generateGuideDanmakus(long, long, java.util.List):int");
    }
}
