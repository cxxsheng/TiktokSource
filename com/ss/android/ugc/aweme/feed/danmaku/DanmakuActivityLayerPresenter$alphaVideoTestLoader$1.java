package com.ss.android.ugc.aweme.feed.danmaku;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.feed.danmaku.DanmakuActivityLayerPresenter", f = "DanmakuActivityLayerPresenter.kt", i = {}, l = {169}, m = "alphaVideoTestLoader", n = {}, s = {})
/* loaded from: classes5.dex */
public final class DanmakuActivityLayerPresenter$alphaVideoTestLoader$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ DanmakuActivityLayerPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DanmakuActivityLayerPresenter$alphaVideoTestLoader$1(DanmakuActivityLayerPresenter danmakuActivityLayerPresenter, Continuation<? super DanmakuActivityLayerPresenter$alphaVideoTestLoader$1> continuation) {
        super(continuation);
        this.this$0 = danmakuActivityLayerPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.V(null, this);
    }
}
