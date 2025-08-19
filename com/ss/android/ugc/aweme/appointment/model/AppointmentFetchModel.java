package com.ss.android.ugc.aweme.appointment.model;

import X.AbstractC940920aU3;
import X.C288390BBy;
import X.C940490aTM;
import X.C940890aU0;
import X.C940980aU9;
import X.InterfaceC940930aU4;
import Y.AConsumerS109S0100000_22;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.appointment.AppointmentSheet;
import com.ss.android.ugc.aweme.appointment.api.LiveAppointmentApi;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class AppointmentFetchModel implements ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public final InterfaceC940930aU4 b;
    public final List<FeedItem> c;
    public final Lazy d;
    public FeedExtra e;
    public final MutableLiveData<AbstractC940920aU3> f;
    public final Lazy g;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        ((CompositeDisposable) this.g.getValue()).dispose();
    }

    public final void LIZ() {
        Observable<C288390BBy<FeedItem, FeedExtra>> observableSubscribeOn;
        Observable<C288390BBy<FeedItem, FeedExtra>> observableObserveOn;
        Disposable disposableSubscribe;
        AbstractC940920aU3 value = this.f.getValue();
        C940980aU9 c940980aU9 = C940980aU9.LIZ;
        if (Intrinsics.areEqual(value, c940980aU9)) {
            return;
        }
        this.f.postValue(c940980aU9);
        LiveAppointmentApi.LIZ.getClass();
        Observable<C288390BBy<FeedItem, FeedExtra>> appointment = C940490aTM.LIZ().getAppointment(((Number) this.d.getValue()).longValue(), 0L, 0, "aweme_video_feed_label");
        if (appointment != null && (observableSubscribeOn = appointment.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null && (disposableSubscribe = observableObserveOn.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 335), 128), new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 336), 128))) != null) {
            ((CompositeDisposable) this.g.getValue()).add(disposableSubscribe);
        }
    }

    public final void LIZIZ(List list, boolean z) {
        if (list.isEmpty()) {
            return;
        }
        if (z && this != null) {
            ((ArrayList) this.c).clear();
        }
        ((ArrayList) this.c).addAll(list);
    }

    public AppointmentFetchModel(AppointmentSheet owner, C940890aU0 listener) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a = owner;
        this.b = listener;
        this.c = new ArrayList();
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(709));
        this.f = new MutableLiveData<>();
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(708));
        owner.getLifecycle().addObserver(this);
    }
}
