package com.ss.android.ugc.aweme.bizmodule.c2feed.feed;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.bizmodule.c2feed.feed.NearbyC2Feed", f = "NearbyC2Feed.kt", i = {0, 0}, l = {1182, 1186}, m = "refresh", n = {"this", "params"}, s = {"L$0", "L$1"})
/* loaded from: classes6.dex */
public final class NearbyC2Feed$refresh$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NearbyC2Feed this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2Feed$refresh$1(NearbyC2Feed nearbyC2Feed, Continuation<? super NearbyC2Feed$refresh$1> continuation) {
        super(continuation);
        this.this$0 = nearbyC2Feed;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJJJZI(null, null, this);
    }
}
