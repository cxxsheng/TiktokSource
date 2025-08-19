package com.ss.android.ugc.aweme.openplatform.webjsb;

import X.C1GTN;
import X.C2334631GKc;
import X.InterfaceC1546400qEd;
import X.InterfaceC1546450qEi;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.openplatform.api.service.IOpenplatformService;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.web.jsbridge.AuthClickCallBackWeb;
import kotlin.jvm.internal.ALambdaS1033S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class OpenAuthPageMethod extends BaseCommonJavaMethod implements AuthClickCallBackWeb {
    public static final C1GTN Companion = new Object() { // from class: X.1GTN
    };
    public final IESJsBridge jsBridge;
    public String mClientKey;
    public BaseCommonJavaMethod.IReturn mIReturn;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenAuthPageMethod(IESJsBridge jsBridge) {
        super(jsBridge);
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
        this.jsBridge = jsBridge;
    }

    @Override // com.ss.android.ugc.aweme.web.jsbridge.AuthClickCallBackWeb
    public void onClick(String str, String isAutoAuthLis) throws JSONException {
        Intrinsics.checkNotNullParameter(isAutoAuthLis, "isAutoAuthLis");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str2 = this.mClientKey;
        if (str2 == null) {
            str2 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str2);
        eventJsonBuilderNewBuilder.addValuePair("openplatform_auth_type", "jsb");
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuthLis);
        TerminalMonitor.monitorStatusRate("monitor_login_authorize", 0, eventJsonBuilderNewBuilder.build());
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ticket", str);
        jSONObject.put("code", 1);
        jSONObject.put("response", jSONObject2);
        BaseCommonJavaMethod.IReturn iReturn = this.mIReturn;
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        String strOptString;
        this.mIReturn = iReturn;
        InterfaceC1546450qEi interfaceC1546450qEiLJIL = getMonitorSession().LJIL(InterfaceC1546400qEd.class);
        if (interfaceC1546450qEiLJIL != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", "jsb");
            jSONObject2.put("bridge_name", "jumpOpenAuthPage");
            jSONObject2.put("bridge_access", "true");
            jSONObject2.put("stage", "open_jsb_auth");
            interfaceC1546450qEiLJIL.LJIILJJIL("open_jsb_monitor", "open_jsb_invoke", jSONObject2, null, null);
        }
        if (jSONObject != null) {
            strOptString = jSONObject.optString("client_key");
        } else {
            strOptString = null;
        }
        this.mClientKey = strOptString;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str = this.mClientKey;
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str);
        TerminalMonitor.monitorStatusRate("open_jsb_jumpOpenAuthPage_invoke", 0, eventJsonBuilderNewBuilder.build());
        Bundle bundle = new Bundle();
        C2334631GKc c2334631GKc = C2334631GKc.LIZ;
        ALambdaS1033S0100000_51 aLambdaS1033S0100000_51 = new ALambdaS1033S0100000_51(this, 9);
        c2334631GKc.getClass();
        C2334631GKc.LIZLLL(jSONObject, bundle, aLambdaS1033S0100000_51);
        if (getActContext() != null) {
            IOpenplatformService iOpenplatformServiceLJJIII = OpenPlatformServiceImpl.LJJIII();
            Context actContext = getActContext();
            Intrinsics.checkNotNullExpressionValue(actContext, "getActContext(...)");
            iOpenplatformServiceLJJIII.LJIIJJI(actContext, bundle, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.web.jsbridge.AuthClickCallBackWeb
    public void onError(String str, String str2, String isAutoAuthLis) {
        Intrinsics.checkNotNullParameter(isAutoAuthLis, "isAutoAuthLis");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str3 = this.mClientKey;
        if (str3 == null) {
            str3 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str3);
        eventJsonBuilderNewBuilder.addValuePair("error_code", str);
        eventJsonBuilderNewBuilder.addValuePair("error_desc", str2);
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuthLis);
        eventJsonBuilderNewBuilder.addValuePair("openplatform_auth_type", "jsb");
        TerminalMonitor.monitorStatusRate("monitor_login_authorize", 1, eventJsonBuilderNewBuilder.build());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorCode", str);
        jSONObject.put("errorMsg", str2);
        BaseCommonJavaMethod.IReturn iReturn = this.mIReturn;
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject);
        }
    }
}
