package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl", f = "MemoryManagerImpl.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5}, l = {839, 859, 883, 905, 905, 905}, m = "doGenMemory", n = {"this", "conversation", Scene.SCENE_SERVICE, "conversationId", "messageRange", "localMemoryData", "convShortId", "startTime", "isSuccess", "this", "conversation", Scene.SCENE_SERVICE, "conversationId", "messageRange", "localMemoryData", "request", "convShortId", "startTime", "isSuccess", "this", "conversation", Scene.SCENE_SERVICE, "conversationId", "messageRange", "localMemoryData", "convShortId", "startTime", "isSuccess", "this", "conversation", Scene.SCENE_SERVICE, "messageRange", "startTime", "isSuccess", "this", "conversation", Scene.SCENE_SERVICE, "messageRange", "startTime", "isSuccess", "this", "conversation", Scene.SCENE_SERVICE, "messageRange", "startTime", "isSuccess"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "J$0", "J$1", "I$0", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "J$0", "J$1", "Z$0", "L$0", "L$1", "L$2", "L$3", "J$0", "Z$0", "L$0", "L$1", "L$2", "L$3", "J$0", "I$0", "L$0", "L$1", "L$2", "L$3", "J$0", "I$0"})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$doGenMemory$1 extends ContinuationImpl {
    public int I$0;
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$doGenMemory$1(MemoryManagerImpl memoryManagerImpl, Continuation<? super MemoryManagerImpl$doGenMemory$1> continuation) {
        super(continuation);
        this.this$0 = memoryManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJ(null, null, this);
    }
}
