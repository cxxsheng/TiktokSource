package com.ss.android.ugc.aweme.o.c2feed.core.utils;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager", f = "C2FeedCommonCacheManager.kt", i = {0}, l = {332}, m = "getCacheValue", n = {"this"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class C2FeedCommonCacheManager$getCacheValue$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C2FeedCommonCacheManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2FeedCommonCacheManager$getCacheValue$1(C2FeedCommonCacheManager c2FeedCommonCacheManager, Continuation<? super C2FeedCommonCacheManager$getCacheValue$1> continuation) {
        super(continuation);
        this.this$0 = c2FeedCommonCacheManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(this);
    }
}
