package io.reactivex.internal.util;

import X.InterfaceC1629260sOH;
import X.InterfaceC1629370sOS;
import X.InterfaceC1630820sQn;
import X.InterfaceC1631510sRu;
import io.reactivex.Observer;
import io.reactivex.SingleObserver;
import io.reactivex.disposables.Disposable;
import io.reactivex.plugins.RxJavaPlugins;
import org.reactivestreams.Subscription;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class EmptyComponent implements InterfaceC1630820sQn<Object>, Observer<Object>, InterfaceC1629370sOS<Object>, SingleObserver<Object>, InterfaceC1629260sOH, Subscription, Disposable {
    public static final /* synthetic */ EmptyComponent[] $VALUES;
    public static final EmptyComponent INSTANCE;

    @Override // org.reactivestreams.Subscription
    public void cancel() {
    }

    @Override // io.reactivex.disposables.Disposable
    public void dispose() {
    }

    @Override // io.reactivex.disposables.Disposable
    public boolean isDisposed() {
        return true;
    }

    @Override // X.InterfaceC1631510sRu
    public void onComplete() {
    }

    @Override // X.InterfaceC1631510sRu
    public void onNext(Object obj) {
    }

    @Override // X.InterfaceC1629370sOS
    public void onSuccess(Object obj) {
    }

    @Override // org.reactivestreams.Subscription
    public void request(long j) {
    }

    public static <T> Observer<T> asObserver() {
        return INSTANCE;
    }

    public static <T> InterfaceC1631510sRu<T> asSubscriber() {
        return INSTANCE;
    }

    static {
        EmptyComponent emptyComponent = new EmptyComponent();
        INSTANCE = emptyComponent;
        $VALUES = new EmptyComponent[]{emptyComponent};
    }

    public static EmptyComponent[] values() {
        return (EmptyComponent[]) $VALUES.clone();
    }

    @Override // X.InterfaceC1631510sRu
    public void onError(Throwable th) {
        RxJavaPlugins.LIZJ(th);
    }

    @Override // X.InterfaceC1630820sQn, X.InterfaceC1631510sRu
    public void onSubscribe(Subscription subscription) {
        subscription.cancel();
    }

    @Override // io.reactivex.Observer
    public void onSubscribe(Disposable disposable) {
        disposable.dispose();
    }

    public static EmptyComponent valueOf(String str) {
        return (EmptyComponent) Enum.valueOf(EmptyComponent.class, str);
    }
}
