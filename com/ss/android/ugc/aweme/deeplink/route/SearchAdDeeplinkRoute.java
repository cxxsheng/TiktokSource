package com.ss.android.ugc.aweme.deeplink.route;

import X.AbstractC1270940j4L;
import X.C01HM;
import X.C01HN;
import X.C1119660f8L;
import X.C1271430j58;
import X.C333801Bd;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.search.ISearchService;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class SearchAdDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C1119660f8L Companion = new Object() { // from class: X.0f8L
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsKt.mapOf(TuplesKt.to("search", "com.ss.android.ugc.aweme.search.activity.SearchResultActivity"), TuplesKt.to("homepage", "com.ss.android.ugc.aweme.main.MainActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "homepage";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        return super.parseParamsFromUri(uri);
    }

    private final boolean matchUriRules(Uri uri) {
        Map<String, List<String>> mapLIZ;
        C01HM c01hm = C01HN.LIZ;
        if (c01hm == null || (mapLIZ = c01hm.LIZ()) == null || mapLIZ.isEmpty()) {
            return true;
        }
        for (Map.Entry<String, List<String>> entry : mapLIZ.entrySet()) {
            String key = entry.getKey();
            List<String> value = entry.getValue();
            String queryParameter = uri.getQueryParameter(key);
            Iterator<String> it = value.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(queryParameter, it.next())) {
                    return true;
                }
            }
        }
        return false;
    }

    private final Intent getHomepageIntent(Context context, Uri uri) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.authority("aweme");
        builderBuildUpon.path("/push_detail");
        builderBuildUpon.clearQuery();
        for (String str : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str, "search_keyword") && !Intrinsics.areEqual(str, "search_ctr_value")) {
                builderBuildUpon.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        C1271430j58 c1271430j58 = new C1271430j58();
        if (context != null) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_AdsCommandLancet_buildIntent((AbstractC1270940j4L) c1271430j58, context, uri, "aweme", "/push_detail", "", false);
        }
        return null;
    }

    private final Intent getIntent(Context context, String str) throws NumberFormatException {
        boolean z;
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("search_keyword");
        double d = 0.0d;
        try {
            String queryParameter2 = uri.getQueryParameter("search_ctr_value");
            if (queryParameter2 != null) {
                d = Double.parseDouble(queryParameter2);
            }
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.sea47", "gint2", "java/lang/NumberFormatException", ProfileManager.VERSION);
        }
        double d2 = C333801Bd.LIZ;
        if (d2 == -1.0d) {
            z = true;
        } else {
            z = false;
        }
        if (!z && queryParameter != null && d >= d2) {
            Intrinsics.checkNotNull(uri);
            if (matchUriRules(uri)) {
                return getSearchIntent(context, queryParameter, str);
            }
        }
        Intrinsics.checkNotNull(uri);
        return getHomepageIntent(context, uri);
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.ICustomIntentRoute
    public Intent getIntent(Context context, String str, Bundle bundle) {
        try {
            return getIntent(context, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.sea47", "gint2", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        boolean z;
        if (context != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, getIntent(context, str));
                z = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.sea47", "op", "java/lang/Exception", ProfileManager.VERSION);
                z = false;
            }
        } else {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    private final Intent getSearchIntent(Context context, String str, String str2) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("search_ad_deeplink", str2);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dee.rou.sea47", "gseaint2", "java/lang/Exception", ProfileManager.VERSION);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
        }
        Uri.Builder builderAppendQueryParameter = Uri.parse("aweme://search").buildUpon().appendQueryParameter("keyword", str).appendQueryParameter("enter_from", "search_toufang").appendQueryParameter("search_style", LiveAudienceAvatarConfig.DEFAULT).appendQueryParameter("search_from", "search_toufang").appendQueryParameter("needBack2Origin", ProfileManager.VERSION).appendQueryParameter("penetrate_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (context == null) {
            return null;
        }
        ISearchService iSearchServiceLIZ = ISearchService.Companion.LIZ(ISearchService.LIZ);
        Uri uriBuild = builderAppendQueryParameter.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return iSearchServiceLIZ.LLLIIIL(context, uriBuild);
    }
}
