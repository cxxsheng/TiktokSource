package com.ss.android.ugc.aweme.searcharticle.detail.uimodule;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleBottomCmtBtnPresenter;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleBottomCmtInputPresenter;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleBottomCollectBtnPresenter;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleBottomDiggBtnPresenter;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleBottomShareBtnPresenter;

/* loaded from: classes18.dex */
public final class ArticleBottomUIModule extends BaseQUIModule {
    @Override // com.ss.android.ugc.aweme.searcharticle.detail.uimodule.BaseQUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d2f2c;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ArticleBottomUIModule";
    }

    public ArticleBottomUIModule() {
        super(R.id.a4f);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(R.id.a4m, new ArticleBottomCmtInputPresenter());
        qGroupPresenter2.add(R.id.a4v, new ArticleBottomDiggBtnPresenter());
        qGroupPresenter2.add(R.id.a4k, new ArticleBottomCmtBtnPresenter());
        qGroupPresenter2.add(R.id.a4g, new ArticleBottomCollectBtnPresenter());
        qGroupPresenter2.add(R.id.a46, new ArticleBottomShareBtnPresenter());
        return qGroupPresenter2;
    }
}
