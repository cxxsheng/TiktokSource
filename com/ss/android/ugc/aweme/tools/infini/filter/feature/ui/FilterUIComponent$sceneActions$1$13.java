package com.ss.android.ugc.aweme.tools.infini.filter.feature.ui;

import X.C0SPH;
import X.C1369280lcx;
import X.C1369290lcy;
import X.C692300Qyv;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS19S1201000_16;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public /* synthetic */ class FilterUIComponent$sceneActions$1$13 extends FunctionReferenceImpl implements Function0<Unit> {
    public FilterUIComponent$sceneActions$1$13(Object obj) {
        super(0, obj, FilterUIComponent.class, "onSeekBarProgressStop", "onSeekBarProgressStop()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        String str;
        int i;
        C692300Qyv c692300QyvY6;
        FilterUIComponent filterUIComponent = (FilterUIComponent) this.receiver;
        filterUIComponent.bm("update_progress");
        C1369280lcx c1369280lcx = filterUIComponent.r;
        C1369290lcy c1369290lcy = filterUIComponent.o;
        if (c1369290lcy != null) {
            str = c1369290lcy.LIZIZ;
        } else {
            str = null;
        }
        if (c1369280lcx != null) {
            i = c1369280lcx.LJFF;
        } else {
            i = 0;
        }
        C0SPH c0sphZ0 = filterUIComponent.z0();
        if (c0sphZ0 != null && (c692300QyvY6 = c0sphZ0.Y6()) != null && Intrinsics.areEqual(c692300QyvY6.getValue(), Boolean.TRUE)) {
            CreativeMonitorExperiment.LJII("adjust_filter_value", new ALambdaS19S1201000_16(filterUIComponent, c1369280lcx, str, i, 4));
        }
    }
}
