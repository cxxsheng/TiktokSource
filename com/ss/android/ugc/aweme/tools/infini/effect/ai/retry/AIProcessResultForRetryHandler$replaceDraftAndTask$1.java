package com.ss.android.ugc.aweme.tools.infini.effect.ai.retry;

import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.retry.AIProcessResultForRetryHandler", f = "AIProcessResultForRetryHandler.kt", i = {0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2}, l = {BuildConfig.VERSION_CODE, 131, 142, 169}, m = "replaceDraftAndTask", n = {"editSlideModel", "aiCreationTaskInfo", "aiCreationQueueService", "retryFromTaskInfo", "draftId", "shouldUpdateDraft", "editSlideModel", "aiCreationTaskInfo", "aiCreationQueueService", "retryFromTaskInfo", "draftId", "failedTaskId", "shouldUpdateDraft", "editSlideModel", "retryFromTaskInfo", "draftId", "shouldUpdateDraft"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "I$0", "L$0", "L$1", "L$2", "I$0"})
/* loaded from: classes2.dex */
public final class AIProcessResultForRetryHandler$replaceDraftAndTask$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIProcessResultForRetryHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIProcessResultForRetryHandler$replaceDraftAndTask$1(AIProcessResultForRetryHandler aIProcessResultForRetryHandler, Continuation<? super AIProcessResultForRetryHandler$replaceDraftAndTask$1> continuation) {
        super(continuation);
        this.this$0 = aIProcessResultForRetryHandler;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, null, this);
    }
}
