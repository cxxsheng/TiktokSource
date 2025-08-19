package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.TheFirstRefreshComponent", f = "TheFirstRefreshComponent.kt", i = {0, 0, 0, 0, 0}, l = {262}, m = "handleData", n = {"this", "requestParams", "source", "noDidPreloadDataUsed", "start"}, s = {"L$0", "L$1", "L$2", "Z$0", "J$0"})
/* loaded from: classes42.dex */
public final class TheFirstRefreshComponent$handleData$1 extends ContinuationImpl {
    public long J$0;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public boolean Z$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ TheFirstRefreshComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheFirstRefreshComponent$handleData$1(TheFirstRefreshComponent theFirstRefreshComponent, Continuation<? super TheFirstRefreshComponent$handleData$1> continuation) {
        super(continuation);
        this.this$0 = theFirstRefreshComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJIIZI(null, null, this);
    }
}
