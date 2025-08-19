package com.ss.android.ugc.aweme.ml.video.channel.middleware;

import X.C0M4N;
import X.C1690890tzg;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1$onLoadInsertData$2", f = "LoadDataMiddleware.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class LoadDataMiddlewareKt$LoadDataMiddleware$1$onLoadInsertData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0M4N $dispatcher;
    public final /* synthetic */ C1B3N $loadInsertData;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ LoadDataMiddlewareKt$LoadDataMiddleware$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadDataMiddlewareKt$LoadDataMiddleware$1$onLoadInsertData$2(LoadDataMiddlewareKt$LoadDataMiddleware$1 loadDataMiddlewareKt$LoadDataMiddleware$1, C1B3N c1b3n, C0M4N c0m4n, Continuation<? super LoadDataMiddlewareKt$LoadDataMiddleware$1$onLoadInsertData$2> continuation) {
        super(2, continuation);
        this.this$0 = loadDataMiddlewareKt$LoadDataMiddleware$1;
        this.$loadInsertData = c1b3n;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LoadDataMiddlewareKt$LoadDataMiddleware$1$onLoadInsertData$2 loadDataMiddlewareKt$LoadDataMiddleware$1$onLoadInsertData$2 = new LoadDataMiddlewareKt$LoadDataMiddleware$1$onLoadInsertData$2(this.this$0, this.$loadInsertData, this.$dispatcher, continuation);
        loadDataMiddlewareKt$LoadDataMiddleware$1$onLoadInsertData$2.L$0 = obj;
        return loadDataMiddlewareKt$LoadDataMiddleware$1$onLoadInsertData$2;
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
                c1690890tzg.LIZJ = FlowKt.launchIn(com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LJI(this.this$0.LIZ.LJIIJ(this.$loadInsertData), new ALambdaS518S0200000_46(this.$dispatcher, this.$loadInsertData, 136)), coroutineScope);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
