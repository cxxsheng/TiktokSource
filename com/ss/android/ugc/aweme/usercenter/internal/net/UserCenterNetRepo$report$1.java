package com.ss.android.ugc.aweme.usercenter.internal.net;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.net.UserCenterNetRepo", f = "UserCenterNetRepo.kt", i = {0}, l = {110}, m = "report", n = {"table"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class UserCenterNetRepo$report$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UserCenterNetRepo this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserCenterNetRepo$report$1(UserCenterNetRepo userCenterNetRepo, Continuation<? super UserCenterNetRepo$report$1> continuation) {
        super(continuation);
        this.this$0 = userCenterNetRepo;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(null, null, this);
    }
}
