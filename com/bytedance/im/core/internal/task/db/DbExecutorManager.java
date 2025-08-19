package com.bytedance.im.core.internal.task.db;

import X.InterfaceC20429114py;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class DbExecutorManager extends MultiInstanceBaseObject implements InterfaceC20429114py {
    public final DbExecutors a;
    public final DbType b;

    @Override // X.InterfaceC20429114py
    public final void release() {
        shutdown();
    }

    @Override // X.InterfaceC20429114py
    public final boolean LLLFZ() {
        return this.a.h3(this.b).LIZ();
    }

    @Override // X.InterfaceC20429114py
    public final boolean Q2() {
        return this.a.g3(this.b).LIZ();
    }

    @Override // X.InterfaceC20429114py
    public final void shutdown() {
        DbExecutors dbExecutors = this.a;
        if (dbExecutors.a != null) {
            synchronized (dbExecutors.c) {
                if (dbExecutors.a != null) {
                    dbExecutors.a.LIZIZ();
                    dbExecutors.a = null;
                }
            }
        }
        if (dbExecutors.b != null) {
            synchronized (dbExecutors.d) {
                if (dbExecutors.b != null) {
                    dbExecutors.b.LIZIZ();
                    dbExecutors.b = null;
                }
            }
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{dbExecutors=");
        sb.append(this.a);
        sb.append(", dbType=");
        sb.append(this.b);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DbExecutorManager(IMSdkContext context, DbType dbType) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dbType, "dbType");
        this.a = new DbExecutors(context);
        this.b = dbType;
    }

    @Override // X.InterfaceC20429114py
    public final void LLILIL(String str, DbExePriority dbExePriority, DbMonitorTask dbMonitorTask) throws InterruptedException {
        new DbExeBlockHandler(this.imSdkContext, str, true, this.a, this.b, dbMonitorTask, dbExePriority, null).g3();
    }

    @Override // X.InterfaceC20429114py
    public final void LLLF(String taskName, DbExePriority priority, DbMonitorTask dbMonitorTask) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(priority, "priority");
        O0(taskName, priority, dbMonitorTask, null, true);
    }

    @Override // X.InterfaceC20429114py
    public final void LLLZI(String taskName, DbExePriority priority, DbMonitorTask runnable) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(priority, "priority");
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        J(taskName, priority, runnable, null, true);
    }

    @Override // X.InterfaceC20429114py
    public final void u(String str, DbExePriority dbExePriority, DbMonitorTask dbMonitorTask) throws InterruptedException {
        new DbExeBlockHandler(this.imSdkContext, str, false, this.a, this.b, dbMonitorTask, dbExePriority, null).g3();
    }

    @Override // X.InterfaceC20429114py
    public final Object LLIIII(String str, DbExePriority dbExePriority, Object obj, DbMonitorTask dbMonitorTask) {
        return new DbExeBlockHandler(this.imSdkContext, str, false, this.a, this.b, dbMonitorTask, dbExePriority, obj).g3();
    }

    @Override // X.InterfaceC20429114py
    public final Object P(String str, DbExePriority dbExePriority, Object obj, DbMonitorTask dbMonitorTask) {
        return new DbExeBlockHandler(this.imSdkContext, str, true, this.a, this.b, dbMonitorTask, dbExePriority, obj).g3();
    }

    @Override // X.InterfaceC20429114py
    public final void J(String taskName, DbExePriority priority, DbMonitorTask dbMonitorTask, ITaskCallback iTaskCallback, boolean z) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(priority, "priority");
        new DbExeNonBlockHandler(this.imSdkContext, taskName, false, this.a, this.b, dbMonitorTask, iTaskCallback, priority, z).run();
    }

    @Override // X.InterfaceC20429114py
    public final void O0(String taskName, DbExePriority priority, DbMonitorTask dbMonitorTask, ITaskCallback iTaskCallback, boolean z) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(priority, "priority");
        new DbExeNonBlockHandler(this.imSdkContext, taskName, true, this.a, this.b, dbMonitorTask, iTaskCallback, priority, z).run();
    }
}
