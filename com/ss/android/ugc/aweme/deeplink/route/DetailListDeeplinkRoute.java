package com.ss.android.ugc.aweme.deeplink.route;

import X.C1271670j5W;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.app.experiment.DeeplinkFeedRequestOptimExperiment;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class DetailListDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C1271670j5W Companion = new Object() { // from class: X.0j5W
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsKt.mapOf(TuplesKt.to("detail", "com.ss.android.ugc.aweme.detail.ui.DetailActivity"), TuplesKt.to("main", "com.ss.android.ugc.aweme.splash.SplashActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "detail";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0j5C
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (!Intrinsics.areEqual("tuwen", params.get("host"))) {
                    if (!C1270020j2r.LIZ().LIZ) {
                        Activity activityLIZ = C800100VKb.LIZ(context);
                        if (activityLIZ != null && activityLIZ.isTaskRoot()) {
                            return "main";
                        }
                        return "detail";
                    }
                    return "main";
                }
                return "detail";
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                Bundle bundle = new Bundle();
                String strLIZ = DeeplinkUtilsKt.LIZ(params, "refer");
                String strLIZ2 = DeeplinkUtilsKt.LIZ(params, "from_token_type");
                String strLIZ3 = DeeplinkUtilsKt.LIZ(params, "gids");
                String strLIZ4 = DeeplinkUtilsKt.LIZ(params, "push_params");
                String strLIZ5 = DeeplinkUtilsKt.LIZ(params, "program_id");
                String strLIZ6 = DeeplinkUtilsKt.LIZ(params, "content_type");
                if (strLIZ == null || strLIZ.length() == 0) {
                    strLIZ = "web";
                }
                if (Intrinsics.areEqual(tag, "main")) {
                    Intent intent = intentWriteProxy.LIZ;
                    if (intent != null) {
                        intent.setFlags(335544320);
                    }
                    DeeplinkUtilsKt.put(bundle, "key_is_start_main_activity", Boolean.TRUE);
                } else if (Intrinsics.areEqual(tag, "detail")) {
                    if (!StringUtilsKt.isNonNullOrEmpty(strLIZ2)) {
                        strLIZ2 = strLIZ;
                    }
                    DeeplinkUtilsKt.put(bundle, "from_adsapp_activity", Boolean.TRUE);
                    DeeplinkUtilsKt.put(bundle, "refer", strLIZ2);
                    DeeplinkUtilsKt.put(bundle, "from_uid", DeeplinkUtilsKt.LIZ(params, "from_uid"));
                }
                if (StringUtilsKt.isNonNullOrEmpty(strLIZ3)) {
                    String strLIZ7 = DeeplinkUtilsKt.LIZ(params, "from");
                    if (StringUtilsKt.isNonNullOrEmpty(strLIZ7)) {
                        DeeplinkUtilsKt.put(bundle, "from_micro_app", strLIZ7);
                        DeeplinkUtilsKt.put(bundle, "refer", "mp_page");
                    }
                    DeeplinkUtilsKt.put(bundle, "ids", strLIZ3);
                    String strLIZ8 = DeeplinkUtilsKt.LIZ(params, "gd_label");
                    C025L.LIZ.getClass();
                    if (C025L.LIZ(strLIZ8)) {
                        Lazy lazy = DeeplinkFeedRequestOptimExperiment.LIZ;
                        Keva.getRepo("deeplink_feed_request_optim_vid").storeString("vid", (String) DeeplinkFeedRequestOptimExperiment.LIZ.getValue());
                        DeeplinkUtilsKt.put(bundle, "id", strLIZ3);
                        DeeplinkUtilsKt.put(bundle, "gd_label", strLIZ8);
                    }
                }
                if (StringUtilsKt.isNonNullOrEmpty(strLIZ4)) {
                    DeeplinkUtilsKt.put(bundle, "push_params", strLIZ4);
                }
                if (StringUtilsKt.isNonNullOrEmpty(strLIZ5)) {
                    DeeplinkUtilsKt.put(bundle, "program_id", strLIZ5);
                }
                if (StringUtilsKt.isNonNullOrEmpty(strLIZ6)) {
                    DeeplinkUtilsKt.put(bundle, "content_type", strLIZ6);
                }
                Object obj = params.get("event_back_value");
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
                Bundle bundle2 = (Bundle) obj;
                DeeplinkUtilsKt.put(bundle2, "enter_to", "detail");
                DeeplinkUtilsKt.put(bundle2, "name", "Refactor_DetailListCommand");
                DeeplinkUtilsKt.put(bundle2, "target", "unspecified");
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
        safelyPutValue(linkedHashMap, "label", uri.getQueryParameter("label"));
        safelyPutValue(linkedHashMap, "push_params", uri.getQueryParameter("push_params"));
        safelyPutValue(linkedHashMap, "gids", uri.getQueryParameter("gids"));
        safelyPutValue(linkedHashMap, "from_uid", uri.getQueryParameter("from_uid"));
        safelyPutValue(linkedHashMap, "from", uri.getQueryParameter("from"));
        return linkedHashMap;
    }
}
