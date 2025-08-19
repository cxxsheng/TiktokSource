package com.ss.android.ugc.aweme.account.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.utils.AccountIntegratedLoginUtils", f = "AccountIntegratedLoginUtils.kt", i = {0, 0, 1, 1, 2, 2}, l = {392, 394, 394}, m = "shouldSkipIntegratedLogin", n = {"user", "phoneOneKeyLoginParam", "user", "phoneOneKeyLoginParam", "user", "phoneOneKeyLoginParam"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes13.dex */
public final class AccountIntegratedLoginUtils$shouldSkipIntegratedLogin$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AccountIntegratedLoginUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountIntegratedLoginUtils$shouldSkipIntegratedLogin$1(AccountIntegratedLoginUtils accountIntegratedLoginUtils, Continuation<? super AccountIntegratedLoginUtils$shouldSkipIntegratedLogin$1> continuation) {
        super(continuation);
        this.this$0 = accountIntegratedLoginUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJII(null, null, this);
    }
}
