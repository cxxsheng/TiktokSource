package com.ss.android.ugc.aweme.im.sdk.routes;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.route.IRouteAction;

/* loaded from: classes5.dex */
public final class CallSystemPhoneRoute implements IRouteAction, IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "CallSystemPhoneRoute";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        Uri uri2;
        String path = null;
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            host = uri2.getHost();
        } else {
            host = null;
        }
        if (TextUtils.equals("system", host)) {
            if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                path = uri.getPath();
            }
            if (TextUtils.equals("/phone", path)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        String url;
        Bundle extras = null;
        if (routeIntent != null) {
            url = routeIntent.getUrl();
            Intent extra = routeIntent.getExtra();
            if (extra != null) {
                extras = extra.getExtras();
            }
        } else {
            url = null;
        }
        open(context, url, extras);
        return true;
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        if (context != null && bundle != null) {
            Intent intent = new Intent();
            intent.setAction("android.intent.action.DIAL");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tel:");
            sb.append(bundle.getString("phone", ""));
            intent.setData(Uri.parse(StringBuilderCache.release(sb)));
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
        return null;
    }
}
