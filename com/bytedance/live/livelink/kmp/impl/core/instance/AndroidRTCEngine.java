package com.bytedance.live.livelink.kmp.impl.core.instance;

import X.C0P0O;
import X.C642520P1z;
import X.InterfaceC642410P1o;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import android.content.Intent;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.ss.bytertc.engine.GameRoomConfig;
import com.ss.bytertc.engine.IAudioFrameObserver;
import com.ss.bytertc.engine.IAudioFrameProcessor;
import com.ss.bytertc.engine.IGameRoom;
import com.ss.bytertc.engine.IRTCAudioDeviceManager;
import com.ss.bytertc.engine.IRemoteEncodedAudioFrameObserver;
import com.ss.bytertc.engine.IWTNStream;
import com.ss.bytertc.engine.InternalVideoSourceConfig;
import com.ss.bytertc.engine.NetworkTimeInfo;
import com.ss.bytertc.engine.RTCEngineEx;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomEx;
import com.ss.bytertc.engine.RTSRoom;
import com.ss.bytertc.engine.RemoteVideoRenderConfig;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.VideoEncoderConfig;
import com.ss.bytertc.engine.audio.IAudioEffectPlayer;
import com.ss.bytertc.engine.audio.IMediaPlayer;
import com.ss.bytertc.engine.audio.ISimilaritySingScoringManager;
import com.ss.bytertc.engine.audio.ISingScoringManager;
import com.ss.bytertc.engine.data.AlphaLayout;
import com.ss.bytertc.engine.data.AudioAlignmentMode;
import com.ss.bytertc.engine.data.AudioContentTypeConfig;
import com.ss.bytertc.engine.data.AudioEncodeConfig;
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
import com.ss.bytertc.engine.data.MirrorType;
import com.ss.bytertc.engine.data.RecordingConfig;
import com.ss.bytertc.engine.data.RemoteMirrorType;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.SEICountPerFrame;
import com.ss.bytertc.engine.data.ScreenMediaType;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamPriority;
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
import com.ss.bytertc.engine.handler.IExternalVideoEncoderEventHandler;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandler;
import com.ss.bytertc.engine.handler.IRTCEngineEventHandlerEx;
import com.ss.bytertc.engine.handler.RTCEncryptHandler;
import com.ss.bytertc.engine.live.ChorusCacheSyncConfig;
import com.ss.bytertc.engine.live.ClientMixedStreamConfig;
import com.ss.bytertc.engine.live.IChorusCacheSyncObserver;
import com.ss.bytertc.engine.live.IClientMixedStreamObserver;
import com.ss.bytertc.engine.live.MixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetType;
import com.ss.bytertc.engine.live.PushSingleStreamParam;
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
import com.ss.bytertc.engine.video.ISnapshotResultCallback;
import com.ss.bytertc.engine.video.IVideoDeviceManager;
import com.ss.bytertc.engine.video.IVideoEffect;
import com.ss.bytertc.engine.video.IVideoProcessor;
import com.ss.bytertc.engine.video.IVideoSink;
import com.ss.bytertc.engine.video.LocalVideoSinkConfig;
import com.ss.bytertc.engine.video.RTCWatermarkConfig;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import com.ss.bytertc.engine.video.VideoCaptureConfig;
import com.ss.bytertc.engine.video.VideoDecoderConfig;
import com.ss.bytertc.engine.video.VideoPreprocessorConfig;
import com.ss.bytertc.ktv.IKTVManager;
import java.util.List;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class AndroidRTCEngine extends RTCEngineEx {
    public final RTCEngineEx LIZ;
    public final C642520P1z LIZIZ;

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IRTCAudioDeviceManager getAudioDeviceManager() {
        return this.LIZ.getAudioDeviceManager();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IAudioEffectPlayer getAudioEffectPlayer() {
        return this.LIZ.getAudioEffectPlayer();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final AudioRoute getAudioRoute() {
        return this.LIZ.getAudioRoute();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final float getCameraZoomMaxRatio() {
        return this.LIZ.getCameraZoomMaxRatio();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IKTVManager getKTVManager() {
        return this.LIZ.getKTVManager();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long getNativeHandle() {
        return this.LIZ.getNativeHandle();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final NetworkTimeInfo getNetworkTimeInfo() {
        return this.LIZ.getNetworkTimeInfo();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final ISimilaritySingScoringManager getSimilaritySingScoringManager() {
        return this.LIZ.getSimilaritySingScoringManager();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final ISingScoringManager getSingScoringManager() {
        return this.LIZ.getSingScoringManager();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IVideoDeviceManager getVideoDeviceManager() {
        return this.LIZ.getVideoDeviceManager();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IVideoEffect getVideoEffectInterface() {
        return this.LIZ.getVideoEffectInterface();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IWTNStream getWTNStream() {
        return this.LIZ.getWTNStream();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final boolean isCameraExposurePositionSupported() {
        return this.LIZ.isCameraExposurePositionSupported();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final boolean isCameraFocusPositionSupported() {
        return this.LIZ.isCameraFocusPositionSupported();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final boolean isCameraTorchSupported() {
        return this.LIZ.isCameraTorchSupported();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final boolean isCameraZoomSupported() {
        return this.LIZ.isCameraZoomSupported();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int logout() {
        return this.LIZ.logout();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startAudioCapture() {
        return this.LIZ.startAudioCapture();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopAudioCapture() {
        return this.LIZ.stopAudioCapture();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopAudioRecording() {
        return this.LIZ.stopAudioRecording();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopChorusCacheSync() {
        return this.LIZ.stopChorusCacheSync();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopCloudProxy() {
        return this.LIZ.stopCloudProxy();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopEchoTest() {
        return this.LIZ.stopEchoTest();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopHardwareEchoDetection() {
        return this.LIZ.stopHardwareEchoDetection();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopNetworkDetection() {
        return this.LIZ.stopNetworkDetection();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopScreenCapture() {
        return this.LIZ.stopScreenCapture();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopVideoDigitalZoomControl() {
        return this.LIZ.stopVideoDigitalZoomControl();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startVideoCapture() {
        return this.LIZ.startVideoCapture();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopVideoCapture() {
        return this.LIZ.stopVideoCapture();
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int clearVideoWatermark(StreamIndex streamIndex) {
        return this.LIZ.clearVideoWatermark(streamIndex);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final RTCRoom createRTCRoom(String str) {
        return this.LIZ.createRTCRoom(str);
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final RTCRoomEx createRTCRoomEx(String str) {
        return this.LIZ.createRTCRoomEx(str);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final RTSRoom createRTSRoom(String str) {
        return this.LIZ.createRTSRoom(str);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int disableAlphaChannelVideoEncode(StreamIndex streamIndex) {
        return this.LIZ.disableAlphaChannelVideoEncode(streamIndex);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int disableAudioFrameCallback(AudioFrameCallbackMethod audioFrameCallbackMethod) {
        return this.LIZ.disableAudioFrameCallback(audioFrameCallbackMethod);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int disableAudioProcessor(AudioProcessorMethod audioProcessorMethod) {
        return this.LIZ.disableAudioProcessor(audioProcessorMethod);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableAudioAEDReport(int i) {
        return this.LIZ.enableAudioAEDReport(i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final void enableAudioDecoding(boolean z) {
        this.LIZ.enableAudioDecoding(z);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final void enableAudioEncoding(boolean z) {
        this.LIZ.enableAudioEncoding(z);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableAudioPropertiesReport(AudioPropertiesConfig audioPropertiesConfig) {
        return this.LIZ.enableAudioPropertiesReport(audioPropertiesConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableAudioVADReport(int i) {
        return this.LIZ.enableAudioVADReport(i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableCameraAutoExposureFaceMode(boolean z) {
        return this.LIZ.enableCameraAutoExposureFaceMode(z);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableEffectBeauty(boolean z) {
        return this.LIZ.enableEffectBeauty(z);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableExternalSoundCard(boolean z) {
        return this.LIZ.enableExternalSoundCard(z);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableHardWareDecoder(boolean z) {
        return this.LIZ.enableHardWareDecoder(z);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableLocalVoiceReverb(boolean z) {
        return this.LIZ.enableLocalVoiceReverb(z);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enablePlaybackDucking(boolean z) {
        return this.LIZ.enablePlaybackDucking(z);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableVocalInstrumentBalance(boolean z) {
        return this.LIZ.enableVocalInstrumentBalance(z);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IMediaPlayer getMediaPlayer(int i) {
        return this.LIZ.getMediaPlayer(i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int getPeerOnlineStatus(String str) {
        return this.LIZ.getPeerOnlineStatus(str);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pullExternalAudioFrame(AudioFrame audioFrame) {
        return this.LIZ.pullExternalAudioFrame(audioFrame);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushExternalAudioFrame(AudioFrame audioFrame) {
        return this.LIZ.pushExternalAudioFrame(audioFrame);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushExternalEncodedAudioFrame(EncodedAudioFrameData encodedAudioFrameData) {
        return this.LIZ.pushExternalEncodedAudioFrame(encodedAudioFrameData);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushExternalVideoFrame(VideoFrameData videoFrameData) {
        return this.LIZ.pushExternalVideoFrame(videoFrameData);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushReferenceAudioPCMData(AudioFrame audioFrame) {
        return this.LIZ.pushReferenceAudioPCMData(audioFrame);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushScreenAudioFrame(AudioFrame audioFrame) {
        return this.LIZ.pushScreenAudioFrame(audioFrame);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushScreenVideoFrame(VideoFrameData videoFrameData) {
        return this.LIZ.pushScreenVideoFrame(videoFrameData);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int registerAudioFrameObserver(IAudioFrameObserver iAudioFrameObserver) {
        return this.LIZ.registerAudioFrameObserver(iAudioFrameObserver);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int registerAudioProcessor(IAudioFrameProcessor iAudioFrameProcessor) {
        return this.LIZ.registerAudioProcessor(iAudioFrameProcessor);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int registerLocalEncodedVideoFrameObserver(ILocalEncodedVideoFrameObserver iLocalEncodedVideoFrameObserver) {
        return this.LIZ.registerLocalEncodedVideoFrameObserver(iLocalEncodedVideoFrameObserver);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final void registerRemoteEncodedAudioFrameObserver(IRemoteEncodedAudioFrameObserver iRemoteEncodedAudioFrameObserver) {
        this.LIZ.registerRemoteEncodedAudioFrameObserver(iRemoteEncodedAudioFrameObserver);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int registerRemoteEncodedVideoFrameObserver(IRemoteEncodedVideoFrameObserver iRemoteEncodedVideoFrameObserver) {
        return this.LIZ.registerRemoteEncodedVideoFrameObserver(iRemoteEncodedVideoFrameObserver);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int requestRemoteVideoKeyFrame(RemoteStreamKey remoteStreamKey) {
        return this.LIZ.requestRemoteVideoKeyFrame(remoteStreamKey);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long sendServerBinaryMessage(byte[] bArr) {
        return this.LIZ.sendServerBinaryMessage(bArr);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long sendServerMessage(String str) {
        return this.LIZ.sendServerMessage(str);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAnsMode(AnsMode ansMode) {
        return this.LIZ.setAnsMode(ansMode);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAudioProfile(AudioProfileType audioProfileType) {
        return this.LIZ.setAudioProfile(audioProfileType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAudioRenderType(AudioRenderType audioRenderType) {
        return this.LIZ.setAudioRenderType(audioRenderType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAudioRoute(AudioRoute audioRoute) {
        return this.LIZ.setAudioRoute(audioRoute);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAudioScenario(AudioScenarioType audioScenarioType) {
        return this.LIZ.setAudioScenario(audioScenarioType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAudioSourceType(AudioSourceType audioSourceType) {
        return this.LIZ.setAudioSourceType(audioSourceType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setBusinessId(String str) {
        return this.LIZ.setBusinessId(str);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCameraAdaptiveMinimumFrameRate(int i) {
        return this.LIZ.setCameraAdaptiveMinimumFrameRate(i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCameraExposureCompensation(float f) {
        return this.LIZ.setCameraExposureCompensation(f);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCameraTorch(TorchState torchState) {
        return this.LIZ.setCameraTorch(torchState);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCameraZoomRatio(float f) {
        return this.LIZ.setCameraZoomRatio(f);
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final int setCaptureVolume(int i) {
        return this.LIZ.setCaptureVolume(i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCellularEnhancement(MediaTypeEnhancementConfig mediaTypeEnhancementConfig) {
        return this.LIZ.setCellularEnhancement(mediaTypeEnhancementConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setClientMixedStreamObserver(IClientMixedStreamObserver iClientMixedStreamObserver) {
        return this.LIZ.setClientMixedStreamObserver(iClientMixedStreamObserver);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCustomizeEncryptHandler(RTCEncryptHandler rTCEncryptHandler) {
        return this.LIZ.setCustomizeEncryptHandler(rTCEncryptHandler);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setDefaultAudioRoute(AudioRoute audioRoute) {
        return this.LIZ.setDefaultAudioRoute(audioRoute);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setDouyinUserId(String str) {
        return this.LIZ.setDouyinUserId(str);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setDummyCaptureImagePath(String str) {
        return this.LIZ.setDummyCaptureImagePath(str);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setEarMonitorMode(EarMonitorMode earMonitorMode) {
        return this.LIZ.setEarMonitorMode(earMonitorMode);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setEarMonitorVolume(int i) {
        return this.LIZ.setEarMonitorVolume(i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setExternalVideoEncoderEventHandler(IExternalVideoEncoderEventHandler iExternalVideoEncoderEventHandler) {
        return this.LIZ.setExternalVideoEncoderEventHandler(iExternalVideoEncoderEventHandler);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalProxy(List<LocalProxyConfiguration> list) {
        return this.LIZ.setLocalProxy(list);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalSimulcastMode(VideoSimulcastMode videoSimulcastMode) {
        return this.LIZ.setLocalSimulcastMode(videoSimulcastMode);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVideoMirrorType(MirrorType mirrorType) {
        return this.LIZ.setLocalVideoMirrorType(mirrorType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVoiceEqualization(VoiceEqualizationConfig voiceEqualizationConfig) {
        return this.LIZ.setLocalVoiceEqualization(voiceEqualizationConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVoicePitch(int i) {
        return this.LIZ.setLocalVoicePitch(i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVoiceReverbParam(VoiceReverbConfig voiceReverbConfig) {
        return this.LIZ.setLocalVoiceReverbParam(voiceReverbConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setNetBandwidthCompetitionBackgroupLoss(float f) {
        return this.LIZ.setNetBandwidthCompetitionBackgroupLoss(f);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setPlaybackVolume(int i) {
        return this.LIZ.setPlaybackVolume(i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setPublishFallbackOption(PublishFallbackOption publishFallbackOption) {
        return this.LIZ.setPublishFallbackOption(publishFallbackOption);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRtcVideoEventHandler(IRTCEngineEventHandler iRTCEngineEventHandler) {
        this.LIZIZ.LJ = iRTCEngineEventHandler;
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final int setRtcVideoEventHandlerEx(IRTCEngineEventHandlerEx iRTCEngineEventHandlerEx) {
        this.LIZIZ.getClass();
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRuntimeParameters(JSONObject jSONObject) {
        return this.LIZ.setRuntimeParameters(jSONObject);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setScreenAudioSourceType(AudioSourceType audioSourceType) {
        return this.LIZ.setScreenAudioSourceType(audioSourceType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setScreenAudioStreamIndex(StreamIndex streamIndex) {
        return this.LIZ.setScreenAudioStreamIndex(streamIndex);
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final int setScreenCaptureVolume(int i) {
        return this.LIZ.setScreenCaptureVolume(i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setScreenVideoEncoderConfig(VideoEncoderConfig videoEncoderConfig) {
        return this.LIZ.setScreenVideoEncoderConfig(videoEncoderConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setSubscribeFallbackOption(SubscribeFallbackOptions subscribeFallbackOptions) {
        return this.LIZ.setSubscribeFallbackOption(subscribeFallbackOptions);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoCaptureConfig(VideoCaptureConfig videoCaptureConfig) {
        return this.LIZ.setVideoCaptureConfig(videoCaptureConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoCaptureRotation(VideoRotation videoRotation) {
        return this.LIZ.setVideoCaptureRotation(videoRotation);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoDenoiser(VideoDenoiseMode videoDenoiseMode) {
        return this.LIZ.setVideoDenoiser(videoDenoiseMode);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoDigitalZoomControl(ZoomDirectionType zoomDirectionType) {
        return this.LIZ.setVideoDigitalZoomControl(zoomDirectionType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoEncoderConfig(VideoEncoderConfig videoEncoderConfig) {
        return this.LIZ.setVideoEncoderConfig(videoEncoderConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoOrientation(VideoOrientation videoOrientation) {
        return this.LIZ.setVideoOrientation(videoOrientation);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoRotationMode(VideoRotationMode videoRotationMode) {
        return this.LIZ.setVideoRotationMode(videoRotationMode);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVoiceChangerType(VoiceChangerType voiceChangerType) {
        return this.LIZ.setVoiceChangerType(voiceChangerType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVoiceReverbType(VoiceReverbType voiceReverbType) {
        return this.LIZ.setVoiceReverbType(voiceReverbType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startAudioRecording(AudioRecordingConfig audioRecordingConfig) {
        return this.LIZ.startAudioRecording(audioRecordingConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startCloudProxy(List<CloudProxyInfo> list) {
        return this.LIZ.startCloudProxy(list);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startHardwareEchoDetection(String str) {
        return this.LIZ.startHardwareEchoDetection(str);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startVideoDigitalZoomControl(ZoomDirectionType zoomDirectionType) {
        return this.LIZ.startVideoDigitalZoomControl(zoomDirectionType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopClientMixedStream(String str) {
        return this.LIZ.stopClientMixedStream(str);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopFileRecording(StreamIndex streamIndex) {
        return this.LIZ.stopFileRecording(streamIndex);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopPushSingleStream(String str) {
        return this.LIZ.stopPushSingleStream(str);
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final int stopVideoCapture(StreamIndex streamIndex) {
        return this.LIZ.stopVideoCapture(streamIndex);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int switchCamera(CameraId cameraId) {
        return this.LIZ.switchCamera(cameraId);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updateLoginToken(String str) {
        return this.LIZ.updateLoginToken(str);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updateScreenCapture(ScreenMediaType screenMediaType) {
        return this.LIZ.updateScreenCapture(screenMediaType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableAlphaChannelVideoEncode(StreamIndex streamIndex, AlphaLayout alphaLayout) {
        return this.LIZ.enableAlphaChannelVideoEncode(streamIndex, alphaLayout);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableAudioFrameCallback(AudioFrameCallbackMethod audioFrameCallbackMethod, AudioFormat audioFormat) {
        return this.LIZ.enableAudioFrameCallback(audioFrameCallbackMethod, audioFormat);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableAudioProcessor(AudioProcessorMethod audioProcessorMethod, AudioFormat audioFormat) {
        return this.LIZ.enableAudioProcessor(audioProcessorMethod, audioFormat);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int enableHardWareDecoderByCodec(VideoCodecType videoCodecType, boolean z) {
        return this.LIZ.enableHardWareDecoderByCodec(videoCodecType, z);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int feedback(List<ProblemFeedbackOption> list, ProblemFeedbackInfo problemFeedbackInfo) {
        return this.LIZ.feedback(list, problemFeedbackInfo);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int login(String str, String str2) {
        return this.LIZ.login(str, str2);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int muteAudioCapture(StreamIndex streamIndex, boolean z) {
        return this.LIZ.muteAudioCapture(streamIndex, z);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushClientMixedStreamExternalVideoFrame(String str, VideoFrameData videoFrameData) {
        return this.LIZ.pushClientMixedStreamExternalVideoFrame(str, videoFrameData);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int registerLocalVideoProcessor(IVideoProcessor iVideoProcessor, VideoPreprocessorConfig videoPreprocessorConfig) {
        return this.LIZ.registerLocalVideoProcessor(iVideoProcessor, videoPreprocessorConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int sendStreamSyncInfo(byte[] bArr, StreamSycnInfoConfig streamSycnInfoConfig) {
        return this.LIZ.sendStreamSyncInfo(bArr, streamSycnInfoConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setAudioAlignmentProperty(RemoteStreamKey remoteStreamKey, AudioAlignmentMode audioAlignmentMode) {
        return this.LIZ.setAudioAlignmentProperty(remoteStreamKey, audioAlignmentMode);
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final int setAudioContentType(StreamIndex streamIndex, AudioContentTypeConfig audioContentTypeConfig) {
        return this.LIZ.setAudioContentType(streamIndex, audioContentTypeConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final int setAudioEncodeConfig(StreamIndex streamIndex, AudioEncodeConfig audioEncodeConfig) {
        return this.LIZ.setAudioEncodeConfig(streamIndex, audioEncodeConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final int setAudioSourceVolume(StreamIndex streamIndex, int i) {
        return this.LIZ.setAudioSourceVolume(streamIndex, i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setBeautyIntensity(EffectBeautyMode effectBeautyMode, float f) {
        return this.LIZ.setBeautyIntensity(effectBeautyMode, f);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCameraExposurePosition(float f, float f2) {
        return this.LIZ.setCameraExposurePosition(f, f2);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCameraFocusPosition(float f, float f2) {
        return this.LIZ.setCameraFocusPosition(f, f2);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setEncryptInfo(int i, String str) {
        return this.LIZ.setEncryptInfo(i, str);
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final int setLocalStreamPriority(StreamIndex streamIndex, StreamPriority streamPriority) {
        return this.LIZ.setLocalStreamPriority(streamIndex, streamPriority);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVideoCanvas(StreamIndex streamIndex, VideoCanvas videoCanvas) {
        return this.LIZ.setLocalVideoCanvas(streamIndex, videoCanvas);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteAudioPlaybackVolume(RemoteStreamKey remoteStreamKey, int i) {
        return this.LIZ.setRemoteAudioPlaybackVolume(remoteStreamKey, i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteVideoCanvas(RemoteStreamKey remoteStreamKey, VideoCanvas videoCanvas) {
        return this.LIZ.setRemoteVideoCanvas(remoteStreamKey, videoCanvas);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteVideoMirrorType(RemoteStreamKey remoteStreamKey, RemoteMirrorType remoteMirrorType) {
        return this.LIZ.setRemoteVideoMirrorType(remoteStreamKey, remoteMirrorType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteVideoSuperResolution(RemoteStreamKey remoteStreamKey, VideoSuperResolutionMode videoSuperResolutionMode) {
        return this.LIZ.setRemoteVideoSuperResolution(remoteStreamKey, videoSuperResolutionMode);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setServerParams(String str, String str2) {
        return this.LIZ.setServerParams(str, str2);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoDecoderConfig(RemoteStreamKey remoteStreamKey, VideoDecoderConfig videoDecoderConfig) {
        return this.LIZ.setVideoDecoderConfig(remoteStreamKey, videoDecoderConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoDigitalZoomConfig(ZoomConfigType zoomConfigType, float f) {
        return this.LIZ.setVideoDigitalZoomConfig(zoomConfigType, f);
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final int setVideoSource(StreamIndex streamIndex, InternalVideoSourceConfig internalVideoSourceConfig) {
        return this.LIZ.setVideoSource(streamIndex, internalVideoSourceConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoSourceType(StreamIndex streamIndex, VideoSourceType videoSourceType) {
        return this.LIZ.setVideoSourceType(streamIndex, videoSourceType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startChorusCacheSync(ChorusCacheSyncConfig chorusCacheSyncConfig, IChorusCacheSyncObserver iChorusCacheSyncObserver) {
        return this.LIZ.startChorusCacheSync(chorusCacheSyncConfig, iChorusCacheSyncObserver);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startEchoTest(EchoTestConfig echoTestConfig, int i) {
        return this.LIZ.startEchoTest(echoTestConfig, i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startPushSingleStream(String str, PushSingleStreamParam pushSingleStreamParam) {
        return this.LIZ.startPushSingleStream(str, pushSingleStreamParam);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startScreenCapture(ScreenMediaType screenMediaType, Intent intent) {
        return this.LIZ.startScreenCapture(screenMediaType, intent);
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final int startVideoCapture(StreamIndex streamIndex, String str) {
        return this.LIZ.startVideoCapture(streamIndex, str);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int stopPushMixedStream(String str, MixedStreamPushTargetType mixedStreamPushTargetType) {
        return this.LIZ.stopPushMixedStream(str, mixedStreamPushTargetType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long takeLocalSnapshot(StreamIndex streamIndex, ISnapshotResultCallback iSnapshotResultCallback) {
        return this.LIZ.takeLocalSnapshot(streamIndex, iSnapshotResultCallback);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long takeRemoteSnapshot(RemoteStreamKey remoteStreamKey, ISnapshotResultCallback iSnapshotResultCallback) {
        return this.LIZ.takeRemoteSnapshot(remoteStreamKey, iSnapshotResultCallback);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final IGameRoom createGameRoom(String str, GameRoomConfig gameRoomConfig) {
        IGameRoom iGameRoomCreateGameRoom = this.LIZ.createGameRoom(str, gameRoomConfig);
        Intrinsics.checkNotNullExpressionValue(iGameRoomCreateGameRoom, "rtcEngine.createGameRoom(roomId, config)");
        return iGameRoomCreateGameRoom;
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final int pushExternalVideoFrame(StreamIndex streamIndex, VideoFrameData videoFrameData) {
        return this.LIZ.pushExternalVideoFrame(streamIndex, videoFrameData);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setCaptureVolume(StreamIndex streamIndex, int i) {
        return this.LIZ.setCaptureVolume(streamIndex, i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setEarMonitorMode(EarMonitorMode earMonitorMode, int i) {
        return this.LIZ.setEarMonitorMode(earMonitorMode, i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalSimulcastMode(VideoSimulcastMode videoSimulcastMode, VideoEncoderConfig[] videoEncoderConfigArr) {
        return this.LIZ.setLocalSimulcastMode(videoSimulcastMode, videoEncoderConfigArr);
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final int setVideoCaptureConfig(StreamIndex streamIndex, VideoCaptureConfig videoCaptureConfig) {
        return this.LIZ.setVideoCaptureConfig(streamIndex, videoCaptureConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoEncoderConfig(VideoEncoderConfig videoEncoderConfig, JSONObject jSONObject) {
        return this.LIZ.setVideoEncoderConfig(videoEncoderConfig, jSONObject);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updateRemoteStreamVideoCanvas(RemoteStreamKey remoteStreamKey, RemoteVideoRenderConfig remoteVideoRenderConfig) {
        return this.LIZ.updateRemoteStreamVideoCanvas(remoteStreamKey, remoteVideoRenderConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public final int setVideoEncoderConfig(StreamIndex streamIndex, List<VideoEncoderConfig> list) {
        return this.LIZ.setVideoEncoderConfig(streamIndex, list);
    }

    public AndroidRTCEngine(InterfaceC642470P1u service, InterfaceC642410P1o rtcEngine) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(rtcEngine, "rtcEngine");
        this.LIZ = ((C0P0O) rtcEngine).LIZ;
        this.LIZIZ = new C642520P1z(service);
        InterfaceC642540P2b interfaceC642540P2bLJIILL = service.LJIILL();
        if (interfaceC642540P2bLJIILL != null) {
            interfaceC642540P2bLJIILL.LIZ(EventCategory.RTC_ENGINE_EVENT, null, new ALambdaS899S0100000_15(this, 756));
        }
        InterfaceC642540P2b interfaceC642540P2bLJIILL2 = service.LJIILL();
        if (interfaceC642540P2bLJIILL2 != null) {
            interfaceC642540P2bLJIILL2.LIZ(EventCategory.RTC_ENGINE_EVENT_EX, null, new ALambdaS899S0100000_15(this, 757));
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int pushExternalEncodedVideoFrame(StreamIndex streamIndex, int i, RTCEncodedVideoFrame rTCEncodedVideoFrame) {
        return this.LIZ.pushExternalEncodedVideoFrame(streamIndex, i, rTCEncodedVideoFrame);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int sendSEIMessage(StreamIndex streamIndex, byte[] bArr, int i) {
        return this.LIZ.sendSEIMessage(streamIndex, bArr, i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long sendUserBinaryMessageOutsideRoom(String str, byte[] bArr, MessageConfig messageConfig) {
        return this.LIZ.sendUserBinaryMessageOutsideRoom(str, bArr, messageConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final long sendUserMessageOutsideRoom(String str, String str2, MessageConfig messageConfig) {
        return this.LIZ.sendUserMessageOutsideRoom(str, str2, messageConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVideoSink(StreamIndex streamIndex, IVideoSink iVideoSink, int i) {
        return this.LIZ.setLocalVideoSink(streamIndex, iVideoSink, i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteUserPriority(String str, String str2, RemoteUserPriority remoteUserPriority) {
        return this.LIZ.setRemoteUserPriority(str, str2, remoteUserPriority);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteVideoSink(RemoteStreamKey remoteStreamKey, IVideoSink iVideoSink, RemoteVideoSinkConfig remoteVideoSinkConfig) {
        return this.LIZ.setRemoteVideoSink(remoteStreamKey, iVideoSink, remoteVideoSinkConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setVideoWatermark(StreamIndex streamIndex, String str, RTCWatermarkConfig rTCWatermarkConfig) {
        return this.LIZ.setVideoWatermark(streamIndex, str, rTCWatermarkConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startClientMixedStream(String str, MixedStreamConfig mixedStreamConfig, ClientMixedStreamConfig clientMixedStreamConfig) {
        return this.LIZ.startClientMixedStream(str, mixedStreamConfig, clientMixedStreamConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startFileRecording(StreamIndex streamIndex, RecordingConfig recordingConfig, RecordingType recordingType) {
        return this.LIZ.startFileRecording(streamIndex, recordingConfig, recordingType);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startPushMixedStream(String str, MixedStreamPushTargetConfig mixedStreamPushTargetConfig, MixedStreamConfig mixedStreamConfig) {
        return this.LIZ.startPushMixedStream(str, mixedStreamPushTargetConfig, mixedStreamConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updateClientMixedStream(String str, MixedStreamConfig mixedStreamConfig, ClientMixedStreamConfig clientMixedStreamConfig) {
        return this.LIZ.updateClientMixedStream(str, mixedStreamConfig, clientMixedStreamConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updateLocalVideoCanvas(StreamIndex streamIndex, int i, int i2) {
        return this.LIZ.updateLocalVideoCanvas(streamIndex, i, i2);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updatePushMixedStream(String str, MixedStreamPushTargetConfig mixedStreamPushTargetConfig, MixedStreamConfig mixedStreamConfig) {
        return this.LIZ.updatePushMixedStream(str, mixedStreamPushTargetConfig, mixedStreamConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int updateRemoteStreamVideoCanvas(RemoteStreamKey remoteStreamKey, int i, int i2) {
        return this.LIZ.updateRemoteStreamVideoCanvas(remoteStreamKey, i, i2);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setLocalVideoSink(StreamIndex streamIndex, IVideoSink iVideoSink, LocalVideoSinkConfig localVideoSinkConfig) {
        return this.LIZ.setLocalVideoSink(streamIndex, iVideoSink, localVideoSinkConfig);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int setRemoteVideoSink(RemoteStreamKey remoteStreamKey, IVideoSink iVideoSink, int i) {
        return this.LIZ.setRemoteVideoSink(remoteStreamKey, iVideoSink, i);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int startNetworkDetection(boolean z, int i, boolean z2, int i2) {
        return this.LIZ.startNetworkDetection(z, i, z2, i2);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public final int sendSEIMessage(StreamIndex streamIndex, byte[] bArr, int i, SEICountPerFrame sEICountPerFrame) {
        return this.LIZ.sendSEIMessage(streamIndex, bArr, i, sEICountPerFrame);
    }
}
