package com.bytedance.im.core.internal.task.db;

import X.C774530UJs;
import android.os.Handler;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkDbTaskManagerAB;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task.db.DbTask;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.report.IMPerfMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DbMonitorTask<T> implements ITaskRunnable<T> {
    public static final Companion j = new Companion();
    public static final Lazy<AtomicLong> k = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(66));
    public final IMSdkContext a;
    public final DbTaskParams<T> b;
    public final boolean c;
    public DbTaskState d;
    public final long e;
    public final long f;
    public long g;
    public long h;
    public long i;

    public static final class Companion {
    }

    public final long LIZIZ() {
        if (this.d == DbTaskState.NEW) {
            return System.currentTimeMillis() - this.e;
        }
        return this.h;
    }

    public final long LIZ() {
        int i = C774530UJs.LIZ[this.d.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return System.currentTimeMillis() - this.g;
                }
                throw new NoWhenBranchMatchedException();
            }
            return this.i;
        }
        return 0L;
    }

    public final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b.LIZ);
        sb.append(' ');
        sb.append(this.f);
        sb.append(' ');
        sb.append(this.b.LIZLLL);
        sb.append(' ');
        sb.append(this.b.LIZIZ);
        sb.append(' ');
        sb.append(this.b.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(LIZJ());
        sb.append("] state:");
        sb.append(this.d);
        sb.append(" wait:");
        sb.append(LIZIZ());
        sb.append("ms running:");
        sb.append(LIZ());
        sb.append("ms sync:");
        sb.append(this.c);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
    public final T LJLJLLL() {
        T tLJLJLLL;
        DbTaskParams<T> dbTaskParams = this.b;
        if (dbTaskParams.LJII) {
            if (dbTaskParams.LIZJ == DbAction.WRITE) {
                DbTask.j.getClass();
                DbTask.f7856m.set(Boolean.TRUE);
            }
            if (this.b.LIZJ == DbAction.READ) {
                DbTask.j.getClass();
                DbTask.l.set(Boolean.TRUE);
            }
        }
        this.d = DbTaskState.RUNNING;
        this.h = System.currentTimeMillis() - this.e;
        this.g = System.currentTimeMillis();
        DbTask.Companion companion = DbTask.j;
        String taskName = this.b.LIZ;
        Intrinsics.checkNotNullExpressionValue(taskName, "taskName");
        companion.getClass();
        ThreadLocal<String> threadLocal = DbTask.k;
        threadLocal.set(taskName);
        try {
            ITaskRunnable<T> iTaskRunnable = this.b.LJ;
            if (iTaskRunnable != null) {
                tLJLJLLL = iTaskRunnable.LJLJLLL();
            } else {
                tLJLJLLL = null;
            }
            this.i = System.currentTimeMillis() - this.g;
            this.d = DbTaskState.END;
            ((DbExecutorMonitor) this.a.LJIILJJIL(DbExecutorMonitor.class)).h3(this);
            IMPerfMonitor iMPerfMonitor = this.a.getIIMUtilService().getIMPerfMonitor();
            DbTaskParams<T> dbTaskParams2 = this.b;
            String str = dbTaskParams2.LIZ;
            long j2 = this.h;
            long j3 = this.i;
            DbType dbType = dbTaskParams2.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(dbType, "dbType");
            iMPerfMonitor.E3(str, j2, j3, j3 + j2, DbTypeHelper.LIZ(dbType, this.a), this.b.LIZJ, this.c);
            threadLocal.remove();
            DbTaskParams<T> dbTaskParams3 = this.b;
            if (dbTaskParams3.LJII) {
                if (dbTaskParams3.LIZJ == DbAction.WRITE) {
                    DbTask.Companion.LIZ();
                }
                if (this.b.LIZJ == DbAction.READ) {
                    DbTask.l.remove();
                }
            }
            return tLJLJLLL;
        } catch (Throwable th) {
            this.i = System.currentTimeMillis() - this.g;
            this.d = DbTaskState.END;
            ((DbExecutorMonitor) this.a.LJIILJJIL(DbExecutorMonitor.class)).h3(this);
            IMPerfMonitor iMPerfMonitor2 = this.a.getIIMUtilService().getIMPerfMonitor();
            DbTaskParams<T> dbTaskParams4 = this.b;
            String str2 = dbTaskParams4.LIZ;
            long j4 = this.h;
            long j5 = this.i;
            DbType dbType2 = dbTaskParams4.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(dbType2, "dbType");
            iMPerfMonitor2.E3(str2, j4, j5, j5 + j4, DbTypeHelper.LIZ(dbType2, this.a), this.b.LIZJ, this.c);
            DbTask.j.getClass();
            DbTask.k.remove();
            DbTaskParams<T> dbTaskParams5 = this.b;
            if (dbTaskParams5.LJII) {
                if (dbTaskParams5.LIZJ == DbAction.WRITE) {
                    DbTask.Companion.LIZ();
                }
                if (this.b.LIZJ == DbAction.READ) {
                    DbTask.l.remove();
                }
            }
            throw th;
        }
    }

    public DbMonitorTask(IMSdkContext imSdkContext, DbTaskParams<T> params, boolean z) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(params, "params");
        this.a = imSdkContext;
        this.b = params;
        this.c = z;
        this.d = DbTaskState.NEW;
        this.e = System.currentTimeMillis();
        j.getClass();
        long andIncrement = k.getValue().getAndIncrement();
        this.f = andIncrement;
        DbExecutorMonitor dbExecutorMonitor = (DbExecutorMonitor) imSdkContext.LJIILJJIL(DbExecutorMonitor.class);
        dbExecutorMonitor.getClass();
        if (dbExecutorMonitor.imSdkContext.getOptions().debuggable) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DbTask execute ");
            sb.append(LIZJ());
            dbExecutorMonitor.logi(StringBuilderCache.release(sb));
        }
        if (ImSdkDbTaskManagerAB.LIZIZ(dbExecutorMonitor.imSdkContext)) {
            synchronized (dbExecutorMonitor) {
                if (!dbExecutorMonitor.a) {
                    Handler handler = (Handler) dbExecutorMonitor.d.getValue();
                    if (handler != null) {
                        handler.sendEmptyMessageDelayed(1, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
                    }
                    dbExecutorMonitor.a = true;
                }
            }
            dbExecutorMonitor.b.put(Long.valueOf(andIncrement), this);
        }
        this.g = -1L;
        this.h = -1L;
        this.i = -1L;
    }
}
