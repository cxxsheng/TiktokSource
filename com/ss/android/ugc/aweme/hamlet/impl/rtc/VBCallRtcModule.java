package com.ss.android.ugc.aweme.hamlet.impl.rtc;

import X.C12TQ;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.ezpermission.EzPermission;
import com.bytedance.ies.ezpermission.core.EzPermissionRequestBuilder;
import com.bytedance.ies.ezpermission.core.PermissionResultListener;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper;
import com.ss.android.ugc.aweme.hamlet.impl.rtc.HamletWorldRtcMgr;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.VBridgeContext;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeMethod;
import com.ss.android.ugc.aweme.hamlet.impl.vbridge.annotation.VBridgeParam;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldActivity;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class VBCallRtcModule implements IVBridgeModule {
    public final String CERT;
    public final String TAG;
    public final C12TQ callRemote;
    public final String tunnel;

    @Override // com.ss.android.ugc.aweme.hamlet.impl.vbridge.IVBridgeModule
    public String getBridgeTunnel() {
        return this.tunnel;
    }

    @VBridgeMethod(callName = "destroyRtcEngine")
    public final void destroyRtcEngine(@VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12Tt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.callRemote.LJIILL();
                boolean zLIZLLL = HamletWorldRtcMgr.LIZ.LIZLLL();
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zLIZLLL);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    @VBridgeMethod(callName = "disableLocalAudioRtc")
    public final void disableLocalAudioRtc(@VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12Tw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.callRemote.LJIILL();
                boolean zLJ = HamletWorldRtcMgr.LJ();
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zLJ);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    @VBridgeMethod(callName = "enableLocalAudioRtc")
    public final void enableLocalAudioRtc(@VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12Tr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.callRemote.LJIILL();
                WorldActivity worldActivity = C12R8.LIZJ;
                if (worldActivity != null && !worldActivity.isFinishing()) {
                    WorldActivity worldActivity2 = C12R8.LIZJ;
                    Intrinsics.checkNotNull(worldActivity2);
                    if (EzPermission.isGranted(worldActivity2, "android.permission.RECORD_AUDIO")) {
                        boolean zLJFF = HamletWorldRtcMgr.LJFF();
                        VBridgeContext vBridgeContext = context;
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("result", zLJFF);
                        vBridgeContext.callBackResult(jSONObject);
                        return;
                    }
                    WorldActivity worldActivity3 = C12R8.LIZJ;
                    Intrinsics.checkNotNull(worldActivity3);
                    EzPermissionRequestBuilder ezPermissionRequestBuilderWith = EzPermission.with(worldActivity3, TokenCert.Companion.with(this.a.CERT));
                    ezPermissionRequestBuilderWith.permissions("android.permission.RECORD_AUDIO");
                    final VBridgeContext vBridgeContext2 = context;
                    ezPermissionRequestBuilderWith.request(new PermissionResultListener() { // from class: X.12Ts
                        @Override // com.bytedance.ies.ezpermission.core.PermissionResultListener
                        public final void onResult(boolean z, List<String> list, List<String> list2) throws JSONException {
                            Intrinsics.checkNotNullParameter(list, "<unused var>");
                            Intrinsics.checkNotNullParameter(list2, "<unused var>");
                            if (z) {
                                boolean zLJFF2 = HamletWorldRtcMgr.LJFF();
                                VBridgeContext vBridgeContext3 = vBridgeContext2;
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("result", zLJFF2);
                                vBridgeContext3.callBackResult(jSONObject2);
                                return;
                            }
                            VBridgeContext vBridgeContext4 = vBridgeContext2;
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("result", false);
                            jSONObject3.put("message", "need audio record permission");
                            vBridgeContext4.callBackResult(jSONObject3);
                        }
                    });
                    return;
                }
                VBridgeContext vBridgeContext3 = context;
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("result", false);
                vBridgeContext3.callBackResult(jSONObject2);
            }
        });
    }

    @VBridgeMethod(callName = "getRtcDebugInfo")
    public final void getRtcDebugInfo(@VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12Tu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                String strCurAppId;
                String strCurChannelId;
                String strCurUserId;
                boolean zIsMuteLocalAudio;
                this.a.callRemote.LJIILL();
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                String strCurToken = "";
                if (HamletWorldRtcMgr.LJIIIZ()) {
                    strCurAppId = C12U8.LJIIIZ;
                } else {
                    Hive.INSTANCE.getClass();
                    IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
                    if (iHamletRtcWrapper != null) {
                        strCurAppId = iHamletRtcWrapper.curAppId();
                    } else {
                        LogUtil.LIZIZ("HamletWorldRtcImpl", "curAppId rtcWrapper is null");
                        strCurAppId = "";
                    }
                }
                jSONObject2.put("rtc_appId", strCurAppId);
                if (HamletWorldRtcMgr.LJIIIZ()) {
                    strCurChannelId = C12U8.LJIIIIZZ;
                } else {
                    Hive.INSTANCE.getClass();
                    IHamletRtcWrapper iHamletRtcWrapper2 = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
                    if (iHamletRtcWrapper2 != null) {
                        strCurChannelId = iHamletRtcWrapper2.curChannelId();
                    } else {
                        LogUtil.LIZIZ("HamletWorldRtcImpl", "curChannelId rtcWrapper is null");
                        strCurChannelId = "";
                    }
                }
                jSONObject2.put("rtc_channelId", strCurChannelId);
                if (HamletWorldRtcMgr.LJIIIZ()) {
                    strCurUserId = C12U8.LJII;
                } else {
                    Hive.INSTANCE.getClass();
                    IHamletRtcWrapper iHamletRtcWrapper3 = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
                    if (iHamletRtcWrapper3 != null) {
                        strCurUserId = iHamletRtcWrapper3.curUserId();
                    } else {
                        LogUtil.LIZIZ("HamletWorldRtcImpl", "curUserId rtcWrapper is null");
                        strCurUserId = "";
                    }
                }
                jSONObject2.put("rtc_userId", strCurUserId);
                if (HamletWorldRtcMgr.LJIIIZ()) {
                    strCurToken = C12U8.LJIIJ;
                } else {
                    Hive.INSTANCE.getClass();
                    IHamletRtcWrapper iHamletRtcWrapper4 = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
                    if (iHamletRtcWrapper4 != null) {
                        strCurToken = iHamletRtcWrapper4.curToken();
                    } else {
                        LogUtil.LIZIZ("HamletWorldRtcImpl", "curToken rtcWrapper is null");
                    }
                }
                jSONObject2.put("rtc_token", strCurToken);
                jSONObject2.put("isEnableLocalAudio", HamletWorldRtcMgr.LJII());
                jSONObject2.put("hasJoinedRoom", HamletWorldRtcMgr.LJI());
                jSONObject2.put("isMuteAllRemoteAudio", HamletWorldRtcMgr.LJIIIIZZ());
                if (HamletWorldRtcMgr.LJIIIZ()) {
                    zIsMuteLocalAudio = C12U8.LJIILLIIL;
                } else {
                    Hive.INSTANCE.getClass();
                    IHamletRtcWrapper iHamletRtcWrapper5 = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
                    if (iHamletRtcWrapper5 != null) {
                        zIsMuteLocalAudio = iHamletRtcWrapper5.isMuteLocalAudio();
                    } else {
                        LogUtil.LIZIZ("HamletWorldRtcImpl", "isMuteLocalAudio rtcWrapper is null");
                        zIsMuteLocalAudio = false;
                    }
                }
                jSONObject2.put("isMuteLocalAudio", zIsMuteLocalAudio);
                jSONObject.put("data", jSONObject2);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    @VBridgeMethod(callName = "leaveRtcChannel")
    public final void leaveRtcChannel(@VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12U4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.callRemote.LJIILL();
                boolean zLJIIL = HamletWorldRtcMgr.LJIIL();
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zLJIIL);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    @VBridgeMethod(callName = "muteAllRemoteAudioStreamRtc")
    public final void muteAllRemoteAudioStreamRtc(@VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12U5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.callRemote.LJIILL();
                boolean zLJIILJJIL = HamletWorldRtcMgr.LJIILJJIL();
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zLJIILJJIL);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    @VBridgeMethod(callName = "muteLocalAudioStreamRtc")
    public final void muteLocalAudioStreamRtc(@VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12U6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.callRemote.LJIILL();
                boolean zLJIILL = HamletWorldRtcMgr.LJIILL();
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zLJIILL);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    @VBridgeMethod(callName = "unmuteAllRemoteAudioStreamRtc")
    public final void unMuteAllRemoteAudioStreamRtc(@VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12U7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.callRemote.LJIILL();
                boolean zLJIILLIIL = HamletWorldRtcMgr.LJIILLIIL();
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zLJIILLIIL);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    @VBridgeMethod(callName = "unmuteLocalAudioStreamRtc")
    public final void unMuteLocalAudioStreamRtc(@VBridgeParam final VBridgeContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12U2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean zUnmuteLocalAudioStream;
                this.a.callRemote.LJIILL();
                if (HamletWorldRtcMgr.LJIIIZ()) {
                    zUnmuteLocalAudioStream = C12U8.LIZ.unmuteLocalAudioStream();
                } else {
                    Hive.INSTANCE.getClass();
                    IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
                    if (iHamletRtcWrapper != null) {
                        zUnmuteLocalAudioStream = iHamletRtcWrapper.unmuteLocalAudioStream();
                    } else {
                        LogUtil.LIZIZ("HamletWorldRtcImpl", "unmuteLocalAudioStream rtcWrapper is null");
                        zUnmuteLocalAudioStream = false;
                    }
                }
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zUnmuteLocalAudioStream);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    public VBCallRtcModule(String tunnel) {
        Intrinsics.checkNotNullParameter(tunnel, "tunnel");
        this.tunnel = tunnel;
        this.TAG = "VBCallRtcModule";
        this.CERT = "bpea-hamlet-request-record-audio";
        this.callRemote = new C12TQ(tunnel);
    }

    @VBridgeMethod(callName = "adjustPlaybackSignalVolumeRtc")
    public final void adjustPlaybackSignalVolumeRtc(@VBridgeParam final VBridgeContext context, @VBridgeParam("volume") final int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12Tz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean zAdjustPlaybackSignalVolume;
                this.a.callRemote.LJIILL();
                int i2 = i;
                if (HamletWorldRtcMgr.LJIIIZ()) {
                    zAdjustPlaybackSignalVolume = C12U8.LIZ.adjustPlaybackSignalVolume(i2);
                } else {
                    Hive.INSTANCE.getClass();
                    IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
                    if (iHamletRtcWrapper != null) {
                        zAdjustPlaybackSignalVolume = iHamletRtcWrapper.adjustPlaybackSignalVolume(i2);
                    } else {
                        LogUtil.LIZIZ("HamletWorldRtcImpl", "adjustPlaybackSignalVolume rtcWrapper is null");
                        zAdjustPlaybackSignalVolume = false;
                    }
                }
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zAdjustPlaybackSignalVolume);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    @VBridgeMethod(callName = "adjustRecordingSignalVolumeRtc")
    public final void adjustRecordingSignalVolumeRtc(@VBridgeParam final VBridgeContext context, @VBridgeParam("volume") final int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12U0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean zAdjustRecordingSignalVolume;
                this.a.callRemote.LJIILL();
                int i2 = i;
                if (HamletWorldRtcMgr.LJIIIZ()) {
                    zAdjustRecordingSignalVolume = C12U8.LIZ.adjustRecordingSignalVolume(i2);
                } else {
                    Hive.INSTANCE.getClass();
                    IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
                    if (iHamletRtcWrapper != null) {
                        zAdjustRecordingSignalVolume = iHamletRtcWrapper.adjustRecordingSignalVolume(i2);
                    } else {
                        LogUtil.LIZIZ("HamletWorldRtcImpl", "adjustRecordingSignalVolume rtcWrapper is null");
                        zAdjustRecordingSignalVolume = false;
                    }
                }
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zAdjustRecordingSignalVolume);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    @VBridgeMethod(callName = "enableAudioVolumeIndicationRtc")
    public final void enableAudioVolumeIndicationRtc(@VBridgeParam final VBridgeContext context, @VBridgeParam("interval") final int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        HamletPool.LIZJ(new Runnable() { // from class: X.12U1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean zEnableAudioVolumeIndication;
                this.a.callRemote.LJIILL();
                int i2 = i;
                if (HamletWorldRtcMgr.LJIIIZ()) {
                    zEnableAudioVolumeIndication = C12U8.LIZ.enableAudioVolumeIndication(i2);
                } else {
                    Hive.INSTANCE.getClass();
                    IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
                    if (iHamletRtcWrapper != null) {
                        zEnableAudioVolumeIndication = iHamletRtcWrapper.enableAudioVolumeIndication(i2);
                    } else {
                        LogUtil.LIZIZ("HamletWorldRtcImpl", "enableAudioVolumeIndication rtcWrapper is null");
                        zEnableAudioVolumeIndication = false;
                    }
                }
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zEnableAudioVolumeIndication);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    @VBridgeMethod(callName = "createRtcEngine")
    public final void createRtcEngine(@VBridgeParam final VBridgeContext context, @VBridgeParam(Constants.APP_ID) final String appId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appId, "appId");
        HamletPool.LIZJ(new Runnable() { // from class: X.12Tv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.callRemote.LJIILL();
                boolean zLIZJ = HamletWorldRtcMgr.LIZJ(appId);
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zLIZJ);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    @VBridgeMethod(callName = "muteRemoteAudioStreamRtc")
    public final void muteRemoteAudioStreamRtc(@VBridgeParam final VBridgeContext context, @VBridgeParam("user_id") final String userId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        HamletPool.LIZJ(new Runnable() { // from class: X.12Tx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean zMuteRemoteAudioStream;
                this.a.callRemote.LJIILL();
                String userId2 = userId;
                Intrinsics.checkNotNullParameter(userId2, "userId");
                if (HamletWorldRtcMgr.LJIIIZ()) {
                    zMuteRemoteAudioStream = C12U8.LIZ.muteRemoteAudioStream(userId2);
                } else {
                    Hive.INSTANCE.getClass();
                    IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
                    if (iHamletRtcWrapper != null) {
                        zMuteRemoteAudioStream = iHamletRtcWrapper.muteRemoteAudioStream(userId2);
                    } else {
                        LogUtil.LIZIZ("HamletWorldRtcImpl", "muteRemoteAudioStream rtcWrapper is null");
                        zMuteRemoteAudioStream = false;
                    }
                }
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zMuteRemoteAudioStream);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    @VBridgeMethod(callName = "unmuteRemoteAudioStreamRtc")
    public final void unMuteRemoteAudioStreamRtc(@VBridgeParam final VBridgeContext context, @VBridgeParam("user_id") final String userId) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(userId, "userId");
        HamletPool.LIZJ(new Runnable() { // from class: X.12Ty
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                boolean zUnmuteRemoteAudioStream;
                this.a.callRemote.LJIILL();
                String userId2 = userId;
                Intrinsics.checkNotNullParameter(userId2, "userId");
                if (HamletWorldRtcMgr.LJIIIZ()) {
                    zUnmuteRemoteAudioStream = C12U8.LIZ.unmuteRemoteAudioStream(userId2);
                } else {
                    Hive.INSTANCE.getClass();
                    IHamletRtcWrapper iHamletRtcWrapper = (IHamletRtcWrapper) Hive.LIZIZ(IHamletRtcWrapper.class);
                    if (iHamletRtcWrapper != null) {
                        zUnmuteRemoteAudioStream = iHamletRtcWrapper.unmuteRemoteAudioStream(userId2);
                    } else {
                        LogUtil.LIZIZ("HamletWorldRtcImpl", "unmuteRemoteAudioStream rtcWrapper is null");
                        zUnmuteRemoteAudioStream = false;
                    }
                }
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zUnmuteRemoteAudioStream);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }

    @VBridgeMethod(callName = "joinRtcChannel")
    public final void joinRtcChannel(@VBridgeParam final VBridgeContext context, @VBridgeParam("room_id") final String roomId, @VBridgeParam("user_id") final String userId, @VBridgeParam("rtc_token") final String token) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(userId, "userId");
        Intrinsics.checkNotNullParameter(token, "token");
        HamletPool.LIZJ(new Runnable() { // from class: X.12U3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.callRemote.LJIILL();
                boolean zLJIIJJI = HamletWorldRtcMgr.LJIIJJI(roomId, userId, token);
                VBridgeContext vBridgeContext = context;
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("result", zLJIIJJI);
                vBridgeContext.callBackResult(jSONObject);
            }
        });
    }
}
