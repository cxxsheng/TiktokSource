package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.module;

import X.C2211008ef;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedShareModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes13.dex */
public final class XiGuaFeedShareModule extends FeedShareModule {
    public final C2211008ef d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "XiGuaFeedShareModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedShareModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.d;
    }

    public XiGuaFeedShareModule(int i) {
        super(R.id.w6m, i);
        this.d = new C2211008ef();
    }
}
