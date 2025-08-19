package com.bytedance.bdp.appbase.chain;

import X.C1HBJ;
import X.C1HBN;
import Y.ACallableS74S0300000_51;
import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class PuppetValue<T> {
    public final Flow LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public C1HBN<T> LIZLLL;
    public LinkChain<? super T, ?> LJ;
    public final LinkedList<TracePoint> LJFF;
    public final Object LJI;
    public C1HBJ LJII;
    public Integer LJIIIIZZ;
    public Long LJIIIZ;
    public BdpTask.Builder LJIIJ;
    public String LJIIJJI;

    public /* synthetic */ PuppetValue() {
        throw null;
    }

    public final void LIZ() {
        String strRelease;
        synchronized (this.LJI) {
            if (this.LIZLLL == null && this.LJII == null) {
                if (BdpTrace.ENABLE) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FL.");
                    sb.append(this.LIZ.LIZ);
                    sb.append('_');
                    sb.append(this.LIZJ);
                    sb.append(' ');
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("CANCEL ");
                sb2.append(this.LJIIJJI);
                this.LJII = new C1HBJ(new CancelEvent(StringBuilderCache.release(sb2)), "");
                Integer num = this.LJIIIIZZ;
                if (num != null) {
                    BdpPool.cancelTask(num.intValue());
                }
                LIZIZ(this.LJII, null, "CANCEL", this.LJIIJJI);
            }
        }
    }

    public final T suspend() throws SuspendEvent {
        TracePoint tracePoint;
        if (BdpTrace.ENABLE) {
            synchronized (this.LJI) {
                if (this.LIZLLL == null && this.LJII == null) {
                    this.LJIIIZ = Long.valueOf(SystemClock.elapsedRealtime());
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FL.");
                    sb.append(this.LIZ.LIZ);
                    sb.append('_');
                    sb.append(this.LIZJ);
                    sb.append(" SUSPEND ");
                    sb.append(this.LJIIJJI);
                    tracePoint = new TracePoint(StringBuilderCache.release(sb), "", 3);
                    BdpTrace.addNewPointToList(this.LJFF, tracePoint);
                } else {
                    throw new SuspendEvent(this);
                }
            }
            BdpTrace.sectionPoint(tracePoint);
            throw new SuspendEvent(this);
        }
        throw new SuspendEvent(this);
    }

    public final void setResumeTaskBuilder(BdpTask.Builder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LJIIJ = builder;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZJ(LinkChain<? super T, ?> c) {
        Intrinsics.checkNotNullParameter(c, "c");
        synchronized (this.LJI) {
            this.LJ = c;
            if (this.LIZIZ) {
                this.LIZ.LJIJ = this;
            }
        }
    }

    public final void error(Throwable err) {
        Intrinsics.checkNotNullParameter(err, "err");
        synchronized (this.LJI) {
            if (this.LIZLLL == null && this.LJII == null) {
                this.LJII = new C1HBJ(err, "");
                Integer num = this.LJIIIIZZ;
                if (num != null) {
                    BdpPool.cancelTask(num.intValue());
                }
                LIZIZ(this.LJII, null, "ERROR", this.LJIIJJI);
            }
        }
    }

    public final void resume(T t2) {
        synchronized (this.LJI) {
            if (this.LIZLLL == null && this.LJII == null) {
                this.LIZLLL = new C1HBN<>(t2);
                Integer num = this.LJIIIIZZ;
                if (num != null) {
                    BdpPool.cancelTask(num.intValue());
                }
                LIZIZ(null, t2, "RESUME", this.LJIIJJI);
            }
        }
    }

    public PuppetValue(Flow data, boolean z) {
        BdpTask.Builder builder;
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
        this.LIZIZ = z;
        Chain.Companion.getClass();
        this.LIZJ = Chain.LJIIJJI.incrementAndGet();
        LinkedList<TracePoint> linkedListCopyTraceList = BdpTrace.copyTraceList();
        this.LJFF = linkedListCopyTraceList == null ? new LinkedList<>() : linkedListCopyTraceList;
        this.LJI = new Object();
        BdpTask bdpTaskCurThreadTask = BdpPool.curThreadTask();
        if (bdpTaskCurThreadTask != null) {
            if (Intrinsics.areEqual(bdpTaskCurThreadTask, data.LJIJJ)) {
                BdpTask.TaskType taskType = bdpTaskCurThreadTask.taskType;
                taskType = (taskType == BdpTask.TaskType.MAIN || taskType == BdpTask.TaskType.LOGIC) ? BdpTask.TaskType.CPU : taskType;
                builder = new BdpTask.Builder();
                builder.taskType(taskType);
            } else {
                builder = bdpTaskCurThreadTask.newBuilder();
                builder.delayedMillis(0L);
                builder.stageListener(null);
            }
        } else {
            builder = new BdpTask.Builder();
            if (BdpPool.isOnMain()) {
                BdpTask bdpTask = data.LJIJJ;
                if ((bdpTask != null ? bdpTask.taskType : null) != BdpTask.TaskType.MAIN) {
                    builder.onMain();
                }
            }
        }
        this.LJIIJ = builder;
        this.LJIIJJI = "";
    }

    public final T suspend(long j, TimeUnit timeUnit) {
        Intrinsics.checkNotNullParameter(timeUnit, "timeUnit");
        synchronized (this.LJI) {
            if (this.LIZLLL != null || this.LJII != null) {
                throw new SuspendEvent(this);
            }
        }
        if (j <= 0) {
            return suspend();
        }
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.delayed(j, timeUnit);
        builder.runnable(new ALambdaS882S0100000_51(this, 162));
        this.LJIIIIZZ = Integer.valueOf(builder.start());
        return suspend();
    }

    public final void LIZIZ(C1HBJ c1hbj, T t2, String str, String str2) {
        long jElapsedRealtime;
        String strRelease;
        Long l = this.LJIIIZ;
        if (l != null) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - l.longValue();
        } else {
            jElapsedRealtime = 0;
        }
        if (BdpTrace.ENABLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FL.");
            sb.append(this.LIZ.LIZ);
            sb.append('_');
            sb.append(this.LIZJ);
            sb.append(' ');
            sb.append(str);
            sb.append(" D:");
            sb.append(jElapsedRealtime);
            sb.append(' ');
            sb.append(str2);
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = "";
        }
        BdpPool.directRun(strRelease, this.LJFF, new ACallableS74S0300000_51(c1hbj, this, t2, 1));
    }
}
