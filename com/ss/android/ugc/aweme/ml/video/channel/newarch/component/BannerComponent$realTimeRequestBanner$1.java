package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.newarch.component.BannerComponent", f = "BannerComponent.kt", i = {0}, l = {203}, m = "realTimeRequestBanner", n = {"this"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class BannerComponent$realTimeRequestBanner$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ BannerComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerComponent$realTimeRequestBanner$1(BannerComponent bannerComponent, Continuation<? super BannerComponent$realTimeRequestBanner$1> continuation) {
        super(continuation);
        this.this$0 = bannerComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LJJIIZI(this);
    }
}
