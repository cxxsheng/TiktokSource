package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.presenter;

import X.C1207240hPb;
import X.C866680XsV;
import X.C868210Xuy;
import X.C868290Xv6;
import X.C882050YcC;
import Y.AObjectS164S0100000_26;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.video.data.AiVideoCardInfo;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiVideoMonitorMobPresenter extends C882050YcC<C1207240hPb<AiVideoCardInfo>> {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 647));
    public final Set<String> d = new LinkedHashSet();
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 646));
    public final AObjectS164S0100000_26 f = new AObjectS164S0100000_26(this, 128);
    public final AObjectS164S0100000_26 g = new AObjectS164S0100000_26(this, 129);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        QLiveData<C868290Xv6> qLiveData;
        QLiveData<C868210Xuy> qLiveData2;
        super.onUnBind();
        C866680XsV c866680XsV = (C866680XsV) this.c.getValue();
        if (c866680XsV != null && (qLiveData2 = c866680XsV.r) != null) {
            qLiveData2.removeObserver(this.f);
        }
        C866680XsV c866680XsV2 = (C866680XsV) this.c.getValue();
        if (c866680XsV2 != null && (qLiveData = c866680XsV2.f) != null) {
            qLiveData.removeObserver(this.g);
        }
    }

    @Override // X.C882050YcC
    public final void T(C1207240hPb<AiVideoCardInfo> model) {
        QLiveData<C868290Xv6> qLiveData;
        QLiveData<C868210Xuy> qLiveData2;
        Intrinsics.checkNotNullParameter(model, "model");
        C866680XsV c866680XsV = (C866680XsV) this.c.getValue();
        if (c866680XsV != null && (qLiveData2 = c866680XsV.r) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.f);
        }
        C866680XsV c866680XsV2 = (C866680XsV) this.c.getValue();
        if (c866680XsV2 != null && (qLiveData = c866680XsV2.f) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.g);
        }
    }
}
