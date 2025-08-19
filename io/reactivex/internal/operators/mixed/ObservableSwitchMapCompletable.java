package io.reactivex.internal.operators.mixed;

import X.C1630610sQS;
import X.C19882812k3;
import X.InterfaceC1629260sOH;
import io.reactivex.Completable;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Function;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class ObservableSwitchMapCompletable<T> extends Completable {
    public final Observable<T> a;
    public final Function<? super T, ? extends CompletableSource> b;
    public final boolean c;

    public static final class SwitchMapCompletableObserver<T> implements Observer<T>, Disposable {
        public static final SwitchMapInnerObserver h = new SwitchMapInnerObserver(null);
        public final InterfaceC1629260sOH a;
        public final Function<? super T, ? extends CompletableSource> b;
        public final boolean c;
        public final AtomicThrowable d = new AtomicThrowable();
        public final AtomicReference<SwitchMapInnerObserver> e = new AtomicReference<>();
        public volatile boolean f;
        public Disposable g;

        public static final class SwitchMapInnerObserver extends AtomicReference<Disposable> implements InterfaceC1629260sOH {
            public static final long serialVersionUID = -8003404460084760287L;
            public final SwitchMapCompletableObserver<?> parent;

            public void dispose() {
                DisposableHelper.dispose(this);
            }

            @Override // X.InterfaceC1629260sOH
            public void onComplete() {
                SwitchMapCompletableObserver<?> switchMapCompletableObserver = this.parent;
                AtomicReference<SwitchMapInnerObserver> atomicReference = switchMapCompletableObserver.e;
                while (!atomicReference.compareAndSet(this, null)) {
                    if (atomicReference.get() != this) {
                        return;
                    }
                }
                if (switchMapCompletableObserver.f) {
                    Throwable thTerminate = switchMapCompletableObserver.d.terminate();
                    if (thTerminate == null) {
                        switchMapCompletableObserver.a.onComplete();
                    } else {
                        switchMapCompletableObserver.a.onError(thTerminate);
                    }
                }
            }

            @Override // X.InterfaceC1629260sOH
            public void onSubscribe(Disposable disposable) {
                DisposableHelper.setOnce(this, disposable);
            }

            public SwitchMapInnerObserver(SwitchMapCompletableObserver<?> switchMapCompletableObserver) {
                this.parent = switchMapCompletableObserver;
            }

            /* JADX WARN: Code restructure failed: missing block: B:19:0x0040, code lost:
            
                io.reactivex.plugins.RxJavaPlugins.LIZJ(r4);
             */
            /* JADX WARN: Code restructure failed: missing block: B:20:0x0043, code lost:
            
                return;
             */
            @Override // X.InterfaceC1629260sOH
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onError(java.lang.Throwable r4) {
                /*
                    r3 = this;
                    io.reactivex.internal.operators.mixed.ObservableSwitchMapCompletable$SwitchMapCompletableObserver<?> r2 = r3.parent
                    java.util.concurrent.atomic.AtomicReference<io.reactivex.internal.operators.mixed.ObservableSwitchMapCompletable$SwitchMapCompletableObserver$SwitchMapInnerObserver> r1 = r2.e
                L4:
                    r0 = 0
                    boolean r0 = r1.compareAndSet(r3, r0)
                    if (r0 == 0) goto L3a
                    io.reactivex.internal.util.AtomicThrowable r0 = r2.d
                    boolean r0 = r0.addThrowable(r4)
                    if (r0 == 0) goto L40
                    boolean r0 = r2.c
                    if (r0 == 0) goto L27
                    boolean r0 = r2.f
                    if (r0 == 0) goto L26
                    io.reactivex.internal.util.AtomicThrowable r0 = r2.d
                    java.lang.Throwable r1 = r0.terminate()
                    X.0sOH r0 = r2.a
                    r0.onError(r1)
                L26:
                    return
                L27:
                    r2.dispose()
                    io.reactivex.internal.util.AtomicThrowable r0 = r2.d
                    java.lang.Throwable r1 = r0.terminate()
                    java.lang.Throwable r0 = io.reactivex.internal.util.ExceptionHelper.LIZ
                    if (r1 == r0) goto L26
                    X.0sOH r0 = r2.a
                    r0.onError(r1)
                    return
                L3a:
                    java.lang.Object r0 = r1.get()
                    if (r0 == r3) goto L4
                L40:
                    io.reactivex.plugins.RxJavaPlugins.LIZJ(r4)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.operators.mixed.ObservableSwitchMapCompletable.SwitchMapCompletableObserver.SwitchMapInnerObserver.onError(java.lang.Throwable):void");
            }
        }

        @Override // io.reactivex.disposables.Disposable
        public final boolean isDisposed() {
            if (this.e.get() == h) {
                return true;
            }
            return false;
        }

        @Override // io.reactivex.disposables.Disposable
        public final void dispose() {
            this.g.dispose();
            AtomicReference<SwitchMapInnerObserver> atomicReference = this.e;
            SwitchMapInnerObserver switchMapInnerObserver = h;
            SwitchMapInnerObserver andSet = atomicReference.getAndSet(switchMapInnerObserver);
            if (andSet != null && andSet != switchMapInnerObserver) {
                andSet.dispose();
            }
        }

        @Override // io.reactivex.Observer
        public final void onComplete() {
            this.f = true;
            if (this.e.get() == null) {
                Throwable thTerminate = this.d.terminate();
                if (thTerminate == null) {
                    this.a.onComplete();
                } else {
                    this.a.onError(thTerminate);
                }
            }
        }

        @Override // io.reactivex.Observer
        public final void onSubscribe(Disposable disposable) {
            if (DisposableHelper.validate(this.g, disposable)) {
                this.g = disposable;
                this.a.onSubscribe(this);
            }
        }

        @Override // io.reactivex.Observer
        public final void onError(Throwable th) {
            if (this.d.addThrowable(th)) {
                if (this.c) {
                    onComplete();
                    return;
                }
                AtomicReference<SwitchMapInnerObserver> atomicReference = this.e;
                SwitchMapInnerObserver switchMapInnerObserver = h;
                SwitchMapInnerObserver andSet = atomicReference.getAndSet(switchMapInnerObserver);
                if (andSet != null && andSet != switchMapInnerObserver) {
                    andSet.dispose();
                }
                Throwable thTerminate = this.d.terminate();
                if (thTerminate == ExceptionHelper.LIZ) {
                    return;
                }
                this.a.onError(thTerminate);
                return;
            }
            RxJavaPlugins.LIZJ(th);
        }

        @Override // io.reactivex.Observer
        public final void onNext(T t2) throws Throwable {
            try {
                CompletableSource completableSourceApply = this.b.apply(t2);
                ObjectHelper.requireNonNull(completableSourceApply, "The mapper returned a null CompletableSource");
                CompletableSource completableSource = completableSourceApply;
                SwitchMapInnerObserver switchMapInnerObserver = new SwitchMapInnerObserver(this);
                while (true) {
                    SwitchMapInnerObserver switchMapInnerObserver2 = this.e.get();
                    if (switchMapInnerObserver2 != h) {
                        AtomicReference<SwitchMapInnerObserver> atomicReference = this.e;
                        while (!atomicReference.compareAndSet(switchMapInnerObserver2, switchMapInnerObserver)) {
                            if (atomicReference.get() != switchMapInnerObserver2) {
                                break;
                            }
                        }
                        if (switchMapInnerObserver2 != null) {
                            switchMapInnerObserver2.dispose();
                        }
                        completableSource.subscribe(switchMapInnerObserver);
                        return;
                    }
                    return;
                }
            } catch (Throwable th) {
                C19882812k3.LIZ(th);
                this.g.dispose();
                onError(th);
            }
        }

        public SwitchMapCompletableObserver(InterfaceC1629260sOH interfaceC1629260sOH, Function<? super T, ? extends CompletableSource> function, boolean z) {
            this.a = interfaceC1629260sOH;
            this.b = function;
            this.c = z;
        }
    }

    @Override // io.reactivex.Completable
    public final void subscribeActual(InterfaceC1629260sOH interfaceC1629260sOH) {
        if (!C1630610sQS.LIZ(this.a, this.b, interfaceC1629260sOH)) {
            this.a.subscribe(new SwitchMapCompletableObserver(interfaceC1629260sOH, this.b, this.c));
        }
    }

    public ObservableSwitchMapCompletable(Observable<T> observable, Function<? super T, ? extends CompletableSource> function, boolean z) {
        this.a = observable;
        this.b = function;
        this.c = z;
    }
}
