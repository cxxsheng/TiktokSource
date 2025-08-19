package com.bytedance.android.shopping.store.home.module;

import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.shopping.store.home.presenter.preview.ECShopVideoPreviewGroupPresenter;
import com.bytedance.android.shopping.store.home.presenter.preview.ECShopVideoPreviewPresenter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes7.dex */
public final class ECShopHeaderVideoModule extends ECShopBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "ECShopHeaderVideoModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        ECShopVideoPreviewGroupPresenter eCShopVideoPreviewGroupPresenter = new ECShopVideoPreviewGroupPresenter(this.a);
        eCShopVideoPreviewGroupPresenter.LLJJL(new ECShopVideoPreviewPresenter(this.a));
        return eCShopVideoPreviewGroupPresenter;
    }

    public ECShopHeaderVideoModule(Fragment fragment) {
        super(R.id.g_a_res_0x7f0a32af, fragment);
    }

    @Override // com.bytedance.android.shopping.store.home.module.ECShopBaseModule
    public final View LJIIZILJ(ViewGroup viewGroup) {
        FrameLayout frameLayout = new FrameLayout(getUiManager().getContext());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new FrameLayout.LayoutParams(-1, -1));
        return frameLayout;
    }
}
