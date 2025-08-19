package com.bytedance.kmp.live.commonui.feed;

import X.AbstractC385490ExE;
import X.C385460ExB;
import com.bytedance.kmp.live.ug.livetab.skylight.util.OperationPageALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes54.dex */
public final class FlexListDataRepository<P, R> {
    public final C385460ExB<P, R> LIZ;
    public final CoroutineScope LIZIZ;
    public Job LIZJ;
    public final MutableStateFlow<AbstractC385490ExE<P, R>> LIZLLL;
    public final StateFlow<AbstractC385490ExE<P, R>> LJ;

    public final void LIZ(QueryType queryType) {
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlexListDataRepository loadMore start ");
        sb.append(queryType.name());
        OperationPageALogger.LIZIZ(StringBuilderCache.release(sb));
        Job job = this.LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.LIZJ = BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, Dispatchers.getMain().getImmediate(), null, new FlexListDataRepository$loadMore$1(this, queryType, null), 2, null);
    }

    public final void LIZIZ(QueryType queryType) {
        Intrinsics.checkNotNullParameter(queryType, "queryType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FlexListDataRepository refresh start ");
        sb.append(queryType.name());
        OperationPageALogger.LIZIZ(StringBuilderCache.release(sb));
        Job job = this.LIZJ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.LIZJ = BuildersKt__Builders_commonKt.launch$default(this.LIZIZ, Dispatchers.getMain().getImmediate(), null, new FlexListDataRepository$refresh$1(this, queryType, null), 2, null);
    }

    public FlexListDataRepository(C385460ExB<P, R> config, CoroutineScope viewModelScope) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(viewModelScope, "viewModelScope");
        this.LIZ = config;
        this.LIZIZ = viewModelScope;
        MutableStateFlow<AbstractC385490ExE<P, R>> MutableStateFlow = StateFlowKt.MutableStateFlow(null);
        this.LIZLLL = MutableStateFlow;
        this.LJ = FlowKt.asStateFlow(MutableStateFlow);
    }
}
