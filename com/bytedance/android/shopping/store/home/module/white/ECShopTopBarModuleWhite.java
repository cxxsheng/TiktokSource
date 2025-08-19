package com.bytedance.android.shopping.store.home.module.white;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.ec.core.utils.CStatusBarUtils;
import com.bytedance.android.shopping.store.home.api.ShopType;
import com.bytedance.android.shopping.store.home.module.ECShopBaseModule;
import com.bytedance.android.shopping.store.home.presenter.ECShopBasePresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes7.dex */
public final class ECShopTopBarModuleWhite extends ECShopBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopTopBarModuleWhite";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        final Fragment fragment = this.a;
        qGroupPresenter.add(new ECShopBasePresenter(fragment) { // from class: X.0Nb8
            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                CStatusBarUtils.Companion.adjustStatusBar(getQuery().find(R.id.g___res_0x7f0a32d3).view());
            }
        });
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final List<QUIModule> subModules() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new ECShopBaseModule[]{new ECShopInfoFirstModuleWhite(R.id.g4n, ShopType.WHITE_BRAND.getType(), this.a, false), new ECShopInfoSecondModuleWhite(this.a)});
    }

    public ECShopTopBarModuleWhite(Fragment fragment) {
        super(R.id.g_m, fragment);
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        return LJIJ(R.layout.__res_0x7f0d0e8d, null);
    }
}
