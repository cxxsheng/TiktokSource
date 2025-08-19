package com.ss.android.ugc.aweme.longervideo.landscape.split.presenter;

import X.C09G1;
import X.C847730X7g;
import X.C849300XDh;
import X.C849320XDj;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.ies.ezlist.EzListConfig;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes14.dex */
public final class SplitPersonalListPresenter extends SplitListBasePresenter {
    public final Lazy k;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitListBasePresenter
    public final C849320XDj W() {
        return (C849320XDj) ViewModelProviders.of(this.a).get(C849320XDj.class);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitListBasePresenter
    public final void T() {
        super.T();
        FlowKt.launchIn(FlowKt.onEach(((LandscapeActivityVM) this.k.getValue()).x, new SplitPersonalListPresenter$bindOnce$1(this, null)), LifecycleOwnerKt.getLifecycleScope(this.a));
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.split.presenter.SplitListBasePresenter
    public final C849300XDh V() {
        C849300XDh c849300XDh = new C849300XDh(new EzListConfig(new C847730X7g(1), null, null, null, null, null, null, 120), this.a);
        c849300XDh.getTypePool().getRealPool().register(LandscapeFeedItem.class, C09G1.class, null);
        c849300XDh.observeViewModel(U());
        return c849300XDh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SplitPersonalListPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 444));
    }
}
