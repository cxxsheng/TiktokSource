package com.ss.android.ugc.aweme.payment.adcharge;

import X.C1681230tk6;
import X.C1693640u47;
import X.C1694220u53;
import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.adcharge.ADChargeFeedComponent$showAdDirectly$3$onHasFullRight$1", f = "ADChargeFeedComponent.kt", i = {}, l = {686}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class ADChargeFeedComponent$showAdDirectly$3$onHasFullRight$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1694220u53 $params;
    public final /* synthetic */ C1693640u47 $result;
    public int label;
    public final /* synthetic */ ADChargeFeedComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ADChargeFeedComponent$showAdDirectly$3$onHasFullRight$1(ADChargeFeedComponent aDChargeFeedComponent, C1693640u47 c1693640u47, C1694220u53 c1694220u53, Continuation<? super ADChargeFeedComponent$showAdDirectly$3$onHasFullRight$1> continuation) {
        super(2, continuation);
        this.this$0 = aDChargeFeedComponent;
        this.$result = c1693640u47;
        this.$params = c1694220u53;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ADChargeFeedComponent$showAdDirectly$3$onHasFullRight$1(this.this$0, this.$result, this.$params, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableSharedFlow<C1693640u47> mutableSharedFlow;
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
            C1681230tk6 c1681230tk6 = (C1681230tk6) this.this$0.L.getValue();
            if (c1681230tk6 != null && (mutableSharedFlow = c1681230tk6.a) != null) {
                C1693640u47 c1693640u47 = this.$result;
                C1694220u53 c1694220u53 = this.$params;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("请求发放奖励成功 ");
                sb.append(c1694220u53);
                Log.i("ADChargeFeedComponent", StringBuilderCache.release(sb));
                this.label = 1;
                if (mutableSharedFlow.emit(c1693640u47, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
