package com.ss.android.ugc.aweme.openplatform.bulletjsb;

import X.AbstractC1506330pC0;
import X.InterfaceC537170KvI;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ReportInfo;
import com.bytedance.ies.bullet.service.base.bridge.IBridgeMethod;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.crossplatform.platform.webview.JsbNetworkApiImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.ALambdaS1016S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class OpenConfigMethod extends AbstractC1506330pC0 {
    public final String a;
    public IBridgeMethod.Access b;
    public JsbNetworkApiImpl c;
    public final TransmitHandler d;

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod, com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final IBridgeMethod.Access getAccess() {
        return this.b;
    }

    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.ies.bullet.core.kit.bridge.BridgeMethod
    public final void setAccess(IBridgeMethod.Access access) {
        Intrinsics.checkNotNullParameter(access, "<set-?>");
        this.b = access;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OpenConfigMethod(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
        this.a = "openConfig";
        this.b = IBridgeMethod.Access.PUBLIC;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "OpenConfigMethod_<init>_mainHandler");
        this.d = transmitHandler;
    }

    @Override // X.AbstractC1506330pC0
    public final void handle(JSONObject params, InterfaceC537170KvI iReturn) throws JSONException {
        IMonitorReportService iMonitorReportService;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        super.handle(params, iReturn);
        this.c = new JsbNetworkApiImpl();
        IBulletContainer kitContainerApi = getKitContainerApi();
        if (kitContainerApi != null && (iMonitorReportService = (IMonitorReportService) kitContainerApi.getBulletService(IMonitorReportService.class)) != null) {
            ReportInfo reportInfo = new ReportInfo("open_jsb_monitor", null, null, null, null, Boolean.FALSE, null, null);
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("trigger", "open_jsb_invoke");
            jSONObject.put("type", "jsb_bullet");
            jSONObject.put("bridge_name", "openConfig");
            jSONObject.put("bridge_access", "true");
            jSONObject.put("stage", "open_jsb_auth");
            reportInfo.setCategory(jSONObject);
            iMonitorReportService.report(reportInfo);
        }
        JsbNetworkApiImpl jsbNetworkApiImpl = this.c;
        if (jsbNetworkApiImpl != null) {
            jsbNetworkApiImpl.LIZ(params, new ALambdaS1016S0100000_31(this, 3));
        }
    }
}
