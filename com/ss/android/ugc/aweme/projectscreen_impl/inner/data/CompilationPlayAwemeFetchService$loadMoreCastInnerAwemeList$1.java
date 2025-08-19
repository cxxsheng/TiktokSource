package com.ss.android.ugc.aweme.projectscreen_impl.inner.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.projectscreen_impl.inner.data.CompilationPlayAwemeFetchService", f = "CompilationPlayAwemeFetchService.kt", i = {0}, l = {26}, m = "loadMoreCastInnerAwemeList", n = {"this"}, s = {"L$0"})
/* loaded from: classes20.dex */
public final class CompilationPlayAwemeFetchService$loadMoreCastInnerAwemeList$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ CompilationPlayAwemeFetchService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CompilationPlayAwemeFetchService$loadMoreCastInnerAwemeList$1(CompilationPlayAwemeFetchService compilationPlayAwemeFetchService, Continuation<? super CompilationPlayAwemeFetchService$loadMoreCastInnerAwemeList$1> continuation) {
        super(continuation);
        this.this$0 = compilationPlayAwemeFetchService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, 0, this);
    }
}
