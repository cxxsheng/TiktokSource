package com.bytedance.android.shopping.store.home.module;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.home.presenter.preview.ECShopExplainCardPresenter;
import com.bytedance.android.shopping.store.home.presenter.preview.ECShopHeaderPreviewGroupPresenter;
import com.bytedance.android.shopping.store.home.presenter.preview.ECShopLivePreviewPresenter;
import com.bytedance.android.shopping.store.home.presenter.preview.ECShopPreviewBottomInfoPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes7.dex */
public final class ECShopHeaderLiveModule extends ECShopBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopHeaderLiveModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        ECShopHeaderPreviewGroupPresenter eCShopHeaderPreviewGroupPresenter = new ECShopHeaderPreviewGroupPresenter(this.a);
        eCShopHeaderPreviewGroupPresenter.LLJJL(new ECShopLivePreviewPresenter(this.a));
        eCShopHeaderPreviewGroupPresenter.LLJJL(new ECShopPreviewBottomInfoPresenter(this.a));
        eCShopHeaderPreviewGroupPresenter.LLJJL(new ECShopExplainCardPresenter(this.a));
        return eCShopHeaderPreviewGroupPresenter;
    }

    public ECShopHeaderLiveModule(Fragment fragment) {
        super(R.id.g_a_res_0x7f0a32af, fragment);
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(getUiManager().getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }
}
