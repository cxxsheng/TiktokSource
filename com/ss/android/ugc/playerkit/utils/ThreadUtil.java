package com.ss.android.ugc.playerkit.utils;

import X.C13N7;
import X.C20057313Tc;
import X.C20059413Tx;
import X.C20091813cf;
import X.C813980Vph;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.IntList;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ThreadUtil {
    public static PthreadHandlerThreadV2 LIZIZ;
    public static TransmitHandler LIZJ;
    public static TransmitHandler LIZLLL;
    public static final ThreadUtil LIZ = new ThreadUtil();
    public static final C13N7 LJ = C13N7.a;

    @JvmStatic
    public static final TransmitHandler LIZ() {
        TransmitHandler transmitHandler = new TransmitHandler(LIZ.LIZIZ().getLooper());
        QmiHandler.setName2(transmitHandler, "ThreadUtil_genCommonHandler");
        return transmitHandler;
    }

    public final HandlerThread LIZIZ() {
        if (LIZIZ == null) {
            synchronized (this) {
                if (LIZIZ == null) {
                    PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("PlayerCommon");
                    ThreadMethodProxy.start(pthreadHandlerThreadV2);
                    TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                    QmiHandler.setName2(transmitHandler, "ThreadUtil_getCommonThread_commonHandler");
                    LIZJ = transmitHandler;
                    LIZIZ = pthreadHandlerThreadV2;
                    LIZ.getClass();
                    LJ(false);
                }
            }
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = LIZIZ;
        Intrinsics.checkNotNull(pthreadHandlerThreadV22);
        return pthreadHandlerThreadV22;
    }

    @JvmStatic
    public static final HandlerThread getHandlerThread(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (PlayerSettingCenter.isEnableCommonHandlerThread().booleanValue()) {
            return LIZ.LIZIZ();
        }
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2(name);
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        return pthreadHandlerThreadV2;
    }

    @JvmStatic
    public static final void LIZJ(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (LIZLLL == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ThreadUtil_runOnUiThread_mainHandler");
            LIZLLL = transmitHandler;
        }
        TransmitHandler transmitHandler2 = LIZLLL;
        if (transmitHandler2 != null) {
            transmitHandler2.post(runnable);
        }
    }

    @JvmStatic
    public static final void LIZLLL(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (PlayerSettingCenter.getEnableCommonThreadForEngine() && LIZJ == null && !Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            LIZ.LIZIZ();
        }
        TransmitHandler transmitHandler = LIZJ;
        if (transmitHandler != null) {
            transmitHandler.post(runnable);
        } else {
            C20059413Tx.LIZLLL.execute(runnable);
        }
    }

    public static void LJ(boolean z) throws SecurityException, IllegalArgumentException {
        Integer num;
        IntList commonHandlerThreadPriority = PlayerSettingCenter.getCommonHandlerThreadPriority();
        if (commonHandlerThreadPriority != null && commonHandlerThreadPriority.size() == 2) {
            IntList commonHandlerThreadPriority2 = PlayerSettingCenter.getCommonHandlerThreadPriority();
            if (z) {
                num = commonHandlerThreadPriority2.get(1);
            } else {
                num = commonHandlerThreadPriority2.get(0);
            }
            Integer num2 = num;
            Intrinsics.checkNotNull(num2);
            int iIntValue = num2.intValue();
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = LIZIZ;
            if (pthreadHandlerThreadV2 != null) {
                Process.setThreadPriority(pthreadHandlerThreadV2.getThreadId(), iIntValue);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateCommonThreadPriority: ");
                sb.append(z);
                sb.append(" -> ");
                sb.append(iIntValue);
                SimRadar.keyScan("ThreadUtil", StringBuilderCache.release(sb), new Object[0]);
            }
            if (z) {
                C813980Vph<C20057313Tc> c813980Vph = C20091813cf.LJIJI.LIZJ;
                C13N7 c13n7 = LJ;
                if (c13n7 != null) {
                    c813980Vph.LIZIZ.remove(c13n7);
                    return;
                } else {
                    c813980Vph.getClass();
                    return;
                }
            }
            C20091813cf.LJIJI.LIZJ.LIZIZ(LJ);
        }
    }
}
