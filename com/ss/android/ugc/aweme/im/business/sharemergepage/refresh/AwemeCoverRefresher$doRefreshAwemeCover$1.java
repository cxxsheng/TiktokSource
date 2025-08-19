package com.ss.android.ugc.aweme.im.business.sharemergepage.refresh;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.refresh.AwemeCoverRefresher", f = "AwemeCoverRefresher.kt", i = {0, 0, 0, 0}, l = {67}, m = "doRefreshAwemeCover-yxL6bBk", n = {"originMsg", "$this$doRefreshAwemeCover_yxL6bBk_u24lambda_u247", "originMsgMap", "originConvId"}, s = {"L$0", "L$1", "L$3", "J$0"})
/* loaded from: classes6.dex */
public final class AwemeCoverRefresher$doRefreshAwemeCover$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AwemeCoverRefresher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AwemeCoverRefresher$doRefreshAwemeCover$1(AwemeCoverRefresher awemeCoverRefresher, Continuation<? super AwemeCoverRefresher$doRefreshAwemeCover$1> continuation) {
        super(continuation);
        this.this$0 = awemeCoverRefresher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZIZ = this.this$0.LIZIZ(0L, null, null, null, this);
        return objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZIZ : Result.m1865boximpl(objLIZIZ);
    }
}
