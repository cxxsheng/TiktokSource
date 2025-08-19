package com.ss.android.ugc.aweme.shortvideo.scan.record;

import X.C693740R2z;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ScanDockBarViewModel extends JediViewModel<ScanDockBarState> implements InterfaceC680210QfQ, InterfaceC383470Ety, LifecycleOwner {
    public final ObjectContainer a;
    public final Lifecycle b;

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
        return new ScanDockBarState(new C693740R2z());
    }

    public ScanDockBarViewModel(ObjectContainer diContainer, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = lifecycle;
    }
}
