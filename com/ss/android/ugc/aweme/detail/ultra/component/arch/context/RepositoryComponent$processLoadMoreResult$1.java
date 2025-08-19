package com.ss.android.ugc.aweme.detail.ultra.component.arch.context;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.detail.ultra.component.arch.context.RepositoryComponent", f = "RepositoryComponent.kt", i = {0, 0, 1, 1}, l = {242, 244}, m = "processLoadMoreResult", n = {"this", "result", "this", "result"}, s = {"L$0", "L$1", "L$0", "L$1"})
/* loaded from: classes6.dex */
public final class RepositoryComponent$processLoadMoreResult$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ RepositoryComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RepositoryComponent$processLoadMoreResult$1(RepositoryComponent repositoryComponent, Continuation<? super RepositoryComponent$processLoadMoreResult$1> continuation) {
        super(continuation);
        this.this$0 = repositoryComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJII(null, false, this);
    }
}
