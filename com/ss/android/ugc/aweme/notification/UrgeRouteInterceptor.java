package com.ss.android.ugc.aweme.notification;

import android.content.Context;
import android.net.Uri;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;

/* loaded from: classes13.dex */
public final class UrgeRouteInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "UrgeRouteInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        return true;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        String host;
        int intValue;
        if (routeIntent == null || (host = routeIntent.getHost()) == null || !host.equals("notification_urge") || ((intValue = ABManager.getInstance().getIntValue(true, "urge_detail_view_type", 31744, 0)) != 1 && intValue != 2)) {
            return false;
        }
        routeIntent.setUrl(Uri.parse(routeIntent.getUrl()).buildUpon().authority("notification_urge_v2").toString());
        return false;
    }
}
