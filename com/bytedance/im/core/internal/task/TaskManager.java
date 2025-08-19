package com.bytedance.im.core.internal.task;

import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.link.handler.IMHandlerCenter;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public class TaskManager implements ITaskManager {
    public final IMSdkContext LIZ;

    public TaskManager(IMSdkContext iMSdkContext) {
        this.LIZ = iMSdkContext;
    }

    @Override // com.bytedance.im.core.internal.task.ITaskManager
    public final <T> void execute(String str, ITaskRunnable<T> iTaskRunnable, ITaskCallback<T> iTaskCallback) {
        LIZIZ(str, iTaskRunnable, iTaskCallback, false, null, false);
    }

    @Override // com.bytedance.im.core.internal.task.ITaskManager
    public final <T> void LIZ(String str, ITaskRunnable<T> iTaskRunnable, ITaskCallback<T> iTaskCallback, Executor executor) {
        LIZIZ(str, iTaskRunnable, iTaskCallback, false, executor, false);
    }

    public final <T> void LIZJ(String str, ITaskRunnable<T> iTaskRunnable, ITaskCallback<T> iTaskCallback, long j, Executor executor) {
        Executor executorLLIIIZ = executor;
        if (iTaskRunnable != null) {
            if (executorLLIIIZ == null) {
                executorLLIIIZ = this.LIZ.getIIMUtilService().getExecutorFactory().LLIIIZ();
            }
            if ((executorLLIIIZ instanceof ExecutorService) && ((ExecutorService) executorLLIIIZ).isShutdown()) {
                this.LIZ.getIMLogInternal().i("executorDelay not start, isShutdown = true");
                return;
            }
            if (executorLLIIIZ != null) {
                Task task = new Task(str, this.LIZ, iTaskRunnable, iTaskCallback, executorLLIIIZ, false);
                IImHandler iImHandler = task.g;
                if (iImHandler == null && (iImHandler = task.f) == null) {
                    return;
                }
                Message messageObtain = Message.obtain();
                messageObtain.what = 100003;
                messageObtain.obj = task;
                iImHandler.sendMessageDelayed(messageObtain, j);
                return;
            }
            this.LIZ.getIMLogInternal().i("executeDelay not start, executor is null");
        }
    }

    public final <T> void LIZIZ(String str, final ITaskRunnable<T> iTaskRunnable, final ITaskCallback<T> iTaskCallback, boolean z, Executor executor, boolean z2) {
        Executor executorLLIIIZ = executor;
        if (iTaskRunnable != null) {
            if (executorLLIIIZ == null) {
                if (z && !ThreadUtils.LIZIZ()) {
                    try {
                        final Object objMonitorTask = this.LIZ.LJII().monitorTask(str, new Function0() { // from class: X.14nr
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return iTaskRunnable.LJLJLLL();
                            }
                        });
                        if (iTaskCallback != null) {
                            IMSdkContext iMSdkContext = this.LIZ;
                            iMSdkContext.getClass();
                            ((IMHandlerCenter) iMSdkContext.LJIILJJIL(IMHandlerCenter.class)).runInMainThread(new Runnable() { // from class: X.14nq
                                @Override // java.lang.Runnable
                                public final void run() {
                                    ITaskCallback iTaskCallback2 = iTaskCallback;
                                    Object obj = objMonitorTask;
                                    if (iTaskCallback2 != null) {
                                        iTaskCallback2.LLIIJI(obj);
                                    }
                                }
                            });
                            return;
                        }
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.i.co.in.ta.TaskManager", "exe", "java/lang/Exception", ProfileManager.VERSION);
                        IMMonitor.LIZLLL(this.LIZ, e);
                        return;
                    }
                }
                executorLLIIIZ = this.LIZ.getIIMUtilService().getExecutorFactory().LLIIIZ();
            }
            if ((executorLLIIIZ instanceof ExecutorService) && ((ExecutorService) executorLLIIIZ).isShutdown()) {
                this.LIZ.getIMLogInternal().i("execute1 not start, isShutdown = true");
            } else if (executorLLIIIZ != null) {
                new Task(str, this.LIZ, iTaskRunnable, iTaskCallback, executorLLIIIZ, z2).LJFF();
            } else {
                this.LIZ.getIMLogInternal().i("execute1 not start, executor is null");
            }
        }
    }
}
