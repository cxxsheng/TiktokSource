package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module;

import X.C623630ORi;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes7.dex */
public final class ExtendContentUIModule extends BaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ExtendContentUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C623630ORi();
    }
}
