package com.ss.android.ugc.aweme.aggregation.presenter;

import X.C1387960m75;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.sticker.data.OptionsBean;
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
import kotlinx.coroutines.flow.MutableSharedFlow;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aggregation.presenter.AggregatedItemTransferPresenter$realObserve$13", f = "AggregatedItemTransferPresenter.kt", i = {}, l = {135}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AggregatedItemTransferPresenter$realObserve$13 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ C1387960m75 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AggregatedItemTransferPresenter$realObserve$13(C1387960m75 c1387960m75, Continuation<? super AggregatedItemTransferPresenter$realObserve$13> continuation) {
        super(2, continuation);
        this.this$0 = c1387960m75;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AggregatedItemTransferPresenter$realObserve$13(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        MutableSharedFlow<OptionsBean> mutableSharedFlow;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            final C1387960m75 c1387960m75 = this.this$0;
            FeedItemFragmentVM feedItemFragmentVM = c1387960m75.LIZLLL;
            if (feedItemFragmentVM != null && (mutableSharedFlow = feedItemFragmentVM.d6) != null) {
                FlowCollector<? super OptionsBean> flowCollector = new FlowCollector() { // from class: X.0GtL
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation continuation) {
                        MutableSharedFlow<OptionsBean> mutableSharedFlow2;
                        FeedItemFragmentVM feedItemFragmentVM2 = c1387960m75.LIZIZ;
                        if (feedItemFragmentVM2 != null && (mutableSharedFlow2 = feedItemFragmentVM2.d6) != null) {
                            Boxing.boxBoolean(mutableSharedFlow2.tryEmit(obj2));
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 1;
                if (mutableSharedFlow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return Unit.INSTANCE;
            }
        }
        throw new KotlinNothingValueException();
    }
}
