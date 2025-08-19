package com.bytedance.android.shopping.feed.utils;

import com.bytedance.android.ec.core.utils.SecKillCountDownTimer;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class InflowRedPacketTimer {
    public static final Lazy<InflowRedPacketTimer> LIZJ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS303S0000000_7.get$arr$(393));
    public int LIZ;
    public SecKillCountDownTimer LIZIZ;

    public final void LIZ(long j, long j2, SecKillCountDownTimer.CountDownTimerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZ == 0) {
            this.LIZ = 0;
            SecKillCountDownTimer secKillCountDownTimer = this.LIZIZ;
            if (secKillCountDownTimer != null) {
                secKillCountDownTimer.cancel();
            }
            this.LIZIZ = null;
            this.LIZ++;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            SecKillCountDownTimer secKillCountDownTimer2 = new SecKillCountDownTimer(timeUnit.toMillis(j2 - j), timeUnit.toMillis(1L), listener);
            this.LIZIZ = secKillCountDownTimer2;
            secKillCountDownTimer2.start();
            return;
        }
        SecKillCountDownTimer secKillCountDownTimer3 = this.LIZIZ;
        if (secKillCountDownTimer3 == null || listener == secKillCountDownTimer3.getCountDownTimerListener() || secKillCountDownTimer3.getCountDownTimerListeners().contains(listener)) {
            return;
        }
        this.LIZ++;
        secKillCountDownTimer3.addCountDownTimerListener(listener);
    }
}
