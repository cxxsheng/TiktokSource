package com.tt.miniapphost.ad.splash;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class CountDownTimer {
    public static final CountDownTimer INSTANCE = new CountDownTimer();

    public final void startCountDown(long j, final Function1<? super Long, Unit> onTick, final Function0<Unit> onFinish) {
        Intrinsics.checkNotNullParameter(onTick, "onTick");
        Intrinsics.checkNotNullParameter(onFinish, "onFinish");
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = j;
        BdpPool.postMain(new Runnable() { // from class: com.tt.miniapphost.ad.splash.CountDownTimer$startCountDown$runnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                long jLongValue;
                onTick.invoke(Long.valueOf(longRef.element));
                Ref.LongRef longRef2 = longRef;
                long j2 = longRef2.element;
                long j3 = 1000;
                long j4 = j2 % j3;
                if (j4 > 0) {
                    longRef2.element = j2 - j4;
                } else {
                    longRef2.element = j2 - j3;
                }
                if (longRef2.element > 0) {
                    Long lValueOf = Long.valueOf(j4);
                    if (lValueOf.longValue() > 0) {
                        jLongValue = lValueOf.longValue();
                    } else {
                        jLongValue = 1000;
                    }
                    BdpPool.postMain(jLongValue, this);
                    return;
                }
                onFinish.invoke();
            }
        });
    }
}
