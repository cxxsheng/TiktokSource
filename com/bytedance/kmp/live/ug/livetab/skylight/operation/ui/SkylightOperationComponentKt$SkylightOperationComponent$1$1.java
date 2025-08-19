package com.bytedance.kmp.live.ug.livetab.skylight.operation.ui;

import X.C388910F6o;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.core.view.MotionEventCompat;
import com.bytedance.kmp.live.ug.livetab.skylight.operation.vm.ICommonOperationViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.SkylightOperationComponentKt$SkylightOperationComponent$1$1", f = "SkylightOperationComponent.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_13}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SkylightOperationComponentKt$SkylightOperationComponent$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LazyListState $listState;
    public final /* synthetic */ ICommonOperationViewModel $viewModel;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SkylightOperationComponentKt$SkylightOperationComponent$1$1(LazyListState lazyListState, ICommonOperationViewModel iCommonOperationViewModel, Continuation<? super SkylightOperationComponentKt$SkylightOperationComponent$1$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$viewModel = iCommonOperationViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SkylightOperationComponentKt$SkylightOperationComponent$1$1(this.$listState, this.$viewModel, continuation);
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
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(C388910F6o.LJIIL(new ALambdaS839S0100000_8(this.$listState, 113)));
            final ICommonOperationViewModel iCommonOperationViewModel = this.$viewModel;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0Evj
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    Pair pair = (Pair) obj2;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("range: ");
                    sb.append(((Number) pair.getFirst()).intValue());
                    sb.append(" to ");
                    sb.append(pair.getSecond());
                    C370440EXn.LIZ("SkylightOperationComponent", StringBuilderCache.release(sb));
                    Integer num = (Integer) pair.getSecond();
                    if (num != null) {
                        iCommonOperationViewModel.v2(((Number) pair.getFirst()).intValue(), num.intValue());
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
