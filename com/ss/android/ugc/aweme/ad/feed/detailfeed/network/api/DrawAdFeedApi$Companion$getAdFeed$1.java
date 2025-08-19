package com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api;

import com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ad.feed.detailfeed.network.api.DrawAdFeedApi$Companion", f = "DrawAdFeedApi.kt", i = {}, l = {30}, m = "getAdFeed", n = {}, s = {})
/* loaded from: classes40.dex */
public final class DrawAdFeedApi$Companion$getAdFeed$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DrawAdFeedApi.Companion this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DrawAdFeedApi$Companion$getAdFeed$1(DrawAdFeedApi.Companion companion, Continuation<? super DrawAdFeedApi$Companion$getAdFeed$1> continuation) {
        super(continuation);
        this.this$0 = companion;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, null, null, 0, 0, 0, null, null, this);
    }
}
