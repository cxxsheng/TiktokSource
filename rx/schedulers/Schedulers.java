package rx.schedulers;

import X.C1H51;
import X.C1HAQ;
import X.C1HAW;
import X.C2357231H9a;
import X.C2357521HAd;
import X.C2357541HAf;
import X.C2357551HAg;
import X.InterfaceC2357691HAu;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicReference;
import rx.Scheduler;
import rx.internal.util.RxThreadFactory;

/* loaded from: classes48.dex */
public final class Schedulers {
    public static final AtomicReference<Schedulers> INSTANCE = new AtomicReference<>();
    public final Scheduler computationScheduler;
    public final Scheduler ioScheduler;
    public final Scheduler newThreadScheduler;

    public static Scheduler immediate() {
        return C2357231H9a.a;
    }

    public static Scheduler trampoline() {
        return C1HAW.a;
    }

    public static Scheduler computation() {
        return getInstance().computationScheduler;
    }

    public static Scheduler io() {
        return getInstance().ioScheduler;
    }

    public static Scheduler newThread() {
        return getInstance().newThreadScheduler;
    }

    public static C1HAQ test() {
        return new C1HAQ();
    }

    public static void reset() {
        Schedulers andSet = INSTANCE.getAndSet(null);
        if (andSet != null) {
            andSet.shutdownInstance();
        }
    }

    public static void shutdown() {
        Schedulers schedulers = getInstance();
        schedulers.shutdownInstance();
        synchronized (schedulers) {
            C2357521HAd.d.shutdown();
        }
    }

    public static void start() {
        Schedulers schedulers = getInstance();
        schedulers.startInstance();
        synchronized (schedulers) {
            C2357521HAd.d.start();
        }
    }

    public Schedulers() {
        C1H51.LJFF.LJ().getClass();
        this.computationScheduler = new C2357551HAg(new RxThreadFactory("RxComputationScheduler-"));
        this.ioScheduler = new C2357541HAf(new RxThreadFactory("RxIoScheduler-"));
        final RxThreadFactory rxThreadFactory = new RxThreadFactory("RxNewThreadScheduler-");
        this.newThreadScheduler = new Scheduler(rxThreadFactory) { // from class: X.1HAX
            public final ThreadFactory a;

            @Override // rx.Scheduler
            public final C1HAL createWorker() {
                return new C2357491HAa(this.a);
            }

            {
                this.a = rxThreadFactory;
            }
        };
    }

    public static Schedulers getInstance() {
        Schedulers schedulers;
        while (true) {
            AtomicReference<Schedulers> atomicReference = INSTANCE;
            Schedulers schedulers2 = atomicReference.get();
            if (schedulers2 != null) {
                return schedulers2;
            }
            schedulers = new Schedulers();
            while (!atomicReference.compareAndSet(null, schedulers)) {
                if (atomicReference.get() != null) {
                    break;
                }
            }
            return schedulers;
            schedulers.shutdownInstance();
        }
    }

    public synchronized void shutdownInstance() {
        Object obj = this.computationScheduler;
        if (obj instanceof InterfaceC2357691HAu) {
            ((InterfaceC2357691HAu) obj).shutdown();
        }
        Object obj2 = this.ioScheduler;
        if (obj2 instanceof InterfaceC2357691HAu) {
            ((InterfaceC2357691HAu) obj2).shutdown();
        }
        Object obj3 = this.newThreadScheduler;
        if (obj3 instanceof InterfaceC2357691HAu) {
            ((InterfaceC2357691HAu) obj3).shutdown();
        }
    }

    public synchronized void startInstance() {
        Object obj = this.computationScheduler;
        if (obj instanceof InterfaceC2357691HAu) {
            ((InterfaceC2357691HAu) obj).start();
        }
        Object obj2 = this.ioScheduler;
        if (obj2 instanceof InterfaceC2357691HAu) {
            ((InterfaceC2357691HAu) obj2).start();
        }
        Object obj3 = this.newThreadScheduler;
        if (obj3 instanceof InterfaceC2357691HAu) {
            ((InterfaceC2357691HAu) obj3).start();
        }
    }

    public static Scheduler from(final Executor executor) {
        return new Scheduler(executor) { // from class: X.1HAY
            public final Executor a;

            @Override // rx.Scheduler
            public final C1HAL createWorker() {
                return new C1HAZ(this.a);
            }

            {
                this.a = executor;
            }
        };
    }
}
