package rx.internal.schedulers;

import X.C1H48;
import X.C2356071H4o;
import X.C2356161H4x;
import X.C2356191H5a;
import X.InterfaceC2356081H4p;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rx.exceptions.OnErrorNotImplementedException;

/* loaded from: classes48.dex */
public final class ScheduledAction extends AtomicReference<Thread> implements Runnable, InterfaceC2356081H4p {
    public static final long serialVersionUID = -3962399486978279857L;
    public CallbackRunnable _d_p;
    public final C1H48 action;
    public final C2356071H4o cancel;

    public static final class Remover extends AtomicBoolean implements InterfaceC2356081H4p {
        public static final long serialVersionUID = 247232374289553518L;
        public final C2356191H5a parent;
        public final ScheduledAction s;

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            return this.s.isUnsubscribed();
        }

        @Override // X.InterfaceC2356081H4p
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                this.parent.LIZIZ(this.s);
            }
        }

        public Remover(ScheduledAction scheduledAction, C2356191H5a c2356191H5a) {
            this.s = scheduledAction;
            this.parent = c2356191H5a;
        }
    }

    public static final class Remover2 extends AtomicBoolean implements InterfaceC2356081H4p {
        public static final long serialVersionUID = 247232374289553518L;
        public final C2356071H4o parent;
        public final ScheduledAction s;

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            return this.s.isUnsubscribed();
        }

        @Override // X.InterfaceC2356081H4p
        public void unsubscribe() {
            if (compareAndSet(false, true)) {
                C2356071H4o c2356071H4o = this.parent;
                ScheduledAction scheduledAction = this.s;
                if (!c2356071H4o.b) {
                    synchronized (c2356071H4o) {
                        List<InterfaceC2356081H4p> list = c2356071H4o.a;
                        if (!c2356071H4o.b && list != null) {
                            boolean zRemove = list.remove(scheduledAction);
                            if (zRemove) {
                                scheduledAction.unsubscribe();
                            }
                        }
                    }
                }
            }
        }

        public Remover2(ScheduledAction scheduledAction, C2356071H4o c2356071H4o) {
            this.s = scheduledAction;
            this.parent = c2356071H4o;
        }
    }

    @Override // X.InterfaceC2356081H4p
    public boolean isUnsubscribed() {
        return this.cancel.b;
    }

    @Override // X.InterfaceC2356081H4p
    public void unsubscribe() {
        if (!this.cancel.b) {
            this.cancel.unsubscribe();
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            try {
                lazySet(ThreadMethodProxy.currentThread());
                this.action.call();
            } finally {
                unsubscribe();
            }
        } catch (OnErrorNotImplementedException e) {
            signalError(new IllegalStateException("Exception thrown on Scheduler.Worker thread. Add `onError` handling.", e));
        } catch (Throwable th) {
            signalError(new IllegalStateException("Fatal Exception thrown on Scheduler.Worker thread.", th));
        }
    }

    public void add(InterfaceC2356081H4p interfaceC2356081H4p) {
        this.cancel.LIZ(interfaceC2356081H4p);
    }

    public ScheduledAction(C1H48 c1h48) {
        this.action = c1h48;
        this.cancel = new C2356071H4o();
    }

    public void add(final Future<?> future) {
        this.cancel.LIZ(new InterfaceC2356081H4p(future) { // from class: X.1GGO
            public final Future<?> a;

            @Override // X.InterfaceC2356081H4p
            public final boolean isUnsubscribed() {
                return this.a.isCancelled();
            }

            @Override // X.InterfaceC2356081H4p
            public final void unsubscribe() {
                if (this.b.get() != ThreadMethodProxy.currentThread()) {
                    this.a.cancel(true);
                } else {
                    this.a.cancel(false);
                }
            }

            {
                this.a = future;
            }
        });
    }

    public void addParent(C2356071H4o c2356071H4o) {
        this.cancel.LIZ(new Remover2(this, c2356071H4o));
    }

    public void signalError(Throwable th) {
        C2356161H4x.LIZ(th);
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
    }

    public void addParent(C2356191H5a c2356191H5a) {
        this.cancel.LIZ(new Remover(this, c2356191H5a));
    }

    public ScheduledAction(C1H48 c1h48, C2356071H4o c2356071H4o) {
        this.action = c1h48;
        this.cancel = new C2356071H4o(new Remover2(this, c2356071H4o));
    }

    public ScheduledAction(C1H48 c1h48, C2356191H5a c2356191H5a) {
        this.action = c1h48;
        this.cancel = new C2356071H4o(new Remover(this, c2356191H5a));
    }
}
