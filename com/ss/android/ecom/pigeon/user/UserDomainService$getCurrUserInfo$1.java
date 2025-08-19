package com.ss.android.ecom.pigeon.user;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ecom.pigeon.user.UserDomainService", f = "UserDomainService.kt", i = {}, l = {88, 92}, m = "getCurrUserInfo", n = {}, s = {})
/* loaded from: classes19.dex */
public final class UserDomainService$getCurrUserInfo$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UserDomainService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UserDomainService$getCurrUserInfo$1(UserDomainService userDomainService, Continuation<? super UserDomainService$getCurrUserInfo$1> continuation) {
        super(continuation);
        this.this$0 = userDomainService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
