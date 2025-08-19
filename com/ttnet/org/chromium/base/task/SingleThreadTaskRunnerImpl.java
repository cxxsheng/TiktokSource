package com.ttnet.org.chromium.base.task;

import android.os.Handler;
import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ttnet.org.chromium.base.metrics.RecordHistogram;

/* loaded from: classes48.dex */
public class SingleThreadTaskRunnerImpl extends TaskRunnerImpl implements SingleThreadTaskRunner {
    public static final /* synthetic */ boolean $assertionsDisabled = false;
    public final Handler mHandler;
    public final boolean mPostPreNativeTasksAtFrontOfQueue;

    private void postAtFrontOfQueue() {
        Message messageObtain = Message.obtain(this.mHandler, this.mRunPreNativeTaskClosure);
        messageObtain.setAsynchronous(true);
        AsyncStackHandler.sendMessageAtFrontOfQueue(this.mHandler, messageObtain);
    }

    @Override // com.ttnet.org.chromium.base.task.SingleThreadTaskRunner
    public boolean belongsToCurrentThread() {
        Boolean boolBelongsToCurrentThreadInternal = belongsToCurrentThreadInternal();
        if (boolBelongsToCurrentThreadInternal != null) {
            return boolBelongsToCurrentThreadInternal.booleanValue();
        }
        if (ThreadMethodProxy.getLooperThread(this.mHandler.getLooper()) == ThreadMethodProxy.currentThread()) {
            return true;
        }
        return false;
    }

    @Override // com.ttnet.org.chromium.base.task.TaskRunnerImpl
    public void schedulePreNativeTask() {
        if (this.mHandler == null) {
            RecordHistogram.recordEnumeratedHistogram("Android.TaskScheduling.PreNativeTaskPostType", 2, 3);
        } else if (this.mPostPreNativeTasksAtFrontOfQueue) {
            RecordHistogram.recordEnumeratedHistogram("Android.TaskScheduling.PreNativeTaskPostType", 1, 3);
            postAtFrontOfQueue();
        } else {
            RecordHistogram.recordEnumeratedHistogram("Android.TaskScheduling.PreNativeTaskPostType", 0, 3);
            this.mHandler.post(this.mRunPreNativeTaskClosure);
        }
    }

    public SingleThreadTaskRunnerImpl(Handler handler, TaskTraits taskTraits) {
        this(handler, taskTraits, false);
    }

    public SingleThreadTaskRunnerImpl(Handler handler, TaskTraits taskTraits, boolean z) {
        super(taskTraits, "SingleThreadTaskRunnerImpl", 2);
        this.mHandler = handler;
        this.mPostPreNativeTasksAtFrontOfQueue = z;
    }
}
