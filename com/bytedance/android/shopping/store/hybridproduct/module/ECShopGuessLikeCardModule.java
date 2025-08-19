package com.bytedance.android.shopping.store.hybridproduct.module;

import X.C605090NhY;
import X.C605130Nhc;
import X.C605160Nhf;
import X.C605600NiN;
import X.ViewOnClickListenerC604880NhD;
import X.ViewOnClickListenerC604920NhH;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.store.product.module.ECProductCardModule;
import com.bytedance.android.ec.store.product.presenter.element.mainimage.ECProductCardMainImagePresenter;
import com.bytedance.android.ec.store.product.presenter.element.price.ECShopProductCardPriceElementPresenterExp;
import com.bytedance.android.ec.store.product.presenter.element.tags.ECShopSeckillInfoAndTagsElementPresenterNew;
import com.bytedance.android.shopping.store.hybridproduct.presenter.ECShopGuessLikeCardGroupPresenter;
import com.bytedance.android.shopping.store.viewmodel.ECStoreViewModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShopGuessLikeCardModule extends ECProductCardModule {
    public final ECStoreViewModel b;
    public final boolean c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopGuessLikeCardModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            ECShopGuessLikeCardGroupPresenter eCShopGuessLikeCardGroupPresenter = new ECShopGuessLikeCardGroupPresenter(fragment, this.b, this.c);
            eCShopGuessLikeCardGroupPresenter.LLJJL(new C605160Nhf(fragment));
            eCShopGuessLikeCardGroupPresenter.LLJJL(new ECProductCardMainImagePresenter(fragment));
            eCShopGuessLikeCardGroupPresenter.LLJJL(new ViewOnClickListenerC604920NhH(fragment));
            eCShopGuessLikeCardGroupPresenter.LLJJL(new C605600NiN(fragment));
            eCShopGuessLikeCardGroupPresenter.LLJJL(new C605090NhY(fragment));
            eCShopGuessLikeCardGroupPresenter.LLJJL(new C605130Nhc(fragment));
            eCShopGuessLikeCardGroupPresenter.LLJJL(new ViewOnClickListenerC604880NhD(fragment));
            eCShopGuessLikeCardGroupPresenter.LLJJL(new ECShopProductCardPriceElementPresenterExp(fragment));
            eCShopGuessLikeCardGroupPresenter.LLJJL(new ECShopSeckillInfoAndTagsElementPresenterNew(fragment));
            return eCShopGuessLikeCardGroupPresenter;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECShopGuessLikeCardModule(View itemView, ECStoreViewModel eCStoreViewModel, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.b = eCStoreViewModel;
        this.c = z;
    }
}
