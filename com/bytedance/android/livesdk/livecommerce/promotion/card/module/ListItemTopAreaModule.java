package com.bytedance.android.livesdk.livecommerce.promotion.card.module;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.ec.model.live.ligo.DynamicRegion;
import com.bytedance.android.ec.model.live.ligo.DynamicRegionIdentifier;
import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.android.livesdk.livecommerce.promotion.card.IPromotionUIConfig;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardItem;
import com.bytedance.android.livesdk.livecommerce.promotion.card.PromotionCardModuleName;
import com.bytedance.android.shopping.api.ligo.api.ILigoViewManager;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ListItemTopAreaModule extends QUIModule {
    public final View a;
    public final Lazy<ILigoViewManager> b;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ListItemTopAreaModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Lazy<ILigoViewManager> lazy = this.b;
        return new QPresenter(lazy) { // from class: X.0OPJ
            public final Lazy<ILigoViewManager> a;
            public ILigoViewManager b;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
                ILigoViewManager iLigoViewManager = this.b;
                if (iLigoViewManager != null) {
                    iLigoViewManager.unload((ViewGroup) getQuery().view());
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(lazy, "ligoViewManager");
                this.a = lazy;
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                PromotionCardItem promotionCardItem;
                DynamicRegionIdentifier dynamicRegionIdentifierLoad$default;
                Integer id;
                ILigoViewManager iLigoViewManager;
                if (this.b == null) {
                    this.b = this.a.getValue();
                }
                if ((qModel instanceof PromotionCardItem) && (promotionCardItem = (PromotionCardItem) qModel) != null) {
                    IPromotionUIConfig.Style styleLIZ = promotionCardItem.c.LIZ(PromotionCardModuleName.TopModule);
                    if (styleLIZ != null && Intrinsics.areEqual(styleLIZ.isVisibility(), Boolean.FALSE)) {
                        return;
                    }
                    ECUIPromotion eCUIPromotion = promotionCardItem.a.a;
                    int i = C0OPV.LIZ[promotionCardItem.b.ordinal()];
                    if (i != 1) {
                        if (i != 2 || (iLigoViewManager = this.b) == null) {
                            return;
                        }
                        iLigoViewManager.unload((ViewGroup) getQuery().view());
                        return;
                    }
                    DynamicRegion dynamicRegion = eCUIPromotion.promotionHeader;
                    if (dynamicRegion != null) {
                        getQuery().visible();
                        ILigoViewManager iLigoViewManager2 = this.b;
                        if (iLigoViewManager2 == null || (dynamicRegionIdentifierLoad$default = ILigoViewManager.DefaultImpls.load$default(iLigoViewManager2, (ViewGroup) getQuery().view(), dynamicRegion, false, null, 12, null)) == null || (id = dynamicRegionIdentifierLoad$default.getId()) == null) {
                            return;
                        }
                        getQuery().find(id.intValue()).view().getLayoutParams().width = -1;
                        return;
                    }
                    ILigoViewManager iLigoViewManager3 = this.b;
                    if (iLigoViewManager3 != null) {
                        iLigoViewManager3.unload((ViewGroup) getQuery().view());
                    }
                    getQuery().gone();
                }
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
    public ListItemTopAreaModule(View rootView, Lazy<? extends ILigoViewManager> ligoViewManager) {
        super(-1, null);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(ligoViewManager, "ligoViewManager");
        this.a = rootView;
        this.b = ligoViewManager;
    }
}
