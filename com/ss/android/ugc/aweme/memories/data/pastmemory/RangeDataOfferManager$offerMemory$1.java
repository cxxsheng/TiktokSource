package com.ss.android.ugc.aweme.memories.data.pastmemory;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.RangeDataOfferManager", f = "RangeDataOfferManager.kt", i = {0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1}, l = {49, 53}, m = "offerMemory", n = {"this", "finalList", "forceStopConcat", "tofetch", "offerData", "offer", "count", "this", "finalList", "forceStopConcat", "tofetch", "offerData", "offer", "count"}, s = {"L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0"})
/* loaded from: classes24.dex */
public final class RangeDataOfferManager$offerMemory$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RangeDataOfferManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RangeDataOfferManager$offerMemory$1(RangeDataOfferManager rangeDataOfferManager, Continuation<? super RangeDataOfferManager$offerMemory$1> continuation) {
        super(continuation);
        this.this$0 = rangeDataOfferManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(0, this);
    }
}
