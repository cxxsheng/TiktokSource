package com.ss.android.ugc.aweme.shortvideo.countdown;

import X.InterfaceC383470Ety;
import com.bytedance.als.ui.UIStateComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PrivateCountdownComponent extends UIStateComponent<InterfaceC383470Ety, CountdownState, Unit> {
    public final CountdownState a;
    public final Function0<CountdownState> b;
    public final Function0<Unit> c;

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<CountdownState> getDefaultStates() {
        return this.b;
    }

    @Override // com.bytedance.als.ui.UIStateComponent
    public final Function0<Unit> getSceneActions() {
        return this.c;
    }

    public PrivateCountdownComponent(CountdownState initState) {
        Intrinsics.checkNotNullParameter(initState, "initState");
        this.a = initState;
        this.b = new ALambdaS881S0100000_50(this, 263);
        this.c = AFLambdaS348S0000000_50.get$arr$(447);
    }
}
