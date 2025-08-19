package com.ss.android.ugc.aweme.feed.danmaku;

import X.C1743760vMx;
import X.C848190X9a;
import com.GlobalProxyLancet;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlinx.coroutines.BuildersKt;

/* loaded from: classes5.dex */
public final /* synthetic */ class DanmakuActivityLayerPresenter$observeVM$1$2 extends FunctionReferenceImpl implements Function2<C848190X9a, Continuation<? super C1743760vMx>, Object>, SuspendFunction {
    public DanmakuActivityLayerPresenter$observeVM$1$2(Object obj) {
        super(2, obj, DanmakuActivityLayerPresenter.class, "alphaVideoResourceLoader", "alphaVideoResourceLoader(Lcom/ss/android/ugc/aweme/feed/danmaku/mob/DanmakuEggContext;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C848190X9a c848190X9a, Continuation<? super C1743760vMx> continuation) {
        DanmakuActivityLayerPresenter danmakuActivityLayerPresenter = (DanmakuActivityLayerPresenter) this.receiver;
        danmakuActivityLayerPresenter.getClass();
        return BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new DanmakuActivityLayerPresenter$alphaVideoResourceLoader$2(c848190X9a, danmakuActivityLayerPresenter, null), continuation);
    }
}
