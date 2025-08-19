package com.bytedance.jedi.arch.internal;

import X.C0DWL;
import X.C318150CSk;
import X.C318160CSl;
import X.InterfaceC323140Cer;
import Y.AConsumerS119S0100000_32;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.ProtocolViolationException;
import io.reactivex.internal.functions.Functions;
import io.reactivex.internal.observers.LambdaObserver;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class LifecycleAwareObserver extends AtomicReference implements Observer, Disposable, ByteXGenericLifecycleObserver {
    public final boolean alwaysDeliverLastValueWhenActivate;
    public final boolean force;
    public final AtomicBoolean isActive;
    public Object lastValue;
    public LifecycleOwner owner;
    public Observer<Object> sourceObserver;
    public Object undeliveredValue;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        onLifecycleEvent(lifecycleOwner);
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // io.reactivex.Observer
    public void onComplete() {
        requireSourceObserver().onComplete();
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        if (get() == C318150CSk.LIZ) {
            return true;
        }
        return false;
    }

    public final LifecycleOwner requireOwner() {
        LifecycleOwner lifecycleOwner = this.owner;
        if (lifecycleOwner != null) {
            return lifecycleOwner;
        }
        "cannot access owner after destroy".toString();
        throw new IllegalArgumentException("cannot access owner after destroy");
    }

    public final Observer<Object> requireSourceObserver() {
        Observer<Object> observer = this.sourceObserver;
        if (observer != null) {
            return observer;
        }
        "cannot access observer after destroy".toString();
        throw new IllegalArgumentException("cannot access observer after destroy");
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
        Disposable disposable;
        Object obj = get();
        C318160CSl c318160CSl = C318150CSk.LIZ;
        if (obj != c318160CSl && (disposable = (Disposable) getAndSet(c318160CSl)) != c318160CSl && disposable != null) {
            disposable.dispose();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        requireOwner().getLifecycle().removeObserver(this);
        if (!isDisposed()) {
            dispose();
        }
        this.owner = null;
        this.sourceObserver = null;
    }

    @Override // io.reactivex.Observer
    public void onError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (!isDisposed()) {
            lazySet(C318150CSk.LIZ);
            requireSourceObserver().onError(e);
        }
    }

    @Override // io.reactivex.Observer
    public void onNext(Object obj) {
        if (this.force || this.isActive.get()) {
            requireSourceObserver().onNext(obj);
        } else {
            this.undeliveredValue = obj;
        }
        this.lastValue = obj;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_ANY)
    public final void onLifecycleEvent(LifecycleOwner realOwner) {
        boolean zOO0;
        Object obj;
        Intrinsics.checkNotNullParameter(realOwner, "realOwner");
        if (realOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.STARTED)) {
            if (realOwner instanceof InterfaceC323140Cer) {
                zOO0 = ((InterfaceC323140Cer) realOwner).oO0();
            } else {
                zOO0 = true;
            }
            if (!this.isActive.getAndSet(true) && !isDisposed()) {
                if (zOO0 || !this.alwaysDeliverLastValueWhenActivate || (obj = this.lastValue) == null) {
                    obj = this.undeliveredValue;
                }
                this.undeliveredValue = null;
                if (obj != null) {
                    onNext(obj);
                    return;
                }
                return;
            }
            return;
        }
        this.isActive.set(false);
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        if (!compareAndSet(null, d)) {
            d.dispose();
            if (get() != C318150CSk.LIZ) {
                RxJavaPlugins.LIZJ(new ProtocolViolationException("Disposable already set!"));
                return;
            }
            return;
        }
        TransmitHandler transmitHandler = C0DWL.LIZ;
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            requireOwner().getLifecycle().addObserver(this);
            requireSourceObserver().onSubscribe(this);
        } else {
            C0DWL.LIZ.post(new Runnable() { // from class: X.0sVC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.requireOwner().getLifecycle().addObserver(this.a);
                    this.a.requireSourceObserver().onSubscribe(this.a);
                }
            });
        }
    }

    public static void lambda$semisugar$sourceObserver$lambda$0$0(Function1 onNext, Object obj) {
        Intrinsics.checkNotNullParameter(onNext, "$onNext");
        onNext.invoke(obj);
    }

    public LifecycleAwareObserver(LifecycleOwner owner, boolean z, boolean z2, Function1<Object, Unit> onNext) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(onNext, "onNext");
        this.alwaysDeliverLastValueWhenActivate = z;
        this.force = z2;
        this.owner = owner;
        this.sourceObserver = new LambdaObserver(new AConsumerS119S0100000_32((Function1) onNext, 433), Functions.LJFF, Functions.LIZJ, Functions.LIZLLL);
        this.isActive = new AtomicBoolean(false);
    }
}
