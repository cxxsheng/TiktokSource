package com.tt.miniapp.rtc.apihandler;

import X.AbstractC1794080wg7;
import X.C1794070wg6;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniAppPermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.serviceapi.defaults.permission.BdpPermissionResult;
import com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.rtc.MiniAppRtcService;
import com.tt.miniapp.rtc.RtcOperateListener;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class OperateRtcRoomContextApiHandler extends AbstractC1794080wg7 {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    public final int getStreamTypeInt(String str) {
        int iHashCode = str.hashCode();
        if (iHashCode != 3029889) {
            if (iHashCode != 93166550) {
                if (iHashCode != 112202875 || !str.equals(UGCMonitor.TYPE_VIDEO)) {
                    return 3;
                }
                return 2;
            }
            if (!str.equals("audio")) {
                return 3;
            }
            return 1;
        }
        str.equals("both");
        return 3;
    }

    public final void doHandleStartAudioCapture(final MiniAppRtcService miniAppRtcService) {
        AuthorizeManager authorizeManager = ((AuthorizationService) getContext().getService(AuthorizationService.class)).getAuthorizeManager();
        ArrayList arrayList = new ArrayList();
        arrayList.add(MiniAppPermissions.RECORD_AUDIO);
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName(getApiName());
        builder.setAutoSystemAuth(true);
        builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(8));
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(arrayList, builder.build()), new AppAuthorizeCallback() { // from class: com.tt.miniapp.rtc.apihandler.OperateRtcRoomContextApiHandler.doHandleStartAudioCapture.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.callbackPrivacyAuthFailed(result);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.authResult.get(0).appAuthResult.isGranted) {
                    this.callbackAuthDeny();
                } else {
                    this.callbackSystemAuthDeny();
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                miniAppRtcService.startAudioCapture(new RtcOperateListener(this, null));
            }
        }, "bpea-miniapp_OperateRtcRoomHandler_permission");
    }

    public final void doHandleStartVideoCapture(final MiniAppRtcService miniAppRtcService) {
        AuthorizeManager authorizeManager = ((AuthorizationService) getContext().getService(AuthorizationService.class)).getAuthorizeManager();
        ArrayList arrayList = new ArrayList();
        arrayList.add(MiniAppPermissions.CAMERA);
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName(getApiName());
        builder.setAutoSystemAuth(true);
        builder.setNeedAuthPrivacyScopes(CollectionsKt__CollectionsJVMKt.listOf(9));
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(arrayList, builder.build()), new AppAuthorizeCallback() { // from class: com.tt.miniapp.rtc.apihandler.OperateRtcRoomContextApiHandler.doHandleStartVideoCapture.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                this.callbackPrivacyAuthFailed(result);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                if (!result.authResult.get(0).appAuthResult.isGranted) {
                    this.callbackAuthDeny();
                } else {
                    this.callbackSystemAuthDeny();
                }
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                miniAppRtcService.startVideoCapture(new RtcOperateListener(this, null));
            }
        }, "bpea-miniapp_OperateRtcRoomHandler_permission");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OperateRtcRoomContextApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1794080wg7
    public void handleApi(final C1794070wg6 paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpPool.postLogic(new Runnable() { // from class: com.tt.miniapp.rtc.apihandler.OperateRtcRoomContextApiHandler.handleApi.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
            @Override // java.lang.Runnable
            public final void run() {
                BdpAppContext context = OperateRtcRoomContextApiHandler.this.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "context");
                final MiniAppRtcService miniAppRtcService = (MiniAppRtcService) context.getService(MiniAppRtcService.class);
                C1794070wg6 c1794070wg6 = paramParser;
                final JSONObject jSONObject = c1794070wg6.LIZJ;
                if (jSONObject == null) {
                    OperateRtcRoomContextApiHandler.this.callbackParamsInvalid();
                    return;
                }
                String str = c1794070wg6.LIZIZ;
                int i = 3;
                boolean z = false;
                switch (str.hashCode()) {
                    case -1762941757:
                        if (str.equals("changeScreenSubscribeState")) {
                            if (jSONObject.optInt("state") == 1) {
                                z = true;
                            }
                            String uid = jSONObject.optString("userId");
                            if (TextUtils.isEmpty(uid)) {
                                OperateRtcRoomContextApiHandler.this.callbackParamsInvalid();
                                return;
                            }
                            if (z) {
                                Intrinsics.checkNotNullExpressionValue(uid, "uid");
                                miniAppRtcService.subscribeScreen(uid, 3);
                            } else {
                                Intrinsics.checkNotNullExpressionValue(uid, "uid");
                                miniAppRtcService.unSubscribeScreen(uid, 3);
                            }
                            OperateRtcRoomContextApiHandler.this.callbackOk();
                            return;
                        }
                        break;
                    case -1542175136:
                        if (str.equals("changeAudioCapture")) {
                            if (jSONObject.optInt("state") == 1) {
                                OperateRtcRoomContextApiHandler.this.doHandleStartAudioCapture(miniAppRtcService);
                                return;
                            } else {
                                miniAppRtcService.stopAudioCapture(new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                                return;
                            }
                        }
                        break;
                    case -1029173678:
                        if (str.equals("joinRtcRoom")) {
                            if (Build.VERSION.SDK_INT >= 31) {
                                final OperateRtcRoomContextApiHandler operateRtcRoomContextApiHandler = OperateRtcRoomContextApiHandler.this;
                                ((AuthorizationService) context.getService(AuthorizationService.class)).getAuthorizeManager().requestSystemPermission(new String[]{"android.permission.BLUETOOTH_CONNECT"}, new PermissionRequestAction() { // from class: com.tt.miniapp.rtc.apihandler.OperateRtcRoomContextApiHandler.handleApi.1.1
                                    @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                                    public void onGranted() {
                                        if (DebugUtil.DEBUG) {
                                            BdpLogger.d("OperateRtcRoomContextApiHandler", "BLUETOOTH_CONNECT granted");
                                        }
                                        operateRtcRoomContextApiHandler.doHandleJoinRoom(miniAppRtcService, jSONObject);
                                    }

                                    @Override // com.bytedance.bdp.serviceapi.defaults.permission.PermissionRequestAction
                                    public void onDenied(List<BdpPermissionResult> permissions) {
                                        Intrinsics.checkNotNullParameter(permissions, "permissions");
                                        BdpLogger.e("OperateRtcRoomContextApiHandler", "BLUETOOTH_CONNECT rejected");
                                        operateRtcRoomContextApiHandler.doHandleJoinRoom(miniAppRtcService, jSONObject);
                                    }
                                }, (String) null);
                                return;
                            } else {
                                OperateRtcRoomContextApiHandler.this.doHandleJoinRoom(miniAppRtcService, jSONObject);
                                return;
                            }
                        }
                        break;
                    case -583752016:
                        if (str.equals("updateToken")) {
                            String token = jSONObject.optString("token");
                            if (TextUtils.isEmpty(token)) {
                                OperateRtcRoomContextApiHandler.this.callbackParamsInvalid();
                                return;
                            } else {
                                Intrinsics.checkNotNullExpressionValue(token, "token");
                                miniAppRtcService.updateToken(token, new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                                return;
                            }
                        }
                        break;
                    case -548874995:
                        if (str.equals("changeUserVisibility")) {
                            miniAppRtcService.setUserVisibility(jSONObject.optBoolean("visible"), new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                            return;
                        }
                        break;
                    case -536045602:
                        if (str.equals("exitRtcRoom")) {
                            String roomId = jSONObject.optString("roomId");
                            Intrinsics.checkNotNullExpressionValue(roomId, "roomId");
                            miniAppRtcService.exitRoom(roomId, new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                            return;
                        }
                        break;
                    case -522973499:
                        if (str.equals("setVideoEncoderConfig")) {
                            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("maxSolution");
                            if (jSONObjectOptJSONObject != null) {
                                miniAppRtcService.setVideoEncoderConfig(jSONObjectOptJSONObject.optInt("width"), jSONObjectOptJSONObject.optInt("height"), jSONObjectOptJSONObject.optInt("frameRate"), new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                                if (Unit.INSTANCE != null) {
                                    return;
                                }
                            }
                            OperateRtcRoomContextApiHandler.this.callbackParamsInvalid();
                            return;
                        }
                        break;
                    case -102974949:
                        if (str.equals("changeVideoCapture")) {
                            if (jSONObject.optInt("state") == 1) {
                                OperateRtcRoomContextApiHandler.this.doHandleStartVideoCapture(miniAppRtcService);
                                return;
                            } else {
                                miniAppRtcService.stopVideoCapture(new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                                return;
                            }
                        }
                        break;
                    case 767111033:
                        if (str.equals("switchCamera")) {
                            String strOptString = jSONObject.optString("camera");
                            if (!Intrinsics.areEqual(strOptString, "back") && !Intrinsics.areEqual(strOptString, "front")) {
                                OperateRtcRoomContextApiHandler.this.callbackParamsInvalid();
                                return;
                            } else {
                                miniAppRtcService.switchCamera(strOptString.equals("back"), new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                                return;
                            }
                        }
                        break;
                    case 1025945650:
                        if (str.equals("changeStreamPublishState")) {
                            if (jSONObject.optInt("state") == 1) {
                                z = true;
                            }
                            OperateRtcRoomContextApiHandler operateRtcRoomContextApiHandler2 = OperateRtcRoomContextApiHandler.this;
                            String strOptString2 = jSONObject.optString("streamType");
                            Intrinsics.checkNotNullExpressionValue(strOptString2, "paramObj.optString(\"streamType\")");
                            int streamTypeInt = operateRtcRoomContextApiHandler2.getStreamTypeInt(strOptString2);
                            if (z) {
                                miniAppRtcService.startPublishStream(streamTypeInt, new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                                return;
                            } else {
                                miniAppRtcService.stopPublishStream(streamTypeInt, new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                                return;
                            }
                        }
                        break;
                    case 1473847070:
                        if (str.equals("changeScreenPublishState")) {
                            if (jSONObject.optInt("state") == 1) {
                                miniAppRtcService.startPublishScreen(new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                                return;
                            } else {
                                miniAppRtcService.stopPublishScreen();
                                OperateRtcRoomContextApiHandler.this.callbackOk();
                                return;
                            }
                        }
                        break;
                    case 1529492997:
                        if (str.equals("setAudioPlaybackDevice")) {
                            String strOptString3 = jSONObject.optString("device");
                            if (TextUtils.isEmpty(strOptString3)) {
                                OperateRtcRoomContextApiHandler.this.callbackParamsInvalid();
                                return;
                            }
                            if (Intrinsics.areEqual(strOptString3, "earpiece") || !Intrinsics.areEqual(strOptString3, "speakerphone")) {
                                i = 2;
                            }
                            miniAppRtcService.setAudioPlaybackDevice(i, new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                            return;
                        }
                        break;
                    case 1595490519:
                        if (str.equals("changeStreamSubscribeState")) {
                            if (jSONObject.optInt("state") == 1) {
                                z = true;
                            }
                            String uid2 = jSONObject.optString("userId");
                            OperateRtcRoomContextApiHandler operateRtcRoomContextApiHandler3 = OperateRtcRoomContextApiHandler.this;
                            String strOptString4 = jSONObject.optString("streamType");
                            Intrinsics.checkNotNullExpressionValue(strOptString4, "paramObj.optString(\"streamType\")");
                            int streamTypeInt2 = operateRtcRoomContextApiHandler3.getStreamTypeInt(strOptString4);
                            if (TextUtils.isEmpty(uid2)) {
                                OperateRtcRoomContextApiHandler.this.callbackParamsInvalid();
                                return;
                            } else if (z) {
                                Intrinsics.checkNotNullExpressionValue(uid2, "uid");
                                miniAppRtcService.subscribeStream(uid2, streamTypeInt2, new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                                return;
                            } else {
                                Intrinsics.checkNotNullExpressionValue(uid2, "uid");
                                miniAppRtcService.unSubscribeStream(uid2, streamTypeInt2, new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                                return;
                            }
                        }
                        break;
                    case 2125024743:
                        if (str.equals("setAnsMode")) {
                            miniAppRtcService.setAnsMode(jSONObject.optInt("mode", 4), new RtcOperateListener(OperateRtcRoomContextApiHandler.this, null));
                            return;
                        }
                        break;
                }
                OperateRtcRoomContextApiHandler operateRtcRoomContextApiHandler4 = OperateRtcRoomContextApiHandler.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("rtcRoom do not support asynchronous function: ");
                sb.append(paramParser.LIZIZ);
                operateRtcRoomContextApiHandler4.callbackInternalError(StringBuilderCache.release(sb));
            }
        });
    }

    public final void doHandleJoinRoom(MiniAppRtcService miniAppRtcService, JSONObject jSONObject) {
        boolean zOptBoolean;
        String roomId = jSONObject.optString("roomId");
        String userId = jSONObject.optString("userId");
        String token = jSONObject.optString("token");
        if (!TextUtils.isEmpty(roomId) && !TextUtils.isEmpty(userId) && !TextUtils.isEmpty(token)) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("roomConfig");
            boolean z = true;
            if (jSONObjectOptJSONObject != null) {
                boolean zOptBoolean2 = jSONObjectOptJSONObject.optBoolean("autoPublish", true);
                zOptBoolean = jSONObjectOptJSONObject.optBoolean("autoSubscribe", true);
                z = zOptBoolean2;
            } else {
                zOptBoolean = true;
            }
            Intrinsics.checkNotNullExpressionValue(token, "token");
            Intrinsics.checkNotNullExpressionValue(roomId, "roomId");
            Intrinsics.checkNotNullExpressionValue(userId, "userId");
            miniAppRtcService.joinRoom(true, token, roomId, userId, z, zOptBoolean, new RtcOperateListener() { // from class: com.tt.miniapp.rtc.apihandler.OperateRtcRoomContextApiHandler.doHandleJoinRoom.2
                {
                    super(OperateRtcRoomContextApiHandler.this, null);
                }

                @Override // com.tt.miniapp.rtc.RtcOperateListener
                public void onDefaultApiFail(int i, String errMsg) {
                    Intrinsics.checkNotNullParameter(errMsg, "errMsg");
                    OperateRtcRoomContextApiHandler.this.callbackJoinRoomError(errMsg);
                }
            });
            return;
        }
        callbackParamsInvalid();
    }
}
