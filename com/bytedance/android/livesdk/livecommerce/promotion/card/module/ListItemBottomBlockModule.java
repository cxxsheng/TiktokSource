package com.bytedance.android.livesdk.livecommerce.promotion.card.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem;
import com.bytedance.android.livesdk.livecommerce.promotion.card.model.LivePromotionCardArgs;
import com.bytedance.android.livesdk.livecommerce.promotion.card.module.ListItemBottomBlockView;
import com.bytedance.android.shopping.api.ligo.api.ILigoContext;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ListItemBottomBlockModule extends QUIModule {
    public final View a;
    public final LivePromotionCardArgs b;
    public final ILigoContext<?> c;
    public final Lazy<ILigoViewManager> d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ListItemBottomBlockModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final LivePromotionCardArgs livePromotionCardArgs = this.b;
        final ILigoContext<?> iLigoContext = this.c;
        final Lazy<ILigoViewManager> lazy = this.d;
        return new QPresenter(livePromotionCardArgs, iLigoContext, lazy) { // from class: X.0OO4
            public final LivePromotionCardArgs a;
            public final ILigoContext<?> b;
            public final Lazy<ILigoViewManager> c;
            public boolean d;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                if ((qModel instanceof PromotionCardItem) && qModel != null) {
                    if (!this.d) {
                        this.d = true;
                        ListItemBottomBlockView listItemBottomBlockView = (ListItemBottomBlockView) getQuery().view();
                        LivePromotionCardArgs argument = this.a;
                        Lazy<ILigoViewManager> lazy2 = this.c;
                        ILigoContext<?> iLigoContext2 = this.b;
                        listItemBottomBlockView.getClass();
                        Intrinsics.checkNotNullParameter(argument, "argument");
                        listItemBottomBlockView.a = lazy2;
                        listItemBottomBlockView.b = iLigoContext2;
                    }
                    getQuery().view().getClass();
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(livePromotionCardArgs, "argument");
                Intrinsics.checkNotNullParameter(lazy, "ligoViewManager");
                this.a = livePromotionCardArgs;
                this.b = iLigoContext;
                this.c = lazy;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ListItemBottomBlockModule(View rootView, LivePromotionCardArgs argument, ILigoContext<?> ligoContext, Lazy<? extends ILigoViewManager> ligoViewManager) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(argument, "argument");
        Intrinsics.checkNotNullParameter(ligoContext, "ligoContext");
        Intrinsics.checkNotNullParameter(ligoViewManager, "ligoViewManager");
        this.a = rootView;
        this.b = argument;
        this.c = ligoContext;
        this.d = ligoViewManager;
    }
}
