package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.C0R17;
import X.C2268221DjV;
import X.C680150QfK;
import X.C680170QfM;
import X.C693740R2z;
import X.InterfaceC680210QfQ;
import X.InterfaceC684440QmF;
import X.InterfaceC698430RLa;
import Y.AObjectS286S0100000_16;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.R;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS67S1000000_16;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes9.dex */
public final class ScanTitleViewModel extends JediViewModel<ScanTitleState> implements InterfaceC684440QmF, InterfaceC680210QfQ, LifecycleOwner {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final ObjectContainer a;
    public final Lifecycle b;
    public final C680150QfK c;
    public final C680150QfK d;
    public Disposable e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    public final C0R17 Yk1() {
        return (C0R17) this.c.getValue(this, f[0]);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ScanTitleState(new C693740R2z(), null, null, null, null);
    }

    @Override // com.bytedance.jedi.arch.JediViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
            this.e = null;
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ScanTitleViewModel.class, "scanCoreApi", "getScanCoreApi()Lcom/ss/android/ugc/aweme/shortvideo/scan/base/ScanCoreApiComponent;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ScanTitleViewModel.class, "scanContext", "getScanContext()Lcom/ss/android/ugc/aweme/shortvideo/scan/IScanBaseContext;", 0);
        Reflection.property1(propertyReference1Impl2);
        f = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final void onStart() {
        super.onStart();
        if (!Yk1().Ft()) {
            String string = C2268221DjV.LIZIZ().getString(R.string.__res_0x7f11779d);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            Zk1(string);
            setState(new ALambdaS67S1000000_16("", 19));
            return;
        }
        Yk1().FE0().observe(this, new AObjectS286S0100000_16(this, 244));
        Yk1().JU0().observe(this, new AObjectS286S0100000_16(this, 245));
        Yk1().M91().observe(this, new AObjectS286S0100000_16(this, 246));
    }

    @Override // X.InterfaceC684440QmF
    public final void Fa0(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 43));
    }

    public final void Zk1(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        setState(new ALambdaS67S1000000_16(text, 20));
    }

    @Override // X.InterfaceC684440QmF
    public final void u70(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 42));
    }

    public ScanTitleViewModel(ObjectContainer diContainer, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = lifecycle;
        this.c = C680170QfM.LIZ(diContainer, C0R17.class);
        this.d = C680170QfM.LIZ(diContainer, InterfaceC698430RLa.class);
    }
}
