package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.module;

import X.C792920Uwp;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedDiggModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes13.dex */
public final class XiGuaFeedDiggModule extends FeedDiggModule {
    public final C792920Uwp e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "XiGuaFeedDiggModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedDiggModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.e;
    }

    public XiGuaFeedDiggModule(int i) {
        super(R.id.f6p, i);
        this.e = new C792920Uwp();
    }
}
