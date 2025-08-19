package com.ss.android.ugc.aweme.searcharticle.detail.uimodule;

import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.searcharticle.detail.presenter.ArticleCommentListPresenter;

/* loaded from: classes18.dex */
public final class ArticleCommentListUIModule extends BaseQUIModule {
    @Override // com.ss.android.ugc.aweme.searcharticle.detail.uimodule.BaseQUIModule
    public final int LJIIZILJ() {
        return R.layout.__res_0x7f0d2f2d;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ArticleCommentListUIModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ArticleCommentListPresenter();
    }

    public ArticleCommentListUIModule(int i) {
        super(-1);
    }
}
