package com.ss.android.ugc.aweme.tools.infini.filter.feature.ui;

import X.C1369280lcx;
import X.C1369290lcy;
import X.InterfaceC1369210lcq;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS141S1100000_16;
import kotlin.jvm.internal.ALambdaS252S0300000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class FilterUIComponent$sceneActions$1$4 extends FunctionReferenceImpl implements Function1<C1369290lcy, Unit> {
    public FilterUIComponent$sceneActions$1$4(Object obj) {
        super(1, obj, FilterUIComponent.class, "onTabClick", "onTabClick(Lcom/ss/android/ugc/aweme/tools/infini/filter/feature/model/FilterTabModel;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C1369290lcy c1369290lcy) {
        invoke2(c1369290lcy);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C1369290lcy c1369290lcy) {
        FilterUIComponent filterUIComponent = (FilterUIComponent) this.receiver;
        if (c1369290lcy == null) {
            filterUIComponent.getClass();
            return;
        }
        filterUIComponent.n = filterUIComponent.o;
        filterUIComponent.o = c1369290lcy;
        filterUIComponent.p.setValue(c1369290lcy);
        filterUIComponent.setState(new ALambdaS252S0300000_29(filterUIComponent, c1369290lcy, (C1369280lcx) CollectionsKt___CollectionsKt.firstOrNull((List) c1369290lcy.LIZLLL), 59));
        InterfaceC1369210lcq interfaceC1369210lcqB0 = filterUIComponent.B0();
        if (interfaceC1369210lcqB0 != null) {
            interfaceC1369210lcqB0.Bb0();
        }
        CreativeMonitorExperiment.LJII("click_filter_tab", new ALambdaS141S1100000_16(filterUIComponent, c1369290lcy.LIZIZ, 60));
    }
}
