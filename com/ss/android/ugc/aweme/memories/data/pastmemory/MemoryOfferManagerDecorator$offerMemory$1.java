package com.ss.android.ugc.aweme.memories.data.pastmemory;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.MemoryOfferManagerDecorator", f = "MemoryOfferManagerDecorator.kt", i = {0}, l = {68}, m = "offerMemory", n = {"this"}, s = {"L$0"})
/* loaded from: classes19.dex */
public final class MemoryOfferManagerDecorator$offerMemory$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ MemoryOfferManagerDecorator this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MemoryOfferManagerDecorator$offerMemory$1(MemoryOfferManagerDecorator memoryOfferManagerDecorator, Continuation<? super MemoryOfferManagerDecorator$offerMemory$1> continuation) {
        super(continuation);
        this.this$0 = memoryOfferManagerDecorator;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(0, this);
    }
}
