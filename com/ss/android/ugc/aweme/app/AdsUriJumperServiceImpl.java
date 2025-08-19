package com.ss.android.ugc.aweme.app;

import X.C1550360qL1;
import X.C1554000qQt;
import X.C1554480qRf;
import X.C1558360qXv;
import X.C1570200qr1;
import X.C1572920qvP;
import X.C1572940qvR;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.container.api.AdContainerServiceProvider;
import com.ss.android.ugc.aweme.ad.container.api.IAdContainerService;
import com.ss.android.ugc.aweme.commercialize.ab.AdRouteOutCertExp;
import com.ss.android.ugc.route_monitor.impl.route_out.control.RouteOutCertDataHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class AdsUriJumperServiceImpl implements IAdsUriJumperService {
    public static volatile AdsUriJumperServiceImpl LIZ;

    public static AdsUriJumperServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AdsUriJumperServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdsUriJumperServiceImpl();
                }
            }
        }
        return LIZ;
    }

    public static IAdsUriJumperService LIZ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IAdsUriJumperService.class, false);
        if (serviceFromMap != null) {
            return (IAdsUriJumperService) serviceFromMap;
        }
        return LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.app.IAdsUriJumperService
    public final boolean startAdsAppActivity(Context context, String str, String str2) {
        return C1558360qXv.LIZIZ(context, str, str2);
    }

    @Override // com.ss.android.ugc.aweme.app.IAdsUriJumperService
    public final boolean startAdRifleContainer(Context context, String url, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        C1550360qL1 c1550360qL1 = new C1550360qL1(context);
        if (bundle != null) {
            string = bundle.getString("ad_id");
        } else {
            string = null;
        }
        c1550360qL1.LIZIZ = url;
        c1550360qL1.LIZJ = bundle;
        Uri uri = Uri.parse(url);
        if (TextUtils.equals(uri.getHost(), "lynxview")) {
            c1550360qL1.LJ = new C1554480qRf(new C1554000qQt(CollectionsKt__CollectionsKt.mutableListOf(uri.getQueryParameter("channel")), null, url), (String) null, 6);
        }
        if (Intrinsics.areEqual(uri.getQueryParameter("isAds"), ProfileManager.VERSION) && Intrinsics.areEqual(uri.getQueryParameter("use_rifle"), ProfileManager.VERSION) && AdRouteOutCertExp.LIZ()) {
            RouteOutCertDataHelper.INSTANCE.notifyRouteOutCertId("41027586", new HashMap(), (Activity) null, (Map<String, ? extends Object>) null);
        }
        IAdContainerService iAdContainerServiceLIZIZ = AdContainerServiceProvider.LIZIZ();
        if (iAdContainerServiceLIZIZ == null || iAdContainerServiceLIZIZ.LJIJJLI(c1550360qL1) == null) {
            return false;
        }
        C1570200qr1 c1570200qr1LIZ = C1572940qvR.LIZ(new C1572920qvP("draw_ad", "enter_ad_rifle", string, null, null, null, "landing_page", 56));
        c1570200qr1LIZ.LJIILIIL.LIZJ(url, "url");
        c1570200qr1LIZ.LIZIZ();
        return true;
    }
}
