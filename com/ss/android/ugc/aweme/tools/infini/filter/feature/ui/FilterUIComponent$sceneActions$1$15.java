package com.ss.android.ugc.aweme.tools.infini.filter.feature.ui;

import X.InterfaceC1369240lct;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes24.dex */
public /* synthetic */ class FilterUIComponent$sceneActions$1$15 extends FunctionReferenceImpl implements Function0<Unit> {
    public FilterUIComponent$sceneActions$1$15(Object obj) {
        super(0, obj, FilterUIComponent.class, "onCompareBtnTouchingEnd", "onCompareBtnTouchingEnd()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        FilterUIComponent filterUIComponent = (FilterUIComponent) this.receiver;
        InterfaceC741680SwN interfaceC741680SwNR5 = filterUIComponent.D0().r5();
        InterfaceC1369240lct interfaceC1369240lctA0 = filterUIComponent.A0();
        if (interfaceC1369240lctA0 != null) {
            interfaceC1369240lctA0.Ol0(interfaceC741680SwNR5, interfaceC741680SwNR5.getEditor().LJIIJ().LJJLIIIIJ().LJJIJIIJI(), true);
        }
        CreativeMonitorExperiment.LJII("filter_compare", new ALambdaS900S0100000_16(filterUIComponent, 1031));
    }
}
