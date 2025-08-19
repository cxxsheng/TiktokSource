package com.ss.android.ugc.aweme.aigc.net;

import X.AbstractC420440GTv;
import X.C0T73;
import X.C0TZW;
import X.C1376360loN;
import X.C1376540lof;
import X.C1377720lqZ;
import X.C1I4T;
import X.C1ITR;
import X.C1ITV;
import X.C2301641EwJ;
import X.C745600T6l;
import X.C756210Tei;
import X.C969960bEt;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.aigc.manager.EditAigcExecutor;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.task.AigcTaskType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class EnhanceAlgorithmDagNet extends BaseAigcDagNet<C969960bEt> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(315));

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final String LIZLLL() {
        return AigcTaskType.ENHANCE_ALGORITHM.getUniqueName();
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final WaveNet LIZ(C1376360loN aigcTaskData) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        C1ITV shareData = (C1ITV) this.LIZ.getValue();
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        C1376540lof c1376540lof = aigcTaskData.LIZLLL.LIZIZ;
        shareData.getClass();
        Intrinsics.checkNotNullParameter(c1376540lof, "<set-?>");
        shareData.LIZIZ = c1376540lof;
        AbstractC420440GTv abstractC420440GTv = aigcTaskData.LIZJ;
        if (abstractC420440GTv != null) {
            C2301641EwJ c2301641EwJ = (C2301641EwJ) abstractC420440GTv;
            Intrinsics.checkNotNullParameter(c2301641EwJ, "<set-?>");
            shareData.LIZJ = c2301641EwJ;
            List<C1377720lqZ> list = aigcTaskData.LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((C1377720lqZ) it.next()).LIZ);
            }
            shareData.LIZ = arrayList;
            C745600T6l c745600T6l = aigcTaskData.LJ;
            Intrinsics.checkNotNullParameter(c745600T6l, "<set-?>");
            shareData.LJI = c745600T6l;
            WaveNode waveNode = new WaveNode("InitNode", AFLambdaS335S0000000_37.get$arr$(415));
            WaveNode waveNode2 = new WaveNode("LoadGeckoResourceNode", new ALambdaS883S0100000_52((C1ITV) this.LIZ.getValue(), 69));
            WaveNode waveNode3 = new WaveNode("PerformDynamicScriptNode", new ALambdaS883S0100000_52((C1ITV) this.LIZ.getValue(), 62));
            waveNode2.LIZ(waveNode);
            waveNode3.LIZ(waveNode2);
            C1I4T c1i4t = new C1I4T(LIZLLL(), (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNode}, 1));
            c1i4t.LIZJ(EditAigcExecutor.LIZJ());
            c1i4t.LIZLLL(EditAigcExecutor.LIZIZ());
            c1i4t.LIZIZ(EditAigcExecutor.LIZ());
            return c1i4t.LIZ();
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.aigc.model.task.AigcTaskEnhanceAlgorithmModel");
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final C0T73 LIZJ(C1376360loN aigcTaskData, final C1ITR<C969960bEt> c1itr) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        return new C0T73() { // from class: X.1ITL
            /* JADX WARN: Removed duplicated region for block: B:38:0x00e1 A[PHI: r1 r8
              0x00e1: PHI (r1v5 float) = (r1v4 float), (r1v8 float), (r1v8 float), (r1v8 float) binds: [B:41:0x00fc, B:33:0x00d3, B:35:0x00d9, B:37:0x00df] A[DONT_GENERATE, DONT_INLINE]
              0x00e1: PHI (r8v1 float) = (r8v0 float), (r8v3 float), (r8v3 float), (r8v3 float) binds: [B:41:0x00fc, B:33:0x00d3, B:35:0x00d9, B:37:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
            @Override // X.C0T73
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onEvent(X.AbstractC745520T6d r20) {
                /*
                    Method dump skipped, instructions count: 270
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1ITL.onEvent(X.0T6d):void");
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final C0TZW LIZIZ(C1376360loN aigcTaskData, C1ITR<C969960bEt> c1itr) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        return new C0TZW(CollectionsKt__CollectionsKt.arrayListOf(new C756210Tei("LoadGeckoResourceNode", 50), new C756210Tei("PerformDynamicScriptNode", 50)), new ALambdaS936S0100000_52(c1itr, (C1ITR<C969960bEt>) 105));
    }
}
