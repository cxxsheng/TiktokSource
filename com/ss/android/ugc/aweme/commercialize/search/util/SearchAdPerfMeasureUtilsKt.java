package com.ss.android.ugc.aweme.commercialize.search.util;

import X.C097L;
import X.C2322508we;
import X.C373310Eda;
import X.C877570YOa;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.search.experiment.SearchAdPerfOptimizationAB;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;

/* loaded from: classes45.dex */
public final class SearchAdPerfMeasureUtilsKt {
    public static final CoroutineScope LIZIZ() {
        CompletableJob completableJobSupervisorJob$default = SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null);
        return CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(completableJobSupervisorJob$default).plus(new C2322508we(CoroutineExceptionHandler.Key)));
    }

    public static final void LIZ(MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope) {
        Intrinsics.checkNotNullParameter(mutableSharedFlow, "<this>");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, new C373310Eda(), null, new SearchAdPerfMeasureUtilsKt$collectOnMainScope$1(mutableSharedFlow, null), 2, null);
    }

    public static final void LIZJ(String method, Function0 block) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(block, "block");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        block.invoke();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("method", method);
        eventMapBuilderNewBuilder.appendParam("duration", String.valueOf(SystemClock.elapsedRealtime() - jElapsedRealtime));
        eventMapBuilderNewBuilder.appendParam("ab_value", String.valueOf(SearchAdPerfOptimizationAB.LIZ()));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_ad_perf_log", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.search.util.SearchAdPerfMeasureUtilsKt", "com.ss.android.ugc.aweme.commercialize.search.util.SearchAdPerfMeasureUtilsKt", "measureFuncExecutionTime", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", ProfileManager.VERSION);
    }

    public static final Job LIZLLL(List<? extends C877570YOa> elements, Function1<? super C877570YOa, Unit> realAction) {
        Intrinsics.checkNotNullParameter(elements, "elements");
        Intrinsics.checkNotNullParameter(realAction, "realAction");
        ArrayList arrayList = new ArrayList();
        for (Object obj : elements) {
            if (((C877570YOa) obj).LJIJ().getFirst().booleanValue()) {
                arrayList.add(obj);
            }
        }
        return FlowKt.launchIn(FlowKt.m3542catch(FlowKt.onCompletion(FlowKt.onEach(FlowKt.asFlow(arrayList), new SearchAdPerfMeasureUtilsKt$scheduleLazyJob$2(realAction, null)), new SearchAdPerfMeasureUtilsKt$scheduleLazyJob$3(null)), new SearchAdPerfMeasureUtilsKt$scheduleLazyJob$4(null)), LIZIZ());
    }

    public static final void LJ(MutableSharedFlow mutableSharedFlow, CoroutineScope coroutineScope, C097L newValue) {
        Intrinsics.checkNotNullParameter(mutableSharedFlow, "<this>");
        Intrinsics.checkNotNullParameter(newValue, "newValue");
        if (coroutineScope == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SearchAdPerfMeasureUtilsKt$sendValue$1(mutableSharedFlow, newValue, null), 3, null);
    }
}
