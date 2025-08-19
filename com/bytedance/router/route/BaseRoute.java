package com.bytedance.router.route;

import android.net.Uri;
import android.os.Bundle;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.RouteMapper;
import java.util.HashMap;

/* loaded from: classes44.dex */
public abstract class BaseRoute implements IRoute {
    public RouteIntent mRouteIntent;
    public RouteMapper mRouteMapper;
    public Uri mUri;
    public String mUrl;

    public RouteIntent getRouteIntent() {
        return this.mRouteIntent;
    }

    @Override // com.bytedance.router.route.IRoute
    public String getUrl() {
        return this.mUrl;
    }

    @Override // com.bytedance.router.route.IRoute
    public String getHost() {
        return this.mUri.getHost();
    }

    @Override // com.bytedance.router.route.IRoute
    public String getPath() {
        return this.mUri.getPath();
    }

    @Override // com.bytedance.router.route.IRoute
    public String getScheme() {
        return this.mUri.getScheme();
    }

    public String getTargetClass() {
        return this.mRouteMapper.getTargetClass(this.mUrl, new HashMap());
    }

    @Override // com.bytedance.router.route.IRoute
    public Bundle getParams() {
        if (this.mRouteIntent.getExtra() != null) {
            return this.mRouteIntent.getExtra().getExtras();
        }
        return new Bundle();
    }

    public void init(RouteIntent routeIntent, RouteMapper routeMapper) {
        this.mRouteIntent = routeIntent;
        String url = routeIntent.getUrl();
        this.mUrl = url;
        this.mUri = Uri.parse(url);
        this.mRouteMapper = routeMapper;
    }
}
