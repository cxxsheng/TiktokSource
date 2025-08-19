package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter;

import X.C1207210hPY;
import X.C1207240hPb;
import X.InterfaceC1207480hPz;
import Y.AObserverS256S0100000_26;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.search.ai.commonbiz.component.error.AiErrorComponentModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.AiTextCardState;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiErrorUiPresenter extends BaseTextCardPresenter {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 639));
    public final AObserverS256S0100000_26 j = new AObserverS256S0100000_26(this, 58);

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        InterfaceC1207480hPz interfaceC1207480hPz;
        MutableLiveData mutableLiveDataLJIJJLI;
        super.onUnBind();
        C1207240hPb c1207240hPb = (C1207240hPb) this.b;
        if (c1207240hPb != null && (interfaceC1207480hPz = c1207240hPb.g) != null && (mutableLiveDataLJIJJLI = interfaceC1207480hPz.LJIJJLI()) != null) {
            mutableLiveDataLJIJJLI.removeObserver(this.j);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter, X.C882050YcC
    public final /* bridge */ /* synthetic */ void T(C1207240hPb<C1207210hPY> c1207240hPb) {
        T(c1207240hPb);
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter
    /* renamed from: W */
    public final void T(C1207240hPb<C1207210hPY> model) {
        InterfaceC1207480hPz interfaceC1207480hPz;
        MutableLiveData mutableLiveDataLJIJJLI;
        Intrinsics.checkNotNullParameter(model, "model");
        super.T(model);
        Fragment fragment = model.b;
        if (fragment != null && (interfaceC1207480hPz = model.g) != null && (mutableLiveDataLJIJJLI = interfaceC1207480hPz.LJIJJLI()) != null) {
            mutableLiveDataLJIJJLI.observe(fragment, this.j);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.text.presenter.BaseTextCardPresenter
    public final void Y(AiTextCardState textCardState) {
        Intrinsics.checkNotNullParameter(textCardState, "textCardState");
        if (textCardState == AiTextCardState.TIMEOUT) {
            getQContext().getUiManager().setVisibility(AiErrorComponentModule.class, 0);
        }
    }
}
