package com.ss.android.ugc.aweme.control.speed.util;

import X.C1669400tR1;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PinchLongPressHotAreaOptHelper {
    public static final Lazy<Keva> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(NitaOptAB.OPEN_ALL));
    public static boolean LJFF;
    public final VideoItemParams LIZ;
    public final Function0<C1669400tR1> LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;

    public PinchLongPressHotAreaOptHelper(VideoItemParams videoItemParams, Function0<C1669400tR1> longPressSpeedView) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(longPressSpeedView, "longPressSpeedView");
        this.LIZ = videoItemParams;
        this.LIZIZ = longPressSpeedView;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 228));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((PinchLongPressHotAreaOptHelper$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.control.speed.util.PinchLongPressHotAreaOptHelper$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "PinchLongPressHotAreaOptHelper$handler$2_invoke");
                return transmitHandler;
            }
        });
    }
}
