package com.ss.android.ugc.aweme.tools.infini.filter.feature.ui;

import X.C0SPH;
import X.C1369280lcx;
import X.C692300Qyv;
import X.InterfaceC1369210lcq;
import X.InterfaceC1369240lct;
import X.InterfaceC741680SwN;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.tools.infini.filter.FilterExtKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS554S0200000_29;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class FilterUIComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function0<Unit> {
    public FilterUIComponent$sceneActions$1$3(Object obj) {
        super(0, obj, FilterUIComponent.class, "onClearClick", "onClearClick()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        C692300Qyv c692300QyvY6;
        C692300Qyv c692300QyvY62;
        FilterUIComponent filterUIComponent = (FilterUIComponent) this.receiver;
        InterfaceC741680SwN interfaceC741680SwNR5 = filterUIComponent.D0().r5();
        if (filterUIComponent.r == null) {
            C0SPH c0sphZ0 = filterUIComponent.z0();
            if ((c0sphZ0 == null || (c692300QyvY62 = c0sphZ0.Y6()) == null || !Intrinsics.areEqual(c692300QyvY62.getValue(), Boolean.TRUE)) && FilterExtKt.LJII(interfaceC741680SwNR5)) {
                filterUIComponent.x0(new ALambdaS554S0200000_29(filterUIComponent, interfaceC741680SwNR5, 100));
                return;
            }
            return;
        }
        String strLJJIJIIJI = interfaceC741680SwNR5.getEditor().LJIIJ().LJJLIIIIJ().LJJIJIIJI();
        C0SPH c0sphZ02 = filterUIComponent.z0();
        if (c0sphZ02 != null && (c692300QyvY6 = c0sphZ02.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
            InterfaceC1369240lct interfaceC1369240lctA0 = filterUIComponent.A0();
            if (interfaceC1369240lctA0 != null) {
                interfaceC1369240lctA0.Rt(interfaceC741680SwNR5, strLJJIJIIJI);
            }
        } else {
            InterfaceC1369240lct interfaceC1369240lctA02 = filterUIComponent.A0();
            if (interfaceC1369240lctA02 != null) {
                interfaceC1369240lctA02.kO(interfaceC741680SwNR5);
            }
        }
        C1369280lcx c1369280lcx = filterUIComponent.r;
        filterUIComponent.q = c1369280lcx;
        if (c1369280lcx != null) {
            c1369280lcx.LIZ = false;
        }
        filterUIComponent.setState(new ALambdaS913S0100000_29(filterUIComponent, 855));
        filterUIComponent.r = null;
        filterUIComponent.s.setValue(null);
        InterfaceC1369210lcq interfaceC1369210lcqB0 = filterUIComponent.B0();
        if (interfaceC1369210lcqB0 != null) {
            interfaceC1369210lcqB0.Bb0();
        }
        filterUIComponent.bm("clear_filter");
        CreativeMonitorExperiment.LJII("filter_deleted", new ALambdaS900S0100000_16(filterUIComponent, 1030));
    }
}
