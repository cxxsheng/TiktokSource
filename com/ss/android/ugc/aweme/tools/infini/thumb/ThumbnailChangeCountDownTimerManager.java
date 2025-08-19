package com.ss.android.ugc.aweme.tools.infini.thumb;

import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

/* loaded from: classes20.dex */
public final class ThumbnailChangeCountDownTimerManager {
    public static CountDownTimer LIZ;
    public static CountDownTimer.CountDownTimerListener LIZJ;
    public static boolean LIZIZ = true;
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(1006));

    public static void LIZ() {
        CountDownTimer countDownTimer;
        if (LIZ == null) {
            LIZ = new CountDownTimer(PageSessionHandleDelay.DEFAULT, 1000L, (CountDownTimer.CountDownTimerListener) LIZLLL.getValue());
        }
        CountDownTimer countDownTimer2 = LIZ;
        if (countDownTimer2 != null && countDownTimer2.isRunning() && (countDownTimer = LIZ) != null) {
            countDownTimer.cancel();
        }
        CountDownTimer countDownTimer3 = LIZ;
        if (countDownTimer3 != null) {
            countDownTimer3.start();
        }
    }
}
