package com.bytedance.kmp.shopping.live.pop_card.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.kmp.shopping.live.pop_card.repository.PopCardCacheManager", f = "PopCardCacheManager.kt", i = {0, 0, 0, 0, 0}, l = {95}, m = "cacheCard", n = {"this", "cardResponse", "it", "$this$withLock_u24default$iv", "ttlMillis"}, s = {"L$0", "L$1", "L$2", "L$3", "J$0"})
/* loaded from: classes47.dex */
public final class PopCardCacheManager$cacheCard$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ PopCardCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PopCardCacheManager$cacheCard$1(PopCardCacheManager popCardCacheManager, Continuation<? super PopCardCacheManager$cacheCard$1> continuation) {
        super(continuation);
        this.this$0 = popCardCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, 0L, this);
    }
}
