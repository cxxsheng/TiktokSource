package com.ss.android.ugc.aweme.account.business.network;

import com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.network.BusinessAccountApi$Companion", f = "BusinessAccountApi.kt", i = {}, l = {21}, m = "checkAccountBack", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BusinessAccountApi$Companion$checkAccountBack$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BusinessAccountApi.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BusinessAccountApi$Companion$checkAccountBack$1(BusinessAccountApi.Companion companion, Continuation<? super BusinessAccountApi$Companion$checkAccountBack$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, this);
    }
}
