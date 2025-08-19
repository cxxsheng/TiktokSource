package com.ss.android.ugc.aweme.im.picker.data.datasource.provider;

import X.C0MRR;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.datasource.provider.NotPageableDataSource", f = "NotPageableDataSource.kt", i = {}, l = {13}, m = "onLoad", n = {}, s = {})
/* loaded from: classes6.dex */
public final class NotPageableDataSource$onLoad$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C0MRR<Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotPageableDataSource$onLoad$1(C0MRR<Object> c0mrr, Continuation<? super NotPageableDataSource$onLoad$1> continuation) {
        super(continuation);
        this.this$0 = c0mrr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(0, 0L, this);
    }
}
