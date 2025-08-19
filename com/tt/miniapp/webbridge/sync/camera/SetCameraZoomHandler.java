package com.tt.miniapp.webbridge.sync.camera;

import X.C0JQ4;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class SetCameraZoomHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        if (getAppContext().getCurrentActivity() == null) {
            invokeHandler(buildNativeException("activity is null"));
            return CharacterUtils.empty();
        }
        AuthorizeManager authorizeManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
        ArrayList arrayList = new ArrayList();
        arrayList.add(MiniAppPermissions.CAMERA);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(9);
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName(getApiName());
        builder.setNeedAuthPrivacyScopes(arrayList2);
        builder.setAutoSystemAuth(true);
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(arrayList, builder.build()), new AppAuthorizeCallback() { // from class: com.tt.miniapp.webbridge.sync.camera.SetCameraZoomHandler.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult appPermissionResult) {
                SetCameraZoomHandler.this.setCameraZoom();
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                if (extendDataFetchResult.isPrivacyScopeBeyondError()) {
                    SetCameraZoomHandler setCameraZoomHandler = SetCameraZoomHandler.this;
                    setCameraZoomHandler.invokeHandler(setCameraZoomHandler.buildPrivacyScopeBeyond());
                } else if (extendDataFetchResult.isPrivacyAuthDeny()) {
                    SetCameraZoomHandler setCameraZoomHandler2 = SetCameraZoomHandler.this;
                    setCameraZoomHandler2.invokeHandler(setCameraZoomHandler2.buildPrivacyAuthDeny());
                } else {
                    SetCameraZoomHandler setCameraZoomHandler3 = SetCameraZoomHandler.this;
                    setCameraZoomHandler3.invokeHandler(setCameraZoomHandler3.buildUserAuthDeny());
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult appPermissionResult) {
                try {
                    if (!appPermissionResult.authResult.get(0).appAuthResult.isGranted) {
                        SetCameraZoomHandler.this.invokeHandler(C0JQ4.buildUserAuthDeny("insertCamera"));
                    } else {
                        SetCameraZoomHandler.this.invokeHandler(C0JQ4.buildSystemAuthDeny("insertCamera"));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.cam1.SetCameraZoomHandler$1", "onDenied", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("AppAuthorizeCallback", e);
                    SetCameraZoomHandler.this.invokeHandler(C0JQ4.buildNativeException("insertCamera", e));
                }
            }
        }, "bpea-miniapp_setCameraZoom_permission");
        return CharacterUtils.empty();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x008a A[PHI: r1
      0x008a: PHI (r1v6 float) = (r1v5 float), (r1v7 float) binds: [B:24:0x0082, B:26:0x0088] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setCameraZoom() {
        /*
            r8 = this;
            java.lang.String r7 = "zoom"
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Exception -> La1
            java.lang.String r0 = r8.mArgs     // Catch: java.lang.Exception -> La1
            r6.<init>(r0)     // Catch: java.lang.Exception -> La1
            java.lang.String r0 = "cameraId"
            java.lang.String r3 = r6.optString(r0)     // Catch: java.lang.Exception -> La1
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r8.getAppContext()     // Catch: java.lang.Exception -> La1
            java.lang.Class<com.tt.miniapp.component.nativeview.NativeComponentService> r0 = com.tt.miniapp.component.nativeview.NativeComponentService.class
            com.bytedance.bdp.appbase.context.service.ContextService r1 = r1.getService(r0)     // Catch: java.lang.Exception -> La1
            com.tt.miniapp.component.nativeview.NativeComponentService r1 = (com.tt.miniapp.component.nativeview.NativeComponentService) r1     // Catch: java.lang.Exception -> La1
            com.tt.miniapp.component.nativeview.NativeComponentService$NativeComponent r0 = com.tt.miniapp.component.nativeview.NativeComponentService.NativeComponent.CAMERA     // Catch: java.lang.Exception -> La1
            boolean r0 = r1.isComponentExperiment(r0)     // Catch: java.lang.Exception -> La1
            java.lang.String r5 = "F"
            r4 = 2
            java.lang.String r2 = "invalid camera id"
            if (r0 == 0) goto L2a
            goto L41
        L2a:
            java.lang.Integer r0 = r1.mapToViewId(r3)     // Catch: java.lang.Exception -> La1
            if (r0 != 0) goto L38
            java.lang.String r0 = r8.makeFailMsg(r2, r4, r5)     // Catch: java.lang.Exception -> La1
            r8.invokeHandler(r0)     // Catch: java.lang.Exception -> La1
            return
        L38:
            int r0 = r0.intValue()     // Catch: java.lang.Exception -> La1
            android.view.View r3 = r1.getComponentView(r0)     // Catch: java.lang.Exception -> La1
            goto L51
        L41:
            com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult r1 = r1.getComponentViewV1(r3)     // Catch: java.lang.Exception -> La1
            boolean r0 = r1.isSuccess()     // Catch: java.lang.Exception -> La1
            if (r0 == 0) goto L8f
            java.lang.Object r3 = r1.getData()     // Catch: java.lang.Exception -> La1
            android.view.View r3 = (android.view.View) r3     // Catch: java.lang.Exception -> La1
        L51:
            boolean r0 = r3 instanceof com.tt.miniapp.component.nativeview.camera.Camera     // Catch: java.lang.Exception -> La1
            if (r0 != 0) goto L5d
            java.lang.String r0 = r8.makeFailMsg(r2, r4, r5)     // Catch: java.lang.Exception -> La1
            r8.invokeHandler(r0)     // Catch: java.lang.Exception -> La1
            return
        L5d:
            java.lang.Object r0 = r6.opt(r7)     // Catch: java.lang.Exception -> La1
            boolean r0 = r0 instanceof java.lang.Number     // Catch: java.lang.Exception -> La1
            if (r0 != 0) goto L73
            java.lang.String r2 = "invalid zoom"
            java.lang.String r1 = "D"
            r0 = 8
            java.lang.String r0 = r8.makeFailMsg(r2, r0, r1)     // Catch: java.lang.Exception -> La1
            r8.invokeHandler(r0)     // Catch: java.lang.Exception -> La1
            return
        L73:
            r0 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r0 = r6.optDouble(r7, r0)     // Catch: java.lang.Exception -> La1
            float r2 = (float) r0     // Catch: java.lang.Exception -> La1
            com.tt.miniapp.component.nativeview.camera.Camera r3 = (com.tt.miniapp.component.nativeview.camera.Camera) r3     // Catch: java.lang.Exception -> La1
            float r1 = r3.getMaxZoom()     // Catch: java.lang.Exception -> La1
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 > 0) goto L8a
            r1 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            if (r0 >= 0) goto L8b
        L8a:
            r2 = r1
        L8b:
            r3.setCameraZoom(r2, r8)     // Catch: java.lang.Exception -> La1
            return
        L8f:
            java.lang.String r0 = r1.getErrMsg()     // Catch: java.lang.Exception -> La1
            if (r0 != 0) goto L9b
            java.lang.String r0 = ""
        L97:
            r8.callbackFailInternalError(r0)     // Catch: java.lang.Exception -> La1
            goto La0
        L9b:
            java.lang.String r0 = r1.getErrMsg()     // Catch: java.lang.Exception -> La1
            goto L97
        La0:
            return
        La1:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.tt.m.web1.sy.cam1.set10"
            java.lang.String r0 = "secamzo"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r0 = r8.buildNativeException(r4)
            r8.invokeHandler(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.webbridge.sync.camera.SetCameraZoomHandler.setCameraZoom():void");
    }
}
