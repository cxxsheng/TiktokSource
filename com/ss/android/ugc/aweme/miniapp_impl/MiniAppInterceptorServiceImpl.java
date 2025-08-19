package com.ss.android.ugc.aweme.miniapp_impl;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppInterceptorService;
import com.ss.android.ugc.aweme.miniapp_api.settings.BdpMiniAppLandingPageAB;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class MiniAppInterceptorServiceImpl implements IMiniAppInterceptorService {
    public static volatile MiniAppInterceptorServiceImpl LIZ;

    public static MiniAppInterceptorServiceImpl LIZ() {
        if (LIZ == null) {
            synchronized (MiniAppInterceptorServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new MiniAppInterceptorServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppInterceptorService
    public final IInterceptor getLandingPageInterceptor() {
        return new b();
    }

    @Override // com.ss.android.ugc.aweme.miniapp_api.services.IMiniAppInterceptorService
    public final IInterceptor getLandingPageInterceptorV2() {
        return new IInterceptor() { // from class: X.0jtA
            @Override // com.bytedance.router.interceptor.IInterceptor
            public final String getName() {
                return "LandingPageRouteInterceptorV2";
            }

            @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
            public final /* synthetic */ int getPriority() {
                return IInterceptor.CC.$default$getPriority(this);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean matchInterceptRules(RouteIntent routeIntent) {
                if (routeIntent == null) {
                    return false;
                }
                if (routeIntent.getExtra().getStringExtra("has_intercepted_v2") != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("has intercepted, url : ");
                    sb.append(routeIntent.getUrl());
                    ALog.d("LandingPageRouteInterceptorV2", StringBuilderCache.release(sb));
                    return false;
                }
                String url = routeIntent.getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                return StringsKt__StringsJVMKt.startsWith$default(url, "aweme://ironman/landing_page", false, 2, null);
            }

            @Override // com.bytedance.router.interceptor.IInterceptor
            public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
                String stringExtra;
                if (context == null || routeIntent == null) {
                    return false;
                }
                String url = routeIntent.getUrl();
                Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
                if (!StringsKt__StringsJVMKt.startsWith$default(url, "aweme://ironman/landing_page", false, 2, null) || (stringExtra = routeIntent.getExtra().getStringExtra("enter_from")) == null || !BdpMiniAppLandingPageAB.INSTANCE.getJumpConfigForEnterFrom(stringExtra)) {
                    return false;
                }
                String query = routeIntent.getUri().getQuery();
                if (query != null && !StringsKt__StringsKt.isBlank(query)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme://ironman/landing_page_v2?has_intercepted_v2=1&");
                    sb.append(query);
                    SmartRouter.buildRoute(context, StringBuilderCache.release(sb)).open();
                } else {
                    SmartRouter.buildRoute(context, "aweme://ironman/landing_page_v2?has_intercepted_v2=1").open();
                }
                return true;
            }
        };
    }
}
