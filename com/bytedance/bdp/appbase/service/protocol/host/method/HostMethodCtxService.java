package com.bytedance.bdp.appbase.service.protocol.host.method;

import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public abstract class HostMethodCtxService extends ContextService<BdpAppContext> {
    public abstract void addHostEventListener(IHostEventCallback iHostEventCallback);

    public abstract void addHostEventListener(String str, IHostEventCallback iHostEventCallback);

    public abstract void callHostMethodAsync(Activity activity, String str, JSONObject jSONObject, HostMethodResponseListener hostMethodResponseListener);

    public abstract BdpHostMethodResult callHostMethodSync(Activity activity, String str, JSONObject jSONObject);

    public abstract boolean canInvokeHostMethod(String str);

    public abstract boolean canMonitorHostEvent(String str);

    public abstract Activity getCurrentActivity();

    public abstract IHostEventCallback getHostEventCallback(String str);

    public abstract void removeHostEventListener(String str);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HostMethodCtxService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
