package com.tt.miniapp.monitor.thread.ipc;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.Interceptor;
import com.bytedance.bdp.bdpbase.ipc.Request;
import com.bytedance.bdp.bdpbase.ipc.Response;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class IpcMonitorInterceptor implements Interceptor {
    public BdpIPC curBdpIpc;
    public final ReentrantLock lock;
    public volatile long maxConcurrent;
    public volatile long periodDurationUs;
    public IpcExecuteWarnListener warnListener;
    public final BdpTask warnTask;
    public final AtomicLong concurrent = new AtomicLong(0);
    public final AtomicLong periodIpcCount = new AtomicLong(0);
    public long executeThresholdMs = -1;

    public IpcMonitorInterceptor() {
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.group(BdpTask.Companion.produceGroup(1));
        builder.onCPU();
        this.warnTask = builder.build();
        this.lock = new ReentrantLock();
    }

    public final IpcCollectInfo collectInfoAndReset() {
        long j;
        this.lock.lock();
        try {
            long j2 = this.periodIpcCount.get();
            long j3 = this.periodDurationUs;
            long j4 = this.maxConcurrent;
            this.periodIpcCount.set(0L);
            this.periodDurationUs = 0L;
            this.maxConcurrent = 0L;
            this.lock.unlock();
            if (j2 == 0) {
                j = 0;
            } else {
                j = j3 / j2;
            }
            return new IpcCollectInfo(j4, j, j2);
        } catch (Throwable th) {
            this.lock.unlock();
            throw th;
        }
    }

    @Override // com.bytedance.bdp.bdpbase.ipc.Interceptor
    public Response<?> intercept(Interceptor.Chain chain) {
        boolean zIsConnected;
        final String name;
        BdpTask.TaskType taskType;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        BdpIPC bdpIPC = this.curBdpIpc;
        if (bdpIPC != null) {
            zIsConnected = bdpIPC.isConnected();
        } else {
            zIsConnected = false;
        }
        if (zIsConnected && !request.isLocal()) {
            try {
                final long jIncrementAndGet = this.concurrent.incrementAndGet();
                long jNanoTime = System.nanoTime();
                Response<?> responseProceed = chain.proceed(request);
                Intrinsics.checkNotNullExpressionValue(responseProceed, "chain.proceed(request)");
                long jNanoTime2 = System.nanoTime() - jNanoTime;
                long j = 1000;
                final long j2 = jNanoTime2 / j;
                long j3 = this.executeThresholdMs;
                if (j3 > 0 && j2 > j3 * j && this.warnListener != null) {
                    final String targetClass = request.getTargetClass();
                    final String str = "";
                    if (targetClass == null) {
                        targetClass = "";
                    }
                    String methodName = request.getMethodName();
                    if (methodName != null) {
                        str = methodName;
                    }
                    BdpTask bdpTaskCurThreadTask = BdpPool.curThreadTask();
                    if (bdpTaskCurThreadTask == null || (taskType = bdpTaskCurThreadTask.taskType) == null || (name = taskType.name()) == null) {
                        name = ThreadMethodProxy.currentThread().getName();
                    }
                    BdpTask.Builder builderNewBuilder = this.warnTask.newBuilder();
                    builderNewBuilder.runnable(new Function0<Unit>() { // from class: com.tt.miniapp.monitor.thread.ipc.IpcMonitorInterceptor.intercept.1
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            IpcExecuteWarnListener ipcExecuteWarnListener = IpcMonitorInterceptor.this.warnListener;
                            if (ipcExecuteWarnListener != null) {
                                String str2 = targetClass;
                                String str3 = str;
                                long j4 = jIncrementAndGet;
                                long j5 = j2;
                                String threadName = name;
                                Intrinsics.checkNotNullExpressionValue(threadName, "threadName");
                                ipcExecuteWarnListener.warning(str2, str3, j4, j5, threadName);
                            }
                            return Unit.INSTANCE;
                        }
                    });
                    builderNewBuilder.start();
                }
                this.lock.lock();
                try {
                    this.maxConcurrent = Math.max(this.maxConcurrent, jIncrementAndGet);
                    this.periodIpcCount.incrementAndGet();
                    this.periodDurationUs += j2;
                    return responseProceed;
                } finally {
                    this.lock.unlock();
                }
            } finally {
                this.concurrent.decrementAndGet();
            }
        }
        Response<?> responseProceed2 = chain.proceed(request);
        Intrinsics.checkNotNullExpressionValue(responseProceed2, "chain.proceed(request)");
        return responseProceed2;
    }

    /* loaded from: classes44.dex */
    public static final class IpcCollectInfo {
        public final long avgDurationUs;
        public final long ipcCount;
        public final long maxConcurrent;

        private Object[] getObjects() {
            return new Object[]{Long.valueOf(this.maxConcurrent), Long.valueOf(this.avgDurationUs), Long.valueOf(this.ipcCount)};
        }

        public final long component1() {
            return this.maxConcurrent;
        }

        public final long component2() {
            return this.avgDurationUs;
        }

        public final long component3() {
            return this.ipcCount;
        }

        public final IpcCollectInfo copy(long j, long j2, long j3) {
            return new IpcCollectInfo(j, j2, j3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof IpcCollectInfo) {
                return CheckNpe.checkEqual(((IpcCollectInfo) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("IpcMonitorInterceptor$IpcCollectInfo:%s,%s,%s", getObjects());
        }

        public IpcCollectInfo(long j, long j2, long j3) {
            this.maxConcurrent = j;
            this.avgDurationUs = j2;
            this.ipcCount = j3;
        }
    }
}
