package com.bytedance.revenue.platform.api.core.rx;

import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class BehaviorObservableImpl<T> extends BehaviorObservable<T> {
    public final BehaviorSubject<T> a;

    @Override // com.bytedance.revenue.platform.api.core.rx.BehaviorObservable
    public final T getValue() {
        return this.a.getValue();
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.subscribe(observer);
    }

    public BehaviorObservableImpl(Observable<T> upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        BehaviorSubject<T> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create()");
        this.a = behaviorSubjectCreate;
        upstream.subscribe(behaviorSubjectCreate);
    }
}
