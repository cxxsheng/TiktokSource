package com.ss.android.ugc.aweme.longervideo.landscape.cache;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager", f = "LandscapeFeedCacheManager.kt", i = {0, 0}, l = {86}, m = "tryGetFeedCacheAndClear", n = {"this", "startTime"}, s = {"L$0", "J$0"})
/* loaded from: classes45.dex */
public final class LandscapeFeedCacheManager$tryGetFeedCacheAndClear$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LandscapeFeedCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeFeedCacheManager$tryGetFeedCacheAndClear$1(LandscapeFeedCacheManager landscapeFeedCacheManager, Continuation<? super LandscapeFeedCacheManager$tryGetFeedCacheAndClear$1> continuation) {
        super(continuation);
        this.this$0 = landscapeFeedCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJFF(this);
    }
}
