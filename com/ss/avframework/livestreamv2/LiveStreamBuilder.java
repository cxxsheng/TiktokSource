package com.ss.avframework.livestreamv2;

import X.C0OYQ;
import X.C0OYR;
import X.C0OYT;
import X.C0OYW;
import X.C0OYZ;
import X.C0OZF;
import X.C0OZP;
import X.C0OZQ;
import X.C0OZT;
import X.C0OZU;
import X.C625370OYa;
import X.C625520OYp;
import X.C625780OZp;
import X.C631470Oj0;
import X.C640570Oxg;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.ss.avframework.codec.MediaCodecUtils;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.livestreamv2.core.DummyLiveCoreImpl;
import com.ss.avframework.livestreamv2.log.ILogUploader;
import com.ss.avframework.livestreamv2.log.InternalUploaderImpl;
import com.ss.avframework.livestreamv2.utils.MathUtils;
import com.ss.avframework.livestreamv2.utils.NumberInit;
import com.ss.avframework.livestreamv2.utils.StringUtils;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.YuvConverter;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.GlobalControler;
import com.ss.avframework.utils.JsonUtils;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.TransportContextUtils;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LiveStreamBuilder {
    public static final int AUDIO_CAPTURE_DEVICE_AUDIORECORD = 1;
    public static final int AUDIO_CAPTURE_DEVICE_OPENSL = 2;
    public Object assetManager;
    public JSONObject dumpFrameParams;
    public boolean effectAlgorithmAB;
    public String effectModePath;
    public String effectPlatformConfig;
    public Object effectResourceFinder;
    public String encryptedLiveAuth;
    public AppInfo mAppInfo;
    public Context mContext;
    public Handler mExternalCameraHandler;
    public ILogUploader mLogUploader;
    public String mScreenVirtualDisplayName;
    public JSONObject mSdkParams;
    public String mSdkParamsStr;
    public Intent screenCaptureIntent;
    public String streamID;
    public boolean useNewEffectEngine;
    public boolean useTTFaceDetect;
    public final C0OZF mSdkSetting = new C0OZF();
    public String mProjectKey = null;
    public String mPushUrlPrefix = "";
    public int mRtmpPort = -1;
    public boolean mUseShareRecorder = true;
    public boolean enableScreenPermissonOpt = false;
    public List<ISdkParamsUpdateListener> sdkParamsUpdateListeners = new ArrayList();
    public int pauseFps = -1;
    public boolean pauseDisableEffectSwitch = false;
    public int audioQuantizeGapPeriod = 0;
    public int videoWidth = OpenOptimizeTakePhotoMaxW.OPTION_W;
    public int videoHeight = OpenOptimizeTakePhotoMaxH.OPTION_H;
    public int videoLevel = 2;
    public int videoGop = 0;
    public boolean enableAudioEncodeAccelera = false;
    public int audioBitwidth = 16;
    public int vsyncModuleMaxIntevalOnNowMs = LivePhotoEditExperiments.DEFAULT;
    public int vsyncModuleMaxIntevalOnFrameMs = 3000;
    public int videoAnalysisSitiCycle = -1;
    public int videoAnalysisSitiMaxFrameArea = 0;
    public final ILogUploader internalLogUploader = new InternalUploaderImpl();
    public int fpsForEncode = 0;
    public boolean mAllowMicCaptureOnBackground = false;
    public boolean mAllowVideoCaptureOnBackground = false;

    private JSONObject fetchStrategyCenterConfig() {
        return null;
    }

    public int getVideoMixerOutHeight() {
        return 0;
    }

    public int getVideoMixerOutWidth() {
        return 0;
    }

    public boolean is2DTransDisabled() {
        return false;
    }

    public boolean isCropScaleDisabled() {
        return false;
    }

    public boolean isDropFramesDisabled() {
        return false;
    }

    public boolean isEnableKTV() {
        return false;
    }

    public boolean isUsingLiveStreamAudioCapture() {
        return true;
    }

    public void setEnableKTV(boolean z) {
    }

    public LiveStreamBuilder setUsingLiveStreamAudioCapture(boolean z) {
        return this;
    }

    public LiveStreamBuilder setVideoMixerOutHeight(int i) {
        return this;
    }

    public LiveStreamBuilder setVideoMixerOutWidth(int i) {
        return this;
    }

    public static class AppInfo {
        public String appID;
        public String appVersion;
        public String deviceId;

        public AppInfo() {
        }

        public String getAppID() {
            return this.appID;
        }

        public String getAppVersion() {
            return this.appVersion;
        }

        public String getDeviceId() {
            return this.deviceId;
        }

        public JSONObject toJSONObject() {
            try {
                return new JSONObject().put("appId", this.appID).put("appVersion", this.appVersion).put("deviceId", this.deviceId);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamBuilder$AppInfo", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }

        public AppInfo setAppID(String str) {
            this.appID = str;
            return this;
        }

        public AppInfo setAppVersion(String str) {
            this.appVersion = str;
            return this;
        }

        public AppInfo setDeviceId(String str) {
            this.deviceId = str;
            return this;
        }

        public AppInfo(JSONObject jSONObject) {
            try {
                String strOptString = jSONObject.optString("appId");
                if (!TextUtils.isEmpty(strOptString)) {
                    this.appID = strOptString;
                }
                String strOptString2 = jSONObject.optString("appVersion");
                if (!TextUtils.isEmpty(strOptString2)) {
                    this.appVersion = strOptString2;
                }
                String strOptString3 = jSONObject.optString("deviceId");
                if (!TextUtils.isEmpty(strOptString3)) {
                    this.deviceId = strOptString3;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamBuilder$AppInfo", "<i", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public AppInfo getAppInfo() {
        return this.mAppInfo;
    }

    public Object getAssetManager() {
        return this.assetManager;
    }

    public int getAudioBitwidth() {
        return this.audioBitwidth;
    }

    public int getAudioQuantizeGapPeriod() {
        return this.audioQuantizeGapPeriod;
    }

    public Context getContext() {
        return this.mContext;
    }

    public JSONObject getDumpFrameParams() {
        return this.dumpFrameParams;
    }

    public boolean getEffectAlgorithmAB() {
        return this.effectAlgorithmAB;
    }

    public String getEffectModePath() {
        return this.effectModePath;
    }

    public String getEffectPlatformConfig() {
        return this.effectPlatformConfig;
    }

    public Object getEffectResourceFinder() {
        return this.effectResourceFinder;
    }

    public Handler getExternalCameraHandler() {
        return this.mExternalCameraHandler;
    }

    public String getLiveAuthString() {
        return this.encryptedLiveAuth;
    }

    public ILogUploader getLogUploader() {
        return this.mLogUploader;
    }

    public String getPushUrlPrefix() {
        return this.mPushUrlPrefix;
    }

    public int getRtmpPort() {
        return this.mRtmpPort;
    }

    public Intent getScreenCaptureIntent() {
        return this.screenCaptureIntent;
    }

    public String getScreenVirtualDisplayName() {
        return this.mScreenVirtualDisplayName;
    }

    public JSONObject getSdkParams() {
        return this.mSdkParams;
    }

    public C0OZF getSdkSetting() {
        return this.mSdkSetting;
    }

    public int getVideoAnalysisSitiCycle() {
        return this.videoAnalysisSitiCycle;
    }

    public int getVideoAnalysisSitiMaxFrameArea() {
        return this.videoAnalysisSitiMaxFrameArea;
    }

    public int getVideoFpsForEncode() {
        return this.fpsForEncode;
    }

    public int getVideoGop() {
        return this.videoGop;
    }

    public int getVideoHeight() {
        return this.videoHeight;
    }

    public int getVideoLevel() {
        return this.videoLevel;
    }

    public int getVideoWidth() {
        return this.videoWidth;
    }

    public int getVsyncModuleMaxIntevalOnFrameMs() {
        return this.vsyncModuleMaxIntevalOnFrameMs;
    }

    public int getVsyncModuleMaxIntevalOnNowMs() {
        return this.vsyncModuleMaxIntevalOnNowMs;
    }

    public boolean isAllowMicCaptureOnBackground() {
        return this.mAllowMicCaptureOnBackground;
    }

    public boolean isAllowVideoCaptureOnBackground() {
        return this.mAllowVideoCaptureOnBackground;
    }

    public boolean isEnableAudioEncodeAccelera() {
        return this.enableAudioEncodeAccelera;
    }

    public boolean isEnableScreenPermissionOpt() {
        return this.enableScreenPermissonOpt;
    }

    public boolean isPauseDisableEffectSwitch() {
        return this.pauseDisableEffectSwitch;
    }

    public boolean isUseNewEffectEngine() {
        return this.useNewEffectEngine;
    }

    public boolean isUseShareRecorder() {
        return this.mUseShareRecorder;
    }

    public boolean isUseTTFaceDetect() {
        return this.useTTFaceDetect;
    }

    public ILiveStream createDummy() {
        return new DummyLiveCoreImpl();
    }

    public boolean enableKaraokeRegulator() {
        return getSdkSetting().enableKaraokeRegulator;
    }

    public boolean enableNew3ARmsStatistics() {
        return getPushBase().enableNew3ARmsStatistics;
    }

    public int getAudioBitrate() {
        return getPushBase().audioBitrate;
    }

    public int getAudioCalDBSwitch() {
        return getPushBase().audioCalDBSwitch;
    }

    public int getAudioCaptureBitwidth() {
        return getAudioCaptureParams().LIZ;
    }

    public int getAudioCaptureChannel() {
        return getAudioCaptureParams().channel;
    }

    public int getAudioCaptureChannelOnVoIP() {
        return getAudioCaptureParams().channelOnVoIP;
    }

    public int getAudioCaptureDevice() {
        return getAudioCaptureParams().device;
    }

    public C0OZU getAudioCaptureParams() {
        return this.mSdkSetting.captureBase.audioCapture;
    }

    public int getAudioCaptureSampleHZ() {
        return getAudioCaptureParams().sample;
    }

    public int getAudioCaptureSampleHZOnVoIP() {
        return getAudioCaptureParams().sampleOnVoIP;
    }

    public int getAudioChannel() {
        return getPushBase().audioChannel;
    }

    public int getAudioEncoder() {
        return getPushBase().LIZLLL;
    }

    public int getAudioProfile() {
        return getPushBase().LJ;
    }

    public boolean getAudioRenderSinkStartOpt() {
        return getPushBase().audioRenderSinkStartOpt;
    }

    public int getAudioSampleHZ() {
        return getPushBase().audioSample;
    }

    public int getAudioVariableBitrateMode() {
        return getPushBase().audioVariableBitrateMode;
    }

    public boolean getAudioVariableBitrateSwitch() {
        return getPushBase().audioVariableBitrateSwitch;
    }

    public boolean getBackoffReconnect() {
        return getPushBase().backoffReconnect;
    }

    public int getBgMode() {
        return getPushBase().bgMode;
    }

    public int getBitrateAdaptStrategy() {
        return getPushBase().bitrateStrategy;
    }

    public int getBitrateAdjustSwitch() {
        return getPushBase().disAbleBitrateAdjust;
    }

    public int getByteVC1MosaicIssueOptimize() {
        return getPushBase().byteVC1MosaicIssueOptimizeLevel;
    }

    public int getByteVC1Preset() {
        return getPushBase().byteVC1Preset;
    }

    public int getCameraFaceAEStratety() {
        return getVideoCaptureParams().cameraFaceAEStrategy;
    }

    public int getCameraFrameFormat() {
        return getVideoCaptureParams().cameraFrameFormat;
    }

    public int getCameraFrameRateStrategy() {
        return getVideoCaptureParams().cameraFrameRateStrategy;
    }

    public int getCameraLogLevel() {
        return getVideoCaptureParams().cameraLogLevel;
    }

    public int getCameraMode() {
        return getVideoCaptureParams().cameraMode;
    }

    public boolean getCameraOpenCloseSync() {
        return getVideoCaptureParams().isCameraOpenCloseSync;
    }

    public int getCameraOpenRetryCnt() {
        return getVideoCaptureParams().cameraOpenRetryCount;
    }

    public int getCameraRetryStartPreviewCnt() {
        return getVideoCaptureParams().cameraRetryStartPreviewCount;
    }

    public String getCameraTexMinFilter() {
        return getVideoCaptureParams().textureMinFilter;
    }

    public int getCameraType() {
        return getVideoCaptureParams().cameraType;
    }

    public int getCaptureAdaptedHeight() {
        return getPushBase().capAdaptedHeight;
    }

    public int getCaptureAdaptedWidth() {
        return getPushBase().capAdaptedWidth;
    }

    public int getChangeEncodeFpsThreshold() {
        return getPushBase().changeEncodeFpsThreshold;
    }

    public int getChangeEncodeFpsVersion() {
        return getPushBase().changeEncodeFpsVersion;
    }

    public int getCheckEncodeFpsInterval() {
        return getPushBase().checkEncodeFpsInterval;
    }

    public int getEffectLogLevel() {
        return getPushBase().effectLogLevel;
    }

    public boolean getEnableExternalCamera() {
        return getVideoCaptureParams().enableExternalCamera;
    }

    public boolean getEnableExternalEffect() {
        return getPushBase().enableExternalEffect;
    }

    public boolean getEnableMatrixOpt() {
        return getPushBase().enableMatrixOpt;
    }

    public double getEnableMaxTimePeriodGopSec() {
        return getPushBase().enableMaxTimePeriodGopSec;
    }

    public boolean getEnableScreenCaptureRetry() {
        return getPushBase().enableScreenCaptureRetry;
    }

    public boolean getEnableVenderAdvanceAudio() {
        return getPushBase().enableVendorAdvanceAudio;
    }

    public int getFilterBufferPoolSize() {
        return getPushBase().filterBufferPoolSize;
    }

    public int getFilterProcessType() {
        return getPushBase().filterProcessType;
    }

    public boolean getForceUseRealGlVersion() {
        return getPushBase().forceUseRealGlVersion;
    }

    public int getFrameRateMode() {
        return getPushBase().frameRateMode;
    }

    public float getGameInnerVolume() {
        return getAudioCaptureParams().gameInnerVolume;
    }

    public int getGlVersion() {
        return GLThreadManager.getConfigGLVersion();
    }

    public C640570Oxg getInteract() {
        return this.mSdkSetting.mVPassInteractCfg;
    }

    public boolean getInteractRenderSinkSkipJni() {
        return getPushBase().interactRenderSinkSkipJni;
    }

    public boolean getIsForceCloseCamera() {
        return getVideoCaptureParams().isForceCloseCamera;
    }

    public int getMaxChangeEncodeFpsTimes() {
        return getPushBase().maxChangeEncodeFpsTimes;
    }

    public int getMaxReconnectInterval() {
        return getPushBase().maxReconnectInterval;
    }

    public boolean getNeedOesTo2D() {
        return getVideoCaptureParams().needOesTo2D;
    }

    public C0OYZ getNodeOptParams() {
        return this.mSdkSetting.nodeOpt;
    }

    public double getNoiseSuppress() {
        return getPushBase().noiseSuppress;
    }

    public C625780OZp getOneKeyProcessParams() {
        return this.mSdkSetting.mPushBase.oneKeyProcess;
    }

    public int getPauseFps() {
        return getPushBase().pauseFps;
    }

    public boolean getPreviewRenderSinkSkipJni() {
        return getPushBase().previewRenderSinkSkipJni;
    }

    public C0OZP getPushBase() {
        return this.mSdkSetting.mPushBase;
    }

    public C625520OYp getPushStallConfigParams() {
        return this.mSdkSetting.pushStallConfig;
    }

    public boolean getPushStallStatistics() {
        return getPushBase().enablePushStallStatistics;
    }

    public C0OYR getQuicParams() {
        return this.mSdkSetting.quicParams;
    }

    public boolean getReconnectImmediately() {
        return getPushBase().reconnectImmediately;
    }

    public boolean getRedundantCallbackOpt() {
        return getPushBase().redundantCallbackOpt;
    }

    public int getRequiredCameraLevel() {
        return getVideoCaptureParams().requiredCameraLevel;
    }

    public String getRtmNackListParam() {
        return this.mSdkSetting.mPushBase.rtmNackListParam;
    }

    public C0OYQ getRtmpCacheCfgParams() {
        return this.mSdkSetting.rtmpCacheConfig;
    }

    public int getRtmpReconnectCounts() {
        return getPushBase().retryConnectCount;
    }

    public int getRtmpReconnectIntervalSeconds() {
        return getPushBase().reconnectInterval;
    }

    public int getScreenAudioCaptureDelayMicPackage() {
        return getAudioCaptureParams().delayScreenMicPackage;
    }

    public boolean getSeiProcessor() {
        return getPushBase().enableSeiProcessor;
    }

    public int getSeiProcessorInterval() {
        return getPushBase().seiProcessorInterval;
    }

    public boolean getSeiProcessorSendRoi() {
        return getPushBase().seiProcessorSendRoi;
    }

    public int getSetInitBitrateToMax() {
        return getPushBase().setInitBitrateToMax;
    }

    public double getSoftwareEncoderBitRateRatioMaxtoDefault() {
        return getPushBase().softwareEncoderBitRateRatioMaxtoDefault;
    }

    public double getSoftwareEncoderBitRateRatioMintoDefault() {
        return getPushBase().softwareEncoderBitRateRatioMintoDefault;
    }

    public int getSoftwareEncoderMinMaxBitrateAdjust() {
        return getPushBase().softwareEncoderMinMaxBitrateAdjust;
    }

    public int getStreamPublishSuccessInterval() {
        return getPushBase().streamPublishSuccessInterval;
    }

    public long getUploadLogInterval() {
        return getPushBase().uploadLogInterval;
    }

    public boolean getUseHint() {
        return getVideoCaptureParams().isUseHint;
    }

    public double getVfrSupportedRatio() {
        return getPushBase().vfrSupportedRatio;
    }

    public int getVideoAdapterCropMode() {
        return getPushBase().videoAdapterCropMode;
    }

    public int getVideoBitrate() {
        return getPushBase().defaultBitrate;
    }

    public int getVideoBitrateMode() {
        return getPushBase().LIZIZ;
    }

    public int getVideoCaptureDevice() {
        return getVideoCaptureParams().device;
    }

    public int getVideoCaptureFps() {
        return getVideoCaptureParams().fps;
    }

    public int getVideoCaptureHeight() {
        return getVideoCaptureParams().height;
    }

    public int getVideoCaptureMinFps() {
        return getVideoCaptureParams().minFps;
    }

    public C0OZQ getVideoCaptureParams() {
        return this.mSdkSetting.captureBase.videoCapture;
    }

    public int getVideoCaptureWidth() {
        return getVideoCaptureParams().width;
    }

    public int getVideoEncoder() {
        return getPushBase().LIZ;
    }

    public int getVideoFps() {
        return getPushBase().fps;
    }

    public float getVideoGopSec() {
        return getPushBase().gopSec;
    }

    public int getVideoMaxBitrate() {
        return getPushBase().maxBitrate;
    }

    public int getVideoMinBitrate() {
        return getPushBase().minBitrate;
    }

    public int getVideoProfile() {
        return getPushBase().LIZJ;
    }

    public boolean isAlignTo16() {
        return getPushBase().forceAlignTo16;
    }

    public boolean isBgPushWithAdaptedResolution() {
        return getPushBase().bgPushWithAdaptedResolution;
    }

    public boolean isCameraEnableFallback() {
        return getVideoCaptureParams().enableFallback;
    }

    public boolean isCameraEnableWideAngle() {
        return getVideoCaptureParams().enableWideAngle;
    }

    public boolean isCameraEnableWideFov() {
        return getVideoCaptureParams().enableWideFov;
    }

    public boolean isEffectDisabled() {
        return getPushBase().disableEffect;
    }

    public boolean isEnableAddRtmNackList() {
        return this.mSdkSetting.mPushBase.enableAddRtmNackList;
    }

    public boolean isEnableAecAutoSwitch() {
        return getPushBase().aecAutoSwitch;
    }

    public boolean isEnableAlgorithmSyncer() {
        return getPushBase().enableAlgorithmSyncer;
    }

    public boolean isEnableAudioHighQuality() {
        return getAudioCaptureParams().useHighQuality;
    }

    public boolean isEnableAutoVolume() {
        return getPushBase().enableAutoVolume;
    }

    public boolean isEnableByteAudioFilterOptimize() {
        return getPushBase().enableByteAudioFilterOptimized;
    }

    public boolean isEnableCalculateAudioLoudness() {
        return getPushBase().enableCalculateAudioLoudness;
    }

    public boolean isEnableCallbackStop() {
        return getVideoCaptureParams().enableCallBackStop;
    }

    public boolean isEnableCameraPreviewTemplate() {
        return getVideoCaptureParams().enableCameraPreviewTemplate;
    }

    public boolean isEnableConstantTimePeriodGop() {
        return getPushBase().enableConstantTimePeriodGop;
    }

    public boolean isEnableDropFrameWhenNoBuffer() {
        return getPushBase().enableDropFrameWhenNoBuffer;
    }

    public boolean isEnableFindContour() {
        return getPushBase().enableFindContour;
    }

    public boolean isEnableForceGlFinish() {
        return GLThreadManager.isEnableForceGLFinish();
    }

    public boolean isEnableFrontCameraContinueFocus() {
        return getVideoCaptureParams().enableFrontCameraContinueFocus;
    }

    public boolean isEnableGammaCorrectionAtExternVideoCapture() {
        return getPushBase().gammaCorrectionOnExternVideoCapture;
    }

    public boolean isEnableGlobalGlContextMutex() {
        return GLThreadManager.isEnableForceGLFinish();
    }

    public boolean isEnableLocalIPTransfer() {
        return this.mSdkSetting.mPushBase.isEnableLocalTransfer;
    }

    public boolean isEnableNewNetWorkQuality() {
        return getPushBase().enableNewNetWorkQuality;
    }

    public boolean isEnableOpenCamera1Opt() {
        return getVideoCaptureParams().enableOpenCamera1Opt;
    }

    public boolean isEnablePitchShift() {
        return getPushBase().enablePitchShift;
    }

    public boolean isEnableResetFpsRange() {
        return getVideoCaptureParams().resetFpsRange;
    }

    public boolean isEnableStabilization() {
        return getVideoCaptureParams().enableCameraStabilization;
    }

    public boolean isEnableThreeBuffer() {
        return getPushBase().enableThreeBuffer;
    }

    public boolean isEnableVideoBFrame() {
        return getPushBase().enableBFrame;
    }

    public boolean isEnableVideoEncodeAccelera() {
        return getPushBase().useHardwareEncode;
    }

    public boolean isFilterBufferPoolSyncMode() {
        return getPushBase().filterBufferPoolSyncMode;
    }

    public boolean isHWEncodeOesDirectly() {
        return getPushBase().hwEncodeOes;
    }

    public boolean isSupportCameraSwitchInternal() {
        return getPushBase().cameraSwitchInternal;
    }

    public boolean isVECamera2API() {
        return getVideoCaptureParams().useCamera2Api;
    }

    public String liveioSettings() {
        return getPushBase().liveioSettings;
    }

    public String rtsConfig() {
        return getPushBase().rtsConfig;
    }

    public boolean usingMainGLThreadConvertYuv() {
        return getPushBase().usingMainGLThreadConvertYuv;
    }

    public ILiveStream create() {
        return new LiveStream(this, null, null, null, null);
    }

    public C0OYT getRtmpBwEstCfgParams() {
        return this.mSdkSetting.rtmpCacheConfig.LJJIIJ();
    }

    public C0OYW getRtmpLWReconnectCfgParams() {
        return this.mSdkSetting.rtmpCacheConfig.LJJIIJZLJL();
    }

    public String getSessionID() {
        return getSdkSetting().commonParams.LIZIZ();
    }

    public int getStatisticsType() {
        return getSdkSetting().switchParams.LJJII();
    }

    public boolean hasEffectProcessor() {
        if (getEffectModePath() == null && getEffectResourceFinder() == null) {
            return false;
        }
        return true;
    }

    public boolean isEnableRetryOnceOpenCamera() {
        return this.mSdkSetting.captureBase.videoCapture.enableRetryOnceOpenCamera;
    }

    public boolean isUsing0ByteBufferFillTexture() {
        return getSdkSetting().captureBase.videoCapture.using0ByteBufferFillTexture;
    }

    public boolean rtmEnableHttps() {
        return getSdkSetting().switchParams.LJIILL();
    }

    public boolean rtmFixSigslotCrash() {
        return getSdkSetting().switchParams.LJ();
    }

    public int rtmNetBadInterval() {
        return getSdkSetting().switchParams.LJIILLIIL();
    }

    public double rtmNetBadLos() {
        return getSdkSetting().switchParams.LJIIZILJ();
    }

    public int rtmNetBadRtt() {
        return getSdkSetting().switchParams.LJIJ();
    }

    public int rtmNetPoorInterval() {
        return getSdkSetting().switchParams.LJIJI();
    }

    public double rtmNetPoorLos() {
        return getSdkSetting().switchParams.LJIJJ();
    }

    public int rtmNetPoorRtt() {
        return getSdkSetting().switchParams.LJIJJLI();
    }

    public boolean rtmNetReport() {
        return getSdkSetting().switchParams.LJIL();
    }

    public int rtmSendPacketProtect() {
        return getSdkSetting().switchParams.LJJ();
    }

    public boolean rtsEnableDtls() {
        return getSdkSetting().switchParams.LJJIFFI();
    }

    public int rtsHttpPort() {
        return getSdkSetting().commonParams.LIZ();
    }

    public void dispatchSdkParamsChange() {
        for (ISdkParamsUpdateListener iSdkParamsUpdateListener : this.sdkParamsUpdateListeners) {
            if (iSdkParamsUpdateListener != null) {
                iSdkParamsUpdateListener.onParamsUpdate();
            }
        }
    }

    public int getExpectedVideoFps() {
        int i = this.fpsForEncode;
        if (i > 0 && i < getVideoFps()) {
            return this.fpsForEncode;
        }
        return getVideoFps();
    }

    public int getPSNRStatisticsFrames() {
        if (getSdkSetting().psnrStatisics != null) {
            return getSdkSetting().psnrStatisics.LIZIZ();
        }
        return 20;
    }

    public int getResolutionAdaptedQuirks() {
        if (getPushBase().disableSetCapAdaptedQuirks) {
            return 1;
        }
        return getPushBase().capAdaptedQuirks;
    }

    public int getRoiOn() {
        return getRoiOn(getPushBase().LIZ, getPushBase().useHardwareEncode);
    }

    public TEBundle getRoiSettings() {
        return getRoiSettings(getPushBase().LIZ, getPushBase().useHardwareEncode);
    }

    public boolean hasBmfAlgorithms() {
        C0OZP pushBase = getPushBase();
        if (pushBase.noiseEvaluateParams == null && pushBase.vqScoreParams == null && pushBase.colorHistParams == null && pushBase.videoDenoiseParams == null && pushBase.autoBrightParams == null) {
            return false;
        }
        return true;
    }

    public boolean isEnablePSNR() {
        if (getSdkSetting().psnrStatisics != null && getSdkSetting().psnrStatisics.LIZ()) {
            return true;
        }
        return false;
    }

    public void releaseHandles() {
        this.mContext = null;
        this.assetManager = null;
        this.effectResourceFinder = null;
        this.mLogUploader = ILogUploader.Companion.getDummy();
        this.screenCaptureIntent = null;
    }

    public int getPSNRPeriodSeconds() {
        C625370OYa c625370OYa = getSdkSetting().psnrStatisics;
        if (c625370OYa.LIZLLL() > 0 && getVideoGopSec() > 0.99f) {
            return Math.round(c625370OYa.LIZLLL() * getVideoGopSec());
        }
        if (c625370OYa.LJ() > 0) {
            return c625370OYa.LJ();
        }
        return 30;
    }

    public String getQosId() throws JSONException {
        if (!TextUtils.isEmpty(getPushBase().qosId)) {
            try {
                getPushBase().qosIdV2.put(getPushBase().qosId, true);
                getPushBase().qosId = null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamBuilder", "getQosId", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(getPushBase().qosIdV2);
    }

    public String getStreamId() {
        if (!TextUtils.isEmpty(this.streamID)) {
            return this.streamID;
        }
        if (!TextUtils.isEmpty(getSessionID())) {
            this.streamID = getSessionID();
        } else {
            this.streamID = UUID.randomUUID().toString().replace(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
        }
        return this.streamID;
    }

    public boolean isNetFpsAdaptiveEnable() {
        try {
            C0OYQ rtmpCacheCfgParams = getRtmpCacheCfgParams();
            if (!NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIILJJIL()))) {
                return false;
            }
            if (rtmpCacheCfgParams.LJIILJJIL() <= 0) {
                return false;
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamBuilder", "isNetFpsAdaptiveEnable", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            AVLog.logKibana(6, "TinyJson", "parse sdkParams json failed", e);
            return false;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    private void parseUrlPrefixAndPort() {
        String str = this.mSdkSetting.suggestProtocol;
        str.getClass();
        switch (str.hashCode()) {
            case 106008:
                if (str.equals("kcp")) {
                    this.mPushUrlPrefix = "rtmpk://";
                    this.mRtmpPort = this.mSdkSetting.rtmpPorts.get("kcp").intValue();
                    break;
                }
                break;
            case 114657:
                if (str.equals("tcp")) {
                    this.mPushUrlPrefix = "rtmp://";
                    this.mRtmpPort = this.mSdkSetting.rtmpPorts.get("tcp").intValue();
                    break;
                }
                break;
            case 114939:
                if (str.equals("tls")) {
                    this.mPushUrlPrefix = "rtmps://";
                    this.mRtmpPort = this.mSdkSetting.rtmpPorts.get("tls").intValue();
                    break;
                }
                break;
            case 3482174:
                if (str.equals("quic")) {
                    this.mPushUrlPrefix = "rtmpq://";
                    this.mRtmpPort = this.mSdkSetting.rtmpPorts.get("quic").intValue();
                    break;
                }
                break;
        }
    }

    public void enableScreenPermissionOpt(boolean z) {
        this.enableScreenPermissonOpt = z;
    }

    public void setAppInfo(AppInfo appInfo) {
        this.mAppInfo = appInfo;
    }

    public LiveStreamBuilder setAssetManager(Object obj) {
        this.assetManager = obj;
        return this;
    }

    public LiveStreamBuilder setAudioBitwidth(int i) {
        this.audioBitwidth = i;
        return this;
    }

    public LiveStreamBuilder setAudioQuantizeGapPeriod(int i) {
        this.audioQuantizeGapPeriod = i;
        return this;
    }

    public LiveStreamBuilder setEffectAlgorithmAB(boolean z) {
        this.effectAlgorithmAB = z;
        return this;
    }

    public LiveStreamBuilder setEffectModePath(String str) {
        this.effectModePath = str;
        return this;
    }

    public LiveStreamBuilder setEffectPlatformConfig(String str) {
        this.effectPlatformConfig = str;
        return this;
    }

    public LiveStreamBuilder setEffectResourceFinder(Object obj) {
        this.effectResourceFinder = obj;
        return this;
    }

    public LiveStreamBuilder setEnableAudioEncodeAccelera(boolean z) {
        this.enableAudioEncodeAccelera = z;
        return this;
    }

    public void setEnableForceGlFinish(boolean z) {
        GLThreadManager.enableForceGLFinish(z);
    }

    public void setEnableGlobalGlContextMutex(boolean z) {
        GLThreadManager.enableGlobalGlContextMutex(z);
    }

    public LiveStreamBuilder setExternalCameraHandler(Handler handler) {
        this.mExternalCameraHandler = handler;
        return this;
    }

    public void setGlVersion(int i) {
        GLThreadManager.setGLVersion(i);
    }

    public void setPauseDisableEffectSwitch(boolean z) {
        this.pauseDisableEffectSwitch = z;
    }

    public void setPauseFps(int i) {
        this.pauseFps = i;
    }

    public LiveStreamBuilder setProjectKey(String str) {
        this.mProjectKey = str;
        return this;
    }

    public LiveStreamBuilder setScreenCaptureIntent(Intent intent) {
        this.screenCaptureIntent = intent;
        return this;
    }

    public void setScreenVirtualDisplayName(String str) {
        this.mScreenVirtualDisplayName = str;
    }

    public LiveStreamBuilder setUseNewEffectEngine(boolean z) {
        this.useNewEffectEngine = z;
        return this;
    }

    public void setUseShareRecorder(boolean z) {
        this.mUseShareRecorder = z;
    }

    public LiveStreamBuilder setUseTTFaceDetect(boolean z) {
        this.useTTFaceDetect = z;
        return this;
    }

    public LiveStreamBuilder setVideoAnalysisSitiCycle(int i) {
        this.videoAnalysisSitiCycle = i;
        return this;
    }

    public LiveStreamBuilder setVideoAnalysisSitiMaxFrameArea(int i) {
        this.videoAnalysisSitiMaxFrameArea = i;
        return this;
    }

    public LiveStreamBuilder setVideoFpsForEncode(int i) {
        this.fpsForEncode = i;
        return this;
    }

    public LiveStreamBuilder setVideoGop(int i) {
        this.videoGop = i;
        return this;
    }

    public LiveStreamBuilder setVideoHeight(int i) {
        this.videoHeight = i;
        return this;
    }

    public LiveStreamBuilder setVideoLevel(int i) {
        this.videoLevel = i;
        return this;
    }

    public LiveStreamBuilder setVideoWidth(int i) {
        this.videoWidth = i;
        return this;
    }

    public LiveStreamBuilder setVsyncModuleMaxIntevalOnFrameMs(int i) {
        this.vsyncModuleMaxIntevalOnFrameMs = i;
        return this;
    }

    public LiveStreamBuilder setVsyncModuleMaxIntevalOnNowMs(int i) {
        this.vsyncModuleMaxIntevalOnNowMs = i;
        return this;
    }

    public void addSdkParamsListener(ISdkParamsUpdateListener iSdkParamsUpdateListener) {
        if (iSdkParamsUpdateListener != null) {
            this.sdkParamsUpdateListeners.add(iSdkParamsUpdateListener);
        }
    }

    public void enableAecAutoSwitchMode(boolean z) {
        getPushBase().aecAutoSwitch = z;
    }

    public void enableAudioHighQualityMode(boolean z) {
        getAudioCaptureParams().useHighQuality = z;
    }

    public void enableByteAudioFilterOptimize(boolean z) {
        getPushBase().enableByteAudioFilterOptimized = z;
    }

    public void enableCalculateAudioLoudness(boolean z) {
        getPushBase().enableCalculateAudioLoudness = z;
    }

    public void enableGammaCorrectionAtExternVideoCapture(boolean z) {
        getPushBase().gammaCorrectionOnExternVideoCapture = z;
    }

    public int getRoiOn(boolean z) {
        return getRoiOn(1, z);
    }

    public LiveStreamBuilder setAlignTo16(boolean z) {
        getPushBase().forceAlignTo16 = z;
        return this;
    }

    public LiveStreamBuilder setAudioBitrate(int i) {
        getPushBase().audioBitrate = i;
        return this;
    }

    public LiveStreamBuilder setAudioCaptureBitwidth(int i) {
        getAudioCaptureParams().LIZ = i;
        return this;
    }

    public LiveStreamBuilder setAudioCaptureChannel(int i) {
        getAudioCaptureParams().channel = i;
        return this;
    }

    public void setAudioCaptureChannelOnVoIP(int i) {
        getAudioCaptureParams().channelOnVoIP = i;
    }

    public LiveStreamBuilder setAudioCaptureDevice(int i) {
        getAudioCaptureParams().device = i;
        return this;
    }

    public LiveStreamBuilder setAudioCaptureSampleHZ(int i) {
        getAudioCaptureParams().sample = i;
        return this;
    }

    public void setAudioCaptureSampleHZOnVoIP(int i) {
        getAudioCaptureParams().sampleOnVoIP = i;
    }

    public LiveStreamBuilder setAudioChannel(int i) {
        getPushBase().audioChannel = i;
        return this;
    }

    public LiveStreamBuilder setAudioEncoder(int i) {
        getPushBase().LIZLLL = i;
        return this;
    }

    public LiveStreamBuilder setAudioProfile(int i) {
        getPushBase().LJ = i;
        return this;
    }

    public void setAudioRenderSinkStartOpt(boolean z) {
        getPushBase().audioRenderSinkStartOpt = z;
    }

    public LiveStreamBuilder setAudioSampleHZ(int i) {
        getPushBase().audioSample = i;
        return this;
    }

    public LiveStreamBuilder setBgMode(int i) {
        getPushBase().bgMode = i;
        return this;
    }

    public void setBgPushWithAdaptedResolution(boolean z) {
        getPushBase().bgPushWithAdaptedResolution = z;
    }

    public void setByteVC1Preset(int i) {
        getPushBase().byteVC1Preset = i;
    }

    public void setCameraEnableFallback(boolean z) {
        getVideoCaptureParams().enableFallback = z;
    }

    public void setCameraEnableWideAngle(boolean z) {
        getVideoCaptureParams().enableWideAngle = z;
    }

    public void setCameraEnableWideFov(boolean z) {
        getVideoCaptureParams().enableWideFov = z;
    }

    public void setCameraFaceAEStratety(int i) {
        getVideoCaptureParams().cameraFaceAEStrategy = i;
    }

    public LiveStreamBuilder setCameraFrameRateStrategy(int i) {
        getVideoCaptureParams().cameraFrameRateStrategy = i;
        return this;
    }

    public void setCameraLogLevel(int i) {
        getVideoCaptureParams().cameraLogLevel = i;
    }

    public void setCameraOpenCloseSync(boolean z) {
        getVideoCaptureParams().isCameraOpenCloseSync = z;
    }

    public void setCameraOpenRetryCnt(int i) {
        getVideoCaptureParams().cameraOpenRetryCount = i;
    }

    public void setCameraRetryStartPreviewCnt(int i) {
        getVideoCaptureParams().cameraRetryStartPreviewCount = i;
    }

    public void setCameraTexMinFilter(String str) {
        getVideoCaptureParams().textureMinFilter = str;
    }

    public void setCaptureAdaptedHeight(int i) {
        getPushBase().capAdaptedHeight = i;
    }

    public void setCaptureAdaptedWidth(int i) {
        getPushBase().capAdaptedWidth = i;
    }

    public void setEffectLogLevel(int i) {
        getPushBase().effectLogLevel = i;
    }

    public void setEnableAlgorithmSyncer(boolean z) {
        getPushBase().enableAlgorithmSyncer = z;
    }

    public void setEnableAutoVolume(boolean z) {
        getPushBase().enableAutoVolume = z;
    }

    public void setEnableConstantTimePeriodGop(boolean z) {
        getPushBase().enableConstantTimePeriodGop = z;
    }

    public LiveStreamBuilder setEnableExternalCamera(boolean z) {
        getVideoCaptureParams().enableExternalCamera = z;
        return this;
    }

    public LiveStreamBuilder setEnableExternalEffect(boolean z) {
        getPushBase().enableExternalEffect = z;
        return this;
    }

    public void setEnableFindContour(boolean z) {
        getPushBase().enableFindContour = z;
    }

    public void setEnableKaraokeRegulator(boolean z) {
        getSdkSetting().enableKaraokeRegulator = z;
    }

    public LiveStreamBuilder setEnableMatrixOpt(boolean z) {
        getPushBase().enableMatrixOpt = z;
        return this;
    }

    public void setEnableMaxTimePeriodGopSec(double d) {
        getPushBase().enableMaxTimePeriodGopSec = d;
    }

    public void setEnableNewNetWorkQuality(boolean z) {
        getPushBase().enableNewNetWorkQuality = z;
    }

    public void setEnableOpenCamera1Opt(boolean z) {
        getVideoCaptureParams().enableOpenCamera1Opt = z;
    }

    public void setEnablePitchShift(boolean z) {
        getPushBase().enablePitchShift = z;
    }

    public void setEnableStabilization(boolean z) {
        getVideoCaptureParams().enableCameraStabilization = z;
    }

    public void setEnableThreeBuffer(boolean z) {
        getPushBase().enableThreeBuffer = z;
    }

    public LiveStreamBuilder setEnableVenderAdvanceAudio(boolean z) {
        getPushBase().enableVendorAdvanceAudio = z;
        return this;
    }

    public LiveStreamBuilder setEnableVideoBFrame(boolean z) {
        getPushBase().enableBFrame = z;
        return this;
    }

    public LiveStreamBuilder setEnableVideoEncodeAccelera(boolean z) {
        getPushBase().useHardwareEncode = z;
        return this;
    }

    public void setFilterBufferPoolSize(int i) {
        getPushBase().filterBufferPoolSize = i;
    }

    public LiveStreamBuilder setForceUseRealGlVersion(boolean z) {
        getPushBase().forceUseRealGlVersion = z;
        return this;
    }

    public void setFrameRateMode(int i) {
        getPushBase().frameRateMode = i;
    }

    public void setHWEncodeOesDirectly(boolean z) {
        getPushBase().hwEncodeOes = z;
    }

    public void setInteractRenderSinkSkipJni(boolean z) {
        getPushBase().interactRenderSinkSkipJni = z;
    }

    public void setIsForceCloseCamera(boolean z) {
        getVideoCaptureParams().isForceCloseCamera = z;
    }

    public void setNeedOesTo2D(boolean z) {
        getVideoCaptureParams().needOesTo2D = z;
    }

    public void setNoiseSuppress(double d) {
        getPushBase().noiseSuppress = d;
    }

    public void setPreviewRenderSinkSkipJni(boolean z) {
        getPushBase().previewRenderSinkSkipJni = z;
    }

    public LiveStreamBuilder setPushStallStatistics(boolean z) {
        getPushBase().enablePushStallStatistics = z;
        return this;
    }

    public void setRedundantCallbackOpt(boolean z) {
        getPushBase().redundantCallbackOpt = z;
    }

    public void setResolutionAdaptedQuirks(int i) {
        getPushBase().capAdaptedQuirks = i;
    }

    public LiveStreamBuilder setRoiAssetDir(String str) {
        setRoiAssetDir(str, 1, false);
        return this;
    }

    public LiveStreamBuilder setRtmpReconnectCounts(int i) {
        getPushBase().retryConnectCount = i;
        return this;
    }

    public LiveStreamBuilder setRtmpReconnectIntervalSeconds(int i) {
        getPushBase().reconnectInterval = i;
        return this;
    }

    public LiveStreamBuilder setSeiProcessor(boolean z) {
        getPushBase().enableSeiProcessor = z;
        return this;
    }

    public LiveStreamBuilder setSeiProcessorInterval(int i) {
        getPushBase().seiProcessorInterval = i;
        return this;
    }

    public LiveStreamBuilder setSeiProcessorSendRoi(boolean z) {
        getPushBase().seiProcessorSendRoi = z;
        return this;
    }

    public void setSoftwareEncoderBitRateRatioMaxtoDefault(double d) {
        getPushBase().softwareEncoderBitRateRatioMaxtoDefault = d;
    }

    public void setSoftwareEncoderBitRateRatioMintoDefault(double d) {
        getPushBase().softwareEncoderBitRateRatioMintoDefault = d;
    }

    public void setSoftwareEncoderMinMaxBitrateAdjust(int i) {
        getPushBase().softwareEncoderMinMaxBitrateAdjust = i;
    }

    public void setStreamPublishSuccessInterval(int i) {
        getPushBase().streamPublishSuccessInterval = i;
    }

    public void setSupportCameraSwitchInternal(boolean z) {
        getPushBase().cameraSwitchInternal = z;
    }

    public LiveStreamBuilder setUploadLogInterval(long j) {
        getPushBase().uploadLogInterval = (int) j;
        return this;
    }

    public void setUseHint(boolean z) {
        getVideoCaptureParams().isUseHint = z;
    }

    public void setUsingVECamera2API(boolean z) {
        getVideoCaptureParams().useCamera2Api = z;
    }

    public void setVideoAdapterCropMode(int i) {
        getPushBase().videoAdapterCropMode = i;
    }

    public LiveStreamBuilder setVideoBitrate(int i) {
        getPushBase().defaultBitrate = i;
        return this;
    }

    public void setVideoBitrateMode(int i) {
        getPushBase().LIZIZ = i;
    }

    public LiveStreamBuilder setVideoCaptureDevice(int i) {
        getVideoCaptureParams().device = i;
        return this;
    }

    public LiveStreamBuilder setVideoCaptureFps(int i) {
        getVideoCaptureParams().fps = i;
        return this;
    }

    public LiveStreamBuilder setVideoCaptureHeight(int i) {
        getVideoCaptureParams().height = i;
        return this;
    }

    public LiveStreamBuilder setVideoCaptureMinFps(int i) {
        getVideoCaptureParams().minFps = i;
        return this;
    }

    public LiveStreamBuilder setVideoCaptureWidth(int i) {
        getVideoCaptureParams().width = i;
        return this;
    }

    public LiveStreamBuilder setVideoEncoder(int i) {
        getPushBase().LIZ = i;
        return this;
    }

    public LiveStreamBuilder setVideoFps(int i) {
        getPushBase().fps = i;
        return this;
    }

    public LiveStreamBuilder setVideoGopSec(float f) {
        getPushBase().gopSec = f;
        return this;
    }

    public LiveStreamBuilder setVideoMaxBitrate(int i) {
        getPushBase().maxBitrate = i;
        return this;
    }

    public LiveStreamBuilder setVideoMinBitrate(int i) {
        getPushBase().minBitrate = i;
        return this;
    }

    public LiveStreamBuilder setVideoProfile(int i) {
        getPushBase().LIZJ = i;
        return this;
    }

    public LiveStreamBuilder setAllowMicCaptureOnBackground(boolean z) {
        AVLog.onLiveCoreAPI("setAllowMicCaptureOnBackground", String.valueOf(z));
        this.mAllowMicCaptureOnBackground = z;
        return this;
    }

    public LiveStreamBuilder setAllowVideoCaptureOnBackground(boolean z) {
        AVLog.onLiveCoreAPI("setAllowVideoCaptureOnBackground", String.valueOf(z));
        this.mAllowVideoCaptureOnBackground = z;
        return this;
    }

    public LiveStreamBuilder setContext(Context context) {
        Context applicationContext;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        this.mContext = applicationContext;
        TransportContextUtils.initContext(applicationContext);
        return this;
    }

    public void setMixerUsingNewLiveCore(boolean z) {
        getSdkSetting().switchParams.LJJIIJ(z);
    }

    public LiveStreamBuilder setBitrateAdaptStrategy(int i) {
        if (i == 0 || i == 1 || i == 2 || i == 3) {
            getPushBase().bitrateStrategy = i;
        }
        return this;
    }

    public void setEnablePSNR(boolean z) {
        if (getSdkSetting().psnrStatisics == null) {
            getSdkSetting().psnrStatisics = new C625370OYa();
        }
        getSdkSetting().psnrStatisics.LJIIIZ(z);
    }

    public LiveStreamBuilder setLiveAuthString(String str) {
        String strRelease;
        if (str != null && str.length() > 32) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str.substring(0, 32));
            sb.append("...");
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = str;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("set metadata_encoder: ");
        sb2.append(strRelease);
        AVLog.logToIODevice(4, "LiveStreamBuilder", StringBuilderCache.release(sb2), new Throwable());
        this.encryptedLiveAuth = str;
        return this;
    }

    public LiveStreamBuilder setQuicParams(JSONObject jSONObject) {
        try {
            C0OZF c0ozf = this.mSdkSetting;
            c0ozf.quicParams = (C0OYR) C631470Oj0.LIZ(jSONObject, C0OYR.class, c0ozf.quicParams);
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamBuilder", "setQuicParams", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            AVLog.ioe("TinyJson", "parse quic json failed");
            return this;
        }
    }

    public LiveStreamBuilder setRoiOn(int i) {
        setRoiOn(i, getPushBase().LIZ, getPushBase().useHardwareEncode);
        return this;
    }

    public boolean checkParamsForUpdate(TEBundle tEBundle) {
        C0OZP pushBase = getPushBase();
        Boolean bool = Boolean.FALSE;
        Boolean[] boolArr = {bool};
        Boolean[] boolArr2 = {bool};
        this.videoWidth = checkParamsForUpdateInner(tEBundle, "width", this.videoWidth, boolArr);
        this.videoHeight = checkParamsForUpdateInner(tEBundle, "height", this.videoHeight, boolArr);
        if (pushBase.videoAdapterCropMode != 1) {
            getVideoCaptureParams().width = checkParamsForUpdateInner(tEBundle, "videoCaptureWidth", getVideoCaptureParams().width, boolArr);
            getVideoCaptureParams().height = checkParamsForUpdateInner(tEBundle, "videoCaptureHeight", getVideoCaptureParams().height, boolArr);
        }
        if (tEBundle.contains("capWidthRate") && tEBundle.contains("capHeightRate")) {
            int i = (int) (tEBundle.getDouble("capWidthRate") * this.videoWidth);
            int i2 = (int) (tEBundle.getDouble("capHeightRate") * this.videoHeight);
            if (i > 0 && i2 > 0) {
                pushBase.capAdaptedWidth = align(i, 2);
                pushBase.capAdaptedHeight = align(i2, 2);
            }
        } else {
            pushBase.capAdaptedWidth = checkParamsForUpdateInner(tEBundle, "cap_adapted_width", pushBase.capAdaptedWidth, boolArr2);
            pushBase.capAdaptedHeight = checkParamsForUpdateInner(tEBundle, "cap_adapted_height", pushBase.capAdaptedHeight, boolArr2);
        }
        pushBase.capAdaptedQuirks = checkParamsForUpdateInner(tEBundle, "cap_adapted_quirks", pushBase.capAdaptedQuirks, boolArr2);
        pushBase.fps = checkParamsForUpdateInner(tEBundle, "fps", pushBase.fps, boolArr);
        pushBase.defaultBitrate = checkParamsForUpdateInner(tEBundle, "defaultBitrate", pushBase.defaultBitrate, boolArr);
        pushBase.minBitrate = checkParamsForUpdateInner(tEBundle, "minBitrate", pushBase.minBitrate, boolArr);
        pushBase.maxBitrate = checkParamsForUpdateInner(tEBundle, "maxBitrate", pushBase.maxBitrate, boolArr);
        checkParamsForUpdateSiti(pushBase, tEBundle, boolArr);
        checkParamsForUpdateVideoEncoderStrategy(pushBase, tEBundle, boolArr);
        checkParamsForUpdateQpRange(pushBase, tEBundle, boolArr);
        checkParamsForUpdateRoi(pushBase, tEBundle, boolArr);
        if (isNetFpsAdaptiveEnable()) {
            C0OYQ rtmpCacheCfgParams = getRtmpCacheCfgParams();
            rtmpCacheCfgParams.LIZ = checkParamsForUpdateInner(tEBundle, "initFps", rtmpCacheCfgParams.LIZ, boolArr);
            rtmpCacheCfgParams.LJJIJLIJ(checkParamsForUpdateInner(tEBundle, "minFps", rtmpCacheCfgParams.LJJII(), boolArr));
            rtmpCacheCfgParams.LJJIJL(checkParamsForUpdateInner(tEBundle, "maxFps", rtmpCacheCfgParams.LJJI(), boolArr));
        }
        if (tEBundle.contains("rtsConfig")) {
            pushBase.rtsConfig = checkParamsForUpdateInner(tEBundle, "rtsConfig", pushBase.rtsConfig, boolArr2);
        }
        dispatchSdkParamsChange();
        return boolArr[0].booleanValue();
    }

    public LiveStreamBuilder setupSdkParams(String str) {
        int i;
        if (str != null && !str.isEmpty()) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("before fetchStrategyCenterConfig sdkparams:");
                sb.append(str);
                AVLog.ioi("LiveStreamBuilder", StringBuilderCache.release(sb));
                JSONObject jSONObjectFetchStrategyCenterConfig = fetchStrategyCenterConfig();
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObjectFetchStrategyCenterConfig != null) {
                    JsonUtils.mergeJson(jSONObject, jSONObjectFetchStrategyCenterConfig);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("after fetchStrategyCenterConfig sdkparams:");
                    sb2.append(jSONObject);
                    AVLog.ioi("LiveStreamBuilder", StringBuilderCache.release(sb2));
                }
                C631470Oj0.LIZ(jSONObject, C0OZF.class, this.mSdkSetting);
                this.mSdkParams = jSONObject;
                this.mSdkParamsStr = str;
                parseUrlPrefixAndPort();
                C0OZP c0ozp = this.mSdkSetting.mPushBase;
                MediaCodecUtils.setDefinedOMX(c0ozp.MediaCodecOMX);
                if (NumberInit.isDefined(Integer.valueOf(c0ozp.width)) && NumberInit.isDefined(Integer.valueOf(c0ozp.height))) {
                    if (c0ozp.videoAdapterCropMode == 1) {
                        this.videoWidth = getPushBase().width;
                        this.videoHeight = getPushBase().height;
                    }
                    if (this.videoWidth > this.videoHeight) {
                        this.videoWidth = Math.max(c0ozp.width, c0ozp.height);
                        this.videoHeight = Math.min(c0ozp.width, c0ozp.height);
                    } else {
                        this.videoWidth = Math.min(c0ozp.width, c0ozp.height);
                        this.videoHeight = Math.max(c0ozp.width, c0ozp.height);
                    }
                }
                int i2 = c0ozp.yuvConverterColorRange;
                if (i2 == 0 || i2 == 1) {
                    YuvConverter.setConvertColorRange(i2);
                }
                if (!TextUtils.isEmpty(c0ozp.vCodec)) {
                    if (TextUtils.equals(c0ozp.vCodec, "bytevc1")) {
                        i = 2;
                    } else {
                        i = 1;
                    }
                    c0ozp.LIZ = i;
                }
                if (TextUtils.equals(c0ozp.hwBitrateMode, "CQ")) {
                    c0ozp.LIZIZ = 0;
                } else if (TextUtils.equals(c0ozp.hwBitrateMode, "VBR")) {
                    c0ozp.LIZIZ = 1;
                } else if (TextUtils.equals(c0ozp.hwBitrateMode, "CBR")) {
                    c0ozp.LIZIZ = 2;
                }
                if (TextUtils.equals(c0ozp.videoProfileStr, "baseline")) {
                    c0ozp.LIZJ = 1;
                } else if (TextUtils.equals(c0ozp.videoProfileStr, "high")) {
                    c0ozp.LIZJ = 3;
                } else if (TextUtils.equals(c0ozp.videoProfileStr, "main")) {
                    c0ozp.LIZJ = 2;
                }
                if (StringUtils.equalsIgnoreCase(c0ozp.aCodec, "MediaCodec")) {
                    c0ozp.LIZLLL = 2;
                } else if (StringUtils.equalsIgnoreCase(c0ozp.aCodec, "ffmpeg")) {
                    c0ozp.LIZLLL = 3;
                } else if (StringUtils.equalsIgnoreCase(c0ozp.aCodec, "fdk-aac")) {
                    c0ozp.LIZLLL = 1;
                } else if (StringUtils.equalsIgnoreCase(c0ozp.aCodec, "fdk-aac-plugin")) {
                    c0ozp.LIZLLL = 4;
                }
                if (!TextUtils.isEmpty(c0ozp.audioProfileStr)) {
                    if (StringUtils.equalsIgnoreCase(c0ozp.audioProfileStr, "AAC-HEv2")) {
                        c0ozp.LJ = 3;
                    } else if (StringUtils.equalsIgnoreCase(c0ozp.audioProfileStr, "AAC-HE")) {
                        c0ozp.LJ = 2;
                    } else {
                        c0ozp.LJ = 1;
                    }
                }
                int i3 = c0ozp.uploadLogInterval;
                if (i3 > 0 && i3 < 180) {
                    c0ozp.uploadLogInterval = i3 * 1000;
                }
                MediaEngineFactory.nativeCheckSeiKey(this.mSdkSetting.switchParams.LIZ());
                GLThreadManager.enableForceGLFinish(c0ozp.forceGlFinish);
                GLThreadManager.enableForceGLFence(c0ozp.enableGlFenceAfterEffect, c0ozp.fenceUsingClientWait);
                GLThreadManager.setForceUseRealGLVersion(c0ozp.forceUseRealGlVersion);
                GlobalControler.setYuvConverterBufferPoolCnt(c0ozp.yuvConverterUseBufferCnt);
                GlobalControler.setYuvConverterCpuPerfOpt(c0ozp.yuvConverterCpuPerfOpt);
                GlobalControler.setYuvBufferAlignment(c0ozp.yuvBufferAlignment);
                SafeHandlerThreadPoolExecutor.setThreadPoolMode(c0ozp.TPEnableThreadPoolMode, c0ozp.TPUsingNativeThread, c0ozp.TPThreadAliveTimeMs, c0ozp.TPCrashLooperWhiteList, c0ozp.TPCheckLeakWhenRef0);
                C0OYQ c0oyq = this.mSdkSetting.rtmpCacheConfig;
                if (c0oyq.LIZ == Integer.MAX_VALUE) {
                    c0oyq.LIZ = getVideoFps();
                    return this;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamBuilder", "set3sdp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                AVLog.logKibana(6, "TinyJson", "parse sdkParams json failed", e);
            }
        }
        return this;
    }

    private int align(int i, int i2) {
        return (((i + i2) - 1) / i2) * i2;
    }

    public LiveStreamBuilder setRoiOn(int i, boolean z) {
        if (z) {
            setRoiOn(i, 1, true);
            setRoiOn(i, 2, true);
            return this;
        }
        setRoiOn(i, 1, false);
        setRoiOn(i, 2, false);
        return this;
    }

    public int getRoiOn(int i, boolean z) {
        synchronized (getPushBase().roi) {
            C0OZT c0oztLIZ = getPushBase().roi.LIZ(i, z);
            if (c0oztLIZ != null) {
                return c0oztLIZ.roiOn;
            }
            return 0;
        }
    }

    private TEBundle getRoiSettings(int i, boolean z) {
        TEBundle tEBundle = new TEBundle();
        tEBundle.setInt("roi_on", 0);
        synchronized (getPushBase().roi) {
            C0OZT c0oztLIZ = getPushBase().roi.LIZ(i, z);
            if (c0oztLIZ != null) {
                tEBundle.setInt("roi_on", c0oztLIZ.roiOn);
                tEBundle.setInt("roi_qp", c0oztLIZ.roiQp);
                String str = c0oztLIZ.roiAssetDir;
                if (str != null) {
                    tEBundle.setString("roi_asset_dir", str);
                }
                if (NumberInit.isDefined(Double.valueOf(c0oztLIZ.roiBitrateRatio))) {
                    tEBundle.setDouble("roi_bitrate_ratio", c0oztLIZ.roiBitrateRatio);
                }
                tEBundle.setBool("roi_stretch", getPushBase().roi.roiStretch);
            }
        }
        return tEBundle;
    }

    private void checkParamsForUpdateQpRange(C0OZP c0ozp, TEBundle tEBundle, Boolean[] boolArr) {
        c0ozp.enableHardwareQPSetting = checkParamsForUpdateInner(tEBundle, "enableHardwareQPSetting", c0ozp.enableHardwareQPSetting, boolArr);
    }

    private void checkParamsForUpdateSiti(C0OZP c0ozp, TEBundle tEBundle, Boolean[] boolArr) {
        c0ozp.enableSiti = checkParamsForUpdateInner(tEBundle, "enable_siti", c0ozp.enableSiti, boolArr);
        if (tEBundle.contains("enc_strategy_config")) {
            try {
                JSONObject jSONObject = new JSONObject(tEBundle.getString("enc_strategy_config"));
                if (!jSONObject.isNull("strategy_adjust_mode")) {
                    c0ozp.encStrategyConfig.LJIIIIZZ(JSONObjectProtectorUtils.getInt(jSONObject, "strategy_adjust_mode"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamBuilder", "checkParamsForUpdateSiti", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    private LiveStreamBuilder setRoiAssetDir(String str, int i, boolean z) {
        synchronized (getPushBase().roi) {
            C0OZT c0oztLIZ = getPushBase().roi.LIZ(i, z);
            if (c0oztLIZ == null) {
                c0oztLIZ = new C0OZT();
            }
            c0oztLIZ.roiAssetDir = str;
            getPushBase().roi.LIZIZ(i, z, c0oztLIZ);
        }
        return this;
    }

    private void checkParamsForUpdateRoi(C0OZP c0ozp, TEBundle tEBundle, Boolean[] boolArr) {
        if (tEBundle.contains("roi")) {
            try {
                JSONObject jSONObject = new JSONObject(tEBundle.getString("roi"));
                C0OZT c0oztLIZ = c0ozp.roi.LIZ(c0ozp.LIZ, c0ozp.useHardwareEncode);
                String str = "";
                int i = c0ozp.LIZ;
                if (i == 1) {
                    if (c0ozp.useHardwareEncode) {
                        str = "hardH264";
                    } else {
                        str = "bytevc0";
                    }
                } else if (i == 2) {
                    if (c0ozp.useHardwareEncode) {
                        str = "hardBytevc1";
                    } else {
                        str = "bytevc1";
                    }
                }
                JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, str);
                if (!jSONObject2.isNull("roi_bitrate_ratio")) {
                    double d = JSONObjectProtectorUtils.getDouble(jSONObject2, "roi_bitrate_ratio");
                    if (!MathUtils.equals(c0oztLIZ.roiBitrateRatio, d)) {
                        c0oztLIZ.roiBitrateRatio = d;
                        boolArr[0] = Boolean.TRUE;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamBuilder", "checkParamsForUpdateRoi", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    private void checkParamsForUpdateVideoEncoderStrategy(C0OZP c0ozp, TEBundle tEBundle, Boolean[] boolArr) {
        try {
            if (tEBundle.contains("videoEncoderStrategy")) {
                JSONObject jSONObjectOptJSONObject = new JSONObject(tEBundle.getString("videoEncoderStrategy")).optJSONObject(C0OZP.LIZIZ(c0ozp.LIZ, c0ozp.useHardwareEncode));
                JSONObject jSONObjectLIZ = c0ozp.LIZ();
                if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.length() > 0) {
                    if (jSONObjectLIZ != null && jSONObjectLIZ.length() > 0) {
                        JSONObject jSONObject = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
                        JsonUtils.mergeJson(jSONObject, jSONObjectOptJSONObject);
                        if (JsonUtils.compareJson(jSONObjectLIZ, jSONObject) != 0) {
                            c0ozp.LIZJ(jSONObject);
                            boolArr[0] = Boolean.TRUE;
                            return;
                        }
                        return;
                    }
                    c0ozp.LIZJ(jSONObjectOptJSONObject);
                    boolArr[0] = Boolean.TRUE;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStreamBuilder", "checkParamsForUpdateVideoEncoderStrategy", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private LiveStreamBuilder setRoiOn(int i, int i2, boolean z) {
        synchronized (getPushBase().roi) {
            C0OZT c0oztLIZ = getPushBase().roi.LIZ(i2, z);
            if (c0oztLIZ == null) {
                c0oztLIZ = new C0OZT();
            }
            c0oztLIZ.roiOn = i;
            getPushBase().roi.LIZIZ(i2, z, c0oztLIZ);
        }
        return this;
    }

    private String checkParamsForUpdateInner(TEBundle tEBundle, String str, String str2, Boolean[] boolArr) {
        if (tEBundle.contains(str)) {
            String string = tEBundle.getString(str);
            if (!str2.equals(string)) {
                boolArr[0] = Boolean.TRUE;
                return string;
            }
        }
        return str2;
    }

    private int checkParamsForUpdateInner(TEBundle tEBundle, String str, int i, Boolean[] boolArr) {
        int i2;
        if (tEBundle.contains(str) && i != (i2 = tEBundle.getInt(str))) {
            boolArr[0] = Boolean.TRUE;
            return i2;
        }
        return i;
    }

    private boolean checkParamsForUpdateInner(TEBundle tEBundle, String str, boolean z, Boolean[] boolArr) {
        boolean bool;
        if (tEBundle.contains(str) && z != (bool = tEBundle.getBool(str))) {
            boolArr[0] = Boolean.TRUE;
            return bool;
        }
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.avframework.livestreamv2.ILiveStream create(android.os.Handler r13, android.os.Handler r14, com.ss.avframework.engine.AudioDeviceModule r15, com.ss.avframework.effect.IVideoEffectProcessor r16) throws org.json.JSONException {
        /*
            r12 = this;
            java.lang.String r5 = "1"
            java.lang.String r4 = "c"
            java.lang.String r3 = "c.s.av.liv2.LiveStreamBuilder"
            r10 = r16
            r9 = r15
            r8 = r14
            r7 = r13
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch: java.lang.Exception -> L34
            r2.<init>()     // Catch: java.lang.Exception -> L34
            java.lang.String r0 = "workThreadHandler"
            r2.put(r0, r7)     // Catch: java.lang.Exception -> L32
            java.lang.String r0 = "videoCaptureHandler"
            r2.put(r0, r8)     // Catch: java.lang.Exception -> L30
            java.lang.String r0 = "adm"
            r2.put(r0, r9)     // Catch: java.lang.Exception -> L36
            java.lang.String r0 = "videoEffectProcessor"
            r2.put(r0, r10)     // Catch: java.lang.Exception -> L2e
            java.lang.String r1 = "create"
            java.lang.String r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)     // Catch: java.lang.Exception -> L2e
            com.ss.avframework.utils.AVLog.onLiveCoreAPI(r1, r0)     // Catch: java.lang.Exception -> L2e
            goto L3f
        L2e:
            r1 = move-exception
            goto L37
        L30:
            r1 = move-exception
            goto L37
        L32:
            r1 = move-exception
            goto L37
        L34:
            r1 = move-exception
            goto L37
        L36:
            r1 = move-exception
        L37:
            java.lang.String r0 = "java/lang/Exception"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L3f:
            r6 = r12
            X.0OZP r0 = r6.getPushBase()
            boolean r0 = r0.useMediaEngineNewLiveCore
            if (r0 == 0) goto L71
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            java.lang.String r1 = "live_vv_push_session_id"
            java.lang.String r0 = r6.getStreamId()     // Catch: org.json.JSONException -> L5e
            r2.put(r1, r0)     // Catch: org.json.JSONException -> L5e
            java.lang.String r1 = "live_sdk_version"
            java.lang.String r0 = "19.3.0.6"
            r2.put(r1, r0)     // Catch: org.json.JSONException -> L5e
            goto L67
        L5e:
            r1 = move-exception
            java.lang.String r0 = "org/json/JSONException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L67:
            com.ss.avframework.livestreamv2.LiveStreamNew r5 = new com.ss.avframework.livestreamv2.LiveStreamNew
            java.lang.String r11 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(r2)
            r5.<init>(r6, r7, r8, r9, r10, r11)
            return r5
        L71:
            com.ss.avframework.livestreamv2.LiveStream r5 = new com.ss.avframework.livestreamv2.LiveStream
            r5.<init>(r6, r7, r8, r9, r10)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.LiveStreamBuilder.create(android.os.Handler, android.os.Handler, com.ss.avframework.engine.AudioDeviceModule, com.ss.avframework.effect.IVideoEffectProcessor):com.ss.avframework.livestreamv2.ILiveStream");
    }
}
