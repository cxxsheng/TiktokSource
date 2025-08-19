package com.bytedance.android.livesdk.performance;

import android.media.AudioManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes3.dex */
public final class LiveSystemVolumeManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(17));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(16));
    public static final Lazy LIZJ;
    public static final int LIZLLL;
    public static int LJ;
    public static int LJFF;
    public static boolean LJI;

    static {
        Integer numValueOf;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        LIZJ = lazy;
        LIZLLL = -1;
        LJ = -1;
        LJFF = -1;
        try {
            AudioManager audioManager = (AudioManager) lazy.getValue();
            if (audioManager != null) {
                numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamMaxVolume(audioManager, 3));
                LIZLLL = numValueOf.intValue();
            } else {
                numValueOf = null;
            }
            Result.m1866constructorimpl(numValueOf);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pe.liv161", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
