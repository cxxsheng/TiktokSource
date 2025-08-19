package com.ss.android.ugc.tools.infosticker.view.internal.base;

import X.AbstractC1354770lFY;
import X.InterfaceC1354430lF0;
import Y.AConsumerS116S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class BaseInfoStickerListViewModel<DATA> extends HumbleViewModel implements InterfaceC1354430lF0<DATA> {
    public final MutableLiveData<List<DATA>> a;
    public final MutableLiveData<CommonUiState> b;
    public final MutableLiveData<CommonUiState> c;
    public CompositeDisposable d;

    public abstract Single<List<DATA>> Yk1();

    public abstract Single<List<DATA>> Zk1();

    @Override // X.InterfaceC1354430lF0
    public LiveData<Object> getExtraData() {
        return null;
    }

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1354430lF0
    public final LiveData<CommonUiState> LJIILIIL() {
        return this.b;
    }

    @Override // X.InterfaceC1354430lF0
    public LiveData<CommonUiState> c31() {
        return this.c;
    }

    @Override // X.InterfaceC1354430lF0
    public final LiveData<List<DATA>> getListData() {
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

    @Override // X.InterfaceC1354430lF0
    public final void LJLIL() {
        if (isDestroyed()) {
            return;
        }
        CommonUiState value = this.b.getValue();
        if (value != null && (value == CommonUiState.EMPTY || value == CommonUiState.LOADING)) {
            return;
        }
        List<DATA> value2 = this.a.getValue();
        if (value2 != null && (true ^ value2.isEmpty())) {
            return;
        }
        this.b.setValue(CommonUiState.LOADING);
        Disposable disposableSubscribe = Yk1().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29((BaseInfoStickerListViewModel) this, 1201), 156), new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29((BaseInfoStickerListViewModel) this, 1202), 156));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable == null) {
            compositeDisposable = new CompositeDisposable();
            this.d = compositeDisposable;
        }
        compositeDisposable.add(disposableSubscribe);
    }

    @Override // X.InterfaceC1354430lF0
    public final void Z81() {
        if (isDestroyed()) {
            return;
        }
        CommonUiState value = this.b.getValue();
        if (value != null && value != CommonUiState.NONE) {
            return;
        }
        List<DATA> value2 = this.a.getValue();
        if (value2 != null && value2.isEmpty()) {
            return;
        }
        CommonUiState value3 = this.c.getValue();
        if (value3 != null && (value3 == CommonUiState.EMPTY || value3 == CommonUiState.LOADING)) {
            return;
        }
        this.c.setValue(CommonUiState.LOADING);
        Disposable disposableSubscribe = Zk1().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29((BaseInfoStickerListViewModel) this, 1203), 156), new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29((BaseInfoStickerListViewModel) this, 1204), 156));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        CompositeDisposable compositeDisposable = this.d;
        if (compositeDisposable == null) {
            compositeDisposable = new CompositeDisposable();
            this.d = compositeDisposable;
        }
        compositeDisposable.add(disposableSubscribe);
    }

    public void Ww0(AbstractC1354770lFY meta) {
        Intrinsics.checkNotNullParameter(meta, "meta");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseInfoStickerListViewModel(LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        MutableLiveData<List<DATA>> mutableLiveData = new MutableLiveData<>();
        this.a = mutableLiveData;
        this.b = new MutableLiveData<>();
        MutableLiveData<CommonUiState> mutableLiveData2 = new MutableLiveData<>();
        this.c = mutableLiveData2;
        mutableLiveData.setValue(CollectionsKt__CollectionsKt.emptyList());
        mutableLiveData2.setValue(CommonUiState.NONE);
    }
}
