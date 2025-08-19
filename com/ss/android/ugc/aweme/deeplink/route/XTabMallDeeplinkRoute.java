package com.ss.android.ugc.aweme.deeplink.route;

import X.C1027220cjF;
import X.C1BT2;
import X.C1BT3;
import X.C2249811Cuu;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.shopping.api.event.RouteToHomepageMallEvent;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.service.router.RouterServiceKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import com.ss.android.ugc.aweme.main.BaseMainPageExperimentHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExt_androidKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class XTabMallDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C2249811Cuu Companion = new Object() { // from class: X.1Cuu
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("mainActivity", "com.ss.android.ugc.aweme.main.MainActivity"));
    public Bundle curBundle;

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "mainActivity";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0fM7
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "mainActivity";
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                Bundle bundle = new Bundle();
                String strLIZ = DeeplinkUtilsKt.LIZ(params, "routerParams");
                if (strLIZ == null) {
                    strLIZ = "";
                }
                String strLIZ2 = DeeplinkUtilsKt.LIZ(params, "enter_from");
                if (strLIZ2 == null) {
                    strLIZ2 = "";
                }
                String strLIZ3 = DeeplinkUtilsKt.LIZ(params, "enter_method");
                if (strLIZ3 == null) {
                    strLIZ3 = "mall_xtab_deeplink_default";
                }
                String strLIZ4 = DeeplinkUtilsKt.LIZ(params, "recovery_target");
                if (strLIZ4 == null) {
                    strLIZ4 = "";
                }
                String strLIZ5 = DeeplinkUtilsKt.LIZ(params, "recovery_target_params");
                if (strLIZ5 == null) {
                    strLIZ5 = "";
                }
                String strLIZ6 = DeeplinkUtilsKt.LIZ(params, "small_window_room_path");
                if (strLIZ6 == null) {
                    strLIZ6 = "";
                }
                bundle.putString("com.ss.android.ugc.aweme.intent.extra.EXTRA_AWEME_PUSH_TAB", "MALL");
                String strLIZ7 = DeeplinkUtilsKt.LIZ(params, "schema");
                if (strLIZ7 == null) {
                    strLIZ7 = "";
                }
                bundle.putString("schema", strLIZ7);
                bundle.putString("routerParams", strLIZ);
                bundle.putString("enter_from", strLIZ2);
                bundle.putString("enter_method", strLIZ3);
                if (strLIZ4.length() > 0) {
                    bundle.putString("recovery_target", strLIZ4);
                }
                if (strLIZ5.length() > 0) {
                    bundle.putString("recovery_target_params", strLIZ5);
                }
                if (strLIZ6.length() > 0) {
                    bundle.putString("small_window_room_path", strLIZ6);
                }
                return bundle;
            }
        };
    }

    private final void reportMallRouteEvent(final Uri uri) {
        ThreadPoolHelper.getIOExecutor().submit(new Runnable() { // from class: X.0NGC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                TrackerAttributionWrapper.mobClickHelperOnEventV3("open_mall_by_deep_link", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("schema", uri.toString()), TuplesKt.to("gd_label", RouterServiceKt.getQueryParameterSafely(uri, "gd_label"))), "com.ss.android.ugc.aweme.deeplink.route.XTabMallDeeplinkRoute", "com.ss.android.ugc.aweme.deeplink.route.XTabMallDeeplinkRoute$reportMallRouteEvent$1", "run", "()V", "0");
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        reportMallRouteEvent(uri);
        reportShareReflowSuccessEvent(uri);
        String queryParameter = uri.getQueryParameter("enter_from");
        String queryParameter2 = uri.getQueryParameter("enter_method");
        if (TextUtils.equals(queryParameter, "video_feed_tomall")) {
            queryParameter2 = "click_trans_tab";
        }
        C1BT3 c1bt3 = C1BT2.LIZ;
        if (queryParameter2 == null) {
            queryParameter2 = "landing";
        }
        C1BT2.LIZ.LJFF(queryParameter, queryParameter2);
        Map<String, Object> mapHandleDefaultSchema = handleDefaultSchema(uri);
        CommerceService.createICommerceServicebyMonsterPlugin(false).onMallRouterHandle(this.curBundle, mapHandleDefaultSchema);
        return mapHandleDefaultSchema;
    }

    private final Map<String, Object> handleDefaultSchema(Uri uri) {
        Map<String, Object> mapHandleMallSchema;
        ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
        if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null && (mapHandleMallSchema = iCommerceServiceCreateICommerceServicebyMonsterPlugin.handleMallSchema(uri)) != null && !mapHandleMallSchema.isEmpty()) {
            return mapHandleMallSchema;
        }
        Object queryParameter = uri.getQueryParameter("enter_from");
        Object queryParameter2 = uri.getQueryParameter("enter_method");
        Map<String, Object> linkedHashMap = new LinkedHashMap<>();
        safelyPutValue(linkedHashMap, "schema", uri.toString());
        safelyPutValue(linkedHashMap, "routerParams", uri.getQuery());
        safelyPutValue(linkedHashMap, "enter_from", queryParameter);
        safelyPutValue(linkedHashMap, "enter_method", queryParameter2);
        String queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uri, "recovery_target");
        LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely)) {
            safelyPutValue(linkedHashMap, "recovery_target", queryParameterSafely);
        }
        String queryParameterSafely2 = RouterServiceKt.getQueryParameterSafely(uri, "recovery_target_params");
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely2)) {
            safelyPutValue(linkedHashMap, "recovery_target_params", queryParameterSafely2);
        }
        String queryParameterSafely3 = RouterServiceKt.getQueryParameterSafely(uri, "small_window_room_path");
        if (loaderUtil.isNotNullOrEmpty(queryParameterSafely3)) {
            safelyPutValue(linkedHashMap, "small_window_room_path", queryParameterSafely3);
        }
        return linkedHashMap;
    }

    private final void reportShareReflowSuccessEvent(Uri uri) {
        String strOptString;
        JSONObject jSONObjectOrNull;
        String strOptString2;
        JSONObject jSONObjectOrNull2;
        if (Intrinsics.areEqual(uri.getQueryParameter("schema_type"), "60")) {
            String queryParameter = uri.getQueryParameter("activity_info");
            if (queryParameter == null || (jSONObjectOrNull = StringExt_androidKt.toJSONObjectOrNull(queryParameter)) == null || (strOptString2 = jSONObjectOrNull.optString("ecom_share_track_params")) == null || (jSONObjectOrNull2 = StringExt_androidKt.toJSONObjectOrNull(strOptString2)) == null || (strOptString = jSONObjectOrNull2.optString("share_object")) == null) {
                strOptString = "";
            }
            if (Intrinsics.areEqual(strOptString, "qr_code")) {
                C1027220cjF.LIZIZ().getShareService().LJIL(60, uri.toString(), null);
            }
        }
    }

    private final Uri handleSchema(String str, Uri uri) {
        int intValue;
        JSONObject jSONObject;
        String strOptString;
        String queryParameter;
        JSONObject jSONObjectOptJSONObject;
        try {
            intValue = ABManager.getInstance().getIntValue(true, "iesec_order_openschema_use_btm", 31744, 1);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.ab.BtmAddSourceTokenConfig", "getBtmAddSourceTokenConfig", "java/lang/Exception", ProfileManager.VERSION);
            intValue = 1;
        }
        if (intValue == 1) {
            JSONObject jSONObject2 = null;
            if (str != null) {
                try {
                    jSONObject = new JSONObject(str);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.dee.rou.xta", "hsc", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else {
                jSONObject = null;
            }
            if (jSONObject == null || (strOptString = jSONObject.optString("btm")) == null) {
                strOptString = "";
            }
            if (jSONObject != null && (jSONObjectOptJSONObject = jSONObject.optJSONObject("bcm")) != null) {
                jSONObject2 = jSONObjectOptJSONObject;
            } else if (uri != null && (queryParameter = uri.getQueryParameter("bcm")) != null) {
                jSONObject2 = new JSONObject(queryParameter);
            }
            return getSchemaWithBtmSourceToken(uri, strOptString, jSONObject2);
        }
        return uri;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final android.net.Uri constructDeliveryMonitorUri(java.lang.String r14, int r15) {
        /*
            r13 = this;
            java.lang.String r4 = "delivery_session_id"
            r5 = 0
            if (r14 != 0) goto L6
            return r5
        L6:
            com.bytedance.ies.ugc.appcontext.AppMonitor r1 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE     // Catch: java.lang.Throwable -> L73
            boolean r0 = r1.isColdLaunch()     // Catch: java.lang.Throwable -> L73
            r3 = 1
            if (r0 == 0) goto L11
            r10 = 1
            goto L12
        L11:
            r10 = 2
        L12:
            long r11 = r1.getLastTimeEnterForeground()     // Catch: java.lang.Throwable -> L73
            android.net.Uri r8 = android.net.Uri.parse(r14)     // Catch: java.lang.Throwable -> L73
            java.lang.String r2 = r8.getQueryParameter(r4)     // Catch: java.lang.Throwable -> L73
            r1 = 0
            if (r2 == 0) goto L29
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L73
            if (r0 != 0) goto L2b
            r0 = 1
            goto L2c
        L29:
            r2 = r5
            goto L2e
        L2b:
            r0 = 0
        L2c:
            if (r0 == 0) goto L29
        L2e:
            if (r2 != 0) goto L3e
            java.util.UUID r0 = java.util.UUID.randomUUID()     // Catch: java.lang.Throwable -> L73
            java.lang.String r7 = r0.toString()     // Catch: java.lang.Throwable -> L73
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)     // Catch: java.lang.Throwable -> L73
            goto L3f
        L3e:
            r7 = r2
        L3f:
            if (r2 == 0) goto L48
            int r0 = r2.length()     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L48
            r3 = 0
        L48:
            if (r3 == 0) goto L56
            android.net.Uri$Builder r0 = r8.buildUpon()     // Catch: java.lang.Throwable -> L73
            android.net.Uri$Builder r0 = r0.appendQueryParameter(r4, r7)     // Catch: java.lang.Throwable -> L73
            android.net.Uri r8 = r0.build()     // Catch: java.lang.Throwable -> L73
        L56:
            com.bytedance.android.shopping.api.mall.IECNativeHomeService r0 = com.bytedance.android.shopping.mall.impl.IECNativeMallHomePageServiceImpl.LJIILJJIL()     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L69
            com.bytedance.android.shopping.mall.homepage.pagecard.monitor.MallDeliveryMonitor r6 = r0.LJ()     // Catch: java.lang.Throwable -> L73
            if (r6 == 0) goto L69
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.lang.Throwable -> L73
            r9 = r15
            r6.LJII(r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L73
        L69:
            com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService.createICommerceServicebyMonsterPlugin(r1)     // Catch: java.lang.Throwable -> L73
            if (r0 == 0) goto L72
            r0.handleMallDrainagePreload(r14)     // Catch: java.lang.Throwable -> L73
        L72:
            return r8
        L73:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.dee.rou.xta"
            java.lang.String r2 = "con6del6mouri"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.deeplink.route.XTabMallDeeplinkRoute.constructDeliveryMonitorUri(java.lang.String, int):android.net.Uri");
    }

    private final Uri getSchemaWithBtmSourceToken(Uri uri, String str, JSONObject jSONObject) {
        Uri.Builder builderBuildUpon;
        BcmParams bcmParamsFromJSON;
        try {
            if (LoaderUtil.INSTANCE.isNotNullOrEmpty(str)) {
                if (uri != null) {
                    builderBuildUpon = uri.buildUpon();
                } else {
                    builderBuildUpon = null;
                }
                if (jSONObject == null) {
                    bcmParamsFromJSON = null;
                } else {
                    bcmParamsFromJSON = BcmParams.Companion.fromJSON(jSONObject);
                }
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                PageFinder pageFinderVia = PageFinder.via(btmSDK.getCurrentResumedPage());
                Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                String strCreateJumpSourceBtmToken = btmSDK.createJumpSourceBtmToken(str, pageFinderVia, bcmParamsFromJSON);
                if (strCreateJumpSourceBtmToken != null && builderBuildUpon != null) {
                    builderBuildUpon.appendQueryParameter("source_btm_token", strCreateJumpSourceBtmToken);
                }
                if (builderBuildUpon == null) {
                    return null;
                }
                return builderBuildUpon.build();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.xta", "getSchemaWithBtmSourceToken", "java/lang/Exception", ProfileManager.VERSION);
        }
        return uri;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(Context context, String str, Bundle bundle) {
        Uri uriConstructDeliveryMonitorUri;
        if (str == null) {
            return super.getIntent(context, str, bundle);
        }
        CommerceService.createICommerceServicebyMonsterPlugin(false).mallAddSchemaTimeLister(bundle, str);
        if (C1027220cjF.LIZIZ().enableRouteToMallEvent()) {
            EventBusWrapper.post(new RouteToHomepageMallEvent(str));
        }
        try {
            uriConstructDeliveryMonitorUri = constructDeliveryMonitorUri(str, 1);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.rou.xta", "gint2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (uriConstructDeliveryMonitorUri == null) {
            Result.m1866constructorimpl(Unit.INSTANCE);
            return super.getIntent(context, str, bundle);
        }
        return super.getIntent(context, uriConstructDeliveryMonitorUri.toString(), bundle);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        String queryParameter;
        String queryParameter2;
        String queryParameterSafely;
        this.curBundle = bundle;
        if (str == null) {
            return super.open(context, str, bundle);
        }
        boolean z = false;
        try {
            Uri uriConstructDeliveryMonitorUri = constructDeliveryMonitorUri(str, 0);
            if (uriConstructDeliveryMonitorUri == null) {
                uriConstructDeliveryMonitorUri = Uri.parse(str);
            }
            String str2 = "";
            if (uriConstructDeliveryMonitorUri == null || (queryParameter = uriConstructDeliveryMonitorUri.getQueryParameter("btm_params")) == null) {
                queryParameter = "";
            }
            if (uriConstructDeliveryMonitorUri == null || (queryParameter2 = uriConstructDeliveryMonitorUri.getQueryParameter("source_btm_token")) == null) {
                queryParameter2 = "";
            }
            LoaderUtil loaderUtil = LoaderUtil.INSTANCE;
            if (loaderUtil.isNotNullOrEmpty(queryParameter)) {
                if (queryParameter2.length() == 0) {
                    z = true;
                }
                if (z) {
                    uriConstructDeliveryMonitorUri = handleSchema(queryParameter, uriConstructDeliveryMonitorUri);
                }
            }
            if (uriConstructDeliveryMonitorUri != null && (queryParameterSafely = RouterServiceKt.getQueryParameterSafely(uriConstructDeliveryMonitorUri, "guide_popup_scene")) != null) {
                str2 = queryParameterSafely;
            }
            if (loaderUtil.isNotNullOrEmpty(str2) && BaseMainPageExperimentHelper.LJ() && C1027220cjF.LIZIZ().showMallTeachPopupWindow(str2, str)) {
                return Boolean.FALSE;
            }
            if (C1027220cjF.LIZIZ().enableRouteToMallEvent()) {
                EventBusWrapper.post(new RouteToHomepageMallEvent(str));
            }
            return super.open(context, String.valueOf(uriConstructDeliveryMonitorUri), bundle);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.xta", "op", "java/lang/Exception", ProfileManager.VERSION);
            return super.open(context, str, bundle);
        }
    }
}
