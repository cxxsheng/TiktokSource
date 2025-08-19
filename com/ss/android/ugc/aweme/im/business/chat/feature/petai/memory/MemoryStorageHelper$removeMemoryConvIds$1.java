package com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.petai.memory.MemoryStorageHelper", f = "MemoryStorageHelper.kt", i = {0, 0, 0}, l = {291}, m = "removeMemoryConvIds", n = {"convShortId", "it", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes5.dex */
public final class MemoryStorageHelper$removeMemoryConvIds$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MemoryStorageHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryStorageHelper$removeMemoryConvIds$1(MemoryStorageHelper memoryStorageHelper, Continuation<? super MemoryStorageHelper$removeMemoryConvIds$1> continuation) {
        super(continuation);
        this.this$0 = memoryStorageHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILIIL(null, this);
    }
}
