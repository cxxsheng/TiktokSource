package com.bytedance.android.livesdk.player.monitor;

import X.C0ZY7;
import X.InterfaceC907220Zbh;
import android.os.Handler;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PlayerTimer extends C0ZY7 {
    public final ILivePlayerClient a;
    public final HashSet<InterfaceC907220Zbh> b;
    public final Lazy c;
    public long d;
    public final Lazy e;

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onPlaying() {
        SystemClock.elapsedRealtime();
        SystemClock.elapsedRealtime();
    }

    public final Handler LJIILJJIL() {
        return (Handler) this.c.getValue();
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void LJII() {
        this.d = 0L;
        SystemClock.elapsedRealtime();
        LJIILJJIL().postDelayed((Runnable) this.e.getValue(), 1000L);
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onRelease() {
        SystemClock.elapsedRealtime();
        QmiHandler.removeCallbacks2(LJIILJJIL(), (Runnable) this.e.getValue());
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onStop() {
        SystemClock.elapsedRealtime();
        QmiHandler.removeCallbacks2(LJIILJJIL(), (Runnable) this.e.getValue());
    }

    public final void LJIILIIL(final InterfaceC907220Zbh listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIILJJIL().post(new Runnable() { // from class: X.0Zbe
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.add(listener);
            }
        });
    }

    public final void LJIILL(final InterfaceC907220Zbh listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJIILJJIL().post(new Runnable() { // from class: X.0Zbf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b.remove(listener);
            }
        });
    }

    public PlayerTimer(ILivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = client;
        this.b = new HashSet<>();
        this.c = LazyKt__LazyJVMKt.lazy((PlayerTimer$timeNotifyHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.livesdk.player.monitor.PlayerTimer$timeNotifyHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PlayerTimer$timeNotifyHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 435));
    }
}
