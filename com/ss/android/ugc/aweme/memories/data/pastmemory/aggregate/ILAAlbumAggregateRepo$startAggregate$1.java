package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateRepo", f = "ILAAlbumAggregateRepo.kt", i = {0, 0, 0, 0}, l = {269}, m = "startAggregate", n = {"this", "assets", "aggregationInfo", "startTime"}, s = {"L$0", "L$1", "L$2", "J$0"})
/* loaded from: classes24.dex */
public final class ILAAlbumAggregateRepo$startAggregate$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ILAAlbumAggregateRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAAlbumAggregateRepo$startAggregate$1(ILAAlbumAggregateRepo iLAAlbumAggregateRepo, Continuation<? super ILAAlbumAggregateRepo$startAggregate$1> continuation) {
        super(continuation);
        this.this$0 = iLAAlbumAggregateRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJI(null, null, 0L, this);
    }
}
