package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.module;

import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.presenter.XiGuaFeedCommentPresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedCommentModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes13.dex */
public final class XiGuaFeedCommentModule extends FeedCommentModule {
    public final XiGuaFeedCommentPresenter e;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "XiGuaFeedCommentModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedCommentModule, com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.e;
    }

    public XiGuaFeedCommentModule(int i, int i2) {
        super(i, i2);
        this.e = new XiGuaFeedCommentPresenter();
    }
}
