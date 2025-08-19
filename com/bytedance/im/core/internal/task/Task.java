package com.bytedance.im.core.internal.task;

import android.os.Message;
import android.os.SystemClock;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.ReportTaskInfoConfig;
import com.bytedance.im.core.internal.task.Task;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.utils.IHandle;
import com.bytedance.im.core.utils.IImHandler;
import com.bytedance.im.core.utils.TraceLogParams;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.jvm.functions.Function0;

/* loaded from: classes37.dex */
public final class Task<T> implements Runnable, IHandle {

    /* renamed from: t, reason: collision with root package name */
    public static final Map<Integer, WeakReference<Task>> f7854t = new ConcurrentHashMap();
    public CallbackRunnable _d_p;
    public final String a;
    public final IMSdkContext b;
    public final ITaskRunnable<T> c;
    public final ITaskCallback<T> d;
    public T e;
    public final IImHandler f;
    public final IImHandler g;
    public final Executor h;
    public final ReportTaskInfoConfig i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f7855m;
    public long n;
    public long o;
    public Throwable p;
    public Throwable q;
    public final boolean r;
    public final TraceLogParams s;

    /* renamed from: com.bytedance.im.core.internal.task.Task$1, reason: invalid class name */
    public class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Task.this.b.LJII().monitorTask(Task.this.a, new Function0() { // from class: X.14p1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    Task.AnonymousClass1 anonymousClass1 = this.a;
                    Task.this.run();
                    return Task.this.e;
                }
            });
        }

        public AnonymousClass1() {
        }
    }

    public final void LJFF() {
        IImHandler iImHandler;
        if (this.i.enable == 1 && ((iImHandler = this.g) != null || (iImHandler = this.f) != null)) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 100002;
            messageObtain.obj = this;
            iImHandler.sendMessageDelayed(messageObtain, this.i.timeoutDurationMs);
        }
        this.j = SystemClock.uptimeMillis();
        this.h.execute(new AnonymousClass1());
    }

    @Override // java.lang.Runnable
    public final void run() {
        T tLJLJLLL;
        IImHandler iImHandler;
        TraceLogParams.LIZLLL.getClass();
        TraceLogParams.Companion.LIZ().set(this.s);
        if (this.i.enable == 1 && ((iImHandler = this.g) != null || (iImHandler = this.f) != null)) {
            iImHandler.removeMessages(100002);
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.l = jUptimeMillis - this.j;
        ITaskRunnable<T> iTaskRunnable = this.c;
        if (iTaskRunnable != null) {
            try {
                tLJLJLLL = iTaskRunnable.LJLJLLL();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.ta.tas15", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                this.p = e;
                IMMonitor.LIZLLL(this.b, e);
            }
        } else {
            tLJLJLLL = null;
        }
        long jUptimeMillis2 = SystemClock.uptimeMillis();
        this.k = jUptimeMillis2;
        this.f7855m = jUptimeMillis2 - jUptimeMillis;
        this.e = tLJLJLLL;
        if (this.d == null) {
            LIZJ(this);
            return;
        }
        IImHandler iImHandler2 = this.f;
        if (iImHandler2 != null) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 100001;
            messageObtain.obj = this;
            if (this.r) {
                iImHandler2.sendMessageAtFront(messageObtain);
            } else {
                iImHandler2.sendMessage(messageObtain);
            }
        }
    }

    public static String LIZIZ(Throwable th) {
        String stackTraceString = Log.getStackTraceString(th);
        if (stackTraceString.length() > 2048) {
            return stackTraceString.substring(0, 2048);
        }
        return stackTraceString;
    }

    @Override // com.bytedance.im.core.utils.IHandle
    public final void handleMsg(Message message) {
        Object obj = message.obj;
        if (!(obj instanceof Task)) {
        }
        Task task = (Task) obj;
        switch (message.what) {
            case 100001:
                LIZJ(task);
                break;
            case 100002:
                IImHandler iImHandler = this.g;
                if (iImHandler != null || (iImHandler = this.f) != null) {
                    iImHandler.removeMessages(100002);
                    iImHandler.post(new Runnable() { // from class: X.14p0
                        @Override // java.lang.Runnable
                        public final void run() {
                            Task task2 = this.a;
                            task2.getClass();
                            try {
                                if (task2.i.enable != 0 && IMMonitor.LIZIZ(task2.b, "im_sdk_task_wait_execute_timeout", 1.0f)) {
                                    TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(task2.b);
                                    teaEventMonitorBuilder.LIZ = "im_sdk_task_wait_execute_timeout";
                                    task2.LIZ(teaEventMonitorBuilder);
                                    teaEventMonitorBuilder.LJFF();
                                }
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.i.co.in.ta.tas15", "reportWaitExecuteTimeout", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    });
                    break;
                }
                break;
            case 100003:
                LJFF();
                break;
        }
    }

    public final void LIZ(TeaEventMonitorBuilder teaEventMonitorBuilder) {
        long size;
        long taskCount;
        String string;
        Executor executor = this.h;
        if (executor instanceof ThreadPoolExecutor) {
            size = ((ThreadPoolExecutor) executor).getQueue().size();
            taskCount = ((ThreadPoolExecutor) this.h).getTaskCount();
        } else {
            size = 0;
            taskCount = 0;
        }
        teaEventMonitorBuilder.LIZ(this.b.LJFF().LLLLIILL(this.h), "executor_name");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(Runtime.getRuntime().availableProcessors()), "processor_count");
        teaEventMonitorBuilder.LIZ(Long.valueOf(size), "work_queue_size");
        teaEventMonitorBuilder.LIZ(Long.valueOf(taskCount), "task_count");
        ITaskRunnable<T> iTaskRunnable = this.c;
        if (iTaskRunnable == null) {
            string = "null";
        } else {
            string = iTaskRunnable.toString();
        }
        teaEventMonitorBuilder.LIZ(string, "task_name");
    }

    public final void LIZJ(Task task) {
        if (task == null) {
            return;
        }
        long jUptimeMillis = SystemClock.uptimeMillis();
        this.n = jUptimeMillis - this.k;
        ITaskCallback<T> iTaskCallback = task.d;
        if (iTaskCallback != null) {
            ((ConcurrentHashMap) f7854t).remove(Integer.valueOf(task.hashCode()));
            try {
                iTaskCallback.LLIIJI(task.e);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.i.co.in.ta.tas15", "hact", "java/lang/Exception", ProfileManager.VERSION);
                this.q = e;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                IMMonitor.LIZLLL(this.b, e);
            }
        }
        this.o = SystemClock.uptimeMillis() - jUptimeMillis;
        IImHandler iImHandler = this.g;
        if (iImHandler != null || (iImHandler = this.f) != null) {
            iImHandler.post(new Runnable() { // from class: X.14oz
                @Override // java.lang.Runnable
                public final void run() {
                    Task task2 = this.a;
                    task2.getClass();
                    try {
                        if (task2.i.enable != 0) {
                            if (IMMonitor.LIZIZ(task2.b, "im_sdk_task_info", 0.001f)) {
                                task2.LJ("im_sdk_task_info");
                            }
                            if (task2.f7855m > task2.i.executeTooLongMs && IMMonitor.LIZIZ(task2.b, "im_sdk_task_execute_too_long", 1.0f)) {
                                task2.LJ("im_sdk_task_execute_too_long");
                            }
                            if (task2.o > task2.i.callbackTooLongMs && IMMonitor.LIZIZ(task2.b, "im_sdk_task_callback_too_long", 1.0f)) {
                                task2.LJ("im_sdk_task_callback_too_long");
                            }
                            if (task2.p != null && IMMonitor.LIZIZ(task2.b, "im_sdk_task_execute_error", 1.0f)) {
                                task2.LIZLLL("im_sdk_task_execute_error", task2.p);
                            }
                            if (task2.q != null && IMMonitor.LIZIZ(task2.b, "im_sdk_task_callback_error", 1.0f)) {
                                task2.LIZLLL("im_sdk_task_callback_error", task2.q);
                            }
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.co.in.ta.tas15", "reportTaskInfo", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    public final void LJ(String str) {
        boolean z;
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.b);
        teaEventMonitorBuilder.LIZ = str;
        LIZ(teaEventMonitorBuilder);
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.l), "wait_executor_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.f7855m), "execute_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.n), "wait_main_thread_cost");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.o), "execute_callback_cost");
        Throwable th = this.p;
        String str2 = "unknown";
        String str3 = ProfileManager.VERSION;
        if (th != null) {
            teaEventMonitorBuilder.LIZ(ProfileManager.VERSION, "execute_error");
            String message = this.p.getMessage();
            if (message == null) {
                message = "unknown";
            }
            teaEventMonitorBuilder.LIZ(message, "error_msg");
            teaEventMonitorBuilder.LIZ(LIZIZ(this.p), "error_stack");
            z = true;
        } else {
            teaEventMonitorBuilder.LIZ("0", "execute_error");
            z = false;
        }
        if (this.q != null) {
            teaEventMonitorBuilder.LIZ(ProfileManager.VERSION, "execute_callback_error");
            String message2 = this.q.getMessage();
            if (message2 != null) {
                str2 = message2;
            }
            teaEventMonitorBuilder.LIZ(str2, "error_msg");
            teaEventMonitorBuilder.LIZ(LIZIZ(this.q), "error_stack");
        } else {
            teaEventMonitorBuilder.LIZ("0", "execute_callback_error");
            if (!z) {
                str3 = "0";
            }
        }
        teaEventMonitorBuilder.LIZ(str3, "has_error");
        teaEventMonitorBuilder.LJFF();
    }

    public final void LIZLLL(String str, Throwable th) {
        String string;
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.b);
        teaEventMonitorBuilder.LIZ = str;
        String message = th.getMessage();
        if (message == null) {
            message = "unknown";
        }
        teaEventMonitorBuilder.LIZ(message, "error_msg");
        teaEventMonitorBuilder.LIZ(LIZIZ(th), "error_stack");
        ITaskRunnable<T> iTaskRunnable = this.c;
        if (iTaskRunnable == null) {
            string = "null";
        } else {
            string = iTaskRunnable.toString();
        }
        teaEventMonitorBuilder.LIZ(string, "task_name");
        teaEventMonitorBuilder.LJFF();
    }

    public Task(String str, IMSdkContext iMSdkContext, ITaskRunnable<T> iTaskRunnable, ITaskCallback<T> iTaskCallback, Executor executor, boolean z) {
        this.b = iMSdkContext;
        this.c = iTaskRunnable;
        this.d = iTaskCallback;
        this.f = iMSdkContext.LJII().getHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this, true);
        this.g = iMSdkContext.LJFF().b3(this);
        this.h = executor;
        this.i = iMSdkContext.getOptions().reportTaskInfoConfig;
        iMSdkContext.getUid();
        this.r = z;
        this.a = str;
        TraceLogParams.LIZLLL.getClass();
        this.s = (TraceLogParams) TraceLogParams.Companion.LIZ().get();
    }
}
