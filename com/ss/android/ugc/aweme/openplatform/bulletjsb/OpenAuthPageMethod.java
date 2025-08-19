package com.ss.android.ugc.aweme.openplatform.bulletjsb;

import X.AbstractC1506330pC0;
import X.C2334631GKc;
import X.InterfaceC537170KvI;
import android.content.Context;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.openplatform.serviceimpl.OpenPlatformServiceImpl;
import com.ss.android.ugc.aweme.web.jsbridge.AuthClickCallBackWeb;
import kotlin.jvm.internal.ALambdaS1033S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class OpenAuthPageMethod extends AbstractC1506330pC0 implements AuthClickCallBackWeb {
    public String mClientKey;
    public InterfaceC537170KvI mIReturn;
    public final String name;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public String getName() {
        return this.name;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenAuthPageMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.name = "jumpOpenAuthPage";
    }

    @Override // com.ss.android.ugc.aweme.web.jsbridge.AuthClickCallBackWeb
    public void onClick(String str, String isAutoAuth) throws JSONException {
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str2 = this.mClientKey;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str2);
        eventJsonBuilderNewBuilder.addValuePair("openplatform_auth_type", "jsb");
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuth);
        TerminalMonitor.monitorStatusRate("monitor_login_authorize", 0, eventJsonBuilderNewBuilder.build());
        EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
        String str4 = this.mClientKey;
        if (str4 != null) {
            str3 = str4;
        }
        eventJsonBuilderNewBuilder2.addValuePair("client_key", str3);
        eventJsonBuilderNewBuilder2.addValuePair("type", "bullet_jsb");
        eventJsonBuilderNewBuilder2.addValuePair("auto_auth", isAutoAuth);
        TerminalMonitor.monitorStatusRate("monitor_jsb_jumpOpenAuthPage", 0, eventJsonBuilderNewBuilder2.build());
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("ticket", str);
        jSONObject.put("code", 1);
        jSONObject.put("response", jSONObject2);
        InterfaceC537170KvI interfaceC537170KvI = this.mIReturn;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onRawSuccess(jSONObject);
        }
    }

    @Override // X.AbstractC1506330pC0
    public void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        IMonitorReportService iMonitorReportService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        this.mIReturn = iReturn;
        IBulletContainer kitContainerApi = getKitContainerApi();
        if (kitContainerApi != null && (iMonitorReportService = (IMonitorReportService) kitContainerApi.getBulletService(IMonitorReportService.class)) != null) {
            ReportInfo reportInfo = new ReportInfo("open_jsb_monitor", null, null, null, null, Boolean.FALSE, null, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("trigger", "open_jsb_invoke");
            jSONObject.put("type", "jsb");
            jSONObject.put("bridge_name", "jumpOpenAuthPage");
            jSONObject.put("bridge_access", "true");
            jSONObject.put("stage", "open_jsb_auth");
            reportInfo.setCategory(jSONObject);
            iMonitorReportService.report(reportInfo);
        }
        this.mClientKey = params.optString("client_key");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str = this.mClientKey;
        if (str == null) {
            str = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str);
        TerminalMonitor.monitorStatusRate("open_jsb_jumpOpenAuthPage_invoke", 0, eventJsonBuilderNewBuilder.build());
        Bundle bundle = new Bundle();
        C2334631GKc c2334631GKc = C2334631GKc.LIZ;
        ALambdaS1033S0100000_51 aLambdaS1033S0100000_51 = new ALambdaS1033S0100000_51(this, 7);
        c2334631GKc.getClass();
        C2334631GKc.LIZLLL(params, bundle, aLambdaS1033S0100000_51);
        Context context = getContext();
        if (context != null) {
            OpenPlatformServiceImpl.LJJIII().LJIIJJI(context, bundle, this);
        }
    }

    @Override // com.ss.android.ugc.aweme.web.jsbridge.AuthClickCallBackWeb
    public void onError(String str, String str2, String isAutoAuth) {
        Intrinsics.checkNotNullParameter(isAutoAuth, "isAutoAuth");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        String str3 = this.mClientKey;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        eventJsonBuilderNewBuilder.addValuePair("client_key", str3);
        eventJsonBuilderNewBuilder.addValuePair("error_code", str);
        eventJsonBuilderNewBuilder.addValuePair("error_desc", str2);
        eventJsonBuilderNewBuilder.addValuePair("openplatform_auth_type", "jsb");
        eventJsonBuilderNewBuilder.addValuePair("auto_auth", isAutoAuth);
        TerminalMonitor.monitorStatusRate("monitor_login_authorize", 1, eventJsonBuilderNewBuilder.build());
        EventJsonBuilder eventJsonBuilderNewBuilder2 = EventJsonBuilder.newBuilder();
        String str5 = this.mClientKey;
        if (str5 != null) {
            str4 = str5;
        }
        eventJsonBuilderNewBuilder2.addValuePair("client_key", str4);
        eventJsonBuilderNewBuilder2.addValuePair("error_code", str);
        eventJsonBuilderNewBuilder2.addValuePair("error_desc", str2);
        eventJsonBuilderNewBuilder2.addValuePair("auto_auth", isAutoAuth);
        eventJsonBuilderNewBuilder2.addValuePair("type", "bullet_jsb");
        TerminalMonitor.monitorStatusRate("monitor_jsb_jumpOpenAuthPage", 1, eventJsonBuilderNewBuilder2.build());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", 0);
        jSONObject.put("errorCode", str);
        jSONObject.put("errorMsg", str2);
        InterfaceC537170KvI interfaceC537170KvI = this.mIReturn;
        if (interfaceC537170KvI != null) {
            interfaceC537170KvI.onRawSuccess(jSONObject);
        }
    }
}
