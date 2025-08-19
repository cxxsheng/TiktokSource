package com.ss.android.ugc.aweme.feed.component;

import X.C833860Wgf;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.compliance.api.AppListCollectorService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.growth.AppListCollectorServiceImpl;
import com.ss.android.ugc.aweme.sec.SecApiImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class AppListComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "AppListComponent";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AppListComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        C833860Wgf appListCollectSetting;
        AppListCollectorService appListCollectorServiceLIZIZ;
        super.onPageSelected(i);
        if (AccountProxyService.userService().isLogin() && (appListCollectSetting = ComplianceServiceProvider.businessService().getAppListCollectSetting()) != null) {
            if (appListCollectSetting.LJI() == 3 && i == appListCollectSetting.LIZ()) {
                SecApiImpl.LIZ().reportData("ad");
                return;
            }
            if (appListCollectSetting.LJII() != 2 || i != 4) {
                return;
            }
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(AppListCollectorService.class, false);
            if (serviceFromMap != null) {
                appListCollectorServiceLIZIZ = (AppListCollectorService) serviceFromMap;
            } else {
                appListCollectorServiceLIZIZ = AppListCollectorServiceImpl.LIZIZ();
            }
            appListCollectorServiceLIZIZ.LIZ();
        }
    }
}
