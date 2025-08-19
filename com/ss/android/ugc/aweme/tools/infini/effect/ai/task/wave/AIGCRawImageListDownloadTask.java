package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave;

import X.AbstractC753930Tb2;
import X.C0GFD;
import X.C0GFF;
import X.C0GHL;
import X.C0R93;
import X.C0T42;
import X.C2268221DjV;
import X.C409570Fuy;
import X.C416520GEt;
import X.C417920GKd;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS138S1200000_9;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AIGCRawImageListDownloadTask extends AbstractC753930Tb2 {
    public final Function2<String, C0R93, Boolean> a;
    public final C416520GEt b;
    public final C409570Fuy c;
    public final String d;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (this.a.invoke(this.d, nodeCallback).booleanValue()) {
            C417920GKd.LJII("skip download resource node");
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
                    C0GFD c0gfd = new C0GFD(C0GFF.LIZIZ, 30000L, 60000L, aICreationTaskInfo.getEffectId(), aICreationTaskInfo.getTaskId(), "", null);
                    List<String> firstRawResourceUrlList = this.b.LIZ.getFirstRawResourceUrlList();
                    Intrinsics.checkNotNull(firstRawResourceUrlList);
                    String strLIZ = C0GHL.LIZ(aICreationTaskInfo.getDraftId(), aICreationTaskInfo.getEffectId());
                    C2268221DjV.LIZ().LJJJI().LIZIZ().LJIIIZ(c0gfd, (String) CollectionsKt___CollectionsKt.first((List) firstRawResourceUrlList), "aigc_raw_image.png", strLIZ, CollectionsKt___CollectionsKt.drop(firstRawResourceUrlList, 1), 3, new ALambdaS138S1200000_9(this, strLIZ, nodeCallback, 19), new ALambdaS482S0200000_9(this, nodeCallback, 233));
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AIGCRawImageListDownloadTask(Function2<? super String, ? super C0R93, Boolean> checkSkipNode, C416520GEt input, C409570Fuy output) {
        Intrinsics.checkNotNullParameter(checkSkipNode, "checkSkipNode");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = checkSkipNode;
        this.b = input;
        this.c = output;
        this.d = "AIGCRawImageListDownload";
    }
}
