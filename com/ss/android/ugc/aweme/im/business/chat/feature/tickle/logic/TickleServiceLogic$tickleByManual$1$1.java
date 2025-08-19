package com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic;

import com.GlobalProxyLancet;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chat.feature.tickle.logic.TickleServiceLogic$tickleByManual$1$1", f = "TickleServiceLogic.kt", i = {}, l = {ReportExperiment.MASK_REPORT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class TickleServiceLogic$tickleByManual$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Message $message;
    public int label;
    public final /* synthetic */ TickleServiceLogic this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TickleServiceLogic$tickleByManual$1$1(TickleServiceLogic tickleServiceLogic, Message message, Continuation<? super TickleServiceLogic$tickleByManual$1$1> continuation) {
        super(2, continuation);
        this.this$0 = tickleServiceLogic;
        this.$message = message;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TickleServiceLogic$tickleByManual$1$1(this.this$0, this.$message, continuation);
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
            TickleServiceLogic tickleServiceLogic = this.this$0;
            Message message = this.$message;
            this.label = 1;
            tickleServiceLogic.getClass();
            Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new TickleServiceLogic$sendTickle$2(tickleServiceLogic, message, null), this);
            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
