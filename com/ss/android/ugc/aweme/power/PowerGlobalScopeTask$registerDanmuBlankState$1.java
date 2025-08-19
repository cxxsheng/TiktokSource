package com.ss.android.ugc.aweme.power;

import androidx.core.view.MotionEventCompat;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.power.PowerGlobalScopeTask$registerDanmuBlankState$1", f = "PowerGlobalScopeTask.kt", i = {}, l = {MotionEventCompat.AXIS_LTRIGGER}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class PowerGlobalScopeTask$registerDanmuBlankState$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ StateFlow<Boolean> $stateFlow;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PowerGlobalScopeTask$registerDanmuBlankState$1(StateFlow<Boolean> stateFlow, Continuation<? super PowerGlobalScopeTask$registerDanmuBlankState$1> continuation) {
        super(2, continuation);
        this.$stateFlow = stateFlow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PowerGlobalScopeTask$registerDanmuBlankState$1(this.$stateFlow, continuation);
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
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            StateFlow<Boolean> stateFlow = this.$stateFlow;
            FlowCollector<? super Boolean> flowCollector = new FlowCollector() { // from class: X.08wz
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                    InterfaceC20154913mq interfaceC20154913mq = C2324708x0.LIZ;
                    if (interfaceC20154913mq != null) {
                        interfaceC20154913mq.LIZ(Boxing.boxBoolean(zBooleanValue));
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (stateFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
