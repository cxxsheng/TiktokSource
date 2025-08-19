package com.ss.android.ugc.aweme.deeplink.route;

import X.C819300VyH;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class LoginDeeplinkRoute extends BaseDeeplinkRouter {
    public static final C819300VyH Companion = new Object() { // from class: X.0VyH
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsKt.mapOf(TuplesKt.to("direct_login", "com.ss.android.ugc.aweme.account.business.login.LoginDeeplinkActivity"), TuplesKt.to("main", "com.ss.android.ugc.aweme.splash.SplashActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "LoginDeeplinkRoute";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0VVk
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                if (AppMonitor.INSTANCE.isAppHot()) {
                    return "direct_login";
                }
                return "main";
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                Bundle bundle = new Bundle();
                Object obj = params.get("platform");
                if (!(obj instanceof String)) {
                    obj = null;
                }
                String str3 = "";
                if (obj == null) {
                    obj = "";
                }
                if (!Intrinsics.areEqual(obj, "lark")) {
                    str = "";
                } else {
                    str = "LARK_LOGIN";
                }
                bundle.putString("force_use_login_method", str);
                bundle.putInt("force_system_ui_color", 0);
                bundle.putBoolean("login_activity_without_anim", true);
                Object obj2 = params.get("authCode");
                if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
                    str3 = str2;
                }
                bundle.putString("login_auth_code", str3);
                if (Intrinsics.areEqual(tag, "main")) {
                    bundle.putString("from_deeplink_uri", "//deeplink/login_page");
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
        safelyPutValue(linkedHashMap, "authCode", uri.getQueryParameter("authCode"));
        safelyPutValue(linkedHashMap, "platform", uri.getQueryParameter("platform"));
        return linkedHashMap;
    }
}
