package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl", f = "MemoryManagerImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {938, 1009}, m = "runGenMemoryPolling", n = {"this", "conversation", Scene.SCENE_SERVICE, "request", "conversationId", "petAIApi", "topicsSuccessResponse", "archivesSuccessResponse", "errorCount", "jsEventSend", "continuePoll", "nextGenTime", "$this$runGenMemoryPolling_u24lambda_u2418", "index", "this", "conversation", Scene.SCENE_SERVICE, "request", "conversationId", "petAIApi", "topicsSuccessResponse", "archivesSuccessResponse", "errorCount", "jsEventSend", "continuePoll", "nextGenTime", "index"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "L$12", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$9", "L$10", "L$11", "I$0"})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$runGenMemoryPolling$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$10;
    public Object L$11;
    public Object L$12;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public Object L$8;
    public Object L$9;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$runGenMemoryPolling$1(MemoryManagerImpl memoryManagerImpl, Continuation<? super MemoryManagerImpl$runGenMemoryPolling$1> continuation) {
        super(continuation);
        this.this$0 = memoryManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJIIZ(null, null, null, this);
    }
}
