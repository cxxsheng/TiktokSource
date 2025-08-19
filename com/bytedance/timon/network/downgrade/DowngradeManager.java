package com.bytedance.timon.network.downgrade;

import X.C1243110iLS;
import X.C1243150iLW;
import X.C1243160iLX;
import X.C1243490iM4;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.foundation.interfaces.ILogger;
import com.bytedance.timon.network.downgrade.net.DowngradeNetService;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.Timer;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS385S0000000_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;

/* loaded from: classes21.dex */
public final class DowngradeManager {
    public static C1243150iLW LIZ;

    public static void LIZ(boolean z) {
        long jLIZ;
        C1243160iLX c1243160iLX = C1243110iLS.LIZIZ;
        if (c1243160iLX != null) {
            if (z) {
                jLIZ = c1243160iLX.LIZ();
            } else {
                jLIZ = 0;
            }
            DowngradeNetService downgradeNetService = DowngradeNetService.LJI;
            ALambdaS911S0100000_27 aLambdaS911S0100000_27 = new ALambdaS911S0100000_27(c1243160iLX, 12);
            final AFLambdaS385S0000000_27 aFLambdaS385S0000000_27 = AFLambdaS385S0000000_27.get$arr$(17);
            synchronized (downgradeNetService) {
                long jLongValue = ((Number) aLambdaS911S0100000_27.invoke(Integer.valueOf(DowngradeNetService.LIZLLL))).longValue();
                if (jLongValue > 0) {
                    downgradeNetService.LIZIZ(jLongValue);
                    ILogger iLoggerLIZLLL = C1243490iM4.LIZLLL();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchSensitiveData: request  failed wait ");
                    sb.append(jLongValue);
                    sb.append("ms ");
                    iLoggerLIZLLL.d("Timon-net-monitor-", StringBuilderCache.release(sb));
                    return;
                }
                if (jLIZ > 0) {
                    if (DowngradeNetService.LJFF == null) {
                        PthreadTimer pthreadTimer = new PthreadTimer("DowngradeNetService");
                        DowngradeNetService.LJFF = pthreadTimer;
                        pthreadTimer.schedule(new TransmitTimerTask() { // from class: X.0iLa
                            public CallbackRunnable _d_p;

                            @Override // java.util.TimerTask, java.lang.Runnable
                            public final void run() {
                                try {
                                    StackCarrier.replay(this);
                                    Lazy lazy = DowngradeNetService.LIZ;
                                    DowngradeNetService.LIZ(aFLambdaS385S0000000_27);
                                    DowngradeNetService.LJFF = null;
                                } finally {
                                    StackCarrier.restore(this);
                                }
                            }
                        }, jLIZ);
                    }
                } else {
                    Timer timer = DowngradeNetService.LJFF;
                    if (timer != null) {
                        timer.cancel();
                        DowngradeNetService.LJFF = null;
                    }
                    DowngradeNetService.LIZ(aFLambdaS385S0000000_27);
                }
            }
        }
    }
}
