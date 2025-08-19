package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.C0R17;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C693740R2z;
import X.InterfaceC680210QfQ;
import X.InterfaceC684120Qlj;
import X.InterfaceC684460QmH;
import X.InterfaceC698430RLa;
import Y.AObjectS286S0100000_16;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanShootViewModel extends JediViewModel<ScanShootState> implements InterfaceC680210QfQ, InterfaceC684460QmH, LifecycleOwner {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final Lifecycle b;
    public final C680150QfK c;
    public final C680150QfK d;
    public final C680160QfL e;
    public Disposable f;
    public boolean g;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    public final C0R17 Yk1() {
        return (C0R17) this.c.getValue(this, h[0]);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ScanShootState(new C693740R2z(), null);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
            this.f = null;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanShootViewModel.class, "scanCoreApi", "getScanCoreApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanShootViewModel.class, "scanContext", "getScanContext()Lcom/ss/android/ugc/aweme/shortvideo/scan/IScanBaseContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(ScanShootViewModel.class, "bottomTabApiComponent", "getBottomTabApiComponent()Lcom/ss/android/ugc/aweme/shortvideo/scan/record/tab/ScanBottomTabApiComponent;", 0);
        Reflection.property1(propertyReference1Impl3);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        if (Yk1().Ft()) {
            Yk1().FE0().observe(this, new AObjectS286S0100000_16(this, 241));
            Yk1().JU0().observe(this, new AObjectS286S0100000_16(this, 242));
            Yk1().nQ0().observe(this, new AObjectS286S0100000_16(this, 243));
        }
    }

    @Override // X.InterfaceC684460QmH
    public final void ls(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 41));
    }

    public ScanShootViewModel(ObjectContainer diContainer, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = lifecycle;
        this.c = C680170QfM.LIZ(diContainer, C0R17.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC698430RLa.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC684120Qlj.class);
    }
}
