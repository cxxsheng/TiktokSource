package com.ss.android.ugc.aweme.search.interceptor;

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
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class SearchInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "SearchInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public int getPriority() {
        return 0;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        String path;
        Uri uri;
        Uri uri2;
        StringBuilder sb = StringBuilderCache.get();
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            host = uri2.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            path = uri.getPath();
        } else {
            path = null;
        }
        sb.append(path);
        String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.equals(strRelease, "search") && !TextUtils.equals(strRelease, "search/") && !TextUtils.equals(strRelease, "life_search") && !TextUtils.equals(strRelease, "life_search/") && !StringsKt__StringsKt.contains$default((CharSequence) strRelease, (CharSequence) "topic/detail", false, 2, (Object) null)) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v17, types: [T, kotlin.Unit] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        AsyncService asyncServiceFrom;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (context != null && routeIntent != null) {
            try {
                return ((ISearchService) AsyncService.Companion.from(ISearchService.class).ensureReady()).onInterceptRoute(context, routeIntent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.int2.sea409", "ointrou", "java/lang/Exception", ProfileManager.VERSION);
                Intent extra = routeIntent.getExtra();
                if (extra != null && extra.getIntExtra("show_loading_when_load_plugin", 1) != 1) {
                    asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                } else {
                    asyncServiceFrom = AsyncService.Companion.from(ISearchService.class);
                    asyncServiceFrom.withDialog(context);
                }
                asyncServiceFrom.withDialog(context);
                asyncServiceFrom.execute(new ALambdaS499S0200000_26(context, routeIntent, 88)).onFailure(AFLambdaS384S0000000_26.get$arr$(96));
                return true;
            }
        }
        return false;
    }
}
