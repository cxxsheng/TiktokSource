package com.tt.miniapp.webbridge.sync.camera;

import X.C0JQ4;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.core.BdpPluginService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.he.Library;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.canvas.AbsCameraInPage;
import com.tt.miniapp.component.nativeview.canvas.CanvasRendererService;
import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class InsertCameraHandler extends C0JQ4 {
    public static boolean sIsYuvInited;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$ensureCameraEnv$1() {
        BdpLogger.w("tma_InsertCameraHandler", "Camera env unavailable, miniapp plugin load failed");
        invokeHandler(buildInternalError("plugin load failed"));
    }

    public void insertCamera() {
        BdpLogger.i("tma_InsertCameraHandler", "args", this.mArgs);
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.camera.InsertCameraHandler.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                String errMsg;
                try {
                    Iterator<AbsCameraInPage> it = ((CanvasRendererService) InsertCameraHandler.this.getAppContext().getService(CanvasRendererService.class)).getCanvasRender(null).getAllCamera().iterator();
                    while (it.hasNext()) {
                        AbsCameraInPage next = it.next();
                        if (next.pageID() != null && next.pageID().intValue() == InsertCameraHandler.this.mRender.getWebViewId()) {
                            InsertCameraHandler.this.callbackFail("camera already exist", 3, "D");
                            return;
                        }
                    }
                    JSONObject jSONObject = new JSONObject(InsertCameraHandler.this.mArgs);
                    NativeComponentService nativeComponentService = (NativeComponentService) InsertCameraHandler.this.getAppContext().getService(NativeComponentService.class);
                    NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.CAMERA;
                    nativeComponentService.setComponentExperiment(nativeComponent, jSONObject);
                    if (nativeComponentService.isComponentExperiment(nativeComponent)) {
                        nativeComponentService.createComponentAsync(jSONObject.optString("cameraId"), InsertCameraHandler.this.mRender.getWebViewId(), nativeComponent, ParamsProvider.from(jSONObject), InsertCameraHandler.this);
                        return;
                    }
                    ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponent = nativeComponentService.createComponent(InsertCameraHandler.this.mRender.getWebViewId(), "camera", ParamsProvider.from(jSONObject), InsertCameraHandler.this);
                    BaseAppComponent data = extendDataFetchResultCreateComponent.getData();
                    if (extendDataFetchResultCreateComponent.isSuccess() && data != null) {
                        nativeComponentService.addEmbedIdToViewIdMap(jSONObject.optString("cameraId", String.valueOf(data.getComponentId())), data.getComponentId());
                        return;
                    }
                    InsertCameraHandler insertCameraHandler = InsertCameraHandler.this;
                    if (extendDataFetchResultCreateComponent.getErrMsg() != null) {
                        errMsg = extendDataFetchResultCreateComponent.getErrMsg();
                    } else {
                        errMsg = "";
                    }
                    insertCameraHandler.callbackFailInternalError(errMsg);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.cam1.InsertCameraHandler$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    InsertCameraHandler insertCameraHandler2 = InsertCameraHandler.this;
                    insertCameraHandler2.invokeHandler(insertCameraHandler2.buildNativeException(e));
                }
            }
        });
    }

    public void ensureCameraEnv() {
        BdpLogger.i("tma_InsertCameraHandler", "Checking camera env");
        ((BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class)).ensurePluginReady(new Runnable() { // from class: X.0JQB
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$ensureCameraEnv$0();
            }
        }, new Runnable() { // from class: X.0JQC
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$ensureCameraEnv$1();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$ensureCameraEnv$0() {
        BdpLogger.i("tma_InsertCameraHandler", "Camera env ready");
        try {
            if (!sIsYuvInited) {
                BdpLogger.i("tma_InsertCameraHandler", "Init yuv lib for first time");
                try {
                    try {
                        Library.load("bdp_yuvutil");
                    } catch (Exception unused) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bdp_yuvutil");
                    }
                } catch (Exception unused2) {
                }
                BdpLogger.i("tma_InsertCameraHandler", "Init yuv lib inited");
                sIsYuvInited = true;
            }
            insertCamera();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.web1.sy.cam1.InsertCameraHandler", "lambda$ensureCameraEnv$0", "java/lang/Throwable", ProfileManager.VERSION);
            invokeHandler(buildInternalError("Env init failed"));
        }
    }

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
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(arrayList, builder.build()), new AppAuthorizeCallback() { // from class: com.tt.miniapp.webbridge.sync.camera.InsertCameraHandler.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult) {
                if (extendDataFetchResult.isPrivacyScopeBeyondError()) {
                    InsertCameraHandler insertCameraHandler = InsertCameraHandler.this;
                    insertCameraHandler.invokeHandler(insertCameraHandler.buildPrivacyScopeBeyond());
                } else if (extendDataFetchResult.isPrivacyAuthDeny()) {
                    InsertCameraHandler insertCameraHandler2 = InsertCameraHandler.this;
                    insertCameraHandler2.invokeHandler(insertCameraHandler2.buildPrivacyAuthDeny());
                } else {
                    InsertCameraHandler insertCameraHandler3 = InsertCameraHandler.this;
                    insertCameraHandler3.invokeHandler(insertCameraHandler3.buildUserAuthDeny());
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult appPermissionResult) {
                if (((BdpPluginService) BdpManager.getInst().getService(BdpPluginService.class)).isMiniAppPluginFreeLaunch().booleanValue()) {
                    InsertCameraHandler.this.ensureCameraEnv();
                } else {
                    InsertCameraHandler.this.insertCamera();
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult appPermissionResult) {
                try {
                    if (!appPermissionResult.authResult.get(0).appAuthResult.isGranted) {
                        InsertCameraHandler.this.invokeHandler(C0JQ4.buildUserAuthDeny("insertCamera"));
                    } else {
                        InsertCameraHandler.this.invokeHandler(C0JQ4.buildSystemAuthDeny("insertCamera"));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.cam1.InsertCameraHandler$1", "onDenied", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("AppAuthorizeCallback", e);
                    InsertCameraHandler.this.invokeHandler(C0JQ4.buildNativeException("insertCamera", e));
                }
            }
        }, "bpea-miniapp_insertCamera_permission");
        return CharacterUtils.empty();
    }
}
