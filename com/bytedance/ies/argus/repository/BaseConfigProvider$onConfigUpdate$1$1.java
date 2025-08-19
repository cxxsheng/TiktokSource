package com.bytedance.ies.argus.repository;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;

@DebugMetadata(c = "com.bytedance.ies.argus.repository.BaseConfigProvider$onConfigUpdate$1$1", f = "ArgusConfigManager.kt", i = {}, l = {255}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class BaseConfigProvider$onConfigUpdate$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<T, Unit> $callback;
    public final /* synthetic */ StateFlow<T> $flow;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseConfigProvider$onConfigUpdate$1$1(StateFlow<? extends T> stateFlow, Function1<? super T, Unit> function1, Continuation<? super BaseConfigProvider$onConfigUpdate$1$1> continuation) {
        super(2, continuation);
        this.$flow = stateFlow;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        BaseConfigProvider$onConfigUpdate$1$1 baseConfigProvider$onConfigUpdate$1$1 = new BaseConfigProvider$onConfigUpdate$1$1(this.$flow, this.$callback, continuation);
        baseConfigProvider$onConfigUpdate$1$1.L$0 = obj;
        return baseConfigProvider$onConfigUpdate$1$1;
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
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            SharedFlow sharedFlow = this.$flow;
            final Function1<T, Unit> function1 = this.$callback;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.08xO
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(T t2, Continuation<? super Unit> continuation) {
                    try {
                        Function1<T, Unit> function12 = function1;
                        if (function12 != null) {
                            function12.invoke(t2);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.ar.rep.BaseConfigProvider$onConfigUpdate$1$1$1", "emit", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(coroutineScope.getClass().getSimpleName());
                        sb.append(" collector invoke error: ");
                        sb.append(e.getMessage());
                        C1524950pg2.LIZIZ("ArgusConfigManager", StringBuilderCache.release(sb), null, 12);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (sharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
