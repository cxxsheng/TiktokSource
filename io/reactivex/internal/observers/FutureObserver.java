package io.reactivex.internal.observers;

import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.BlockingHelper;
import io.reactivex.internal.util.ExceptionHelper;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class FutureObserver<T> extends CountDownLatch implements Observer<T>, Future<T>, Disposable {
    public T a;
    public Throwable b;
    public final AtomicReference<Disposable> c;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return isDone();
    }

    public FutureObserver() {
        super(1);
        this.c = new AtomicReference<>();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return DisposableHelper.isDisposed(this.c.get());
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        if (getCount() == 0) {
            return true;
        }
        return false;
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        if (getCount() != 0) {
            BlockingHelper.verifyNonBlocking();
            await();
        }
        if (!isCancelled()) {
            Throwable th = this.b;
            if (th == null) {
                return this.a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (this.a == null) {
            onError(new NoSuchElementException("The source is empty"));
            return;
        }
        while (true) {
            Disposable disposable = this.c.get();
            if (disposable != this && disposable != DisposableHelper.DISPOSED) {
                AtomicReference<Disposable> atomicReference = this.c;
                while (!atomicReference.compareAndSet(disposable, this)) {
                    if (atomicReference.get() != disposable) {
                        break;
                    }
                }
                countDown();
                return;
            }
            return;
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        DisposableHelper.setOnce(this.c, disposable);
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (this.a != null) {
            this.c.get().dispose();
            onError(new IndexOutOfBoundsException("More than one element received"));
        } else {
            this.a = t2;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0028, code lost:
    
        return false;
     */
    @Override // java.util.concurrent.Future
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean cancel(boolean r6) {
        /*
            r5 = this;
        L0:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.disposables.Disposable> r0 = r5.c
            java.lang.Object r4 = r0.get()
            io.reactivex.disposables.Disposable r4 = (io.reactivex.disposables.Disposable) r4
            r0 = 0
            if (r4 == r5) goto L28
            io.reactivex.internal.disposables.DisposableHelper r3 = io.reactivex.internal.disposables.DisposableHelper.DISPOSED
            if (r4 == r3) goto L28
            java.util.concurrent.atomic.AtomicReference<io.reactivex.disposables.Disposable> r2 = r5.c
        L11:
            boolean r1 = r2.compareAndSet(r4, r3)
            r0 = 1
            if (r1 == 0) goto L21
            if (r4 == 0) goto L1d
            r4.dispose()
        L1d:
            r5.countDown()
            return r0
        L21:
            java.lang.Object r0 = r2.get()
            if (r0 == r4) goto L11
            goto L0
        L28:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.observers.FutureObserver.cancel(boolean):boolean");
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0025, code lost:
    
        io.reactivex.plugins.RxJavaPlugins.LIZJ(r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x0028, code lost:
    
        return;
     */
    @Override // io.reactivex.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onError(java.lang.Throwable r4) {
        /*
            r3 = this;
            java.lang.Throwable r0 = r3.b
            if (r0 != 0) goto L29
            r3.b = r4
        L6:
            java.util.concurrent.atomic.AtomicReference<io.reactivex.disposables.Disposable> r0 = r3.c
            java.lang.Object r2 = r0.get()
            if (r2 == r3) goto L25
            io.reactivex.internal.disposables.DisposableHelper r0 = io.reactivex.internal.disposables.DisposableHelper.DISPOSED
            if (r2 == r0) goto L25
            java.util.concurrent.atomic.AtomicReference<io.reactivex.disposables.Disposable> r1 = r3.c
        L14:
            boolean r0 = r1.compareAndSet(r2, r3)
            if (r0 == 0) goto L1e
            r3.countDown()
            return
        L1e:
            java.lang.Object r0 = r1.get()
            if (r0 == r2) goto L14
            goto L6
        L25:
            io.reactivex.plugins.RxJavaPlugins.LIZJ(r4)
            return
        L29:
            io.reactivex.plugins.RxJavaPlugins.LIZJ(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.reactivex.internal.observers.FutureObserver.onError(java.lang.Throwable):void");
    }

    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) throws ExecutionException, TimeoutException {
        if (getCount() != 0) {
            BlockingHelper.verifyNonBlocking();
            if (!await(j, timeUnit)) {
                throw new TimeoutException(ExceptionHelper.timeoutMessage(j, timeUnit));
            }
        }
        if (!isCancelled()) {
            Throwable th = this.b;
            if (th == null) {
                return this.a;
            }
            throw new ExecutionException(th);
        }
        throw new CancellationException();
    }
}
