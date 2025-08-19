package com.ss.android.ugc.aweme.aigc.net;

import X.AbstractC420440GTv;
import X.C0T73;
import X.C0TZW;
import X.C0U2L;
import X.C1376350loM;
import X.C1376360loN;
import X.C1376500lob;
import X.C1376530loe;
import X.C1376540lof;
import X.C1377720lqZ;
import X.C1I4T;
import X.C1ITR;
import X.C1ITS;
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
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class EraseResultDagNet extends BaseAigcDagNet<C969960bEt> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS350S0000000_52.get$arr$(316));

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final String LIZLLL() {
        return AigcTaskType.ERASE_RESULT.getUniqueName();
    }

    public final C1ITS LJ() {
        return (C1ITS) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final WaveNet LIZ(C1376360loN aigcTaskData) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        C1ITS shareData = LJ();
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        C1376540lof c1376540lof = aigcTaskData.LIZLLL.LIZIZ;
        shareData.getClass();
        Intrinsics.checkNotNullParameter(c1376540lof, "<set-?>");
        shareData.LJFF = c1376540lof;
        C1376530loe c1376530loe = aigcTaskData.LIZLLL.LIZ;
        Intrinsics.checkNotNullParameter(c1376530loe, "<set-?>");
        shareData.LJI = c1376530loe;
        C1376500lob c1376500lob = aigcTaskData.LIZLLL.LIZJ;
        Intrinsics.checkNotNullParameter(c1376500lob, "<set-?>");
        shareData.LJII = c1376500lob;
        AbstractC420440GTv abstractC420440GTv = aigcTaskData.LIZJ;
        if (abstractC420440GTv != null) {
            C1376350loM c1376350loM = (C1376350loM) abstractC420440GTv;
            Intrinsics.checkNotNullParameter(c1376350loM, "<set-?>");
            shareData.LJIIIIZZ = c1376350loM;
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
            C1377720lqZ c1377720lqZ2 = (C1377720lqZ) CollectionsKt___CollectionsKt.getOrNull(aigcTaskData.LIZIZ, 1);
            if (c1377720lqZ2 != null) {
                String str4 = c1377720lqZ2.LIZ;
                Intrinsics.checkNotNullParameter(str4, "<set-?>");
                shareData.LIZLLL = str4;
                String str5 = c1377720lqZ2.LIZLLL;
                Intrinsics.checkNotNullParameter(str5, "<set-?>");
                shareData.LJ = str5;
            }
            String strLIZ = shareData.LIZ();
            String strLIZJ = C0U2L.LIZJ(strLIZ);
            if (strLIZJ != null) {
                shareData.LIZJ = strLIZJ;
            }
            String strLIZIZ = C0U2L.LIZIZ(strLIZ);
            if (strLIZIZ != null && FileUtils.LIZ(strLIZIZ)) {
                shareData.LIZIZ = strLIZIZ;
            }
            C745600T6l c745600T6l = aigcTaskData.LJ;
            Intrinsics.checkNotNullParameter(c745600T6l, "<set-?>");
            shareData.LJIILL = c745600T6l;
            WaveNode waveNode = new WaveNode("InitNode", AFLambdaS335S0000000_37.get$arr$(416));
            WaveNode waveNode2 = new WaveNode("CompressResourceNode", new ALambdaS883S0100000_52(LJ(), 77));
            WaveNode waveNode3 = new WaveNode("UploadResourceNode", new ALambdaS868S0100000_37(LJ(), 276));
            WaveNode waveNode4 = new WaveNode("SyncRequestResultNode", new ALambdaS840S0100000_9(LJ(), 38));
            WaveNode waveNode5 = new WaveNode("DownloadResourceNode", new ALambdaS840S0100000_9(LJ(), 37));
            WaveNode waveNode6 = new WaveNode("LocalCompileNode", new ALambdaS883S0100000_52(LJ(), 73));
            WaveNode waveNode7 = new WaveNode("CheckSecurityNode", new ALambdaS840S0100000_9(LJ(), 40));
            WaveNode waveNode8 = new WaveNode("WaitAllReadyNode", new ALambdaS882S0100000_51(this, 212));
            waveNode2.LIZ(waveNode);
            waveNode3.LIZ(waveNode2);
            waveNode4.LIZ(waveNode3);
            waveNode7.LIZ(waveNode4);
            waveNode5.LIZ(waveNode4);
            waveNode6.LIZ(waveNode5);
            waveNode8.LIZ(waveNode7);
            waveNode8.LIZ(waveNode6);
            C1I4T c1i4t = new C1I4T(LIZLLL(), (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNode}, 1));
            c1i4t.LIZJ(EditAigcExecutor.LIZJ());
            c1i4t.LIZLLL(EditAigcExecutor.LIZIZ());
            c1i4t.LIZIZ(EditAigcExecutor.LIZ());
            return c1i4t.LIZ();
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.shortvideo.aigc.model.task.AigcTaskEraseModel");
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final C0T73 LIZJ(C1376360loN aigcTaskData, final C1ITR<C969960bEt> c1itr) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        return new C0T73() { // from class: X.1ITQ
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
                C1ITS c1itsLJ = this.LIZ.LJ();
                c1itsLJ.getClass();
                c1itr2.LIZ(new C969960bEt(new C970010bEy(new C1375870lna(c1itsLJ.LJIIIIZZ.LJ.getWidth(), c1itsLJ.LJIIIIZZ.LJ.getHeight(), c1itsLJ.LJIILIIL, c1itsLJ.LJIILJJIL, 112))));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final C0TZW LIZIZ(C1376360loN aigcTaskData, C1ITR<C969960bEt> c1itr) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        return new C0TZW(CollectionsKt__CollectionsKt.arrayListOf(new C756210Tei("CompressResourceNode", 20), new C756210Tei("UploadResourceNode", 20), new C756210Tei("SyncRequestResultNode", 20), new C756210Tei("DownloadResourceNode", 10), new C756210Tei("LocalCompileNode", 10), new C756210Tei("CheckSecurityNode", 20), new C756210Tei("WaitAllReadyNode", 0)), new ALambdaS936S0100000_52(c1itr, (C1ITR<C969960bEt>) 107));
    }
}
