package com.ss.android.ugc.aweme.deeplink.route;

import X.C11KP;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttcjpaysdk.code.common.CJCodeCommon;
import com.bytedance.ttcjpaysdk.code.common.route.DefaultRouteInterceptor;
import com.bytedance.ttcjpaysdk.code.common.route.RouteInterceptor;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import com.ss.android.ugc.aweme.deeplink.route.CJCodePayDeeplinkRouter;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CJCodePayDeeplinkRouter extends BaseDeeplinkRouter {
    public static final C11KP Companion = new Object() { // from class: X.11KP
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsKt.mapOf(TuplesKt.to("/skm_main_page", "com.bytedance.ttcjpaysdk.code.skm.payee.view.CJSkmPayeeActivity"), TuplesKt.to("/skm_payment", "com.bytedance.ttcjpaysdk.code.skm.payer.view.CJSkmPayerActivity"), TuplesKt.to("/fkm", "com.bytedance.ttcjpaysdk.code.fkm.home.FkmHomeActivity"));
    public RouteInterceptor routeInterceptor;
    public final Lazy routeInterceptors$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(445));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0AzP
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                Object obj = params.get(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH);
                if (obj == null) {
                    obj = "";
                }
                if (Intrinsics.areEqual(obj, "/skm_main_page")) {
                    return "/skm_main_page";
                }
                if (Intrinsics.areEqual(obj, "/skm_payment")) {
                    return "/skm_payment";
                }
                if (Intrinsics.areEqual(obj, "/fkm")) {
                    return "/fkm";
                }
                return String.valueOf(obj);
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                Bundle bundle = new Bundle();
                for (Map.Entry<String, ? extends Object> entry : params.entrySet()) {
                    Object value = entry.getValue();
                    if (value != null) {
                        bundle.putString(entry.getKey(), value.toString());
                    }
                }
                if (!params.containsKey("route_from")) {
                    bundle.putString("route_from", "deep_link");
                }
                return bundle;
            }
        };
    }

    private final List<RouteInterceptor> getRouteInterceptors() {
        return (List) this.routeInterceptors$delegate.getValue();
    }

    private final RouteInterceptor getRouteInterceptor(String str) {
        for (RouteInterceptor routeInterceptor : getRouteInterceptors()) {
            if (CollectionsKt___CollectionsKt.contains(routeInterceptor.getInterceptPath(), str)) {
                return routeInterceptor;
            }
        }
        return new DefaultRouteInterceptor();
    }

    private final void stopFinishDeepLinkActivityBeforeIntercept(Context context) {
        ALog.i("CJCodePayDeeplinkRouter", "stopFinishDeepLinkActivityBeforeIntercept");
        if (DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(context) && CJCodeCommon.INSTANCE.stopDeepLinkActivityFinish()) {
            ALog.i("CJCodePayDeeplinkRouter", "stopFinishDeepLinkActivityBeforeIntercept context is DeepLinkHandlerActivity");
            DeepLinkServiceImpl.LIZ().stopFinishDeeplinkActivityAfterResume(context);
        }
    }

    public final void finishDeepLinkActivityAfterIntercept(Context context) {
        ALog.i("CJCodePayDeeplinkRouter", "finishDeepLinkActivityAfterIntercept");
        if (DeepLinkServiceImpl.LIZ().isDeeplinkHandlerActivity(context) && CJCodeCommon.INSTANCE.stopDeepLinkActivityFinish()) {
            ALog.i("CJCodePayDeeplinkRouter", "finishDeepLinkActivityAfterIntercept context is DeepLinkHandlerActivity");
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            ((Activity) context).finish();
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        String path;
        Set<String> queryParameterNames;
        if (uri != null) {
            path = uri.getPath();
        } else {
            path = null;
        }
        this.routeInterceptor = getRouteInterceptor(path);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("parseParamsFromUri: interceptor=");
        RouteInterceptor routeInterceptor = this.routeInterceptor;
        if (routeInterceptor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routeInterceptor");
            routeInterceptor = null;
        }
        sb.append(routeInterceptor);
        ALog.i("CJCodePayDeeplinkRouter", StringBuilderCache.release(sb));
        if (uri == null) {
            return new LinkedHashMap();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if ((!uri.isOpaque()) && (queryParameterNames = uri.getQueryParameterNames()) != null) {
            for (String str : queryParameterNames) {
                Intrinsics.checkNotNull(str);
                linkedHashMap.put(str, String.valueOf(uri.getQueryParameter(str)));
            }
        }
        String path2 = uri.getPath();
        if (path2 == null) {
            path2 = "";
        }
        linkedHashMap.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path2);
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        linkedHashMap.put("url", string);
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(final Context context, String str, Bundle bundle) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getIntent: context=");
        sb.append(context);
        sb.append(", url=");
        sb.append(str);
        sb.append(", extra=");
        sb.append(bundle);
        ALog.i("CJCodePayDeeplinkRouter", StringBuilderCache.release(sb));
        final Intent intent = super.getIntent(context, str, bundle);
        RouteInterceptor routeInterceptor = this.routeInterceptor;
        if (routeInterceptor == null) {
            Intrinsics.throwUninitializedPropertyAccessException("routeInterceptor");
            routeInterceptor = null;
        }
        if (!routeInterceptor.needIntercept()) {
            ALog.i("CJCodePayDeeplinkRouter", "getIntent: no need intercept");
            return intent;
        }
        stopFinishDeepLinkActivityBeforeIntercept(context);
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.11KN
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ALog.i("CJCodePayDeeplinkRouter", "getIntent: interceptRoute");
                RouteInterceptor routeInterceptor2 = this.routeInterceptor;
                if (routeInterceptor2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("routeInterceptor");
                    routeInterceptor2 = null;
                }
                final Context context2 = context;
                final Intent intent2 = intent;
                final CJCodePayDeeplinkRouter cJCodePayDeeplinkRouter = this;
                routeInterceptor2.interceptRoute(context2, intent2, new RouteInterceptor.InterceptCallback() { // from class: X.11KO
                    @Override // com.bytedance.ttcjpaysdk.code.common.route.RouteInterceptor.InterceptCallback
                    public final void onHandleResult(boolean z) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getIntent: onHandleResult: ");
                        sb2.append(z);
                        ALog.i("CJCodePayDeeplinkRouter", StringBuilderCache.release(sb2));
                        if (z) {
                            Activity currentActivity = ApplicationHolder.getCurrentActivity();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("getIntent: onHandleResult: curActivity=");
                            sb3.append(currentActivity);
                            ALog.i("CJCodePayDeeplinkRouter", StringBuilderCache.release(sb3));
                            if (currentActivity != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent2);
                            }
                        }
                        cJCodePayDeeplinkRouter.finishDeepLinkActivityAfterIntercept(context2);
                    }
                });
            }
        });
        return null;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open: url=");
        sb.append(str);
        ALog.i("CJCodePayDeeplinkRouter", StringBuilderCache.release(sb));
        if (bundle == null) {
            bundle = new Bundle();
        }
        bundle.putString("route_from", "smart_router");
        if (context != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, getIntent(context, str, bundle));
                z = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.cjc2", "op", "java/lang/Exception", ProfileManager.VERSION);
                z = false;
            }
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
