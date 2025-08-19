package com.minigame.merge.miniapp.business.host;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import com.byted.mgl.merge.appbase.util.HostConfigUtil;
import com.byted.mgl.minigame.merge.art.host.event.HostEventGameProcMgr;
import com.byted.mgl.minigame.merge.art.host.event.HostEventUtils;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService;
import com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodResponseListener;
import com.bytedance.bdp.appbase.service.protocol.host.method.IHostEventCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodManager;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodParams;
import com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodResult;
import com.bytedance.minigame.merge.app.miniapp.business.apipermission.contextservice.ApiPermissionManager;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class MiniGameHostMethodServiceImpl extends HostMethodCtxService {
    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        removeHostEventListener(null);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public Activity getCurrentActivity() {
        return getAppContext().getCurrentActivity();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniGameHostMethodServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public void removeHostEventListener(String str) {
        HostEventGameProcMgr.INSTANCE.removeHostEventListener(getAppContext().getUniqueId(), str);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public boolean canMonitorHostEvent(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        String eventNameForCheck = HostEventUtils.trimHostEventPrefix(eventName);
        Intrinsics.checkNotNullExpressionValue(eventNameForCheck, "eventNameForCheck");
        return canInvokeHostMethod(eventNameForCheck);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public IHostEventCallback getHostEventCallback(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        return HostEventGameProcMgr.INSTANCE.getHostEventListener(getAppContext().getUniqueId(), eventName);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public boolean canInvokeHostMethod(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        boolean zCanUseHostMethod = ((ApiPermissionManager) getAppContext().getService(ApiPermissionManager.class)).canUseHostMethod(methodName);
        if (!((Boolean) HostConfigUtil.INSTANCE.opt("host.method.check_call_permission", Boolean.TRUE)).booleanValue()) {
            return true;
        }
        return zCanUseHostMethod;
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public void addHostEventListener(IHostEventCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getAppContext().getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        HostEventGameProcMgr.INSTANCE.addHostEventListener(getAppContext().getUniqueId(), callback);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.host.method.HostMethodCtxService
    public void addHostEventListener(String uniqueId, IHostEventCallback callback) {
        Intrinsics.checkNotNullParameter(uniqueId, "uniqueId");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getAppContext().getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
            return;
        }
        HostEventGameProcMgr.INSTANCE.addHostEventListener(uniqueId, callback);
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
        BdpHostMethodManager.getInstance().callHostMethodAsync(method, new BdpHostMethodParams(getAppContext(), activity, extra), new BdpHostMethodCallback() { // from class: X.0JLT
            @Override // com.bytedance.bdp.serviceapi.hostimpl.hostmethod.BdpHostMethodCallback
            public final void onResponse(BdpHostMethodResult resultJson) {
                Intrinsics.checkNotNullParameter(resultJson, "resultJson");
                listener.onResponse(resultJson);
            }
        });
    }
}
