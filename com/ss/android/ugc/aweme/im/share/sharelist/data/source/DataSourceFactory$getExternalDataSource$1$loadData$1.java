package com.ss.android.ugc.aweme.im.share.sharelist.data.source;

import X.C1856660yJ3;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.source.DataSourceFactory$getExternalDataSource$1", f = "DataSourceFactory.kt", i = {0, 0, 0, 0, 0}, l = {68}, m = "loadData", n = {"filterList", "excludeContacts", "list$iv", "contact$iv", "count"}, s = {"L$0", "L$1", "L$2", "L$4", "I$0"})
/* loaded from: classes31.dex */
public final class DataSourceFactory$getExternalDataSource$1$loadData$1 extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C1856660yJ3 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DataSourceFactory$getExternalDataSource$1$loadData$1(C1856660yJ3 c1856660yJ3, Continuation<? super DataSourceFactory$getExternalDataSource$1$loadData$1> continuation) {
        super(continuation);
        this.this$0 = c1856660yJ3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(0, null, null, this);
    }
}
