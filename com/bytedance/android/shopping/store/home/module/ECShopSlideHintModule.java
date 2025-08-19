package com.bytedance.android.shopping.store.home.module;

import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.android.shopping.store.home.presenter.ECShopProductTabSlideHintPresenter;
import com.bytedance.android.ui.ec.widget.photodraweeview.ExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes7.dex */
public final class ECShopSlideHintModule extends ECShopBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopSlideHintModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new ECShopProductTabSlideHintPresenter(this.a);
    }

    public ECShopSlideHintModule(Fragment fragment) {
        super(R.id.g6c, fragment);
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        View viewLJIJ = LJIJ(R.layout.__res_0x7f0d0e84, null);
        viewLJIJ.setAlpha(0.75f);
        ExtensionsKt.gone(viewLJIJ);
        return viewLJIJ;
    }
}
