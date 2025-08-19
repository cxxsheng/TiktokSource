package com.ss.android.ugc.aweme.memories.ui.list;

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
public final class MemoriesListViewModel extends JediViewModel<MediaListState> implements InterfaceC383470Ety, InterfaceC680210QfQ, LifecycleOwner {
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
        return new MediaListState(new C693740R2z());
    }

    public MemoriesListViewModel(ObjectContainer diContainer, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = lifecycle;
    }
}
