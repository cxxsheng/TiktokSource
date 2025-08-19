package com.ss.android.ugc.aweme.longervideo.landscape.optimize;

import X.C23690099x;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.longervideo.landscape.optimize.LandscapeFeedManager$enterPlayObserver$1$onChanged$1", f = "LandscapeFeedManager.kt", i = {0}, l = {122}, m = "invokeSuspend", n = {"$this$launchWhenResumed"}, s = {"L$0"})
/* loaded from: classes45.dex */
public final class LandscapeFeedManager$enterPlayObserver$1$onChanged$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $delayTimes;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C23690099x this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeFeedManager$enterPlayObserver$1$onChanged$1(long j, C23690099x c23690099x, Continuation<? super LandscapeFeedManager$enterPlayObserver$1$onChanged$1> continuation) {
        super(2, continuation);
        this.$delayTimes = j;
        this.this$0 = c23690099x;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LandscapeFeedManager$enterPlayObserver$1$onChanged$1 landscapeFeedManager$enterPlayObserver$1$onChanged$1 = new LandscapeFeedManager$enterPlayObserver$1$onChanged$1(this.$delayTimes, this.this$0, continuation);
        landscapeFeedManager$enterPlayObserver$1$onChanged$1.L$0 = obj;
        return landscapeFeedManager$enterPlayObserver$1$onChanged$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        CoroutineScope coroutineScope;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                coroutineScope = (CoroutineScope) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            coroutineScope = (CoroutineScope) this.L$0;
            long j = this.$delayTimes;
            this.L$0 = coroutineScope;
            this.label = 1;
            if (DelayKt.delay(j, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        CoroutineScopeKt.ensureActive(coroutineScope);
        this.this$0.LIZJ();
        return Unit.INSTANCE;
    }
}
