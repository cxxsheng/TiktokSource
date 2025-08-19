package com.ss.android.ugc.aweme.miniapp.hostmethod.open;

import android.app.Activity;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.ss.android.ugc.aweme.miniapp_api.listener.OpenPlatformMethodListener;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class AuthImMessageMethod extends BdpHostMethod {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public AuthImMessageMethod() {
        super("authImMessage");
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethod
    public final void callAsync(BdpHostMethodParams params, final BdpHostMethodCallback callback) throws JSONException {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strOptString = params.getParams().optString("openId");
        Object appContext = params.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "getAppContext(...)");
        String appId = ((BdpAppContext) appContext).getAppInfo().getAppId();
        if (appId == null || appId.length() != 0) {
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() != 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.putOpt("clientKey", appId);
                jSONObject.putOpt("openId", strOptString);
                OpenPlatformMethodManager openPlatformMethodManager = OpenPlatformMethodManager.INSTANCE;
                Activity activity = params.getActivity();
                Intrinsics.checkNotNullExpressionValue(activity, "getActivity(...)");
                OpenPlatformMethodManager.LIZ(openPlatformMethodManager, activity, jSONObject, new OpenPlatformMethodListener() { // from class: com.ss.android.ugc.aweme.miniapp.hostmethod.open.AuthImMessageMethod.callAsync.1
                    @Override // com.ss.android.ugc.aweme.miniapp_api.listener.OpenPlatformMethodListener
                    public final void onResult(boolean z, int i, String str, JSONObject jSONObject2) throws JSONException {
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        jSONObject2.putOpt("openErrCode", Integer.valueOf(i));
                        if (str == null) {
                            str = "";
                        }
                        jSONObject2.putOpt("openErrMsg", str);
                        if (z) {
                            callback.onResponse(BdpHostMethodResult.Builder.createOk(jSONObject2).build());
                        } else {
                            callback.onResponse(BdpHostMethodResult.Builder.createFail(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2), jSONObject2).build());
                        }
                    }
                });
                return;
            }
        }
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.putOpt("openErrCode", 20002);
        jSONObject2.putOpt("openErrMsg", "params error");
        callback.onResponse(BdpHostMethodResult.Builder.createFail(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)).build());
    }
}
