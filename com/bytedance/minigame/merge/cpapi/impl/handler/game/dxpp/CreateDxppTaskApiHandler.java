package com.bytedance.minigame.merge.cpapi.impl.handler.game.dxpp;

import android.os.Build;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.service.api.privacy.IMglPrivacyService;
import com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener;
import com.byted.mgl.merge.service.api.privacy.permission.IPrivacyPermission;
import com.byted.mgl.merge.service.api.privacy.permission.PermitResult;
import com.byted.mgl.merge.service.util.privacy.PrivacyTokenUtil;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadModel;
import com.bytedance.bdp.appbase.service.protocol.download.DownloadService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.builder.OnDxppTaskStateChangeApiInvokeParamBuilder;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateDxppTaskApiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.util.LinkedHashSet;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public class CreateDxppTaskApiHandler extends AbsCreateDxppTaskApiHandler {
    public CreateDxppTaskApiHandler(IApiRuntime iApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(iApiRuntime, apiInfoEntity);
    }

    @Override // com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsCreateDxppTaskApiHandler
    public void handleApi(AbsCreateDxppTaskApiHandler.ParamParser paramParser, final ApiInvokeInfo apiInvokeInfo) throws JSONException {
        final DownloadService downloadService = (DownloadService) getContext().getService(DownloadService.class);
        if (downloadService != null && downloadService.isSupported()) {
            final DownloadModel downloadModelFromJson = DownloadModel.fromJson(apiInvokeInfo.getJsonParams().toJson());
            IPrivacyPermission permissionDelegate = ((IMglPrivacyService) BdpManager.getInst().getService(IMglPrivacyService.class)).getPermissionDelegate();
            if (Build.VERSION.SDK_INT < 33 && !permissionDelegate.hasPermission(getContext().getApplicationContext(), "android.permission.WRITE_EXTERNAL_STORAGE")) {
                LinkedHashSet linkedHashSet = new LinkedHashSet();
                linkedHashSet.add("android.permission.WRITE_EXTERNAL_STORAGE");
                ((AuthorizationService) getContext().getService(AuthorizationService.class)).getAuthorizeManager().requestSystemPermission(PrivacyTokenUtil.INSTANCE.getPermitToken("pe.sto.game.dx"), linkedHashSet, new AbsPermitListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.game.dxpp.CreateDxppTaskApiHandler.1
                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public void onGranted() throws JSONException {
                        CreateDxppTaskApiHandler.this.createDxppTask(apiInvokeInfo, downloadService, downloadModelFromJson);
                    }

                    @Override // com.byted.mgl.merge.service.api.privacy.permission.AbsPermitListener
                    public void onDenied(List<PermitResult> list) throws JSONException {
                        CreateDxppTaskApiHandler.this.callbackSystemAuthDeny();
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("errCode", "0");
                            jSONObject.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, "system auth deny");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.gam.dx.CreateDxppTaskApiHandler$1", "onDenied", "org/json/JSONException", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                        CreateDxppTaskApiHandler.this.onDxppTaskStateChanged(apiInvokeInfo, downloadModelFromJson.guid, "fail", jSONObject);
                    }
                });
                return;
            }
            createDxppTask(apiInvokeInfo, downloadService, downloadModelFromJson);
            return;
        }
        callbackFeatureNotSupport();
    }

    public void createDxppTask(final ApiInvokeInfo apiInvokeInfo, DownloadService downloadService, final DownloadModel downloadModel) throws JSONException {
        JSONObject jSONObject = downloadModel.extra;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            jSONObject.put("key.privacy.token", "in.game.dx");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.cp.im.ha.gam.dx.cre35", "cdxta", "org/json/JSONException", ProfileManager.VERSION);
        }
        downloadModel.extra = jSONObject;
        downloadService.createDownloadTask(downloadModel, new DownloadCallback() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.game.dxpp.CreateDxppTaskApiHandler.2
            @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
            public void onSuccess(JSONObject jSONObject2) {
                CreateDxppTaskApiHandler createDxppTaskApiHandler = CreateDxppTaskApiHandler.this;
                AbsCreateDxppTaskApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsCreateDxppTaskApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.data(jSONObject2);
                createDxppTaskApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
            public void onDownloadTaskStateChanged(String str, JSONObject jSONObject2) {
                CreateDxppTaskApiHandler.this.onDxppTaskStateChanged(apiInvokeInfo, downloadModel.guid, str, jSONObject2);
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.download.DownloadCallback
            public void onFailure(int i, String str) {
                if (i != 0) {
                    if (i != 1) {
                        CreateDxppTaskApiHandler.this.callbackUnknownError("createDxppTask");
                        return;
                    } else {
                        CreateDxppTaskApiHandler.this.callbackCreateTaskFailure();
                        return;
                    }
                }
                CreateDxppTaskApiHandler.this.callbackFeatureNotSupport();
            }
        });
    }

    public void onDxppTaskStateChanged(ApiInvokeInfo apiInvokeInfo, String str, String str2, JSONObject jSONObject) {
        IApiRuntimeBase apiRuntime = apiInvokeInfo.getApiRuntime();
        IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
        OnDxppTaskStateChangeApiInvokeParamBuilder onDxppTaskStateChangeApiInvokeParamBuilderCreate = OnDxppTaskStateChangeApiInvokeParamBuilder.create();
        onDxppTaskStateChangeApiInvokeParamBuilderCreate.guid(str);
        onDxppTaskStateChangeApiInvokeParamBuilderCreate.state(str2);
        onDxppTaskStateChangeApiInvokeParamBuilderCreate.data(jSONObject);
        apiRuntime.handleApiInvoke(ApiInvokeInfo.Builder.create(currentApiRuntime, "onDxppTaskStateChange", onDxppTaskStateChangeApiInvokeParamBuilderCreate.build()).build());
    }
}
