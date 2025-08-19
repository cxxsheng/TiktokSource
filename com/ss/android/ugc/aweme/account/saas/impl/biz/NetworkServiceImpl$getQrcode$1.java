package com.ss.android.ugc.aweme.account.saas.impl.biz;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.saas.impl.biz.NetworkServiceImpl", f = "NetworkServiceImpl.kt", i = {0}, l = {283}, m = "getQrcode", n = {"this"}, s = {"L$0"})
/* loaded from: classes13.dex */
public final class NetworkServiceImpl$getQrcode$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NetworkServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NetworkServiceImpl$getQrcode$1(NetworkServiceImpl networkServiceImpl, Continuation<? super NetworkServiceImpl$getQrcode$1> continuation) {
        super(continuation);
        this.this$0 = networkServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJIILJJIL(null, null, this);
    }
}
