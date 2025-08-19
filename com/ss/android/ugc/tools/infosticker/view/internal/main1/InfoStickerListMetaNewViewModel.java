package com.ss.android.ugc.tools.infosticker.view.internal.main1;

import X.AbstractC1354770lFY;
import X.InterfaceC1354200lEd;
import X.InterfaceC700280RSd;
import Y.AConsumerS116S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class InfoStickerListMetaNewViewModel extends HumbleViewModel implements InterfaceC700280RSd {
    public final InterfaceC1354200lEd a;
    public final CompositeDisposable b;
    public final MutableLiveData<List<AbstractC1354770lFY>> c;
    public final MutableLiveData d;
    public final MutableLiveData<CommonUiState> e;
    public final MutableLiveData f;

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC700280RSd
    public final LiveData<CommonUiState> LJIILIIL() {
        return this.f;
    }

    @Override // X.InterfaceC700280RSd
    public final MutableLiveData bH() {
        return this.d;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.b.clear();
    }

    @Override // X.InterfaceC700280RSd
    public final void HU() {
        if (isDestroyed()) {
            return;
        }
        CommonUiState value = this.e.getValue();
        if (value != null && value == CommonUiState.LOADING) {
            return;
        }
        this.e.setValue(CommonUiState.LOADING);
        Disposable disposableSubscribe = this.a.LIZLLL().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1206), 159), new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 1207), 159));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        this.b.add(disposableSubscribe);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoStickerListMetaNewViewModel(Scene lifecycleOwner, InterfaceC1354200lEd repository) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = repository;
        this.b = new CompositeDisposable();
        MutableLiveData<List<AbstractC1354770lFY>> mutableLiveData = new MutableLiveData<>();
        this.c = mutableLiveData;
        this.d = mutableLiveData;
        MutableLiveData<CommonUiState> mutableLiveData2 = new MutableLiveData<>();
        this.e = mutableLiveData2;
        this.f = mutableLiveData2;
    }
}
