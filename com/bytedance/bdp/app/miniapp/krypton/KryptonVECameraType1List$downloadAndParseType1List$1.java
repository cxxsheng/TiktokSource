package com.bytedance.bdp.app.miniapp.krypton;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;

@DebugMetadata(c = "com.bytedance.bdp.app.miniapp.krypton.KryptonVECameraType1List$downloadAndParseType1List$1", f = "KryptonVECameraType1List.kt", i = {}, l = {BalanceExecutionNormalHighType0.ID}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class KryptonVECameraType1List$downloadAndParseType1List$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Job $job;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KryptonVECameraType1List$downloadAndParseType1List$1(Job job, Continuation<? super KryptonVECameraType1List$downloadAndParseType1List$1> continuation) {
        super(2, continuation);
        this.$job = job;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new KryptonVECameraType1List$downloadAndParseType1List$1(this.$job, continuation);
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
            Job job = this.$job;
            this.label = 1;
            if (job.join(this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
