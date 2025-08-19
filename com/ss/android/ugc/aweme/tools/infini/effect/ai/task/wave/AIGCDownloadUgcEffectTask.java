package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C409150FuI;
import X.C416430GEk;
import X.C417920GKd;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS5S1200100_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCDownloadUgcEffectTask extends AbstractC753930Tb2 {
    public final Function2<String, C0R93, Boolean> a;
    public final C416430GEk b;
    public final C409150FuI c;
    public final String d;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (this.a.invoke(this.d, nodeCallback).booleanValue()) {
            C417920GKd.LJII("skip download ugc effect");
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = this.b.LIZ;
        AICreationEffectDownloader.LIZ.LIZJ(str, new ALambdaS5S1200100_9(str, jCurrentTimeMillis, this, nodeCallback, 3), new ALambdaS5S1200100_9(str, jCurrentTimeMillis, this, nodeCallback, 4));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AIGCDownloadUgcEffectTask(Function2<? super String, ? super C0R93, Boolean> checkSkipNode, C416430GEk input, C409150FuI output) {
        Intrinsics.checkNotNullParameter(checkSkipNode, "checkSkipNode");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = checkSkipNode;
        this.b = input;
        this.c = output;
        this.d = "[download ugc effect]";
    }
}
