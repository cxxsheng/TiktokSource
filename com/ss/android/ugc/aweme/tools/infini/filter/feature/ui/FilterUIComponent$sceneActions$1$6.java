package com.ss.android.ugc.aweme.tools.infini.filter.feature.ui;

import X.C1369280lcx;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS489S0200000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes9.dex */
public /* synthetic */ class FilterUIComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function1<C1369280lcx, Unit> {
    public FilterUIComponent$sceneActions$1$6(Object obj) {
        super(1, obj, FilterUIComponent.class, "mobShowFilter", "mobShowFilter(Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/model/FilterContentModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1369280lcx c1369280lcx) {
        invoke2(c1369280lcx);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1369280lcx c1369280lcx) {
        FilterUIComponent filterUIComponent = (FilterUIComponent) this.receiver;
        filterUIComponent.getClass();
        CreativeMonitorExperiment.LJII("show_filter", new ALambdaS489S0200000_16(filterUIComponent, c1369280lcx, 362));
    }
}
