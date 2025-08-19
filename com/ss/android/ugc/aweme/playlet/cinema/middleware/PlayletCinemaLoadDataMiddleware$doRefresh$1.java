package com.ss.android.ugc.aweme.playlet.cinema.middleware;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.playlet.cinema.middleware.PlayletCinemaLoadDataMiddleware", f = "PlayletCinemaLoadDataMiddleware.kt", i = {0, 0, 0, 1, 1, 1}, l = {116, 125, 131}, m = "doRefresh", n = {"this", "dispatcher", "requestType", "this", "dispatcher", "requestType"}, s = {"L$0", "L$1", "L$2", "L$0", "L$1", "L$2"})
/* loaded from: classes42.dex */
public final class PlayletCinemaLoadDataMiddleware$doRefresh$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PlayletCinemaLoadDataMiddleware this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlayletCinemaLoadDataMiddleware$doRefresh$1(PlayletCinemaLoadDataMiddleware playletCinemaLoadDataMiddleware, Continuation<? super PlayletCinemaLoadDataMiddleware$doRefresh$1> continuation) {
        super(continuation);
        this.this$0 = playletCinemaLoadDataMiddleware;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZLLL(null, null, false, this);
    }
}
