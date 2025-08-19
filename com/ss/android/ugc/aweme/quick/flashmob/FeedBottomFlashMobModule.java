package com.ss.android.ugc.aweme.quick.flashmob;

import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;

/* loaded from: classes13.dex */
public final class FeedBottomFlashMobModule extends FeedBottomActionClientModule {
    public final FeedButtonFlashMobPresenter c = new FeedButtonFlashMobPresenter();

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule, X.InterfaceC816750VuA
    public final int LJIILL() {
        return 5;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomFlashMobModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionBaseModule
    public final QIPresenter LJJIIZI() {
        return this.c;
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        return ABManager.getInstance().getIntValue(true, "flash_mob_feed_bottom_button_priority", 31744, 9089);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.action.FeedBottomActionClientModule
    public final int LJJIJIIJI() {
        if (ABManager.getInstance().getBooleanValue(true, "feed_flash_mob_btn_enable_large_font_mode", 31744, false)) {
            return R.layout.__res_0x7f0d0868;
        }
        return R.layout.__res_0x7f0d0867;
    }
}
