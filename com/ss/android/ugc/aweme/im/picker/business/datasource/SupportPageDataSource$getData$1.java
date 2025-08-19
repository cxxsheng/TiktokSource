package com.ss.android.ugc.aweme.im.picker.business.datasource;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.business.datasource.SupportPageDataSource", f = "IDataSource.kt", i = {0, 0}, l = {18}, m = "getData$suspendImpl", n = {"$this", "count"}, s = {"L$0", "I$0"})
/* loaded from: classes31.dex */
public final class SupportPageDataSource$getData$1<T> extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SupportPageDataSource<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SupportPageDataSource$getData$1(SupportPageDataSource<T> supportPageDataSource, Continuation<? super SupportPageDataSource$getData$1> continuation) {
        super(continuation);
        this.this$0 = supportPageDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SupportPageDataSource.LJIIJ(this.this$0, 0, this);
    }
}
