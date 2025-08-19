package com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel;

import X.C03UQ;
import X.C0GZL;
import X.C414460G6v;
import X.C693630R2o;
import X.C702950Rb0;
import X.C709000Rkl;
import X.InterfaceC1825220xUL;
import X.InterfaceC709010Rkm;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.mvp.model.LiveDataWrapper;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.presenter.ClickGenericEffectEvent;
import com.ss.android.ugc.aweme.sticker.generic.presenter.IGenericEffectDataManager;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectPanelActions;
import com.ss.android.ugc.tools.view.base.HumbleViewModel;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS135S1100000_9;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes31.dex */
public class GenericEffectListViewModel extends HumbleViewModel implements InterfaceC1825220xUL<GenericEffectPanelModel> {
    public final LifecycleOwner a;
    public final IGenericEffectDataManager b;
    public final GenericEffectPanelActions c;
    public final CompositeDisposable d;
    public final MutableLiveData<List<GenericEffectPanelModel>> e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData<GenericEffectPanelModel> g;
    public final MutableLiveData<Unit> h;
    public final MutableLiveData<CommonUiState> i;
    public final MutableLiveData<C693630R2o<GenericEffectPanelModel>> j;
    public final Lazy k;

    @Override // X.InterfaceC1825220xUL
    public final LiveData<C702950Rb0<GenericEffectPanelModel>> fK() {
        return null;
    }

    @Override // com.ss.android.ugc.tools.view.base.HumbleViewModel, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC1825220xUL
    public final MutableLiveData AC() {
        return this.h;
    }

    @Override // X.InterfaceC1825220xUL
    public final LiveData<CommonUiState> LJIILIIL() {
        return this.i;
    }

    @Override // X.InterfaceC1825220xUL
    public final MutableLiveData Y40() {
        return this.f;
    }

    @Override // X.InterfaceC1825220xUL
    public final MutableLiveData ax() {
        return this.j;
    }

    @Override // X.InterfaceC1825220xUL
    public final LiveData<List<GenericEffectPanelModel>> getListData() {
        return this.e;
    }

    @Override // X.InterfaceC1825220xUL
    public final MutableLiveData ji1() {
        return this.g;
    }

    public InterfaceC709010Rkm<GenericEffectPanelModel> al1() {
        return new C03UQ();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.d.clear();
    }

    @Override // X.InterfaceC1825220xUL
    public final int Zg(GenericEffectPanelModel genericEffectPanelModel) {
        return ((InterfaceC709010Rkm) this.k.getValue()).Zg(genericEffectPanelModel);
    }

    public void Zk1(List<? extends GenericEffectPanelModel> effectList) {
        Intrinsics.checkNotNullParameter(effectList, "effectList");
        ((InterfaceC709010Rkm) this.k.getValue()).LIZ(0, effectList);
        this.e.setValue(effectList);
    }

    public void loadData(String categoryKey) {
        Intrinsics.checkNotNullParameter(categoryKey, "categoryKey");
        if (StringsKt__StringsKt.isBlank(categoryKey)) {
            return;
        }
        this.b.LIZIZ().panelListInfoData(true, categoryKey).observe(this.a, new C0GZL(new ALambdaS135S1100000_9(this, categoryKey, 47)));
    }

    @Override // X.InterfaceC1825220xUL
    public void requestSelectSticker(C709000Rkl<GenericEffectPanelModel> request) {
        boolean z;
        Intrinsics.checkNotNullParameter(request, "request");
        GenericEffectPanelModel genericEffectPanelModel = request.LIZ;
        int i = request.LIZIZ;
        int i2 = request.LIZJ;
        boolean z2 = request.LIZLLL;
        boolean z3 = request.LJ;
        Function0<Unit> function0 = request.LJIIIIZZ;
        Function0<Unit> function02 = request.LJIIIZ;
        boolean zBooleanValue = this.c.isUseCurrentData().invoke(genericEffectPanelModel).booleanValue();
        if (z2) {
            z = zBooleanValue;
        } else {
            z = false;
        }
        this.b.stickerChanges().clickSticker(new ClickGenericEffectEvent(genericEffectPanelModel, i2, i, z, z3, 32));
        if (zBooleanValue && !z3) {
            if (z2) {
                if (function0 != null) {
                    function0.invoke();
                }
                this.c.LIZLLL.invoke(request);
                return;
            }
            return;
        }
        if (this.c.LJIIL.invoke(genericEffectPanelModel).booleanValue()) {
            return;
        }
        if (function02 != null) {
            function02.invoke();
        }
        this.c.LIZJ.invoke(request);
    }

    @Override // X.InterfaceC1825220xUL
    public final Pair Uz0(GenericEffectPanelModel data, boolean z) {
        Intrinsics.checkNotNullParameter(data, "data");
        return this.c.LJIIJJI.invoke(data, Boolean.valueOf(z));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Yk1(String key, LiveDataWrapper<List<GenericEffectPanelModel>> wrapper) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        LiveDataWrapper.STATUS status = wrapper.LIZIZ;
        if (status != null) {
            int i = C414460G6v.LIZ[status.ordinal()];
            if (i != 1) {
                String message = null;
                ArrayList arrayList = null;
                if (i != 2) {
                    if (i == 3) {
                        List<GenericEffectPanelModel> list = wrapper.LIZ;
                        if (this.c.LJIIIZ.invoke().booleanValue()) {
                            if (list != null) {
                                arrayList = new ArrayList();
                                for (Object obj : list) {
                                    if (!((Boolean) this.c.LJIIJ.invoke(obj)).booleanValue()) {
                                        arrayList.add(obj);
                                    }
                                }
                            }
                            list = arrayList;
                        }
                        boolean z = false;
                        if (list != null && !list.isEmpty()) {
                            this.i.setValue(CommonUiState.NONE);
                            Zk1(list);
                            return;
                        }
                        this.i.setValue(CommonUiState.EMPTY);
                        this.e.setValue(CollectionsKt__CollectionsKt.emptyList());
                        Function4<Boolean, String, Boolean, String, Unit> function4 = this.c.LJIILJJIL;
                        Boolean bool = Boolean.FALSE;
                        List<GenericEffectPanelModel> list2 = wrapper.LIZ;
                        if (list2 == null || list2.isEmpty()) {
                            z = true;
                        }
                        function4.invoke(bool, key, Boolean.valueOf(!z), "list empty or null");
                        return;
                    }
                    return;
                }
                Function4<Boolean, String, Boolean, String, Unit> function42 = this.c.LJIILJJIL;
                Boolean bool2 = Boolean.FALSE;
                Throwable th = wrapper.LIZLLL;
                if (th != null) {
                    message = th.getMessage();
                }
                function42.invoke(bool2, key, bool2, message);
                this.i.setValue(CommonUiState.ERROR);
                return;
            }
            this.i.setValue(CommonUiState.LOADING);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GenericEffectListViewModel(LifecycleOwner lifecycleOwner, IGenericEffectDataManager genericEffectDataManager, GenericEffectPanelActions uiAction) {
        super(lifecycleOwner);
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(genericEffectDataManager, "genericEffectDataManager");
        Intrinsics.checkNotNullParameter(uiAction, "uiAction");
        this.a = lifecycleOwner;
        this.b = genericEffectDataManager;
        this.c = uiAction;
        this.d = new CompositeDisposable();
        this.e = new MutableLiveData<>();
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(Boolean.TRUE);
        this.f = mutableLiveData;
        this.g = new MutableLiveData<>();
        this.h = new MutableLiveData<>();
        this.i = new MutableLiveData<>();
        this.j = new MutableLiveData<>();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS867S0100000_36(this, 857));
    }
}
