package com.ss.android.ugc.aweme.miniapp_impl;

import android.content.Context;
import android.net.Uri;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.ClientKey;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgAppIdToken;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.OfgException;
import com.ss.android.ugc.aweme.openplatform_ofg_api.native_sdk.service.RouterService_extension;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes22.dex */
public final class b implements IInterceptor {

    public static final class a {
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "LandingPageRouteInterceptor";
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
        if (routeIntent.getExtra().getStringExtra("has_intercepted") != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("has intercepted, url : ");
            sb.append(routeIntent.getUrl());
            ALog.d("LandingPageRouteInterceptor", StringBuilderCache.release(sb));
            return false;
        }
        String url = routeIntent.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        return StringsKt__StringsJVMKt.startsWith$default(url, "aweme://ironmanList/usageRecord", false, 2, null);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        String queryParameter;
        if (context == null || routeIntent == null) {
            return false;
        }
        String url = routeIntent.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl(...)");
        String appId = null;
        if (!StringsKt__StringsJVMKt.startsWith$default(url, "aweme://ironmanList/usageRecord", false, 2, null)) {
            return false;
        }
        try {
            queryParameter = Uri.parse(routeIntent.getUrl()).getQueryParameter("sub_micro_app_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min.lan15", "intmin1carlanpag", "java/lang/Exception", ProfileManager.VERSION);
            queryParameter = null;
        }
        String str = "&sub_micro_app_id=" + queryParameter;
        SchemaInfo schemaInfo = SchemaInfo.Companion.parse(routeIntent.getUrl());
        if (schemaInfo != null) {
            appId = schemaInfo.getAppId();
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://ironman/landing_page?has_intercepted=1&enter_from=1" + str);
        Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
        try {
            RouterService_extension.open(smartRouteBuildRoute, new OfgAppIdToken(ClientKey.MicroApp, appId));
        } catch (OfgException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min.lan15", "oprou1", "com/ss/android/ugc/aweme/openplatform_ofg_api/native_sdk/OfgException", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openRouter:RouterService#open occurred ofg exception! err=");
            sb.append(e2);
            ALog.i("LandingPageRouteInterceptor", StringBuilderCache.release(sb));
        }
        return true;
    }
}
