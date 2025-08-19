package com.ss.android.ugc.aweme.listen.v2.datasource;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeFavoriteUnFinishFlow", f = "ListenAwemeFavoriteUnFinishFlow.kt", i = {0}, l = {99}, m = "request", n = {"this"}, s = {"L$0"})
/* loaded from: classes20.dex */
public final class ListenAwemeFavoriteUnFinishFlow$request$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ListenAwemeFavoriteUnFinishFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeFavoriteUnFinishFlow$request$1(ListenAwemeFavoriteUnFinishFlow listenAwemeFavoriteUnFinishFlow, Continuation<? super ListenAwemeFavoriteUnFinishFlow$request$1> continuation) {
        super(continuation);
        this.this$0 = listenAwemeFavoriteUnFinishFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Il1(null, null, this);
    }
}
