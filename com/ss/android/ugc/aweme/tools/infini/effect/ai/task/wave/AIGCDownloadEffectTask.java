package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave;

import X.AbstractC753930Tb2;
import X.C0GE0;
import X.C0R93;
import X.C0T42;
import X.C1G59;
import X.C409110FuE;
import X.C416420GEj;
import X.C417920GKd;
import com.ss.android.ugc.aweme.aicreation.AICreationEffectDownloader;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS5S1200100_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCDownloadEffectTask extends AbstractC753930Tb2 {
    public final Function2<String, C0R93, Boolean> a;
    public final C416420GEj b;
    public final C409110FuE c;
    public final String d;

    public final void LIZLLL(Effect effect, C0R93 c0r93) {
        this.c.LIZ.invoke(0, effect, null);
        c0r93.LIZIZ(null, false);
    }

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (this.a.invoke(this.d, nodeCallback).booleanValue()) {
            C417920GKd.LJII("skip download effect node");
            return;
        }
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof AICreationTaskInfo) {
                if (next != null) {
                    AICreationTaskInfo aICreationTaskInfo = (AICreationTaskInfo) next;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    String str = this.b.LIZ;
                    Effect effect = aICreationTaskInfo.LJIIL;
                    if (effect != null && Intrinsics.areEqual(effect.getEffectId(), str)) {
                        Effect effect2 = aICreationTaskInfo.LJIIL;
                        Intrinsics.checkNotNull(effect2);
                        LIZLLL(effect2, nodeCallback);
                        return;
                    } else if (str != null && str.length() != 0) {
                        AICreationEffectDownloader.LIZ.LIZJ(str, new ALambdaS5S1200100_9(str, jCurrentTimeMillis, this, nodeCallback, 1), new ALambdaS5S1200100_9(str, jCurrentTimeMillis, this, nodeCallback, 2));
                        return;
                    } else {
                        C1G59.LJII(C0GE0.LIZIZ, "aigc_unify", "download effect but effect id is null");
                        LIZLLL(null, nodeCallback);
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AIGCDownloadEffectTask(Function2<? super String, ? super C0R93, Boolean> checkSkipNode, C416420GEj input, C409110FuE output) {
        Intrinsics.checkNotNullParameter(checkSkipNode, "checkSkipNode");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = checkSkipNode;
        this.b = input;
        this.c = output;
        this.d = "[download effect]";
    }
}
