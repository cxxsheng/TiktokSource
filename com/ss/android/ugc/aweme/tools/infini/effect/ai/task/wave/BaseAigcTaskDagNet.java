package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave;

import X.C0GG0;
import X.C0GG2;
import X.C0GGE;
import X.C0T73;
import X.C1212670hYM;
import X.C1532070prW;
import X.C1I41;
import X.C1I4T;
import X.C1I4U;
import X.C2381321I3r;
import X.C416530GEu;
import X.C416810GFw;
import X.C416820GFx;
import X.C416840GFz;
import X.C417920GKd;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.wave.core.WaveInternalException;
import com.bytedance.wave.core.WaveNet;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave.executor.AigcTaskExecutor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.ALambdaS577S0200000_52;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public abstract class BaseAigcTaskDagNet {
    public BaseAigcTaskDagNet() {
        C2381321I3r.LIZ = new C1I41() { // from class: com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave.BaseAigcTaskDagNet.1
            @Override // X.C1I41
            public final void log(String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
            }

            @Override // X.C1I41
            public final void LIZ(WaveInternalException e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C1532070prW.LIZIZ(new ALambdaS577S0200000_52(e, this, 16));
            }
        };
    }

    public final void LIZ(C416820GFx aigcTaskData, final C0GGE callback) {
        String taskId;
        Intrinsics.checkNotNullParameter(aigcTaskData, "aigcTaskData");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final AigcTaskDagNet aigcTaskDagNet = (AigcTaskDagNet) this;
        C416810GFw shareData = aigcTaskDagNet.LIZIZ();
        Intrinsics.checkNotNullParameter(shareData, "shareData");
        shareData.LIZ = aigcTaskData.LIZ;
        String str = aigcTaskData.LIZIZ;
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        shareData.LIZIZ = str;
        C0GG2 c0gg2 = aigcTaskData.LIZLLL;
        Intrinsics.checkNotNullParameter(c0gg2, "<set-?>");
        shareData.LIZLLL = c0gg2;
        shareData.LIZJ = aigcTaskData.LIZJ;
        AigcProcessTaskInfoResponse aigcProcessTaskInfoResponse = aigcTaskData.LJ;
        shareData.LJ = aigcProcessTaskInfoResponse;
        shareData.LJFF.setQueryResponse(aigcProcessTaskInfoResponse);
        C416530GEu c416530GEu = aigcTaskData.LJFF;
        Intrinsics.checkNotNullParameter(c416530GEu, "<set-?>");
        shareData.LJII = c416530GEu;
        C0GG2 c0gg22 = aigcTaskDagNet.LIZIZ().LIZLLL;
        C416840GFz c416840GFz = C416840GFz.LIZ;
        if (!CollectionsKt__CollectionsKt.listOf((Object[]) new C0GG2[]{C0GG0.LIZ, new C0GG2() { // from class: X.0GG1
        }, c416840GFz}).contains(c0gg22)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[init tag error]: ");
            sb.append(c0gg22);
            C417920GKd.LJII(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[wave task][init tag error]: ");
            sb2.append(c0gg22);
            C1212670hYM.LIZIZ(StringBuilderCache.release(sb2));
        }
        AICreationTaskInfo aICreationTaskInfo = aigcTaskDagNet.LIZIZ().LIZJ;
        if (aigcTaskDagNet.LIZIZ().LIZ == -1 || ((!Intrinsics.areEqual(aigcTaskDagNet.LIZIZ().LIZLLL, c416840GFz) && aigcTaskDagNet.LIZIZ().LIZIZ.length() == 0) || aICreationTaskInfo == null || (taskId = aICreationTaskInfo.getTaskId()) == null || taskId.length() == 0)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[params error]: scene:");
            sb3.append(aigcTaskDagNet.LIZIZ().LIZ);
            sb3.append(" querySource:");
            sb3.append(aigcTaskDagNet.LIZIZ().LIZIZ);
            sb3.append(", taskInfo: ");
            sb3.append(aICreationTaskInfo);
            C417920GKd.LJII(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[wave task][params error] taskInfo error: ");
            sb4.append(aICreationTaskInfo);
            C1212670hYM.LIZIZ(StringBuilderCache.release(sb4));
        }
        WaveNode waveNode = new WaveNode("InitNode", AFLambdaS305S0000000_9.get$arr$(773));
        WaveNode waveNode2 = new WaveNode("QueryNode", new ALambdaS840S0100000_9(aigcTaskDagNet.LIZIZ(), 452));
        WaveNode waveNode3 = new WaveNode("DownloadResourceNode", new ALambdaS840S0100000_9(aigcTaskDagNet.LIZIZ(), 448));
        WaveNode waveNode4 = new WaveNode("DownloadRawImageListNode", new ALambdaS840S0100000_9(aigcTaskDagNet.LIZIZ(), 447));
        WaveNode waveNode5 = new WaveNode("DownloadUgcEffectNode", new ALambdaS840S0100000_9(aigcTaskDagNet.LIZIZ(), 450));
        WaveNode waveNode6 = new WaveNode("DownloadUgcEffectNode", new ALambdaS840S0100000_9(aigcTaskDagNet.LIZIZ(), 451));
        WaveNode waveNode7 = new WaveNode("DownloadEffectNode", new ALambdaS840S0100000_9(aigcTaskDagNet.LIZIZ(), 445));
        WaveNode waveNode8 = new WaveNode("DownloadStaticCovertNode", new ALambdaS840S0100000_9(aigcTaskDagNet.LIZIZ(), 449));
        WaveNode waveNode9 = new WaveNode("DownloadLoraPicNode", new ALambdaS840S0100000_9(aigcTaskDagNet.LIZIZ(), 446));
        WaveNode waveNode10 = new WaveNode("UpdateTaskInfoNode", new ALambdaS840S0100000_9(aigcTaskDagNet.LIZIZ(), 454));
        WaveNode waveNode11 = new WaveNode("UpdateAIDraftNode", new ALambdaS840S0100000_9(aigcTaskDagNet.LIZIZ(), 453));
        aigcTaskDagNet.LIZIZ();
        WaveNode waveNode12 = new WaveNode("WaitAllFinishNode", AFLambdaS305S0000000_9.get$arr$(774));
        waveNode2.LIZ(waveNode);
        waveNode3.LIZ(waveNode2);
        waveNode5.LIZ(waveNode2);
        waveNode6.LIZ(waveNode2);
        waveNode4.LIZ(waveNode2);
        waveNode7.LIZ(waveNode5);
        waveNode8.LIZ(waveNode7);
        waveNode9.LIZ(waveNode7);
        waveNode10.LIZ(waveNode3, waveNode5, waveNode7, waveNode8, waveNode4);
        waveNode11.LIZ(waveNode10, waveNode9, waveNode6);
        waveNode12.LIZ(waveNode2, waveNode3, waveNode5, waveNode7, waveNode8, waveNode4, waveNode10, waveNode9, waveNode11);
        C1I4T c1i4t = new C1I4T("AigcTaskDagNet", (WaveNode[]) Arrays.copyOf(new WaveNode[]{waveNode}, 1));
        c1i4t.LIZJ((C1I4U) AigcTaskExecutor.LIZJ.getValue());
        c1i4t.LIZLLL((C1I4U) AigcTaskExecutor.LIZ.getValue());
        c1i4t.LIZIZ((C1I4U) AigcTaskExecutor.LIZIZ.getValue());
        List<Object> list = c1i4t.LIZ;
        AICreationTaskInfo aICreationTaskInfo2 = aigcTaskDagNet.LIZIZ().LIZJ;
        if (aICreationTaskInfo2 != null) {
            ((ArrayList) list).add(aICreationTaskInfo2);
        }
        WaveNet net2 = c1i4t.LIZ();
        Intrinsics.checkNotNullParameter(net2, "net");
        net2.LIZ(new C0T73() { // from class: X.0GGD
            @Override // X.C0T73
            public void onEvent(AbstractC745520T6d event) {
                Intrinsics.checkNotNullParameter(event, "event");
                Object obj = event.LIZ;
                aigcTaskDagNet.getClass();
                if (!Intrinsics.areEqual(obj, "AigcTaskDagNet")) {
                    return;
                }
                if (event instanceof C0T6Z) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    aigcTaskDagNet.getClass();
                    sb5.append("AigcTaskDagNet");
                    sb5.append(" onFailed, errorCode: ");
                    C0T6Z c0t6z = (C0T6Z) event;
                    sb5.append(c0t6z.LIZLLL.getCode());
                    sb5.append(", errorMsg: ");
                    sb5.append(c0t6z.LIZLLL.getT().getMessage());
                    C417920GKd.LJII(StringBuilderCache.release(sb5));
                    C0GGE c0gge = callback;
                    c0t6z.LIZLLL.getCode();
                    AICreationTaskInfo aICreationTaskInfo3 = aigcTaskDagNet.LIZIZ().LIZJ;
                    Intrinsics.checkNotNull(aICreationTaskInfo3);
                    c0gge.LIZIZ(aICreationTaskInfo3, aigcTaskDagNet.LIZIZ().LJFF, c0t6z.LIZLLL);
                    return;
                }
                if (!(event instanceof C0T6V)) {
                    return;
                }
                C0GGE c0gge2 = callback;
                AICreationTaskInfo aICreationTaskInfo4 = aigcTaskDagNet.LIZIZ().LIZJ;
                Intrinsics.checkNotNull(aICreationTaskInfo4);
                c0gge2.LIZ(aICreationTaskInfo4, aigcTaskDagNet.LIZIZ().LJFF);
            }
        });
        net2.LJII();
    }
}
