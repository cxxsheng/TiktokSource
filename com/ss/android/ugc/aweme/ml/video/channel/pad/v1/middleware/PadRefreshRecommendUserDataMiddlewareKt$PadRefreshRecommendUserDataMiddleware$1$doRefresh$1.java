package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware;

import X.C2202111B0k;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.pad.v1.middleware.PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1", f = "PadRefreshRecommendUserDataMiddleware.kt", i = {0, 0}, l = {57, IMOptSubThreadExperiment.ALL_OPEN}, m = "doRefresh", n = {"this", "dispatcher"}, s = {"L$0", "L$1"})
/* loaded from: classes42.dex */
public final class PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ C2202111B0k this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$1(C2202111B0k c2202111B0k, Continuation<? super PadRefreshRecommendUserDataMiddlewareKt$PadRefreshRecommendUserDataMiddleware$1$doRefresh$1> continuation) {
        super(continuation);
        this.this$0 = c2202111B0k;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZJ(null, this);
    }
}
