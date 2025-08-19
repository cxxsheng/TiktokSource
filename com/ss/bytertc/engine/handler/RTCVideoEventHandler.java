package com.ss.bytertc.engine.handler;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.InternalLocalStreamStats;
import com.ss.bytertc.engine.InternalRTCUser;
import com.ss.bytertc.engine.InternalRemoteStreamStats;
import com.ss.bytertc.engine.InternalRemoteStreamSwitch;
import com.ss.bytertc.engine.InternalSourceWantedData;
import com.ss.bytertc.engine.SysStats;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.DeadLockMsg;
import com.ss.bytertc.engine.data.FrameUpdateInfo;
import com.ss.bytertc.engine.data.LocalAudioPropertiesInfo;
import com.ss.bytertc.engine.data.LocalAudioStreamError;
import com.ss.bytertc.engine.data.LocalAudioStreamState;
import com.ss.bytertc.engine.data.RecordingInfo;
import com.ss.bytertc.engine.data.RecordingProgress;
import com.ss.bytertc.engine.data.RemoteAudioPropertiesInfo;
import com.ss.bytertc.engine.data.RemoteAudioState;
import com.ss.bytertc.engine.data.RemoteAudioStateChangeReason;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoDenoiseMode;
import com.ss.bytertc.engine.data.VideoDenoiseModeChangedReason;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.data.VideoSuperResolutionModeChangedReason;
import com.ss.bytertc.engine.engineimpl.RTCEngineImpl;
import com.ss.bytertc.engine.live.MixedStreamTaskErrorCode;
import com.ss.bytertc.engine.live.MixedStreamTaskEvent;
import com.ss.bytertc.engine.live.MixedStreamTaskInfo;
import com.ss.bytertc.engine.live.SingleStreamTaskErrorCode;
import com.ss.bytertc.engine.live.SingleStreamTaskEvent;
import com.ss.bytertc.engine.type.AudioAEDType;
import com.ss.bytertc.engine.type.AudioDeviceType;
import com.ss.bytertc.engine.type.AudioDumpStatus;
import com.ss.bytertc.engine.type.AudioRecordingErrorCode;
import com.ss.bytertc.engine.type.AudioRecordingState;
import com.ss.bytertc.engine.type.AudioVADType;
import com.ss.bytertc.engine.type.EchoTestResult;
import com.ss.bytertc.engine.type.EffectErrorType;
import com.ss.bytertc.engine.type.FirstFramePlayState;
import com.ss.bytertc.engine.type.FirstFrameSendState;
import com.ss.bytertc.engine.type.HardwareEchoDetectionResult;
import com.ss.bytertc.engine.type.LocalProxyError;
import com.ss.bytertc.engine.type.LocalProxyState;
import com.ss.bytertc.engine.type.LocalProxyType;
import com.ss.bytertc.engine.type.LocalStreamStats;
import com.ss.bytertc.engine.type.LocalVideoStreamError;
import com.ss.bytertc.engine.type.LocalVideoStreamState;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkDetectionStopReason;
import com.ss.bytertc.engine.type.PerformanceAlarmMode;
import com.ss.bytertc.engine.type.PerformanceAlarmReason;
import com.ss.bytertc.engine.type.PublicStreamErrorCode;
import com.ss.bytertc.engine.type.RecordingErrorCode;
import com.ss.bytertc.engine.type.RecordingState;
import com.ss.bytertc.engine.type.RemoteStreamStats;
import com.ss.bytertc.engine.type.RemoteStreamSwitch;
import com.ss.bytertc.engine.type.RemoteVideoState;
import com.ss.bytertc.engine.type.RemoteVideoStateChangeReason;
import com.ss.bytertc.engine.type.RenderError;
import com.ss.bytertc.engine.type.RtcUser;
import com.ss.bytertc.engine.type.SEIStreamUpdateEvent;
import com.ss.bytertc.engine.type.SourceWantedData;
import com.ss.bytertc.engine.type.VideoDeviceType;
import com.ss.bytertc.engine.utils.LogUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class RTCVideoEventHandler {
    public long mJoinChannelTime;
    public WeakReference<RTCEngineImpl> mRTCVideoImpl;
    public String mRoom;
    public String mSession;
    public State mState = State.IDLE;
    public String mUser;

    public enum State {
        IDLE,
        IN_ROOM
    }

    public void onNetworkTimeSynchronized() {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onNetworkTimeSynchronized...");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onNetworkTimeSynchronized();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onNetworkTimeSynchronized", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onNetworkTimeSynchronized callback catch exception.\n", e.getMessage()));
        }
    }

    public void setJoinChannelTime(long j) {
        this.mJoinChannelTime = j;
    }

    public static ByteBuffer allocateDirectByteBuffer(int i) {
        return ByteBuffer.allocateDirect(i);
    }

    public RTCVideoEventHandler(RTCEngineImpl rTCEngineImpl) {
        this.mRTCVideoImpl = new WeakReference<>(rTCEngineImpl);
    }

    public void onAudioAEDStateUpdate(AudioAEDType audioAEDType) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onAudioAEDStateUpdate");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onAudioAEDStateUpdate(audioAEDType);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onAudioAEDStateUpdate", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onAudioAEDStateUpdate callback catch exception.\n", e.getMessage()));
        }
    }

    public void onAudioPlaybackDeviceTestVolume(int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onAudioPlaybackDeviceTestVolume");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onAudioPlaybackDeviceTestVolume(i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onAudioPlaybackDeviceTestVolume", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onAudioPlaybackDeviceTestVolume callback catch exception.\n", e.getMessage()));
        }
    }

    public void onAudioVADStateUpdate(AudioVADType audioVADType) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onAudioVADStateUpdate");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onAudioVADStateUpdate(audioVADType);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onAudioVADStateUpdate", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onLocalAudioPropertiesReport callback catch exception.\n", e.getMessage()));
        }
    }

    public void onExperimentalCallback(String str) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", O.C("onExperimentalCallback...param: ", str));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onExperimentalCallback(str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onExperimentalCallback", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onExperimentalCallback callback catch exception.\n", e.getMessage()));
        }
    }

    public void onExternalScreenFrameUpdate(FrameUpdateInfo frameUpdateInfo) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", O.C("onExternalScreenFrameUpdate, info: ", frameUpdateInfo.toString()));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onExternalScreenFrameUpdate(frameUpdateInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onExternalScreenFrameUpdate", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcVideoEventHandler", O.C("onExternalScreenFrameUpdate callback catch exception.\n", e.getMessage()));
        }
    }

    public void onLocalAudioPropertiesReport(LocalAudioPropertiesInfo[] localAudioPropertiesInfoArr) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onLocalAudioPropertiesReport");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onLocalAudioPropertiesReport(localAudioPropertiesInfoArr);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onLocalAudioPropertiesReport", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onLocalAudioPropertiesReport callback catch exception.\n", e.getMessage()));
        }
    }

    public void onRemoteAudioPropertiesReportEx(RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onRemoteAudioPropertiesReport");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onRemoteAudioPropertiesReportEx(remoteAudioPropertiesInfoArr);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onRemoteAudioPropertiesReportEx", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onRemoteAudioPropertiesReport callback catch exception.\n", e.getMessage()));
        }
    }

    public void onSysStats(SysStats sysStats) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", O.C("onSysStats... ", sysStats.toString()));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onSysStats(sysStats);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onSysStats", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onSysStats callback catch exception.\n", e.getMessage()));
        }
    }

    public void onAudioDumpStateChanged(int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onAudioDumpStateChanged...status: " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                AudioDumpStatus audioDumpStatus = AudioDumpStatus.AUDIO_DUMP_START_FAILURE;
                if (i != 0) {
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    if (i == 5) {
                                        audioDumpStatus = AudioDumpStatus.AUDIO_DUMP_RUNNING_SUCCESS;
                                    }
                                } else {
                                    audioDumpStatus = AudioDumpStatus.AUDIO_DUMP_RUNNING_FAILURE;
                                }
                            } else {
                                audioDumpStatus = AudioDumpStatus.AUDIO_DUMP_STOP_SUCCESS;
                            }
                        } else {
                            audioDumpStatus = AudioDumpStatus.AUDIO_DUMP_STOP_FAILURE;
                        }
                    } else {
                        audioDumpStatus = AudioDumpStatus.AUDIO_DUMP_START_SUCCESS;
                    }
                }
                rtcEngineHandler.onAudioDumpStateChanged(audioDumpStatus);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onAudioDumpStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onAudioDumpStateChanged callback catch exception.\n" + e.getMessage());
        }
    }

    public void onAudioRouteChanged(AudioRoute audioRoute) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onAudioRouteChanged...device: " + audioRoute.value());
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onAudioRouteChanged(audioRoute);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onAudioRouteChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onAudioRouteChanged callback catch exception.\n" + e.getMessage());
        }
    }

    public void onCloudProxyConnected(int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onCloudProxyConnected, interval: " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onCloudProxyConnected(i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onCloudProxyConnected", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onCloudProxyConnected callback catch exception.\n" + e.getMessage());
        }
    }

    public void onConnectionStateChanged(int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onConnectionStateChanged, state: " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onConnectionStateChanged(i, -1);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onConnectionStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onConnectionStateChanged callback catch exception.\n" + e.getMessage());
        }
    }

    public void onDeadLockError(DeadLockMsg deadLockMsg) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onDeadLockError...: " + deadLockMsg);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onDeadLockError(deadLockMsg);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onDeadLockError", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onDeadLockError callback catch exception.\n" + e.getMessage());
        }
    }

    public void onEchoTestResult(int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onEchoTestResult...error code: " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                EchoTestResult echoTestResult = EchoTestResult.ECHO_TEST_SUCCESS;
                switch (i) {
                    case 1:
                        echoTestResult = EchoTestResult.ECHO_TEST_TIMEOUT;
                        break;
                    case 2:
                        echoTestResult = EchoTestResult.ECHO_TEST_INTERVAL_SHORT;
                        break;
                    case 3:
                        echoTestResult = EchoTestResult.ECHO_TEST_AUDIO_DEVICE_ERROR;
                        break;
                    case 4:
                        echoTestResult = EchoTestResult.ECHO_TEST_VIDEO_DEVICE_ERROR;
                        break;
                    case 5:
                        echoTestResult = EchoTestResult.ECHO_TEST_AUDIO_RECEIVE_ERROR;
                        break;
                    case 6:
                        echoTestResult = EchoTestResult.ECHO_TEST_VIDEO_RECEIVE_ERROR;
                        break;
                    case 7:
                        echoTestResult = EchoTestResult.ECHO_TEST_INTERNAL_ERROR;
                        break;
                }
                rtcEngineHandler.onEchoTestResult(echoTestResult);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onEchoTestResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onEchoTestResult callback catch exception.\n" + e.getMessage());
        }
    }

    public void onError(int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onError...errorNum: " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onError(i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "oer", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onError callback catch exception.\n" + e.getMessage());
        }
    }

    public void onFirstLocalAudioFrame(StreamIndex streamIndex) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onFirstLocalAudioFrame...streamIndex: " + streamIndex.value());
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onFirstLocalAudioFrame(streamIndex);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onFirstLocalAudioFrame", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onFirstLocalAudioFrame callback catch exception.\n" + e.getMessage());
        }
    }

    public void onFirstRemoteAudioFrame(RemoteStreamKey remoteStreamKey) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", O.C("onFirstRemoteAudioFrame...uid: ", remoteStreamKey.getUserId(), ", roomid: ", remoteStreamKey.getRoomId(), ", streamIndex: ", Integer.valueOf(remoteStreamKey.getStreamIndex().value())));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onFirstRemoteAudioFrame(remoteStreamKey);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onFirstRemoteAudioFrame", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onFirstRemoteAudioFrame callback catch exception.\n", e.getMessage()));
        }
    }

    public void onHardwareEchoDetectionResult(int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onHardwareEchoDetectionResult...result code: " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                HardwareEchoDetectionResult hardwareEchoDetectionResult = HardwareEchoDetectionResult.HARDWARE_ECHO_RESULT_NORMAL;
                if (i != 0) {
                    if (i != 1) {
                        if (i == 3) {
                            hardwareEchoDetectionResult = HardwareEchoDetectionResult.HARDWARE_ECHO_RESULT_POOR;
                        }
                    } else {
                        hardwareEchoDetectionResult = HardwareEchoDetectionResult.HARDWARE_ECHO_RESULT_UNKNOWN;
                    }
                } else {
                    hardwareEchoDetectionResult = HardwareEchoDetectionResult.HARDWARE_ECHO_RESULT_CANCELED;
                }
                rtcEngineHandler.onHardwareEchoDetectionResult(hardwareEchoDetectionResult);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onHardwareEchoDetectionResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onHardwareEchoDetectionResult callback catch exception.\n" + e.getMessage());
        }
    }

    public void onLicenseWillExpire(int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onLicenseWillExpire, days: " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onLicenseWillExpire(i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onLicenseWillExpire", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onLicenseWillExpire callback catch exception.\n" + e.getMessage());
        }
    }

    public void onLogout(int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onLogout: " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onLogout(i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onLogout", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onLogout callback catch exception.\n" + e.getMessage());
        }
    }

    public void onNetworkProbeStopped(int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onNetworkProbeStopped: " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onNetworkDetectionStopped(NetworkDetectionStopReason.values()[i]);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onNetworkProbeStopped", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onNetworkDetectionStopped callback catch exception.\n" + e.getMessage());
        }
    }

    public void onNetworkTypeChanged(int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onNetworkTypeChanged, type: " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onNetworkTypeChanged(i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onNetworkTypeChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onNetworkTypeChanged callback catch exception.\n" + e.getMessage());
        }
    }

    public void onServerParamsSetResult(int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onServerParamsSetResult: " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onServerParamsSetResult(i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onServerParamsSetResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onServerParamsSetResult callback catch exception.\n" + e.getMessage());
        }
    }

    public void onWarning(int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onWarning, warnNum: " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onWarning(i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onWarning", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onWarning callback catch exception.\n" + e.getMessage());
        }
    }

    public void onSimulcastSubscribeFallback(InternalRemoteStreamSwitch internalRemoteStreamSwitch) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onSimulcastSubscribeFallback, uid: " + internalRemoteStreamSwitch.uid + ", before_video_index: " + internalRemoteStreamSwitch.beforeVideoIndex + ", after_video_index: " + internalRemoteStreamSwitch.afterVideoIndex + ", before_enable: " + internalRemoteStreamSwitch.beforeEnable + ", after_enable: " + internalRemoteStreamSwitch.afterEnable + ", reason: " + internalRemoteStreamSwitch.reason);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onSimulcastSubscribeFallback(new RemoteStreamSwitch(internalRemoteStreamSwitch));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onSimulcastSubscribeFallback", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onNetworkTypeChanged callback catch exception.\n" + e.getMessage());
        }
    }

    public void onActiveSpeaker(String str, String str2) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onActiveSpeaker");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onActiveSpeaker(str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onActiveSpeaker", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onActiveSpeaker callback catch exception.\n", e.getMessage()));
        }
    }

    public void onExtensionAccessError(String str, String str2) {
        IRTCEngineEventHandler rtcEngineHandler;
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onExtensionAccessError(str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onExtensionAccessError", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onExtensionAccessError callback catch exception.\n", e.getMessage()));
        }
    }

    public void onLocalAudioStateChanged(LocalAudioStreamState localAudioStreamState, LocalAudioStreamError localAudioStreamError) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onLocalAudioStateChanged...");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onLocalAudioStateChanged(localAudioStreamState, localAudioStreamError);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onLocalAudioStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onLocalAudioStateChanged callback catch exception.\n", e.getMessage()));
        }
    }

    public void onRemoteAudioPropertiesReport(RemoteAudioPropertiesInfo[] remoteAudioPropertiesInfoArr, int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onRemoteAudioPropertiesReport");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onRemoteAudioPropertiesReport(remoteAudioPropertiesInfoArr, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onRemoteAudioPropertiesReport", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onRemoteAudioPropertiesReport callback catch exception.\n", e.getMessage()));
        }
    }

    public void onSEIMessageReceived(RemoteStreamKey remoteStreamKey, ByteBuffer byteBuffer) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", O.C("onSEIMessageReceived", remoteStreamKey.getRoomId(), remoteStreamKey.getUserId()));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onSEIMessageReceived(remoteStreamKey, byteBuffer);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onSEIMessageReceived", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onSEIMessageReceived callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserStartAudioCapture(String str, String str2) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", O.C("onUserStartAudioCapture... uid: ", str2, ", roomId: ", str));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onUserStartAudioCapture(str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onUserStartAudioCapture", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onUserStartAudioCapture callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserStartVideoCapture(String str, String str2) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", O.C("onUserStartVideoCapture... uid: ", str2, ", roomId: ", str));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onUserStartVideoCapture(str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onUserStartVideoCapture", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onUserStartVideoCapture callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserStopAudioCapture(String str, String str2) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", O.C("onUserStopAudioCapture... uid: ", str2));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onUserStopAudioCapture(str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onUserStopAudioCapture", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onUserStopAudioCapture callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserStopVideoCapture(String str, String str2) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", O.C("onUserStopVideoCapture... uid: ", str2, ", roomId: ", str));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onUserStopVideoCapture(str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onUserStopVideoCapture", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onUserStopVideoCapture callback catch exception.\n", e.getMessage()));
        }
    }

    public void onVideoDenoiseModeChanged(VideoDenoiseMode videoDenoiseMode, VideoDenoiseModeChangedReason videoDenoiseModeChangedReason) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onVideoDenoiseModeChanged...");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onVideoDenoiseModeChanged(videoDenoiseMode, videoDenoiseModeChangedReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onVideoDenoiseModeChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onVideoDenoiseModeChanged callback catch exception.\n", e.getMessage()));
        }
    }

    public void onAudioRecordingStateUpdate(int i, int i2) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onAudioRecordingStateUpdate, state: " + i + ", errorCode: " + i2);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onAudioRecordingStateUpdate(AudioRecordingState.fromId(i), AudioRecordingErrorCode.fromId(i2));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onAudioRecordingStateUpdate", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onAudioRecordingStateUpdate callback catch exception.\n" + e.getMessage());
        }
    }

    public void onEffectError(EffectErrorType effectErrorType, String str) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onEffectError error: " + effectErrorType + ", msg: " + str);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onEffectError(effectErrorType, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onEffectError", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onEffectError callback catch exception.\n" + e.getMessage());
        }
    }

    public void onFirstLocalVideoFrameCaptured(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onFirstLocalVideoFrame...width: " + videoFrameInfo.getWidth() + ", height: " + videoFrameInfo.getHeight());
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onFirstLocalVideoFrameCaptured(streamIndex, videoFrameInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onFirstLocalVideoFrameCaptured", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onFirstLocalVideoFrame callback catch exception.\n" + e.getMessage());
        }
    }

    public void onFirstLocalVideoFrameRendered(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onFirstLocalVideoFrameRendered...width: " + videoFrameInfo.getWidth() + ", height: " + videoFrameInfo.getHeight() + ", streamIndex: " + streamIndex);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onFirstLocalVideoFrameRendered(streamIndex, videoFrameInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onFirstLocalVideoFrameRendered", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onFirstLocalVideoFrameRendered callback catch exception.\n" + e.getMessage());
        }
    }

    public void onFirstRemoteVideoFrameDecoded(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onFirstRemoteVideoFrameDecoded...uid: " + remoteStreamKey.getUserId() + ", StreamIndex:" + remoteStreamKey.getStreamIndex() + ", width: " + videoFrameInfo.getWidth() + ", height: " + videoFrameInfo.getHeight());
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onFirstRemoteVideoFrameDecoded(remoteStreamKey, videoFrameInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "ofirrem1vifradec5", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onFirstRemoteVideoFrameDecoded callback catch exception.\n" + e.getMessage());
        }
    }

    public void onFirstRemoteVideoFrameRendered(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onFirstRemoteVideoFrameRendered...uid: " + remoteStreamKey.getUserId() + ", StreamIndex:" + remoteStreamKey.getStreamIndex() + ", width: " + videoFrameInfo.getWidth() + ", height: " + videoFrameInfo.getHeight());
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onFirstRemoteVideoFrameRendered(remoteStreamKey, videoFrameInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onFirstRemoteVideoFrameRendered", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onFirstRemoteVideoFrameRendered callback catch exception.\n" + e.getMessage());
        }
    }

    public void onGetPeerOnlineStatus(String str, int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onGetPeerOnlineStatus: " + str + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onGetPeerOnlineStatus(str, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onGetPeerOnlineStatus", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onGetPeerOnlineStatus callback catch exception.\n" + e.getMessage());
        }
    }

    public void onLocalStreamStats(StreamIndex streamIndex, InternalLocalStreamStats internalLocalStreamStats) {
        IRTCEngineEventHandlerEx rtcEngineHandlerEx;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLocalStreamStats, streamIndex: ");
        sb.append(streamIndex);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandlerEx = rTCEngineImpl.getRtcEngineHandlerEx()) != null) {
                rtcEngineHandlerEx.onLocalStreamStats(streamIndex, new LocalStreamStats(internalLocalStreamStats));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onLocalStreamStats", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onLocalStreamStats callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onLocalVideoSizeChanged(StreamIndex streamIndex, VideoFrameInfo videoFrameInfo) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onLocalVideoSizeChanged... streamIndex: " + streamIndex + ", frameInfo: " + videoFrameInfo);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onLocalVideoSizeChanged(streamIndex, videoFrameInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onLocalVideoSizeChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onLocalVideoSizeChanged callback catch exception.\n" + e.getMessage());
        }
    }

    public void onLogReport(String str, String str2) {
        IRTCEngineEventHandler rtcEngineHandler;
        try {
            if ("live_webrtc_monitor_log".equals(str)) {
                try {
                    JSONObject jSONObject = new JSONObject(str2);
                    RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
                    if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                        rtcEngineHandler.onLogReport(str, jSONObject);
                        return;
                    }
                    return;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "olr", "org/json/JSONException", ProfileManager.VERSION);
                    LogUtil.d("RtcVideoEventHandler", O.C("onLogReport...parse json catch exception: ", e.getMessage()));
                    return;
                }
            }
            LogUtil.i(str, str2);
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.byt.eng.ha.RTCVideoEventHandler", "olr", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onLogReport callback catch exception.\n", e2.getMessage()));
        }
    }

    public void onRemoteStreamStats(StreamKey streamKey, InternalRemoteStreamStats internalRemoteStreamStats) {
        IRTCEngineEventHandlerEx rtcEngineHandlerEx;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRemoteStreamStats, streamIndex: ");
        sb.append(streamKey.getStreamIndex());
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandlerEx = rTCEngineImpl.getRtcEngineHandlerEx()) != null) {
                rtcEngineHandlerEx.onRemoteStreamStats(new StreamKey(streamKey.getRoomId(), streamKey.getUserId(), streamKey.getStreamIndex()), new RemoteStreamStats(internalRemoteStreamStats));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onRemoteStreamStats", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onRemoteStreamStats callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onRemoteVideoSizeChanged(RemoteStreamKey remoteStreamKey, VideoFrameInfo videoFrameInfo) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onRemoteVideoSizeChanged... RemoteStreamKey: " + remoteStreamKey + ", frameInfo: " + videoFrameInfo);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onRemoteVideoSizeChanged(remoteStreamKey, videoFrameInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onRemoteVideoSizeChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onRemoteVideoSizeChanged callback catch exception.\n" + e.getMessage());
        }
    }

    public void onSEIStreamUpdate(RemoteStreamKey remoteStreamKey, int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", O.C("onSEIStreamUpdate", remoteStreamKey.getRoomId(), remoteStreamKey.getUserId()));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onSEIStreamUpdate(remoteStreamKey, SEIStreamUpdateEvent.values()[i]);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onSEIStreamUpdate", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onSEIStreamUpdate callback catch exception.\n", e.getMessage()));
        }
    }

    public void onUserMessageSendResultOutsideRoom(long j, int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onUserMessageSendResultOutsideRoom: " + j + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onUserMessageSendResultOutsideRoom(j, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onUserMessageSendResultOutsideRoom", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onUserMessageSendResultOutsideRoom callback catch exception.\n" + e.getMessage());
        }
    }

    public void onAudioFrameSendStateChanged(StreamKey streamKey, String str, int i) {
        IRTCEngineEventHandlerEx rtcEngineHandlerEx;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioFrameSendStateChanged,  state: ");
        sb.append(i);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        FirstFrameSendState firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENDING;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STAT_END;
                }
            } else {
                firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENT;
            }
        }
        RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
        if (rTCEngineImpl != null && (rtcEngineHandlerEx = rTCEngineImpl.getRtcEngineHandlerEx()) != null) {
            rtcEngineHandlerEx.onAudioFrameSendStateChanged(streamKey, str, firstFrameSendState);
        }
    }

    public void onLocalVideoStateChanged(StreamIndex streamIndex, LocalVideoStreamState localVideoStreamState, LocalVideoStreamError localVideoStreamError) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onLocalVideoStateChanged...");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onLocalVideoStateChanged(streamIndex, localVideoStreamState, localVideoStreamError);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onLocalVideoStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onLocalVideoStateChanged callback catch exception.\n", e.getMessage()));
        }
    }

    public void onMixedStreamEvent(MixedStreamTaskInfo mixedStreamTaskInfo, MixedStreamTaskEvent mixedStreamTaskEvent, MixedStreamTaskErrorCode mixedStreamTaskErrorCode) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onMixedStreamEvent");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onMixedStreamEvent(mixedStreamTaskInfo, mixedStreamTaskEvent, mixedStreamTaskErrorCode);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onMixedStreamEvent", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onMixedStreamEvent callback catch exception.\n", e.getMessage()));
        }
    }

    public void onRemoteAudioStateChanged(RemoteStreamKey remoteStreamKey, RemoteAudioState remoteAudioState, RemoteAudioStateChangeReason remoteAudioStateChangeReason) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onRemoteAudioStateChanged...");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onRemoteAudioStateChanged(remoteStreamKey, remoteAudioState, remoteAudioStateChangeReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onRemoteAudioStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onRemoteAudioStateChanged callback catch exception.\n", e.getMessage()));
        }
    }

    public void onRemoteRenderError(RemoteStreamKey remoteStreamKey, RenderError renderError, String str) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", O.C("onRemoteRenderError, key: ", remoteStreamKey.toString(), ", error: ; message: ", str));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onRemoteRenderError(remoteStreamKey, renderError, str);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onRemoteRenderError", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.d("RtcVideoEventHandler", O.C("onRemoteRenderError callback catch exception.\n", e.getMessage()));
        }
    }

    public void onRemoteVideoStateChanged(RemoteStreamKey remoteStreamKey, RemoteVideoState remoteVideoState, RemoteVideoStateChangeReason remoteVideoStateChangeReason) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onRemoteVideoStateChanged...");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onRemoteVideoStateChanged(remoteStreamKey, remoteVideoState, remoteVideoStateChangeReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onRemoteVideoStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onRemoteVideoStateChanged callback catch exception.\n", e.getMessage()));
        }
    }

    public void onRemoteVideoSuperResolutionModeChanged(RemoteStreamKey remoteStreamKey, VideoSuperResolutionMode videoSuperResolutionMode, VideoSuperResolutionModeChangedReason videoSuperResolutionModeChangedReason) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onRemoteVideoSuperResolutionModeChanged...");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onRemoteVideoSuperResolutionModeChanged(remoteStreamKey, videoSuperResolutionMode, videoSuperResolutionModeChangedReason);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onRemoteVideoSuperResolutionModeChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onRemoteVideoSuperResolutionModeChanged callback catch exception.\n", e.getMessage()));
        }
    }

    public void onSingleStreamEvent(String str, SingleStreamTaskEvent singleStreamTaskEvent, SingleStreamTaskErrorCode singleStreamTaskErrorCode) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onSingleStreamEvent");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onSingleStreamEvent(str, singleStreamTaskEvent, singleStreamTaskErrorCode);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onSingleStreamEvent", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onSingleStreamEvent callback catch exception.\n", e.getMessage()));
        }
    }

    public void onStreamSyncInfoReceived(RemoteStreamKey remoteStreamKey, ByteBuffer byteBuffer, int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onStreamSyncInfoReceived");
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onStreamSyncInfoReceived(remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType.SYNC_INFO_STREAM_TYPE_AUDIO, byteBuffer);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onStreamSyncInfoReceived", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", O.C("onStreamSyncInfoReceived callback catch exception.\n", e.getMessage()));
        }
    }

    public void onAudioDeviceWarning(String str, AudioDeviceType audioDeviceType, int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onAudioDeviceWarning, AudioDeviceType: " + audioDeviceType + ", device_warning " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onAudioDeviceWarning(str, audioDeviceType, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onAudioDeviceWarning", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onAudioDeviceWarning callback catch exception.\n" + e.getMessage());
        }
    }

    public void onLocalProxyStateChanged(LocalProxyType localProxyType, LocalProxyState localProxyState, LocalProxyError localProxyError) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onLocalProxyStateChanged...: " + localProxyType.value() + ", state: " + localProxyState.value() + ", error: " + localProxyError.value());
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onLocalProxyStateChanged(localProxyType, localProxyState, localProxyError);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onLocalProxyStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onLocalProxyStateChanged callback catch exception.\n" + e.getMessage());
        }
    }

    public void onLoginResult(String str, int i, int i2) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "OnLoginResult: " + str + i + i2);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onLoginResult(str, i, i2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onLoginResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onLoginResult callback catch exception.\n" + e.getMessage());
        }
    }

    public void onPushPublicStreamResult(String str, String str2, PublicStreamErrorCode publicStreamErrorCode) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onPushPublicStreamError error(" + publicStreamErrorCode.value() + ") streamId:" + str2);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onPushPublicStreamResult(str, str2, publicStreamErrorCode);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onPushPublicStreamResult", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onPushPublicStreamError callback catch exception.\n" + e.getMessage());
        }
    }

    public void onRecordingProgressUpdate(StreamIndex streamIndex, RecordingProgress recordingProgress, RecordingInfo recordingInfo) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onRecordingProgressUpdate, StreamIndex: " + streamIndex + ", progress.dur: " + recordingProgress.duration + ", progress.fileSize: " + recordingProgress.fileSize + ", info.filePath: " + recordingInfo.filePath);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onRecordingProgressUpdate(streamIndex, recordingProgress, recordingInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onRecordingProgressUpdate", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onRecordingProgressUpdate callback catch exception.\n" + e.getMessage());
        }
    }

    public void onScreenVideoFramePlayStateChanged(String str, InternalRTCUser internalRTCUser, int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScreenVideoFramePlayStateChanged, user: ");
        sb.append(internalRTCUser);
        sb.append(", state: ");
        sb.append(i);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        FirstFramePlayState firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_PLAYING;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_END;
                }
            } else {
                firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_PLAYED;
            }
        }
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onScreenVideoFramePlayStateChanged(str, new RtcUser(internalRTCUser), firstFramePlayState);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onScreenVideoFramePlayStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onScreenVideoFramePlayStateChanged callback catch exception.\n");
        }
    }

    public void onScreenVideoFrameSendStateChanged(String str, InternalRTCUser internalRTCUser, int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onScreenVideoFrameSendStateChanged, user: ");
        sb.append(internalRTCUser);
        sb.append(", state: ");
        sb.append(i);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        FirstFrameSendState firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENDING;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STAT_END;
                }
            } else {
                firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENT;
            }
        }
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onScreenVideoFrameSendStateChanged(str, new RtcUser(internalRTCUser), firstFrameSendState);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onScreenVideoFrameSendStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onScreenVideoFrameSendStateChanged callback catch exception.\n");
        }
    }

    public void onServerMessageSendResult(long j, int i, ByteBuffer byteBuffer) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onServerMessageSendResult: ");
        sb.append(j);
        sb.append(i);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onServerMessageSendResult(j, i, byteBuffer);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onServerMessageSendResult", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onServerMessageSendResult callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("RtcVideoEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onUserBinaryMessageReceivedOutsideRoom(String str, ByteBuffer byteBuffer, long j) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserBinaryMessageReceivedOutsideRoom: ");
        sb.append(str);
        sb.append(byteBuffer.capacity());
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onUserBinaryMessageReceivedOutsideRoom(str, byteBuffer.duplicate());
                rtcEngineHandler.onUserBinaryMessageReceivedOutsideRoom(j, str, byteBuffer);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onUserBinaryMessageReceivedOutsideRoom", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUserBinaryMessageReceivedOutsideRoom callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("RtcVideoEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onUserMessageReceivedOutsideRoom(String str, String str2, long j) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUserMessageReceivedOutsideRoom: ");
        sb.append(str);
        sb.append(str2);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onUserMessageReceivedOutsideRoom(str, str2);
                rtcEngineHandler.onUserMessageReceivedOutsideRoom(j, str, str2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onUserMessageReceivedOutsideRoom", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onUserMessageReceivedOutsideRoom callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("RtcVideoEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onVideoDeviceWarning(String str, VideoDeviceType videoDeviceType, int i) {
        IRTCEngineEventHandler rtcEngineHandler;
        LogUtil.d("RtcVideoEventHandler", "onVideoDeviceWarning, VideoDeviceType: " + videoDeviceType + ", device_warning " + i);
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onVideoDeviceWarning(str, videoDeviceType, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onVideoDeviceWarning", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onVideoDeviceWarning callback catch exception.\n" + e.getMessage());
        }
    }

    public void onAudioFramePlayStateChanged(StreamKey streamKey, String str, int i) {
        IRTCEngineEventHandlerEx rtcEngineHandlerEx;
        LogUtil.d("RtcVideoEventHandler", "onAudioFramePlayStateChanged, user: " + streamKey.getUserId() + ", state: " + i);
        FirstFramePlayState firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_PLAYING;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_END;
                }
            } else {
                firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_PLAYED;
            }
        }
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandlerEx = rTCEngineImpl.getRtcEngineHandlerEx()) != null) {
                rtcEngineHandlerEx.onAudioFramePlayStateChanged(streamKey, str, firstFramePlayState);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onAudioFramePlayStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onAudioFramePlayStateChanged callback catch exception.\n");
        }
    }

    public void onVideoFramePlayStateChanged(StreamKey streamKey, String str, int i) {
        IRTCEngineEventHandlerEx rtcEngineHandlerEx;
        LogUtil.d("RtcVideoEventHandler", "onVideoFramePlayStateChanged, user: " + streamKey.getUserId() + ", state: " + i);
        FirstFramePlayState firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_PLAYING;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_END;
                }
            } else {
                firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_PLAYED;
            }
        }
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandlerEx = rTCEngineImpl.getRtcEngineHandlerEx()) != null) {
                rtcEngineHandlerEx.onVideoFramePlayStateChanged(streamKey, str, firstFramePlayState);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onVideoFramePlayStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onVideoFramePlayStateChanged callback catch exception.\n");
        }
    }

    public void onVideoFrameSendStateChanged(StreamKey streamKey, String str, int i) {
        IRTCEngineEventHandlerEx rtcEngineHandlerEx;
        LogUtil.d("RtcVideoEventHandler", "onVideoFrameSendStateChanged, user: " + streamKey.getUserId() + ", state: " + i);
        FirstFrameSendState firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENDING;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STAT_END;
                }
            } else {
                firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENT;
            }
        }
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandlerEx = rTCEngineImpl.getRtcEngineHandlerEx()) != null) {
                rtcEngineHandlerEx.onVideoFrameSendStateChanged(streamKey, str, firstFrameSendState);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onVideoFrameSendStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onVideoFrameSendStateChanged callback catch exception.\n");
        }
    }

    public void onAudioDeviceStateChanged(String str, AudioDeviceType audioDeviceType, int i, int i2) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioDeviceStateChanged, AudioDeviceType: ");
        sb.append(audioDeviceType);
        sb.append(", device_state: ");
        sb.append(i);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onAudioDeviceStateChanged(str, audioDeviceType, i, i2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onAudioDeviceStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onAudioDeviceStateChanged callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("RtcVideoEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onAudioFramePlayStateChanged(String str, InternalRTCUser internalRTCUser, int i, int i2) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioFramePlayStateChanged, user: ");
        sb.append(internalRTCUser);
        sb.append(", state: ");
        sb.append(i2);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        FirstFramePlayState firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_PLAYING;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_END;
                }
            } else {
                firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_PLAYED;
            }
        }
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onAudioFramePlayStateChanged(str, new RtcUser(internalRTCUser), firstFramePlayState);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onAudioFramePlayStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onAudioFramePlayStateChanged callback catch exception.\n");
        }
    }

    public void onAudioFrameSendStateChanged(String str, InternalRTCUser internalRTCUser, int i, int i2) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAudioFrameSendStateChanged,  state: ");
        sb.append(i2);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        FirstFrameSendState firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENDING;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STAT_END;
                }
            } else {
                firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENT;
            }
        }
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onAudioFrameSendStateChanged(str, new RtcUser(internalRTCUser), firstFrameSendState);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onAudioFrameSendStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onAudioFrameSendStateChanged callback catch exception.\n");
        }
    }

    public void onPerformanceAlarms(int i, String str, int i2, InternalSourceWantedData internalSourceWantedData) {
        PerformanceAlarmReason performanceAlarmReason;
        PerformanceAlarmMode performanceAlarmMode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPerformanceAlarms, level: ");
        sb.append(i2);
        sb.append(", data: ");
        sb.append(internalSourceWantedData);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null) {
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 != 2) {
                            if (i2 == 3) {
                                performanceAlarmReason = PerformanceAlarmReason.PERFORMANCE_RESUMED;
                            } else {
                                performanceAlarmReason = PerformanceAlarmReason.PERFORMANCE_RESUMED;
                            }
                        } else {
                            performanceAlarmReason = PerformanceAlarmReason.PERFORMANCE_FALLBACKED;
                        }
                    } else {
                        performanceAlarmReason = PerformanceAlarmReason.BANDWIDTH_RESUMED;
                    }
                } else {
                    performanceAlarmReason = PerformanceAlarmReason.BANDWIDTH_FALLBACKED;
                }
                IRTCEngineEventHandler rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler();
                if (rtcEngineHandler != null) {
                    if (i != 0) {
                        performanceAlarmMode = PerformanceAlarmMode.SIMULCAST;
                    } else {
                        performanceAlarmMode = PerformanceAlarmMode.NORMAL;
                    }
                    rtcEngineHandler.onPerformanceAlarms(performanceAlarmMode, str, performanceAlarmReason, new SourceWantedData(internalSourceWantedData));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onPerformanceAlarms", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPerformanceAlarms callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("RtcVideoEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onRecordingStateUpdate(StreamIndex streamIndex, int i, int i2, RecordingInfo recordingInfo) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRecordingStateUpdate, StreamIndex: ");
        sb.append(streamIndex);
        sb.append(", RecordingState: ");
        sb.append(i);
        sb.append(", RecordingErrorCode: ");
        sb.append(i2);
        sb.append(", info.filePath: ");
        sb.append(recordingInfo.filePath);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onRecordingStateUpdate(streamIndex, RecordingState.fromId(i), RecordingErrorCode.fromId(i2), recordingInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onRecordingStateUpdate", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onRecordingStateUpdate callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("RtcVideoEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onVideoDeviceStateChanged(String str, VideoDeviceType videoDeviceType, int i, int i2) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoDeviceStateChanged, VideoDeviceType: ");
        sb.append(videoDeviceType);
        sb.append(", device_state: ");
        sb.append(i);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onVideoDeviceStateChanged(str, videoDeviceType, i, i2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onVideoDeviceStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onVideoDeviceStateChanged callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("RtcVideoEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onVideoFramePlayStateChanged(String str, InternalRTCUser internalRTCUser, int i, int i2) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoFramePlayStateChanged, user: ");
        sb.append(internalRTCUser);
        sb.append(", state: ");
        sb.append(i2);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        FirstFramePlayState firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_PLAYING;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_END;
                }
            } else {
                firstFramePlayState = FirstFramePlayState.FIRST_FRAME_PLAY_STATE_PLAYED;
            }
        }
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onVideoFramePlayStateChanged(str, new RtcUser(internalRTCUser), firstFramePlayState);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onVideoFramePlayStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onVideoFramePlayStateChanged callback catch exception.\n");
        }
    }

    public void onVideoFrameSendStateChanged(String str, InternalRTCUser internalRTCUser, int i, int i2) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoFrameSendStateChanged, user: ");
        sb.append(internalRTCUser);
        sb.append(", state: ");
        sb.append(i2);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        FirstFrameSendState firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENDING;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STAT_END;
                }
            } else {
                firstFrameSendState = FirstFrameSendState.FIRST_FRAME_SEND_STATE_SENT;
            }
        }
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onVideoFrameSendStateChanged(str, new RtcUser(internalRTCUser), firstFrameSendState);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onVideoFrameSendStateChanged", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoEventHandler", "onVideoFrameSendStateChanged callback catch exception.\n");
        }
    }

    public void onVideoSolutionDescription(int i, int i2, int i3, int i4, int i5) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoSolutionDescription: ");
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i2);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i3);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i4);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i5);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onVideoSolutionDescription(i, i2, i3, i4, i5);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onVideoSolutionDescription", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onVideoSolutionDescription callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("RtcVideoEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onNetworkDetectionDuringTheCallResult(int i, float f, int i2, int i3, float f2, int i4) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkDetectionDuringTheCallResult: ");
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(f);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i2);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i3);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(f2);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i4);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onNetworkDetectionDuringTheCallResult(i, f, i2, i3, f2, i4);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onNetworkDetectionDuringTheCallResult", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onNetworkDetectionDuringTheCallResult callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("RtcVideoEventHandler", StringBuilderCache.release(sb2));
        }
    }

    public void onNetworkProbeResult(int i, int i2, int i3, double d, int i4, int i5) {
        IRTCEngineEventHandler rtcEngineHandler;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkProbeResult: ");
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i2);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i3);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(d);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i4);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i5);
        LogUtil.d("RtcVideoEventHandler", StringBuilderCache.release(sb));
        try {
            RTCEngineImpl rTCEngineImpl = this.mRTCVideoImpl.get();
            if (rTCEngineImpl != null && (rtcEngineHandler = rTCEngineImpl.getRtcEngineHandler()) != null) {
                rtcEngineHandler.onNetworkDetectionResult(NetworkDetectionLinkType.values()[i], i2, i3, d, i4, i5);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.ha.RTCVideoEventHandler", "onNetworkProbeResult", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onNetworkDetectionResult callback catch exception.\n");
            sb2.append(e.getMessage());
            LogUtil.e("RtcVideoEventHandler", StringBuilderCache.release(sb2));
        }
    }
}
