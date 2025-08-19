package com.ss.android.ugc.aweme.filter.view.internal.filterbox;

import X.C1368820lcD;
import X.C1368830lcE;
import X.InterfaceC1368940lcP;
import X.InterfaceC1368990lcU;
import X.InterfaceC1369000lcV;
import Y.AConsumerS116S0100000_29;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.creativex.recorder.filter.panel.RecordFilterPanelScene;
import com.ss.android.ugc.aweme.filter.view.api.IFilterBoxView;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FilterBoxViewModel extends HumbleViewModel implements InterfaceC1368940lcP {
    public final InterfaceC1369000lcV a;
    public final MutableLiveData<Pair<IFilterBoxView.State, C1368820lcD>> b;
    public Disposable c;
    public InterfaceC1368990lcU d;

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1368940lcP
    public final void xh() {
        InterfaceC1368990lcU interfaceC1368990lcU = this.d;
        if (interfaceC1368990lcU != null) {
            interfaceC1368990lcU.xh();
        }
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = null;
    }

    @Override // X.InterfaceC1368940lcP
    public final void refreshData() {
        Disposable disposable = this.c;
        if (disposable != null) {
            disposable.dispose();
        }
        this.c = null;
        this.d = null;
        if (!isDestroyed()) {
            this.b.setValue(TuplesKt.to(IFilterBoxView.State.LOADING, null));
            this.c = this.a.edit().subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 351), 66), new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29(this, 352), 66));
        }
    }

    @Override // X.InterfaceC1368940lcP
    public final void Ng1(C1368830lcE filterBoxMeta) {
        Intrinsics.checkNotNullParameter(filterBoxMeta, "filterBoxMeta");
        InterfaceC1368990lcU interfaceC1368990lcU = this.d;
        if (interfaceC1368990lcU != null) {
            interfaceC1368990lcU.LIZ(filterBoxMeta);
        }
    }

    @Override // X.InterfaceC1368940lcP
    public final void eb1(C1368830lcE filterBoxMeta) {
        Intrinsics.checkNotNullParameter(filterBoxMeta, "filterBoxMeta");
        InterfaceC1368990lcU interfaceC1368990lcU = this.d;
        if (interfaceC1368990lcU != null) {
            interfaceC1368990lcU.LIZIZ(filterBoxMeta);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FilterBoxViewModel(RecordFilterPanelScene lifecycleOwner, InterfaceC1369000lcV repository) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(repository, "repository");
        this.a = repository;
        this.b = new MutableLiveData<>();
    }
}
