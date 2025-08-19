package com.ss.android.ugc.aweme.commercialize.search.util;

import X.C097L;
import android.os.SystemClock;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.search.experiment.SearchAdPerfOptimizationAB;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commercialize.search.util.SearchAdPerfMeasureUtilsKt$collectOnMainScope$1", f = "SearchAdPerfMeasureUtils.kt", i = {}, l = {81}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class SearchAdPerfMeasureUtilsKt$collectOnMainScope$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Flow<C097L> $this_collectOnMainScope;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SearchAdPerfMeasureUtilsKt$collectOnMainScope$1(Flow<? extends C097L> flow, Continuation<? super SearchAdPerfMeasureUtilsKt$collectOnMainScope$1> continuation) {
        super(2, continuation);
        this.$this_collectOnMainScope = flow;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        SearchAdPerfMeasureUtilsKt$collectOnMainScope$1 searchAdPerfMeasureUtilsKt$collectOnMainScope$1 = new SearchAdPerfMeasureUtilsKt$collectOnMainScope$1(this.$this_collectOnMainScope, continuation);
        searchAdPerfMeasureUtilsKt$collectOnMainScope$1.L$0 = obj;
        return searchAdPerfMeasureUtilsKt$collectOnMainScope$1;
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
            final CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            Flow<C097L> flow = this.$this_collectOnMainScope;
            FlowCollector<? super C097L> flowCollector = new FlowCollector() { // from class: X.097J
                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj2, Continuation continuation) {
                    long jElapsedRealtime;
                    C373310Eda c373310Eda;
                    C097L c097l = (C097L) obj2;
                    if ((c097l instanceof C097N) && (c373310Eda = (C373310Eda) coroutineScope.getCoroutineContext().get(C373310Eda.b)) != null) {
                        c373310Eda.a = ((C097N) c097l).LIZ;
                    }
                    long jElapsedRealtime2 = 0;
                    if (c097l instanceof C097M) {
                        C373310Eda c373310Eda2 = (C373310Eda) coroutineScope.getCoroutineContext().get(C373310Eda.b);
                        if (c373310Eda2 != null) {
                            jElapsedRealtime = SystemClock.elapsedRealtime() - c373310Eda2.a;
                        } else {
                            jElapsedRealtime = 0;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("is_success", 1);
                        eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
                        eventMapBuilderNewBuilder.appendParam("url", ((C097M) c097l).LIZ);
                        eventMapBuilderNewBuilder.appendParam("ab_value", String.valueOf(SearchAdPerfOptimizationAB.LIZ()));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ad_lynx_load_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.search.util.SearchAdPerfMeasureUtilsKt", "com.ss.android.ugc.aweme.commercialize.search.util.SearchAdPerfMeasureUtilsKt$collectOnMainScope$1$1", "emit", "(Lcom/ss/android/ugc/aweme/commercialize/search/util/SearchAdLynxLoadState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "0");
                    }
                    if (c097l instanceof C097K) {
                        C373310Eda c373310Eda3 = (C373310Eda) coroutineScope.getCoroutineContext().get(C373310Eda.b);
                        if (c373310Eda3 != null) {
                            jElapsedRealtime2 = SystemClock.elapsedRealtime() - c373310Eda3.a;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("is_success", 0);
                        eventMapBuilderNewBuilder2.appendParam("duration", jElapsedRealtime2);
                        C097K c097k = (C097K) c097l;
                        eventMapBuilderNewBuilder2.appendParam("url", c097k.LIZ);
                        eventMapBuilderNewBuilder2.appendParam("failure_reason", c097k.LIZIZ);
                        eventMapBuilderNewBuilder2.appendParam("ab_value", String.valueOf(SearchAdPerfOptimizationAB.LIZ()));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ad_lynx_load_result", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.commercialize.search.util.SearchAdPerfMeasureUtilsKt", "com.ss.android.ugc.aweme.commercialize.search.util.SearchAdPerfMeasureUtilsKt$collectOnMainScope$1$1", "emit", "(Lcom/ss/android/ugc/aweme/commercialize/search/util/SearchAdLynxLoadState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "0");
                    }
                    return Unit.INSTANCE;
                }
            };
            this.label = 1;
            if (flow.collect(flowCollector, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
