package com.ss.android.ugc.aweme.player.dasp.system;

import X.C437980Gzh;
import X.InterfaceC437990Gzi;
import android.media.AudioManager;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.dasp.system.SystemVolumeHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;

/* loaded from: classes3.dex */
public final class SystemVolumeHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(247));
    public static final PthreadHandlerThreadV2 LIZIZ;
    public static final Lazy LIZJ;
    public static InterfaceC437990Gzi LIZLLL;
    public static C437980Gzh LJ;
    public static boolean LJFF;

    public static void LIZ() {
        ((Handler) LIZJ.getValue()).post(new Runnable() { // from class: X.0Gzj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Object objCreateFailure;
                int iIntValue;
                InterfaceC437990Gzi interfaceC437990Gzi;
                int iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume;
                Lazy lazy = SystemVolumeHelper.LIZ;
                try {
                    AudioManager audioManager = (AudioManager) SystemVolumeHelper.LIZ.getValue();
                    if (audioManager != null) {
                        iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume(audioManager, 3);
                    } else {
                        iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume = -1;
                    }
                    objCreateFailure = Integer.valueOf(iCom_ss_android_ugc_aweme_simradar_lancet_AudioManagerLancet_getStreamVolume);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.das1.sys3.sys29", "gcuvo", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Integer num = (Integer) objCreateFailure;
                if (num != null && (iIntValue = num.intValue()) >= 0 && (interfaceC437990Gzi = SystemVolumeHelper.LIZLLL) != null) {
                    interfaceC437990Gzi.LIZ(iIntValue);
                }
            }
        });
    }

    static {
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("simp_system_volume_helper");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        LIZIZ = pthreadHandlerThreadV2;
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(248));
    }
}
