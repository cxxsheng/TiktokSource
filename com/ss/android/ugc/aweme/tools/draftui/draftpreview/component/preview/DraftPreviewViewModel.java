package com.ss.android.ugc.aweme.tools.draftui.draftpreview.component.preview;

import X.C0R1B;
import X.C0R3R;
import X.C693740R2z;
import X.InterfaceC680210QfQ;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS26S0010000_16;
import kotlin.jvm.internal.ALambdaS900S0100000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class DraftPreviewViewModel extends JediViewModel<DraftPreviewState> implements C0R1B, InterfaceC680210QfQ, LifecycleOwner {
    public final ObjectContainer a;
    public final C0R3R b;
    public final Lifecycle c;
    public final MutableLiveData<Unit> d;
    public final MutableLiveData<AwemeDraft> e;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.c;
    }

    @Override // X.C0R1B
    public final void show() {
        this.b.B0();
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new DraftPreviewState(new C693740R2z(), null, null, null, false);
    }

    public final void Yk1(AwemeDraft draft) {
        Intrinsics.checkNotNullParameter(draft, "draft");
        setState(new ALambdaS900S0100000_16(draft, 988));
    }

    public final void Zk1(VideoPublishEditModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        setState(new ALambdaS900S0100000_16(model, 989));
    }

    public final void al1(boolean z) {
        setState(new ALambdaS26S0010000_16(z, 67));
    }

    public DraftPreviewViewModel(ObjectContainer diContainer, C0R3R component, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.a = diContainer;
        this.b = component;
        this.c = lifecycle;
        new MutableLiveData();
        this.d = new MutableLiveData<>();
        this.e = new MutableLiveData<>();
    }
}
