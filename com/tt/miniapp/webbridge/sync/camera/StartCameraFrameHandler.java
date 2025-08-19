package com.tt.miniapp.webbridge.sync.camera;

import X.C0JQ4;
import android.view.View;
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
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.camera.Camera;
import com.tt.miniapp.component.nativeview.camera.CameraTempUtils;
import java.util.ArrayList;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class StartCameraFrameHandler extends C0JQ4 {
    @Override // X.C0JQ4
    public String act() {
        if (getAppContext().getCurrentActivity() == null) {
            invokeHandler(buildInternalError("activity is null"));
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
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(arrayList, builder.build()), new AppAuthorizeCallback() { // from class: com.tt.miniapp.webbridge.sync.camera.StartCameraFrameHandler.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult appPermissionResult) {
                StartCameraFrameHandler.this.startCameraFrame();
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                if (extendDataFetchResult.isPrivacyScopeBeyondError()) {
                    StartCameraFrameHandler startCameraFrameHandler = StartCameraFrameHandler.this;
                    startCameraFrameHandler.invokeHandler(startCameraFrameHandler.buildPrivacyScopeBeyond());
                } else if (extendDataFetchResult.isPrivacyAuthDeny()) {
                    StartCameraFrameHandler startCameraFrameHandler2 = StartCameraFrameHandler.this;
                    startCameraFrameHandler2.invokeHandler(startCameraFrameHandler2.buildPrivacyAuthDeny());
                } else {
                    StartCameraFrameHandler startCameraFrameHandler3 = StartCameraFrameHandler.this;
                    startCameraFrameHandler3.invokeHandler(startCameraFrameHandler3.buildUserAuthDeny());
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult appPermissionResult) {
                try {
                    if (!appPermissionResult.authResult.get(0).appAuthResult.isGranted) {
                        StartCameraFrameHandler startCameraFrameHandler = StartCameraFrameHandler.this;
                        startCameraFrameHandler.invokeHandler(startCameraFrameHandler.buildUserAuthDeny());
                    } else {
                        StartCameraFrameHandler startCameraFrameHandler2 = StartCameraFrameHandler.this;
                        startCameraFrameHandler2.invokeHandler(startCameraFrameHandler2.buildSystemAuthDeny());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.cam1.StartCameraFrameHandler$1", "onDenied", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("AppAuthorizeCallback", e);
                    StartCameraFrameHandler startCameraFrameHandler3 = StartCameraFrameHandler.this;
                    startCameraFrameHandler3.invokeHandler(startCameraFrameHandler3.buildNativeException(e));
                }
            }
        }, "bpea-miniapp_startCameraFrame");
        return CharacterUtils.empty();
    }

    public void startCameraFrame() {
        String errMsg;
        View data;
        try {
            String strOptString = new JSONObject(this.mArgs).optString("cameraId");
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            if (!nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.CAMERA)) {
                Integer numMapToViewId = nativeComponentService.mapToViewId(strOptString);
                if (numMapToViewId == null) {
                    invokeHandler(makeFailMsg("invalid camera id", 2, "F"));
                    return;
                }
                data = nativeComponentService.getComponentView(numMapToViewId.intValue());
            } else {
                ExtendDataFetchResult<View, NativeComponentService.ComponentServiceError> componentViewV1 = nativeComponentService.getComponentViewV1(strOptString);
                if (componentViewV1.isSuccess()) {
                    data = componentViewV1.getData();
                } else {
                    if (componentViewV1.getErrMsg() == null) {
                        errMsg = "";
                    } else {
                        errMsg = componentViewV1.getErrMsg();
                    }
                    callbackFailInternalError(errMsg);
                    return;
                }
            }
            if (!(data instanceof Camera)) {
                invokeHandler(CameraTempUtils.makeFailMsg(getApiName(), "invalid camera id", 2, "F"));
            } else {
                ((Camera) data).startCameraFrame(this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.cam1.sta44", "stcamfra", "java/lang/Exception", ProfileManager.VERSION);
            invokeHandler(buildNativeException(e));
        }
    }
}
