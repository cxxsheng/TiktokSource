package com.ss.android.ugc.aweme.account.common;

import X.C0VUD;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.cert.CertServiceImpl;
import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class CertRouterInterceptor implements IInterceptor {
    public static final C0VUD Companion = new Object() { // from class: X.0VUD
    };

    @Override // com.bytedance.router.interceptor.IInterceptor
    public String getName() {
        return "CertRouterInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String path;
        Uri uri;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            path = uri.getPath();
        } else {
            path = null;
        }
        return TextUtils.equals(path, "/cert/verify");
    }

    private final Activity contextToActivity(Context context) {
        if (context == null) {
            CrashlyticsWrapper.catchException(new IllegalArgumentException("context is null, please contact to caihuangyu"));
            return null;
        }
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return contextToActivity(((ContextWrapper) context).getBaseContext());
        }
        AhaUtil.Companion companion = AhaUtil.Companion;
        if (companion.activity().LIZIZ() != null) {
            return companion.activity().LIZIZ();
        }
        CrashlyticsWrapper.catchException(new IllegalArgumentException("context can not cast to activity, please contact to caihuangyu"));
        return null;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(final Context context, RouteIntent routeIntent) {
        if (context != null && routeIntent != null) {
            Uri uri = routeIntent.getUri();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (queryParameterNames != null && (!queryParameterNames.isEmpty())) {
                for (String str : queryParameterNames) {
                    String queryParameter = uri.getQueryParameter(str);
                    if (queryParameter != null) {
                        linkedHashMap.put(str, queryParameter);
                    }
                }
            }
            linkedHashMap.put("use_new_api", "true");
            final boolean zAreEqual = Intrinsics.areEqual(linkedHashMap.get("ignore_result"), "true");
            CertServiceImpl.LJII().LJFF(contextToActivity(context), new HashMap<>(linkedHashMap), new IAwemeCert.H5CallbackProxy() { // from class: X.0V5a
                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.H5CallbackProxy
                public final void onH5Close(JSONObject data) {
                    Intrinsics.checkNotNullParameter(data, "data");
                    if (zAreEqual) {
                        return;
                    }
                    JSONObject jSONObjectOptJSONObject = data.optJSONObject("ext_data");
                    if (jSONObjectOptJSONObject != null) {
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("state");
                        String strOptString = data.optString("error_msg");
                        if (jSONObjectOptJSONObject2 != null) {
                            if (TextUtils.equals(strOptString, "certificate_success") && jSONObjectOptJSONObject2.optInt("living_detect_state", 0) == 1) {
                                return;
                            }
                            DmtToast.makeNeutralToast(context, "实名认证未通过").show();
                            return;
                        }
                    }
                    if (data.optInt("error_code", 0) == -10000) {
                        DmtToast.makeNeutralToast(context, "实名操作失败，请稍后重试").show();
                    }
                }
            }, new IAwemeCert.IWebEventCallbackProxy() { // from class: X.0VUC
                @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.IWebEventCallbackProxy
                public void onWebEvent(String str2, JSONObject jSONObject) {
                }
            });
            return true;
        }
        CrashlyticsWrapper.catchException(new IllegalArgumentException("context or intent is null, please contact to caihuangyu"));
        return false;
    }
}
