package com.bytedance.android.window.shop.search.module;

import X.C608660NnJ;
import X.C609300NoL;
import X.C611240NrT;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.window.base.product.module.ECWindowProductCardModule;
import com.bytedance.android.ec.window.base.product.presenter.element.mainimage.ECWindowProductCardMainImagePresenter;
import com.bytedance.android.ec.window.base.product.presenter.element.price.ECWindowProductCardPriceElementPresenterExp;
import com.bytedance.android.ec.window.base.product.presenter.element.recommend.ECWindowProductCardRecommendInfoElementPresenter;
import com.bytedance.android.window.shop.search.presenter.WindowSearchProductCardGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowSearchProductCardModule extends ECWindowProductCardModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "WindowSearchProductCardModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        if (fragment != null) {
            WindowSearchProductCardGroupPresenter windowSearchProductCardGroupPresenter = new WindowSearchProductCardGroupPresenter(fragment);
            windowSearchProductCardGroupPresenter.LLJJL(new ECWindowProductCardRecommendInfoElementPresenter(fragment));
            windowSearchProductCardGroupPresenter.LLJJL(new C608660NnJ(fragment));
            windowSearchProductCardGroupPresenter.LLJJL(new C611240NrT(fragment));
            windowSearchProductCardGroupPresenter.LLJJL(new ECWindowProductCardPriceElementPresenterExp(fragment));
            windowSearchProductCardGroupPresenter.LLJJL(new C609300NoL(fragment));
            windowSearchProductCardGroupPresenter.LLJJL(new ECWindowProductCardMainImagePresenter(fragment));
            return windowSearchProductCardGroupPresenter;
        }
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowSearchProductCardModule(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
    }
}
