package com.tt.miniapp.business.host;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodResponseListener;
import com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.tt.miniapp.service.hostevent.HostEventMiniAppService;
import com.tt.miniapp.service.hostevent.HostEventUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class CommonHostMethodCtxServiceImpl extends HostMethodCtxService {
    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public void addHostEventListener(String uniqueId, IHostEventCallback callback) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public boolean canInvokeHostMethod(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return true;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public Activity getCurrentActivity() {
        return getAppContext().getCurrentActivity();
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        removeHostEventListener(null);
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId == null) {
            return;
        }
        ((HostEventMiniAppService) BdpManager.getInst().getService(HostEventMiniAppService.class)).removeHostEventListener(appId, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommonHostMethodCtxServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public boolean canMonitorHostEvent(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String eventNameForCheck = HostEventUtils.trimHostEventPrefix(eventName);
        Intrinsics.checkNotNullExpressionValue(eventNameForCheck, "eventNameForCheck");
        return canInvokeHostMethod(eventNameForCheck);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public void removeHostEventListener(String str) {
        HostEventMiniAppService hostEventMiniAppService = (HostEventMiniAppService) BdpManager.getInst().getService(HostEventMiniAppService.class);
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId != null && hostEventMiniAppService != null) {
            hostEventMiniAppService.removeHostEventListener(appId, str);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public void addHostEventListener(IHostEventCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        HostEventMiniAppService hostEventMiniAppService = (HostEventMiniAppService) BdpManager.getInst().getService(HostEventMiniAppService.class);
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId != null && hostEventMiniAppService != null && getAppContext().getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
            hostEventMiniAppService.addHostEventListener(appId, callback);
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public IHostEventCallback getHostEventCallback(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        HostEventMiniAppService hostEventMiniAppService = (HostEventMiniAppService) BdpManager.getInst().getService(HostEventMiniAppService.class);
        String appId = getAppContext().getAppInfo().getAppId();
        if (appId != null && hostEventMiniAppService != null) {
            return hostEventMiniAppService.getHostEventListener(appId, eventName);
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public BdpHostMethodResult callHostMethodSync(Activity activity, String method, JSONObject extra) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(extra, "extra");
        BdpHostMethodResult bdpHostMethodResultCallHostMethodSync = BdpHostMethodManager.getInstance().callHostMethodSync(method, new BdpHostMethodParams(getAppContext(), activity, extra));
        Intrinsics.checkNotNullExpressionValue(bdpHostMethodResultCallHostMethodSync, "getInstance().callHostMe…ontext, activity, extra))");
        return bdpHostMethodResultCallHostMethodSync;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public void callHostMethodAsync(Activity activity, String method, JSONObject extra, final HostMethodResponseListener listener) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(listener, "listener");
        BdpHostMethodManager.getInstance().callHostMethodAsync(method, new BdpHostMethodParams(getAppContext(), activity, extra), new BdpHostMethodCallback() { // from class: com.tt.miniapp.business.host.CommonHostMethodCtxServiceImpl.callHostMethodAsync.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback
            public final void onResponse(BdpHostMethodResult resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                listener.onResponse(resultJson);
            }
        });
    }
}
