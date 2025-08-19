package com.ss.android.ugc.aweme.im.business.sharemergepage.refresh;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.refresh.ShareCommentRefresher", f = "ShareCommentRefresher.kt", i = {0, 0, 0}, l = {60}, m = "doRefreshShareComment-yxL6bBk", n = {"rawList", "originMsg", "modelWithCommentIdList"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes6.dex */
public final class ShareCommentRefresher$doRefreshShareComment$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareCommentRefresher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareCommentRefresher$doRefreshShareComment$1(ShareCommentRefresher shareCommentRefresher, Continuation<? super ShareCommentRefresher$doRefreshShareComment$1> continuation) {
        super(continuation);
        this.this$0 = shareCommentRefresher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZIZ = this.this$0.LIZIZ(0L, null, null, null, this);
        return objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZIZ : Result.m1865boximpl(objLIZIZ);
    }
}
