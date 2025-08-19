package com.ss.android.ugc.aweme.servicimpl.aicreation.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.data.AIGCUgcFusionToolsRefImageProcessor", f = "AIGCUgcFusionToolsRefImageProcessor.kt", i = {1, 1, 1, 4, 4, 4, 4, 4}, l = {156, 158, 162, 178, 191, 194}, m = "getRemoteRefImageUploadInfo", n = {"this", "remoteRefImageResource", "forceRequest", "this", "remoteRefImageResource", "remoteRefImageUri1080P", "fixRemoteRefImageUri1080P", "coverLocalPath"}, s = {"L$0", "L$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes2.dex */
public final class AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUploadInfo$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AIGCUgcFusionToolsRefImageProcessor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUploadInfo$1(AIGCUgcFusionToolsRefImageProcessor aIGCUgcFusionToolsRefImageProcessor, Continuation<? super AIGCUgcFusionToolsRefImageProcessor$getRemoteRefImageUploadInfo$1> continuation) {
        super(continuation);
        this.this$0 = aIGCUgcFusionToolsRefImageProcessor;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, false, this);
    }
}
