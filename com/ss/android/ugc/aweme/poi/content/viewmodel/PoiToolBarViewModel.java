package com.ss.android.ugc.aweme.poi.content.viewmodel;

import X.C0R30;
import X.InterfaceC680210QfQ;
import X.InterfaceC693650R2q;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PoiToolBarViewModel extends JediViewModel<PoiToolBarState> implements InterfaceC693650R2q, InterfaceC680210QfQ, LifecycleOwner {
    public final ObjectContainer a;
    public final Lifecycle b;
    public final MutableLiveData<Boolean> c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.b;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new PoiToolBarState(new C0R30());
    }

    @Override // X.InterfaceC693650R2q
    public final void Ut(boolean z) {
        this.c.setValue(Boolean.valueOf(z));
    }

    public final void Yk1(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 18));
    }

    public PoiToolBarViewModel(ObjectContainer diContainer, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = lifecycle;
        this.c = new MutableLiveData<>();
    }
}
