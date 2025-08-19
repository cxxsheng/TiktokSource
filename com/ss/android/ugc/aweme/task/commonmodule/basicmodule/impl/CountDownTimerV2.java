package com.ss.android.ugc.aweme.task.commonmodule.basicmodule.impl;

import X.C1103700eib;
import X.C1ILM;
import X.C1ILN;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes49.dex */
public final class CountDownTimerV2 {
    public static final Lazy<ScheduledExecutorService> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1388));
    public final C1ILN LIZ;
    public long LIZIZ;
    public final long LIZJ;
    public final C1ILM LIZLLL;
    public long LJ;
    public long LJFF;
    public ScheduledFuture<?> LJI;
    public final AtomicInteger LJII;

    public final synchronized void LIZ() {
        C1ILM c1ilm = this.LIZLLL;
        if (c1ilm != null) {
            c1ilm.LIZIZ("CountDownTimerV2", "cancelScheduled");
        }
        ScheduledFuture<?> scheduledFuture = this.LJI;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.LJI = null;
    }

    public final void LIZIZ() {
        if (this.LJII.compareAndSet(1, 2)) {
            this.LJFF = this.LJ - SystemClock.elapsedRealtime();
            C1ILM c1ilm = this.LIZLLL;
            if (c1ilm != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pause， timeMillsRemainingWhilePaused:");
                sb.append(this.LJFF);
                c1ilm.LIZIZ("CountDownTimerV2", StringBuilderCache.release(sb));
            }
            LIZ();
            if (this.LJFF <= 0) {
                this.LIZ.onFinish();
            }
            this.LIZ.onPause();
            return;
        }
        C1ILM c1ilm2 = this.LIZLLL;
        if (c1ilm2 == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("TAG:CountDownTimerV2, pause at illegal state:");
        sb2.append(this.LJII.get());
        c1ilm2.LIZ("CountDownTimerV2", StringBuilderCache.release(sb2));
    }

    public final void LIZJ() {
        if (this.LJII.compareAndSet(2, 1)) {
            if (this.LJFF < 0) {
                C1ILM c1ilm = this.LIZLLL;
                if (c1ilm != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TAG:CountDownTimerV2, resume. illegal timeMillsRemainingSincePause:");
                    sb.append(this.LJFF);
                    c1ilm.LIZ("CountDownTimerV2", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            C1ILM c1ilm2 = this.LIZLLL;
            if (c1ilm2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("resume, timeMillsRemainingWhilePaused:");
                sb2.append(this.LJFF);
                c1ilm2.LIZIZ("CountDownTimerV2", StringBuilderCache.release(sb2));
            }
            LIZLLL(this.LJFF);
            return;
        }
        C1ILM c1ilm3 = this.LIZLLL;
        if (c1ilm3 != null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("TAG:CountDownTimerV2, resume at illegal state:");
            sb3.append(this.LJII.get());
            c1ilm3.LIZ("CountDownTimerV2", StringBuilderCache.release(sb3));
        }
    }

    public final void LJFF() {
        if (this.LJII.get() != 3) {
            C1ILM c1ilm = this.LIZLLL;
            if (c1ilm != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stop. state from ");
                sb.append(this.LJII.get());
                sb.append(" to 3");
                c1ilm.LIZIZ("CountDownTimerV2", StringBuilderCache.release(sb));
            }
            this.LJII.set(3);
            LIZ();
            this.LIZ.onStopped();
            return;
        }
        C1ILM c1ilm2 = this.LIZLLL;
        if (c1ilm2 == null) {
            return;
        }
        c1ilm2.LIZ("CountDownTimerV2", "stop. has stopped before.");
    }

    public final void LJ() {
        if (this.LIZIZ <= 0) {
            C1ILM c1ilm = this.LIZLLL;
            if (c1ilm != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start INTERRUPTED. illegal millisInFuture:");
                sb.append(this.LIZIZ);
                c1ilm.LIZ("CountDownTimerV2", StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        if (this.LIZJ <= 0) {
            C1ILM c1ilm2 = this.LIZLLL;
            if (c1ilm2 != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start INTERRUPTED. illegal countDownInterval:");
                sb2.append(this.LIZJ);
                c1ilm2.LIZ("CountDownTimerV2", StringBuilderCache.release(sb2));
                return;
            }
            return;
        }
        if (!this.LJII.compareAndSet(0, 1)) {
            C1ILM c1ilm3 = this.LIZLLL;
            if (c1ilm3 != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("start REJECTED. illegal state:");
                sb3.append(this.LJII);
                c1ilm3.LIZ("CountDownTimerV2", StringBuilderCache.release(sb3));
                return;
            }
            return;
        }
        C1ILM c1ilm4 = this.LIZLLL;
        if (c1ilm4 != null) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("start, duration:");
            sb4.append(this.LIZIZ);
            c1ilm4.LIZIZ("CountDownTimerV2", StringBuilderCache.release(sb4));
        }
        this.LIZ.onStart();
        LIZLLL(this.LIZIZ);
    }

    public final synchronized void LIZLLL(long j) {
        C1ILM c1ilm;
        if (this.LJI != null && (c1ilm = this.LIZLLL) != null) {
            c1ilm.LIZ("CountDownTimerV2", "TAG:CountDownTimerV2, scheduleAtFixedRate WARN. last scheduledFeature is not null!");
        }
        ScheduledFuture<?> scheduledFuture = this.LJI;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(true);
        }
        this.LJ = SystemClock.elapsedRealtime() + j;
        C1ILM c1ilm2 = this.LIZLLL;
        if (c1ilm2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scheduleAtFixedRate. duration:");
            sb.append(j);
            sb.append(", interval:");
            sb.append(this.LIZJ);
            c1ilm2.LIZIZ("CountDownTimerV2", StringBuilderCache.release(sb));
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        this.LJI = LJIIIIZZ.getValue().scheduleAtFixedRate(new Runnable() { // from class: X.1ILJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.LJII.get() == 1) {
                    long jElapsedRealtime = this.a.LJ - SystemClock.elapsedRealtime();
                    if (jElapsedRealtime <= 0) {
                        if (this.a.LJII.compareAndSet(1, 4)) {
                            this.a.LIZ();
                            C1ILM c1ilm3 = this.a.LIZLLL;
                            if (c1ilm3 != null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("onFinish. timeRemaining:");
                                sb2.append(jElapsedRealtime);
                                c1ilm3.LIZIZ("CountDownTimerV2", StringBuilderCache.release(sb2));
                            }
                            this.a.LIZ.onFinish();
                            return;
                        }
                        C1ILM c1ilm4 = this.a.LIZLLL;
                        if (c1ilm4 == null) {
                            return;
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("TAG:CountDownTimerV2, finish at illegal state:");
                        sb3.append(this.a.LJII.get());
                        c1ilm4.LIZ("CountDownTimerV2", StringBuilderCache.release(sb3));
                        return;
                    }
                    Ref.BooleanRef booleanRef2 = booleanRef;
                    if (booleanRef2.element) {
                        booleanRef2.element = false;
                        if (this.a.LIZLLL != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("onTick first time. timeRemaining:");
                            sb4.append(jElapsedRealtime);
                            String msg = StringBuilderCache.release(sb4);
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            ALog.d("CountDownTimerV2", msg);
                        }
                    }
                    this.a.LIZ.onTick(jElapsedRealtime);
                    return;
                }
                C1ILM c1ilm5 = this.a.LIZLLL;
                if (c1ilm5 == null) {
                    return;
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("TAG:CountDownTimerV2, finish at illegal state:");
                sb5.append(this.a.LJII.get());
                c1ilm5.LIZ("CountDownTimerV2", StringBuilderCache.release(sb5));
            }
        }, 0L, this.LIZJ, TimeUnit.MILLISECONDS);
    }

    public CountDownTimerV2(C1103700eib listener, long j, long j2) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ = listener;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = new C1ILM();
        this.LJFF = -1L;
        this.LJII = new AtomicInteger(0);
    }
}
