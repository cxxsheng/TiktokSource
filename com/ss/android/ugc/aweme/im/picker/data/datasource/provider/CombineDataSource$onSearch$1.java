package com.ss.android.ugc.aweme.im.picker.data.datasource.provider;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.picker.data.datasource.provider.CombineDataSource", f = "CombineDataSource.kt", i = {0, 0}, l = {55}, m = "onSearch", n = {"this", "keyword"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class CombineDataSource$onSearch$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CombineDataSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CombineDataSource$onSearch$1(CombineDataSource combineDataSource, Continuation<? super CombineDataSource$onSearch$1> continuation) {
        super(continuation);
        this.this$0 = combineDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(0, null, 0L, this);
    }
}
