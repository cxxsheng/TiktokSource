package com.ss.android.ugc.aweme.commerce.sdk.preconnect;

import X.C415800GBz;
import X.InterfaceC415580GBd;
import X.InterfaceC415790GBy;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PreConnectController implements InterfaceC415580GBd {
    public final CopyOnWriteArraySet<InterfaceC415790GBy> LIZ = new CopyOnWriteArraySet<>();
    public volatile Function0<Unit> LIZIZ;

    @Override // X.InterfaceC415770GBw
    public final void pause() {
        LIZIZ(Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT), new ALambdaS840S0100000_9(this, 47));
    }

    @Override // X.InterfaceC415770GBw
    public final void start() {
        LIZIZ(0L, new ALambdaS840S0100000_9(this, 48));
    }

    @Override // X.InterfaceC415580GBd
    public final boolean LIZ(InterfaceC415790GBy listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        return this.LIZ.add(listener);
    }

    public final void LIZIZ(Long l, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZIZ = block;
        C415800GBz.LIZ(C415800GBz.b, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), new PreConnectController$notify$1(l, new ALambdaS840S0100000_9(this, 46), null), 2);
    }
}
