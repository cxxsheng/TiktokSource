package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter;

import X.AbstractC623640ORj;
import X.C321390Cc2;
import X.InterfaceC623680ORn;
import X.RunnableC623600ORf;
import Y.AObjectS152S0100000_14;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ExtendInfoRootPresenter extends AbstractC623640ORj {
    public ECUIPromotion c;
    public RunnableC623600ORf d;

    @Override // X.AbstractC623640ORj, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.c = null;
    }

    @Override // X.AbstractC623640ORj
    public final void T(InterfaceC623680ORn model) {
        QLiveData<ECUIPromotion> qLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        ExplainCardViewModel explainCardViewModel = this.b;
        if (explainCardViewModel != null && (qLiveData = explainCardViewModel.j) != null) {
            qLiveData.observe(model.getLifecycleOwner(), new AObjectS152S0100000_14(this, 11));
        }
        C321390Cc2.LIZIZ(getQuery().view(), null, "bind_key_live_cart_card", new ALambdaS898S0100000_14(this, 224));
    }
}
