package com.bytedance.creativex.mediaimport.view.internal.base;

import X.InterfaceC568090M9s;
import Y.AConsumerS100S0100000_13;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class BaseMediaSelectListViewModel<DATA> extends HumbleViewModel implements InterfaceC568090M9s<DATA> {
    public final MutableLiveData<List<DATA>> a;
    public final MutableLiveData<CommonUiState> b;
    public final CompositeDisposable c;

    public abstract Observable<List<DATA>> Yk1();

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC568090M9s
    public final LiveData<CommonUiState> LJIILIIL() {
        return this.b;
    }

    @Override // X.InterfaceC568090M9s
    public final LiveData<List<DATA>> getListData() {
        return this.a;
    }

    @Override // androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        this.c.clear();
    }

    @Override // X.InterfaceC568090M9s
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
        Disposable disposableSubscribe = Yk1().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 40), 11), new AConsumerS100S0100000_13((Function1) new ALambdaS897S0100000_13(this, 41), 11));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.c.add(disposableSubscribe);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMediaSelectListViewModel(LifecycleOwner lifecycleOwner) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = new MutableLiveData<>();
        this.b = new MutableLiveData<>();
        this.c = new CompositeDisposable();
    }
}
