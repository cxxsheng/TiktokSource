package com.ss.android.ugc.aweme.aigc.net;

import X.AbstractC420440GTv;
import X.C0T73;
import X.C0TZW;
import X.C0U2L;
import X.C1376360loN;
import X.C1376500lob;
import X.C1376530loe;
import X.C1376540lof;
import X.C1377720lqZ;
import X.C1I4T;
import X.C1ITR;
import X.C1ITU;
import X.C420450GTw;
import X.C745600T6l;
import X.C756210Tei;
import X.C969960bEt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.aigc.manager.EditAigcExecutor;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.task.AigcTaskType;
import com.ss.android.ugc.aweme.utils.FileUtils;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS350S0000000_52;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class EnhanceAipDagNet extends BaseAigcDagNet<C969960bEt> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(314));

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final String LIZLLL() {
        return AigcTaskType.ENHANCE_AIP.getUniqueName();
    }

    public final C1ITU LJ() {
        return (C1ITU) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final WaveNet LIZ(C1376360loN aigcTaskData) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        C1ITU shareData = LJ();
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        C1376540lof c1376540lof = aigcTaskData.LIZLLL.LIZIZ;
        shareData.getClass();
        Intrinsics.checkNotNullParameter(c1376540lof, "<set-?>");
        shareData.LIZLLL = c1376540lof;
        C1376500lob c1376500lob = aigcTaskData.LIZLLL.LIZJ;
        Intrinsics.checkNotNullParameter(c1376500lob, "<set-?>");
        shareData.LJ = c1376500lob;
        C1376530loe c1376530loe = aigcTaskData.LIZLLL.LIZ;
        Intrinsics.checkNotNullParameter(c1376530loe, "<set-?>");
        shareData.LJFF = c1376530loe;
        AbstractC420440GTv abstractC420440GTv = aigcTaskData.LIZJ;
        if (abstractC420440GTv != null) {
            C420450GTw c420450GTw = (C420450GTw) abstractC420440GTv;
            Intrinsics.checkNotNullParameter(c420450GTw, "<set-?>");
            shareData.LJI = c420450GTw;
            C1377720lqZ c1377720lqZ = (C1377720lqZ) CollectionsKt___CollectionsKt.firstOrNull((List) aigcTaskData.LIZIZ);
            if (c1377720lqZ != null) {
                String str = c1377720lqZ.LIZ;
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                shareData.LIZ = str;
                String str2 = c1377720lqZ.LJFF;
                Intrinsics.checkNotNullParameter(str2, "<set-?>");
                shareData.LIZIZ = str2;
                String str3 = c1377720lqZ.LIZLLL;
                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                shareData.LIZJ = str3;
            }
            String strLIZIZ = shareData.LIZIZ();
            String strLIZJ = C0U2L.LIZJ(strLIZIZ);
            if (strLIZJ != null) {
                shareData.LIZJ = strLIZJ;
            }
            String strLIZIZ2 = C0U2L.LIZIZ(strLIZIZ);
            if (strLIZIZ2 != null && FileUtils.LIZ(strLIZIZ2)) {
                shareData.LIZIZ = strLIZIZ2;
            }
            C745600T6l c745600T6l = aigcTaskData.LJ;
            Intrinsics.checkNotNullParameter(c745600T6l, "<set-?>");
            shareData.LJIIJ = c745600T6l;
            WaveNode waveNode = new WaveNode("InitNode", AFLambdaS335S0000000_37.get$arr$(414));
            WaveNode waveNode2 = new WaveNode("CompressResourceNode", new ALambdaS883S0100000_52(LJ(), 57));
            WaveNode waveNode3 = new WaveNode("UploadResourceNode", new ALambdaS868S0100000_37(LJ(), 274));
            WaveNode waveNode4 = new WaveNode("SyncRequestResultNode", new ALambdaS840S0100000_9(LJ(), 28));
            WaveNode waveNode5 = new WaveNode("DownloadResourceNode", new ALambdaS840S0100000_9(LJ(), 33));
            waveNode2.LIZ(waveNode);
            waveNode3.LIZ(waveNode2);
            waveNode4.LIZ(waveNode3);
            waveNode5.LIZ(waveNode4);
            C1I4T c1i4t = new C1I4T(LIZLLL(), (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNode}, 1));
            c1i4t.LIZJ(EditAigcExecutor.LIZJ());
            c1i4t.LIZLLL(EditAigcExecutor.LIZIZ());
            c1i4t.LIZIZ(EditAigcExecutor.LIZ());
            return c1i4t.LIZ();
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.aigc.model.task.AigcTaskEnhanceAipModel");
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final C0T73 LIZJ(C1376360loN aigcTaskData, final C1ITR<C969960bEt> c1itr) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        return new C0T73() { // from class: X.1ITN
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
                C1ITU c1ituLJ = this.LIZ.LJ();
                c1ituLJ.getClass();
                c1itr2.LIZ(new C969960bEt(new C969990bEw(new C1993807kj(c1ituLJ.LJIIIZ))));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final C0TZW LIZIZ(C1376360loN aigcTaskData, C1ITR<C969960bEt> c1itr) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        return new C0TZW(CollectionsKt__CollectionsKt.arrayListOf(new C756210Tei("CompressResourceNode", 20), new C756210Tei("UploadResourceNode", 30), new C756210Tei("SyncRequestResultNode", 30), new C756210Tei("DownloadResourceNode", 20), new C756210Tei("WaitAllReadyNode", 0)), new ALambdaS936S0100000_52(c1itr, (C1ITR<C969960bEt>) 101));
    }
}
