package com.ss.android.ugc.gamora.editor.hint;

import X.C0R0L;
import X.C0R30;
import X.C0R3J;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EditHintViewModel extends JediViewModel<EditHintState> implements C0R3J, InterfaceC680210QfQ, LifecycleOwner {
    public final ObjectContainer a;
    public final C0R0L b;
    public final Lifecycle c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    @Override // X.C0R3J
    public final void GA0() {
        this.b.getClass();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditHintState(new C0R30());
    }

    public EditHintViewModel(ObjectContainer diContainer, C0R0L scene, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = scene;
        this.c = lifecycle;
    }
}
