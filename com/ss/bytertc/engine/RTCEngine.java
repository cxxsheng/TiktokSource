package com.ss.bytertc.engine;

import android.content.Intent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.audio.IAudioEffectPlayer;
import com.ss.bytertc.engine.audio.IMediaPlayer;
import com.ss.bytertc.engine.audio.ISimilaritySingScoringManager;
import com.ss.bytertc.engine.audio.ISingScoringManager;
import com.ss.bytertc.engine.data.AlphaLayout;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.data.AudioFormat;
import com.ss.bytertc.engine.data.AudioFrameCallbackMethod;
import com.ss.bytertc.engine.data.AudioProcessorMethod;
import com.ss.bytertc.engine.data.AudioPropertiesConfig;
import com.ss.bytertc.engine.data.AudioRecordingConfig;
import com.ss.bytertc.engine.data.AudioRenderType;
import com.ss.bytertc.engine.data.AudioRoute;
import com.ss.bytertc.engine.data.AudioSourceType;
import com.ss.bytertc.engine.data.CameraId;
import com.ss.bytertc.engine.data.CloudProxyInfo;
import com.ss.bytertc.engine.data.EarMonitorMode;
import com.ss.bytertc.engine.data.EchoTestConfig;
import com.ss.bytertc.engine.data.EffectBeautyMode;
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.data.MirrorType;
import com.ss.bytertc.engine.data.RTCLogConfig;
import com.ss.bytertc.engine.data.RecordingConfig;
import com.ss.bytertc.engine.data.RemoteMirrorType;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.SEICountPerFrame;
import com.ss.bytertc.engine.data.ScreenMediaType;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoCodecType;
import com.ss.bytertc.engine.data.VideoDenoiseMode;
import com.ss.bytertc.engine.data.VideoFrameData;
import com.ss.bytertc.engine.data.VideoOrientation;
import com.ss.bytertc.engine.data.VideoRotation;
import com.ss.bytertc.engine.data.VideoRotationMode;
import com.ss.bytertc.engine.data.VideoSimulcastMode;
import com.ss.bytertc.engine.data.VideoSourceType;
import com.ss.bytertc.engine.data.VideoSuperResolutionMode;
import com.ss.bytertc.engine.data.ZoomConfigType;
import com.ss.bytertc.engine.data.ZoomDirectionType;
import com.ss.bytertc.engine.engineimpl.RTCEngineImpl;
import com.ss.bytertc.engine.handler.IExternalVideoEncoderEventHandler;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.handler.RTCEncryptHandler;
import com.ss.bytertc.engine.live.ChorusCacheSyncConfig;
import com.ss.bytertc.engine.live.ClientMixedStreamConfig;
import com.ss.bytertc.engine.live.IChorusCacheSyncObserver;
import com.ss.bytertc.engine.live.IClientMixedStreamObserver;
import com.ss.bytertc.engine.live.MixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetType;
import com.ss.bytertc.engine.live.PushSingleStreamParam;
import com.ss.bytertc.engine.loader.RTCNativeLibraryLoader;
import com.ss.bytertc.engine.mediaio.ILocalEncodedVideoFrameObserver;
import com.ss.bytertc.engine.mediaio.IRemoteEncodedVideoFrameObserver;
import com.ss.bytertc.engine.mediaio.RTCEncodedVideoFrame;
import com.ss.bytertc.engine.type.AnsMode;
import com.ss.bytertc.engine.type.AudioProfileType;
import com.ss.bytertc.engine.type.AudioScenarioType;
import com.ss.bytertc.engine.type.LocalProxyConfiguration;
import com.ss.bytertc.engine.type.MediaTypeEnhancementConfig;
import com.ss.bytertc.engine.type.MessageConfig;
import com.ss.bytertc.engine.type.ProblemFeedbackInfo;
import com.ss.bytertc.engine.type.ProblemFeedbackOption;
import com.ss.bytertc.engine.type.PublishFallbackOption;
import com.ss.bytertc.engine.type.RecordingType;
import com.ss.bytertc.engine.type.RemoteUserPriority;
import com.ss.bytertc.engine.type.SubscribeFallbackOptions;
import com.ss.bytertc.engine.type.TorchState;
import com.ss.bytertc.engine.type.VoiceChangerType;
import com.ss.bytertc.engine.type.VoiceEqualizationConfig;
import com.ss.bytertc.engine.type.VoiceReverbConfig;
import com.ss.bytertc.engine.type.VoiceReverbType;
import com.ss.bytertc.engine.utils.AudioFrame;
import com.ss.bytertc.engine.utils.EncodedAudioFrameData;
import com.ss.bytertc.engine.utils.EngineConfigCheck;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.engine.utils.RTCEglContextChecker;
import com.ss.bytertc.engine.video.ISnapshotResultCallback;
import com.ss.bytertc.engine.video.IVideoDeviceManager;
import com.ss.bytertc.engine.video.IVideoEffect;
import com.ss.bytertc.engine.video.IVideoProcessor;
import com.ss.bytertc.engine.video.IVideoSink;
import com.ss.bytertc.engine.video.LocalVideoSinkConfig;
import com.ss.bytertc.engine.video.RTCWatermarkConfig;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import com.ss.bytertc.engine.video.VideoDecoderConfig;
import com.ss.bytertc.engine.video.VideoPreprocessorConfig;
import com.ss.bytertc.ktv.IKTVManager;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public abstract class RTCEngine {
    public static RTCEngineImpl mInstance;
    public static RTCEngineImpl mInstanceEx;
    public static RTCEglContextChecker mRtcEglContextChecker;
    public static RTCNativeLibraryLoader mRtcNativeLibraryLoader;

    public abstract int clearVideoWatermark(StreamIndex streamIndex);

    public abstract IGameRoom createGameRoom(String str, GameRoomConfig gameRoomConfig);

    public abstract RTCRoom createRTCRoom(String str);

    public abstract RTSRoom createRTSRoom(String str);

    public abstract int disableAlphaChannelVideoEncode(StreamIndex streamIndex);

    public abstract int disableAudioFrameCallback(AudioFrameCallbackMethod audioFrameCallbackMethod);

    public abstract int disableAudioProcessor(AudioProcessorMethod audioProcessorMethod);

    public abstract int enableAlphaChannelVideoEncode(StreamIndex streamIndex, AlphaLayout alphaLayout);

    public abstract int enableAudioAEDReport(int i);

    public abstract void enableAudioDecoding(boolean z);

    public abstract void enableAudioEncoding(boolean z);

    public abstract int enableAudioFrameCallback(AudioFrameCallbackMethod audioFrameCallbackMethod, AudioFormat audioFormat);

    public abstract int enableAudioProcessor(AudioProcessorMethod audioProcessorMethod, AudioFormat audioFormat);

    public abstract int enableAudioPropertiesReport(AudioPropertiesConfig audioPropertiesConfig);

    public abstract int enableAudioVADReport(int i);

    public abstract int enableCameraAutoExposureFaceMode(boolean z);

    public abstract int enableEffectBeauty(boolean z);

    public abstract int enableExternalSoundCard(boolean z);

    public abstract int enableHardWareDecoder(boolean z);

    public abstract int enableHardWareDecoderByCodec(VideoCodecType videoCodecType, boolean z);

    public abstract int enableLocalVoiceReverb(boolean z);

    public abstract int enablePlaybackDucking(boolean z);

    public abstract int enableVocalInstrumentBalance(boolean z);

    public abstract int feedback(List<ProblemFeedbackOption> list, ProblemFeedbackInfo problemFeedbackInfo);

    public abstract IRTCAudioDeviceManager getAudioDeviceManager();

    public abstract IAudioEffectPlayer getAudioEffectPlayer();

    public abstract AudioRoute getAudioRoute();

    public abstract float getCameraZoomMaxRatio();

    public abstract IKTVManager getKTVManager();

    public abstract IMediaPlayer getMediaPlayer(int i);

    public abstract long getNativeHandle();

    public abstract NetworkTimeInfo getNetworkTimeInfo();

    public abstract int getPeerOnlineStatus(String str);

    public abstract ISimilaritySingScoringManager getSimilaritySingScoringManager();

    public abstract ISingScoringManager getSingScoringManager();

    public abstract IVideoDeviceManager getVideoDeviceManager();

    public abstract IVideoEffect getVideoEffectInterface();

    public abstract IWTNStream getWTNStream();

    public abstract boolean isCameraExposurePositionSupported();

    public abstract boolean isCameraFocusPositionSupported();

    public abstract boolean isCameraTorchSupported();

    public abstract boolean isCameraZoomSupported();

    public abstract int login(String str, String str2);

    public abstract int logout();

    public abstract int muteAudioCapture(StreamIndex streamIndex, boolean z);

    public abstract int pullExternalAudioFrame(AudioFrame audioFrame);

    public abstract int pushClientMixedStreamExternalVideoFrame(String str, VideoFrameData videoFrameData);

    public abstract int pushExternalAudioFrame(AudioFrame audioFrame);

    public abstract int pushExternalEncodedAudioFrame(EncodedAudioFrameData encodedAudioFrameData);

    public abstract int pushExternalEncodedVideoFrame(StreamIndex streamIndex, int i, RTCEncodedVideoFrame rTCEncodedVideoFrame);

    public abstract int pushExternalVideoFrame(VideoFrameData videoFrameData);

    public abstract int pushReferenceAudioPCMData(AudioFrame audioFrame);

    public abstract int pushScreenAudioFrame(AudioFrame audioFrame);

    public abstract int pushScreenVideoFrame(VideoFrameData videoFrameData);

    public abstract int registerAudioFrameObserver(IAudioFrameObserver iAudioFrameObserver);

    public abstract int registerAudioProcessor(IAudioFrameProcessor iAudioFrameProcessor);

    public abstract int registerLocalEncodedVideoFrameObserver(ILocalEncodedVideoFrameObserver iLocalEncodedVideoFrameObserver);

    public abstract int registerLocalVideoProcessor(IVideoProcessor iVideoProcessor, VideoPreprocessorConfig videoPreprocessorConfig);

    public abstract void registerRemoteEncodedAudioFrameObserver(IRemoteEncodedAudioFrameObserver iRemoteEncodedAudioFrameObserver);

    public abstract int registerRemoteEncodedVideoFrameObserver(IRemoteEncodedVideoFrameObserver iRemoteEncodedVideoFrameObserver);

    public abstract int requestRemoteVideoKeyFrame(RemoteStreamKey remoteStreamKey);

    public abstract int sendSEIMessage(StreamIndex streamIndex, byte[] bArr, int i);

    public abstract int sendSEIMessage(StreamIndex streamIndex, byte[] bArr, int i, SEICountPerFrame sEICountPerFrame);

    public abstract long sendServerBinaryMessage(byte[] bArr);

    public abstract long sendServerMessage(String str);

    public abstract int sendStreamSyncInfo(byte[] bArr, StreamSycnInfoConfig streamSycnInfoConfig);

    public abstract long sendUserBinaryMessageOutsideRoom(String str, byte[] bArr, MessageConfig messageConfig);

    public abstract long sendUserMessageOutsideRoom(String str, String str2, MessageConfig messageConfig);

    public abstract int setAnsMode(AnsMode ansMode);

    public abstract int setAudioAlignmentProperty(RemoteStreamKey remoteStreamKey, AudioAlignmentMode audioAlignmentMode);

    public abstract int setAudioProfile(AudioProfileType audioProfileType);

    public abstract int setAudioRenderType(AudioRenderType audioRenderType);

    public abstract int setAudioRoute(AudioRoute audioRoute);

    public abstract int setAudioScenario(AudioScenarioType audioScenarioType);

    public abstract int setAudioSourceType(AudioSourceType audioSourceType);

    public abstract int setBeautyIntensity(EffectBeautyMode effectBeautyMode, float f);

    public abstract int setBusinessId(String str);

    public abstract int setCameraAdaptiveMinimumFrameRate(int i);

    public abstract int setCameraExposureCompensation(float f);

    public abstract int setCameraExposurePosition(float f, float f2);

    public abstract int setCameraFocusPosition(float f, float f2);

    public abstract int setCameraTorch(TorchState torchState);

    public abstract int setCameraZoomRatio(float f);

    public abstract int setCaptureVolume(StreamIndex streamIndex, int i);

    public abstract int setCellularEnhancement(MediaTypeEnhancementConfig mediaTypeEnhancementConfig);

    public abstract int setClientMixedStreamObserver(IClientMixedStreamObserver iClientMixedStreamObserver);

    public abstract int setCustomizeEncryptHandler(RTCEncryptHandler rTCEncryptHandler);

    public abstract int setDefaultAudioRoute(AudioRoute audioRoute);

    public abstract int setDouyinUserId(String str);

    public abstract int setDummyCaptureImagePath(String str);

    public abstract int setEarMonitorMode(EarMonitorMode earMonitorMode);

    public abstract int setEarMonitorMode(EarMonitorMode earMonitorMode, int i);

    public abstract int setEarMonitorVolume(int i);

    public abstract int setEncryptInfo(int i, String str);

    public abstract int setExternalVideoEncoderEventHandler(IExternalVideoEncoderEventHandler iExternalVideoEncoderEventHandler);

    public abstract int setLocalProxy(List<LocalProxyConfiguration> list);

    public abstract int setLocalSimulcastMode(VideoSimulcastMode videoSimulcastMode);

    public abstract int setLocalSimulcastMode(VideoSimulcastMode videoSimulcastMode, VideoEncoderConfig[] videoEncoderConfigArr);

    public abstract int setLocalVideoCanvas(StreamIndex streamIndex, VideoCanvas videoCanvas);

    public abstract int setLocalVideoMirrorType(MirrorType mirrorType);

    public abstract int setLocalVideoSink(StreamIndex streamIndex, IVideoSink iVideoSink, int i);

    public abstract int setLocalVideoSink(StreamIndex streamIndex, IVideoSink iVideoSink, LocalVideoSinkConfig localVideoSinkConfig);

    public abstract int setLocalVoiceEqualization(VoiceEqualizationConfig voiceEqualizationConfig);

    public abstract int setLocalVoicePitch(int i);

    public abstract int setLocalVoiceReverbParam(VoiceReverbConfig voiceReverbConfig);

    public abstract int setNetBandwidthCompetitionBackgroupLoss(float f);

    public abstract int setPlaybackVolume(int i);

    public abstract int setPublishFallbackOption(PublishFallbackOption publishFallbackOption);

    public abstract int setRemoteAudioPlaybackVolume(RemoteStreamKey remoteStreamKey, int i);

    public abstract int setRemoteUserPriority(String str, String str2, RemoteUserPriority remoteUserPriority);

    public abstract int setRemoteVideoCanvas(RemoteStreamKey remoteStreamKey, VideoCanvas videoCanvas);

    public abstract int setRemoteVideoMirrorType(RemoteStreamKey remoteStreamKey, RemoteMirrorType remoteMirrorType);

    public abstract int setRemoteVideoSink(RemoteStreamKey remoteStreamKey, IVideoSink iVideoSink, int i);

    public abstract int setRemoteVideoSink(RemoteStreamKey remoteStreamKey, IVideoSink iVideoSink, RemoteVideoSinkConfig remoteVideoSinkConfig);

    public abstract int setRemoteVideoSuperResolution(RemoteStreamKey remoteStreamKey, VideoSuperResolutionMode videoSuperResolutionMode);

    public abstract int setRtcVideoEventHandler(IRTCEngineEventHandler iRTCEngineEventHandler);

    public abstract int setRuntimeParameters(JSONObject jSONObject);

    public abstract int setScreenAudioSourceType(AudioSourceType audioSourceType);

    public abstract int setScreenAudioStreamIndex(StreamIndex streamIndex);

    public abstract int setScreenVideoEncoderConfig(VideoEncoderConfig videoEncoderConfig);

    public abstract int setServerParams(String str, String str2);

    public abstract int setSubscribeFallbackOption(SubscribeFallbackOptions subscribeFallbackOptions);

    public abstract int setVideoCaptureConfig(com.ss.bytertc.engine.video.VideoCaptureConfig videoCaptureConfig);

    public abstract int setVideoCaptureRotation(VideoRotation videoRotation);

    public abstract int setVideoDecoderConfig(RemoteStreamKey remoteStreamKey, VideoDecoderConfig videoDecoderConfig);

    public abstract int setVideoDenoiser(VideoDenoiseMode videoDenoiseMode);

    public abstract int setVideoDigitalZoomConfig(ZoomConfigType zoomConfigType, float f);

    public abstract int setVideoDigitalZoomControl(ZoomDirectionType zoomDirectionType);

    public abstract int setVideoEncoderConfig(VideoEncoderConfig videoEncoderConfig);

    public abstract int setVideoEncoderConfig(VideoEncoderConfig videoEncoderConfig, JSONObject jSONObject);

    public abstract int setVideoOrientation(VideoOrientation videoOrientation);

    public abstract int setVideoRotationMode(VideoRotationMode videoRotationMode);

    public abstract int setVideoSourceType(StreamIndex streamIndex, VideoSourceType videoSourceType);

    public abstract int setVideoWatermark(StreamIndex streamIndex, String str, RTCWatermarkConfig rTCWatermarkConfig);

    public abstract int setVoiceChangerType(VoiceChangerType voiceChangerType);

    public abstract int setVoiceReverbType(VoiceReverbType voiceReverbType);

    public abstract int startAudioCapture();

    public abstract int startAudioRecording(AudioRecordingConfig audioRecordingConfig);

    public abstract int startChorusCacheSync(ChorusCacheSyncConfig chorusCacheSyncConfig, IChorusCacheSyncObserver iChorusCacheSyncObserver);

    public abstract int startClientMixedStream(String str, MixedStreamConfig mixedStreamConfig, ClientMixedStreamConfig clientMixedStreamConfig);

    public abstract int startCloudProxy(List<CloudProxyInfo> list);

    public abstract int startEchoTest(EchoTestConfig echoTestConfig, int i);

    public abstract int startFileRecording(StreamIndex streamIndex, RecordingConfig recordingConfig, RecordingType recordingType);

    public abstract int startHardwareEchoDetection(String str);

    public abstract int startNetworkDetection(boolean z, int i, boolean z2, int i2);

    public abstract int startPushMixedStream(String str, MixedStreamPushTargetConfig mixedStreamPushTargetConfig, MixedStreamConfig mixedStreamConfig);

    public abstract int startPushSingleStream(String str, PushSingleStreamParam pushSingleStreamParam);

    public abstract int startScreenCapture(ScreenMediaType screenMediaType, Intent intent);

    public abstract int startVideoCapture();

    public abstract int startVideoDigitalZoomControl(ZoomDirectionType zoomDirectionType);

    public abstract int stopAudioCapture();

    public abstract int stopAudioRecording();

    public abstract int stopChorusCacheSync();

    public abstract int stopClientMixedStream(String str);

    public abstract int stopCloudProxy();

    public abstract int stopEchoTest();

    public abstract int stopFileRecording(StreamIndex streamIndex);

    public abstract int stopHardwareEchoDetection();

    public abstract int stopNetworkDetection();

    public abstract int stopPushMixedStream(String str, MixedStreamPushTargetType mixedStreamPushTargetType);

    public abstract int stopPushSingleStream(String str);

    public abstract int stopScreenCapture();

    public abstract int stopVideoCapture();

    public abstract int stopVideoDigitalZoomControl();

    public abstract int switchCamera(CameraId cameraId);

    public abstract long takeLocalSnapshot(StreamIndex streamIndex, ISnapshotResultCallback iSnapshotResultCallback);

    public abstract long takeRemoteSnapshot(RemoteStreamKey remoteStreamKey, ISnapshotResultCallback iSnapshotResultCallback);

    public abstract int updateClientMixedStream(String str, MixedStreamConfig mixedStreamConfig, ClientMixedStreamConfig clientMixedStreamConfig);

    public abstract int updateLocalVideoCanvas(StreamIndex streamIndex, int i, int i2);

    public abstract int updateLoginToken(String str);

    public abstract int updatePushMixedStream(String str, MixedStreamPushTargetConfig mixedStreamPushTargetConfig, MixedStreamConfig mixedStreamConfig);

    public abstract int updateRemoteStreamVideoCanvas(RemoteStreamKey remoteStreamKey, int i, int i2);

    public abstract int updateRemoteStreamVideoCanvas(RemoteStreamKey remoteStreamKey, RemoteVideoRenderConfig remoteVideoRenderConfig);

    public abstract int updateScreenCapture(ScreenMediaType screenMediaType);

    public static String getSDKVersion() {
        if (!RTCEngineImpl.initializeNativeLibs()) {
            return "";
        }
        return RTCEngineImpl.getSdkVersion();
    }

    public static synchronized void destroyRTCEngine() {
        RTCEngineImpl rTCEngineImpl = mInstance;
        if (rTCEngineImpl != null) {
            rTCEngineImpl.doDestroy(false);
            mInstance = null;
            mRtcNativeLibraryLoader = null;
            mRtcEglContextChecker = null;
            System.gc();
        }
    }

    public static int setLogConfig(RTCLogConfig rTCLogConfig) {
        if (!RTCEngineImpl.initializeNativeLibs()) {
            return -1;
        }
        return RTCEngineImpl.setLogConfig(rTCLogConfig);
    }

    public static synchronized void destroyRTCEngineMulti(RTCEngine rTCEngine) {
        if (rTCEngine != null) {
            if (rTCEngine == mInstance) {
                destroyRTCEngine();
            } else {
                ((RTCEngineImpl) rTCEngine).doDestroy(true);
                System.gc();
            }
        }
    }

    public static void setRtcNativeLibraryLoader(RTCNativeLibraryLoader rTCNativeLibraryLoader) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set rtc native library loader");
        sb.append(rTCNativeLibraryLoader);
        LogUtil.i("RtcVideo", StringBuilderCache.release(sb));
        mRtcNativeLibraryLoader = rTCNativeLibraryLoader;
    }

    public static synchronized RTCEngine createRTCEngine(EngineConfig engineConfig, IRTCEngineEventHandler iRTCEngineEventHandler) {
        if (EngineConfigCheck.checkValid(engineConfig) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createRTCEngine: engine config is invalid, error code is ");
            sb.append(EngineConfigCheck.checkValid(engineConfig));
            LogUtil.e("RtcVideo", StringBuilderCache.release(sb));
            return null;
        }
        if (RTCEngineImpl.initializeNativeLibs(engineConfig.nativeLoadPath)) {
            RTCEngineImpl rTCEngineImpl = mInstance;
            if (rTCEngineImpl != null) {
                return rTCEngineImpl;
            }
            try {
                RTCEngineImpl rTCEngineImpl2 = new RTCEngineImpl(engineConfig, iRTCEngineEventHandler, null, false, false);
                mInstance = rTCEngineImpl2;
                return rTCEngineImpl2;
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.RTCEngine", "createRTCEngine", "java/lang/IllegalStateException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("createRTCEngine: throw exception ");
                sb2.append(e.getMessage());
                LogUtil.e("RtcVideo", StringBuilderCache.release(sb2));
                return null;
            }
        }
        LogUtil.e("RtcVideo", "createRTCEngine: fail to load native library");
        return null;
    }

    public static synchronized RTCEngine createRTCEngineMulti(EngineConfig engineConfig, IRTCEngineEventHandler iRTCEngineEventHandler) {
        if (EngineConfigCheck.checkValid(engineConfig) != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createRTCEngine: engine config is invalid, error code is ");
            sb.append(EngineConfigCheck.checkValid(engineConfig));
            LogUtil.e("RtcVideo", StringBuilderCache.release(sb));
            return null;
        }
        if (RTCEngineImpl.initializeNativeLibs(engineConfig.nativeLoadPath)) {
            try {
                return new RTCEngineImpl(engineConfig, iRTCEngineEventHandler, null, false, true);
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.RTCEngine", "createRTCEngineMulti", "java/lang/IllegalStateException", ProfileManager.VERSION);
                return null;
            }
        }
        LogUtil.e("RtcVideo", "createRTCEngine: fail to load native library");
        return null;
    }
}
