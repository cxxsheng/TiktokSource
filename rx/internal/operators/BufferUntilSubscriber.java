package rx.internal.operators;

import X.C1H4E;
import X.C1H9O;
import X.C1H9T;
import X.InterfaceC2355561H2p;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicReference;
import rx.internal.operators.NotificationLite;

/* loaded from: classes48.dex */
public final class BufferUntilSubscriber<T> extends C1H4E<T, T> {
    public static final C1H9T c = new InterfaceC2355561H2p() { // from class: X.1H9T
        @Override // X.InterfaceC2355561H2p
        public final void onCompleted() {
        }

        @Override // X.InterfaceC2355561H2p
        public final void onError(Throwable th) {
        }

        @Override // X.InterfaceC2355561H2p
        public final void onNext(Object obj) {
        }
    };
    public final State<T> a;
    public boolean b;

    public static <T> BufferUntilSubscriber<T> LIZ() {
        return new BufferUntilSubscriber<>(new State());
    }

    @Override // X.InterfaceC2355561H2p
    public final void onCompleted() {
        if (this.b) {
            this.a.get().onCompleted();
        } else {
            LIZIZ(NotificationLite.LIZ);
        }
    }

    public BufferUntilSubscriber(State<T> state) {
        super(new C1H9O(state));
        this.a = state;
    }

    @Override // X.InterfaceC2355561H2p
    public final void onError(Throwable th) {
        if (this.b) {
            this.a.get().onError(th);
        } else {
            LIZIZ(new NotificationLite.OnErrorSentinel(th));
        }
    }

    @Override // X.InterfaceC2355561H2p
    public final void onNext(T t2) {
        if (this.b) {
            this.a.get().onNext(t2);
            return;
        }
        if (t2 == null) {
            t2 = (T) NotificationLite.LIZIZ;
        }
        LIZIZ(t2);
    }

    public final void LIZIZ(Object obj) {
        synchronized (this.a.guard) {
            this.a.buffer.add(obj);
            if (this.a.get() != null) {
                State<T> state = this.a;
                if (!state.emitting) {
                    this.b = true;
                    state.emitting = true;
                }
            }
        }
        if (!this.b) {
            return;
        }
        while (true) {
            Object objPoll = this.a.buffer.poll();
            if (objPoll != null) {
                NotificationLite.LIZ(this.a.get(), objPoll);
            } else {
                return;
            }
        }
    }

    public static final class State<T> extends AtomicReference<InterfaceC2355561H2p<? super T>> {
        public static final long serialVersionUID = 8026705089538090368L;
        public boolean emitting;
        public final Object guard = new Object();
        public final ConcurrentLinkedQueue<Object> buffer = new ConcurrentLinkedQueue<>();

        public boolean casObserverRef(InterfaceC2355561H2p<? super T> interfaceC2355561H2p, InterfaceC2355561H2p<? super T> interfaceC2355561H2p2) {
            return compareAndSet(interfaceC2355561H2p, interfaceC2355561H2p2);
        }
    }
}
