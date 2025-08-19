package com.ss.android.ugc.gamora.editor.streamedit;

import X.C0R30;
import X.C2182511ANa;
import X.InterfaceC1378630ls2;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.aweme.services.external.ui.CanvasNewStyleConfig;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StreamEditViewModel extends JediViewModel<StreamEditState> implements InterfaceC1378630ls2 {
    public final MutableLiveData<Pair<Integer, Integer>> a = new MutableLiveData<>();
    public final MutableLiveData<CanvasNewStyleConfig> b = new MutableLiveData<>();
    public final MutableLiveData<Pair<Boolean, Integer>> c = new MutableLiveData<>();

    @Override // X.InterfaceC1378630ls2
    public final MutableLiveData<Pair<Integer, Integer>> Af1() {
        return this.a;
    }

    @Override // X.InterfaceC1378630ls2
    public final MutableLiveData<Pair<Boolean, Integer>> dL() {
        return this.c;
    }

    @Override // X.InterfaceC1378630ls2
    public final MutableLiveData<CanvasNewStyleConfig> tW() {
        return this.b;
    }

    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new StreamEditState(new C0R30(), null, null);
    }

    @Override // X.InterfaceC1378630ls2
    public final void AJ0(C2182511ANa helper) {
        Intrinsics.checkNotNullParameter(helper, "helper");
        setState(new ALambdaS913S0100000_29(helper, 1177));
    }
}
