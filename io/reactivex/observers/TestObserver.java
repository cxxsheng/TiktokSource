package io.reactivex.observers;

import X.AbstractC1632280sT9;
import X.InterfaceC1629260sOH;
import X.InterfaceC1629370sOS;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.util.VolatileSizeArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes27.dex */
public final class TestObserver<T> extends AbstractC1632280sT9<T, TestObserver<T>> implements Observer<T>, InterfaceC1629370sOS<T>, SingleObserver<T>, InterfaceC1629260sOH {
    public final Observer<? super T> f;
    public final AtomicReference<Disposable> g;

    @Override // io.reactivex.disposables.Disposable
    public final void dispose() {
        DisposableHelper.dispose(this.g);
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes16.dex */
    public static final class EmptyObserver implements Observer<Object> {
        public static final /* synthetic */ EmptyObserver[] $VALUES;
        public static final EmptyObserver INSTANCE;

        @Override // io.reactivex.Observer
        public void onComplete() {
        }

        @Override // io.reactivex.Observer
        public void onError(Throwable th) {
        }

        @Override // io.reactivex.Observer
        public void onNext(Object obj) {
        }

        @Override // io.reactivex.Observer
        public void onSubscribe(Disposable disposable) {
        }

        static {
            EmptyObserver emptyObserver = new EmptyObserver();
            INSTANCE = emptyObserver;
            $VALUES = new EmptyObserver[]{emptyObserver};
        }

        public static EmptyObserver[] values() {
            return (EmptyObserver[]) $VALUES.clone();
        }

        public static EmptyObserver valueOf(String str) {
            return (EmptyObserver) Enum.valueOf(EmptyObserver.class, str);
        }
    }

    public TestObserver() {
        EmptyObserver emptyObserver = EmptyObserver.INSTANCE;
        this.g = new AtomicReference<>();
        this.f = emptyObserver;
    }

    @Override // io.reactivex.disposables.Disposable
    public final boolean isDisposed() {
        return DisposableHelper.isDisposed(this.g.get());
    }

    @Override // io.reactivex.Observer
    public final void onComplete() {
        if (!this.e) {
            this.e = true;
            if (this.g.get() == null) {
                this.c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.d = ThreadMethodProxy.currentThread();
            this.f.onComplete();
        } finally {
            this.a.countDown();
        }
    }

    @Override // X.InterfaceC1629370sOS
    public final void onSuccess(T t2) {
        onNext(t2);
        onComplete();
    }

    @Override // io.reactivex.Observer
    public final void onNext(T t2) {
        if (!this.e) {
            this.e = true;
            if (this.g.get() == null) {
                this.c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        this.d = ThreadMethodProxy.currentThread();
        this.b.add(t2);
        if (t2 == null) {
            this.c.add(new NullPointerException("onNext received a null value"));
        }
        this.f.onNext(t2);
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable th) {
        if (!this.e) {
            this.e = true;
            if (this.g.get() == null) {
                this.c.add(new IllegalStateException("onSubscribe not called in proper order"));
            }
        }
        try {
            this.d = ThreadMethodProxy.currentThread();
            if (th != null) {
                this.c.add(th);
            } else {
                this.c.add(new NullPointerException("onError received a null Throwable"));
            }
            this.f.onError(th);
        } finally {
            this.a.countDown();
        }
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable disposable) {
        this.d = ThreadMethodProxy.currentThread();
        if (disposable == null) {
            this.c.add(new NullPointerException("onSubscribe received a null Subscription"));
            return;
        }
        AtomicReference<Disposable> atomicReference = this.g;
        while (!atomicReference.compareAndSet(null, disposable)) {
            if (atomicReference.get() != null) {
                disposable.dispose();
                if (this.g.get() != DisposableHelper.DISPOSED) {
                    VolatileSizeArrayList volatileSizeArrayList = this.c;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onSubscribe received multiple subscriptions: ");
                    sb.append(disposable);
                    volatileSizeArrayList.add(new IllegalStateException(StringBuilderCache.release(sb)));
                    return;
                }
                return;
            }
        }
        this.f.onSubscribe(disposable);
    }
}
