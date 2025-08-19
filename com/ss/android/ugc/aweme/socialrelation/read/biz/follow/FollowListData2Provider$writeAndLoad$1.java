package com.ss.android.ugc.aweme.socialrelation.read.biz.follow;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.socialrelation.read.biz.follow.FollowListData2Provider", f = "FollowListData2Provider.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 2, 2}, l = {135, 141, 159}, m = "writeAndLoad", n = {"this", "resp", "lcParam", "newItems", "this", "resp", "lcParam", "newItems", "this", "resp"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2", "L$3", "L$0", "L$1"})
/* loaded from: classes54.dex */
public final class FollowListData2Provider$writeAndLoad$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FollowListData2Provider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FollowListData2Provider$writeAndLoad$1(FollowListData2Provider followListData2Provider, Continuation<? super FollowListData2Provider$writeAndLoad$1> continuation) {
        super(continuation);
        this.this$0 = followListData2Provider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJI(null, null, this);
    }
}
