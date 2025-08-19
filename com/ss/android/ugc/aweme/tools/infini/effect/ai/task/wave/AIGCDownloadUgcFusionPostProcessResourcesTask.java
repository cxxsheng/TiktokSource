package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C400900Fgz;
import X.C409130FuG;
import X.C416440GEl;
import X.C417920GKd;
import X.C422870GbK;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.aigc.AigcUgcFusionMainConfig;
import com.ss.android.ugc.aweme.shortvideo.editmodel.UGCFusionPostProcessResource;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCDownloadUgcFusionPostProcessResourcesTask extends AbstractC753930Tb2 {
    public final Function2<String, C0R93, Boolean> a;
    public final C400900Fgz b;
    public final C409130FuG c;
    public final String d;

    public final void LIZLLL(Effect effect, C0R93 c0r93) {
        this.c.LIZ.invoke(0, effect, null);
        c0r93.LIZIZ(null, false);
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        UGCFusionPostProcessResource uGCFusionPostProcessResource;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (this.a.invoke(this.d, nodeCallback).booleanValue()) {
            C417920GKd.LJII("skip download ugc effect");
            return;
        }
        List<UGCFusionPostProcessResource> list = this.b.LIZ;
        if (AigcUgcFusionMainConfig.LIZ()) {
            if (list != null && (uGCFusionPostProcessResource = (UGCFusionPostProcessResource) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
                if (Intrinsics.areEqual(uGCFusionPostProcessResource.getType(), "tmpl") && StringExtKt.isNotNullOrEmpty(uGCFusionPostProcessResource.getId())) {
                    int i = C422870GbK.LIZ;
                    String id = uGCFusionPostProcessResource.getId();
                    Intrinsics.checkNotNull(id);
                    C422870GbK.LIZ(id, new ALambdaS482S0200000_9(this, nodeCallback, 230), new ALambdaS482S0200000_9(this, nodeCallback, 231));
                    return;
                }
                String value = C416440GEl.LIZIZ.getValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("don't supported postProcess resource type: ");
                sb.append(uGCFusionPostProcessResource);
                C417920GKd.LJI(value, StringBuilderCache.release(sb));
                LIZLLL(null, nodeCallback);
                return;
            }
            LIZLLL(null, nodeCallback);
            return;
        }
        LIZLLL(null, nodeCallback);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AIGCDownloadUgcFusionPostProcessResourcesTask(Function2<? super String, ? super C0R93, Boolean> checkSkipNode, C400900Fgz input, C409130FuG output) {
        Intrinsics.checkNotNullParameter(checkSkipNode, "checkSkipNode");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = checkSkipNode;
        this.b = input;
        this.c = output;
        this.d = "[download ugc effect]";
    }
}
