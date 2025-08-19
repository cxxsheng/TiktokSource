package com.ss.android.ugc.aweme.search.ai.router;

import X.C1206530hOS;
import X.C1IUN;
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
import com.ss.android.ugc.aweme.search.ISearchService;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiOriginalPageRouterService;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS249S0300000_26;

/* loaded from: classes20.dex */
public final class SearchOriginalPageRouterInterceptor implements IInterceptor {
    public static final C1206530hOS Companion = new Object() { // from class: X.0hOS
    };
    public static long interceptTs;

    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "SearchAiOriginalPageRouterInterceptor";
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
        StringBuilder sb = StringBuilderCache.get();
        String path = null;
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            host = uri2.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            path = uri.getPath();
        }
        sb.append(path);
        String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.equals(strRelease, "search/ai_original_page/") && !TextUtils.equals(strRelease, "search/ai_original_page")) {
            return false;
        }
        return true;
    }

    public final boolean innerOnInterceptRoute(Context context, RouteIntent routeIntent) {
        ISearchAiOriginalPageRouterService iSearchAiOriginalPageRouterServiceLJZ;
        if (context != null && routeIntent != null && (iSearchAiOriginalPageRouterServiceLJZ = C1IUN.LIZJ.LJZ()) != null) {
            iSearchAiOriginalPageRouterServiceLJZ.onInterceptRoute(context, routeIntent);
            return false;
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        AsyncService asyncServiceFrom;
        if (context == null || routeIntent == null) {
            return false;
        }
        interceptTs = System.currentTimeMillis();
        try {
            ISearchAiOriginalPageRouterService iSearchAiOriginalPageRouterServiceLJZ = ((ISearchService) AsyncService.Companion.from(ISearchService.class).ensureReady()).LJZ();
            if (iSearchAiOriginalPageRouterServiceLJZ != null) {
                iSearchAiOriginalPageRouterServiceLJZ.onInterceptRoute(context, routeIntent);
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.ro.SearchOriginalPageRouterInterceptor", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
            Intent extra = routeIntent.getExtra();
            if (extra != null && extra.getIntExtra("show_loading_when_load_plugin", 1) != 1) {
                asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
            } else {
                asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                asyncServiceFrom.withDialog(context);
            }
            asyncServiceFrom.withDialog(context);
            asyncServiceFrom.execute(new ALambdaS249S0300000_26(this, context, routeIntent, 17)).onFailure(AFLambdaS384S0000000_26.get$arr$(73));
            return true;
        }
    }
}
