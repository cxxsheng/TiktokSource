package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module;

import X.AbstractC623640ORj;
import Y.AObjectS71S0200000_14;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.ExplainCardViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ExtendSmallCardUIModule extends BaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ExtendSmallCardUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new AbstractC623640ORj() { // from class: X.0OR0
            @Override // X.AbstractC623640ORj
            public final void T(InterfaceC623680ORn model) {
                Intrinsics.checkNotNullParameter(model, "model");
                ExplainCardViewModel explainCardViewModel = this.b;
                if (explainCardViewModel != null) {
                    explainCardViewModel.w.observe(model.getLifecycleOwner(), new AObjectS71S0200000_14(this, explainCardViewModel, 6));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        if (this.b == null) {
            return null;
        }
        InfoUIModule infoUIModule = new InfoUIModule(true);
        View view = this.a;
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.oho);
        }
        infoUIModule.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        return CollectionsKt__CollectionsJVMKt.listOf(infoUIModule);
    }
}
