package com.bytedance.im.core.internal.task_manage.delay_task.base;

import X.RunnableC20379614hz;
import com.bytedance.im.core.internal.task_manage.delay_task.base.AbsDelayTaskWrapper;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* loaded from: classes37.dex */
public abstract class AbsDelayTaskWrapper<TaskParam> extends MultiInstanceBaseObject {
    public final RunnableC20379614hz a;

    public abstract void h3(TaskParam taskparam);

    public abstract void i3();

    /* JADX WARN: Type inference failed for: r0v0, types: [X.14hz] */
    public AbsDelayTaskWrapper(IMSdkContext iMSdkContext) {
        super(iMSdkContext);
        this.a = new Runnable() { // from class: X.14hz
            @Override // java.lang.Runnable
            public final void run() {
                AbsDelayTaskWrapper absDelayTaskWrapper = this.a;
                TransmitHandler transmitHandler = absDelayTaskWrapper.getExecutorFactory().a;
                if (transmitHandler != null) {
                    QmiHandler.removeCallbacks2(transmitHandler, absDelayTaskWrapper.a);
                }
                absDelayTaskWrapper.logi("DelayTaskWrapper", "clearQueueAndTriggerTaskExecute");
                absDelayTaskWrapper.i3();
            }
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g3(long j, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addDelayTask, delayMillis=");
        sb.append(j);
        logi("DelayTaskWrapper", StringBuilderCache.release(sb));
        h3(obj);
        if (j <= 0) {
            TransmitHandler transmitHandler = getExecutorFactory().a;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacks2(transmitHandler, this.a);
            }
            logi("DelayTaskWrapper", "clearQueueAndTriggerTaskExecute");
            i3();
            return;
        }
        TransmitHandler transmitHandler2 = getExecutorFactory().a;
        if (transmitHandler2 == null) {
            return;
        }
        transmitHandler2.postDelayed(this.a, j);
    }
}
