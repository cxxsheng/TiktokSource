package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter;

import X.AbstractC623640ORj;
import X.C321390Cc2;
import X.InterfaceC623680ORn;
import Y.AObjectS152S0100000_14;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class BackgroundPresenter extends AbstractC623640ORj {
    public String c;
    public String d;

    @Override // X.AbstractC623640ORj
    public final void T(InterfaceC623680ORn model) {
        Intrinsics.checkNotNullParameter(model, "model");
        ExplainCardViewModel explainCardViewModel = this.b;
        if (explainCardViewModel != null) {
            explainCardViewModel.j.observe(model.getLifecycleOwner(), new AObjectS152S0100000_14(this, 9));
            explainCardViewModel.w.observe(model.getLifecycleOwner(), new AObjectS152S0100000_14(this, 10));
        }
        C321390Cc2.LIZIZ(getQuery().find(R.id.fk2).view(), null, "bind_key_live_cart_card", new ALambdaS898S0100000_14(this, 217));
    }
}
