package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.LoadCacheComponent", f = "LoadCacheComponent.kt", i = {0}, l = {174}, m = "loadCache", n = {"this"}, s = {"L$0"})
/* loaded from: classes42.dex */
public final class LoadCacheComponent$loadCache$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ LoadCacheComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadCacheComponent$loadCache$1(LoadCacheComponent loadCacheComponent, Continuation<? super LoadCacheComponent$loadCache$1> continuation) {
        super(continuation);
        this.this$0 = loadCacheComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJIIZI(this);
    }
}
