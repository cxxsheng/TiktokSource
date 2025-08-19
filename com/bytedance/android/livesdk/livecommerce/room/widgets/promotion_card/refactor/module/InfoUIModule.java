package com.bytedance.android.livesdk.livecommerce.room.widgets.promotion_card.refactor.module;

import X.C0OP2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes7.dex */
public final class InfoUIModule extends BaseUIModule {
    public final boolean c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "InfoUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new C0OP2(this.c);
    }

    public InfoUIModule(boolean z) {
        this.c = z;
    }
}
