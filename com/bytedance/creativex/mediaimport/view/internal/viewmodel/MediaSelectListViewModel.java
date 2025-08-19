package com.bytedance.creativex.mediaimport.view.internal.viewmodel;

import X.AbstractC1633080sUR;
import X.C1164904aK;
import X.C567970M9g;
import X.InterfaceC546960LQl;
import X.InterfaceC567750M8k;
import X.InterfaceC567940M9d;
import X.InterfaceC567960M9f;
import X.InterfaceC568000M9j;
import Y.AConsumerS100S0100000_13;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creativex.mediaimport.repository.api.IFolderItem;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListViewModel;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.BiPredicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Triple;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS426S0000000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaSelectListViewModel extends BaseMediaSelectListViewModel<InterfaceC568000M9j> implements InterfaceC567960M9f<InterfaceC568000M9j> {
    public final LifecycleOwner d;
    public final InterfaceC546960LQl e;
    public final InterfaceC567940M9d<IFolderItem> f;
    public final AbstractC1633080sUR<List<InterfaceC568000M9j>> g;
    public Disposable h;
    public final AtomicBoolean i;
    public final HashMap<String, Integer> j;
    public final MutableLiveData<Class<? extends InterfaceC567750M8k>> k;

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListViewModel, com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.h;
        if (disposable != null) {
            disposable.dispose();
        }
        this.h = null;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListViewModel
    public final Observable<List<InterfaceC568000M9j>> Yk1() {
        if (this.i.compareAndSet(false, true)) {
            Observable<Triple<IFolderItem, Integer, Boolean>> observableXy0 = this.f.Xy0();
            final AFLambdaS426S0000000_13 aFLambdaS426S0000000_13 = AFLambdaS426S0000000_13.get$arr$(1);
            this.h = observableXy0.distinctUntilChanged(new BiPredicate(aFLambdaS426S0000000_13) { // from class: X.0M9e
                public final /* synthetic */ Function2 LIZ;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS426S0000000_13, "function");
                    this.LIZ = aFLambdaS426S0000000_13;
                }

                @Override // io.reactivex.functions.BiPredicate
                public final /* synthetic */ boolean test(Object obj, Object obj2) {
                    return ((Boolean) this.LIZ.invoke(obj, obj2)).booleanValue();
                }
            }).subscribe(new AConsumerS100S0100000_13(this, 17), C567970M9g.LIZ);
            this.f.pH0().observe(this.d, new C1164904aK(new ALambdaS897S0100000_13(this, 49)));
        }
        Observable<List<InterfaceC568000M9j>> observableSubscribeOn = this.g.hide().subscribeOn(Schedulers.io());
        Intrinsics.checkNotNullExpressionValue(observableSubscribeOn, "subscribeOn(...)");
        return observableSubscribeOn;
    }

    @Override // X.InterfaceC567960M9f
    public final int s(InterfaceC568000M9j interfaceC568000M9j) {
        InterfaceC568000M9j data = interfaceC568000M9j;
        Intrinsics.checkNotNullParameter(data, "data");
        Integer num = this.j.get(data.getPath());
        if (num == null) {
            num = -1;
        }
        return num.intValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaSelectListViewModel(LifecycleOwner lifecycleOwner, InterfaceC546960LQl categoryType, InterfaceC567940M9d<IFolderItem> folderViewModel) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        Intrinsics.checkNotNullParameter(folderViewModel, "folderViewModel");
        this.d = lifecycleOwner;
        this.e = categoryType;
        this.f = folderViewModel;
        AbstractC1633080sUR serialized = BehaviorSubject.create().toSerialized();
        Intrinsics.checkNotNullExpressionValue(serialized, "toSerialized(...)");
        this.g = serialized;
        this.i = new AtomicBoolean(false);
        this.j = new HashMap<>();
        this.k = new MutableLiveData<>();
    }
}
