package com.ss.android.ugc.aweme.ml.video.channel.middleware;

import X.C0M4N;
import X.C1690890tzg;
import X.C1B35;
import X.C1B3N;
import X.C1B5V;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.middleware.ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$onLoadInsertData$2", f = "ContinueLoadDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$onLoadInsertData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0M4N $dispatcher;
    public final /* synthetic */ C1B3N $loadInsertData;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C1B35 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$onLoadInsertData$2(C1B35 c1b35, C1B3N c1b3n, C0M4N c0m4n, Continuation<? super ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$onLoadInsertData$2> continuation) {
        super(2, continuation);
        this.this$0 = c1b35;
        this.$loadInsertData = c1b3n;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$onLoadInsertData$2 continueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$onLoadInsertData$2 = new ContinueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$onLoadInsertData$2(this.this$0, this.$loadInsertData, this.$dispatcher, continuation);
        continueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$onLoadInsertData$2.L$0 = obj;
        return continueLoadDataMiddlewareKt$ContinueLoadDataMiddleware$1$onLoadInsertData$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            C1690890tzg c1690890tzg = C1B5V.LIZLLL;
            if (c1690890tzg != null) {
                c1690890tzg.LIZJ = FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(this.this$0.LIZ.LJIIJ(this.$loadInsertData), new ALambdaS518S0200000_46(this.$dispatcher, this.$loadInsertData, 135)), coroutineScope);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
