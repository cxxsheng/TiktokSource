package com.bytedance.ieslivestreamsdk.pipeline;

import X.C627060Obt;
import X.C627090Obw;
import X.C627210Oc8;
import com.GlobalProxyLancet;
import com.bytedance.ieslivestreamsdk.log.LiveStreamLogService;
import com.bytedance.live.pipenode.VeLivePipeNode;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.utils.NodeShare;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public class IESLiveBasePipeline {
    public final Map<String, VeLivePipeNode> LIZ;
    public final long LIZIZ;
    public final C627090Obw LIZJ;
    public final C627060Obt LIZLLL;
    public final String LJ;
    public final LiveStreamLogService LJFF;

    public final native void nativeAppendNode(long j, long j2);

    public final native long nativeCreateDefaultPipeline(String str);

    public final native String nativeGetAllPipelineNodesName(long j);

    public final native void nativeInsertBetweenByNodes(long j, long j2, long j3, long j4);

    public final native void nativeInsertNodeAfter(long j, long j2, long j3, String str);

    public final native void nativeInsertNodeBefore(long j, long j2, long j3, String str);

    public final native void nativeReleaseDefaultPipeline(long j);

    public final native void nativeRemoveNode(long j, long j2);

    public final native void nativeResetSdkParams(long j);

    public final native void nativeSetNodeName(long j, String str);

    public final native void nativeUnlinkAllNode(long j);

    public final native void nativeUpdateSdkparams(long j, String str);

    public final native void nativeUpdateSdkparamsByBundle(long j, String str);

    public final Map<String, String> LIZ() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : ((LinkedHashMap) this.LIZ).entrySet()) {
            String name = ((VeLivePipeNode) entry.getValue()).getName();
            Intrinsics.checkNotNullExpressionValue(name, "it.value.name");
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(((VeLivePipeNode) entry.getValue()).nodeLogInfo());
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "it.value.nodeLogInfo().toString()");
            linkedHashMap.put(name, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
        return linkedHashMap;
    }

    public final void LIZJ(VeLivePipeNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        if (((LinkedHashMap) this.LIZ).get(C627210Oc8.LIZ(node)) == null) {
            this.LIZ.put(C627210Oc8.LIZ(node), node);
        }
    }

    public final void LIZIZ(VeLivePipeNode node) {
        Intrinsics.checkNotNullParameter(node, "node");
        String strLIZ = C627210Oc8.LIZ(node);
        if (((LinkedHashMap) this.LIZ).get(strLIZ) == null) {
            this.LIZ.put(strLIZ, node);
            nativeAppendNode(this.LIZIZ, node.getNativeNode());
            LiveStreamLogService liveStreamLogService = this.LJFF;
            if (liveStreamLogService != null) {
                liveStreamLogService.onEvent("livesdk_pipeline_append", MapsKt__MapsKt.mapOf(TuplesKt.to("node_name", strLIZ), TuplesKt.to("all_pipelines", nativeGetAllPipelineNodesName(this.LIZIZ))));
            }
        }
    }

    public IESLiveBasePipeline(LiveStreamBuilder builder, C627060Obt listenerManager, String sdkParams, LiveStreamLogService liveStreamLogService) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(listenerManager, "listenerManager");
        Intrinsics.checkNotNullParameter(sdkParams, "sdkParams");
        this.LIZLLL = listenerManager;
        this.LJ = sdkParams;
        this.LJFF = liveStreamLogService;
        this.LIZ = new LinkedHashMap();
        this.LIZIZ = nativeCreateDefaultPipeline(sdkParams);
        liveStreamLogService.onEvent("livesdk_pipeline_create", MapsKt__MapsKt.emptyMap());
        C627090Obw c627090Obw = new C627090Obw(builder, listenerManager, new NodeShare());
        c627090Obw.LIZJ = liveStreamLogService;
        this.LIZJ = c627090Obw;
        liveStreamLogService.b = this;
    }
}
