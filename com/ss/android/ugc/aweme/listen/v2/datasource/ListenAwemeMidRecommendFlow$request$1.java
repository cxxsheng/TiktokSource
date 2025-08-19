package com.ss.android.ugc.aweme.listen.v2.datasource;

import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.listen.v2.datasource.ListenAwemeMidRecommendFlow", f = "ListenAwemeMidRecommendFlow.kt", i = {0, 0}, l = {BuildConfig.VERSION_CODE}, m = "request", n = {"this", "type"}, s = {"L$0", "L$1"})
/* loaded from: classes20.dex */
public final class ListenAwemeMidRecommendFlow$request$1 extends ContinuationImpl {
    public Object L$0;
    public Object L$1;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ ListenAwemeMidRecommendFlow this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ListenAwemeMidRecommendFlow$request$1(ListenAwemeMidRecommendFlow listenAwemeMidRecommendFlow, Continuation<? super ListenAwemeMidRecommendFlow$request$1> continuation) {
        super(continuation);
        this.this$0 = listenAwemeMidRecommendFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.Il1(null, null, this);
    }
}
