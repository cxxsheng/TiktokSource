package com.ss.android.ugc.aweme.control.speed.util;

import X.C1669300tQr;
import X.C1669400tR1;
import X.InterfaceC1669340tQv;
import X.RunnableC1669270tQo;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class LongPressLockSpeedHelper {
    public static final Lazy<Keva> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(126));
    public static boolean LJIIIZ;
    public final VideoItemParams LIZ;
    public final Function0<C1669400tR1> LIZIZ;
    public InterfaceC1669340tQv LIZJ;
    public RunnableC1669270tQo LIZLLL;
    public C1669300tQr LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;

    public final void LIZ(boolean z) {
        RunnableC1669270tQo runnableC1669270tQo = this.LIZLLL;
        if (runnableC1669270tQo != null) {
            QmiHandler.removeCallbacks2((Handler) this.LJII.getValue(), runnableC1669270tQo);
        }
        this.LIZLLL = null;
        if (z) {
            LJIIIIZZ.getValue().storeBoolean("guide_has_shown", true);
        }
    }

    public LongPressLockSpeedHelper(VideoItemParams videoItemParams, Function0<C1669400tR1> longPressSpeedView) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(longPressSpeedView, "longPressSpeedView");
        this.LIZ = videoItemParams;
        this.LIZIZ = longPressSpeedView;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 226));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 227));
        this.LJII = LazyKt__LazyJVMKt.lazy((LongPressLockSpeedHelper$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.control.speed.util.LongPressLockSpeedHelper$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "LongPressLockSpeedHelper$handler$2_invoke");
                return transmitHandler;
            }
        });
    }
}
