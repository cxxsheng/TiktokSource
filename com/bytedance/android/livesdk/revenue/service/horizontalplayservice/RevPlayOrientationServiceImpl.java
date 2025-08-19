package com.bytedance.android.livesdk.revenue.service.horizontalplayservice;

import X.C07VH;
import X.C1139804Rd;
import X.C1638860sdl;
import X.InterfaceC1638840sdj;
import Y.AFunctionS464S0100000_32;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RevPlayOrientationServiceImpl implements InterfaceC1638840sdj, C07VH {
    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1638840sdj
    public final Observable<C1638860sdl> bt0() {
        Observable<C1638860sdl> map = RxBus.LIZJ().LIZIZ(C1139804Rd.class).map(new AFunctionS464S0100000_32((Function1) new ALambdaS916S0100000_32(this, 947), 50));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
