package com.ss.android.ugc.aweme.tools.infini.filter.feature.ui;

import X.InterfaceC1369110lcg;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterPanelTab;
import com.ss.android.ugc.aweme.tools.infini.filter.InfiniFilterApi;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class FilterUIComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function0<Unit> {
    public FilterUIComponent$sceneActions$1$2(Object obj) {
        super(0, obj, FilterUIComponent.class, "onAdjustClick", "onAdjustClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        FilterUIComponent filterUIComponent = (FilterUIComponent) this.receiver;
        filterUIComponent.y.setValue(FilterPanelTab.ADJUSTMENT);
        InterfaceC1369110lcg interfaceC1369110lcg = (InterfaceC1369110lcg) filterUIComponent.g.getValue(filterUIComponent, FilterUIComponent.z[5]);
        if (interfaceC1369110lcg != null) {
            interfaceC1369110lcg.HA(true, InfiniFilterApi.ShowPanelFrom.EDIT_PAGE);
        }
        filterUIComponent.hide();
    }
}
