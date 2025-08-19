package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.error;

import X.C1207240hPb;
import X.C882050YcC;
import X.InterfaceC1207480hPz;
import Y.AObserverS256S0100000_26;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiErrorPresenter extends C882050YcC<C1207240hPb<AiCardClientDataHolder>> {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 637));
    public final AObserverS256S0100000_26 d = new AObserverS256S0100000_26(this, 56);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        InterfaceC1207480hPz interfaceC1207480hPz;
        MutableLiveData mutableLiveDataLJIJJLI;
        super.onUnBind();
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (interfaceC1207480hPz = c1207240hPb.g) != null && (mutableLiveDataLJIJJLI = interfaceC1207480hPz.LJIJJLI()) != null) {
            mutableLiveDataLJIJJLI.removeObserver(this.d);
        }
    }

    @Override // X.C882050YcC
    public final void T(C1207240hPb<AiCardClientDataHolder> c1207240hPb) {
        InterfaceC1207480hPz interfaceC1207480hPz;
        MutableLiveData mutableLiveDataLJIJJLI;
        C1207240hPb<AiCardClientDataHolder> model = c1207240hPb;
        Intrinsics.checkNotNullParameter(model, "model");
        Fragment fragment = model.b;
        if (fragment != null && (interfaceC1207480hPz = model.g) != null && (mutableLiveDataLJIJJLI = interfaceC1207480hPz.LJIJJLI()) != null) {
            mutableLiveDataLJIJJLI.observe(fragment, this.d);
        }
    }
}
