package io.reactivex.internal.operators.observable;

import X.C1632780sTx;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes27.dex */
public final class ObservableTakeLastTimed<T> extends AbstractObservableWithUpstream<T, T> {
    public final long a;
    public final long b;
    public final TimeUnit c;
    public final Scheduler d;
    public final int e;
    public final boolean f;

    public static final class TakeLastTimedObserver<T> extends AtomicBoolean implements Observer<T>, Disposable {
        public static final long serialVersionUID = -5677354903406201275L;
        public volatile boolean cancelled;
        public final long count;
        public final boolean delayError;
        public final Observer<? super T> downstream;
        public Throwable error;
        public final C1632780sTx<Object> queue;
        public final Scheduler scheduler;
        public final long time;
        public final TimeUnit unit;
        public Disposable upstream;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.cancelled;
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            drain();
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.cancelled) {
                this.cancelled = true;
                this.upstream.dispose();
                if (compareAndSet(false, true)) {
                    this.queue.clear();
                }
            }
        }

        public void drain() {
            Throwable th;
            if (!compareAndSet(false, true)) {
                return;
            }
            Observer<? super T> observer = this.downstream;
            C1632780sTx<Object> c1632780sTx = this.queue;
            boolean z = this.delayError;
            while (!this.cancelled) {
                if (!z && (th = this.error) != null) {
                    c1632780sTx.clear();
                    observer.onError(th);
                    return;
                }
                Object objPoll = c1632780sTx.poll();
                if (objPoll == null) {
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        observer.onError(th2);
                        return;
                    } else {
                        observer.onComplete();
                        return;
                    }
                }
                Object objPoll2 = c1632780sTx.poll();
                if (((Long) objPoll).longValue() >= this.scheduler.now(this.unit) - this.time) {
                    observer.onNext(objPoll2);
                }
            }
            c1632780sTx.clear();
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            this.error = th;
            drain();
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                this.downstream.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) {
            boolean z;
            long j;
            long j2;
            C1632780sTx<Object> c1632780sTx = this.queue;
            long jNow = this.scheduler.now(this.unit);
            long j3 = this.time;
            long j4 = this.count;
            if (j4 == Long.MAX_VALUE) {
                z = true;
            } else {
                z = false;
            }
            c1632780sTx.LIZ(Long.valueOf(jNow), t2);
            while (!c1632780sTx.isEmpty()) {
                if (((Long) c1632780sTx.LIZIZ()).longValue() > jNow - j3) {
                    if (!z) {
                        long j5 = c1632780sTx.h.get();
                        while (true) {
                            j = c1632780sTx.a.get();
                            j2 = c1632780sTx.h.get();
                            if (j5 == j2) {
                                break;
                            } else {
                                j5 = j2;
                            }
                        }
                        if ((((int) (j - j2)) >> 1) <= j4) {
                            return;
                        }
                    } else {
                        return;
                    }
                }
                c1632780sTx.poll();
                c1632780sTx.poll();
            }
        }

        public TakeLastTimedObserver(Observer<? super T> observer, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
            this.downstream = observer;
            this.count = j;
            this.time = j2;
            this.unit = timeUnit;
            this.scheduler = scheduler;
            this.queue = new C1632780sTx<>(i);
            this.delayError = z;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        this.source.subscribe(new TakeLastTimedObserver(observer, this.a, this.b, this.c, this.d, this.e, this.f));
    }

    public ObservableTakeLastTimed(ObservableSource<T> observableSource, long j, long j2, TimeUnit timeUnit, Scheduler scheduler, int i, boolean z) {
        super(observableSource);
        this.a = j;
        this.b = j2;
        this.c = timeUnit;
        this.d = scheduler;
        this.e = i;
        this.f = z;
    }
}
