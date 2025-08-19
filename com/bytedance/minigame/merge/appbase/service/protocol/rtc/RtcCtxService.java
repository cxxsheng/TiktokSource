package com.bytedance.minigame.merge.appbase.service.protocol.rtc;

import com.byted.mgl.merge.service.api.rtc.IMglRtcEngine;
import com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler;
import com.byted.mgl.merge.service.api.rtc.IMglRtcService;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionRequest;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.auth.contextservice.entity.MiniGamePermissions;
import com.bytedance.bdp.appbase.auth.contextservice.manager.AuthorizeManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class RtcCtxService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public volatile IApiRuntimeBase callbackRuntime;
    public volatile int createRtcCount;
    public volatile String curUser;
    public volatile IApiRuntimeBase currentRuntime;
    public volatile IMglRtcEngine mglRtcEngine;

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        BdpLogger.i("RtcCtxService", "onDestroy");
        IMglRtcEngine iMglRtcEngine = this.mglRtcEngine;
        if (iMglRtcEngine != null) {
            iMglRtcEngine.destroy();
        }
        this.curUser = "";
        this.mglRtcEngine = null;
        this.currentRuntime = null;
        this.callbackRuntime = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RtcCtxService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final void adjustRtcVolume(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRtcVolume vol is ");
        sb.append(i);
        BdpLogger.d("RtcCtxService", StringBuilderCache.release(sb));
        IMglRtcEngine iMglRtcEngine = this.mglRtcEngine;
        if (iMglRtcEngine != null) {
            iMglRtcEngine.adjustPlaybackSignalVolume(i * 10);
        }
        IMglRtcEngine iMglRtcEngine2 = this.mglRtcEngine;
        if (iMglRtcEngine2 != null) {
            iMglRtcEngine2.adjustRemotePlaybackSignalVolume(this.curUser, i * 10);
        }
    }

    public final int createRtcEngine(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        boolean z = true;
        if (this.mglRtcEngine != null) {
            BdpLogger.d("RtcCtxService", "rtc engine has already created");
            return 0;
        }
        IMglRtcService iMglRtcService = (IMglRtcService) BdpManager.getInst().getService(IMglRtcService.class);
        if (iMglRtcService != null && iMglRtcService.isFeatureSupport()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.mglRtcEngine = iMglRtcService.createRtcEngine(getAppContext().getApplicationContext(), appId, new IMglRtcEventHandler() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.rtc.RtcCtxService.createRtcEngine.1
                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onConnectionInterrupted() {
                    RtcCtxService.this.onRtcEngineStateChange("connectionInterrupted", null);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onConnectionLost() {
                    RtcCtxService.this.onRtcEngineStateChange("connectionLost", null);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onLeaveChannel() {
                    RtcCtxService.this.onRtcEngineStateChange("leaveChannel", null);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onStreamPublishSucceed() {
                    RtcCtxService.this.onRtcEngineStateChange("streamPublishSucceed", null);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onExtraEvent(JSONObject jSONObject) {
                    RtcCtxService.this.onRtcEngineStateChange("extraEvent", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onError(int i) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("err", i);
                    RtcCtxService.this.onRtcEngineStateChange("error", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onFirstLocalAudioFrame(int i) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("elapsed", i);
                    RtcCtxService.this.onRtcEngineStateChange("firstLocalAudioFrame", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onJoinChannelSuccess(String str) {
                    RtcCtxService.this.curUser = str;
                    RtcCtxService.this.onRtcEngineStateChange("joinChannelSuccess", new JSONObject());
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onRejoinChannelSuccess(String str) {
                    RtcCtxService.this.curUser = str;
                    RtcCtxService.this.onRtcEngineStateChange("rejoinChannelSuccess", new JSONObject());
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onUserJoined(String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", str);
                    RtcCtxService.this.onRtcEngineStateChange("userJoined", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onWarning(int i) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("warn", i);
                    RtcCtxService.this.onRtcEngineStateChange("warning", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onFirstRemoteAudioFrame(String str, int i) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", str);
                    jSONObject.put("elapsed", i);
                    RtcCtxService.this.onRtcEngineStateChange("firstRemoteAudioFrame", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onLogReport(String str, String str2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("log_type", str);
                    jSONObject.put("log_content", str2);
                    RtcCtxService.this.onRtcEngineStateChange("logReport", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onUserEnableAudio(String str, boolean z2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", str);
                    jSONObject.put("enabled", z2);
                    RtcCtxService.this.onRtcEngineStateChange("userEnableAudio", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onUserEnableLocalAudio(String str, boolean z2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", str);
                    jSONObject.put("enabled", z2);
                    RtcCtxService.this.onRtcEngineStateChange("userEnableLocalAudio", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onUserMuteAudio(String str, boolean z2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", str);
                    jSONObject.put("muted", z2);
                    RtcCtxService.this.onRtcEngineStateChange("userMuteAudio", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onUserOffline(String str, int i) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", str);
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, i);
                    RtcCtxService.this.onRtcEngineStateChange("userOffline", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onAudioVolumeIndication(String str, int i, int i2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    if (str == null) {
                        str = RtcCtxService.this.curUser;
                    }
                    jSONObject.put("uid", str);
                    jSONObject.put("volume", i);
                    jSONObject.put("speakerNumber", i2);
                    RtcCtxService.this.onRtcEngineStateChange("audioVolumeIndication", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onNetworkQuality(String str, int i, int i2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", RtcCtxService.this.curUser);
                    jSONObject.put("txQuality", i);
                    jSONObject.put("rxQuality", i2);
                    RtcCtxService.this.onRtcEngineStateChange("networkQuality", jSONObject);
                }
            }, String.valueOf(getAppContext().getAppInfo().getAppId()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createRtcEngine success, cost time = ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            BdpLogger.d("RtcCtxService", StringBuilderCache.release(sb));
            if (this.mglRtcEngine == null) {
                return 21102;
            }
            this.createRtcCount++;
            return 0;
        }
        Object[] objArr = new Object[1];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mglRtcService is null = ");
        if (iMglRtcService != null) {
            z = false;
        }
        sb2.append(z);
        sb2.append(", or feature not support in current app.");
        objArr[0] = StringBuilderCache.release(sb2);
        BdpLogger.i("RtcCtxService", objArr);
        return 21101;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onRtcEngineStateChange(final java.lang.String r7, final org.json.JSONObject r8) {
        /*
            r6 = this;
            com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase r5 = r6.currentRuntime
            com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase r4 = r6.callbackRuntime
            if (r5 == 0) goto L56
            if (r4 == 0) goto L56
            int r1 = r7.hashCode()
            r0 = -1551853238(0xffffffffa380994a, float:-1.3942708E-17)
            r3 = 0
            r2 = 1
            if (r1 == r0) goto L60
            r0 = -305487683(0xffffffffedcaa0bd, float:-7.8387866E27)
            if (r1 == r0) goto L57
            r0 = 1873156684(0x6fa61a4c, float:1.02812605E29)
            if (r1 != r0) goto L34
            java.lang.String r0 = "leaveChannel"
            boolean r0 = r7.equals(r0)
            if (r0 == 0) goto L34
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getAppContext()
            java.lang.Class<com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService> r0 = com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService r0 = (com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService) r0
            r0.setVolumeControlStream(r2, r3)
        L34:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onRtcEngineStateChange event = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            r2[r0] = r1
            java.lang.String r0 = "RtcCtxService"
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r0, r2)
            com.bytedance.minigame.merge.appbase.service.protocol.rtc.RtcCtxService$onRtcEngineStateChange$1 r0 = new com.bytedance.minigame.merge.appbase.service.protocol.rtc.RtcCtxService$onRtcEngineStateChange$1
            r0.<init>()
            com.bytedance.bdp.appbase.base.bdptask.BdpPool.execute(r0)
        L56:
            return
        L57:
            java.lang.String r0 = "rejoinChannelSuccess"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L69
            goto L34
        L60:
            java.lang.String r0 = "joinChannelSuccess"
            boolean r0 = r7.equals(r0)
            if (r0 != 0) goto L69
            goto L34
        L69:
            com.bytedance.bdp.appbase.context.BdpAppContext r1 = r6.getAppContext()
            java.lang.Class<com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService> r0 = com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService.class
            com.bytedance.bdp.appbase.context.service.ContextService r1 = r1.getService(r0)
            com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService r1 = (com.bytedance.minigame.merge.app.minigame.basic.volume.VolumeControlService) r1
            r0 = 2
            r1.setVolumeControlStream(r0, r3)
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.service.protocol.rtc.RtcCtxService.onRtcEngineStateChange(java.lang.String, org.json.JSONObject):void");
    }

    private final void joinRtcRoom(final String str, final String str2, final String str3, final Function1<? super Integer, Unit> function1) {
        AuthorizeManager authorizeManager = ((AuthorizationService) getAppContext().getService(AuthorizationService.class)).getAuthorizeManager();
        ArrayList arrayList = new ArrayList();
        arrayList.add(MiniGamePermissions.RECORD_AUDIO);
        AppPermissionRequest.RequestExtra.Builder builder = new AppPermissionRequest.RequestExtra.Builder();
        builder.setApiName("joinRoom");
        builder.setAutoSystemAuth(true);
        authorizeManager.requestBdpAppPermission(new AppPermissionRequest(arrayList, builder.build()), new AppAuthorizeCallback() { // from class: com.bytedance.minigame.merge.appbase.service.protocol.rtc.RtcCtxService.joinRtcRoom.1
            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onDenied(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                function1.invoke(21103);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> result) {
                Intrinsics.checkNotNullParameter(result, "result");
                function1.invoke(21103);
            }

            @Override // com.bytedance.bdp.appbase.auth.contextservice.callback.AppAuthorizeCallback
            public void onGranted(AppPermissionResult result) {
                Intrinsics.checkNotNullParameter(result, "result");
                IMglRtcEngine iMglRtcEngine = RtcCtxService.this.mglRtcEngine;
                if (iMglRtcEngine != null) {
                    function1.invoke(Integer.valueOf(iMglRtcEngine.joinChannel(str, str2, str3)));
                }
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void operateRtcEngine(String type, JSONObject data, IApiRuntimeBase curRuntime, IApiRuntimeBase apiRuntime, Function1<? super Integer, Unit> onResult) {
        IMglRtcEngine iMglRtcEngine;
        IMglRtcEngine iMglRtcEngine2;
        IMglRtcEngine iMglRtcEngine3;
        IMglRtcEngine iMglRtcEngine4;
        IMglRtcEngine iMglRtcEngine5;
        IMglRtcEngine iMglRtcEngine6;
        IMglRtcEngine iMglRtcEngine7;
        IMglRtcEngine iMglRtcEngine8;
        IMglRtcEngine iMglRtcEngine9;
        IMglRtcEngine iMglRtcEngine10;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(curRuntime, "curRuntime");
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("operateRtcEngine，type is ");
        sb.append(type);
        sb.append(" and data is ");
        sb.append(data);
        BdpLogger.d("RtcCtxService", StringBuilderCache.release(sb));
        this.currentRuntime = curRuntime;
        this.callbackRuntime = apiRuntime;
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 21100;
        int iMuteRemoteAudioStream = 21104;
        switch (type.hashCode()) {
            case -1981289072:
                if (type.equals("setEnableLocalAudio") && (iMglRtcEngine10 = this.mglRtcEngine) != null) {
                    intRef.element = iMglRtcEngine10.setEnableLocalAudio(data.optBoolean("enable"));
                    break;
                }
                break;
            case -1884369884:
                if (type.equals("adjustRecordingSignalVolume") && (iMglRtcEngine9 = this.mglRtcEngine) != null) {
                    intRef.element = iMglRtcEngine9.adjustRecordingSignalVolume(data.optInt("volume", 100));
                    break;
                }
                break;
            case -1717417545:
                if (type.equals("muteRemoteAudioStream") && (iMglRtcEngine8 = this.mglRtcEngine) != null) {
                    String strOptString = data.optString("uid", "");
                    boolean zOptBoolean = data.optBoolean("enable");
                    if (strOptString != null && !StringsKt__StringsKt.isBlank(strOptString)) {
                        iMuteRemoteAudioStream = iMglRtcEngine8.muteRemoteAudioStream(strOptString, zOptBoolean);
                    }
                    intRef.element = iMuteRemoteAudioStream;
                    break;
                }
                break;
            case -1401803483:
                if (type.equals("joinRoom")) {
                    String strOptString2 = data.optString("roomId", "");
                    String strOptString3 = data.optString("uid", "");
                    String strOptString4 = data.optString("token", "");
                    if (strOptString2 != null && !StringsKt__StringsKt.isBlank(strOptString2) && strOptString3 != null && !StringsKt__StringsKt.isBlank(strOptString3) && strOptString4 != null && !StringsKt__StringsKt.isBlank(strOptString4)) {
                        if (this.mglRtcEngine != null) {
                            joinRtcRoom(strOptString4, strOptString2, strOptString3, new ALambdaS888S0100000_4(intRef, 110));
                            break;
                        }
                    } else {
                        intRef.element = 21104;
                        break;
                    }
                }
                break;
            case -1216784823:
                if (type.equals("enableAudioVolumeIndication") && (iMglRtcEngine7 = this.mglRtcEngine) != null) {
                    intRef.element = iMglRtcEngine7.enableAudioVolumeIndication(data.optInt("interval", CameraPositionSearchWaitTime.DEFAULT));
                    break;
                }
                break;
            case -1035105332:
                if (type.equals("adjustPlaybackSignalVolume") && (iMglRtcEngine6 = this.mglRtcEngine) != null) {
                    intRef.element = iMglRtcEngine6.adjustPlaybackSignalVolume(data.optInt("volume", 100));
                    break;
                }
                break;
            case -428217660:
                if (type.equals("muteLocalAudioStream") && (iMglRtcEngine5 = this.mglRtcEngine) != null) {
                    intRef.element = iMglRtcEngine5.muteLocalAudioStream(data.optBoolean("enable"));
                    break;
                }
                break;
            case 426457681:
                if (type.equals("setEnableAudio") && (iMglRtcEngine4 = this.mglRtcEngine) != null) {
                    intRef.element = iMglRtcEngine4.setEnableAudio(data.optBoolean("enable", false));
                    break;
                }
                break;
            case 723908714:
                if (type.equals("extraEvent") && (iMglRtcEngine3 = this.mglRtcEngine) != null) {
                    intRef.element = iMglRtcEngine3.extraEvent(data);
                    break;
                }
                break;
            case 1150460648:
                if (type.equals("muteAllRemoteAudioStream") && (iMglRtcEngine2 = this.mglRtcEngine) != null) {
                    intRef.element = iMglRtcEngine2.muteAllRemoteAudioStream(data.optBoolean("enable"));
                    break;
                }
                break;
            case 1557372922:
                if (type.equals("destroy")) {
                    IMglRtcEngine iMglRtcEngine11 = this.mglRtcEngine;
                    if (iMglRtcEngine11 != null) {
                        intRef.element = iMglRtcEngine11.destroy();
                    }
                    this.mglRtcEngine = null;
                    break;
                }
                break;
            case 1661210674:
                if (type.equals("leaveRoom") && (iMglRtcEngine = this.mglRtcEngine) != null) {
                    intRef.element = iMglRtcEngine.leaveChannel();
                    break;
                }
                break;
        }
        onResult.invoke(Integer.valueOf(intRef.element));
    }
}
