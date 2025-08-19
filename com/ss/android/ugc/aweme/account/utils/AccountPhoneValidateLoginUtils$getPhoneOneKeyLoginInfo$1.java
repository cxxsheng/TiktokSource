package com.ss.android.ugc.aweme.account.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.utils.AccountPhoneValidateLoginUtils", f = "AccountPhoneValidateLoginUtils.kt", i = {1, 1, 1}, l = {73, 80}, m = "getPhoneOneKeyLoginInfo", n = {"from", "providerAppId", "maskPhone"}, s = {"L$0", "L$1", "L$2"})
/* loaded from: classes9.dex */
public final class AccountPhoneValidateLoginUtils$getPhoneOneKeyLoginInfo$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ AccountPhoneValidateLoginUtils this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountPhoneValidateLoginUtils$getPhoneOneKeyLoginInfo$1(AccountPhoneValidateLoginUtils accountPhoneValidateLoginUtils, Continuation<? super AccountPhoneValidateLoginUtils$getPhoneOneKeyLoginInfo$1> continuation) {
        super(continuation);
        this.this$0 = accountPhoneValidateLoginUtils;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(this);
    }
}
