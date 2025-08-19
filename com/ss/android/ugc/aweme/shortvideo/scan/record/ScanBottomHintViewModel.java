package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.C089600Ff;
import X.C0R17;
import X.C0R36;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693740R2z;
import X.C694510R5y;
import X.InterfaceC680210QfQ;
import X.InterfaceC684120Qlj;
import X.InterfaceC684570QmS;
import X.InterfaceC698430RLa;
import Y.AObjectS286S0100000_16;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanBottomHintViewModel extends JediViewModel<ScanBottomHintState> implements InterfaceC684570QmS, InterfaceC680210QfQ, LifecycleOwner {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final ObjectContainer a;
    public final Lifecycle b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;
    public Disposable g;
    public final C694510R5y<Integer> h;
    public final C694510R5y i;

    @Override // X.InterfaceC684570QmS
    public final C694510R5y getBottomMargin() {
        return this.i;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    public final C0R17 Yk1() {
        return (C0R17) this.c.getValue(this, j[0]);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ScanBottomHintState(new C693740R2z(), null, null, null);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.g;
        if (disposable != null) {
            disposable.dispose();
            this.g = null;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanBottomHintViewModel.class, "scanCoreApi", "getScanCoreApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanBottomHintViewModel.class, "scanContext", "getScanContext()Lcom/ss/android/ugc/aweme/shortvideo/scan/IScanBaseContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanBottomHintViewModel.class, "tabApi", "getTabApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/tab/ScanBottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(ScanBottomHintViewModel.class, "tabApiComponent", "getTabApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/tab/ScanBottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl4);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        if (!Yk1().Ft()) {
            setHint(C089600Ff.LIZ);
            return;
        }
        Yk1().FE0().observe(this, new AObjectS286S0100000_16(this, 235));
        Yk1().JU0().observe(this, new AObjectS286S0100000_16(this, 236));
        Yk1().M91().observe(this, new AObjectS286S0100000_16(this, 237));
    }

    @Override // X.InterfaceC684570QmS
    public final void setHint(String hint) {
        Intrinsics.checkNotNullParameter(hint, "hint");
        setState(new ALambdaS67S1000000_16(hint, 18));
    }

    @Override // X.InterfaceC684570QmS
    public final void showScene(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 38));
    }

    @Override // X.InterfaceC684570QmS
    public final void st(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 37));
    }

    @Override // X.InterfaceC684570QmS
    public final void yS(C0R36 hintToast) {
        Intrinsics.checkNotNullParameter(hintToast, "hintToast");
        setState(new ALambdaS900S0100000_16(hintToast, 562));
    }

    public ScanBottomHintViewModel(ObjectContainer diContainer, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = lifecycle;
        this.c = C680170QfM.LIZ(diContainer, C0R17.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC698430RLa.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC684120Qlj.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC684120Qlj.class);
        C694510R5y<Integer> c694510R5y = new C694510R5y<>();
        this.h = c694510R5y;
        this.i = c694510R5y;
    }
}
