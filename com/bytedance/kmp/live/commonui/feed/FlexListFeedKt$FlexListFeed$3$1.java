package com.bytedance.kmp.live.commonui.feed;

import X.C385460ExB;
import X.C385720Exb;
import X.C388910F6o;
import androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridState;
import java.util.Iterator;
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
import kotlin.ranges.IntRange;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@DebugMetadata(c = "com.bytedance.kmp.live.commonui.feed.FlexListFeedKt$FlexListFeed$3$1", f = "FlexListFeed.kt", i = {}, l = {120}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class FlexListFeedKt$FlexListFeed$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C385460ExB<P, R> $config;
    public final /* synthetic */ LazyStaggeredGridState $staggerGridListState;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexListFeedKt$FlexListFeed$3$1(C385460ExB<P, R> c385460ExB, LazyStaggeredGridState lazyStaggeredGridState, Continuation<? super FlexListFeedKt$FlexListFeed$3$1> continuation) {
        super(2, continuation);
        this.$config = c385460ExB;
        this.$staggerGridListState = lazyStaggeredGridState;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FlexListFeedKt$FlexListFeed$3$1(this.$config, this.$staggerGridListState, continuation);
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
            if (this.$config.LIZLLL.LIZ instanceof C385720Exb) {
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(C388910F6o.LJIIL(new ALambdaS839S0100000_8(this.$staggerGridListState, 89)));
                final C385460ExB<P, R> c385460ExB = this.$config;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.0ExK
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        IntRange intRange = new IntRange(((Number) ((Pair) obj2).getFirst()).intValue(), (((Number) r5.getFirst()).intValue() + ((Number) r5.getSecond()).intValue()) - 1);
                        Iterator<T> it = c385460ExB.LIZIZ.iterator();
                        while (it.hasNext()) {
                            ((InterfaceC385710Exa) it.next()).LJFF(intRange);
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (flowDistinctUntilChanged.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
        }
        return Unit.INSTANCE;
    }
}
