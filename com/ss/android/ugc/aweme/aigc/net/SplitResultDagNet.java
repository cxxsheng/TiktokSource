package com.ss.android.ugc.aweme.aigc.net;

import X.AbstractC420440GTv;
import X.C0T73;
import X.C0TZW;
import X.C0U2L;
import X.C1376360loN;
import X.C1376540lof;
import X.C1376990lpO;
import X.C1377720lqZ;
import X.C1I4T;
import X.C1ITR;
import X.C420430GTu;
import X.C745600T6l;
import X.C756210Tei;
import X.C969960bEt;
import android.util.Size;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.aigc.manager.EditAigcExecutor;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.task.AigcTaskType;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS534S0200000_9;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class SplitResultDagNet extends BaseAigcDagNet<C969960bEt> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(163));

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final String LIZLLL() {
        return AigcTaskType.SPLIT_RESULT.getUniqueName();
    }

    public final C1376990lpO LJ() {
        return (C1376990lpO) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final WaveNet LIZ(C1376360loN aigcTaskData) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        C1376990lpO shareData = LJ();
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        C1376540lof c1376540lof = aigcTaskData.LIZLLL.LIZIZ;
        shareData.getClass();
        Intrinsics.checkNotNullParameter(c1376540lof, "<set-?>");
        shareData.LIZJ = c1376540lof;
        C1377720lqZ c1377720lqZ = (C1377720lqZ) CollectionsKt___CollectionsKt.firstOrNull((List) aigcTaskData.LIZIZ);
        if (c1377720lqZ != null) {
            String str = c1377720lqZ.LIZ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            shareData.LIZ = str;
            String str2 = c1377720lqZ.LJFF;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            shareData.LIZIZ = str2;
        }
        String strLIZIZ = C0U2L.LIZIZ(C0U2L.LIZ(shareData.LIZ, shareData.LIZJ.LIZIZ));
        if (strLIZIZ != null && FileUtils.LIZ(strLIZIZ)) {
            shareData.LIZIZ = strLIZIZ;
        }
        AbstractC420440GTv abstractC420440GTv = aigcTaskData.LIZJ;
        if (abstractC420440GTv != null) {
            C420430GTu c420430GTu = (C420430GTu) abstractC420440GTv;
            Intrinsics.checkNotNullParameter(c420430GTu, "<set-?>");
            shareData.LIZLLL = c420430GTu;
            C745600T6l c745600T6l = aigcTaskData.LJ;
            Intrinsics.checkNotNullParameter(c745600T6l, "<set-?>");
            shareData.LJI = c745600T6l;
            WaveNode waveNode = new WaveNode("InitNode", AFLambdaS335S0000000_37.get$arr$(420));
            WaveNode waveNode2 = new WaveNode("CompressResourceNode", new ALambdaS883S0100000_52(LJ(), 83));
            WaveNode waveNode3 = new WaveNode("RequestSplitNode", new ALambdaS534S0200000_9(LJ(), this, 8));
            waveNode2.LIZ(waveNode);
            waveNode3.LIZ(waveNode2);
            C1I4T c1i4t = new C1I4T(LIZLLL(), (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNode}, 1));
            c1i4t.LIZJ(EditAigcExecutor.LIZJ());
            c1i4t.LIZLLL(EditAigcExecutor.LIZIZ());
            c1i4t.LIZIZ(EditAigcExecutor.LIZ());
            return c1i4t.LIZ();
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.aigc.model.task.AigcTaskSplitModel");
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final C0T73 LIZJ(C1376360loN aigcTaskData, final C1ITR<C969960bEt> c1itr) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        return new C0T73() { // from class: X.1ITP
            @Override // X.C0T73
            public void onEvent(AbstractC745520T6d event) {
                C1ITR<C969960bEt> c1itr2;
                Intrinsics.checkNotNullParameter(event, "event");
                if (!Intrinsics.areEqual(event.LIZ, this.LIZ.LIZLLL())) {
                    return;
                }
                if (event instanceof C0T6Z) {
                    String strLIZLLL = this.LIZ.LIZLLL();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFailed, errorCode: ");
                    C0T6Z c0t6z = (C0T6Z) event;
                    sb.append(c0t6z.LIZLLL.getCode());
                    sb.append(", errorMsg: ");
                    sb.append(c0t6z.LIZLLL.getT().getMessage());
                    C0RLB.LIZ(strLIZLLL, StringBuilderCache.release(sb));
                    C1ITR<C969960bEt> c1itr3 = c1itr;
                    if (c1itr3 != null) {
                        int code = c0t6z.LIZLLL.getCode();
                        String message = c0t6z.LIZLLL.getT().getMessage();
                        if (message == null) {
                            message = "";
                        }
                        c1itr3.onFail(code, message);
                        return;
                    }
                    return;
                }
                if (!(event instanceof C0T6V) || (c1itr2 = c1itr) == null) {
                    return;
                }
                C1376990lpO c1376990lpOLJ = this.LIZ.LJ();
                c1376990lpOLJ.getClass();
                c1itr2.LIZ(new C969960bEt(new C970020bEz(new C1375900lnd(new Size(c1376990lpOLJ.LJ.getWidth(), c1376990lpOLJ.LJ.getHeight()), c1376990lpOLJ.LJFF, "", false, new HashMap()))));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final C0TZW LIZIZ(C1376360loN aigcTaskData, C1ITR<C969960bEt> c1itr) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        return new C0TZW(CollectionsKt__CollectionsKt.arrayListOf(new C756210Tei("CompressResourceNode", 25), new C756210Tei("RequestSplitNode", 75)), new ALambdaS936S0100000_52(c1itr, (C1ITR<C969960bEt>) 112));
    }
}
