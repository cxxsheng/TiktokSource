package com.ss.android.ugc.aweme.base.module.player.widget.tag;

import X.C863280Xn1;
import Y.ACListenerS34S0200000_21;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchVideo2TextBtnModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SearchVideo2TextBtnModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new SearchBasePresenter() { // from class: X.0Xig
            public C865740Xqz i;

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                Intrinsics.checkNotNullParameter(model, "model");
                ViewGroup viewGroup = (ViewGroup) getQuery().findViewByIdFromParent(R.id.lk0);
                if (viewGroup != null) {
                    this.i = new C865740Xqz(viewGroup);
                }
                C865740Xqz c865740Xqz = this.i;
                if (c865740Xqz != null) {
                    c865740Xqz.LIZLLL();
                    c865740Xqz.LIZ(model.f8617m, null, new ACListenerS34S0200000_21(this, model, 4));
                }
            }
        };
    }

    public SearchVideo2TextBtnModule() {
        super(null, 0, null, null, 15);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        if (qModel instanceof SearchCardParams) {
            searchCardParams = (SearchCardParams) qModel;
        } else {
            searchCardParams = null;
        }
        if (searchCardParams == null || (aweme = searchCardParams.f8617m) == null || !C863280Xn1.LIZ || aweme.videoFullText == null) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new FrameLayout(context);
    }
}
