package com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.bottom;

import X.C0R1A;
import X.C0R1C;
import X.C693740R2z;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class PreviewDraftBottomViewModel extends JediViewModel<DraftPreviewBottomState> implements C0R1A, InterfaceC680210QfQ, LifecycleOwner {
    public final ObjectContainer a;
    public final C0R1C b;
    public final Lifecycle c;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    @Override // X.C0R1A
    public final void show() {
        this.b.B0();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new DraftPreviewBottomState(new C693740R2z());
    }

    public PreviewDraftBottomViewModel(ObjectContainer diContainer, C0R1C component, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = component;
        this.c = lifecycle;
    }
}
