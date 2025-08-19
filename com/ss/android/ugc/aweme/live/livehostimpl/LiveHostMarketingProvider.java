package com.ss.android.ugc.aweme.live.livehostimpl;

import X.C1111750eva;
import com.bytedance.android.livehostapi.business.IHostMarketing;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.marketing.api.IMarketingFakeIconService;
import com.ss.android.ugc.aweme.marketing.impl.service.MarketingFakeIconService;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes19.dex */
public final class LiveHostMarketingProvider implements IHostMarketing {
    public static final C1111750eva Companion = new Object() { // from class: X.0eva
    };

    @Override // com.bytedance.android.livehostapi.business.IHostMarketing
    public boolean canInstallShoppingFakeIcon() {
        IMarketingFakeIconService iMarketingFakeIconServiceLIZIZ = MarketingFakeIconService.LIZIZ();
        if (iMarketingFakeIconServiceLIZIZ != null) {
            return iMarketingFakeIconServiceLIZIZ.canInstallShoppingFakeIcon();
        }
        return false;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostMarketing
    public void tryInstallShoppingFakeIcon() {
        IMarketingFakeIconService iMarketingFakeIconServiceLIZIZ = MarketingFakeIconService.LIZIZ();
        if (iMarketingFakeIconServiceLIZIZ != null) {
            iMarketingFakeIconServiceLIZIZ.tryInstallShoppingFakeIcon("shopping_app_widget", 1, MapsKt__MapsKt.hashMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "live"), TuplesKt.to("show_from", "panel_ecom_desktop_item"), TuplesKt.to("show_level", 1), TuplesKt.to("need_loading", ProfileManager.VERSION)), null);
        }
    }
}
