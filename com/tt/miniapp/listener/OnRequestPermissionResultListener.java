package com.tt.miniapp.listener;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.OnPermissionResultListener;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import com.tt.miniapphost.util.JsonBuilder;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes4.dex */
public final class OnRequestPermissionResultListener implements OnPermissionResultListener {
    public static final Companion Companion = new Companion();
    public final BdpAppContext appContext;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.OnPermissionResultListener
    public void onPermissionNeverAsk(String[] requestPermissions, int[] grantedResult, String[] deniedAndNeverAskPermissions) {
        Intrinsics.checkNotNullParameter(requestPermissions, "requestPermissions");
        Intrinsics.checkNotNullParameter(grantedResult, "grantedResult");
        Intrinsics.checkNotNullParameter(deniedAndNeverAskPermissions, "deniedAndNeverAskPermissions");
    }

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public OnRequestPermissionResultListener(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    @Override // com.bytedance.bdp.serviceapi.defaults.permission.OnPermissionResultListener
    public void onPermissionResult(String permission, BdpPermissionResult.ResultType result) throws JSONException {
        Intrinsics.checkNotNullParameter(permission, "permission");
        Intrinsics.checkNotNullParameter(result, "result");
        String currentPageUrl = ((MiniAppViewService) this.appContext.getService(MiniAppViewService.class)).getViewWindowRoot().getCurrentPageUrl();
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("permission", permission);
        jsonBuilder.put("appId", this.appContext.getAppInfo().getAppId());
        jsonBuilder.put(Scene.SCENE_SERVICE, currentPageUrl);
        StackTraceElement[] stackTrace = ThreadMethodProxy.currentThread().getStackTrace();
        Intrinsics.checkNotNullExpressionValue(stackTrace, "currentThread().stackTrace");
        jsonBuilder.put("stack", ArraysKt___ArraysJvmKt.asList(stackTrace));
        AppBrandMonitor.event(this.appContext, null, null, "mp_permission_request", jsonBuilder.build(), null, null);
    }
}
