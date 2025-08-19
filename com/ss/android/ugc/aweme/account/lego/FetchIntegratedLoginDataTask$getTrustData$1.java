package com.ss.android.ugc.aweme.account.lego;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.lego.FetchIntegratedLoginDataTask", f = "FetchIntegratedLoginDataTask.kt", i = {}, l = {171}, m = "getTrustData", n = {}, s = {})
/* loaded from: classes13.dex */
public final class FetchIntegratedLoginDataTask$getTrustData$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ FetchIntegratedLoginDataTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchIntegratedLoginDataTask$getTrustData$1(FetchIntegratedLoginDataTask fetchIntegratedLoginDataTask, Continuation<? super FetchIntegratedLoginDataTask$getTrustData$1> continuation) {
        super(continuation);
        this.this$0 = fetchIntegratedLoginDataTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(this);
    }
}
