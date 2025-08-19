package com.ss.android.ugc.aweme.search.ai.api;

import android.content.Context;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;

/* loaded from: classes20.dex */
public interface ISearchAiRouterService {
    void LIZ(SmartRoute smartRoute, String str, String str2, String str3, String str4, String str5);

    boolean onInterceptRoute(Context context, RouteIntent routeIntent);
}
