package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C2268221DjV;
import X.C409590Fv0;
import X.C416830GFy;
import X.C417920GKd;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.ALambdaS585S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCQueryTask extends AbstractC753930Tb2 {
    public final Function2<String, C0R93, Boolean> a;
    public final C416830GFy b;
    public final C409590Fv0 c;
    public final String d;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (this.a.invoke(this.d, nodeCallback).booleanValue()) {
            C417920GKd.LJII("skip query node");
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
                    C2268221DjV.LIZ().LJIIIIZZ().LIZIZ().LJ(this.b.LIZ, aICreationTaskInfo.getTaskId(), aICreationTaskInfo.getAigcType(), new ALambdaS585S0200000_9(this, nodeCallback, 20), new ALambdaS482S0200000_9(this, nodeCallback, 232));
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AIGCQueryTask(Function2<? super String, ? super C0R93, Boolean> checkSkipNode, C416830GFy input, C409590Fv0 output) {
        Intrinsics.checkNotNullParameter(checkSkipNode, "checkSkipNode");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = checkSkipNode;
        this.b = input;
        this.c = output;
        this.d = "[query]";
    }
}
