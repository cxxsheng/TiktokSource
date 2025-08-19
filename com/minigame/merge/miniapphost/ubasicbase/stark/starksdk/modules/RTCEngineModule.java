package com.minigame.merge.miniapphost.ubasicbase.stark.starksdk.modules;

import X.C0J76;
import android.text.TextUtils;
import com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler;
import com.byted.mgl.merge.service.api.rtc.IMglRtcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.unbridge.IBridgeModule;
import com.bytedance.unbridge.UNBridge;
import com.bytedance.unbridge.UNBridgeContext;
import com.bytedance.unbridge.annotation.UNBridgeMethod;
import com.bytedance.unbridge.annotation.UNBridgeParam;
import com.minigame.merge.miniapp.monitor.report.MonitorDataCollectService;
import com.minigame.merge.miniapphost.ubasicbase.ucbase.service.rtc.SCRtcCtxManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class RTCEngineModule implements IBridgeModule {
    public final String LIZ;
    public final BdpAppContext LIZIZ;

    public RTCEngineModule(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.LIZ = "RTCEngineModule";
        this.LIZIZ = appContext;
    }

    public final void onRtcEngineStateChange(String str, JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("event", str);
            jSONObject2.put("params", jSONObject);
            UNBridge.call("OnRtcEngineStateChange", jSONObject2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.min1.ubasicbase.sta.sta2.mod1.rtc10", "ortengsta1cha", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @UNBridgeMethod(sync = true)
    public final int createRtcEngine(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("appId") String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        boolean z = true;
        BdpLogger.d(this.LIZ, "createRtcEngine");
        if (TextUtils.isEmpty(appId)) {
            appId = "5dc114b50538d600388f7b18";
        }
        BdpAppContext appContext = this.LIZIZ;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (SCRtcCtxManager.LIZ != null) {
            BdpLogger.d("RtcCtxService", "rtc engine has already created");
            return 0;
        }
        IMglRtcService iMglRtcService = (IMglRtcService) BdpManager.getInst().getService(IMglRtcService.class);
        if (iMglRtcService != null && iMglRtcService.isFeatureSupport()) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            SCRtcCtxManager.LIZ = iMglRtcService.createRtcEngine(appContext.getApplicationContext(), appId, new IMglRtcEventHandler() { // from class: X.0wwI
                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onConnectionInterrupted() {
                    SCRtcCtxManager.LIZ("connectionInterrupted", null);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onConnectionLost() {
                    SCRtcCtxManager.LIZ("connectionLost", null);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onLeaveChannel() {
                    SCRtcCtxManager.LIZ("leaveChannel", null);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onStreamPublishSucceed() {
                    SCRtcCtxManager.LIZ("streamPublishSucceed", null);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public void onExtraEvent(JSONObject jSONObject) {
                    SCRtcCtxManager.LIZ("extraEvent", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onError(int i) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("err", i);
                    SCRtcCtxManager.LIZ("error", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onFirstLocalAudioFrame(int i) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("elapsed", i);
                    SCRtcCtxManager.LIZ("firstLocalAudioFrame", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onJoinChannelSuccess(String str) {
                    SCRtcCtxManager.LIZJ = str;
                    SCRtcCtxManager.LIZ("joinChannelSuccess", new JSONObject());
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onRejoinChannelSuccess(String str) {
                    SCRtcCtxManager.LIZJ = str;
                    SCRtcCtxManager.LIZ("rejoinChannelSuccess", new JSONObject());
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onUserJoined(String str) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", str);
                    SCRtcCtxManager.LIZ("userJoined", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onWarning(int i) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("warn", i);
                    SCRtcCtxManager.LIZ("warning", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onFirstRemoteAudioFrame(String str, int i) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", str);
                    jSONObject.put("elapsed", i);
                    SCRtcCtxManager.LIZ("firstRemoteAudioFrame", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onLogReport(String str, String str2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("log_type", str);
                    jSONObject.put("log_content", str2);
                    SCRtcCtxManager.LIZ("logReport", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onUserEnableAudio(String str, boolean z2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", str);
                    jSONObject.put("enabled", z2);
                    SCRtcCtxManager.LIZ("userEnableAudio", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onUserEnableLocalAudio(String str, boolean z2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", str);
                    jSONObject.put("enabled", z2);
                    SCRtcCtxManager.LIZ("userEnableLocalAudio", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onUserMuteAudio(String str, boolean z2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", str);
                    jSONObject.put("muted", z2);
                    SCRtcCtxManager.LIZ("userMuteAudio", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onUserOffline(String str, int i) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", str);
                    jSONObject.put(MiPushCommandMessage.KEY_REASON, i);
                    SCRtcCtxManager.LIZ("userOffline", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onAudioVolumeIndication(String str, int i, int i2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", str);
                    jSONObject.put("volume", i);
                    jSONObject.put("speakerNumber", i2);
                    SCRtcCtxManager.LIZ("audioVolumeIndication", jSONObject);
                }

                @Override // com.byted.mgl.merge.service.api.rtc.IMglRtcEventHandler
                public final void onNetworkQuality(String str, int i, int i2) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("uid", SCRtcCtxManager.LIZJ);
                    jSONObject.put("txQuality", i);
                    jSONObject.put("rxQuality", i2);
                    SCRtcCtxManager.LIZ("networkQuality", jSONObject);
                }
            }, String.valueOf(appContext.getAppInfo().getAppId()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createRtcEngine success, cost time = ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            BdpLogger.d("SCRtcCtxManager", StringBuilderCache.release(sb));
            if (SCRtcCtxManager.LIZ != null) {
                ((MonitorDataCollectService) appContext.getService(MonitorDataCollectService.class)).getMonitorMetric();
                return 0;
            }
            return -1;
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
        return -1;
    }

    @UNBridgeMethod(sync = true)
    public final String operateRtcEngineSync(@UNBridgeParam("type") String type, @UNBridgeParam("dataParams") JSONObject dataParams) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(dataParams, "dataParams");
        BdpLogger.d(this.LIZ, "operateRtcEngine");
        int iLIZIZ = SCRtcCtxManager.LIZIZ(this.LIZIZ, type, dataParams, new ALambdaS972S0100000_35(this, 41));
        if (iLIZIZ != 0) {
            if (iLIZIZ != 21100) {
                if (iLIZIZ != 21103) {
                    if (iLIZIZ != 21104) {
                        if (Intrinsics.areEqual("joinRoom", type)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("join room params error, result = ");
                            sb.append(iLIZIZ);
                            return C0J76.LIZ(103, StringBuilderCache.release(sb));
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("call rtc operation fail, sdk api return errorCode = ");
                        sb2.append(iLIZIZ);
                        return C0J76.LIZ(102, StringBuilderCache.release(sb2));
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("params error, result = ");
                    sb3.append(iLIZIZ);
                    return C0J76.LIZ(103, StringBuilderCache.release(sb3));
                }
                return C0J76.LIZ(102, "permission audio fail/deny");
            }
            return C0J76.LIZ(101, "rtc engine not ready, need to call tt.getRtcEngine first");
        }
        return C0J76.LIZIZ(new HashMap());
    }

    @UNBridgeMethod
    public final void operateRtcEngine(@UNBridgeParam UNBridgeContext context, @UNBridgeParam("type") String type, @UNBridgeParam("dataParams") JSONObject dataParams) throws JSONException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(dataParams, "dataParams");
        BdpLogger.d(this.LIZ, "operateRtcEngine");
        int iLIZIZ = SCRtcCtxManager.LIZIZ(this.LIZIZ, type, dataParams, new ALambdaS972S0100000_35(this, 40));
        if (iLIZIZ != 0) {
            if (iLIZIZ != 21100) {
                if (iLIZIZ != 21103) {
                    if (iLIZIZ != 21104) {
                        if (Intrinsics.areEqual("joinRoom", type)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("join room params error, result = ");
                            sb.append(iLIZIZ);
                            context.callBackFailed(103, StringBuilderCache.release(sb));
                            return;
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("call rtc operation fail, sdk api return errorCode = ");
                        sb2.append(iLIZIZ);
                        context.callBackFailed(102, StringBuilderCache.release(sb2));
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("params error, result = ");
                    sb3.append(iLIZIZ);
                    context.callBackFailed(103, StringBuilderCache.release(sb3));
                    return;
                }
                context.callBackFailed(102, "permission audio fail/deny");
                return;
            }
            context.callBackFailed(101, "rtc engine not ready, need to call tt.getRtcEngine first");
            return;
        }
        context.callBackResult(new HashMap());
    }
}
