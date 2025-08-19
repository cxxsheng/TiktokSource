package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module;

import X.C0ORO;
import com.bytedance.android.livesdk.livecommerce.ab.ECLiveABUtils;
import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.AboveCardPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes7.dex */
public final class AboveCardUIModule extends BaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AboveCardUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        if (ECLiveABUtils.INSTANCE.getEC_LIVE_ATMOSPHERE_OPT_SWITCH()) {
            return new C0ORO();
        }
        return new AboveCardPresenter();
    }
}
