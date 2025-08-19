package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter;

import X.AbstractC623640ORj;
import X.C0OUN;
import X.C0OV6;
import X.C1627510sLS;
import X.C2344151Gig;
import X.C2346411GmK;
import X.InterfaceC1702306eo;
import X.InterfaceC623680ORn;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.android.livesdk.livecommerce.room.controller.RealRoomController;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class LiveExplainCardPresenterV2 extends AbstractC623640ORj {
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 211));
    public C0OUN d;

    @Override // X.AbstractC623640ORj, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C0OUN c0oun = this.d;
        if (c0oun != null) {
            c0oun.LJJL(null);
            C0OUN c0oun2 = this.d;
            if (c0oun2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("explainCardController");
                c0oun2 = null;
            }
            c0oun2.LJJLI(null);
            C0OUN c0oun3 = this.d;
            if (c0oun3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("explainCardController");
                c0oun3 = null;
            }
            c0oun3.LJJJJZ(null);
        }
    }

    @Override // X.AbstractC623640ORj
    public final void T(InterfaceC623680ORn model) {
        String value;
        C0OUN c0ounLJFF;
        C0OV6 c0ov6;
        C0OV6 c0ov62;
        C0OV6 c0ov6LIZJ;
        RealRoomController realRoomControllerLJJIIJ;
        InterfaceC1702306eo<String> interfaceC1702306eoPl1;
        Intrinsics.checkNotNullParameter(model, "model");
        ExplainCardViewModel explainCardViewModel = this.b;
        if (explainCardViewModel != null && explainCardViewModel.gl1()) {
            C1627510sLS c1627510sLS = (C1627510sLS) this.c.getValue();
            if (c1627510sLS != null && c1627510sLS.isCleared()) {
                return;
            }
            C2346411GmK c2346411GmK = (C2346411GmK) this.c.getValue();
            String strLJJIIZI = null;
            if (c2346411GmK != null && (interfaceC1702306eoPl1 = c2346411GmK.pl1()) != null) {
                value = interfaceC1702306eoPl1.getValue();
            } else {
                value = null;
            }
            ExplainCardViewModel explainCardViewModel2 = this.b;
            if (explainCardViewModel2 == null || (c0ov62 = explainCardViewModel2.g) == null || (c0ov6LIZJ = C2344151Gig.LIZJ(c0ov62, value)) == null || (realRoomControllerLJJIIJ = c0ov6LIZJ.LJJIIJ()) == null || (c0ounLJFF = realRoomControllerLJJIIJ.LJJIIZ()) == null) {
                ExplainCardViewModel explainCardViewModel3 = this.b;
                if (explainCardViewModel3 != null && (c0ov6 = explainCardViewModel3.g) != null) {
                    strLJJIIZI = c0ov6.LJJIIZI();
                }
                c0ounLJFF = ControllerCenter.LJFF(value, strLJJIIZI);
            }
            this.d = c0ounLJFF;
        }
    }
}
