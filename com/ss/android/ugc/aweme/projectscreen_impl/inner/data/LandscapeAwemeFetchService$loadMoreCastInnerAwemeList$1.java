package com.ss.android.ugc.aweme.projectscreen_impl.inner.data;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.projectscreen_impl.inner.data.LandscapeAwemeFetchService", f = "LandscapeAwemeFetchService.kt", i = {0, 0}, l = {19}, m = "loadMoreCastInnerAwemeList", n = {"this", "awemeList"}, s = {"L$0", "L$1"})
/* loaded from: classes20.dex */
public final class LandscapeAwemeFetchService$loadMoreCastInnerAwemeList$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LandscapeAwemeFetchService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeAwemeFetchService$loadMoreCastInnerAwemeList$1(LandscapeAwemeFetchService landscapeAwemeFetchService, Continuation<? super LandscapeAwemeFetchService$loadMoreCastInnerAwemeList$1> continuation) {
        super(continuation);
        this.this$0 = landscapeAwemeFetchService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, 0, this);
    }
}
