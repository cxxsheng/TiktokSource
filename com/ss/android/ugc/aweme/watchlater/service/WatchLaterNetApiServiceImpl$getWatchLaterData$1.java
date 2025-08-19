package com.ss.android.ugc.aweme.watchlater.service;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.watchlater.service.WatchLaterNetApiServiceImpl", f = "WatchLaterNetApiServiceImpl.kt", i = {0}, l = {67, 70}, m = "getWatchLaterData", n = {"params"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class WatchLaterNetApiServiceImpl$getWatchLaterData$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ WatchLaterNetApiServiceImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WatchLaterNetApiServiceImpl$getWatchLaterData$1(WatchLaterNetApiServiceImpl watchLaterNetApiServiceImpl, Continuation<? super WatchLaterNetApiServiceImpl$getWatchLaterData$1> continuation) {
        super(continuation);
        this.this$0 = watchLaterNetApiServiceImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZIZ(null, this);
    }
}
