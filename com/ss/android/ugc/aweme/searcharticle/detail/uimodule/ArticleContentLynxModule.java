package com.ss.android.ugc.aweme.searcharticle.detail.uimodule;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleContentLynxPresenter;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleDurationPresenter;

/* loaded from: classes18.dex */
public final class ArticleContentLynxModule extends BaseQUIModule {
    @Override // com.ss.android.ugc.aweme.searcharticle.detail.uimodule.BaseQUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d2f30;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ArticleContentLynxModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new ArticleContentLynxPresenter());
        qGroupPresenter2.add(new ArticleDurationPresenter());
        return qGroupPresenter2;
    }
}
