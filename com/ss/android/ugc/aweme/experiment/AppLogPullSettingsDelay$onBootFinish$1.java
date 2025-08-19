package com.ss.android.ugc.aweme.experiment;

import X.C01EL;
import X.C01EM;
import X.C341801Ef;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.experiment.AppLogPullSettingsDelay$onBootFinish$1", f = "AppLogPullSettingsDelayAB.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes33.dex */
public final class AppLogPullSettingsDelay$onBootFinish$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;

    public AppLogPullSettingsDelay$onBootFinish$1(Continuation<? super AppLogPullSettingsDelay$onBootFinish$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AppLogPullSettingsDelay$onBootFinish$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            if (((Boolean) C01EM.LJFF.LIZ.getValue()).booleanValue()) {
                AppLogPullSettingsDelay appLogPullSettingsDelay = AppLogPullSettingsDelay.a;
                AppLogPullSettingsDelay.LIZIZ();
            }
            if (((Boolean) C01EL.LJFF.LIZ.getValue()).booleanValue()) {
                AppLogPullSettingsDelay appLogPullSettingsDelay2 = AppLogPullSettingsDelay.a;
                AppLogPullSettingsDelay.LIZ();
            }
            long jLongValue = ((Number) C341801Ef.LIZ.getValue()).longValue();
            this.label = 1;
            if (DelayKt.delay(jLongValue, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AppLogPullSettingsDelay appLogPullSettingsDelay3 = AppLogPullSettingsDelay.a;
        if (((Boolean) C01EM.LJFF.LIZLLL.getValue()).booleanValue()) {
            AppLogPullSettingsDelay.LIZIZ();
        }
        if (((Boolean) C01EL.LJFF.LIZLLL.getValue()).booleanValue()) {
            AppLogPullSettingsDelay.LIZ();
        }
        return Unit.INSTANCE;
    }
}
