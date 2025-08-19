package com.ss.android.ugc.aweme.deeplink.route;

import X.C284990AzW;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.env.api.EnvConfig;
import com.bytedance.env.api.EnvType;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter;
import com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2;
import com.ss.android.ugc.aweme.deeplink.IntentWriteProxy;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class NetworkConfigDeepLinkRoute extends BaseDeeplinkRouter {
    public static final C284990AzW Companion = new Object() { // from class: X.0AzW
    };
    public static final Map<String, String> sTagMap = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("home", "com.ss.android.ugc.aweme.main.MainActivity"));

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public String getDefaultTag() {
        return "NetworkConfigDeepLinkRoute";
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, String> getAllTags() {
        return sTagMap;
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    /* renamed from: getHandler */
    public DeeplinkHandlerV2 mo820getHandler() {
        return new DeeplinkHandlerV2() { // from class: X.0B0r
            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final boolean checkSafety(Uri uri, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(params, "params");
                return true;
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final String selectTag(Context context, Map<String, ? extends Object> params) {
                Intrinsics.checkNotNullParameter(params, "params");
                return "home";
            }

            @Override // com.ss.android.ugc.aweme.deeplink.DeeplinkHandlerV2
            public final Bundle buildExtra(Context context, Map<String, ? extends Object> params, String tag, IntentWriteProxy intentWriteProxy) {
                String str;
                String str2;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(intentWriteProxy, "intentWriteProxy");
                Object obj = params.get("enable_PPE_with_lane");
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (!TextUtils.isEmpty(str)) {
                    LocalTestApi localTestApi = (LocalTestApi) ServiceManager.get().getService(LocalTestApi.class);
                    EnvType envType = EnvType.PPE;
                    if (str == null) {
                        str = "prod";
                    }
                    localTestApi.updateEnvConfig(new EnvConfig(envType, str, false, new HashMap()), false);
                }
                Object obj2 = params.get("disable_CA");
                if (obj2 instanceof String) {
                    str2 = (String) obj2;
                } else {
                    str2 = null;
                }
                if (!TextUtils.isEmpty(str2)) {
                    Keva.getRepo("network_keva").storeBoolean("opaque_data_enabled", !Intrinsics.areEqual(str2, ProfileManager.VERSION));
                }
                return null;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.deeplink.BaseDeeplinkRouter
    public Map<String, Object> parseParamsFromUri(Uri uri) {
        if (uri == null) {
            return super.parseParamsFromUri(uri);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        safelyPutValue(linkedHashMap, "enable_PPE_with_lane", uri.getQueryParameter("enable_PPE_with_lane"));
        safelyPutValue(linkedHashMap, "enable_BOE", uri.getQueryParameter("enable_BOE"));
        safelyPutValue(linkedHashMap, "enable_PPE", uri.getQueryParameter("enable_PPE"));
        safelyPutValue(linkedHashMap, "disable_CA", uri.getQueryParameter("disable_CA"));
        return linkedHashMap;
    }
}
