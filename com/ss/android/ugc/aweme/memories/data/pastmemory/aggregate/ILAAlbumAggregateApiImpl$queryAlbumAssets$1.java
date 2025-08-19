package com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.data.pastmemory.aggregate.ILAAlbumAggregateApiImpl", f = "ILAAlbumAggregateApiImpl.kt", i = {0, 0, 0, 0, 1, 1, 1, 1}, l = {162, 196}, m = "queryAlbumAssets", n = {"this", "aggregationInfo", "curPage", "start", "this", "aggregationInfo", "curPage", "start"}, s = {"L$0", "L$1", "J$0", "J$1", "L$0", "L$1", "J$0", "J$1"})
/* loaded from: classes24.dex */
public final class ILAAlbumAggregateApiImpl$queryAlbumAssets$1 extends ContinuationImpl {
    public long J$0;
    public long J$1;
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ILAAlbumAggregateApiImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ILAAlbumAggregateApiImpl$queryAlbumAssets$1(ILAAlbumAggregateApiImpl iLAAlbumAggregateApiImpl, Continuation<? super ILAAlbumAggregateApiImpl$queryAlbumAssets$1> continuation) {
        super(continuation);
        this.this$0 = iLAAlbumAggregateApiImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, null, 0L, 0L, this);
    }
}
