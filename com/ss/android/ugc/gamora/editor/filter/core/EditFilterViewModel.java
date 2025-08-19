package com.ss.android.ugc.gamora.editor.filter.core;

import X.C0R7N;
import X.C0S24;
import X.C0S6L;
import X.C1476405jT;
import X.C513460Jy9;
import X.C680150QfK;
import X.C680170QfM;
import X.C693630R2o;
import X.C693740R2z;
import X.InterfaceC1368210lbE;
import X.InterfaceC1368840lcF;
import X.InterfaceC680210QfQ;
import X.InterfaceC713140RrR;
import X.InterfaceC716520Rwt;
import X.InterfaceC718980S2b;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.filter.FilterBean;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS37S0010000_29;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes24.dex */
public class EditFilterViewModel extends JediViewModel<EditFilterState> implements C0R7N, InterfaceC1368840lcF, InterfaceC680210QfQ, LifecycleOwner {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ KProperty<Object>[] f13829m;
    public final ObjectContainer a;
    public final InterfaceC1368210lbE b;
    public final InterfaceC1368840lcF c;
    public final Lifecycle d;
    public final C680150QfK e;
    public final Lazy f;
    public final Lazy g;
    public final MutableLiveData<Boolean> h;
    public final MutableLiveData i;
    public final CompositeDisposable j;
    public final Lazy k;
    public int l;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.d;
    }

    @Override // X.C0R7N
    public final void P31() {
        setState(AFLambdaS387S0000000_29.get$arr$(422));
    }

    public final InterfaceC716520Rwt Yk1() {
        return (InterfaceC716520Rwt) this.e.getValue(this, f13829m[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(EditFilterViewModel.class, "editPreviewApi", "getEditPreviewApi()Lcom/ss/android/ugc/aweme/shortvideo/preview/EditPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl);
        f13829m = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditFilterState(null, new C693630R2o(null), null, MapsKt__MapsKt.emptyMap(), new C693740R2z());
    }

    @Override // X.C0R7N
    public final void gj1() {
        if (this.l != -1) {
            this.b.LJIIIZ(-1, true);
        }
        setState(new ALambdaS37S0010000_29(true, 29));
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.j.clear();
        CoroutineScopeKt.cancel$default((CoroutineScope) this.k.getValue(), null, 1, null);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        this.b.LJIIL().LIZIZ().observe(this, new C513460Jy9(new ALambdaS900S0100000_16(this, 1190)));
        C1476405jT.LIZ.LIZ();
        this.b.LJIIIZ(this.l, false);
    }

    @Override // X.C0R7N
    public final void Vh0(boolean z) {
        this.h.setValue(Boolean.valueOf(z));
    }

    @Override // X.InterfaceC1368840lcF
    public final void hl(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.c.hl(name);
    }

    @Override // X.C0R7N
    public final void e9(boolean z) {
        Yk1().e9(z);
        setState(AFLambdaS387S0000000_29.get$arr$(421));
        this.c.Mt0(null, false, null);
    }

    @Override // X.InterfaceC1368840lcF
    public final void da1(float f, boolean z) {
        this.c.da1(f, z);
    }

    @Override // X.InterfaceC1368840lcF
    public final void oq(FilterBean filterBean, boolean z) {
        this.c.oq(filterBean, z);
    }

    @Override // X.InterfaceC1368840lcF
    public final void Mt0(FilterBean filterBean, boolean z, Context context) {
        this.c.Mt0(filterBean, z, context);
    }

    public EditFilterViewModel(ObjectContainer diContainer, InterfaceC1368210lbE filterRepository, InterfaceC1368840lcF editFilterCallback, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(filterRepository, "filterRepository");
        Intrinsics.checkNotNullParameter(editFilterCallback, "editFilterCallback");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = filterRepository;
        this.c = editFilterCallback;
        this.d = lifecycle;
        this.e = C680170QfM.LIZ(diContainer, InterfaceC716520Rwt.class);
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 902));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 903));
        MutableLiveData<Boolean> mutableLiveData = new MutableLiveData<>();
        this.h = mutableLiveData;
        this.i = mutableLiveData;
        this.j = new CompositeDisposable();
        this.k = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(1008));
        this.l = -1;
    }

    @Override // X.C0R7N
    public final void y81(FilterBean filterBean, boolean z, boolean z2, Context context) {
        if (filterBean != null) {
            Yk1().YB(new C0S24(false, filterBean, z2, this.b.LJIJI().LIZIZ(filterBean.getId()), 16));
            this.c.Mt0(filterBean, z, context);
            this.c.da1(C0S6L.LIZLLL(filterBean, (InterfaceC718980S2b) this.f.getValue(), (InterfaceC713140RrR) this.g.getValue()), true);
        } else {
            this.c.Mt0(null, z, context);
        }
        setState(new ALambdaS913S0100000_29(filterBean, 1155));
    }
}
