package com.ss.android.ugc.aweme.publish;

import X.C0KP4;
import X.C0KP5;
import X.C0KP6;
import X.C0KP7;
import X.C520970KOm;
import X.C521100KOz;
import X.C526540Ke9;
import X.C526600KeF;
import X.InterfaceC526530Ke8;
import Y.ACallableS399S0100000_12;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.port.internal.Task;
import com.ss.android.ugc.aweme.publish.AbsTask;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public abstract class AbsTask<P, R> implements Task<P, R> {
    public static final C521100KOz n = new C521100KOz();
    public static final Lazy<SerialTaskExecutor> o = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(382));
    public CallbackRunnable _d_p;
    public final String a;
    public final String b;
    public P c;
    public C0KP4<R> d;
    public Task.Status e;
    public float f;
    public Executor g;
    public final LinkedHashSet<InterfaceC526530Ke8<P, R>> h;
    public final TransmitHandler i;
    public final AtomicBoolean j;
    public final AtomicBoolean k;
    public final C526600KeF l;

    /* renamed from: m, reason: collision with root package name */
    public final C520970KOm f11930m;

    public static void LIZJ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public abstract C0KP4<R> LIZLLL();

    @Override // java.lang.Runnable
    public final void run() {
        run();
    }

    @Override // com.ss.android.ugc.aweme.port.internal.Task
    public boolean cancel() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel, mayInterruptIfRunning: ");
        sb.append(true);
        LIZJ(StringBuilderCache.release(sb));
        this.k.set(true);
        return cancel(true);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task[");
        sb.append(this.b);
        sb.append("], status: ");
        sb.append(this.e);
        sb.append(", bizTag: ");
        sb.append(this.a);
        sb.append(", result: ");
        sb.append(this.d);
        return StringBuilderCache.release(sb);
    }

    public void LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStatusChanged, status: ");
        sb.append(this.e);
        LIZJ(StringBuilderCache.release(sb));
        int i = C526540Ke9.LIZ[this.e.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    this.f11930m.LIZJ = System.currentTimeMillis();
                    LJFF(1.0f);
                    Iterator<InterfaceC526530Ke8<P, R>> it = this.h.iterator();
                    while (it.hasNext()) {
                        it.next().LIZIZ(this, this.d);
                    }
                }
            } else {
                this.f11930m.LIZIZ = System.currentTimeMillis();
                Iterator<InterfaceC526530Ke8<P, R>> it2 = this.h.iterator();
                while (it2.hasNext()) {
                    it2.next().LIZ(this);
                }
            }
        } else {
            this.f11930m.LIZ = System.currentTimeMillis();
        }
        Iterator<InterfaceC526530Ke8<P, R>> it3 = this.h.iterator();
        while (it3.hasNext()) {
            it3.next().LIZLLL(this, this.e);
        }
    }

    public final void LJI(P p) {
        LJII(p, null);
    }

    public final boolean LIZ(InterfaceC526530Ke8<P, R> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return this.h.add(callback);
    }

    public final void LJFF(float f) {
        if (this.f != f) {
            this.f = f;
            Iterator<InterfaceC526530Ke8<P, R>> it = this.h.iterator();
            while (it.hasNext()) {
                it.next().LIZJ(this);
            }
        }
    }

    public AbsTask(String str) {
        this.a = str;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        this.b = string;
        C521100KOz c521100KOz = n;
        C0KP5 c0kp5 = C0KP4.LIZ;
        c521100KOz.getClass();
        Intrinsics.checkNotNullParameter(c0kp5, "<this>");
        this.d = new C0KP6();
        this.e = Task.Status.INITIALED;
        this.h = new LinkedHashSet<>();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback(this) { // from class: X.0Ke7
            public final /* synthetic */ AbsTask<P, R> a;

            {
                this.a = this;
            }

            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LIZ(message);
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }

            public final void LIZ(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                int i = msg.what;
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            this.a.LJFF(msg.arg2 / 10000.0f);
                            return;
                        }
                        return;
                    } else {
                        AbsTask<P, R> absTask = this.a;
                        Object obj = msg.obj;
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.port.internal.Task.Result<R of com.ss.android.ugc.aweme.publish.AbsTask>");
                        absTask.LIZIZ((C0KP4) obj);
                        return;
                    }
                }
                AbsTask<P, R> absTask2 = this.a;
                Task.Status value = Task.Status.RUNNING;
                absTask2.getClass();
                Intrinsics.checkNotNullParameter(value, "value");
                if (absTask2.e == value) {
                    return;
                }
                absTask2.e = value;
                absTask2.LJ();
            }
        });
        QmiHandler.setName2(transmitHandler, "AbsTask_<init>_handler");
        this.i = transmitHandler;
        this.j = new AtomicBoolean();
        this.k = new AtomicBoolean();
        final ACallableS399S0100000_12 aCallableS399S0100000_12 = new ACallableS399S0100000_12(this, 33);
        this.l = new FutureTask<C0KP4<R>>(aCallableS399S0100000_12) { // from class: X.0KeF
            public CallbackRunnable _d_p;

            @Override // java.util.concurrent.FutureTask
            public final void done() throws ExecutionException, InterruptedException {
                try {
                    AbsTask<P, R> absTask = this.a;
                    C0KP4<R> c0kp4 = get();
                    Intrinsics.checkNotNullExpressionValue(c0kp4, "get(...)");
                    if (!absTask.j.get()) {
                        absTask.i.obtainMessage(2, c0kp4).sendToTarget();
                    }
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pu.AbsTask$future$1", "done", "java/lang/InterruptedException", ProfileManager.VERSION);
                } catch (CancellationException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pu.AbsTask$future$1", "done", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
                    AbsTask<P, R> absTask2 = this.a;
                    C521100KOz c521100KOz2 = AbsTask.n;
                    C0KP5 c0kp52 = C0KP4.LIZ;
                    c521100KOz2.getClass();
                    Intrinsics.checkNotNullParameter(c0kp52, "<this>");
                    C0KP7 c0kp7 = new C0KP7();
                    if (!absTask2.j.get()) {
                        absTask2.i.obtainMessage(2, c0kp7).sendToTarget();
                    }
                } catch (ExecutionException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.pu.AbsTask$future$1", "done", "java/util/concurrent/ExecutionException", ProfileManager.VERSION);
                    throw new RuntimeException("An error occurred while executing AbsTask.onExecute()", e3.getCause());
                }
            }
        };
        this.f11930m = new C520970KOm(0);
    }

    public final void LIZIZ(C0KP4<R> result) {
        C0KP4<R> c0kp7;
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.k.get()) {
            C521100KOz c521100KOz = n;
            C0KP5 c0kp5 = C0KP4.LIZ;
            c521100KOz.getClass();
            Intrinsics.checkNotNullParameter(c0kp5, "<this>");
            c0kp7 = new C0KP7<>();
        } else {
            c0kp7 = result;
        }
        this.d = c0kp7;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finish, result: ");
        sb.append(result);
        sb.append(", this.result: ");
        sb.append(this.d);
        LIZJ(StringBuilderCache.release(sb));
        Task.Status value = Task.Status.FINISHED;
        Intrinsics.checkNotNullParameter(value, "value");
        if (this.e != value) {
            this.e = value;
            LJ();
        }
    }

    public void LJII(P p, Executor executor) {
        int i = C526540Ke9.LIZ[this.e.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                this.c = p;
                Task.Status value = Task.Status.PENDING;
                Intrinsics.checkNotNullParameter(value, "value");
                if (this.e != value) {
                    this.e = value;
                    LJ();
                }
                if (executor == null && (executor = this.g) == null) {
                    n.getClass();
                    executor = o.getValue();
                }
                executor.execute(this);
                return;
            }
            throw new IllegalStateException("Cannot execute task: the task has already been executed a task can be executed only once)");
        }
        throw new IllegalStateException("Cannot execute task: the task is already started.");
    }
}
