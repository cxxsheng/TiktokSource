package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import X.C973600bKl;
import X.InterfaceC972330bIi;
import com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.container.impl.refresh.NearbyC2RefreshHandler$RefreshHandler$onTriggerScene$3$1", f = "NearbyC2RefreshHandler.kt", i = {}, l = {277}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class NearbyC2RefreshHandler$RefreshHandler$onTriggerScene$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C973600bKl $it;
    public int label;
    public final /* synthetic */ NearbyC2RefreshHandler.RefreshHandler<InterfaceC972330bIi, Object> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NearbyC2RefreshHandler$RefreshHandler$onTriggerScene$3$1(NearbyC2RefreshHandler.RefreshHandler<InterfaceC972330bIi, Object> refreshHandler, C973600bKl c973600bKl, Continuation<? super NearbyC2RefreshHandler$RefreshHandler$onTriggerScene$3$1> continuation) {
        super(2, continuation);
        this.this$0 = refreshHandler;
        this.$it = c973600bKl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NearbyC2RefreshHandler$RefreshHandler$onTriggerScene$3$1(this.this$0, this.$it, continuation);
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
            NearbyC2RefreshHandler.RefreshHandler<InterfaceC972330bIi, Object> refreshHandler = this.this$0;
            C973600bKl c973600bKl = this.$it;
            this.label = 1;
            if (refreshHandler.LIZIZ(c973600bKl, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
