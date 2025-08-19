package com.bytedance.im.core.internal.task.db;

import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkDbTaskManagerAB;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.PriorityBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class DbExecutors extends MultiInstanceBaseObject {
    public volatile ThreadControlExecutor a;
    public volatile ThreadControlExecutor b;
    public final Object c;
    public final Object d;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DbExecutors{read=");
        sb.append(this.a);
        sb.append(", write=");
        sb.append(this.b);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public DbExecutors(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.c = new Object();
        this.d = new Object();
    }

    public final ThreadControlExecutor g3(DbType dbType) {
        if (this.a == null) {
            synchronized (this.c) {
                if (this.a == null) {
                    IMSdkContext context = this.imSdkContext;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(dbType, "dbType");
                    int iLIZLLL = ImSdkDbTaskManagerAB.LIZ(context, dbType).LIZLLL();
                    if (iLIZLLL <= 0) {
                        iLIZLLL = Runtime.getRuntime().availableProcessors() + 1;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DbTask new read executor ");
                    sb.append(dbType.name());
                    sb.append(" poolSize:");
                    sb.append(iLIZLLL);
                    logi(StringBuilderCache.release(sb));
                    IMSdkContext iMSdkContext = this.imSdkContext;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("read-");
                    sb2.append(dbType.name());
                    this.a = new ThreadControlExecutor(iMSdkContext, StringBuilderCache.release(sb2));
                    this.a.d = new TransmitThreadPoolExecutor(iLIZLLL, iLIZLLL, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(10), this.a, new RejectedExecutionHandler() { // from class: com.bytedance.im.core.internal.task.db.DbExecutors.1
                        @Override // java.util.concurrent.RejectedExecutionHandler
                        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                            DbExecutors dbExecutors = DbExecutors.this;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("DbTask reject read ");
                            sb3.append(runnable);
                            sb3.append(" shutdown:");
                            sb3.append(threadPoolExecutor.isShutdown());
                            dbExecutors.loge(StringBuilderCache.release(sb3));
                        }
                    });
                }
            }
        }
        return this.a;
    }

    public final ThreadControlExecutor h3(DbType dbType) {
        if (this.b == null) {
            synchronized (this.d) {
                if (this.b == null) {
                    IMSdkContext context = this.imSdkContext;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(dbType, "dbType");
                    int iLJ = ImSdkDbTaskManagerAB.LIZ(context, dbType).LJ();
                    if (iLJ <= 0) {
                        iLJ = Runtime.getRuntime().availableProcessors() + 1;
                    }
                    IMSdkContext iMSdkContext = this.imSdkContext;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("write-");
                    sb.append(dbType.name());
                    this.b = new ThreadControlExecutor(iMSdkContext, StringBuilderCache.release(sb));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("DbTask new write executor ");
                    sb2.append(dbType.name());
                    logi(StringBuilderCache.release(sb2));
                    this.b.d = new TransmitThreadPoolExecutor(iLJ, iLJ, 0L, TimeUnit.MILLISECONDS, new PriorityBlockingQueue(10), this.b, new RejectedExecutionHandler() { // from class: com.bytedance.im.core.internal.task.db.DbExecutors.2
                        @Override // java.util.concurrent.RejectedExecutionHandler
                        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                            DbExecutors dbExecutors = DbExecutors.this;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("DbTask reject write ");
                            sb3.append(runnable);
                            sb3.append(" shutdown:");
                            sb3.append(threadPoolExecutor.isShutdown());
                            dbExecutors.loge(StringBuilderCache.release(sb3));
                        }
                    });
                }
            }
        }
        return this.b;
    }
}
