package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick;

import X.C1207240hPb;
import X.C1207430hPu;
import X.C1208590hRm;
import X.InterfaceC1207410hPs;
import X.InterfaceC1207420hPt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.module.model.AiChatCardState;
import com.ss.android.ugc.aweme.search.component.framework.viewmodel.ComponentAttachState;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiCardAttachPresenter extends QPresenter implements InterfaceC1207420hPt {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 632));
    public C1207240hPb<?> b;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        InterfaceC1207410hPs interfaceC1207410hPs;
        String id;
        super.onUnBind();
        C1207240hPb<?> c1207240hPb = this.b;
        if (c1207240hPb != null && (interfaceC1207410hPs = c1207240hPb.i) != null) {
            FeedStructModel feedStructModel = c1207240hPb.d;
            if (feedStructModel != null) {
                id = feedStructModel.getId();
            } else {
                id = null;
            }
            C1207430hPu c1207430hPuLIZIZ = interfaceC1207410hPs.LIZIZ(id);
            if (c1207430hPuLIZIZ != null) {
                ((ArrayList) c1207430hPuLIZIZ.LJ).remove(this);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C1207240hPb<?> c1207240hPb;
        String id = null;
        if ((qModel instanceof C1207240hPb) && (c1207240hPb = (C1207240hPb) qModel) != null) {
            this.b = c1207240hPb;
            InterfaceC1207410hPs interfaceC1207410hPs = c1207240hPb.i;
            if (interfaceC1207410hPs != null) {
                FeedStructModel feedStructModel = c1207240hPb.d;
                if (feedStructModel != null) {
                    id = feedStructModel.getId();
                }
                C1207430hPu c1207430hPuLIZIZ = interfaceC1207410hPs.LIZIZ(id);
                if (c1207430hPuLIZIZ != null) {
                    ((ArrayList) c1207430hPuLIZIZ.LJ).add(this);
                }
            }
        }
    }

    @Override // X.InterfaceC1207420hPt
    public final void LLLLZ(AiChatCardState oldState, AiChatCardState newState, C1207430hPu model) {
        C1208590hRm c1208590hRm;
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Intrinsics.checkNotNullParameter(model, "model");
        if (newState == AiChatCardState.DETACH) {
            C1208590hRm c1208590hRm2 = (C1208590hRm) this.a.getValue();
            if (c1208590hRm2 != null) {
                c1208590hRm2.a.setValue(ComponentAttachState.DETACHED);
                return;
            }
            return;
        }
        if (newState != AiChatCardState.ATTACH || (c1208590hRm = (C1208590hRm) this.a.getValue()) == null) {
            return;
        }
        c1208590hRm.a.setValue(ComponentAttachState.ATTACHED);
    }
}
