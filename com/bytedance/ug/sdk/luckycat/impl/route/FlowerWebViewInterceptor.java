package com.bytedance.ug.sdk.luckycat.impl.route;

import X.C1160410gC4;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckydog.service.IOpenSchemaCallback;
import com.bytedance.ug.sdk.route.LuckyRouteInterceptor;
import com.bytedance.ug.sdk.route.LuckyRouteRequest;
import java.util.List;

/* loaded from: classes19.dex */
public class FlowerWebViewInterceptor implements LuckyRouteInterceptor {
    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public int getInterceptorType() {
        return 0;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean isMustBeAwakened() {
        return true;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean canIntercept(LuckyRouteRequest luckyRouteRequest) {
        if (luckyRouteRequest != null && luckyRouteRequest.context != null && !TextUtils.isEmpty(luckyRouteRequest.getUrl())) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ug.sdk.route.LuckyRouteInterceptor
    public boolean intercept(LuckyRouteRequest luckyRouteRequest) {
        String str;
        Uri uri = Uri.parse(luckyRouteRequest.getUrl());
        String scheme = uri.getScheme();
        String host = uri.getHost();
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments != null && pathSegments.size() > 0) {
            str = pathSegments.get(0);
        } else {
            str = "";
        }
        if (!TextUtils.equals("sslocal", scheme) || !TextUtils.equals(host, "polaris") || (!TextUtils.equals("webview", str) && !TextUtils.equals("webview_popup", str))) {
            return false;
        }
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority("flower");
        luckyRouteRequest.setUrl(builderBuildUpon.toString());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle url: ");
        sb.append(luckyRouteRequest.getUrl());
        C1160410gC4.LIZJ("FlowerWebViewInterceptor", StringBuilderCache.release(sb));
        if (luckyRouteRequest.isAsync && (luckyRouteRequest.routeRequestCallback instanceof IOpenSchemaCallback)) {
            LuckyCatConfigManager.getInstance().openHostSchema(luckyRouteRequest.context, luckyRouteRequest.getUrl(), (IOpenSchemaCallback) luckyRouteRequest.routeRequestCallback);
            return true;
        }
        boolean zOpenHostSchema = LuckyCatConfigManager.getInstance().openHostSchema(luckyRouteRequest.context, luckyRouteRequest.getUrl());
        if (zOpenHostSchema) {
            luckyRouteRequest.routeRequestCallback.onSuccess();
            return zOpenHostSchema;
        }
        luckyRouteRequest.routeRequestCallback.onFail("host open fail");
        return zOpenHostSchema;
    }
}
