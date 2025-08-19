package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.wave;

import X.AbstractC753930Tb2;
import X.C0R93;
import X.C0T42;
import X.C409600Fv1;
import X.C416500GEr;
import X.C417920GKd;
import com.GlobalProxyLancet;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo;
import com.ss.android.ugc.aweme.aicreation.IAICreationQueueService;
import com.ss.android.ugc.aweme.aigc.AIGCResourceMapKey;
import com.ss.android.ugc.aweme.aigc.LocalAigcResource;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessTaskInfoResponse;
import com.ss.android.ugc.aweme.services.IExternalService;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes2.dex */
public final class AigcUpdateDraftTask extends AbstractC753930Tb2 {
    public final Function2<String, C0R93, Boolean> a;
    public final C416500GEr b;
    public final C409600Fv1 c;
    public final String d;

    @Override // X.AbstractC753930Tb2
    public final void LIZJ(C0T42 args, C0R93 nodeCallback) {
        boolean z;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(nodeCallback, "nodeCallback");
        if (this.a.invoke(this.d, nodeCallback).booleanValue()) {
            C417920GKd.LJII("skip update draft node");
            return;
        }
        Iterator<T> it = args.LIZ.iterator();
        while (true) {
            IAICreationQueueService iAICreationQueueServiceAiCreationQueueService = null;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next instanceof AICreationTaskInfo) {
                if (next != null) {
                    AICreationTaskInfo aICreationTaskInfo = (AICreationTaskInfo) next;
                    String draftId = aICreationTaskInfo.getDraftId();
                    AigcProcessTaskInfoResponse queryResponse = this.b.LIZ.getQueryResponse();
                    Map<AIGCResourceMapKey, List<LocalAigcResource>> downloadResourceMap = this.b.LIZ.getDownloadResourceMap();
                    IExternalService orNull = IExternalService.Companion.getOrNull();
                    if (orNull != null) {
                        iAICreationQueueServiceAiCreationQueueService = orNull.aiCreationQueueService();
                    }
                    if (draftId != null && draftId.length() != 0) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (z) {
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-1, new Throwable("[updateDraft][params error] draftId is empty"));
                        return;
                    } else if (queryResponse == null) {
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-1, new Throwable("[updateDraft][params error] queryResponse is null"));
                        return;
                    } else if (iAICreationQueueServiceAiCreationQueueService == null) {
                        ((WaveNode.StartNodeCallback) nodeCallback).LIZJ(-1, new Throwable("[updateDraft][params error] queueService is null"));
                        return;
                    } else {
                        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new AigcUpdateDraftTask$run$1(queryResponse, downloadResourceMap, this, nodeCallback, aICreationTaskInfo, iAICreationQueueServiceAiCreationQueueService, draftId, null), 2, null);
                        return;
                    }
                }
            }
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.android.ugc.aweme.aicreation.AICreationTaskInfo");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AigcUpdateDraftTask(Function2<? super String, ? super C0R93, Boolean> checkSkipNode, C416500GEr input, C409600Fv1 output) {
        Intrinsics.checkNotNullParameter(checkSkipNode, "checkSkipNode");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        this.a = checkSkipNode;
        this.b = input;
        this.c = output;
        this.d = "[update draft]";
    }
}
