package com.ss.android.ugc.aweme.hamlet.impl.router;

import X.C12QL;
import X.C12QP;
import X.C12R8;
import X.C12SM;
import X.C12SX;
import X.C405550FoU;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.bytedance.router.route.IRouteAction;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.hamlet.impl.router.HamletWorldRouter;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivityManager;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class HamletWorldRouter implements IRouteAction, IInterceptor {
    public static final C12SX Companion = new Object() { // from class: X.12SX
    };

    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "HamletWorldRouter";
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
        if (TextUtils.equals("hamlet_world", host)) {
            if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                path = uri.getPath();
            }
            if (TextUtils.equals("/play", path)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(final Context context, final RouteIntent routeIntent) throws JSONException {
        final String url;
        Intent extra;
        String bizData;
        Bundle extras = null;
        if (routeIntent != null) {
            url = routeIntent.getUrl();
        } else {
            url = null;
        }
        if (C12R8.LJIIL()) {
            LogUtil.LIZ("HamletWorldRouter", "onInterceptRoute, world is playing");
            final ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39(context, 474);
            if (url != null && url.length() != 0) {
                C12QL.LIZ("handleWorldLaunch", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("schema", url)), new VBridgeCallback() { // from class: X.0HQd
                    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                    public final void onTimeout() {
                        Lazy lazy = LogUtil.LIZ;
                        LogUtil.LIZIZ("CallFe", "handleWorldLaunch, onTimeout");
                        Function1<Boolean, Unit> function1 = aLambdaS923S0100000_39;
                        if (function1 != null) {
                            function1.invoke(Boolean.FALSE);
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                    public final void onSuccess(JSONObject jSONObject) {
                        Integer numValueOf;
                        boolean z;
                        if (jSONObject == null) {
                            numValueOf = null;
                        } else {
                            try {
                                numValueOf = Integer.valueOf(jSONObject.optInt(MiPushCommandMessage.KEY_RESULT_CODE));
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.CallFe$handleWorldLaunch$1", "osu", "java/lang/Throwable", ProfileManager.VERSION);
                                Lazy lazy = LogUtil.LIZ;
                                LogUtil.LIZIZ("CallFe", "handleWorldLaunch, onSuccess, error:" + th);
                                Function1<Boolean, Unit> function1 = aLambdaS923S0100000_39;
                                if (function1 != null) {
                                    function1.invoke(Boolean.FALSE);
                                    return;
                                }
                                return;
                            }
                        }
                        Lazy lazy2 = LogUtil.LIZ;
                        LogUtil.LIZ("CallFe", "handleWorldLaunch, onSuccess, resultCode:" + numValueOf);
                        Function1<Boolean, Unit> function12 = aLambdaS923S0100000_39;
                        if (function12 != null) {
                            if (numValueOf != null && numValueOf.intValue() == 0) {
                                z = true;
                            } else {
                                z = false;
                            }
                            function12.invoke(Boolean.valueOf(z));
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeCallback
                    public final void onFailed(int i, String str) {
                        Lazy lazy = LogUtil.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("handleWorldLaunch, onFailed, code:");
                        sb.append(i);
                        sb.append(", failMsg:");
                        sb.append(str);
                        LogUtil.LIZIZ("CallFe", StringBuilderCache.release(sb));
                        Function1<Boolean, Unit> function1 = aLambdaS923S0100000_39;
                        if (function1 != null) {
                            function1.invoke(Boolean.FALSE);
                        }
                    }
                });
                return true;
            }
            LogUtil.LIZIZ("CallFe", "handleWorldLaunch, schema invalid");
            aLambdaS923S0100000_39.invoke(Boolean.FALSE);
            return true;
        }
        WorldLaunchData.Companion.getClass();
        WorldLaunchData data = C12SM.LIZ(url);
        synchronized (C12QP.LIZ) {
            Intrinsics.checkNotNullParameter(data, "data");
            Map<String, Object> map = C12QP.LIZIZ;
            String worldId = data.getWorldId();
            if (worldId == null) {
                worldId = "";
            }
            map.put("world_id", worldId);
            String trackFrom = data.getTrackFrom();
            if (trackFrom == null) {
                trackFrom = "";
            }
            map.put("track_from", trackFrom);
            String trackDetail = data.getTrackDetail();
            if (trackDetail == null) {
                trackDetail = "";
            }
            map.put("track_detail", trackDetail);
            String str = "";
            try {
                bizData = data.getBizData();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ham.im.world.WorldCommonParams", "setRouterSchemaInfo", "java/lang/Throwable", ProfileManager.VERSION);
                LogUtil.LIZJ("WorldCommonParams", "setRouterSchemaInfo", th);
            }
            if (bizData != null) {
                String strOptString = new JSONObject(bizData).optString("enter_type");
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                str = strOptString;
                C12QP.LIZIZ.put("enter_type", str);
            } else {
                C12QP.LIZIZ.put("enter_type", str);
            }
        }
        WorldTechMonitor.startWorld();
        WorldTechMonitor.containerFlow(0L, "onInterceptRoute", null, null);
        if (!AccountProxyService.userService().isLogin()) {
            LogUtil.LIZLLL("HamletWorldRouter", "onInterceptRoute, not login, showLogin");
            AccountProxyService.showLogin(context, "", "hamlet", null, new AccountProxyService.OnLoginCallback() { // from class: X.12SK
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() throws JSONException {
                    Bundle extras2;
                    Intent extra2;
                    LogUtil.LIZLLL("HamletWorldRouter", "OnLoginCallback, onResultOK, start world");
                    HamletWorldRouter hamletWorldRouter = this.a;
                    Context context2 = context;
                    String str2 = url;
                    RouteIntent routeIntent2 = routeIntent;
                    if (routeIntent2 != null && (extra2 = routeIntent2.getExtra()) != null) {
                        extras2 = extra2.getExtras();
                    } else {
                        extras2 = null;
                    }
                    hamletWorldRouter.open(context2, str2, extras2);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    Lazy lazy = LogUtil.LIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("OnLoginCallback, onResultCancelled: ");
                    sb.append(bundle);
                    LogUtil.LIZLLL("HamletWorldRouter", StringBuilderCache.release(sb));
                    C12QO.LIZIZ(null, "Not login");
                }
            });
            return true;
        }
        LogUtil.LIZLLL("HamletWorldRouter", "onInterceptRoute, is login, start world");
        if (routeIntent != null && (extra = routeIntent.getExtra()) != null) {
            extras = extra.getExtras();
        }
        open(context, url, extras);
        return true;
    }

    @Override // com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) throws JSONException {
        boolean z;
        if (context == null) {
            LogUtil.LIZIZ("HamletWorldRouter", "open, context is null");
            WorldTechMonitor.monitorException("HamletWorldRouter_open", "context is null");
            return null;
        }
        WorldTechMonitor.containerFlow(0L, "RouterOpen", null, null);
        C12R8.LJIIIZ();
        Lazy lazy = LogUtil.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open, schema: ");
        sb.append(str);
        sb.append(", extra:");
        sb.append(bundle);
        sb.append(", context:");
        sb.append(context);
        LogUtil.LIZLLL("HamletWorldRouter", StringBuilderCache.release(sb));
        boolean z2 = WorldActivityManager.LJII;
        boolean zLJIIIIZZ = WorldActivityManager.LJIIIIZZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("open, activityRecycled: ");
        sb2.append(z2);
        sb2.append(", shouldRestoreActivity: ");
        sb2.append(zLJIIIIZZ);
        LogUtil.LIZ("HamletWorldRouter", StringBuilderCache.release(sb2));
        if (zLJIIIIZZ) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("open, shouldRestoreActivity, has menuState:");
            if (WorldActivityManager.LJI == null) {
                z = true;
            } else {
                z = false;
            }
            sb3.append(z);
            LogUtil.LJI("HamletWorldRouter", StringBuilderCache.release(sb3));
            JSONObject jSONObject = WorldActivityManager.LJI;
            if (jSONObject != null) {
                jSONObject.put("new_launch_schema", str);
            }
        }
        C405550FoU.LJ("open_world_ui", null);
        Intent intent = new Intent(context, (Class<?>) WorldActivity.class);
        if (!(context instanceof Activity)) {
            intent.addFlags(268435456);
        }
        intent.putExtra("launch_schema", str);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("shouldRestoreActivity=");
        sb4.append(zLJIIIIZZ);
        WorldTechMonitor.containerFlow(0L, "RouterStartWorld", StringBuilderCache.release(sb4), null);
        return null;
    }
}
