package com.bytedance.android.shopping.store.search.module;

import X.C605090NhY;
import X.C605160Nhf;
import X.C605600NiN;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.product.module.ECProductCardModule;
import com.bytedance.android.ec.store.product.presenter.element.mainimage.ECProductCardMainImagePresenter;
import com.bytedance.android.ec.store.product.presenter.element.price.ECShopProductCardPriceElementPresenterExp;
import com.bytedance.android.ec.store.product.presenter.element.tags.ECShopSeckillInfoAndTagsElementPresenterNew;
import com.bytedance.android.shopping.store.search.presenter.ShopSearchProductCardGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ShopSearchProductCardModule extends ECProductCardModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ShopSearchProductCardModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            ShopSearchProductCardGroupPresenter shopSearchProductCardGroupPresenter = new ShopSearchProductCardGroupPresenter(fragment);
            shopSearchProductCardGroupPresenter.LLJJL(new ECProductCardMainImagePresenter(fragment));
            shopSearchProductCardGroupPresenter.LLJJL(new C605600NiN(fragment));
            shopSearchProductCardGroupPresenter.LLJJL(new C605090NhY(fragment));
            shopSearchProductCardGroupPresenter.LLJJL(new ECShopProductCardPriceElementPresenterExp(fragment));
            shopSearchProductCardGroupPresenter.LLJJL(new ECShopSeckillInfoAndTagsElementPresenterNew(fragment));
            shopSearchProductCardGroupPresenter.LLJJL(new C605160Nhf(fragment));
            return shopSearchProductCardGroupPresenter;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShopSearchProductCardModule(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
