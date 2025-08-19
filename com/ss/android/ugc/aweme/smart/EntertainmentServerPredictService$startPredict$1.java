package com.ss.android.ugc.aweme.smart;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.ss.android.ugc.aweme.smart.EntertainmentServerPredictService", f = "PlayletInsertAdPredictService.kt", i = {0}, l = {122}, m = "startPredict", n = {"param"}, s = {"L$0"})
/* loaded from: classes36.dex */
public final class EntertainmentServerPredictService$startPredict$1 extends ContinuationImpl {
    public Object L$0;
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ EntertainmentServerPredictService this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntertainmentServerPredictService$startPredict$1(EntertainmentServerPredictService entertainmentServerPredictService, Continuation<? super EntertainmentServerPredictService$startPredict$1> continuation) {
        super(continuation);
        this.this$0 = entertainmentServerPredictService;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.LIZ(null, this);
    }
}
