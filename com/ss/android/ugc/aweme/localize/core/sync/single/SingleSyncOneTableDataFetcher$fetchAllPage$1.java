package com.ss.android.ugc.aweme.localize.core.sync.single;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.core.sync.single.SingleSyncOneTableDataFetcher", f = "SingleSyncOneTableDataFetcher.kt", i = {0, 0, 0, 0, 0, 0, 0, 0}, l = {133}, m = "fetchAllPage-IoAF18A", n = {"this", "pageRespList", "pageCount", "needLoop", "tableMeta", "lastPageParam", "targetUid", "mobBuilder"}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7"})
/* loaded from: classes54.dex */
public final class SingleSyncOneTableDataFetcher$fetchAllPage$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public Object L$7;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SingleSyncOneTableDataFetcher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SingleSyncOneTableDataFetcher$fetchAllPage$1(SingleSyncOneTableDataFetcher singleSyncOneTableDataFetcher, Continuation<? super SingleSyncOneTableDataFetcher$fetchAllPage$1> continuation) {
        super(continuation);
        this.this$0 = singleSyncOneTableDataFetcher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZJ = this.this$0.LIZJ(this);
        return objLIZJ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZJ : Result.m1865boximpl(objLIZJ);
    }
}
