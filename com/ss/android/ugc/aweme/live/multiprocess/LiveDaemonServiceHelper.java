package com.ss.android.ugc.aweme.live.multiprocess;

import X.AbstractBinderC2267111Dhi;
import X.BinderC2267031Dha;
import android.os.Handler;
import android.os.Process;
import com.bytedance.android.live.core.log.ALogger;
import com.ss.android.ugc.aweme.live.multiprocess.LiveDaemonServiceHelper;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class LiveDaemonServiceHelper {
    public static int LIZ;
    public static int LIZIZ;
    public static boolean LJII;
    public static boolean LJIIIIZZ;
    public static boolean LJIIIZ;
    public static final BinderC2267031Dha LIZJ = new AbstractBinderC2267111Dhi() { // from class: X.1Dha
        @Override // X.InterfaceC941110aUM
        public final int LLFFF(InterfaceC941110aUM liveConnectBinder) {
            Intrinsics.checkNotNullParameter(liveConnectBinder, "liveConnectBinder");
            int i = LiveDaemonServiceHelper.LIZ;
            ALogger.i("LiveDaemonServiceHelper", "setCallBack");
            return Process.myPid();
        }
    };
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(249));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(145));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(146));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(250));

    public static Handler LIZ() {
        return (Handler) LJIIJ.getValue();
    }
}
