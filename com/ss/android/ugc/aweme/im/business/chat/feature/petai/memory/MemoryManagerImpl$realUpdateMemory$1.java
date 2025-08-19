package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryManagerImpl", f = "MemoryManagerImpl.kt", i = {0, 0, 0, 0, 0}, l = {1129}, m = "realUpdateMemory", n = {"this", "convShortIdStr", "refreshEvent", "updateSelfSyncTime", "isAdd"}, s = {"L$0", "L$1", "L$2", "Z$0", "Z$1"})
/* loaded from: classes5.dex */
public final class MemoryManagerImpl$realUpdateMemory$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public boolean Z$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MemoryManagerImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryManagerImpl$realUpdateMemory$1(MemoryManagerImpl memoryManagerImpl, Continuation<? super MemoryManagerImpl$realUpdateMemory$1> continuation) {
        super(continuation);
        this.this$0 = memoryManagerImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, null, null, false, false, this);
    }
}
