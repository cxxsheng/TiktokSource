package com.ss.android.ugc.aweme.deeplink.route;

import X.C1700620uFN;
import X.C1B2T;
import X.C1BQP;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import com.ss.android.ugc.aweme.playlet.experiment.PlayletCenterFeedColumnExp;
import com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PlayletCenterDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C1B2T Companion = new Object() { // from class: X.1B2T
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsKt.mapOf(TuplesKt.to("stream", "com.ss.android.ugc.aweme.playlet.center.activity.PlayletCenterActivity"), TuplesKt.to("cinema", "com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "playlet_center";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.1B2S
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                boolean z;
                Intrinsics.checkNotNullParameter(params, "params");
                String strLIZ = DeeplinkUtilsKt.LIZ(params, "previous_page");
                if (strLIZ == null) {
                    strLIZ = "";
                }
                boolean zAreEqual = Intrinsics.areEqual(DeeplinkUtilsKt.LIZ(params, "intent_key_from_playlet_custom_push"), ProfileManager.VERSION);
                if (!TextUtils.equals(strLIZ, "incentive_task_page") && !zAreEqual) {
                    z = false;
                } else {
                    z = true;
                }
                if (params.containsKey("type")) {
                    String strLIZ2 = DeeplinkUtilsKt.LIZ(params, "type");
                    if (strLIZ2 == null) {
                        return "";
                    }
                    return strLIZ2;
                }
                if (!z && PlayletCenterFeedColumnExp.LIZIZ()) {
                    return "cinema";
                }
                return "stream";
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                Bundle bundle = new Bundle();
                String strLIZ = DeeplinkUtilsKt.LIZ(params, "previous_page");
                if (strLIZ != null) {
                    DeeplinkUtilsKt.put(bundle, "previous_page", strLIZ);
                }
                String strLIZ2 = DeeplinkUtilsKt.LIZ(params, "from");
                if (strLIZ2 != null) {
                    DeeplinkUtilsKt.put(bundle, "from", strLIZ2);
                }
                String strLIZ3 = DeeplinkUtilsKt.LIZ(params, "aweme_id_list");
                if (strLIZ3 != null) {
                    DeeplinkUtilsKt.put(bundle, "aweme_id_list", strLIZ3);
                }
                String strLIZ4 = DeeplinkUtilsKt.LIZ(params, "aid_list");
                if (strLIZ4 != null) {
                    DeeplinkUtilsKt.put(bundle, "aweme_id_list", strLIZ4);
                }
                String strLIZ5 = DeeplinkUtilsKt.LIZ(params, "search_log_extra");
                if (strLIZ5 != null) {
                    DeeplinkUtilsKt.put(bundle, "search_log_extra", strLIZ5);
                }
                String strLIZ6 = DeeplinkUtilsKt.LIZ(params, "transfer_params");
                if (strLIZ6 != null) {
                    DeeplinkUtilsKt.put(bundle, "transfer_params", strLIZ6);
                }
                String strLIZ7 = DeeplinkUtilsKt.LIZ(params, "biz_param");
                if (strLIZ7 != null) {
                    DeeplinkUtilsKt.put(bundle, "biz_param", strLIZ7);
                }
                String strLIZ8 = DeeplinkUtilsKt.LIZ(params, "with_sky_view_open");
                if (strLIZ8 != null && strLIZ8.length() > 0) {
                    DeeplinkUtilsKt.put(bundle, "with_sky_view_open", strLIZ8);
                }
                String strLIZ9 = DeeplinkUtilsKt.LIZ(params, "install_name");
                if (strLIZ9 != null) {
                    DeeplinkUtilsKt.put(bundle, "install_name", strLIZ9);
                }
                String strLIZ10 = DeeplinkUtilsKt.LIZ(params, "enter_method");
                if (strLIZ10 != null) {
                    DeeplinkUtilsKt.put(bundle, "enter_method", strLIZ10);
                }
                String strLIZ11 = DeeplinkUtilsKt.LIZ(params, "force_insert_source");
                if (strLIZ11 != null) {
                    DeeplinkUtilsKt.put(bundle, "force_insert_source", strLIZ11);
                }
                String strLIZ12 = DeeplinkUtilsKt.LIZ(params, "type");
                if (strLIZ12 != null) {
                    DeeplinkUtilsKt.put(bundle, "type", strLIZ12);
                }
                String strLIZ13 = DeeplinkUtilsKt.LIZ(params, "intent_key_from_playlet_custom_push");
                if (strLIZ13 != null) {
                    DeeplinkUtilsKt.put(bundle, "intent_key_from_playlet_custom_push", strLIZ13);
                }
                String strLIZ14 = DeeplinkUtilsKt.LIZ(params, "intent_key_playlet_custom_push_landing_param");
                if (strLIZ14 != null) {
                    DeeplinkUtilsKt.put(bundle, "intent_key_playlet_custom_push_landing_param", strLIZ14);
                }
                return bundle;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        safelyPutValue(linkedHashMap, "previous_page", uri.getQueryParameter("previous_page"));
        safelyPutValue(linkedHashMap, "from", uri.getQueryParameter("from"));
        safelyPutValue(linkedHashMap, "aweme_id_list", uri.getQueryParameter("aweme_id_list"));
        safelyPutValue(linkedHashMap, "log_params", uri.getQueryParameter("log_params"));
        safelyPutValue(linkedHashMap, "transfer_params", uri.getQueryParameter("transfer_params"));
        safelyPutValue(linkedHashMap, "biz_param", uri.getQueryParameter("biz_param"));
        String queryParameter = uri.getQueryParameter("with_sky_view_open");
        if (queryParameter == null) {
            queryParameter = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        safelyPutValue(linkedHashMap, "with_sky_view_open", queryParameter);
        String queryParameter2 = uri.getQueryParameter("install_name");
        if (queryParameter2 == null) {
            queryParameter2 = "";
        }
        safelyPutValue(linkedHashMap, "install_name", queryParameter2);
        safelyPutValue(linkedHashMap, "enter_method", uri.getQueryParameter("enter_method"));
        safelyPutValue(linkedHashMap, "force_insert_source", uri.getQueryParameter("force_insert_source"));
        safelyPutValue(linkedHashMap, "intent_key_from_playlet_custom_push", uri.getQueryParameter("intent_key_from_playlet_custom_push"));
        safelyPutValue(linkedHashMap, "intent_key_playlet_custom_push_landing_param", uri.getQueryParameter("intent_key_playlet_custom_push_landing_param"));
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Intent buildIntent(String url, Map<String, ? extends Object> paramsMap, Context context) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Intent intentINVOKESPECIAL_com_ss_android_ugc_aweme_deeplink_route_PlayletCenterDeeplinkRoute_com_ss_android_ugc_aweme_lancet_BaseDeeplinkRouterLancet_buildIntentLancet = INVOKESPECIAL_com_ss_android_ugc_aweme_deeplink_route_PlayletCenterDeeplinkRoute_com_ss_android_ugc_aweme_lancet_BaseDeeplinkRouterLancet_buildIntentLancet(this, url, paramsMap, context);
        if (intentINVOKESPECIAL_com_ss_android_ugc_aweme_deeplink_route_PlayletCenterDeeplinkRoute_com_ss_android_ugc_aweme_lancet_BaseDeeplinkRouterLancet_buildIntentLancet != null) {
            intentINVOKESPECIAL_com_ss_android_ugc_aweme_deeplink_route_PlayletCenterDeeplinkRoute_com_ss_android_ugc_aweme_lancet_BaseDeeplinkRouterLancet_buildIntentLancet.addFlags(268435456);
        }
        return intentINVOKESPECIAL_com_ss_android_ugc_aweme_deeplink_route_PlayletCenterDeeplinkRoute_com_ss_android_ugc_aweme_lancet_BaseDeeplinkRouterLancet_buildIntentLancet;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        String str2;
        IPlayletCinemaService.LIZ.getClass();
        IPlayletCinemaService iPlayletCinemaServiceLIZ = C1700620uFN.LIZ();
        if (PlayletCenterFeedColumnExp.LIZIZ()) {
            str2 = "playlet_center_page_cinema";
        } else {
            str2 = "playlet_center_page_stream";
        }
        iPlayletCinemaServiceLIZ.startPerformanceMonitor(str2);
        return super.open(context, str, bundle);
    }

    public static Intent INVOKESPECIAL_com_ss_android_ugc_aweme_deeplink_route_PlayletCenterDeeplinkRoute_com_ss_android_ugc_aweme_lancet_BaseDeeplinkRouterLancet_buildIntentLancet(BaseDeeplinkRouter baseDeeplinkRouter, String str, Map map, Context context) {
        Intent intentBuildIntent = super.buildIntent(str, map, context);
        try {
            C1BQP.LJIIJ(intentBuildIntent, Uri.parse(str), "BaseDeeplinkRouter_");
            return intentBuildIntent;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.dee.rou.PlayletCenterDeeplinkRoute", "INVOKESPECIAL_com_ss_android_ugc_aweme_deeplink_route_PlayletCenterDeeplinkRoute_com_ss_android_ugc_aweme_lancet_BaseDeeplinkRouterLancet_buildIntentLancet", "java/lang/Throwable", ProfileManager.VERSION);
            return intentBuildIntent;
        }
    }
}
