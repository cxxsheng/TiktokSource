package com.ss.android.ugc.aweme.account.business.popview;

import X.C0VW1;
import X.C0VWM;
import X.C0VWO;
import X.C549160LYx;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.AwemeAccountStrategyService;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.account.business.popview.BaseOneKeyLoginGuideTask$realRunAsyncTask$1", f = "BaseOneKeyLoginGuideTask.kt", i = {}, l = {122}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes13.dex */
public final class BaseOneKeyLoginGuideTask$realRunAsyncTask$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ BaseOneKeyLoginGuideTask this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseOneKeyLoginGuideTask$realRunAsyncTask$1(BaseOneKeyLoginGuideTask baseOneKeyLoginGuideTask, Continuation<? super BaseOneKeyLoginGuideTask$realRunAsyncTask$1> continuation) {
        super(2, continuation);
        this.this$0 = baseOneKeyLoginGuideTask;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BaseOneKeyLoginGuideTask$realRunAsyncTask$1(this.this$0, continuation);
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
            AwemeAccountStrategyService.LIZ.getClass();
            AwemeAccountStrategyService awemeAccountStrategyServiceLIZ = C0VW1.LIZ();
            C0VWO c0vwo = this.this$0.e;
            this.label = 1;
            obj = awemeAccountStrategyServiceLIZ.LJFF(c0vwo, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C0VWM c0vwm = (C0VWM) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set async result: ");
        sb.append(c0vwm);
        AccountLog.LIZJ("AccountLoginGuidePlatformization", StringBuilderCache.release(sb));
        C549160LYx.LIZ(this.this$0, c0vwm.LIZ);
        return Unit.INSTANCE;
    }
}
