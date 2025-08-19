package com.bytedance.locallife.tempo2.helper;

import X.C1869320ydT;
import X.C1869390yda;
import android.util.Pair;
import com.bytedance.locallife.tempo2.log.LogMonitor;
import com.bytedance.locallife.tempo2.node.StretchNode;
import com.bytedance.locallife.tempo2.view.holder.NodeHolder;
import com.bytedance.locallife.tempo2.view.holder.NodeViewHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.yoga.YogaNode;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.lang.ref.Reference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS868S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class YogaErrorRecorder {
    public final Map<YogaNode, C1869320ydT> LIZ = new ConcurrentHashMap();

    public final void LIZIZ() {
        Object obj;
        NodeHolder nodeHolder;
        StretchNode stretchNode;
        C1869390yda.LIZ("YogaErrorLog", new ALambdaS868S0100000_37(this, 241));
        for (Map.Entry entry : ((ConcurrentHashMap) this.LIZ).entrySet()) {
            YogaNode yogaNode = (YogaNode) entry.getKey();
            C1869320ydT c1869320ydT = (C1869320ydT) entry.getValue();
            Reference reference = (Reference) yogaNode.getData();
            String id = null;
            if (reference != null) {
                obj = reference.get();
            } else {
                obj = null;
            }
            if (obj instanceof NodeViewHolder) {
                nodeHolder = (NodeHolder) obj;
            } else {
                nodeHolder = null;
            }
            LogMonitor logMonitor = c1869320ydT.LJIIIIZZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("nodeId:");
            if (nodeHolder != null && (stretchNode = nodeHolder.LJII) != null) {
                id = stretchNode.getId();
            }
            sb.append(id);
            logMonitor.logError("yoga", -520, StringBuilderCache.release(sb), new Pair[0]);
        }
        ((ConcurrentHashMap) this.LIZ).clear();
    }

    public final void LIZJ(YogaNode yogaNode) {
        Intrinsics.checkNotNullParameter(yogaNode, "yogaNode");
        if (((ConcurrentHashMap) this.LIZ).remove(yogaNode) != null) {
            C1869390yda.LIZ("YogaErrorLog", new ALambdaS868S0100000_37(yogaNode, 242));
        }
    }

    public final void LIZ(YogaNode yogaNode, C1869320ydT c1869320ydT) {
        if (yogaNode != null && c1869320ydT != null) {
            C1869390yda.LIZ("YogaErrorLog", new ALambdaS868S0100000_37(yogaNode, ReportExperiment.MASK_REPORT));
            ((ConcurrentHashMap) this.LIZ).put(yogaNode, c1869320ydT);
        }
    }
}
