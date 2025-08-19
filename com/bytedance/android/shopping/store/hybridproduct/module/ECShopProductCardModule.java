package com.bytedance.android.shopping.store.hybridproduct.module;

import X.C0NNH;
import X.C605090NhY;
import X.C605130Nhc;
import X.C605160Nhf;
import X.C605600NiN;
import X.ViewOnClickListenerC604880NhD;
import X.ViewOnClickListenerC604920NhH;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.product.holder.LayoutTypes;
import com.bytedance.android.ec.store.product.module.ECProductCardModule;
import com.bytedance.android.ec.store.product.presenter.element.mainimage.ECProductCardMainImagePresenter;
import com.bytedance.android.ec.store.product.presenter.element.price.ECShopProductCardPriceElementPresenterExp;
import com.bytedance.android.ec.store.product.presenter.element.tags.ECShopSeckillInfoAndTagsElementPresenterNew;
import com.bytedance.android.ec.store.product.presenter.element.video.StoreCardVideoElementPresenter;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopProductCardGroupPresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopProductCardModule extends ECProductCardModule {
    public final ECStoreViewModel b;
    public final LayoutTypes c;
    public final C0NNH d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopProductCardModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            ECShopProductCardGroupPresenter eCShopProductCardGroupPresenter = new ECShopProductCardGroupPresenter(fragment, this.b);
            eCShopProductCardGroupPresenter.LLJJL(new C605160Nhf(fragment));
            eCShopProductCardGroupPresenter.LLJJL(new ECProductCardMainImagePresenter(fragment, this.d.d));
            eCShopProductCardGroupPresenter.LLJJL(new StoreCardVideoElementPresenter(fragment, this.d.c));
            eCShopProductCardGroupPresenter.LLJJL(new ViewOnClickListenerC604920NhH(fragment));
            eCShopProductCardGroupPresenter.LLJJL(new C605600NiN(fragment));
            eCShopProductCardGroupPresenter.LLJJL(new C605130Nhc(fragment));
            eCShopProductCardGroupPresenter.LLJJL(new C605090NhY(fragment));
            if (this.c == LayoutTypes.RECYCLER_VIEW_ITEM_DOUBLE) {
                eCShopProductCardGroupPresenter.LLJJL(new ViewOnClickListenerC604880NhD(fragment));
            }
            eCShopProductCardGroupPresenter.LLJJL(new ECShopProductCardPriceElementPresenterExp(fragment, this.c));
            eCShopProductCardGroupPresenter.LLJJL(new ECShopSeckillInfoAndTagsElementPresenterNew(fragment));
            return eCShopProductCardGroupPresenter;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopProductCardModule(View itemView, ECStoreViewModel eCStoreViewModel, LayoutTypes layoutType, C0NNH playableListProxy) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        Intrinsics.checkNotNullParameter(playableListProxy, "playableListProxy");
        this.b = eCStoreViewModel;
        this.c = layoutType;
        this.d = playableListProxy;
    }
}
