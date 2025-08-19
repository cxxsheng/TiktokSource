package com.ss.android.ugc.aweme.im.share.sharelist.data.source;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.share.sharelist.data.source.SimpleDataSource", f = "SimpleDataSource.kt", i = {0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 2, 2, 2, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3}, l = {9, 10, 12, 12}, m = "loadData$suspendImpl", n = {"$this", "filterList", "excludeContacts", "count", "$this", "filterList", "excludeContacts", "list$iv", "element$iv", "count", "$this", "filterList", "excludeContacts", "list$iv", "element", "contact$iv", "count", "$this", "filterList", "excludeContacts", "list$iv", "contact$iv", "count"}, s = {"L$0", "L$1", "L$2", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "L$6", "I$0", "L$0", "L$1", "L$2", "L$3", "L$5", "I$0"})
/* loaded from: classes31.dex */
public final class SimpleDataSource$loadData$1<T> extends ContinuationImpl {
    public int I$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public Object L$6;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ SimpleDataSource<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimpleDataSource$loadData$1(SimpleDataSource<T> simpleDataSource, Continuation<? super SimpleDataSource$loadData$1> continuation) {
        super(continuation);
        this.this$0 = simpleDataSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return SimpleDataSource.LJ(this.this$0, null, 0, null, this);
    }
}
