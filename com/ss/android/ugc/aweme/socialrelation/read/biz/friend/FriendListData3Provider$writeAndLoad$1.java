package com.ss.android.ugc.aweme.socialrelation.read.biz.friend;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.socialrelation.read.biz.friend.FriendListData3Provider", f = "FriendListData3Provider.kt", i = {0, 0, 0}, l = {161}, m = "writeAndLoad", n = {"this", "srParam", "resp"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes54.dex */
public final class FriendListData3Provider$writeAndLoad$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FriendListData3Provider this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FriendListData3Provider$writeAndLoad$1(FriendListData3Provider friendListData3Provider, Continuation<? super FriendListData3Provider$writeAndLoad$1> continuation) {
        super(continuation);
        this.this$0 = friendListData3Provider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJI(null, null, this);
    }
}
