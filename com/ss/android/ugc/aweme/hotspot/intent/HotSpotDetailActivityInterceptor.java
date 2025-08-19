package com.ss.android.ugc.aweme.hotspot.intent;

import X.C1077980e37;
import X.C1259590im2;
import X.C1320440kMB;
import X.C1320510kMI;
import android.content.Context;
import android.net.Uri;
import com.bytedance.mt.precisefuse.BusinessTagType;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.hotspot.service.HotSpotFeedService;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotDetailPageType;
import com.ss.android.ugc.aweme.hotspot.utils.HotSpotPageState;
import com.ss.android.ugc.aweme.search.model.HotSpotParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotDetailActivityInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "HotSpotDetailActivityInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        Uri uri;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            return C1320510kMI.LIZ(uri.getHost(), uri.getPath());
        }
        return true;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        String url;
        if (routeIntent == null || (url = routeIntent.getUrl()) == null) {
            return false;
        }
        HotSpotDetailPageType page = HotSpotDetailPageType.HOTSPOT_FEED;
        Intrinsics.checkNotNullParameter(page, "page");
        C1077980e37.LIZJ = page;
        C1077980e37.LIZLLL = "";
        C1077980e37.LIZ(HotSpotPageState.INTERCEPTOR_START, false);
        HotSpotParam hotSpotParamLIZIZ = new C1320440kMB(null, null, null, url).LIZIZ();
        if (hotSpotParamLIZIZ == null) {
            return false;
        }
        C1077980e37.LIZLLL = hotSpotParamLIZIZ.getPreviousPage();
        HotSpotFeedService.LIZ().launchHotSpot(context, hotSpotParamLIZIZ, null, false, hotSpotParamLIZIZ.getAwemeId(), true);
        C1259590im2.LIZIZ(BusinessTagType.HOTSPOT_ID.getName(), hotSpotParamLIZIZ.getSentenceId());
        return true;
    }
}
