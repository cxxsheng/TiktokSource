package com.ss.android.ugc.aweme.payment.feedrefresh.business.series;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.request.CustomizedFreeStrategyRequest;
import java.util.HashSet;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.business.series.SeriesPaymentRefreshComponent$checkCustomizedFreeStrategy$1$1", f = "SeriesPaymentRefreshComponent.kt", i = {}, l = {466}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class SeriesPaymentRefreshComponent$checkCustomizedFreeStrategy$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Aweme $it;
    public int label;
    public final /* synthetic */ SeriesPaymentRefreshComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SeriesPaymentRefreshComponent$checkCustomizedFreeStrategy$1$1(SeriesPaymentRefreshComponent seriesPaymentRefreshComponent, Aweme aweme, Continuation<? super SeriesPaymentRefreshComponent$checkCustomizedFreeStrategy$1$1> continuation) {
        super(2, continuation);
        this.this$0 = seriesPaymentRefreshComponent;
        this.$it = aweme;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SeriesPaymentRefreshComponent$checkCustomizedFreeStrategy$1$1(this.this$0, this.$it, continuation);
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
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$it, null);
            this.label = 1;
            if (BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, anonymousClass1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.payment.feedrefresh.business.series.SeriesPaymentRefreshComponent$checkCustomizedFreeStrategy$1$1$1", f = "SeriesPaymentRefreshComponent.kt", i = {}, l = {475, 476}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.payment.feedrefresh.business.series.SeriesPaymentRefreshComponent$checkCustomizedFreeStrategy$1$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public final /* synthetic */ Aweme $it;
        public int label;
        public final /* synthetic */ SeriesPaymentRefreshComponent this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(SeriesPaymentRefreshComponent seriesPaymentRefreshComponent, Aweme aweme, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = seriesPaymentRefreshComponent;
            this.$it = aweme;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.this$0, this.$it, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String str;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        ResultKt.throwOnFailure(obj);
                        return Unit.INSTANCE;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                if (Intrinsics.areEqual(this.this$0.getEventType(), "playlet")) {
                    str = "feed_to_drama";
                } else if (Intrinsics.areEqual(this.$it.getPlaySlideMethod(), "nature_slide")) {
                    str = "feed_to_continuation";
                } else {
                    str = "feed";
                }
                HashSet<String> hashSet = CustomizedFreeStrategyRequest.LIZ;
                Aweme aweme = this.$it;
                this.label = 1;
                obj = CustomizedFreeStrategyRequest.LIZ(aweme, str);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            final Flow flow = (Flow) obj;
            if (flow != null) {
                final SeriesPaymentRefreshComponent seriesPaymentRefreshComponent = this.this$0;
                final Aweme aweme2 = this.$it;
                FlowCollector flowCollector = new FlowCollector() { // from class: X.08zB
                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj2, Continuation<? super Unit> continuation) {
                        Object objLLJIJIL = seriesPaymentRefreshComponent.LLJIJIL(((Result) obj2).m1875unboximpl(), flow, aweme2, 3, continuation);
                        if (objLLJIJIL == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                            return objLLJIJIL;
                        }
                        return Unit.INSTANCE;
                    }
                };
                this.label = 2;
                if (flow.collect(flowCollector, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }
}
