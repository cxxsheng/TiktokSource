package com.ss.android.ugc.aweme.openplatform.webjsb;

import X.C2334631GKc;
import X.InterfaceC1546400qEd;
import X.InterfaceC1546450qEi;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.sdk.account.common.model.SendAuth$Response;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener;
import com.ss.android.ugc.aweme.openplatform.api.model.AuthJsbType;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import kotlin.jvm.internal.AFLambdaS495S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class ShowOpenAuthHalf extends BaseCommonJavaMethod implements IAuthHalfResponseListener {
    public BaseCommonJavaMethod.IReturn a;
    public String b;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowOpenAuthHalf(IESJsBridge jsBridge) {
        super(jsBridge);
        Intrinsics.checkNotNullParameter(jsBridge, "jsBridge");
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onCancel(SendAuth$Response response, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str);
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(response.errorCode));
        eventJsonBuilderNewBuilder.addValuePair("error_desc", response.errorMsg);
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuth);
        TerminalMonitor.monitorStatusRate("monitor_jsb_showOpenAuth", 1, eventJsonBuilderNewBuilder.build());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorCode", response.errorCode);
        jSONObject.put("errorMsg", response.errorMsg);
        BaseCommonJavaMethod.IReturn iReturn = this.a;
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onError(SendAuth$Response response, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str);
        eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(response.errorCode));
        eventJsonBuilderNewBuilder.addValuePair("error_desc", response.errorMsg);
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuth);
        TerminalMonitor.monitorStatusRate("monitor_jsb_showOpenAuth", 1, eventJsonBuilderNewBuilder.build());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorCode", response.errorCode);
        jSONObject.put("errorMsg", response.errorMsg);
        BaseCommonJavaMethod.IReturn iReturn = this.a;
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.openplatform.api.listener.IAuthHalfResponseListener
    public final void onSuccess(SendAuth$Response response, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str);
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuth);
        TerminalMonitor.monitorStatusRate("monitor_jsb_showOpenAuth", 0, eventJsonBuilderNewBuilder.build());
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ticket", response.authCode);
        jSONObject2.put("grant_permissions", response.grantedPermissions);
        jSONObject.put("code", 1);
        jSONObject.put("response", jSONObject2);
        BaseCommonJavaMethod.IReturn iReturn = this.a;
        if (iReturn != null) {
            iReturn.onRawSuccess(jSONObject);
        }
    }

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        InterfaceC1546450qEi interfaceC1546450qEiLJIL = getMonitorSession().LJIL(InterfaceC1546400qEd.class);
        if (interfaceC1546450qEiLJIL != null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("type", "jsb");
            jSONObject2.put("bridge_name", "showOpenAuth");
            jSONObject2.put("bridge_access", "true");
            jSONObject2.put("stage", "open_jsb_auth");
            interfaceC1546450qEiLJIL.LJIILJJIL("open_jsb_monitor", "open_jsb_invoke", jSONObject2, null, null);
        }
        this.a = iReturn;
        if (jSONObject != null && jSONObject.has("client_key")) {
            this.b = jSONObject.optString("client_key");
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str = this.b;
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str);
        TerminalMonitor.monitorStatusRate("open_jsb_showOpenAuth_invoke", 0, eventJsonBuilderNewBuilder.build());
        Bundle bundle = new Bundle();
        C2334631GKc c2334631GKc = C2334631GKc.LIZ;
        AFLambdaS495S0000000_42 aFLambdaS495S0000000_42 = AFLambdaS495S0000000_42.get$arr$(3);
        c2334631GKc.getClass();
        C2334631GKc.LIZLLL(jSONObject, bundle, aFLambdaS495S0000000_42);
        if (getActContext() != null) {
            Context actContext = getActContext();
            Intrinsics.checkNotNull(actContext, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            OpenPlatformServiceImpl.LJJIII().openLoadingAuthDialog(bundle, this, (FragmentActivity) actContext, AuthJsbType.AUTH_NORMAL);
        }
    }
}
