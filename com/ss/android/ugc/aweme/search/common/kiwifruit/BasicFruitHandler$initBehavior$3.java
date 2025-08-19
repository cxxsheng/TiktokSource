package com.ss.android.ugc.aweme.search.common.kiwifruit;

import X.C0EYI;
import com.ss.android.ugc.aweme.discover.commodity.view.NestedCoordinatorLayout;
import com.ss.android.ugc.aweme.search.common.kiwifruit.behavior.KiwiFruitBehavior;
import kotlin.KotlinNothingValueException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler$initBehavior$3", f = "KiwiFruitHandler.kt", i = {}, l = {654}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class BasicFruitHandler$initBehavior$3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ KiwiFruitBehavior<NestedCoordinatorLayout> $behavior;
    public int label;
    public final /* synthetic */ BasicFruitHandler this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicFruitHandler$initBehavior$3(BasicFruitHandler basicFruitHandler, KiwiFruitBehavior<NestedCoordinatorLayout> kiwiFruitBehavior, Continuation<? super BasicFruitHandler$initBehavior$3> continuation) {
        super(2, continuation);
        this.this$0 = basicFruitHandler;
        this.$behavior = kiwiFruitBehavior;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new BasicFruitHandler$initBehavior$3(this.this$0, this.$behavior, continuation);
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
            MutableSharedFlow<C0EYI> mutableSharedFlow = this.this$0.LJIIJ().LIZIZ;
            final BasicFruitHandler basicFruitHandler = this.this$0;
            final KiwiFruitBehavior<NestedCoordinatorLayout> kiwiFruitBehavior = this.$behavior;
            FlowCollector<? super C0EYI> flowCollector = new FlowCollector() { // from class: X.0EuW
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    C0EYI c0eyi = (C0EYI) obj2;
                    basicFruitHandler.LJIIJ().LJI(c0eyi.LIZ);
                    if (c0eyi.LIZIZ) {
                        kiwiFruitBehavior.LJII(c0eyi.LIZ, true);
                    } else {
                        kiwiFruitBehavior.LJII(c0eyi.LIZ, false);
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        throw new KotlinNothingValueException();
    }
}
