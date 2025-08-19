package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin;

import X.C1019790cXG;
import X.C1B2O;
import X.C507020Jnl;
import X.C979490bUG;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.ug.Log;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import java.util.Objects;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class LifeGrouponStayRecognition {
    public final NearbyPageType LIZ;
    public C1019790cXG LIZIZ;
    public Integer LIZJ;

    public final void LIZ() {
        Integer num = this.LIZJ;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            if (num.intValue() > 0) {
                Log.d("Craig", "计时完成");
                Integer num2 = this.LIZJ;
                Intrinsics.checkNotNull(num2);
                final int iIntValue = num2.intValue();
                C979490bUG.LIZ(new Object(iIntValue) { // from class: X.01JU
                    public final int LIZ;

                    public final Object[] LIZ() {
                        return new Object[]{Integer.valueOf(this.LIZ)};
                    }

                    public final boolean equals(Object obj) {
                        if (this == obj) {
                            return true;
                        }
                        if (obj instanceof C01JU) {
                            return CheckNpe.checkEqual(((C01JU) obj).LIZ(), LIZ());
                        }
                        return false;
                    }

                    public final int hashCode() {
                        return Objects.hash(LIZ());
                    }

                    public final String toString() {
                        return CheckNpe.toStringFormat("NearbyC2WaitTimeEvent:%s", LIZ());
                    }

                    {
                        this.LIZ = iIntValue;
                    }
                }, this.LIZ);
            }
        }
    }

    public final void LIZIZ() {
        Boolean boolValueOf;
        C1019790cXG c1019790cXG = this.LIZIZ;
        if (c1019790cXG != null) {
            TransmitTimerTask transmitTimerTask = c1019790cXG.LJ;
            if (transmitTimerTask != null) {
                boolValueOf = Boolean.valueOf(transmitTimerTask.cancel());
            } else {
                boolValueOf = null;
            }
            c1019790cXG.LIZIZ.cancel();
            if (boolValueOf != null && Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                c1019790cXG.LJFF = true;
                c1019790cXG.LIZJ = System.currentTimeMillis() - c1019790cXG.LIZLLL;
            }
        }
    }

    public final void LIZJ() {
        C1019790cXG c1019790cXG = this.LIZIZ;
        if (c1019790cXG != null) {
            AFLambdaS321S0000000_23 onEnd = AFLambdaS321S0000000_23.get$arr$(79);
            Intrinsics.checkNotNullParameter(onEnd, "onEnd");
            c1019790cXG.LIZIZ.cancel();
            TransmitTimerTask transmitTimerTask = c1019790cXG.LJ;
            if (transmitTimerTask != null) {
                transmitTimerTask.cancel();
            }
            c1019790cXG.LIZJ = 0L;
        }
    }

    public final void LIZLLL() {
        final C1019790cXG c1019790cXG = this.LIZIZ;
        if (c1019790cXG != null) {
            final ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(this, 51);
            if (c1019790cXG.LJFF) {
                c1019790cXG.LJFF = false;
                c1019790cXG.LIZLLL = System.currentTimeMillis() - c1019790cXG.LIZJ;
                c1019790cXG.LIZIZ = new PthreadTimer("pin/StayTimer");
                TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: X.0cXE
                    public CallbackRunnable _d_p;

                    @Override // java.util.TimerTask, java.lang.Runnable
                    public final void run() {
                        try {
                            StackCarrier.replay(this);
                            C1019790cXG c1019790cXG2 = c1019790cXG;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C1019790cXG c1019790cXG3 = c1019790cXG;
                            c1019790cXG2.LIZJ = jCurrentTimeMillis - c1019790cXG3.LIZLLL;
                            if (c1019790cXG3.LIZJ >= c1019790cXG3.LIZ) {
                                aLambdaS854S0100000_23.invoke();
                                c1019790cXG.LIZJ = 0L;
                                cancel();
                            }
                        } finally {
                            StackCarrier.restore(this);
                        }
                    }
                };
                c1019790cXG.LJ = transmitTimerTask;
                PthreadTimer pthreadTimer = c1019790cXG.LIZIZ;
                if (pthreadTimer != null) {
                    pthreadTimer.schedule(transmitTimerTask, 0L, 1000L);
                }
            }
        }
    }

    public final void LJ() {
        final C1019790cXG c1019790cXG = this.LIZIZ;
        if (c1019790cXG == null) {
            Log.d("Craig-zyt", "timer = null");
            return;
        }
        final ALambdaS854S0100000_23 aLambdaS854S0100000_23 = new ALambdaS854S0100000_23(this, 52);
        TransmitTimerTask transmitTimerTask = c1019790cXG.LJ;
        if (transmitTimerTask != null) {
            transmitTimerTask.cancel();
        }
        c1019790cXG.LIZJ = 0L;
        c1019790cXG.LIZIZ = new PthreadTimer("pin/StayTimer");
        Log.d("Craig", "开始计时");
        if (c1019790cXG.LIZJ == 0) {
            c1019790cXG.LIZLLL = System.currentTimeMillis();
            c1019790cXG.LJ = new TransmitTimerTask() { // from class: X.0cXF
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        C1019790cXG c1019790cXG2 = c1019790cXG;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C1019790cXG c1019790cXG3 = c1019790cXG;
                        c1019790cXG2.LIZJ = jCurrentTimeMillis - c1019790cXG3.LIZLLL;
                        if (c1019790cXG3.LIZJ >= c1019790cXG3.LIZ) {
                            aLambdaS854S0100000_23.invoke();
                            c1019790cXG.LIZJ = 0L;
                            cancel();
                        }
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            };
        }
        PthreadTimer pthreadTimer = c1019790cXG.LIZIZ;
        if (pthreadTimer == null) {
            return;
        }
        pthreadTimer.schedule(c1019790cXG.LJ, 0L, 1000L);
    }

    public LifeGrouponStayRecognition(NearbyPageType pageType, C1B2O lifecycleOwner, NearbyContainerViewModel nearbyContainerViewModel) {
        MutableLiveData<Integer> stayTime;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZ = pageType;
        if (nearbyContainerViewModel != null && (stayTime = nearbyContainerViewModel.getStayTime()) != null) {
            stayTime.observe(lifecycleOwner, new C507020Jnl(new ALambdaS907S0100000_23(this, 54)));
        }
    }
}
