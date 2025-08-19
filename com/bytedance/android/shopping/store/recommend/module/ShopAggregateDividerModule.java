package com.bytedance.android.shopping.store.recommend.module;

import X.C040C;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ShopAggregateDividerModule extends QUIModule {
    public final C040C a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ShopAggregateDividerModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final C040C c040c = this.a;
        return new QPresenter(c040c) { // from class: X.040v
            public final C040C a;

            {
                Intrinsics.checkNotNullParameter(c040c, "dividerView");
                this.a = c040c;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                Intrinsics.checkNotNull(qModel, "null cannot be cast to non-null type com.bytedance.android.shopping.store.recommend.vo.ShopAggregateDividerVO");
                C598290NRw c598290NRw = (C598290NRw) qModel;
                this.a.getTextView().setText(c598290NRw.S);
                if (c598290NRw.U) {
                    this.a.getTextView().setVisibility(0);
                } else {
                    this.a.getTextView().setVisibility(8);
                }
                if (c598290NRw.T.length() > 0) {
                    this.a.getRecommendHeader().setVisibility(0);
                    this.a.getRecommendHeader().getTextView().setText(c598290NRw.T);
                } else {
                    this.a.getRecommendHeader().setVisibility(8);
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopAggregateDividerModule(C040C dividerView) {
        super(-1);
        Intrinsics.checkNotNullParameter(dividerView, "dividerView");
        this.a = dividerView;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }
}
