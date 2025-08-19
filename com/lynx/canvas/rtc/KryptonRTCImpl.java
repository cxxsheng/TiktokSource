package com.lynx.canvas.rtc;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonLLog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomConfig;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.data.AudioPropertiesConfig;
import com.ss.bytertc.engine.data.AudioPropertiesInfo;
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.handler.IRTCRoomEventHandler;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import com.ss.bytertc.engine.type.RoomProfile;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class KryptonRTCImpl {
    public volatile boolean mDestroyed;
    public IRTCEngineEventHandler mEngineEventHandler;
    public final KryptonApp mKryptonApp;
    public final long mNativePtr;
    public IRTCRoomEventHandler mRoomEventHandler;
    public RTCEngine mRtcEngine;
    public RTCRoom mRtcRoom;
    public final Handler mRuntimeHandler;
    public String mUserId;

    private int adjustVolumeParam(int i) {
        if (i < 0) {
            return 0;
        }
        if (i > 400) {
            return 400;
        }
        return i;
    }

    public native void nativeOnAudioVolumeIndication(long j, String str, int i, int i2, int i3, int i4);

    public native void nativeOnChannelStateChanged(long j, String str, String str2, int i, int i2);

    public native void nativeOnError(long j, int i);

    public native void nativeOnFirstLocalAudioFrame(long j, int i);

    public native void nativeOnFirstRemoteAudioFrame(long j, String str, int i);

    public native void nativeOnLeaveChannel(long j);

    public native void nativeOnNetworkQuality(long j, String str, int i, int i2);

    public native void nativeOnUserEnableLocalAudio(long j, String str, boolean z);

    public native void nativeOnUserJoined(long j, String str);

    public native void nativeOnUserLeave(long j, String str, int i);

    public native void nativeOnUserMuteAudio(long j, String str, boolean z);

    public native void nativeOnWarning(long j, int i);

    private void initEngineEventHandler() {
        this.mEngineEventHandler = new IRTCEngineEventHandler() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.2
            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public void onError(final int i) {
                super.onError(i);
                KryptonRTCImpl.this.runOnJS(new Runnable() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.2.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!KryptonRTCImpl.this.mDestroyed) {
                            KryptonRTCImpl kryptonRTCImpl = KryptonRTCImpl.this;
                            kryptonRTCImpl.nativeOnError(kryptonRTCImpl.mNativePtr, i);
                        }
                    }
                });
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public void onFirstLocalAudioFrame(final StreamIndex streamIndex) {
                super.onFirstLocalAudioFrame(streamIndex);
                KryptonRTCImpl.this.runOnJS(new Runnable() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.2.5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!KryptonRTCImpl.this.mDestroyed) {
                            KryptonRTCImpl kryptonRTCImpl = KryptonRTCImpl.this;
                            kryptonRTCImpl.nativeOnFirstLocalAudioFrame(kryptonRTCImpl.mNativePtr, streamIndex.value());
                        }
                    }
                });
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public void onFirstRemoteAudioFrame(final RemoteStreamKey remoteStreamKey) {
                super.onFirstRemoteAudioFrame(remoteStreamKey);
                KryptonRTCImpl.this.runOnJS(new Runnable() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.2.6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!KryptonRTCImpl.this.mDestroyed) {
                            KryptonRTCImpl kryptonRTCImpl = KryptonRTCImpl.this;
                            kryptonRTCImpl.nativeOnFirstRemoteAudioFrame(kryptonRTCImpl.mNativePtr, remoteStreamKey.getUserId(), remoteStreamKey.getStreamIndex().value());
                        }
                    }
                });
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public void onLocalAudioPropertiesReport(final LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
                super.onLocalAudioPropertiesReport(localAudioPropertiesInfoArr);
                KryptonRTCImpl.this.runOnJS(new Runnable() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.2.7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!KryptonRTCImpl.this.mDestroyed) {
                            LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr2 = localAudioPropertiesInfoArr;
                            int length = localAudioPropertiesInfoArr2.length;
                            int length2 = localAudioPropertiesInfoArr2.length;
                            int i = 0;
                            int i2 = 0;
                            while (i2 < length2) {
                                LocalAudioPropertiesInfo localAudioPropertiesInfo = localAudioPropertiesInfoArr2[i2];
                                KryptonRTCImpl kryptonRTCImpl = KryptonRTCImpl.this;
                                long j = kryptonRTCImpl.mNativePtr;
                                String str = kryptonRTCImpl.mUserId;
                                AudioPropertiesInfo audioPropertiesInfo = localAudioPropertiesInfo.audioPropertiesInfo;
                                kryptonRTCImpl.nativeOnAudioVolumeIndication(j, str, length, i, audioPropertiesInfo.linearVolume, audioPropertiesInfo.nonlinearVolume);
                                i2++;
                                i++;
                            }
                        }
                    }
                });
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public void onWarning(final int i) {
                super.onWarning(i);
                KryptonRTCImpl.this.runOnJS(new Runnable() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.2.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!KryptonRTCImpl.this.mDestroyed) {
                            KryptonRTCImpl kryptonRTCImpl = KryptonRTCImpl.this;
                            kryptonRTCImpl.nativeOnWarning(kryptonRTCImpl.mNativePtr, i);
                        }
                    }
                });
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public void onRemoteAudioPropertiesReport(final RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr, int i) {
                super.onRemoteAudioPropertiesReport(remoteAudioPropertiesInfoArr, i);
                KryptonRTCImpl.this.runOnJS(new Runnable() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.2.8
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!KryptonRTCImpl.this.mDestroyed) {
                            RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr2 = remoteAudioPropertiesInfoArr;
                            int length = remoteAudioPropertiesInfoArr2.length;
                            int length2 = remoteAudioPropertiesInfoArr2.length;
                            int i2 = 0;
                            int i3 = 0;
                            while (i3 < length2) {
                                RemoteAudioPropertiesInfo remoteAudioPropertiesInfo = remoteAudioPropertiesInfoArr2[i3];
                                KryptonRTCImpl kryptonRTCImpl = KryptonRTCImpl.this;
                                long j = kryptonRTCImpl.mNativePtr;
                                String userId = remoteAudioPropertiesInfo.streamKey.getUserId();
                                AudioPropertiesInfo audioPropertiesInfo = remoteAudioPropertiesInfo.audioPropertiesInfo;
                                kryptonRTCImpl.nativeOnAudioVolumeIndication(j, userId, length, i2, audioPropertiesInfo.linearVolume, audioPropertiesInfo.nonlinearVolume);
                                i3++;
                                i2++;
                            }
                        }
                    }
                });
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public void onUserStartAudioCapture(String str, final String str2) {
                super.onUserStartAudioCapture(str, str2);
                KryptonRTCImpl.this.runOnJS(new Runnable() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.2.3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!KryptonRTCImpl.this.mDestroyed) {
                            KryptonRTCImpl kryptonRTCImpl = KryptonRTCImpl.this;
                            kryptonRTCImpl.nativeOnUserEnableLocalAudio(kryptonRTCImpl.mNativePtr, str2, true);
                        }
                    }
                });
            }

            @Override // com.ss.bytertc.engine.handler.IRTCEngineEventHandler
            public void onUserStopAudioCapture(String str, final String str2) {
                super.onUserStopAudioCapture(str, str2);
                KryptonRTCImpl.this.runOnJS(new Runnable() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.2.4
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        if (!KryptonRTCImpl.this.mDestroyed) {
                            KryptonRTCImpl kryptonRTCImpl = KryptonRTCImpl.this;
                            kryptonRTCImpl.nativeOnUserEnableLocalAudio(kryptonRTCImpl.mNativePtr, str2, false);
                        }
                    }
                });
            }
        };
    }

    private void initRoomEventHandler() {
        this.mRoomEventHandler = new AnonymousClass1();
    }

    private void destroyEngine() {
        KryptonLLog.i("KryptonRTCImpl", "destroy");
        this.mDestroyed = true;
        RTCEngine rTCEngine = this.mRtcEngine;
        if (rTCEngine != null) {
            rTCEngine.stopAudioCapture();
            forceLeaveChannel();
            RTCEngine.destroyRTCEngine();
            this.mRtcEngine = null;
            KryptonLLog.i("KryptonRTCImpl", "destroy set engine null");
        }
    }

    private void forceLeaveChannel() {
        RTCRoom rTCRoom = this.mRtcRoom;
        if (rTCRoom == null) {
            return;
        }
        rTCRoom.leaveRoom();
        this.mRtcRoom.setRTCRoomEventHandler(null);
        this.mRtcRoom.destroy();
        this.mRtcRoom = null;
    }

    private boolean muteAllRemoteAudioStream() {
        KryptonLLog.i("KryptonRTCImpl", "muteAllRemoteAudioStream");
        if (!validateRoom() || this.mRtcRoom.subscribeAllStreamsAudio(false) != 0) {
            return false;
        }
        return true;
    }

    private boolean unmuteAllRemoteAudioStream() {
        KryptonLLog.i("KryptonRTCImpl", "unmuteAllRemoteAudioStream");
        if (!validateRoom() || this.mRtcRoom.subscribeAllStreamsAudio(true) != 0) {
            return false;
        }
        return true;
    }

    private boolean disableLocalAudio() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disableLocalAudio uid: ");
        sb.append(this.mUserId);
        KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
        if (!validateEngine() || this.mRtcEngine.stopAudioCapture() != 0) {
            return false;
        }
        return true;
    }

    private boolean enableLocalAudio() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableLocalAudio uid: ");
        sb.append(this.mUserId);
        KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
        if (!validateEngine() || this.mRtcEngine.startAudioCapture() != 0) {
            return false;
        }
        return true;
    }

    private boolean leaveChannel() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("leaveChannel uid: ");
        sb.append(this.mUserId);
        KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
        if (!validateEngine()) {
            return false;
        }
        forceLeaveChannel();
        return true;
    }

    private boolean muteLocalAudioStream() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteLocalAudioStream uid: ");
        sb.append(this.mUserId);
        KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
        if (!validateRoom() || this.mRtcRoom.publishStreamAudio(false) != 0) {
            return false;
        }
        return true;
    }

    private boolean unmuteLocalAudioStream() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unmuteLocalAudioStream uid: ");
        sb.append(this.mUserId);
        KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
        if (!validateRoom() || this.mRtcRoom.publishStreamAudio(true) != 0) {
            return false;
        }
        return true;
    }

    private boolean validateEngine() {
        if (!this.mDestroyed && this.mRtcEngine != null) {
            return true;
        }
        if (!this.mDestroyed) {
            KryptonLLog.e("KryptonRTCImpl", "ValidateEngine error: engine null");
            nativeOnError(this.mNativePtr, -101);
            return false;
        }
        KryptonLLog.e("KryptonRTCImpl", "ValidateEngine error: destroyed");
        return false;
    }

    private boolean validateRoom() {
        if (!this.mDestroyed && this.mRtcRoom != null) {
            return true;
        }
        if (!this.mDestroyed) {
            KryptonLLog.e("KryptonRTCImpl", "ValidateRoom error: room null");
            nativeOnError(this.mNativePtr, -106);
            return false;
        }
        KryptonLLog.e("KryptonRTCImpl", "ValidateRoom error: destroyed");
        return false;
    }

    /* renamed from: com.lynx.canvas.rtc.KryptonRTCImpl$1, reason: invalid class name */
    public class AnonymousClass1 extends IRTCRoomEventHandler {
        public String mUserId;

        public AnonymousClass1() {
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onUserJoined(final UserInfo userInfo) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserJoined ");
            sb.append(userInfo.getUid());
            KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
            super.onUserJoined(userInfo);
            KryptonRTCImpl.this.runOnJS(new Runnable() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.1.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (!KryptonRTCImpl.this.mDestroyed) {
                        KryptonRTCImpl kryptonRTCImpl = KryptonRTCImpl.this;
                        kryptonRTCImpl.nativeOnUserJoined(kryptonRTCImpl.mNativePtr, userInfo.getUid());
                    }
                }
            });
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onNetworkQuality(final NetworkQualityStats networkQualityStats, final NetworkQualityStats[] networkQualityStatsArr) {
            super.onNetworkQuality(networkQualityStats, networkQualityStatsArr);
            KryptonRTCImpl.this.runOnJS(new Runnable() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.1.5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (!KryptonRTCImpl.this.mDestroyed) {
                        NetworkQualityStats networkQualityStats2 = networkQualityStats;
                        if (networkQualityStats2 != null) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            KryptonRTCImpl kryptonRTCImpl = KryptonRTCImpl.this;
                            kryptonRTCImpl.nativeOnNetworkQuality(kryptonRTCImpl.mNativePtr, anonymousClass1.mUserId, networkQualityStats2.txQuality, networkQualityStats2.rxQuality);
                        }
                        for (NetworkQualityStats networkQualityStats3 : networkQualityStatsArr) {
                            KryptonRTCImpl kryptonRTCImpl2 = KryptonRTCImpl.this;
                            kryptonRTCImpl2.nativeOnNetworkQuality(kryptonRTCImpl2.mNativePtr, networkQualityStats3.uid, networkQualityStats3.txQuality, networkQualityStats3.rxQuality);
                        }
                    }
                }
            });
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onUserLeave(final String str, final int i) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUserLeave ");
            sb.append(str);
            KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
            super.onUserLeave(str, i);
            KryptonRTCImpl.this.runOnJS(new Runnable() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.1.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (!KryptonRTCImpl.this.mDestroyed) {
                        KryptonRTCImpl kryptonRTCImpl = KryptonRTCImpl.this;
                        kryptonRTCImpl.nativeOnUserLeave(kryptonRTCImpl.mNativePtr, str, i);
                    }
                }
            });
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onUserPublishStreamAudio(String str, final String str2, final boolean z) {
            super.onUserPublishStreamAudio(str, str2, z);
            KryptonRTCImpl.this.runOnJS(new Runnable() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.1.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (!KryptonRTCImpl.this.mDestroyed) {
                        KryptonRTCImpl kryptonRTCImpl = KryptonRTCImpl.this;
                        kryptonRTCImpl.nativeOnUserMuteAudio(kryptonRTCImpl.mNativePtr, str2, !z);
                    }
                }
            });
        }

        @Override // com.ss.bytertc.engine.handler.IRTCRoomEventHandler
        public void onRoomStateChangedWithReason(final String str, final String str2, final RoomState roomState, final RoomStateChangeReason roomStateChangeReason) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onRoomStateChanged room:");
            sb.append(str);
            sb.append(" uid:");
            sb.append(str2);
            sb.append(" state");
            sb.append(roomState);
            sb.append(" reason");
            sb.append(roomStateChangeReason);
            KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
            super.onRoomStateChangedWithReason(str, str2, roomState, roomStateChangeReason);
            KryptonRTCImpl.this.runOnJS(new Runnable() { // from class: com.lynx.canvas.rtc.KryptonRTCImpl.1.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (!KryptonRTCImpl.this.mDestroyed) {
                        if (!roomState.equals(RoomState.JOIN_SUCCESS) && !roomState.equals(RoomState.JOIN_FAILED)) {
                            if (roomState.equals(RoomState.LEFT)) {
                                KryptonRTCImpl kryptonRTCImpl = KryptonRTCImpl.this;
                                kryptonRTCImpl.nativeOnLeaveChannel(kryptonRTCImpl.mNativePtr);
                                return;
                            }
                            return;
                        }
                        KryptonRTCImpl kryptonRTCImpl2 = KryptonRTCImpl.this;
                        kryptonRTCImpl2.nativeOnChannelStateChanged(kryptonRTCImpl2.mNativePtr, str, str2, roomState.value(), roomStateChangeReason.value());
                    }
                }
            });
        }
    }

    public void runOnJS(Runnable runnable) {
        this.mRuntimeHandler.post(runnable);
    }

    private boolean adjustPlaybackSignalVolume(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adjustPlaybackSignalVolume ");
        sb.append(i);
        KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
        if (!validateEngine() || this.mRtcEngine.setPlaybackVolume(adjustVolumeParam(i)) != 0) {
            return false;
        }
        return true;
    }

    private boolean adjustRecordingSignalVolume(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("adjustRecordingSignalVolume ");
        sb.append(i);
        KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
        if (!validateEngine() || this.mRtcEngine.setCaptureVolume(StreamIndex.STREAM_INDEX_MAIN, adjustVolumeParam(i)) != 0) {
            return false;
        }
        return true;
    }

    private boolean enableAudioVolumeIndication(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableAudioVolumeIndication ");
        sb.append(i);
        KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
        if (!validateEngine() || this.mRtcEngine.enableAudioPropertiesReport(new AudioPropertiesConfig(i)) != 0) {
            return false;
        }
        return true;
    }

    private boolean muteRemoteAudioStream(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteRemoteAudioStream uid: ");
        sb.append(str);
        KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
        if (!validateRoom() || this.mRtcRoom.subscribeStreamAudio(str, false) != 0) {
            return false;
        }
        return true;
    }

    private boolean unmuteRemoteAudioStream(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unmuteRemoteAudioStream uid: ");
        sb.append(str);
        KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
        if (!validateRoom() || this.mRtcRoom.subscribeStreamAudio(str, true) != 0) {
            return false;
        }
        return true;
    }

    private boolean createEngine(String str) throws JSONException {
        EngineConfig engineConfig = new EngineConfig();
        engineConfig.context = this.mKryptonApp.LIZIZ;
        engineConfig.appID = str;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("rtc.audio_mode_strategy", "{\"Default\":1,\"ChatRoom\":1,\"GameStreaming\":1,\"Chorus\":1}");
            engineConfig.parameters = jSONObject;
        } catch (JSONException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create engine param error ");
            sb.append(e.toString());
            KryptonLLog.e("KryptonRTCImpl", StringBuilderCache.release(sb));
        }
        RTCEngine rTCEngineCreateRTCEngine = RTCEngine.createRTCEngine(engineConfig, this.mEngineEventHandler);
        this.mRtcEngine = rTCEngineCreateRTCEngine;
        if (rTCEngineCreateRTCEngine == null) {
            KryptonLLog.e("KryptonRTCImpl", "Create engine failed");
            return false;
        }
        this.mDestroyed = false;
        KryptonLLog.i("KryptonRTCImpl", "Create engine success");
        return true;
    }

    public static KryptonRTCImpl create(long j, KryptonApp kryptonApp) {
        return new KryptonRTCImpl(j, kryptonApp);
    }

    public KryptonRTCImpl(long j, KryptonApp kryptonApp) {
        boolean z;
        this.mKryptonApp = kryptonApp;
        this.mNativePtr = j;
        if (j == 0) {
            z = true;
        } else {
            z = false;
        }
        this.mDestroyed = z;
        TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
        QmiHandler.setName2(transmitHandler, "KryptonRTCImpl_<init>_mRuntimeHandler");
        this.mRuntimeHandler = transmitHandler;
        initEngineEventHandler();
        initRoomEventHandler();
    }

    private boolean joinChannel(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("joinChannel: ");
        sb.append(str);
        sb.append(" uid: ");
        sb.append(str2);
        KryptonLLog.i("KryptonRTCImpl", StringBuilderCache.release(sb));
        if (!validateEngine()) {
            return false;
        }
        this.mRtcEngine.stopVideoCapture();
        this.mRtcEngine.startAudioCapture();
        this.mUserId = str2;
        RTCRoom rTCRoomCreateRTCRoom = this.mRtcEngine.createRTCRoom(str);
        this.mRtcRoom = rTCRoomCreateRTCRoom;
        if (rTCRoomCreateRTCRoom == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("createRTCRoom failed ");
            sb2.append(str);
            KryptonLLog.e("KryptonRTCImpl", StringBuilderCache.release(sb2));
            return false;
        }
        rTCRoomCreateRTCRoom.setRTCRoomEventHandler(this.mRoomEventHandler);
        int iJoinRoom = this.mRtcRoom.joinRoom(str3, UserInfo.create(str2, null), true, new RTCRoomConfig(RoomProfile.COMMUNICATION, true, false, true, false));
        if (iJoinRoom != 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("joinRoom failed ");
            sb3.append(iJoinRoom);
            KryptonLLog.e("KryptonRTCImpl", StringBuilderCache.release(sb3));
            return false;
        }
        KryptonLLog.i("KryptonRTCImpl", "joinRoom success");
        return true;
    }
}
