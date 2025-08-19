package com.ss.android.ugc.aweme.deeplink.route;

import X.C1271810j5k;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.caijing.sdk.biz.ccm.CJCcm;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class CJPayCcmDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C1271810j5k Companion = new Object() { // from class: X.0j5k
    };
    public static final Map<String, String> tagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("CJPay_CCM_HOME", "com.bytedance.caijing.sdk.biz.ccm.home.CcmHomeActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "CJPay_CCM_HOME";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return tagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0AzN
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "CJPay_CCM_HOME";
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
                bundle.putLong("start_time", SystemClock.elapsedRealtime());
                return bundle;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(null);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        safelyPutValue(linkedHashMap, "traffic_id", uri.getQueryParameter("traffic_id"));
        safelyPutValue(linkedHashMap, "city_code", uri.getQueryParameter("city_code"));
        safelyPutValue(linkedHashMap, "city_name", uri.getQueryParameter("city_name"));
        safelyPutValue(linkedHashMap, "source", uri.getQueryParameter("source"));
        safelyPutValue(linkedHashMap, "poster_position", uri.getQueryParameter("poster_position"));
        safelyPutValue(linkedHashMap, "assign_tab", uri.getQueryParameter("assign_tab"));
        safelyPutValue(linkedHashMap, "disable_cache", uri.getQueryParameter("disable_cache"));
        safelyPutValue(linkedHashMap, "origin_url", uri.toString());
        safelyPutValue(linkedHashMap, "target_page", "home");
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter, com.bytedance.router.route.IRouteAction
    public Object open(Context context, String str, Bundle bundle) {
        ThreadPoolHelper.getIOExecutor().execute(new Runnable() { // from class: X.0j5l
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CJCcm.INSTANCE.preloadBeforeRouter();
            }
        });
        return super.open(context, str, bundle);
    }
}
