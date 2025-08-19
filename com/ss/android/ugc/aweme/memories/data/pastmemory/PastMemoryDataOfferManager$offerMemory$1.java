package com.ss.android.ugc.aweme.memories.data.pastmemory;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.PastMemoryDataOfferManager", f = "PastMemoryDataOfferManager.kt", i = {0, 0, 0, 0, 0, 1, 1, 1, 1, 1}, l = {120, 122}, m = "offerMemory", n = {"this", "finalList", "curOffer", "forceStopConcat", "tofetch", "this", "finalList", "curOffer", "forceStopConcat", "tofetch"}, s = {"L$0", "L$1", "L$3", "I$0", "I$1", "L$0", "L$1", "L$3", "I$0", "I$1"})
/* loaded from: classes24.dex */
public final class PastMemoryDataOfferManager$offerMemory$1 extends ContinuationImpl {
    public int I$0;
    public int I$1;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PastMemoryDataOfferManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PastMemoryDataOfferManager$offerMemory$1(PastMemoryDataOfferManager pastMemoryDataOfferManager, Continuation<? super PastMemoryDataOfferManager$offerMemory$1> continuation) {
        super(continuation);
        this.this$0 = pastMemoryDataOfferManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(0, this);
    }
}
