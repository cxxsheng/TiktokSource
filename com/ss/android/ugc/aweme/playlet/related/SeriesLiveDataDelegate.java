package com.ss.android.ugc.aweme.playlet.related;

import X.C510690Jtg;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.Observer;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public abstract class SeriesLiveDataDelegate<K, T> extends LiveData<K> {
    public final MediatorLiveData<K> a;
    public LiveData<T> b;

    public abstract K LIZIZ(T t2);

    @Override // androidx.lifecycle.LiveData
    public final K getValue() {
        return this.a.getValue();
    }

    @Override // androidx.lifecycle.LiveData
    public final boolean hasActiveObservers() {
        return this.a.hasActiveObservers();
    }

    @Override // androidx.lifecycle.LiveData
    public final boolean hasObservers() {
        return this.a.hasObservers();
    }

    public SeriesLiveDataDelegate() {
        MediatorLiveData<K> mediatorLiveData = new MediatorLiveData<>();
        mediatorLiveData.observeForever(new C510690Jtg(AFLambdaS405S0000000_46.get$arr$(259)));
        this.a = mediatorLiveData;
    }

    @Override // androidx.lifecycle.LiveData
    public final void observeForever(Observer<? super K> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.observeForever(observer);
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObserver(Observer<? super K> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.removeObserver(observer);
    }

    @Override // androidx.lifecycle.LiveData
    public final void removeObservers(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a.removeObservers(owner);
    }

    public final void LIZ(LiveData<T> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        LiveData<T> liveData = this.b;
        if (liveData != null) {
            this.a.removeSource(liveData);
        }
        this.a.addSource(source, new C510690Jtg(new ALambdaS930S0100000_46(this, 728)));
        this.b = source;
    }

    @Override // androidx.lifecycle.LiveData
    public final void observe(LifecycleOwner owner, Observer<? super K> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.observe(owner, observer);
    }
}
