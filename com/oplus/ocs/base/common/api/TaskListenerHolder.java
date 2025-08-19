package com.oplus.ocs.base.common.api;

import android.os.Looper;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.oplus.ocs.base.common.constant.CommonStatusCodes;
import com.oplus.ocs.base.task.TaskImpl;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;

/* loaded from: classes46.dex */
public class TaskListenerHolder<T> {
    public final String a = "TaskListenerHolder";
    public Looper b;
    public TaskImpl<T> c;
    public int d;
    public SuccessNotifier<T> e;
    public FailureNotifier<T> f;
    public TaskListenerHolder<T>.TaskListenerHandler g;

    public interface FailureNotifier<T> {
        void onNotifyListenerFailed(TaskImpl<T> taskImpl, int i, String str);
    }

    public interface SuccessNotifier<T> {
        void notifyListener(TaskImpl<T> taskImpl);
    }

    public FailureNotifier<T> getFailureNotifier() {
        return this.f;
    }

    public Looper getLooper() {
        return this.b;
    }

    public SuccessNotifier getOnTaskSuccessListener() {
        return this.e;
    }

    public TaskImpl<T> getTask() {
        return this.c;
    }

    /* loaded from: classes30.dex */
    public class TaskListenerHandler extends com.oplus.ocs.base.common.a {
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            try {
                StackCarrier.replay(message);
                com_oplus_ocs_base_common_api_TaskListenerHolder$TaskListenerHandler_fork_by_async_handleMessage(message);
            } finally {
                StackCarrier.restore();
            }
        }

        public void com_oplus_ocs_base_common_api_TaskListenerHolder$TaskListenerHandler_fork_by_async_handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what == 1) {
                TaskListenerHolder.a(TaskListenerHolder.this, message.arg1);
                return;
            }
            throw new IllegalArgumentException();
        }

        public TaskListenerHandler(Looper looper) {
            super(looper);
        }
    }

    public void setErrorCode(int i) {
        this.d = i;
        Message messageObtain = Message.obtain();
        messageObtain.what = 1;
        messageObtain.arg1 = this.d;
        this.g.sendMessage(messageObtain);
    }

    public static /* synthetic */ void a(TaskListenerHolder taskListenerHolder, int i) {
        if (i == 0) {
            SuccessNotifier<T> successNotifier = taskListenerHolder.e;
            if (successNotifier != null) {
                successNotifier.notifyListener(taskListenerHolder.c);
                return;
            }
            return;
        }
        FailureNotifier<T> failureNotifier = taskListenerHolder.f;
        if (failureNotifier != null) {
            failureNotifier.onNotifyListenerFailed(taskListenerHolder.c, i, CommonStatusCodes.getStatusCodeString(i));
        }
    }

    public TaskListenerHolder(Looper looper, TaskImpl<T> taskImpl, SuccessNotifier<T> successNotifier, FailureNotifier<T> failureNotifier) {
        this.b = looper;
        this.c = taskImpl;
        this.e = successNotifier;
        this.f = failureNotifier;
        TaskListenerHolder<T>.TaskListenerHandler taskListenerHandler = new TaskListenerHandler(this.b);
        QmiHandler.setName2(taskListenerHandler, "TaskListenerHolder_<init>_g");
        this.g = taskListenerHandler;
    }
}
