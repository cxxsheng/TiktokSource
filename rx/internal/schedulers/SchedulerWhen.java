package rx.internal.schedulers;

import X.C1H48;
import X.C1H53;
import X.C1H9F;
import X.C1H9Y;
import X.C1H9Z;
import X.C1HAL;
import X.C2357081H8l;
import X.C2357241H9b;
import X.C2357671HAs;
import X.C2357681HAt;
import X.InterfaceC2214731BfQ;
import X.InterfaceC2356081H4p;
import X.InterfaceC2356841H7n;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import rx.Observable;
import rx.Scheduler;
import rx.internal.operators.BufferUntilSubscriber;
import rx.internal.schedulers.SchedulerWhen;
import rx.subjects.PublishSubject;

/* loaded from: classes48.dex */
public final class SchedulerWhen extends Scheduler implements InterfaceC2356081H4p {
    public static final C2357241H9b d = new InterfaceC2356081H4p() { // from class: X.1H9b
        @Override // X.InterfaceC2356081H4p
        public final boolean isUnsubscribed() {
            return false;
        }

        @Override // X.InterfaceC2356081H4p
        public final void unsubscribe() {
        }
    };
    public static final C2357681HAt e = C2357671HAs.LIZ;
    public final Scheduler a;
    public final C1H9F b;
    public final C1H9Y c;

    public static abstract class ScheduledAction extends AtomicReference<InterfaceC2356081H4p> implements InterfaceC2356081H4p {
        public abstract InterfaceC2356081H4p callActual(C1HAL c1hal, InterfaceC2356841H7n interfaceC2356841H7n);

        public ScheduledAction() {
            super(SchedulerWhen.d);
        }

        @Override // X.InterfaceC2356081H4p
        public boolean isUnsubscribed() {
            return get().isUnsubscribed();
        }

        @Override // X.InterfaceC2356081H4p
        public void unsubscribe() {
            InterfaceC2356081H4p interfaceC2356081H4p;
            C2357681HAt c2357681HAt = SchedulerWhen.e;
            do {
                interfaceC2356081H4p = get();
                if (interfaceC2356081H4p == SchedulerWhen.e) {
                    return;
                }
            } while (!compareAndSet(interfaceC2356081H4p, c2357681HAt));
            if (interfaceC2356081H4p != SchedulerWhen.d) {
                interfaceC2356081H4p.unsubscribe();
            }
        }

        public void call(C1HAL c1hal, InterfaceC2356841H7n interfaceC2356841H7n) {
            C2357241H9b c2357241H9b;
            InterfaceC2356081H4p interfaceC2356081H4p = get();
            if (interfaceC2356081H4p == SchedulerWhen.e || interfaceC2356081H4p != (c2357241H9b = SchedulerWhen.d)) {
                return;
            }
            InterfaceC2356081H4p interfaceC2356081H4pCallActual = callActual(c1hal, interfaceC2356841H7n);
            if (!compareAndSet(c2357241H9b, interfaceC2356081H4pCallActual)) {
                interfaceC2356081H4pCallActual.unsubscribe();
            }
        }
    }

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.c.isUnsubscribed();
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        this.c.unsubscribe();
    }

    @Override // rx.Scheduler
    public final C1HAL createWorker() throws Throwable {
        final C1HAL c1halCreateWorker = this.a.createWorker();
        BufferUntilSubscriber bufferUntilSubscriberLIZ = BufferUntilSubscriber.LIZ();
        final C1H9F c1h9f = new C1H9F(bufferUntilSubscriberLIZ);
        Object map = bufferUntilSubscriberLIZ.map(new C2357081H8l(c1halCreateWorker));
        C1HAL c1hal = new C1HAL() { // from class: X.1H9U
            public final AtomicBoolean a = new AtomicBoolean();

            @Override // X.InterfaceC2356081H4p
            public final boolean isUnsubscribed() {
                return this.a.get();
            }

            @Override // X.InterfaceC2356081H4p
            public final void unsubscribe() {
                if (this.a.compareAndSet(false, true)) {
                    c1halCreateWorker.unsubscribe();
                    c1h9f.onCompleted();
                }
            }

            @Override // X.C1HAL
            public final InterfaceC2356081H4p LIZIZ(C1H48 c1h48) {
                SchedulerWhen.ImmediateAction immediateAction = new SchedulerWhen.ImmediateAction(c1h48);
                c1h9f.onNext(immediateAction);
                return immediateAction;
            }

            @Override // X.C1HAL
            public final InterfaceC2356081H4p LIZJ(C1H48 c1h48, long j, TimeUnit timeUnit) {
                SchedulerWhen.DelayedAction delayedAction = new SchedulerWhen.DelayedAction(c1h48, j, timeUnit);
                c1h9f.onNext(delayedAction);
                return delayedAction;
            }
        };
        this.b.onNext(map);
        return c1hal;
    }

    public static class ImmediateAction extends ScheduledAction {
        public final C1H48 action;

        public ImmediateAction(C1H48 c1h48) {
            this.action = c1h48;
        }

        @Override // rx.internal.schedulers.SchedulerWhen.ScheduledAction
        public InterfaceC2356081H4p callActual(C1HAL c1hal, InterfaceC2356841H7n interfaceC2356841H7n) {
            return c1hal.LIZIZ(new C1H9Z(this.action, interfaceC2356841H7n));
        }
    }

    public static class DelayedAction extends ScheduledAction {
        public final C1H48 action;
        public final long delayTime;
        public final TimeUnit unit;

        @Override // rx.internal.schedulers.SchedulerWhen.ScheduledAction
        public InterfaceC2356081H4p callActual(C1HAL c1hal, InterfaceC2356841H7n interfaceC2356841H7n) {
            return c1hal.LIZJ(new C1H9Z(this.action, interfaceC2356841H7n), this.delayTime, this.unit);
        }

        public DelayedAction(C1H48 c1h48, long j, TimeUnit timeUnit) {
            this.action = c1h48;
            this.delayTime = j;
            this.unit = timeUnit;
        }
    }

    public SchedulerWhen(InterfaceC2214731BfQ<Observable<Observable<C1H53>>, C1H53> interfaceC2214731BfQ, Scheduler scheduler) throws Throwable {
        this.a = scheduler;
        PublishSubject publishSubjectLIZ = PublishSubject.LIZ();
        this.b = new C1H9F(publishSubjectLIZ);
        C1H53 c1h53Call = interfaceC2214731BfQ.call(publishSubjectLIZ.onBackpressureBuffer());
        c1h53Call.getClass();
        final C1H9Y c1h9y = new C1H9Y();
        c1h53Call.LIZ(new InterfaceC2356841H7n() { // from class: X.1H9W
            @Override // X.InterfaceC2356841H7n
            public final void onCompleted() {
                c1h9y.unsubscribe();
            }

            @Override // X.InterfaceC2356841H7n
            public final void onSubscribe(InterfaceC2356081H4p interfaceC2356081H4p) {
                c1h9y.LIZ(interfaceC2356081H4p);
            }

            @Override // X.InterfaceC2356841H7n
            public final void onError(Throwable th) {
                C2356161H4x.LIZ(th);
                c1h9y.unsubscribe();
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th);
            }
        });
        this.c = c1h9y;
    }
}
