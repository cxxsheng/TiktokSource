package com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service;

import X.C0GJK;
import X.C0GK4;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.ai.task.service.AIGCLoraServiceTaskBizImpl$submitLoraAiProcessTask$2", f = "AIGCLoraServiceTaskBizImpl.kt", i = {}, l = {CameraPositionSearchWaitTime.DEFAULT}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCLoraServiceTaskBizImpl$submitLoraAiProcessTask$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C0GK4>, Object> {
    public final /* synthetic */ C0GJK $bizCallback;
    public int label;
    public final /* synthetic */ AIGCLoraServiceTaskBizImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCLoraServiceTaskBizImpl$submitLoraAiProcessTask$2(AIGCLoraServiceTaskBizImpl aIGCLoraServiceTaskBizImpl, C0GJK c0gjk, Continuation<? super AIGCLoraServiceTaskBizImpl$submitLoraAiProcessTask$2> continuation) {
        super(2, continuation);
        this.this$0 = aIGCLoraServiceTaskBizImpl;
        this.$bizCallback = c0gjk;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCLoraServiceTaskBizImpl$submitLoraAiProcessTask$2(this.this$0, this.$bizCallback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C0GK4> continuation) {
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
            AIGCLoraServiceTaskBizImpl aIGCLoraServiceTaskBizImpl = this.this$0;
            C0GJK c0gjk = this.$bizCallback;
            ALambdaS482S0200000_9 aLambdaS482S0200000_9 = new ALambdaS482S0200000_9(aIGCLoraServiceTaskBizImpl, c0gjk, 228);
            this.label = 1;
            aIGCLoraServiceTaskBizImpl.getClass();
            obj = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new AIGCLoraServiceTaskBizImpl$submitLoraAiProcessAfterCheckPortraitModel$2(aIGCLoraServiceTaskBizImpl, aLambdaS482S0200000_9, c0gjk, null), this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
