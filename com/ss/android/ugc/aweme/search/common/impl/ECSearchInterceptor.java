package com.ss.android.ugc.aweme.search.common.impl;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.search.common.ICommonSearchService;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS499S0200000_26;

/* loaded from: classes20.dex */
public final class ECSearchInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "ECSearchInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public int getPriority() {
        return 0;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        String path;
        String host2;
        Uri uri;
        Uri uri2;
        Uri uri3;
        Uri uri4;
        StringBuilder sb = StringBuilderCache.get();
        String path2 = null;
        if (routeIntent != null && (uri4 = routeIntent.getUri()) != null) {
            host = uri4.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null && (uri3 = routeIntent.getUri()) != null) {
            path = uri3.getPath();
        } else {
            path = null;
        }
        sb.append(path);
        if (!TextUtils.equals(StringBuilderCache.release(sb), "ec_search")) {
            StringBuilder sb2 = StringBuilderCache.get();
            if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                host2 = uri2.getHost();
            } else {
                host2 = null;
            }
            sb2.append(host2);
            if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                path2 = uri.getPath();
            }
            sb2.append(path2);
            if (!TextUtils.equals(StringBuilderCache.release(sb2), "ec_search/")) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        AsyncService asyncServiceFrom;
        if (context == null || routeIntent == null) {
            return false;
        }
        try {
            return ((ICommonSearchService) AsyncService.Companion.from(ICommonSearchService.class).ensureReady()).onInterceptRoute(context, routeIntent);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.im.ecs54", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
            Intent extra = routeIntent.getExtra();
            if (extra != null && extra.getIntExtra("show_loading_when_load_plugin", 0) != 0) {
                asyncServiceFrom = AsyncService.Companion.from(ICommonSearchService.class);
            } else {
                asyncServiceFrom = AsyncService.Companion.from(ICommonSearchService.class);
                asyncServiceFrom.withDialog(context);
            }
            asyncServiceFrom.execute(new ALambdaS499S0200000_26(context, routeIntent, 71)).onFailure(AFLambdaS377S0000000_19.get$arr$(450));
            return true;
        }
    }
}
