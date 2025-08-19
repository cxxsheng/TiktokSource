package io.reactivex.internal.operators.observable;

import X.AbstractC1633840sVf;
import X.C1632780sTx;
import X.InterfaceC1630060sPZ;
import X.InterfaceC1630070sPa;
import X.InterfaceC1632100sSr;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.ObservableSource;
import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.observers.BasicIntQueueDisposable;
import io.reactivex.internal.schedulers.TrampolineScheduler;
import io.reactivex.plugins.RxJavaPlugins;

/* loaded from: classes27.dex */
public final class ObservableObserveOn<T> extends AbstractObservableWithUpstream<T, T> {
    public final Scheduler a;
    public final boolean b;
    public final int c;

    public static final class ObserveOnObserver<T> extends BasicIntQueueDisposable<T> implements Observer<T>, Runnable {
        public static final long serialVersionUID = 6576896619930983584L;
        public CallbackRunnable _d_p;
        public final int bufferSize;
        public final boolean delayError;
        public volatile boolean disposed;
        public volatile boolean done;
        public final Observer<? super T> downstream;
        public Throwable error;
        public boolean outputFused;
        public InterfaceC1630070sPa<T> queue;
        public int sourceMode;
        public Disposable upstream;
        public final AbstractC1633840sVf worker;

        @Override // io.reactivex.disposables.Disposable
        public boolean isDisposed() {
            return this.disposed;
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, X.InterfaceC1630070sPa
        public void clear() {
            this.queue.clear();
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, X.InterfaceC1630070sPa
        public boolean isEmpty() {
            return this.queue.isEmpty();
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, X.InterfaceC1630070sPa
        public T poll() {
            return this.queue.poll();
        }

        @Override // io.reactivex.Observer
        public void onComplete() {
            if (this.done) {
                return;
            }
            this.done = true;
            schedule();
        }

        @Override // java.lang.Runnable
        public void run() throws Throwable {
            if (this.outputFused) {
                drainFused();
            } else {
                drainNormal();
            }
        }

        public void schedule() {
            if (getAndIncrement() == 0) {
                this.worker.LIZIZ(this);
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public void dispose() {
            if (!this.disposed) {
                this.disposed = true;
                this.upstream.dispose();
                this.worker.dispose();
                if (getAndIncrement() == 0) {
                    this.queue.clear();
                }
            }
        }

        public void drainFused() {
            int iAddAndGet = 1;
            while (!this.disposed) {
                boolean z = this.done;
                Throwable th = this.error;
                if (!this.delayError && z && th != null) {
                    this.disposed = true;
                    this.downstream.onError(this.error);
                    this.worker.dispose();
                    return;
                }
                this.downstream.onNext(null);
                if (z) {
                    this.disposed = true;
                    Throwable th2 = this.error;
                    if (th2 != null) {
                        this.downstream.onError(th2);
                    } else {
                        this.downstream.onComplete();
                    }
                    this.worker.dispose();
                    return;
                }
                iAddAndGet = addAndGet(-iAddAndGet);
                if (iAddAndGet == 0) {
                    return;
                }
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        
            r3 = addAndGet(-r3);
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x002c, code lost:
        
            if (r3 != 0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x002e, code lost:
        
            return;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void drainNormal() throws java.lang.Throwable {
            /*
                r7 = this;
                X.0sPa<T> r6 = r7.queue
                io.reactivex.Observer<? super T> r5 = r7.downstream
                r4 = 1
                r3 = 1
            L6:
                boolean r1 = r7.done
                boolean r0 = r6.isEmpty()
                boolean r0 = r7.checkTerminated(r1, r0, r5)
                if (r0 == 0) goto L13
                return
            L13:
                boolean r0 = r7.done
                java.lang.Object r2 = r6.poll()     // Catch: java.lang.Throwable -> L33
                if (r2 != 0) goto L1d
                r1 = 1
                goto L1e
            L1d:
                r1 = 0
            L1e:
                boolean r0 = r7.checkTerminated(r0, r1, r5)
                if (r0 == 0) goto L25
                return
            L25:
                if (r1 == 0) goto L2f
                int r0 = -r3
                int r3 = r7.addAndGet(r0)
                if (r3 != 0) goto L6
                return
            L2f:
                r5.onNext(r2)
                goto L13
            L33:
                r1 = move-exception
                X.C19882812k3.LIZ(r1)
                r7.disposed = r4
                io.reactivex.disposables.Disposable r0 = r7.upstream
                r0.dispose()
                r6.clear()
                r5.onError(r1)
                X.0sVf r0 = r7.worker
                r0.dispose()
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.observable.ObservableObserveOn.ObserveOnObserver.drainNormal():void");
        }

        @Override // io.reactivex.internal.observers.BasicIntQueueDisposable, X.InterfaceC1632100sSr
        public int requestFusion(int i) {
            if ((i & 2) != 0) {
                this.outputFused = true;
                return 2;
            }
            return 0;
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
            if (this.done) {
                RxJavaPlugins.LIZJ(th);
                return;
            }
            this.error = th;
            this.done = true;
            schedule();
        }

        @Override // io.reactivex.Observer
        public void onNext(T t2) {
            if (this.done) {
                return;
            }
            if (this.sourceMode != 2) {
                this.queue.offer(t2);
            }
            schedule();
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.upstream, disposable)) {
                this.upstream = disposable;
                if (disposable instanceof InterfaceC1630060sPZ) {
                    InterfaceC1632100sSr interfaceC1632100sSr = (InterfaceC1632100sSr) disposable;
                    int iRequestFusion = interfaceC1632100sSr.requestFusion(7);
                    if (iRequestFusion == 1) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC1632100sSr;
                        this.done = true;
                        this.downstream.onSubscribe(this);
                        schedule();
                        return;
                    }
                    if (iRequestFusion == 2) {
                        this.sourceMode = iRequestFusion;
                        this.queue = interfaceC1632100sSr;
                        this.downstream.onSubscribe(this);
                        return;
                    }
                }
                this.queue = new C1632780sTx(this.bufferSize);
                this.downstream.onSubscribe(this);
            }
        }

        public boolean checkTerminated(boolean z, boolean z2, Observer<? super T> observer) {
            if (this.disposed) {
                this.queue.clear();
                return true;
            }
            if (z) {
                Throwable th = this.error;
                if (this.delayError) {
                    if (z2) {
                        this.disposed = true;
                        if (th != null) {
                            observer.onError(th);
                        } else {
                            observer.onComplete();
                        }
                        this.worker.dispose();
                        return true;
                    }
                    return false;
                }
                if (th != null) {
                    this.disposed = true;
                    this.queue.clear();
                    observer.onError(th);
                    this.worker.dispose();
                    return true;
                }
                if (z2) {
                    this.disposed = true;
                    observer.onComplete();
                    this.worker.dispose();
                    return true;
                }
                return false;
            }
            return false;
        }

        public ObserveOnObserver(Observer<? super T> observer, AbstractC1633840sVf abstractC1633840sVf, boolean z, int i) {
            this.downstream = observer;
            this.worker = abstractC1633840sVf;
            this.delayError = z;
            this.bufferSize = i;
        }
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        Scheduler scheduler = this.a;
        if (scheduler instanceof TrampolineScheduler) {
            this.source.subscribe(observer);
        } else {
            this.source.subscribe(new ObserveOnObserver(observer, scheduler.createWorker(), this.b, this.c));
        }
    }

    public ObservableObserveOn(ObservableSource<T> observableSource, Scheduler scheduler, boolean z, int i) {
        super(observableSource);
        this.a = scheduler;
        this.b = z;
        this.c = i;
    }
}
