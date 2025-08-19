package defpackage;

import X.C326830Cko;
import X.C372010EbU;
import X.C388910F6o;
import Y.AObjectS490S0100000_8;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "ScrollWrapperKt$ScrollWrapper$2$1", f = "ScrollWrapper.kt", i = {}, l = {79}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class ScrollWrapperKt$ScrollWrapper$2$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function1<C326830Cko, Unit> $onScrollStateChanged;
    public final /* synthetic */ C372010EbU $scrollStateManager;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ScrollWrapperKt$ScrollWrapper$2$1(C372010EbU c372010EbU, Function1<? super C326830Cko, Unit> function1, Continuation<? super ScrollWrapperKt$ScrollWrapper$2$1> continuation) {
        super(2, continuation);
        this.$scrollStateManager = c372010EbU;
        this.$onScrollStateChanged = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ScrollWrapperKt$ScrollWrapper$2$1(this.$scrollStateManager, this.$onScrollStateChanged, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C326830Cko lambda$semisugar$invokeSuspend$lambda$0$0(C372010EbU c372010EbU) {
        return (C326830Cko) c372010EbU.LIZ.getValue();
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
            Flow flowLJIIL = C388910F6o.LJIIL(new AObjectS490S0100000_8(this.$scrollStateManager, 59));
            Duration.Companion companion = Duration.Companion;
            Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.m3543debounceHG0u8IE(flowLJIIL, DurationKt.toDuration(50, DurationUnit.MILLISECONDS)));
            final Function1<C326830Cko, Unit> function1 = this.$onScrollStateChanged;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0Ebc
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    function1.invoke(obj2);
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
