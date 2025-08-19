package com.ss.android.ugc.aweme.feed.api.bodyinject.ecommerce;

import X.C1293250jeK;
import X.C1293260jeL;
import X.C787702vg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt;
import com.ss.android.ugc.aweme.feed.settings.EcommerceSupportMallTabSettings;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class FeedApiEcommerceBodyExt implements FeedApiBodyExt {
    public static FeedApiEcommerceBodyExt LJJIIJ() {
        return new FeedApiEcommerceBodyExt();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.extension.IFeedExt
    public final String getId() {
        return C787702vg.LIZ(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.api.bodyinject.FeedApiBodyExt
    public final void LJJI(JsonObject json, C1293260jeL recommendApiParam, C1293250jeK feedParams) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(recommendApiParam, "recommendApiParam");
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        if (((Boolean) EcommerceSupportMallTabSettings.LIZ.getValue()).booleanValue()) {
            try {
                IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
                if (iHomepageServiceLJII != null) {
                    if (iHomepageServiceLJII.LIZJ()) {
                        json.addProperty("has_home_page_mall_tab", ProfileManager.VERSION);
                    } else {
                        json.addProperty("has_home_page_mall_tab", "0");
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.api.bod1.eco1.FeedApiEcommerceBodyExt", "apar2", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }
}
