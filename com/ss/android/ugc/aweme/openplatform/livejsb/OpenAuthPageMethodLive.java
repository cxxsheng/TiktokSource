package com.ss.android.ugc.aweme.openplatform.livejsb;

import X.C2334631GKc;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.web.jsbridge.AuthClickCallBackWeb;
import kotlin.jvm.internal.ALambdaS1033S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class OpenAuthPageMethodLive extends BaseStatefulMethod<JSONObject, JSONObject> implements AuthClickCallBackWeb {
    public String mClientKey;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void onTerminate() {
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public void invoke(JSONObject params, CallContext context) {
        String host;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String str = "";
        if (TextUtils.isEmpty(context.getUrl())) {
            host = "";
        } else {
            host = Uri.parse(context.getUrl()).getHost();
        }
        this.mClientKey = JSONObjectProtectorUtils.getString(params, "client_key");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str2 = this.mClientKey;
        if (str2 == null) {
            str2 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str2);
        eventJsonBuilderNewBuilder.addValuePair("type", "live");
        eventJsonBuilderNewBuilder.addValuePair("web_url", context.getUrl());
        if (host != null) {
            str = host;
        }
        eventJsonBuilderNewBuilder.addValuePair("host", str);
        TerminalMonitor.monitorStatusRate("open_jsb_jumpOpenAuthPage_invoke", 0, eventJsonBuilderNewBuilder.build());
        Bundle bundle = new Bundle();
        C2334631GKc c2334631GKc = C2334631GKc.LIZ;
        ALambdaS1033S0100000_51 aLambdaS1033S0100000_51 = new ALambdaS1033S0100000_51(this, 8);
        c2334631GKc.getClass();
        C2334631GKc.LIZLLL(params, bundle, aLambdaS1033S0100000_51);
        IOpenplatformService iOpenplatformServiceLJJIII = OpenPlatformServiceImpl.LJJIII();
        Context context2 = context.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        iOpenplatformServiceLJJIII.LJIIJJI(context2, bundle, this);
    }

    @Override // com.ss.android.ugc.aweme.web.jsbridge.AuthClickCallBackWeb
    public void onClick(String str, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str2 = this.mClientKey;
        if (str2 == null) {
            str2 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str2);
        eventJsonBuilderNewBuilder.addValuePair("openplatform_auth_type", "jsb");
        eventJsonBuilderNewBuilder.addValuePair("type", "live");
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuth);
        TerminalMonitor.monitorStatusRate("monitor_login_authorize", 0, eventJsonBuilderNewBuilder.build());
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ticket", str);
        jSONObject.put("code", 1);
        jSONObject.put("response", jSONObject2);
        finishWithResult(jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.web.jsbridge.AuthClickCallBackWeb
    public void onError(String str, String str2, String isAutoAuth) {
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str3 = this.mClientKey;
        if (str3 == null) {
            str3 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str3);
        eventJsonBuilderNewBuilder.addValuePair("error_code", str);
        eventJsonBuilderNewBuilder.addValuePair("error_desc", str2);
        eventJsonBuilderNewBuilder.addValuePair("openplatform_auth_type", "jsb");
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuth);
        eventJsonBuilderNewBuilder.addValuePair("type", "live");
        TerminalMonitor.monitorStatusRate("monitor_login_authorize", 1, eventJsonBuilderNewBuilder.build());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorCode", str);
        jSONObject.put("errorMsg", str2);
        finishWithResult(jSONObject);
    }
}
