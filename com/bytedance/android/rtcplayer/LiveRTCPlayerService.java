package com.bytedance.android.rtcplayer;

import X.C0P0Z;
import X.C642020P0b;
import X.C642030P0c;
import X.InterfaceC642010P0a;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IMiddleWareHostContext;
import com.bytedance.android.livesdk.player.rtcplay.ILiveRTCPlayerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.bytertc.engine.IWTNStream;
import com.ss.bytertc.engine.IWTNStreamEventHandler;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.data.DataMessageSourceType;
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.data.WTNPlayState;
import com.ss.bytertc.engine.data.WTNPlayStateChangeReason;
import com.ss.bytertc.engine.data.WTNPushState;
import com.ss.bytertc.engine.data.WTNPushStateChangeReason;
import com.ss.bytertc.engine.data.WTNRemoteAudioState;
import com.ss.bytertc.engine.data.WTNRemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.WTNRemoteVideoState;
import com.ss.bytertc.engine.data.WTNRemoteVideoStateChangeReason;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.type.RemoteAudioStats;
import com.ss.bytertc.engine.type.RemoteVideoStats;
import com.ss.bytertc.engine.video.VideoRenderColorFilter;
import java.nio.ByteBuffer;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class LiveRTCPlayerService implements ILiveRTCPlayerService {
    public static final C642030P0c Companion = new Object() { // from class: X.0P0c
    };
    public static RTCEngine rtcEngineInstance;
    public final Map<String, InterfaceC642010P0a> rtcCallbacks;
    public final C642020P0b rtcEngineEventHandler;
    public final C0P0Z wtnEventHandler;
    public final Map<String, IWTNStream> wtnStreams;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0P0b] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0P0Z] */
    public LiveRTCPlayerService() {
        ServiceManager.registerService(ILiveRTCPlayerService.class, this);
        this.wtnStreams = new LinkedHashMap();
        this.rtcCallbacks = new LinkedHashMap();
        this.rtcEngineEventHandler = new IRTCEngineEventHandler() { // from class: X.0P0b
            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public final void onError(int i) {
            }
        };
        this.wtnEventHandler = new IWTNStreamEventHandler() { // from class: X.0P0Z
            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNDataMessageReceived(String str, ByteBuffer byteBuffer, DataMessageSourceType dataMessageSourceType) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNFirstRemoteAudioFrame(String str) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNPlayStateChanged(String str, WTNPlayState wTNPlayState, WTNPlayState wTNPlayState2, WTNPlayStateChangeReason wTNPlayStateChangeReason, int i) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNPushStateChanged(String str, WTNPushState wTNPushState, WTNPushState wTNPushState2, WTNPushStateChangeReason wTNPushStateChangeReason, int i) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNRemoteAudioStateChanged(String str, WTNRemoteAudioState wTNRemoteAudioState, WTNRemoteAudioStateChangeReason wTNRemoteAudioStateChangeReason) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNRemoteAudioStats(String str, RemoteAudioStats remoteAudioStats) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNRemoteVideoStateChanged(String str, WTNRemoteVideoState wTNRemoteVideoState, WTNRemoteVideoStateChangeReason wTNRemoteVideoStateChangeReason) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNRemoteVideoStats(String str, RemoteVideoStats remoteVideoStats) {
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNFirstRemoteVideoFrameDecoded(String str, VideoFrameInfo videoFrameInfo) {
                InterfaceC642010P0a interfaceC642010P0a;
                if (this.LIZ.rtcCallbacks.containsKey(str) && (interfaceC642010P0a = this.LIZ.rtcCallbacks.get(str)) != null) {
                    interfaceC642010P0a.LIZIZ(videoFrameInfo, str);
                }
            }

            @Override // com.ss.bytertc.engine.IWTNStreamEventHandler
            public final void onWTNSEIMessageReceived(String str, int i, ByteBuffer byteBuffer) {
                InterfaceC642010P0a interfaceC642010P0a;
                if (this.LIZ.rtcCallbacks.containsKey(str) && (interfaceC642010P0a = this.LIZ.rtcCallbacks.get(str)) != null) {
                    interfaceC642010P0a.LIZ(str, byteBuffer);
                }
            }
        };
    }

    @Override // com.bytedance.android.livesdk.player.rtcplay.ILiveRTCPlayerService
    public void releaseWtnStream(String str) {
        if (this.wtnStreams.containsKey(str)) {
            this.wtnStreams.remove(str);
        }
        if (this.rtcCallbacks.containsKey(str)) {
            this.rtcCallbacks.remove(str);
        }
    }

    @Override // com.bytedance.android.livesdk.player.rtcplay.ILiveRTCPlayerService
    public boolean initRtcEngine(Context context) throws JSONException {
        if (rtcEngineInstance == null) {
            JSONObject jSONObject = new JSONObject();
            String serverDeviceId = ((IMiddleWareHostContext) ServiceManager.LJIIJ(IMiddleWareHostContext.class)).getServerDeviceId();
            if (serverDeviceId == null) {
                serverDeviceId = "";
            }
            jSONObject.put("rtc.device_id", serverDeviceId);
            jSONObject.put("rtc.env", 0);
            EngineConfig engineConfig = new EngineConfig();
            engineConfig.context = context;
            engineConfig.appID = "d926522026314752bb721d08";
            engineConfig.parameters = jSONObject;
            RTCEngine rTCEngineCreateRTCEngineMulti = RTCEngine.createRTCEngineMulti(engineConfig, this.rtcEngineEventHandler);
            rtcEngineInstance = rTCEngineCreateRTCEngineMulti;
            if (rTCEngineCreateRTCEngineMulti != null) {
                rTCEngineCreateRTCEngineMulti.setBusinessId("audience_wtn_live");
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("rtc.scene_tag", "audience_wtn_live");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.rtcplayer.LiveRTCPlayerService", "initRtcEngine", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            RTCEngine rTCEngine = rtcEngineInstance;
            if (rTCEngine != null) {
                rTCEngine.setRuntimeParameters(jSONObject2);
            }
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            try {
                jSONObject4.put("enable", true);
                jSONObject4.put("report_interval", 20000);
                jSONObject4.put("delay_window_size", 1000);
                jSONObject4.put("video_stall_threshold", CameraPositionSearchWaitTime.DEFAULT);
                jSONObject4.put("audio_stall_threshold", CameraPositionSearchWaitTime.DEFAULT);
                jSONObject3.put("rtc.custom_wtn_live_report", jSONObject4);
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.rtcplayer.LiveRTCPlayerService", "initRtcEngine", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            RTCEngine rTCEngine2 = rtcEngineInstance;
            if (rTCEngine2 != null) {
                rTCEngine2.setRuntimeParameters(jSONObject3);
            }
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.player.rtcplay.ILiveRTCPlayerService
    public void setRtcCallback(String str, InterfaceC642010P0a interfaceC642010P0a) {
        this.rtcCallbacks.put(str, interfaceC642010P0a);
    }

    @Override // com.bytedance.android.livesdk.player.rtcplay.ILiveRTCPlayerService
    public void setWtnStreamPlayMute(String str, boolean z) {
        IWTNStream iWTNStream;
        int i;
        Map<String, IWTNStream> map = this.wtnStreams;
        if (map != null && map.containsKey(str) && (iWTNStream = this.wtnStreams.get(str)) != null) {
            if (z) {
                i = 0;
            } else {
                i = 100;
            }
            iWTNStream.setWTNRemoteAudioPlaybackVolume(str, i);
        }
    }

    @Override // com.bytedance.android.livesdk.player.rtcplay.ILiveRTCPlayerService
    public void setWtnStreamPlaySurface(String str, Surface surface) {
        if (this.wtnStreams.containsKey(str)) {
            VideoCanvas videoCanvas = new VideoCanvas();
            videoCanvas.renderView = null;
            videoCanvas.renderSurface = surface;
            videoCanvas.renderMode = 2;
            IWTNStream iWTNStream = this.wtnStreams.get(str);
            if (iWTNStream != null) {
                iWTNStream.setWTNRemoteVideoCanvas(str, videoCanvas);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.player.rtcplay.ILiveRTCPlayerService
    public void playWtnStream(String str, boolean z, boolean z2) {
        IWTNStream wTNStream;
        if (!this.wtnStreams.containsKey(str)) {
            Map<String, IWTNStream> map = this.wtnStreams;
            RTCEngine rTCEngine = rtcEngineInstance;
            if (rTCEngine != null) {
                wTNStream = rTCEngine.getWTNStream();
            } else {
                wTNStream = null;
            }
            map.put(str, wTNStream);
        }
        IWTNStream iWTNStream = this.wtnStreams.get(str);
        if (iWTNStream != null) {
            iWTNStream.setWTNStreamEventHandler(this.wtnEventHandler);
        }
        IWTNStream iWTNStream2 = this.wtnStreams.get(str);
        if (iWTNStream2 != null) {
            iWTNStream2.startPlayWTN(str, "", false, false);
        }
    }

    @Override // com.bytedance.android.livesdk.player.rtcplay.ILiveRTCPlayerService
    public void setWTNRemoteVideoRenderColorFilter(String str, List<Bitmap> list, List<Float> list2) {
        Bitmap bitmap;
        float fFloatValue;
        Float f;
        if (this.wtnStreams.containsKey(str)) {
            VideoRenderColorFilter videoRenderColorFilter = new VideoRenderColorFilter();
            if (list != null) {
                bitmap = list.get(0);
            } else {
                bitmap = null;
            }
            videoRenderColorFilter.lut = bitmap;
            if (list2 != null && (f = (Float) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            videoRenderColorFilter.strength = fFloatValue;
            IWTNStream iWTNStream = this.wtnStreams.get(str);
            if (iWTNStream != null) {
                iWTNStream.setWTNRemoteVideoRenderColorFilter(str, videoRenderColorFilter);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.player.rtcplay.ILiveRTCPlayerService
    public void stopPlayWtnStream(String str, boolean z, boolean z2) {
        if (this.wtnStreams.containsKey(str)) {
            IWTNStream iWTNStream = this.wtnStreams.get(str);
            if (iWTNStream != null) {
                iWTNStream.setWTNStreamEventHandler(null);
            }
            IWTNStream iWTNStream2 = this.wtnStreams.get(str);
            if (iWTNStream2 != null) {
                iWTNStream2.stopPlayWTN(str);
            }
        }
    }
}
