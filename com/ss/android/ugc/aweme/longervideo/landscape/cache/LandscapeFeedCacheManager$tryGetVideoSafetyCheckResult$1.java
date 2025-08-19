package com.ss.android.ugc.aweme.longervideo.landscape.cache;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.cache.LandscapeFeedCacheManager", f = "LandscapeFeedCacheManager.kt", i = {}, l = {109}, m = "tryGetVideoSafetyCheckResult", n = {}, s = {})
/* loaded from: classes45.dex */
public final class LandscapeFeedCacheManager$tryGetVideoSafetyCheckResult$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LandscapeFeedCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeFeedCacheManager$tryGetVideoSafetyCheckResult$1(LandscapeFeedCacheManager landscapeFeedCacheManager, Continuation<? super LandscapeFeedCacheManager$tryGetVideoSafetyCheckResult$1> continuation) {
        super(continuation);
        this.this$0 = landscapeFeedCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJI(this);
    }
}
