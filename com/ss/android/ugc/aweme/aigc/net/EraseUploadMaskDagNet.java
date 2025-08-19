package com.ss.android.ugc.aweme.aigc.net;

import X.C0T73;
import X.C0TZW;
import X.C0U2L;
import X.C1376360loN;
import X.C1376530loe;
import X.C1377720lqZ;
import X.C1882030yxy;
import X.C1I4T;
import X.C1ITR;
import X.C756210Tei;
import X.C969960bEt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.aigc.manager.EditAigcExecutor;
import com.ss.android.ugc.aweme.shortvideo.aigc.model.task.AigcTaskType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.ALambdaS936S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class EraseUploadMaskDagNet extends BaseAigcDagNet<C969960bEt> {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(418));

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final String LIZLLL() {
        return AigcTaskType.ERASE_UPLOAD_MASK.getUniqueName();
    }

    public final C1882030yxy LJ() {
        return (C1882030yxy) this.LIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final WaveNet LIZ(C1376360loN aigcTaskData) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        C1882030yxy shareData = LJ();
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        C1376530loe c1376530loe = aigcTaskData.LIZLLL.LIZ;
        shareData.getClass();
        Intrinsics.checkNotNullParameter(c1376530loe, "<set-?>");
        shareData.LIZJ = c1376530loe;
        C1377720lqZ c1377720lqZ = (C1377720lqZ) CollectionsKt___CollectionsKt.firstOrNull((List) aigcTaskData.LIZIZ);
        if (c1377720lqZ != null) {
            String str = c1377720lqZ.LIZ;
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            shareData.LIZ = str;
            String str2 = c1377720lqZ.LIZLLL;
            Intrinsics.checkNotNullParameter(str2, "<set-?>");
            shareData.LIZIZ = str2;
        }
        String strLIZJ = C0U2L.LIZJ(shareData.LIZ);
        if (strLIZJ != null) {
            shareData.LIZIZ = strLIZJ;
        }
        WaveNode waveNode = new WaveNode("InitNode", AFLambdaS335S0000000_37.get$arr$(417));
        new WaveNode("UploadResourceNode", new ALambdaS868S0100000_37(this, 279)).LIZ(waveNode);
        C1I4T c1i4t = new C1I4T(LIZLLL(), (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNode}, 1));
        c1i4t.LIZJ(EditAigcExecutor.LIZJ());
        c1i4t.LIZLLL(EditAigcExecutor.LIZIZ());
        c1i4t.LIZIZ(EditAigcExecutor.LIZ());
        return c1i4t.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final C0T73 LIZJ(C1376360loN aigcTaskData, final C1ITR<C969960bEt> c1itr) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        return new C0T73() { // from class: X.1ITM
            @Override // X.C0T73
            public void onEvent(AbstractC745520T6d event) {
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
                    C1ITR<C969960bEt> c1itr2 = c1itr;
                    if (c1itr2 != null) {
                        int code = c0t6z.LIZLLL.getCode();
                        String message = c0t6z.LIZLLL.getT().getMessage();
                        if (message == null) {
                            message = "";
                        }
                        c1itr2.onFail(code, message);
                        return;
                    }
                    return;
                }
                if (!(event instanceof C0T6V)) {
                    return;
                }
                C1882030yxy c1882030yxyLJ = this.LIZ.LJ();
                c1882030yxyLJ.getClass();
                C714450RtY c714450RtY = new C714450RtY(c1882030yxyLJ.LIZ, c1882030yxyLJ.LIZIZ, 12);
                String cacheKey = this.LIZ.LJ().LIZ;
                Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
                String secUid = C2268221DjV.LIZ().getAccountService().getCurUser().getSecUid();
                ConcurrentHashMap<String, C714450RtY> concurrentHashMap = C0U2L.LJ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(secUid);
                sb2.append(cacheKey);
                concurrentHashMap.put(StringBuilderCache.release(sb2), c714450RtY);
                C1ITR<C969960bEt> c1itr3 = c1itr;
                if (c1itr3 == null) {
                    return;
                }
                c1itr3.LIZ(new C969960bEt(new InterfaceC970000bEx(c714450RtY) { // from class: X.0bEu
                    public final C714450RtY LIZ;

                    public final int hashCode() {
                        return Objects.hash(this.LIZ);
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("IAigcCoreRet$EraseUploadMaskRet:%s", this.LIZ);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c714450RtY, "result");
                        this.LIZ = c714450RtY;
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (!(obj instanceof C969970bEu)) {
                            return false;
                        }
                        return CheckNpe.checkEqual(new Object[]{((C969970bEu) obj).LIZ}, new Object[]{this.LIZ});
                    }
                }));
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.aigc.net.BaseAigcDagNet
    public final C0TZW LIZIZ(C1376360loN aigcTaskData, C1ITR<C969960bEt> c1itr) {
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        return new C0TZW(CollectionsKt__CollectionsKt.arrayListOf(new C756210Tei("UploadResourceNode", 100)), new ALambdaS936S0100000_52(c1itr, (C1ITR<C969960bEt>) 108));
    }
}
