package com.ss.android.ugc.aweme.poi.router.deeplink;

import X.C041T;
import X.C167H;
import X.C207675168g;
import android.content.Context;
import android.net.Uri;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.poi.mob.PoiMobUtils;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiGoodsAnchorDeeplinkRoute implements IInterceptor {
    public static final C207675168g Companion = new Object() { // from class: X.168g
    };
    public final IAwemeService awemeService = AwemeService.LJIJI();

    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "PoiGoodsAnchorDeeplinkRoute";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        if (routeIntent == null || !Intrinsics.areEqual(routeIntent.getHost(), "poi") || !Intrinsics.areEqual(routeIntent.getPath(), "/goodsdetail")) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Uri uri;
        String queryParameter;
        Aweme awemeLJI;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null && ((queryParameter = uri.getQueryParameter("trace_session_id")) == null || queryParameter.length() == 0)) {
            String queryParameter2 = uri.getQueryParameter("group_id");
            String queryParameter3 = uri.getQueryParameter("aweme_id");
            if (C041T.LIZ(queryParameter3)) {
                queryParameter2 = queryParameter3;
            }
            IAwemeService iAwemeService = this.awemeService;
            if (iAwemeService != null && (awemeLJI = iAwemeService.LJI(queryParameter2)) != null) {
                routeIntent.setUrl(uri.buildUpon().appendQueryParameter("trace_session_id", C167H.LIZLLL(PoiMobUtils.LJIIJ(awemeLJI, null, null))).toString());
            }
        }
        return false;
    }
}
