package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge;

import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.bridge.ImFetchPetAIAggrInfoMethodIDL", f = "ImFetchPetAIAggrInfoMethodIDL.kt", i = {0, 0, 0, 1, 1, 1, 1}, l = {55, GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL}, m = "fetchAggrInfo", n = {"params", "callback", "body", "params", "callback", "body", "curUserId"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2", "L$3"})
/* loaded from: classes5.dex */
public final class ImFetchPetAIAggrInfoMethodIDL$fetchAggrInfo$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ImFetchPetAIAggrInfoMethodIDL this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImFetchPetAIAggrInfoMethodIDL$fetchAggrInfo$1(ImFetchPetAIAggrInfoMethodIDL imFetchPetAIAggrInfoMethodIDL, Continuation<? super ImFetchPetAIAggrInfoMethodIDL$fetchAggrInfo$1> continuation) {
        super(continuation);
        this.this$0 = imFetchPetAIAggrInfoMethodIDL;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
