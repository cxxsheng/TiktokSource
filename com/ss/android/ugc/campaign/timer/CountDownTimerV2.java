package com.ss.android.ugc.campaign.timer;

import X.C1ILL;
import X.C1ILO;
import X.InterfaceC1107780epB;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.timer.CountDownTimerV2;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes49.dex */
public final class CountDownTimerV2 implements InterfaceC1107780epB {
    public static final Lazy<ScheduledThreadPoolExecutor> LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1424));
    public final C1ILL LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public float LIZLLL;
    public final Lazy LJ;
    public long LJFF;
    public long LJI;
    public ScheduledFuture<?> LJII;
    public final AtomicInteger LJIIIIZZ;

    public final C1ILO LIZLLL() {
        return (C1ILO) this.LJ.getValue();
    }

    public final synchronized void LIZ() {
        C1ILO c1iloLIZLLL = LIZLLL();
        if (c1iloLIZLLL != null) {
            c1iloLIZLLL.i("cancelScheduled");
        }
        ScheduledFuture<?> scheduledFuture = this.LJII;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.LJII = null;
    }

    public final void LJ() {
        boolean z = true;
        if (this.LJIIIIZZ.compareAndSet(1, 2)) {
            this.LJI = MathKt__MathJVMKt.roundToLong((this.LJFF - SystemClock.elapsedRealtime()) / this.LIZLLL);
            C1ILO c1iloLIZLLL = LIZLLL();
            if (c1iloLIZLLL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pause， timeMillsRemainingWhilePaused:");
                sb.append(this.LJI);
                c1iloLIZLLL.i(StringBuilderCache.release(sb));
            }
            LIZ();
            this.LIZ.onPause();
            return;
        }
        if (this.LJIIIIZZ.get() != 2) {
            z = false;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TAG:CountDownTimerV2, pause at illegal state:");
        sb2.append(this.LJIIIIZZ.get());
        LIZJ(StringBuilderCache.release(sb2), z);
    }

    public final void LJFF() {
        boolean z = true;
        if (this.LJIIIIZZ.compareAndSet(2, 1)) {
            if (this.LJI < 0) {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TAG:CountDownTimerV2, resume. illegal timeMillsRemainingSincePause:");
            sb.append(this.LJI);
            LIZJ(StringBuilderCache.release(sb), z);
            C1ILO c1iloLIZLLL = LIZLLL();
            if (c1iloLIZLLL != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("resume, timeMillsRemainingWhilePaused:");
                sb2.append(this.LJI);
                c1iloLIZLLL.i(StringBuilderCache.release(sb2));
            }
            LJI(this.LJI);
            return;
        }
        if (this.LJIIIIZZ.get() != 1) {
            z = false;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("TAG:CountDownTimerV2, resume at illegal state:");
        sb3.append(this.LJIIIIZZ.get());
        LIZJ(StringBuilderCache.release(sb3), z);
    }

    @Override // X.InterfaceC1107780epB
    public final void stop() {
        if (this.LJIIIIZZ.get() != 3) {
            C1ILO c1iloLIZLLL = LIZLLL();
            if (c1iloLIZLLL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stop. state from ");
                sb.append(this.LJIIIIZZ.get());
                sb.append(" to 3");
                c1iloLIZLLL.i(StringBuilderCache.release(sb));
            }
            this.LJIIIIZZ.set(3);
            LIZ();
            this.LIZ.onStopped();
            return;
        }
        C1ILO c1iloLIZLLL2 = LIZLLL();
        if (c1iloLIZLLL2 == null) {
            return;
        }
        c1iloLIZLLL2.e("stop. has stopped before.");
    }

    public final void LJII() {
        if (this.LIZIZ <= 0) {
            C1ILO c1iloLIZLLL = LIZLLL();
            if (c1iloLIZLLL != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start INTERRUPTED. illegal millisInFuture:");
                sb.append(this.LIZIZ);
                c1iloLIZLLL.e(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (this.LIZJ <= 0) {
            C1ILO c1iloLIZLLL2 = LIZLLL();
            if (c1iloLIZLLL2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start INTERRUPTED. illegal countDownInterval:");
                sb2.append(this.LIZJ);
                c1iloLIZLLL2.e(StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        if (!this.LJIIIIZZ.compareAndSet(0, 1)) {
            C1ILO c1iloLIZLLL3 = LIZLLL();
            if (c1iloLIZLLL3 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("start REJECTED. illegal state:");
                sb3.append(this.LJIIIIZZ);
                c1iloLIZLLL3.e(StringBuilderCache.release(sb3));
                return;
            }
            return;
        }
        C1ILO c1iloLIZLLL4 = LIZLLL();
        if (c1iloLIZLLL4 != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("start, duration:");
            sb4.append(this.LIZIZ);
            sb4.append(" rate:");
            sb4.append(this.LIZLLL);
            c1iloLIZLLL4.i(StringBuilderCache.release(sb4));
        }
        this.LIZ.onStart();
        LJI(this.LIZIZ);
    }

    public final void LIZIZ(float f) {
        C1ILO c1iloLIZLLL;
        C1ILO c1iloLIZLLL2 = LIZLLL();
        if (c1iloLIZLLL2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change rate:");
            sb.append(f);
            c1iloLIZLLL2.d("CountDownTimerV2", StringBuilderCache.release(sb));
        }
        if (this.LIZLLL <= 0.0f && (c1iloLIZLLL = LIZLLL()) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("can not change rate below zero! rate:");
            sb2.append(f);
            c1iloLIZLLL.e(StringBuilderCache.release(sb2));
        }
        if (this.LJIIIIZZ.get() == 1) {
            LJ();
            this.LIZLLL = f;
            LJFF();
            return;
        }
        this.LIZLLL = f;
    }

    public final synchronized void LJI(long j) {
        boolean z;
        if (this.LJII == null) {
            z = true;
        } else {
            z = false;
        }
        LIZJ("TAG:CountDownTimerV2, scheduleAtFixedRate WARN. last scheduledFeature is not null!", z);
        ScheduledFuture<?> scheduledFuture = this.LJII;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        final long jRoundToLong = MathKt__MathJVMKt.roundToLong(j * this.LIZLLL);
        this.LJFF = SystemClock.elapsedRealtime() + jRoundToLong;
        C1ILO c1iloLIZLLL = LIZLLL();
        if (c1iloLIZLLL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scheduleAtFixedRate. duration:");
            sb.append(j);
            sb.append(", interval:");
            sb.append(this.LIZJ);
            sb.append(",tsFinish:");
            sb.append(this.LJFF);
            c1iloLIZLLL.i(StringBuilderCache.release(sb));
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        this.LJII = LJIIIZ.getValue().scheduleAtFixedRate(new Runnable() { // from class: X.1ILK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJIIIIZZ.get() == 1) {
                    long jElapsedRealtime = this.a.LJFF - SystemClock.elapsedRealtime();
                    if (jElapsedRealtime <= 0) {
                        if (this.a.LJIIIIZZ.compareAndSet(1, 4)) {
                            this.a.LIZ();
                            C1ILO c1iloLIZLLL2 = this.a.LIZLLL();
                            if (c1iloLIZLLL2 != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onFinish. timeRemaining:");
                                sb2.append(jElapsedRealtime);
                                c1iloLIZLLL2.i(StringBuilderCache.release(sb2));
                            }
                            this.a.LIZ.onFinish();
                            return;
                        }
                        CountDownTimerV2 countDownTimerV2 = this.a;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("TAG:CountDownTimerV2, finish at illegal state:");
                        sb3.append(this.a.LJIIIIZZ.get());
                        countDownTimerV2.LIZJ(StringBuilderCache.release(sb3), false);
                        return;
                    }
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (booleanRef2.element) {
                        booleanRef2.element = false;
                        C1ILO c1iloLIZLLL3 = this.a.LIZLLL();
                        if (c1iloLIZLLL3 != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("onTick first time. timeRemaining:");
                            sb4.append(jElapsedRealtime);
                            c1iloLIZLLL3.d("CountDownTimerV2", StringBuilderCache.release(sb4));
                        }
                    }
                    CountDownTimerV2 countDownTimerV22 = this.a;
                    long j2 = jRoundToLong;
                    float f = countDownTimerV22.LIZLLL;
                    if (f != 1.0f) {
                        jElapsedRealtime = countDownTimerV22.LJI - MathKt__MathJVMKt.roundToLong((j2 - jElapsedRealtime) / f);
                    }
                    this.a.LIZ.onTick(jElapsedRealtime);
                    return;
                }
                CountDownTimerV2 countDownTimerV23 = this.a;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("TAG:CountDownTimerV2, schedule at illegal state:");
                sb5.append(this.a.LJIIIIZZ.get());
                countDownTimerV23.LIZJ(StringBuilderCache.release(sb5), false);
            }
        }, 0L, this.LIZJ, TimeUnit.MILLISECONDS);
    }

    public final void LIZJ(String str, boolean z) {
        C1ILO c1iloLIZLLL;
        if (!z && (c1iloLIZLLL = LIZLLL()) != null) {
            c1iloLIZLLL.e(str);
        }
    }

    public CountDownTimerV2(float f, long j, long j2, C1ILL listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = f;
        this.LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(939));
        this.LJI = -1L;
        this.LJIIIIZZ = new AtomicInteger(0);
    }
}
