package com.ss.android.ugc.aweme.tools.infini.quicksave;

import java.security.SecureRandom;
import java.util.Random;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.quicksave.InfiniQuickSaveComponent$startLoadingProgress$1", f = "InfiniQuickSaveComponent.kt", i = {0}, l = {980}, m = "invokeSuspend", n = {"random"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class InfiniQuickSaveComponent$startLoadingProgress$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ long $loadingTime;
    public Object L$0;
    public int label;
    public final /* synthetic */ InfiniQuickSaveComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfiniQuickSaveComponent$startLoadingProgress$1(InfiniQuickSaveComponent infiniQuickSaveComponent, long j, Continuation<? super InfiniQuickSaveComponent$startLoadingProgress$1> continuation) {
        super(2, continuation);
        this.this$0 = infiniQuickSaveComponent;
        this.$loadingTime = j;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new InfiniQuickSaveComponent$startLoadingProgress$1(this.this$0, this.$loadingTime, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Random secureRandom;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                secureRandom = (Random) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            this.this$0.p = 0.1d;
            secureRandom = new SecureRandom();
        }
        do {
            double d = 1;
            if (d - this.this$0.p > 1.0E-4d) {
                double dMax = Math.max((0.1d - (this.this$0.p * 0.1d)) * ((secureRandom.nextDouble() * 0.4d) + 0.6d) * Math.max(0.3d, d - ((this.$loadingTime * 0.015d) * 0.001d)), 1.0E-4d);
                InfiniQuickSaveComponent infiniQuickSaveComponent = this.this$0;
                double d2 = infiniQuickSaveComponent.p + (dMax * (30 / 250.0d));
                infiniQuickSaveComponent.p = d2;
                infiniQuickSaveComponent.u.postValue(Integer.valueOf((int) (d2 * 100)));
                this.L$0 = secureRandom;
                this.label = 1;
            } else {
                return Unit.INSTANCE;
            }
        } while (DelayKt.delay(30L, this) != coroutine_suspended);
        return coroutine_suspended;
    }
}
