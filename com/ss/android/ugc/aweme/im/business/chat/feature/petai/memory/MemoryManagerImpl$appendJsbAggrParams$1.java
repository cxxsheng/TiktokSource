package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import com.bytedance.scene.Scene;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl", f = "MemoryManagerImpl.kt", i = {0, 0, 0, 0, 0}, l = {1264}, m = "appendJsbAggrParams", n = {"this", Scene.SCENE_SERVICE, "body", "conversation", "convShortIdStr"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4"})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$appendJsbAggrParams$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$appendJsbAggrParams$1(MemoryManagerImpl memoryManagerImpl, Continuation<? super MemoryManagerImpl$appendJsbAggrParams$1> continuation) {
        super(continuation);
        this.this$0 = memoryManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJII(null, null, null, this);
    }
}
