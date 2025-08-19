package com.ss.android.ugc.aweme.usercenter.internal.logic.query;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.usercenter.internal.logic.query.UCDataGetter", f = "UCDataGetter.kt", i = {}, l = {53}, m = "getRowsFromRemote$relation_release", n = {}, s = {})
/* loaded from: classes54.dex */
public final class UCDataGetter$getRowsFromRemote$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ UCDataGetter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UCDataGetter$getRowsFromRemote$1(UCDataGetter uCDataGetter, Continuation<? super UCDataGetter$getRowsFromRemote$1> continuation) {
        super(continuation);
        this.this$0 = uCDataGetter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, null, this);
    }
}
