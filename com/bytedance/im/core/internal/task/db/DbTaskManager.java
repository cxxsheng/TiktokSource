package com.bytedance.im.core.internal.task.db;

import X.C1754630veU;
import X.C20433314qe;
import X.InterfaceC20415414nl;
import X.InterfaceC20429114py;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task.db.DbMonitorTask;
import com.bytedance.im.core.internal.task.db.DbTaskManager;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes37.dex */
public class DbTaskManager implements InterfaceC20415414nl {
    public final ConcurrentHashMap<DbType, InterfaceC20429114py> LIZ = new ConcurrentHashMap<>();
    public final IMSdkContext LIZIZ;

    @Override // X.InterfaceC20415414nl
    public final void release() {
        for (InterfaceC20429114py interfaceC20429114py : this.LIZ.values()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DbTask manager release ");
            sb.append(interfaceC20429114py);
            this.LIZIZ.getIMLogInternal().i(StringBuilderCache.release(sb));
            interfaceC20429114py.release();
        }
    }

    @Override // X.InterfaceC20415414nl
    public final void shutdown() {
        for (InterfaceC20429114py interfaceC20429114py : this.LIZ.values()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DbTask manager shutdown ");
            sb.append(interfaceC20429114py);
            this.LIZIZ.getIMLogInternal().i(StringBuilderCache.release(sb));
            interfaceC20429114py.shutdown();
        }
    }

    @Override // X.InterfaceC20415414nl
    public final /* bridge */ /* synthetic */ DbMonitorTask LJFF(DbTaskParams dbTaskParams) {
        return LJII(dbTaskParams, true);
    }

    public DbTaskManager(IMSdkContext iMSdkContext) {
        this.LIZIZ = iMSdkContext;
    }

    public final InterfaceC20429114py LJI(DbType dbType) {
        DbType dbTypeLIZ = DbTypeHelper.LIZ(dbType, this.LIZIZ);
        InterfaceC20429114py interfaceC20429114py = this.LIZ.get(dbTypeLIZ);
        if (interfaceC20429114py != null) {
            return interfaceC20429114py;
        }
        DbExecutorManager dbExecutorManager = new DbExecutorManager(this.LIZIZ, dbTypeLIZ);
        InterfaceC20429114py interfaceC20429114pyPutIfAbsent = this.LIZ.putIfAbsent(dbTypeLIZ, dbExecutorManager);
        if (interfaceC20429114pyPutIfAbsent != null) {
            return interfaceC20429114pyPutIfAbsent;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DbTask new db executor manager ");
        sb.append(dbExecutorManager);
        this.LIZIZ.getIMLogInternal().i(StringBuilderCache.release(sb));
        return dbExecutorManager;
    }

    @Override // X.InterfaceC20415414nl
    public final <T> void LIZLLL(final DbTaskParams<T> dbTaskParams) {
        if (dbTaskParams.LJIIJJI > 0) {
            if (dbTaskParams.LIZJ == DbAction.WRITE && this.LIZIZ.LIZIZ(dbTaskParams.LIZIZ)) {
                this.LIZIZ.LJIL().LIZJ(dbTaskParams.LIZ, new ITaskRunnable() { // from class: X.14pw
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        DbTaskManager dbTaskManager = this.a;
                        DbTaskParams dbTaskParams2 = dbTaskParams;
                        dbTaskManager.getClass();
                        InterfaceC20429114py interfaceC20429114pyLJI = dbTaskManager.LJI(dbTaskParams2.LIZIZ);
                        DbMonitorTask dbMonitorTaskLJII = dbTaskManager.LJII(dbTaskParams2, dbTaskParams2.LJIIL);
                        if (dbTaskParams2.LJIIL) {
                            interfaceC20429114pyLJI.LLILIL(dbTaskParams2.LIZ, dbTaskParams2.LIZLLL, dbMonitorTaskLJII);
                            return null;
                        }
                        interfaceC20429114pyLJI.LLLF(dbTaskParams2.LIZ, dbTaskParams2.LIZLLL, dbMonitorTaskLJII);
                        return null;
                    }
                }, null, dbTaskParams.LJIIJJI, dbTaskParams.LJI);
                return;
            } else if (dbTaskParams.LIZJ == DbAction.READ && this.LIZIZ.LIZ(dbTaskParams.LIZIZ)) {
                this.LIZIZ.LJIL().LIZJ(dbTaskParams.LIZ, new ITaskRunnable() { // from class: X.14px
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        DbTaskManager dbTaskManager = this.a;
                        DbTaskParams dbTaskParams2 = dbTaskParams;
                        dbTaskManager.getClass();
                        InterfaceC20429114py interfaceC20429114pyLJI = dbTaskManager.LJI(dbTaskParams2.LIZIZ);
                        DbMonitorTask dbMonitorTaskLJII = dbTaskManager.LJII(dbTaskParams2, dbTaskParams2.LJIIL);
                        if (dbTaskParams2.LJIIL) {
                            interfaceC20429114pyLJI.u(dbTaskParams2.LIZ, dbTaskParams2.LIZLLL, dbMonitorTaskLJII);
                            return null;
                        }
                        interfaceC20429114pyLJI.LLLZI(dbTaskParams2.LIZ, dbTaskParams2.LIZLLL, dbMonitorTaskLJII);
                        return null;
                    }
                }, null, dbTaskParams.LJIIJJI, dbTaskParams.LJI);
                return;
            } else {
                final DbMonitorTask<T> dbMonitorTaskLJII = LJII(dbTaskParams, dbTaskParams.LJIIL);
                this.LIZIZ.LJIL().LIZJ(dbTaskParams.LIZ, new ITaskRunnable() { // from class: X.14pz
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        dbMonitorTaskLJII.LJLJLLL();
                        return null;
                    }
                }, null, dbTaskParams.LJIIJJI, dbTaskParams.LJI);
                return;
            }
        }
        DbMonitorTask<T> dbMonitorTaskLJII2 = LJII(dbTaskParams, false);
        if (!dbTaskParams.LJII && dbTaskParams.LIZJ == DbAction.WRITE && this.LIZIZ.LIZIZ(dbTaskParams.LIZIZ)) {
            LJI(dbTaskParams.LIZIZ).O0(dbTaskParams.LIZ, dbTaskParams.LIZLLL, dbMonitorTaskLJII2, dbTaskParams.LJFF, dbTaskParams.LJIIIZ);
        } else if (!dbTaskParams.LJII && dbTaskParams.LIZJ == DbAction.READ && this.LIZIZ.LIZ(dbTaskParams.LIZIZ)) {
            LJI(dbTaskParams.LIZIZ).J(dbTaskParams.LIZ, dbTaskParams.LIZLLL, dbMonitorTaskLJII2, dbTaskParams.LJFF, dbTaskParams.LJIIIZ);
        } else {
            this.LIZIZ.LJIL().LIZIZ(dbTaskParams.LIZ, dbMonitorTaskLJII2, dbTaskParams.LJFF, dbTaskParams.LJIIIIZZ, dbTaskParams.LJI, dbTaskParams.LJIIJ);
        }
    }

    public final <T> DbMonitorTask<T> LJII(DbTaskParams<T> dbTaskParams, boolean z) {
        return new DbMonitorTask<>(this.LIZIZ, dbTaskParams, z);
    }

    @Override // X.InterfaceC20415414nl
    public final boolean LIZJ(DbType dbType, boolean z, boolean z2) {
        InterfaceC20429114py interfaceC20429114pyLJI = LJI(dbType);
        if (interfaceC20429114pyLJI.LLLFZ()) {
            return true;
        }
        if (z && interfaceC20429114pyLJI.Q2()) {
            return true;
        }
        IMLogInternal iMLogInternal = this.LIZIZ.getIMLogInternal();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DbTask not in db thread query:");
        sb.append(z);
        sb.append(", write:");
        sb.append(z2);
        sb.append(" cur:[");
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append("] executors:");
        sb.append(interfaceC20429114pyLJI);
        iMLogInternal.e(StringBuilderCache.release(sb));
        return false;
    }

    @Override // X.InterfaceC20415414nl
    public final <T> void LIZ(String str, DbType dbType, DbExePriority dbExePriority, ITaskRunnable<T> iTaskRunnable) {
        LIZLLL(new DbTaskParams<>(str, dbType, DbAction.WRITE, dbExePriority, iTaskRunnable));
    }

    @Override // X.InterfaceC20415414nl
    public final void LIZIZ(DbType dbType, DbExePriority dbExePriority, C20433314qe c20433314qe, C1754630veU c1754630veU) {
        DbTaskParams dbTaskParams = new DbTaskParams("PlatformService_updateTempConversation", dbType, DbAction.WRITE, dbExePriority, c20433314qe);
        dbTaskParams.LJFF = c1754630veU;
        LIZLLL(dbTaskParams);
    }

    @Override // X.InterfaceC20415414nl
    public final <T> T LJ(String str, DbType dbType, DbExePriority dbExePriority, T t2, ITaskRunnable<T> iTaskRunnable) {
        DbAction dbAction = DbAction.READ;
        DbTaskParams<T> dbTaskParams = new DbTaskParams<>(str, dbType, dbAction, dbExePriority, iTaskRunnable);
        DbMonitorTask<T> dbMonitorTaskLJII = LJII(dbTaskParams, true);
        if (!dbTaskParams.LJII && dbTaskParams.LIZJ == DbAction.WRITE && this.LIZIZ.LIZIZ(dbTaskParams.LIZIZ)) {
            return (T) LJI(dbTaskParams.LIZIZ).P(dbTaskParams.LIZ, dbTaskParams.LIZLLL, t2, dbMonitorTaskLJII);
        }
        if (!dbTaskParams.LJII && dbTaskParams.LIZJ == dbAction && this.LIZIZ.LIZ(dbTaskParams.LIZIZ)) {
            return (T) LJI(dbTaskParams.LIZIZ).LLIIII(dbTaskParams.LIZ, dbTaskParams.LIZLLL, t2, dbMonitorTaskLJII);
        }
        return dbMonitorTaskLJII.LJLJLLL();
    }
}
