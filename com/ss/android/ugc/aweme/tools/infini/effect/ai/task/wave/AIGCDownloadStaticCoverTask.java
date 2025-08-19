package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave;

import X.AbstractC753930Tb2;
import X.C0GFD;
import X.C0GFF;
import X.C0GHL;
import X.C0R93;
import X.C0T42;
import X.C409140FuH;
import X.C416400GEh;
import X.C417920GKd;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class AIGCDownloadStaticCoverTask extends AbstractC753930Tb2 {
    public final Function2<String, C0R93, Boolean> a;
    public final C416400GEh b;
    public final C409140FuH c;
    public final String d;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (this.a.invoke(this.d, nodeCallback).booleanValue()) {
            C417920GKd.LJII("skip download static cover");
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
                    String draftId = aICreationTaskInfo.getDraftId();
                    String effectId = aICreationTaskInfo.getEffectId();
                    if (effectId == null) {
                        effectId = "";
                    }
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AIGCDownloadStaticCoverTask$run$1(c0gfd, this, "lora_static_cover.jpg", C0GHL.LIZ(draftId, effectId), aICreationTaskInfo, nodeCallback, null), 2, null);
                    return;
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AIGCDownloadStaticCoverTask(Function2<? super String, ? super C0R93, Boolean> checkSkipNode, C416400GEh input, C409140FuH output) {
        Intrinsics.checkNotNullParameter(checkSkipNode, "checkSkipNode");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = checkSkipNode;
        this.b = input;
        this.c = output;
        this.d = "[download static cover]";
    }
}
