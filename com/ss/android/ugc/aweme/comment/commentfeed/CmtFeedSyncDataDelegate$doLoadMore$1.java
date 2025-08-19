package com.ss.android.ugc.aweme.comment.commentfeed;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.comment.commentfeed.CmtFeedSyncDataDelegate", f = "CmtFeedSyncDataDelegate.kt", i = {0, 1}, l = {172, 157}, m = "doLoadMore", n = {"this", "this"}, s = {"L$0", "L$0"})
/* loaded from: classes18.dex */
public final class CmtFeedSyncDataDelegate$doLoadMore$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CmtFeedSyncDataDelegate this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmtFeedSyncDataDelegate$doLoadMore$1(CmtFeedSyncDataDelegate cmtFeedSyncDataDelegate, Continuation<? super CmtFeedSyncDataDelegate$doLoadMore$1> continuation) {
        super(continuation);
        this.this$0 = cmtFeedSyncDataDelegate;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.g7(this);
    }
}
