package com.ss.android.ugc.aweme.shortvideo.edit.audioeffect;

import X.C693740R2z;
import X.C694510R5y;
import X.InterfaceC680210QfQ;
import X.InterfaceC716010Rw4;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditAudioEffectViewModel extends JediViewModel<EditAudioEffectState> implements InterfaceC716010Rw4, InterfaceC680210QfQ, LifecycleOwner {
    public final ObjectContainer a;
    public final Lifecycle b;
    public final C694510R5y c;

    @Override // X.InterfaceC716010Rw4
    public final C694510R5y JM0() {
        return this.c;
    }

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
        return new EditAudioEffectState(null, new C693740R2z());
    }

    @Override // X.InterfaceC716010Rw4
    public final void show() {
        setStateImmediate(AFLambdaS373S0000000_17.get$arr$(36));
    }

    public EditAudioEffectViewModel(ObjectContainer diContainer, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = lifecycle;
        new C694510R5y();
        this.c = new C694510R5y();
    }
}
