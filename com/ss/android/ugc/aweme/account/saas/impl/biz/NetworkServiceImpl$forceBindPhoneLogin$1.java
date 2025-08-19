package com.ss.android.ugc.aweme.account.saas.impl.biz;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl", f = "NetworkServiceImpl.kt", i = {0, 0}, l = {195}, m = "forceBindPhoneLogin", n = {"this", "params"}, s = {"L$0", "L$1"})
/* loaded from: classes13.dex */
public final class NetworkServiceImpl$forceBindPhoneLogin$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NetworkServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkServiceImpl$forceBindPhoneLogin$1(NetworkServiceImpl networkServiceImpl, Continuation<? super NetworkServiceImpl$forceBindPhoneLogin$1> continuation) {
        super(continuation);
        this.this$0 = networkServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIIJJI(null, null, this);
    }
}
