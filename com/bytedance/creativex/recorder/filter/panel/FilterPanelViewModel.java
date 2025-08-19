package com.bytedance.creativex.recorder.filter.panel;

import X.C033F;
import X.C0R1H;
import X.C0R23;
import X.C0R28;
import X.C0SYF;
import X.C23624097j;
import X.C693740R2z;
import X.C704130Rcu;
import X.InterfaceC1368210lbE;
import X.InterfaceC419010GOi;
import X.InterfaceC687780Qrd;
import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.creativex.recorder.filter.api.PanelShownState;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.filter.FilterBean;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.ALambdaS98S0110000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes24.dex */
public final class FilterPanelViewModel extends JediViewModel<FilterPanelState> implements InterfaceC687780Qrd, LifecycleOwner {
    public final ObjectContainer a;
    public final Function0<InterfaceC1368210lbE> b;
    public final Function0<Boolean> c;
    public final Function1<Activity, Boolean> d;
    public final Lifecycle e;
    public final Lazy f;
    public C0R23 g;
    public final TransmitHandler h;
    public final CompositeDisposable i;
    public final Lazy j;
    public int k;
    public final MutableLiveData<PanelShownState> l;

    /* renamed from: m, reason: collision with root package name */
    public final PublishSubject<C0R28> f7486m;
    public final Observable<C0R28> n;

    @Override // X.InterfaceC687780Qrd
    public final Observable<C0R28> dJ() {
        return this.n;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.e;
    }

    @Override // X.InterfaceC687780Qrd
    public final LiveData<PanelShownState> w() {
        return C23624097j.LIZ(this.l);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new FilterPanelState(new C693740R2z(), null, Intrinsics.areEqual(this.c.invoke(), Boolean.TRUE), MapsKt__MapsKt.emptyMap(), null, C033F.LIZ);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        if (!this.i.isDisposed()) {
            this.i.dispose();
        }
        CoroutineScopeKt.cancel$default((CoroutineScope) this.j.getValue(), null, 1, null);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(C0R23.class, new ALambdaS913S0100000_29(this, 42));
    }

    public final C0R23 Yk1() {
        C0R23 c0r23 = this.g;
        if (c0r23 != null) {
            return c0r23;
        }
        Object objLJII = this.a.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        C0R23 c0r232 = (C0R23) ((InterfaceC419010GOi) objLJII).B41(C0R23.class);
        if (c0r232 == null) {
            return null;
        }
        this.g = c0r232;
        return c0r232;
    }

    @Override // X.InterfaceC687780Qrd
    public final void LLIILII(boolean z) {
        setStateImmediate(new ALambdaS98S0110000_29(z, this, 0));
        ((C0R1H) this.f.getValue()).gR(new C704130Rcu(!z, false, false));
    }

    public static void Zk1(FilterPanelViewModel filterPanelViewModel, FilterBean filterBean, boolean z) {
        filterPanelViewModel.getClass();
        String str = "";
        InterfaceC1368210lbE interfaceC1368210lbEInvoke = filterPanelViewModel.b.invoke();
        if (interfaceC1368210lbEInvoke != null && C0SYF.LJIIJJI(filterBean, interfaceC1368210lbEInvoke)) {
            if (filterBean != null) {
                C0R23 c0r23Yk1 = filterPanelViewModel.Yk1();
                if (c0r23Yk1 != null) {
                    if (z) {
                        str = "filter_box";
                    }
                    c0r23Yk1.hY0(filterBean, str, true, true, false);
                }
                C0R23 c0r23Yk12 = filterPanelViewModel.Yk1();
                if (c0r23Yk12 != null) {
                    c0r23Yk12.zV("build_in", false);
                }
                filterPanelViewModel.setState(AFLambdaS387S0000000_29.get$arr$(13));
            }
            filterPanelViewModel.setStateImmediate(new ALambdaS913S0100000_29(filterBean, 46));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FilterPanelViewModel(ObjectContainer diContainer, Function0<? extends InterfaceC1368210lbE> repository, Function0<Boolean> disableFilterByDefault, Function1<? super Activity, Boolean> function1, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(disableFilterByDefault, "disableFilterByDefault");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = repository;
        this.c = disableFilterByDefault;
        this.d = function1;
        this.e = lifecycle;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 65));
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FilterPanelViewModel_<init>_uiHandler");
        this.h = transmitHandler;
        this.i = new CompositeDisposable();
        this.j = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(102));
        this.k = -1;
        this.l = new MutableLiveData<>();
        PublishSubject<C0R28> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.f7486m = publishSubjectCreate;
        Observable<C0R28> observableHide = publishSubjectCreate.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        this.n = observableHide;
    }
}
