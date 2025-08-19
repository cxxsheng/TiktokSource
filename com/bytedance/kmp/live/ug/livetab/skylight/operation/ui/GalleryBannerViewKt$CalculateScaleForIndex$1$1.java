package com.bytedance.kmp.live.ug.livetab.skylight.operation.ui;

import X.C385870Exq;
import X.C388910F6o;
import androidx.compose.foundation.lazy.LazyListState;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.bytedance.kmp.live.ug.livetab.skylight.operation.ui.GalleryBannerViewKt$CalculateScaleForIndex$1$1", f = "GalleryBannerView.kt", i = {}, l = {91}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class GalleryBannerViewKt$CalculateScaleForIndex$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Function2<Integer, Float, Unit> $callback;
    public final /* synthetic */ C385870Exq $cardInfo;
    public final /* synthetic */ LazyListState $listState;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public GalleryBannerViewKt$CalculateScaleForIndex$1$1(LazyListState lazyListState, C385870Exq c385870Exq, Function2<? super Integer, ? super Float, Unit> function2, Continuation<? super GalleryBannerViewKt$CalculateScaleForIndex$1$1> continuation) {
        super(2, continuation);
        this.$listState = lazyListState;
        this.$cardInfo = c385870Exq;
        this.$callback = function2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GalleryBannerViewKt$CalculateScaleForIndex$1$1(this.$listState, this.$cardInfo, this.$callback, continuation);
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
            Flow flowLJIIL = C388910F6o.LJIIL(new ALambdaS839S0100000_8(this.$listState, 110));
            final LazyListState lazyListState = this.$listState;
            final C385870Exq c385870Exq = this.$cardInfo;
            final Function2<Integer, Float, Unit> function2 = this.$callback;
            FlowCollector flowCollector = new FlowCollector() { // from class: X.0Evs
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    boolean zBooleanValue = ((Boolean) ((Pair) obj2).getSecond()).booleanValue();
                    InterfaceC384660Evt interfaceC384660EvtLJIIIIZZ = lazyListState.LJIIIIZZ();
                    C385870Exq c385870Exq2 = c385870Exq;
                    Function2<Integer, Float, Unit> function22 = function2;
                    for (InterfaceC384620Evp interfaceC384620Evp : interfaceC384660EvtLJIIIIZZ.LIZ()) {
                        float fCoerceIn = ((1.0f - RangesKt___RangesKt.coerceIn(Math.abs((interfaceC384620Evp.getOffset() + (interfaceC384620Evp.getSize() / 2)) - (interfaceC384660EvtLJIIIIZZ.LJIIIZ() + (((int) (interfaceC384660EvtLJIIIIZZ.LJII() >> 32)) / 2))) / (((int) (interfaceC384660EvtLJIIIIZZ.LJII() >> 32)) / 2.0f), 0.0f, 1.0f)) * 0.11f) + 1.0f;
                        if (fCoerceIn == 1.11f && !zBooleanValue) {
                            c385870Exq2.LJI.invoke(Boxing.boxInt(interfaceC384620Evp.getIndex()));
                        }
                        function22.invoke(Boxing.boxInt(interfaceC384620Evp.getIndex()), Boxing.boxFloat(fCoerceIn));
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flowLJIIL.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
