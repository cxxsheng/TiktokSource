package com.bytedance.ies.xelement.defaultimpl.player.engine.impl.queue;

import X.C2201911Azq;
import X.InterfaceC2200501AxZ;
import X.InterfaceC2349761Grj;
import X.InterfaceC2349861Grt;
import X.InterfaceC2349901Grx;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.queue.PlayMode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.impl.plugin.PluginManager;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class AudioQueueListenerDispatcher implements InterfaceC2349861Grt, InterfaceC2349901Grx {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(71));

    public final C2201911Azq<InterfaceC2349861Grt> LIZIZ() {
        return (C2201911Azq) this.a.getValue();
    }

    public final void LIZJ() {
        LIZIZ().LIZ.clear();
    }

    public final void LIZ(InterfaceC2349861Grt listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ().LIZ(listener);
    }

    @Override // X.InterfaceC2349861Grt
    public final void LJI(InterfaceC2200501AxZ interfaceC2200501AxZ) {
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(interfaceC2200501AxZ, BalanceExecutionNormalLow.ID));
    }

    @Override // X.InterfaceC2349861Grt
    public final void LJIIJ(InterfaceC2349761Grj interfaceC2349761Grj) {
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(interfaceC2349761Grj, 162));
    }

    @Override // X.InterfaceC2349901Grx
    public final void LJIJJ(PluginManager listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LIZIZ().LIZ.remove(listener);
    }

    @Override // X.InterfaceC2349861Grt
    public final void LJIILJJIL(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        LIZIZ().LIZIZ(new ALambdaS935S0100000_51(playMode, 161));
    }
}
