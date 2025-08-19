package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module;

import com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.presenter.BackgroundPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes7.dex */
public final class BackgroundUIModule extends BaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "BackgroundUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new BackgroundPresenter();
    }
}
