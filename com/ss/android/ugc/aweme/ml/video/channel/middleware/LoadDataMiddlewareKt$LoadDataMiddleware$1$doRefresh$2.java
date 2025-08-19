package com.ss.android.ugc.aweme.ml.video.channel.middleware;

import X.C0M4N;
import X.C1B32;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.RefreshOptSetting;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.ml.video.channel.middleware.LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$2", f = "LoadDataMiddleware.kt", i = {}, l = {110}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes42.dex */
public final class LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0M4N $dispatcher;
    public int label;
    public final /* synthetic */ LoadDataMiddlewareKt$LoadDataMiddleware$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$2(LoadDataMiddlewareKt$LoadDataMiddleware$1 loadDataMiddlewareKt$LoadDataMiddleware$1, C0M4N c0m4n, Continuation<? super LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$2> continuation) {
        super(2, continuation);
        this.this$0 = loadDataMiddlewareKt$LoadDataMiddleware$1;
        this.$dispatcher = c0m4n;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LoadDataMiddlewareKt$LoadDataMiddleware$1$doRefresh$2(this.this$0, this.$dispatcher, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Job job;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            Job job2 = this.this$0.LIZJ;
            if (job2 != null && job2.isActive()) {
                if (Intrinsics.areEqual(RefreshOptSetting.LIZ().LIZ(), Boxing.boxBoolean(false)) && (job = this.this$0.LIZJ) != null) {
                    this.label = 1;
                    if (JobKt.cancelAndJoin(job, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                }
            }
            return Unit.INSTANCE;
        }
        this.$dispatcher.Ej0(C1B32.LIZ, false);
        return Unit.INSTANCE;
    }
}
