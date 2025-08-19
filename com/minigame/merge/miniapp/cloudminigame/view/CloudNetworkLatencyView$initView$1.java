package com.minigame.merge.miniapp.cloudminigame.view;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes4.dex */
public /* synthetic */ class CloudNetworkLatencyView$initView$1 extends FunctionReferenceImpl implements Function2<Integer, Boolean, Unit> {
    public CloudNetworkLatencyView$initView$1(Object obj) {
        super(2, obj, CloudNetworkLatencyView.class, "setNetworkLatency", "setNetworkLatency(IZ)V", 0);
    }

    public final void invoke(int i, boolean z) {
        ((CloudNetworkLatencyView) this.receiver).LIZIZ(i, z);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Boolean bool) {
        invoke(num.intValue(), bool.booleanValue());
        return Unit.INSTANCE;
    }
}
