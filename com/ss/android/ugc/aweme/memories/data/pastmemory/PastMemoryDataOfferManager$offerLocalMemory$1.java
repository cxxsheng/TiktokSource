package com.ss.android.ugc.aweme.memories.data.pastmemory;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoryDataOfferManager", f = "PastMemoryDataOfferManager.kt", i = {2}, l = {84, 88, 91}, m = "offerLocalMemory", n = {"this"}, s = {"L$0"})
/* loaded from: classes24.dex */
public final class PastMemoryDataOfferManager$offerLocalMemory$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PastMemoryDataOfferManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PastMemoryDataOfferManager$offerLocalMemory$1(PastMemoryDataOfferManager pastMemoryDataOfferManager, Continuation<? super PastMemoryDataOfferManager$offerLocalMemory$1> continuation) {
        super(continuation);
        this.this$0 = pastMemoryDataOfferManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIIIZZ(null, 0, this);
    }
}
