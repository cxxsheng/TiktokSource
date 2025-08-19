package com.ss.android.ugc.tools.infosticker.view.internal.base;

import X.C693630R2o;
import X.InterfaceC1359130lMa;
import Y.AConsumerS116S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.Tuple3;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class BaseInfoStickerStateViewModel<DATA> extends HumbleViewModel implements InterfaceC1359130lMa<DATA> {
    public final MutableLiveData<Map<DATA, Pair<CommonDataState, Integer>>> a;
    public final MutableLiveData<C693630R2o<List<DATA>>> b;
    public final MutableLiveData<C693630R2o<List<DATA>>> c;
    public CompositeDisposable d;

    public abstract Observable<Tuple3<DATA, CommonDataState, Integer>> Yk1(DATA data);

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1359130lMa
    public final MutableLiveData Iu() {
        return this.c;
    }

    @Override // X.InterfaceC1359130lMa
    public final MutableLiveData WZ0() {
        return this.b;
    }

    @Override // X.InterfaceC1359130lMa
    public final MutableLiveData p11() {
        return this.a;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        this.d = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInfoStickerStateViewModel(LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = new MutableLiveData<>();
        this.b = new MutableLiveData<>();
        this.c = new MutableLiveData<>();
    }

    @Override // X.InterfaceC1359130lMa
    public final void A50(DATA data) {
        Map<DATA, Pair<CommonDataState, Integer>> linkedHashMap;
        if (isDestroyed()) {
            return;
        }
        Map<DATA, Pair<CommonDataState, Integer>> value = this.a.getValue();
        if (value != null && value.containsKey(data)) {
            return;
        }
        Map<DATA, Pair<CommonDataState, Integer>> value2 = this.a.getValue();
        if (value2 == null || (linkedHashMap = MapsKt__MapsKt.toMutableMap(value2)) == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        linkedHashMap.put(data, TuplesKt.to(CommonDataState.UNKNOWN, 0));
        this.a.setValue(linkedHashMap);
        Disposable disposableSubscribe = Yk1(data).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29((BaseInfoStickerStateViewModel) this, 1205), 156), new AConsumerS116S0100000_29((Function1) new ALambdaS502S0200000_29(this, (BaseInfoStickerStateViewModel<int>) data, 185), 156));
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable == null) {
            compositeDisposable = new CompositeDisposable();
            this.d = compositeDisposable;
        }
        compositeDisposable.add(disposableSubscribe);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void Zk1(MutableLiveData mutableLiveData, Object obj) {
        List arrayList;
        List list;
        C693630R2o c693630R2o = (C693630R2o) mutableLiveData.getValue();
        if (c693630R2o == null || (list = (List) c693630R2o.consumeContent()) == null || (arrayList = CollectionsKt___CollectionsKt.toMutableList((Collection) list)) == null) {
            arrayList = new ArrayList();
        }
        arrayList.add(obj);
        mutableLiveData.setValue(new C693630R2o(arrayList));
    }
}
