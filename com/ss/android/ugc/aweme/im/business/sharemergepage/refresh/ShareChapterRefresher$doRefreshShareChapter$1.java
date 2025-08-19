package com.ss.android.ugc.aweme.im.business.sharemergepage.refresh;

import kotlin.Result;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.sharemergepage.refresh.ShareChapterRefresher", f = "ShareChapterRefresher.kt", i = {0, 0}, l = {65}, m = "doRefreshShareChapter-BWLJW6A", n = {"originMsgMap", "modelList"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class ShareChapterRefresher$doRefreshShareChapter$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ShareChapterRefresher this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShareChapterRefresher$doRefreshShareChapter$1(ShareChapterRefresher shareChapterRefresher, Continuation<? super ShareChapterRefresher$doRefreshShareChapter$1> continuation) {
        super(continuation);
        this.this$0 = shareChapterRefresher;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objLIZIZ = this.this$0.LIZIZ(0L, null, null, this);
        return objLIZIZ == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objLIZIZ : Result.m1865boximpl(objLIZIZ);
    }
}
