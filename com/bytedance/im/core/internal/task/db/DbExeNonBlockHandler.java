package com.bytedance.im.core.internal.task.db;

import O.O;
import X.RunnableC20429414q1;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMHandlerCenter;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.task.db.DbExeNonBlockHandler;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes37.dex */
public class DbExeNonBlockHandler<T> extends MultiInstanceBaseObject {
    public final String a;
    public final ITaskRunnable<T> b;
    public final ITaskCallback<T> c;
    public final DbExePriority d;
    public final boolean e;
    public final DbExecutors f;
    public final DbType g;
    public final boolean h;

    public final void run() {
        boolean zLIZ;
        if (this.b == null) {
            return;
        }
        ThreadControlExecutor threadControlExecutorH3 = this.f.h3(this.g);
        if (this.e) {
            zLIZ = threadControlExecutorH3.LIZ();
        } else {
            ThreadControlExecutor threadControlExecutorG3 = this.f.g3(this.g);
            zLIZ = threadControlExecutorH3.LIZ();
            if (!zLIZ) {
                zLIZ = threadControlExecutorG3.LIZ();
            }
            threadControlExecutorH3 = threadControlExecutorG3;
        }
        if (zLIZ && this.h) {
            if (getOptions().debuggable) {
                logi(O.C("DbTask.DbExeNonBlockHandler.directRun ", this.a, " ", ThreadMethodProxy.currentThread().getName()));
            }
            T tLJLJLLL = this.b.LJLJLLL();
            if (this.c != null) {
                ((IMHandlerCenter) this.imSdkContext.LJIILJJIL(IMHandlerCenter.class)).postRunnable(new RunnableC20429414q1(this, tLJLJLLL));
                return;
            }
            return;
        }
        DbTask dbTask = new DbTask(this.imSdkContext, this.d, this.a, threadControlExecutorH3.c.getAndIncrement(), threadControlExecutorH3, null, this.b, new ITaskCallback() { // from class: X.14q0
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                DbExeNonBlockHandler dbExeNonBlockHandler = this.a;
                if (dbExeNonBlockHandler.c != null) {
                    IMSdkContext iMSdkContext = dbExeNonBlockHandler.imSdkContext;
                    iMSdkContext.getClass();
                    ((IMHandlerCenter) iMSdkContext.LJIILJJIL(IMHandlerCenter.class)).postRunnable(new RunnableC20429414q1(dbExeNonBlockHandler, obj));
                }
            }
        });
        ThreadPoolExecutor threadPoolExecutor = threadControlExecutorH3.d;
        if (threadPoolExecutor == null) {
            return;
        }
        threadPoolExecutor.execute(dbTask);
    }

    public DbExeNonBlockHandler(IMSdkContext iMSdkContext, String str, boolean z, DbExecutors dbExecutors, DbType dbType, ITaskRunnable<T> iTaskRunnable, ITaskCallback<T> iTaskCallback, DbExePriority dbExePriority, boolean z2) {
        super(iMSdkContext);
        this.a = str;
        this.b = iTaskRunnable;
        this.c = iTaskCallback;
        this.f = dbExecutors;
        this.g = dbType;
        this.d = dbExePriority;
        this.e = z;
        this.h = z2;
    }
}
