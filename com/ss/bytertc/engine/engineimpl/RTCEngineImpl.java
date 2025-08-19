package com.ss.bytertc.engine.engineimpl;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.HandlerThread;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.base.ThreadUtils;
import com.bytedance.realx.video.EglBase;
import com.bytedance.realx.video.EglBase14;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.bytertc.base.utils.RtcContextUtils;
import com.ss.bytertc.engine.AudioEffectPlayer;
import com.ss.bytertc.engine.GameRoomConfig;
import com.ss.bytertc.engine.GameRoomImpl;
import com.ss.bytertc.engine.IAudioFrameObserver;
import com.ss.bytertc.engine.IAudioFrameProcessor;
import com.ss.bytertc.engine.IGameRoom;
import com.ss.bytertc.engine.IMetadataObserver;
import com.ss.bytertc.engine.IRTCAudioDeviceManager;
import com.ss.bytertc.engine.IRTCAudioDeviceManagerEx;
import com.ss.bytertc.engine.IRemoteEncodedAudioFrameObserver;
import com.ss.bytertc.engine.IWTNStream;
import com.ss.bytertc.engine.InternalCloudProxyInfo;
import com.ss.bytertc.engine.InternalLocalProxyConfiguration;
import com.ss.bytertc.engine.InternalMediaTypeEnhancementConfig;
import com.ss.bytertc.engine.InternalVideoCaptureConfig;
import com.ss.bytertc.engine.InternalVideoEncoderConfig;
import com.ss.bytertc.engine.InternalVideoSourceConfig;
import com.ss.bytertc.engine.NativeRTCVideoFunctions;
import com.ss.bytertc.engine.NativeRTCVideoFunctionsEx;
import com.ss.bytertc.engine.NetworkTimeInfo;
import com.ss.bytertc.engine.RTCAudioDeviceManager;
import com.ss.bytertc.engine.RTCEngine;
import com.ss.bytertc.engine.RTCEngineEx;
import com.ss.bytertc.engine.RTCRoom;
import com.ss.bytertc.engine.RTCRoomEx;
import com.ss.bytertc.engine.RTCRoomImpl;
import com.ss.bytertc.engine.RTSRoom;
import com.ss.bytertc.engine.RTSRoomImpl;
import com.ss.bytertc.engine.RemoteVideoRenderConfig;
import com.ss.bytertc.engine.RtcMediaPlayer;
import com.ss.bytertc.engine.SimilaritySingScoringManager;
import com.ss.bytertc.engine.SingScoringManager;
import com.ss.bytertc.engine.VideoCanvas;
import com.ss.bytertc.engine.VideoDeviceManager;
import com.ss.bytertc.engine.VideoEncoderConfig;
import com.ss.bytertc.engine.WTNStream;
import com.ss.bytertc.engine.adapter.VideoSinkAdapter;
import com.ss.bytertc.engine.adapter.VideoSinkTask;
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
import com.ss.bytertc.engine.data.EngineConfig;
import com.ss.bytertc.engine.data.MirrorType;
import com.ss.bytertc.engine.data.RTCLogConfig;
import com.ss.bytertc.engine.data.RecordingConfig;
import com.ss.bytertc.engine.data.RemoteMirrorType;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.ReturnStatus;
import com.ss.bytertc.engine.data.SEICountPerFrame;
import com.ss.bytertc.engine.data.ScreenMediaType;
import com.ss.bytertc.engine.data.StreamIndex;
import com.ss.bytertc.engine.data.StreamPriority;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoBufferType;
import com.ss.bytertc.engine.data.VideoCodecType;
import com.ss.bytertc.engine.data.VideoDenoiseMode;
import com.ss.bytertc.engine.data.VideoFrameData;
import com.ss.bytertc.engine.data.VideoOrientation;
import com.ss.bytertc.engine.data.VideoPixelFormat;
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
import com.ss.bytertc.engine.handler.RTCAudioDeviceEventHandler;
import com.ss.bytertc.engine.handler.RTCEncryptHandler;
import com.ss.bytertc.engine.handler.RTCExternalVideoEncoderEventHandler;
import com.ss.bytertc.engine.handler.RTCLocalEncodedVideoFrameObserver;
import com.ss.bytertc.engine.handler.RTCRemoteEncodedVideoFrameObserver;
import com.ss.bytertc.engine.handler.RTCVideoEventHandler;
import com.ss.bytertc.engine.handler.RTCVideoProcessor;
import com.ss.bytertc.engine.live.ChorusCacheSyncConfig;
import com.ss.bytertc.engine.live.ChorusCacheSyncObserver;
import com.ss.bytertc.engine.live.ClientMixedStreamConfig;
import com.ss.bytertc.engine.live.IChorusCacheSyncObserver;
import com.ss.bytertc.engine.live.IClientMixedStreamObserver;
import com.ss.bytertc.engine.live.MixedStreamConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetConfig;
import com.ss.bytertc.engine.live.MixedStreamPushTargetType;
import com.ss.bytertc.engine.live.PushMixedStreamToCDNObserver;
import com.ss.bytertc.engine.live.PushSingleStreamParam;
import com.ss.bytertc.engine.loader.RTCNativeLibraryListenerImpl;
import com.ss.bytertc.engine.loader.RTCNativeLibraryLoader;
import com.ss.bytertc.engine.loader.RTCNativeLibraryLoaderInfo;
import com.ss.bytertc.engine.loader.RTCNativeLibraryLoaderListener;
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
import com.ss.bytertc.engine.utils.AppMonitor;
import com.ss.bytertc.engine.utils.AudioFrame;
import com.ss.bytertc.engine.utils.EncodedAudioFrameData;
import com.ss.bytertc.engine.utils.LogRecover;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.engine.video.AmazingEffect;
import com.ss.bytertc.engine.video.ByteWatermark;
import com.ss.bytertc.engine.video.IAmazingEffect;
import com.ss.bytertc.engine.video.ISnapshotResultCallback;
import com.ss.bytertc.engine.video.IVideoDeviceManager;
import com.ss.bytertc.engine.video.IVideoEffect;
import com.ss.bytertc.engine.video.IVideoProcessor;
import com.ss.bytertc.engine.video.IVideoSink;
import com.ss.bytertc.engine.video.LocalVideoSinkConfig;
import com.ss.bytertc.engine.video.RTCVideoEffect;
import com.ss.bytertc.engine.video.RTCWatermarkConfig;
import com.ss.bytertc.engine.video.RemoteVideoSinkConfig;
import com.ss.bytertc.engine.video.VideoCaptureConfig;
import com.ss.bytertc.engine.video.VideoDecoderConfig;
import com.ss.bytertc.engine.video.VideoPreprocessorConfig;
import com.ss.bytertc.ktv.IKTVManager;
import com.ss.bytertc.ktv.KTVManagerImpl;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.microedition.khronos.egl.EGLContext;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class RTCEngineImpl extends RTCEngineEx {
    public static WeakReference<IRTCAudioDeviceManagerEx.IRTCAudioDeviceEventHandler> mAudioDeviceManagerEventHandler;
    public static boolean mLibraryLoaded;
    public AppMonitor.Callback appStateCallback;
    public boolean isExEngine;
    public RTCVideoEffect mAdvanceVideoEffect;
    public AmazingEffect mAmazingEffect;
    public RTCAudioDeviceManager mAudioDeviceManagerInterval;
    public AudioEffectPlayer mAudioEffectPlayer;
    public ChorusCacheSyncObserver mChorusObserver;
    public Context mContext;
    public EglBase.Context mEglBaseCtx;
    public Handler mEglHandler;
    public HandlerThread mEglThread;
    public boolean mEnableTranscode;
    public RTCVideoEventHandler mEngineEventHandler;
    public IExternalVideoEncoderEventHandler mExternalVideoEncoderHandler;
    public Map<String, GameRoomImpl> mGameRoomMap;
    public boolean mIsFront;
    public boolean mIsUseCustomEglEnv;
    public final ReentrantReadWriteLock.ReadLock mJniReadLock;
    public final ReentrantReadWriteLock.WriteLock mJniWriteLock;
    public KTVManagerImpl mKTVManager;
    public ILocalEncodedVideoFrameObserver mLocalEncodedVideoFrameObserver;
    public LogUtil.ILoggerSink mLoggerSink;
    public IMetadataObserver mMetadataObserver;
    public PushMixedStreamToCDNObserver mMixedStreamToCDNObserver;
    public long mNativeEngine;
    public Runnable mOnDestroyCompletedCallback;
    public final ReentrantReadWriteLock mReadWriteLock;
    public IRemoteEncodedVideoFrameObserver mRemoteEncodedVideoFrameObserver;
    public Map<String, RTCRoomImpl> mRoomMap;
    public List<RTSRoomImpl> mRoomRtsLists;
    public EglBase mRootEglBase;
    public IRTCEngineEventHandler mRtcEngineHandler;
    public IRTCEngineEventHandlerEx mRtcEngineHandlerEx;
    public RTCExternalVideoEncoderEventHandler mRtcExVideoEncoderHandler;
    public RTCLocalEncodedVideoFrameObserver mRtcLocalEncodedVideoFrameObserver;
    public Map<Integer, RtcMediaPlayer> mRtcMediaPlayerMap;
    public RTCRemoteEncodedVideoFrameObserver mRtcRemoteEncodedVideoFrameObserver;
    public RTCVideoProcessor mRtcVideoPreprocessor;
    public SimilaritySingScoringManager mSimilaritySingScoringManager;
    public SingScoringManager mSingScoringManager;
    public State mState;
    public VideoDeviceManager mVideoDevicemanager;
    public VideoSinkTask mVideoSinkTask;
    public WTNStream mWTNStream;
    public static RTCNativeLibraryLoaderListener mRtcNativeLibraryListener = new RTCNativeLibraryListenerImpl();
    public static RTCNativeLibraryLoaderInfo sRtcLoaderInfo = new RTCNativeLibraryLoaderInfo();
    public static RTCAudioDeviceEventHandler mRTCAudioDeviceManagerEventHandler = null;
    public static String mDeviceId = "";

    /* loaded from: classes8.dex */
    public enum State {
        IDLE,
        IN_ROOM,
        DESTORY
    }

    public ILocalEncodedVideoFrameObserver getEncodedVideoFrameObserver() {
        return this.mLocalEncodedVideoFrameObserver;
    }

    public IExternalVideoEncoderEventHandler getExternalVideoEncoderEventHandler() {
        return this.mExternalVideoEncoderHandler;
    }

    public IMetadataObserver getMetadataObserver() {
        return this.mMetadataObserver;
    }

    public IRemoteEncodedVideoFrameObserver getRemoteEncodedVideoFrameObserver() {
        return this.mRemoteEncodedVideoFrameObserver;
    }

    public IRTCEngineEventHandler getRtcEngineHandler() {
        return this.mRtcEngineHandler;
    }

    public IRTCEngineEventHandlerEx getRtcEngineHandlerEx() {
        return this.mRtcEngineHandlerEx;
    }

    public static Context getApplicationContext() {
        return RtcContextUtils.getApplicationContext();
    }

    public static String getSdkVersion() {
        return NativeRTCVideoFunctions.nativeGetSDKVersion();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doDestroy$4() {
        Runnable runnable = this.mOnDestroyCompletedCallback;
        if (runnable != null) {
            runnable.run();
        }
    }

    public EglBase getEGLContext() {
        EglBase eglBase = this.mRootEglBase;
        if (eglBase != null) {
            return eglBase;
        }
        return null;
    }

    public static IRTCAudioDeviceManagerEx.IRTCAudioDeviceEventHandler getAudioDeviceManagerEvent() {
        return mAudioDeviceManagerEventHandler.get();
    }

    public static synchronized boolean initializeNativeLibs() {
        return initializeNativeLibs(null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doDestroy$5() {
        EglBase eglBase = this.mRootEglBase;
        if (eglBase != null) {
            eglBase.release();
            this.mRootEglBase = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$doDestroyOnCreate$3() {
        EglBase eglBase = this.mRootEglBase;
        if (eglBase != null) {
            eglBase.release();
            this.mRootEglBase = null;
        }
    }

    public boolean engineInvalid() {
        if (this.mNativeEngine == 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public IVideoEffect getVideoEffectInterface() {
        LogUtil.d("RtcVideoImpl", "getVideoEffectInterface");
        return this.mAdvanceVideoEffect;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public long getNativeHandle() {
        if (engineInvalid()) {
            LogUtil.e("RtcVideoImpl", "native engine is invalid, getNativeHandle failed.");
            return -1L;
        }
        return this.mNativeEngine;
    }

    private void doDestroyOnCreate() {
        RTCVideoProcessor rTCVideoProcessor = this.mRtcVideoPreprocessor;
        if (rTCVideoProcessor != null) {
            rTCVideoProcessor.dispose();
            this.mRtcVideoPreprocessor = null;
        }
        Handler handler = this.mEglHandler;
        if (handler != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: X.1IS1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$doDestroyOnCreate$3();
                }
            });
        }
        HandlerThread handlerThread = this.mEglThread;
        if (handlerThread != null) {
            handlerThread.quit();
        }
        VideoSinkTask videoSinkTask = this.mVideoSinkTask;
        if (videoSinkTask != null) {
            videoSinkTask.exit();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Boolean lambda$new$2() {
        try {
            initEglContext(null);
            this.mRootEglBase.createDummyPbufferSurface();
            this.mRootEglBase.makeCurrent();
            return Boolean.TRUE;
        } catch (RuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.eng3.rtc", "lam144", "java/lang/RuntimeException", ProfileManager.VERSION);
            LogUtil.e("RtcVideoImpl", "init egl context falied");
            return Boolean.FALSE;
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public AudioRoute getAudioRoute() {
        LogUtil.d("RtcVideoImpl", "getAudioRoute");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, getAudioRoute failed.");
                this.mJniReadLock.unlock();
                return null;
            }
            return AudioRoute.fromId(NativeRTCVideoFunctions.nativeGetAudioRoute(this.mNativeEngine));
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public float getCameraZoomMaxRatio() {
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeGetCameraZoomMaxRatio(this.mNativeEngine);
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, PushScreenAudioFrame failed.");
            this.mJniReadLock.unlock();
            return -1.0f;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public NetworkTimeInfo getNetworkTimeInfo() {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, getNetworkTimeInfo");
                this.mJniReadLock.unlock();
                return null;
            }
            return NativeRTCVideoFunctions.nativeGetNetworkTimeInfo(this.mNativeEngine);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public boolean isCameraExposurePositionSupported() {
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeIsCameraExposurePositionSupported(this.mNativeEngine);
            }
            this.mJniReadLock.unlock();
            return false;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public boolean isCameraFocusPositionSupported() {
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeIsCameraFocusPositionSupported(this.mNativeEngine);
            }
            this.mJniReadLock.unlock();
            return false;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public boolean isCameraTorchSupported() {
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeIsSupportFlashLight(this.mNativeEngine);
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, PushScreenAudioFrame failed.");
            this.mJniReadLock.unlock();
            return false;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public boolean isCameraZoomSupported() {
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeIsCameraZoomSupported(this.mNativeEngine);
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, PushScreenAudioFrame failed.");
            this.mJniReadLock.unlock();
            return false;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int logout() {
        int iNativeLogout;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, sendBinaryMessage failed.");
                iNativeLogout = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeLogout = NativeRTCVideoFunctions.nativeLogout(this.mNativeEngine);
            }
            return iNativeLogout;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startAudioCapture() {
        int iNativeStartAudioCapture;
        LogUtil.d("RtcVideoImpl", "startAudioCapture");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, startAudioCapture failed.");
                iNativeStartAudioCapture = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStartAudioCapture = NativeRTCVideoFunctions.nativeStartAudioCapture(this.mNativeEngine);
            }
            return iNativeStartAudioCapture;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopAudioCapture() {
        int iNativeStopAudioCapture;
        LogUtil.d("RtcVideoImpl", "stopAudioCapture");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, stopAudioCapture failed.");
                iNativeStopAudioCapture = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopAudioCapture = NativeRTCVideoFunctions.nativeStopAudioCapture(this.mNativeEngine);
            }
            return iNativeStopAudioCapture;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopAudioRecording() {
        int iNativeStopAudioRecording;
        LogUtil.d("RtcVideoImpl", "startAudioRecording");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, startFileRecording failed.");
                iNativeStopAudioRecording = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopAudioRecording = NativeRTCVideoFunctions.nativeStopAudioRecording(this.mNativeEngine);
            }
            return iNativeStopAudioRecording;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopChorusCacheSync() {
        int iNativeStopChorusCacheSync;
        LogUtil.d("RtcVideoImpl", "stopChorusCacheSync...");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, stopChorusCacheSync failed.");
                iNativeStopChorusCacheSync = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopChorusCacheSync = NativeRTCVideoFunctions.nativeStopChorusCacheSync(this.mNativeEngine);
            }
            return iNativeStopChorusCacheSync;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopCloudProxy() {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                iValue = NativeRTCVideoFunctions.nativeStopCloudProxy(this.mNativeEngine);
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, stopCloudProxy failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopEchoTest() {
        int iNativeStopEchoTest;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, stopEchoTest failed.");
                iNativeStopEchoTest = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                LogUtil.d("RtcVideoImpl", "stopEchoTest");
                iNativeStopEchoTest = NativeRTCVideoFunctions.nativeStopEchoTest(this.mNativeEngine);
            }
            return iNativeStopEchoTest;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopHardwareEchoDetection() {
        LogUtil.d("RtcVideoImpl", "stopHardwareEchoDetection");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeStopHardwareEchoDetection(this.mNativeEngine);
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, stopHardwareEchoDetection failed.");
            this.mJniReadLock.unlock();
            return -2;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopNetworkDetection() {
        int iNativeStopNetworkProbe;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, sendCustomMessage failed.");
                iNativeStopNetworkProbe = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopNetworkProbe = NativeRTCVideoFunctions.nativeStopNetworkProbe(this.mNativeEngine);
            }
            return iNativeStopNetworkProbe;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopScreenCapture() {
        int iNativeStopScreenCapture;
        LogUtil.d("RtcVideoImpl", "StopScreenCapture");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, StopScreenAudioCapture failed.");
                iNativeStopScreenCapture = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopScreenCapture = NativeRTCVideoFunctions.nativeStopScreenCapture(this.mNativeEngine);
            }
            return iNativeStopScreenCapture;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopVideoDigitalZoomControl() {
        int iNativeStopVideoDigitalZoomControl;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, stopVideoDigitalZoomControl failed.");
                iNativeStopVideoDigitalZoomControl = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopVideoDigitalZoomControl = NativeRTCVideoFunctions.nativeStopVideoDigitalZoomControl(this.mNativeEngine);
            }
            return iNativeStopVideoDigitalZoomControl;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public IAmazingEffect getAmazingEffectInterface() {
        LogUtil.d("RtcVideoImpl", "getAmazingEffectInterface");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, getAmazingEffectInterface");
            } else {
                AmazingEffect amazingEffect = this.mAmazingEffect;
                if (amazingEffect == null) {
                    long jNativeGetAmazingEffectInterface = NativeRTCVideoFunctions.nativeGetAmazingEffectInterface(this.mNativeEngine);
                    if (jNativeGetAmazingEffectInterface == 0) {
                        LogUtil.e("RtcVideoImpl", "getAmazingEffectInterface failed");
                    } else {
                        amazingEffect = new AmazingEffect(jNativeGetAmazingEffectInterface);
                        this.mAmazingEffect = amazingEffect;
                    }
                }
                return amazingEffect;
            }
            return null;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public IRTCAudioDeviceManager getAudioDeviceManager() {
        LogUtil.d("RtcVideoImpl", "getAudioDeviceManager");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, getAudioDeviceManager failed.");
                return null;
            }
            long jNativeGetAudioDeviceManager = NativeRTCVideoFunctions.nativeGetAudioDeviceManager(this.mNativeEngine);
            if (jNativeGetAudioDeviceManager != 0 && jNativeGetAudioDeviceManager != -1) {
                this.mAudioDeviceManagerInterval = new RTCAudioDeviceManager(jNativeGetAudioDeviceManager);
            } else {
                LogUtil.e("RtcVideoImpl", "getAudioDeviceManager failed");
                this.mAudioDeviceManagerInterval = null;
            }
            return this.mAudioDeviceManagerInterval;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public synchronized IAudioEffectPlayer getAudioEffectPlayer() {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, getAudioEffectPlayer");
                return null;
            }
            AudioEffectPlayer audioEffectPlayer = this.mAudioEffectPlayer;
            if (audioEffectPlayer != null) {
                return audioEffectPlayer;
            }
            long jNativeGetAudioEffectPlayer = NativeRTCVideoFunctions.nativeGetAudioEffectPlayer(this.mNativeEngine);
            if (jNativeGetAudioEffectPlayer == 0) {
                LogUtil.e("RtcVideoImpl", "getAudioEffectPlayer failed");
                return null;
            }
            AudioEffectPlayer audioEffectPlayer2 = new AudioEffectPlayer(jNativeGetAudioEffectPlayer, this.mNativeEngine);
            this.mAudioEffectPlayer = audioEffectPlayer2;
            return audioEffectPlayer2;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public IKTVManager getKTVManager() {
        this.mJniReadLock.lock();
        try {
            KTVManagerImpl kTVManagerImpl = null;
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, getKTVManger failed.");
            } else {
                synchronized (RTCEngineImpl.class) {
                    KTVManagerImpl kTVManagerImpl2 = this.mKTVManager;
                    if (kTVManagerImpl2 != null) {
                        return kTVManagerImpl2;
                    }
                    long jNativeGetKTVManager = NativeRTCVideoFunctions.nativeGetKTVManager(this.mNativeEngine);
                    if (jNativeGetKTVManager == 0) {
                        LogUtil.e("RtcVideoImpl", "getKTVManger failed");
                    } else {
                        kTVManagerImpl = new KTVManagerImpl(jNativeGetKTVManager);
                        this.mKTVManager = kTVManagerImpl;
                    }
                }
            }
            return kTVManagerImpl;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public ISimilaritySingScoringManager getSimilaritySingScoringManager() {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, getSingScoringManager");
            } else {
                SimilaritySingScoringManager similaritySingScoringManager = this.mSimilaritySingScoringManager;
                if (similaritySingScoringManager == null) {
                    long jNativeGetSimilaritySingScoringManager = NativeRTCVideoFunctions.nativeGetSimilaritySingScoringManager(this.mNativeEngine);
                    if (jNativeGetSimilaritySingScoringManager == 0) {
                        LogUtil.e("RtcVideoImpl", "getSingScoringManager failed");
                    } else {
                        similaritySingScoringManager = new SimilaritySingScoringManager(jNativeGetSimilaritySingScoringManager);
                        this.mSimilaritySingScoringManager = similaritySingScoringManager;
                    }
                }
                return similaritySingScoringManager;
            }
            return null;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public ISingScoringManager getSingScoringManager() {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, getSingScoringManager");
            } else {
                SingScoringManager singScoringManager = this.mSingScoringManager;
                if (singScoringManager == null) {
                    long jNativeGetSingScoringManager = NativeRTCVideoFunctions.nativeGetSingScoringManager(this.mNativeEngine);
                    if (jNativeGetSingScoringManager == 0) {
                        LogUtil.e("RtcVideoImpl", "getSingScoringManager failed");
                    } else {
                        singScoringManager = new SingScoringManager(this.mNativeEngine, jNativeGetSingScoringManager);
                        this.mSingScoringManager = singScoringManager;
                    }
                }
                return singScoringManager;
            }
            return null;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public IVideoDeviceManager getVideoDeviceManager() {
        LogUtil.d("RtcVideoImpl", "getVideoDeviceManager");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, getVideoDeviceManager");
            } else {
                VideoDeviceManager videoDeviceManager = this.mVideoDevicemanager;
                if (videoDeviceManager == null) {
                    long jNativeGetVideoDeviceManager = NativeRTCVideoFunctions.nativeGetVideoDeviceManager(this.mNativeEngine);
                    if (jNativeGetVideoDeviceManager == 0) {
                        LogUtil.e("RtcVideoImpl", "getVideoDeviceManager failed");
                    } else {
                        videoDeviceManager = new VideoDeviceManager(jNativeGetVideoDeviceManager);
                        this.mVideoDevicemanager = videoDeviceManager;
                    }
                }
                return videoDeviceManager;
            }
            return null;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public IWTNStream getWTNStream() {
        this.mJniReadLock.lock();
        try {
            WTNStream wTNStream = null;
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, getKTVManger failed.");
            } else {
                synchronized (RTCEngineImpl.class) {
                    WTNStream wTNStream2 = this.mWTNStream;
                    if (wTNStream2 != null) {
                        return wTNStream2;
                    }
                    long jNativeGetWTNStream = NativeRTCVideoFunctions.nativeGetWTNStream(this.mNativeEngine);
                    if (jNativeGetWTNStream == 0) {
                        LogUtil.e("RtcVideoImpl", "getWTNStream failed");
                    } else {
                        wTNStream = new WTNStream(jNativeGetWTNStream);
                        this.mWTNStream = wTNStream;
                    }
                }
            }
            return wTNStream;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startVideoCapture() {
        int iNativeStartVideoCapture;
        LogUtil.d("RtcVideoImpl", "startVideoCapture");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, startVideoCapture failed.");
                iNativeStartVideoCapture = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStartVideoCapture = NativeRTCVideoFunctions.nativeStartVideoCapture(this.mNativeEngine);
            }
            return iNativeStartVideoCapture;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopVideoCapture() {
        int iNativeStopVideoCapture;
        LogUtil.d("RtcVideoImpl", "stopVideoCapture");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, stopVideoCapture failed.");
                iNativeStopVideoCapture = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopVideoCapture = NativeRTCVideoFunctions.nativeStopVideoCapture(this.mNativeEngine);
            }
            return iNativeStopVideoCapture;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void destroyRTCVideo(long j) {
        NativeRTCVideoFunctions.nativeDestroyRTCVideo(j);
    }

    public void destroyRTCVideoEx(long j) {
        NativeRTCVideoFunctionsEx.nativeDestroyRTCVideoEx(j);
    }

    public void destroyRTCVideoMulti(long j) {
        NativeRTCVideoFunctions.nativeDestroyRTCVideoMulti(j);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVideoEncoderConfig(VideoEncoderConfig videoEncoderConfig) {
        return setVideoEncoderConfig(videoEncoderConfig, (JSONObject) null);
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setRtcVideoEventHandler(IRTCEngineEventHandler iRTCEngineEventHandler) {
        LogUtil.d("RtcVideoImpl", "setRtcEngineEventHandler");
        this.mRtcEngineHandler = iRTCEngineEventHandler;
        return 0;
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public int setRtcVideoEventHandlerEx(IRTCEngineEventHandlerEx iRTCEngineEventHandlerEx) {
        LogUtil.d("RtcVideoImpl", "setRtcEngineEventHandlerEx");
        this.mRtcEngineHandlerEx = iRTCEngineEventHandlerEx;
        return 0;
    }

    public static int setLogConfig(RTCLogConfig rTCLogConfig) {
        return NativeRTCVideoFunctions.nativeSetLogConfig(rTCLogConfig.logLevel.getValue(), rTCLogConfig.logPath, rTCLogConfig.logFileSize, rTCLogConfig.logFilenamePrefix);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1(int i) {
        String str;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, SetAppState failed.");
                return;
            }
            long j = this.mNativeEngine;
            if (i == 1) {
                str = "active";
            } else {
                str = "background";
            }
            NativeRTCVideoFunctions.nativeSetAppState(j, str);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int clearVideoWatermark(StreamIndex streamIndex) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                iValue = NativeRTCVideoFunctions.nativeClearVideoWatermark(this.mNativeEngine, streamIndex.value());
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, clearVideoWatermark failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int disableAlphaChannelVideoEncode(StreamIndex streamIndex) {
        int iValue;
        LogUtil.d("RtcVideoImpl", "disableAlphaChannelVideoEncode");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                iValue = NativeRTCVideoFunctions.nativeDisableAlphaChannelVideoEncode(this.mNativeEngine, streamIndex.value());
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, disableAlphaChannelVideoEncode failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int disableAudioFrameCallback(AudioFrameCallbackMethod audioFrameCallbackMethod) {
        int iNativeDisableAudioFrameCallback;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, disableAudioFrameCallback failed.");
                iNativeDisableAudioFrameCallback = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeDisableAudioFrameCallback = NativeRTCVideoFunctions.nativeDisableAudioFrameCallback(this.mNativeEngine, audioFrameCallbackMethod.value());
            }
            return iNativeDisableAudioFrameCallback;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int disableAudioProcessor(AudioProcessorMethod audioProcessorMethod) {
        int iNativeDisableAudioProcessor;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, disableAudioProcessor failed.");
                iNativeDisableAudioProcessor = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeDisableAudioProcessor = NativeRTCVideoFunctions.nativeDisableAudioProcessor(this.mNativeEngine, audioProcessorMethod.value());
            }
            return iNativeDisableAudioProcessor;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enableAudioAEDReport(int i) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                iValue = NativeRTCVideoFunctions.nativeEnableAudioAEDReport(this.mNativeEngine, i);
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, enableAudioAEDReport failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public void enableAudioDecoding(boolean z) {
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                NativeRTCVideoFunctions.nativeEnableAudioDecoding(this.mNativeEngine, z);
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, enableAudioDecoding failed.");
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public void enableAudioEncoding(boolean z) {
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                NativeRTCVideoFunctions.nativeEnableAudioEncoding(this.mNativeEngine, z);
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, enableAudioEncoding failed.");
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enableAudioVADReport(int i) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                iValue = NativeRTCVideoFunctions.nativeEnableAudioVADReport(this.mNativeEngine, i);
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, enableAudioVADReport failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enableCameraAutoExposureFaceMode(boolean z) {
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeEnableCameraAutoExposureFaceMode(this.mNativeEngine, z);
            }
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enableEffectBeauty(boolean z) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, enableEffectBeauty failed.");
                this.mJniReadLock.unlock();
                return 1000;
            }
            return NativeRTCVideoFunctions.nativeEnableEffectBeauty(this.mNativeEngine, z);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enableExternalSoundCard(boolean z) {
        int iNativeEnableExternalSoundCard;
        LogUtil.d("RtcVideoImpl", "enableExternalSoundCard");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, enableExternalSoundCard failed.");
                iNativeEnableExternalSoundCard = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeEnableExternalSoundCard = NativeRTCVideoFunctions.nativeEnableExternalSoundCard(this.mNativeEngine, z);
            }
            return iNativeEnableExternalSoundCard;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enableHardWareDecoder(boolean z) {
        int iNativeEnableHardWareDecoder;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, enableHardWareDecoder failed.");
                iNativeEnableHardWareDecoder = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeEnableHardWareDecoder = NativeRTCVideoFunctions.nativeEnableHardWareDecoder(this.mNativeEngine, z);
            }
            return iNativeEnableHardWareDecoder;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enableLocalVoiceReverb(boolean z) {
        int iNativeEnableLocalVoiceReverb;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableLocalVoiceReverb...enable: ");
        sb.append(z);
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, enableLocalVoiceReverb failed.");
                iNativeEnableLocalVoiceReverb = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeEnableLocalVoiceReverb = NativeRTCVideoFunctions.nativeEnableLocalVoiceReverb(this.mNativeEngine, z);
            }
            return iNativeEnableLocalVoiceReverb;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enablePlaybackDucking(boolean z) {
        int iNativeEnablePlaybackDucking;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, EnablePlaybackDucking failed.");
                iNativeEnablePlaybackDucking = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeEnablePlaybackDucking = NativeRTCVideoFunctions.nativeEnablePlaybackDucking(this.mNativeEngine, z);
            }
            return iNativeEnablePlaybackDucking;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enableVocalInstrumentBalance(boolean z) {
        int iNativeEnableVocalInstrumentBalance;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, EnableVocalInstrumentBalance failed.");
                iNativeEnableVocalInstrumentBalance = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeEnableVocalInstrumentBalance = NativeRTCVideoFunctions.nativeEnableVocalInstrumentBalance(this.mNativeEngine, z);
            }
            return iNativeEnableVocalInstrumentBalance;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int getPeerOnlineStatus(String str) {
        int iNativeGetPeerOnlineStatus;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, sendBinaryMessage failed.");
                iNativeGetPeerOnlineStatus = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeGetPeerOnlineStatus = NativeRTCVideoFunctions.nativeGetPeerOnlineStatus(this.mNativeEngine, str);
            }
            return iNativeGetPeerOnlineStatus;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int registerAudioFrameObserver(IAudioFrameObserver iAudioFrameObserver) {
        int iNativeSetAudioFrameObserver;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, registerAudioFrameObserver failed.");
                iNativeSetAudioFrameObserver = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetAudioFrameObserver = NativeRTCVideoFunctions.nativeSetAudioFrameObserver(this.mNativeEngine, iAudioFrameObserver);
            }
            return iNativeSetAudioFrameObserver;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int registerAudioProcessor(IAudioFrameProcessor iAudioFrameProcessor) {
        int iNativeSetAudioFrameProcessor;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, registerAudioProcessor failed.");
                iNativeSetAudioFrameProcessor = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetAudioFrameProcessor = NativeRTCVideoFunctions.nativeSetAudioFrameProcessor(this.mNativeEngine, iAudioFrameProcessor);
            }
            return iNativeSetAudioFrameProcessor;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int registerLocalEncodedVideoFrameObserver(ILocalEncodedVideoFrameObserver iLocalEncodedVideoFrameObserver) {
        int iNativeRegisterLocalEncodedVideoFrameObserver;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, registerAudioFrameObserver failed.");
                iNativeRegisterLocalEncodedVideoFrameObserver = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                this.mLocalEncodedVideoFrameObserver = iLocalEncodedVideoFrameObserver;
                if (iLocalEncodedVideoFrameObserver == null) {
                    iNativeRegisterLocalEncodedVideoFrameObserver = NativeRTCVideoFunctions.nativeRegisterLocalEncodedVideoFrameObserver(this.mNativeEngine, null);
                } else {
                    iNativeRegisterLocalEncodedVideoFrameObserver = NativeRTCVideoFunctions.nativeRegisterLocalEncodedVideoFrameObserver(this.mNativeEngine, this.mRtcLocalEncodedVideoFrameObserver);
                }
            }
            return iNativeRegisterLocalEncodedVideoFrameObserver;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public void registerRemoteEncodedAudioFrameObserver(IRemoteEncodedAudioFrameObserver iRemoteEncodedAudioFrameObserver) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, registerRemoteEncodedAudioFrameObserver failed.");
            } else {
                NativeRTCVideoFunctions.nativeSetRemoteEncodedAudioFrameObserver(this.mNativeEngine, iRemoteEncodedAudioFrameObserver);
            }
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int registerRemoteEncodedVideoFrameObserver(IRemoteEncodedVideoFrameObserver iRemoteEncodedVideoFrameObserver) {
        int iNativeRegisterRemoteEncodedVideoFrameObserver;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, RegisterRemoteEncodedVideoFrameObserver failed.");
                iNativeRegisterRemoteEncodedVideoFrameObserver = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                this.mRemoteEncodedVideoFrameObserver = iRemoteEncodedVideoFrameObserver;
                if (iRemoteEncodedVideoFrameObserver == null) {
                    iNativeRegisterRemoteEncodedVideoFrameObserver = NativeRTCVideoFunctions.nativeRegisterRemoteEncodedVideoFrameObserver(this.mNativeEngine, null);
                } else {
                    iNativeRegisterRemoteEncodedVideoFrameObserver = NativeRTCVideoFunctions.nativeRegisterRemoteEncodedVideoFrameObserver(this.mNativeEngine, this.mRtcRemoteEncodedVideoFrameObserver);
                }
            }
            return iNativeRegisterRemoteEncodedVideoFrameObserver;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int requestRemoteVideoKeyFrame(RemoteStreamKey remoteStreamKey) {
        int iNativeRequestRemoteVideoKeyFrame;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, RequestRemoteVideoKeyFrame failed.");
                iNativeRequestRemoteVideoKeyFrame = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeRequestRemoteVideoKeyFrame = NativeRTCVideoFunctions.nativeRequestRemoteVideoKeyFrame(this.mNativeEngine, remoteStreamKey.getRoomId(), remoteStreamKey.getUserId(), remoteStreamKey.getStreamIndex().value());
            }
            return iNativeRequestRemoteVideoKeyFrame;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public long sendServerBinaryMessage(byte[] bArr) {
        long jNativeSendServerBinaryMessage;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, sendBinaryMessage failed.");
                jNativeSendServerBinaryMessage = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                jNativeSendServerBinaryMessage = NativeRTCVideoFunctions.nativeSendServerBinaryMessage(this.mNativeEngine, bArr);
            }
            return jNativeSendServerBinaryMessage;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public long sendServerMessage(String str) {
        long jNativeSendServerMessage;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, sendBinaryMessage failed.");
                jNativeSendServerMessage = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                jNativeSendServerMessage = NativeRTCVideoFunctions.nativeSendServerMessage(this.mNativeEngine, str);
            }
            return jNativeSendServerMessage;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setAudioRenderType(AudioRenderType audioRenderType) {
        int iNativeSetAudioRenderType;
        LogUtil.d("RtcVideoImpl", "SetAudioRenderType");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, SetAudioRenderType failed.");
                iNativeSetAudioRenderType = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetAudioRenderType = NativeRTCVideoFunctions.nativeSetAudioRenderType(this.mNativeEngine, audioRenderType.value());
            }
            return iNativeSetAudioRenderType;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setAudioSourceType(AudioSourceType audioSourceType) {
        int iNativeSetAudioSourceType;
        LogUtil.d("RtcVideoImpl", "SetAudioSourceType");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, SetAudioSourceType failed.");
                iNativeSetAudioSourceType = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetAudioSourceType = NativeRTCVideoFunctions.nativeSetAudioSourceType(this.mNativeEngine, audioSourceType.value());
            }
            return iNativeSetAudioSourceType;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setBusinessId(String str) {
        int iNativeSetBusinessId;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setBusinessId failed.");
                iNativeSetBusinessId = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetBusinessId = NativeRTCVideoFunctions.nativeSetBusinessId(this.mNativeEngine, str);
            }
            return iNativeSetBusinessId;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setCameraAdaptiveMinimumFrameRate(int i) {
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeSetCameraAdaptiveMinimumFrameRate(this.mNativeEngine, i);
            }
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setCameraExposureCompensation(float f) {
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeSetCameraExposureCompensation(this.mNativeEngine, f);
            }
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setCameraTorch(TorchState torchState) {
        boolean z;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                if (torchState == TorchState.TORCH_STATE_ON) {
                    z = true;
                } else {
                    z = false;
                }
                return NativeRTCVideoFunctions.nativeEnableCameraTorch(this.mNativeEngine, z);
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, PushScreenAudioFrame failed.");
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setCameraZoomRatio(float f) {
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeSetCameraZoomRatio(this.mNativeEngine, f);
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, PushScreenAudioFrame failed.");
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public int setCaptureVolume(int i) {
        LogUtil.d("RtcVideoImpl", "setCaptureVolume");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctionsEx.nativeSetCaptureVolume(this.mNativeEngine, i);
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, setCaptureVolume failed.");
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setCellularEnhancement(MediaTypeEnhancementConfig mediaTypeEnhancementConfig) {
        LogUtil.d("RtcVideoImpl", "setCellularEnhancement");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeSetCellularEnhancement(this.mNativeEngine, new InternalMediaTypeEnhancementConfig(mediaTypeEnhancementConfig));
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, setCellularEnhancement failed.");
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setClientMixedStreamObserver(IClientMixedStreamObserver iClientMixedStreamObserver) {
        this.mJniReadLock.lock();
        try {
            LogUtil.d("RtcVideoImpl", "setClientMixedStreamObserver...");
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setClientMixedStreamObserver failed.");
                this.mJniReadLock.unlock();
                return -1;
            }
            LogUtil.d("RtcVideoImpl", "setClientMixedStreamObserver...");
            this.mMixedStreamToCDNObserver.setUserObserver(iClientMixedStreamObserver);
            return NativeRTCVideoFunctions.nativeSetClientMixedStreamObserver(this.mNativeEngine, this.mMixedStreamToCDNObserver);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setCustomizeEncryptHandler(RTCEncryptHandler rTCEncryptHandler) {
        int iNativeSetCustomizeEncryptHandler;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setCustomizeEncryptHandler failed.");
                iNativeSetCustomizeEncryptHandler = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetCustomizeEncryptHandler = NativeRTCVideoFunctions.nativeSetCustomizeEncryptHandler(this.mNativeEngine, rTCEncryptHandler);
            }
            return iNativeSetCustomizeEncryptHandler;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setDouyinUserId(String str) {
        int iNativeSetDouyinUserId;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setDouyinUserId failed.");
                iNativeSetDouyinUserId = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetDouyinUserId = NativeRTCVideoFunctions.nativeSetDouyinUserId(this.mNativeEngine, str);
            }
            return iNativeSetDouyinUserId;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setDummyCaptureImagePath(String str) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                iValue = NativeRTCVideoFunctions.nativeSetDummyCaptureImagePath(this.mNativeEngine, str);
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setDummyCaptureImagePath failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setEarMonitorMode(EarMonitorMode earMonitorMode) {
        int iNativeSetEarMonitorMode;
        LogUtil.d("RtcVideoImpl", "setEarMonitorMode");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setEarMonitorMode failed.");
                iNativeSetEarMonitorMode = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetEarMonitorMode = NativeRTCVideoFunctions.nativeSetEarMonitorMode(this.mNativeEngine, earMonitorMode.value());
            }
            return iNativeSetEarMonitorMode;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setEarMonitorVolume(int i) {
        int iNativeSetEarMonitorVolume;
        LogUtil.d("RtcVideoImpl", "setEarMonitorVolume");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setEarMonitorVolume failed.");
                iNativeSetEarMonitorVolume = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetEarMonitorVolume = NativeRTCVideoFunctions.nativeSetEarMonitorVolume(this.mNativeEngine, i);
            }
            return iNativeSetEarMonitorVolume;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setExternalVideoEncoderEventHandler(IExternalVideoEncoderEventHandler iExternalVideoEncoderEventHandler) {
        int iNativeSetExternalVideoEncoderEventHandler;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setExternalVideoEncoderEventHandler failed.");
                iNativeSetExternalVideoEncoderEventHandler = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                this.mExternalVideoEncoderHandler = iExternalVideoEncoderEventHandler;
                if (iExternalVideoEncoderEventHandler == null) {
                    iNativeSetExternalVideoEncoderEventHandler = NativeRTCVideoFunctions.nativeSetExternalVideoEncoderEventHandler(this.mNativeEngine, null);
                } else {
                    iNativeSetExternalVideoEncoderEventHandler = NativeRTCVideoFunctions.nativeSetExternalVideoEncoderEventHandler(this.mNativeEngine, this.mRtcExVideoEncoderHandler);
                }
            }
            return iNativeSetExternalVideoEncoderEventHandler;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setLocalSimulcastMode(VideoSimulcastMode videoSimulcastMode) {
        int iNativeSetLocalSimulcastMode;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setLocalSimulcastMode failed.");
                iNativeSetLocalSimulcastMode = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetLocalSimulcastMode = NativeRTCVideoFunctions.nativeSetLocalSimulcastMode(this.mNativeEngine, videoSimulcastMode.value());
            }
            return iNativeSetLocalSimulcastMode;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setLocalVideoMirrorType(MirrorType mirrorType) {
        int iNativeSetLocalVideoMirrorType;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setLocalVideoMirrorType failed.");
                iNativeSetLocalVideoMirrorType = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetLocalVideoMirrorType = NativeRTCVideoFunctions.nativeSetLocalVideoMirrorType(this.mNativeEngine, mirrorType.value());
            }
            return iNativeSetLocalVideoMirrorType;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setLocalVoicePitch(int i) {
        int iNativeSetLocalVoicePitch;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setLocalVoicePitch failed.");
                iNativeSetLocalVoicePitch = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetLocalVoicePitch = NativeRTCVideoFunctions.nativeSetLocalVoicePitch(this.mNativeEngine, i);
            }
            return iNativeSetLocalVoicePitch;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setNetBandwidthCompetitionBackgroupLoss(float f) {
        int iNativeSetNetBandwidthCompetitionBackgroupLoss;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setNetBandwidthCompetitionBackgroupLoss failed.");
                iNativeSetNetBandwidthCompetitionBackgroupLoss = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetNetBandwidthCompetitionBackgroupLoss = NativeRTCVideoFunctions.nativeSetNetBandwidthCompetitionBackgroupLoss(this.mNativeEngine, f);
            }
            return iNativeSetNetBandwidthCompetitionBackgroupLoss;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setPlaybackVolume(int i) {
        int iNativeSetPlaybackVolume;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setPlaybackVolume failed.");
                iNativeSetPlaybackVolume = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetPlaybackVolume = NativeRTCVideoFunctions.nativeSetPlaybackVolume(this.mNativeEngine, i);
            }
            return iNativeSetPlaybackVolume;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setRuntimeParameters(JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        int iNativeSetRuntimeParameters;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, SetRuntimeParameters failed.");
                iNativeSetRuntimeParameters = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                long j = this.mNativeEngine;
                if (jSONObject == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                } else {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                iNativeSetRuntimeParameters = NativeRTCVideoFunctions.nativeSetRuntimeParameters(j, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            return iNativeSetRuntimeParameters;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setScreenAudioSourceType(AudioSourceType audioSourceType) {
        int iNativeSetScreenAudioSourceType;
        LogUtil.d("RtcVideoImpl", "SetScreenAudioSourceType");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, SetScreenAudioSourceType failed.");
                iNativeSetScreenAudioSourceType = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetScreenAudioSourceType = NativeRTCVideoFunctions.nativeSetScreenAudioSourceType(this.mNativeEngine, audioSourceType.value());
            }
            return iNativeSetScreenAudioSourceType;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setScreenAudioStreamIndex(StreamIndex streamIndex) {
        int iNativeSetScreenAudioStreamIndex;
        this.mJniReadLock.lock();
        try {
            LogUtil.d("RtcVideoImpl", "SetScreenAudioStreamIndex");
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, SetScreenAudioStreamIndex failed.");
                iNativeSetScreenAudioStreamIndex = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetScreenAudioStreamIndex = NativeRTCVideoFunctions.nativeSetScreenAudioStreamIndex(this.mNativeEngine, streamIndex.value());
            }
            return iNativeSetScreenAudioStreamIndex;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public int setScreenCaptureVolume(int i) {
        LogUtil.d("RtcVideoImpl", "setScreenCaptureVolume");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctionsEx.nativeSetScreenCaptureVolume(this.mNativeEngine, i);
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, setScreenCaptureVolume failed.");
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setScreenVideoEncoderConfig(VideoEncoderConfig videoEncoderConfig) {
        int iNativeSetScreenVideoEncoderConfig;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setScreenVideoEncoderConfig failed.");
                iNativeSetScreenVideoEncoderConfig = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                if (videoEncoderConfig.encodePreference == VideoEncoderConfig.EncoderPreference.AUTO) {
                    videoEncoderConfig.encodePreference = VideoEncoderConfig.EncoderPreference.DISABLED;
                }
                iNativeSetScreenVideoEncoderConfig = NativeRTCVideoFunctions.nativeSetScreenVideoEncoderConfig(this.mNativeEngine, new InternalVideoEncoderConfig(videoEncoderConfig));
            }
            return iNativeSetScreenVideoEncoderConfig;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVideoCaptureRotation(VideoRotation videoRotation) {
        int iNativeSetVideoCaptureRotation;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setVideoCaptureRotation failed.");
                iNativeSetVideoCaptureRotation = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetVideoCaptureRotation = NativeRTCVideoFunctions.nativeSetVideoCaptureRotation(this.mNativeEngine, videoRotation.value());
            }
            return iNativeSetVideoCaptureRotation;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVideoDigitalZoomControl(ZoomDirectionType zoomDirectionType) {
        int iNativeSetVideoDigitalZoomControl;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setVideoDigitalZoomControl failed.");
                iNativeSetVideoDigitalZoomControl = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetVideoDigitalZoomControl = NativeRTCVideoFunctions.nativeSetVideoDigitalZoomControl(this.mNativeEngine, zoomDirectionType.value());
            }
            return iNativeSetVideoDigitalZoomControl;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVideoOrientation(VideoOrientation videoOrientation) {
        int iNativeSetVideoOrientation;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setVideoOrientation failed.");
                iNativeSetVideoOrientation = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetVideoOrientation = NativeRTCVideoFunctions.nativeSetVideoOrientation(this.mNativeEngine, videoOrientation.value());
            }
            return iNativeSetVideoOrientation;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVideoRotationMode(VideoRotationMode videoRotationMode) {
        int iNativeSetVideoRotationMode;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setVideoRotationMode failed.");
                iNativeSetVideoRotationMode = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetVideoRotationMode = NativeRTCVideoFunctions.nativeSetVideoRotationMode(this.mNativeEngine, videoRotationMode.value());
            }
            return iNativeSetVideoRotationMode;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startHardwareEchoDetection(String str) {
        LogUtil.d("RtcVideoImpl", "startHardwareEchoDetection");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeStartHardwareEchoDetection(this.mNativeEngine, str);
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, startHardwareEchoDetection failed.");
            this.mJniReadLock.unlock();
            return -2;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startVideoDigitalZoomControl(ZoomDirectionType zoomDirectionType) {
        int iNativeStartVideoDigitalZoomControl;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, startVideoDigitalZoomControl failed.");
                iNativeStartVideoDigitalZoomControl = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStartVideoDigitalZoomControl = NativeRTCVideoFunctions.nativeStartVideoDigitalZoomControl(this.mNativeEngine, zoomDirectionType.value());
            }
            return iNativeStartVideoDigitalZoomControl;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopClientMixedStream(String str) {
        int iNativeStopClientMixedStream;
        LogUtil.d("RtcVideoImpl", "stopClientMixedStream...");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, stopClientMixedStream failed.");
                iNativeStopClientMixedStream = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopClientMixedStream = NativeRTCVideoFunctions.nativeStopClientMixedStream(this.mNativeEngine, str);
            }
            return iNativeStopClientMixedStream;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopFileRecording(StreamIndex streamIndex) {
        int iNativeStopFileRecording;
        LogUtil.d("RtcVideoImpl", "stopFileRecording");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, stopFileRecording failed.");
                iNativeStopFileRecording = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopFileRecording = NativeRTCVideoFunctions.nativeStopFileRecording(this.mNativeEngine, streamIndex.value());
            }
            return iNativeStopFileRecording;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopPushSingleStream(String str) {
        int iNativeStopPushSingleStream;
        LogUtil.d("RtcVideoImpl", "stopPushSingleStream...");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, stopPushSingleStream failed.");
                iNativeStopPushSingleStream = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopPushSingleStream = NativeRTCVideoFunctions.nativeStopPushSingleStream(this.mNativeEngine, str);
            }
            return iNativeStopPushSingleStream;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public int stopVideoCapture(StreamIndex streamIndex) {
        LogUtil.d("RtcVideoImpl", "stopVideoCapture");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctionsEx.nativeStopVideoCapture(this.mNativeEngine, streamIndex.value());
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, stopVideoCapture failed.");
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int switchCamera(CameraId cameraId) {
        int iNativeSwitchCamera;
        boolean z;
        LogUtil.d("RtcVideoImpl", "switchCamera");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, switchCamera failed.");
                iNativeSwitchCamera = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSwitchCamera = NativeRTCVideoFunctions.nativeSwitchCamera(this.mNativeEngine, cameraId.value());
                if (!this.mIsFront) {
                    z = true;
                } else {
                    z = false;
                }
                this.mIsFront = z;
            }
            return iNativeSwitchCamera;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int updateLoginToken(String str) {
        int iNativeUpdateLoginToken;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, sendBinaryMessage failed.");
                iNativeUpdateLoginToken = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeUpdateLoginToken = NativeRTCVideoFunctions.nativeUpdateLoginToken(this.mNativeEngine, str);
            }
            return iNativeUpdateLoginToken;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int updateScreenCapture(ScreenMediaType screenMediaType) {
        int iNativeUpdateScreenCapture;
        LogUtil.d("RtcVideoImpl", "UpdateScreenCapture");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, StopScreenAudioCapture failed.");
                iNativeUpdateScreenCapture = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeUpdateScreenCapture = NativeRTCVideoFunctions.nativeUpdateScreenCapture(this.mNativeEngine, screenMediaType.value());
            }
            return iNativeUpdateScreenCapture;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    private void initEglContext(Object obj) {
        if (obj == null) {
            this.mRootEglBase = EglBase.CC.create();
            this.mIsUseCustomEglEnv = false;
            return;
        }
        if (obj instanceof EGLContext) {
            this.mRootEglBase = EglBase.CC.createEgl10((EGLContext) obj, EglBase.CONFIG_PLAIN);
        } else if (obj instanceof android.opengl.EGLContext) {
            this.mRootEglBase = EglBase.CC.createEgl14((android.opengl.EGLContext) obj, EglBase.CONFIG_PLAIN);
        } else if (obj instanceof EglBase) {
            this.mRootEglBase = EglBase.CC.create(((EglBase) obj).getEglBaseContext(), EglBase.CONFIG_PLAIN);
        } else {
            this.mRootEglBase = EglBase.CC.create();
        }
        this.mIsUseCustomEglEnv = true;
    }

    public static synchronized boolean initializeNativeLibs(String str) {
        if (mLibraryLoaded) {
            mRtcNativeLibraryListener.onLoadAlready("volcenginertc");
        } else {
            boolean zLoadNativeLib = loadNativeLib(str, "bytenn");
            mLibraryLoaded = zLoadNativeLib;
            if (zLoadNativeLib) {
                boolean zLoadNativeLib2 = loadNativeLib(str, "byteaudio");
                mLibraryLoaded = zLoadNativeLib2;
                if (zLoadNativeLib2) {
                    boolean zLoadNativeLib3 = loadNativeLib(str, "volcenginertc");
                    mLibraryLoaded = zLoadNativeLib3;
                    if (!zLoadNativeLib3) {
                        mRtcNativeLibraryListener.onLoadError("volcenginertc");
                        return mLibraryLoaded;
                    }
                } else {
                    mRtcNativeLibraryListener.onLoadError("byteaudio");
                    return mLibraryLoaded;
                }
            } else {
                mRtcNativeLibraryListener.onLoadError("bytenn");
                return mLibraryLoaded;
            }
        }
        mRtcNativeLibraryListener.onLoadSuccess("volcenginertc");
        sRtcLoaderInfo.setLoadResult(mLibraryLoaded);
        sRtcLoaderInfo.setLoadTimeStampMs(System.currentTimeMillis());
        return mLibraryLoaded;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public RTCRoom createRTCRoom(String str) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, createRoom failed.");
            } else {
                if (str == null) {
                    str = "";
                }
                long jNativeCreateRoom = NativeRTCVideoFunctions.nativeCreateRoom(this.mNativeEngine, str);
                if (jNativeCreateRoom == 0) {
                    LogUtil.e("RtcVideoImpl", "createRoom failed, native room is invalid");
                } else {
                    Map<String, RTCRoomImpl> map = this.mRoomMap;
                    if (map != null && map.containsKey(str)) {
                        RTCRoomImpl rTCRoomImpl = this.mRoomMap.get(str);
                        if (rTCRoomImpl.getNativeHandle() == 0) {
                            this.mRoomMap.remove(str);
                        } else {
                            rTCRoomImpl.addRtcRoomCount();
                            return this.mRoomMap.get(str);
                        }
                    }
                    RTCRoomImpl rTCRoomImpl2 = new RTCRoomImpl(str, jNativeCreateRoom);
                    this.mRoomMap.put(str, rTCRoomImpl2);
                    return rTCRoomImpl2;
                }
            }
            return null;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public RTCRoomEx createRTCRoomEx(String str) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, createRoom failed.");
            } else {
                if (str == null) {
                    str = "";
                }
                long jNativeCreateRoomEx = NativeRTCVideoFunctions.nativeCreateRoomEx(this.mNativeEngine, str);
                if (jNativeCreateRoomEx == 0) {
                    LogUtil.e("RtcVideoImpl", "createRoom failed, native room is invalid");
                } else {
                    Map<String, RTCRoomImpl> map = this.mRoomMap;
                    if (map != null && map.containsKey(str)) {
                        RTCRoomImpl rTCRoomImpl = this.mRoomMap.get(str);
                        if (rTCRoomImpl.getNativeHandle() == 0) {
                            this.mRoomMap.remove(str);
                        } else {
                            rTCRoomImpl.addRtcRoomCount();
                            return this.mRoomMap.get(str);
                        }
                    }
                    RTCRoomImpl rTCRoomImpl2 = new RTCRoomImpl(str, jNativeCreateRoomEx);
                    this.mRoomMap.put(str, rTCRoomImpl2);
                    return rTCRoomImpl2;
                }
            }
            return null;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public RTSRoom createRTSRoom(String str) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, createRoom failed.");
            } else {
                if (str == null) {
                    str = "";
                }
                long jNativeCreateRtsRoom = NativeRTCVideoFunctions.nativeCreateRtsRoom(this.mNativeEngine, str);
                if (jNativeCreateRtsRoom == 0) {
                    LogUtil.e("RtcVideoImpl", "createRoom failed, native room is invalid");
                } else {
                    RTSRoomImpl rTSRoomImpl = new RTSRoomImpl(str, jNativeCreateRtsRoom);
                    this.mRoomRtsLists.add(rTSRoomImpl);
                    return rTSRoomImpl;
                }
            }
            return null;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enableAudioPropertiesReport(AudioPropertiesConfig audioPropertiesConfig) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                iValue = NativeRTCVideoFunctions.nativeEnableAudioPropertiesReport(this.mNativeEngine, audioPropertiesConfig.interval, audioPropertiesConfig.enableSpectrum, audioPropertiesConfig.enableVad, audioPropertiesConfig.localMainReportMode.value(), audioPropertiesConfig.smooth, audioPropertiesConfig.audioReportMode.value(), audioPropertiesConfig.enableVoicePitch);
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, EnableAudioPropertiesReport failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int pullExternalAudioFrame(AudioFrame audioFrame) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                iValue = NativeRTCVideoFunctions.nativePullExternalAudioFrame(this.mNativeEngine, audioFrame.buffer, audioFrame.samples, audioFrame.sampleRate.value(), audioFrame.channel.value());
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, pullExternalAudioFrame failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int pushExternalAudioFrame(AudioFrame audioFrame) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                iValue = NativeRTCVideoFunctions.nativePushExternalAudioFrame(this.mNativeEngine, audioFrame.buffer, audioFrame.samples, audioFrame.sampleRate.value(), audioFrame.channel.value(), audioFrame.extraInfo);
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, pushExternalAudioFrame failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int pushExternalEncodedAudioFrame(EncodedAudioFrameData encodedAudioFrameData) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                if (encodedAudioFrameData.extraInfo != null) {
                    long j = this.mNativeEngine;
                    int iValue2 = encodedAudioFrameData.codecType.value();
                    ByteBuffer byteBuffer = encodedAudioFrameData.data;
                    int i = encodedAudioFrameData.size;
                    long j2 = encodedAudioFrameData.timestampUs;
                    int iValue3 = encodedAudioFrameData.sampleRate.value();
                    int iValue4 = encodedAudioFrameData.channelNum.value();
                    int i2 = encodedAudioFrameData.frameSizeMs;
                    ByteBuffer byteBuffer2 = encodedAudioFrameData.extraInfo;
                    iValue = NativeRTCVideoFunctions.nativePushExternalEncodedAudioFrame(j, iValue2, byteBuffer, i, j2, iValue3, iValue4, i2, byteBuffer2, byteBuffer2.capacity());
                } else {
                    iValue = NativeRTCVideoFunctions.nativePushExternalEncodedAudioFrame(this.mNativeEngine, encodedAudioFrameData.codecType.value(), encodedAudioFrameData.data, encodedAudioFrameData.size, encodedAudioFrameData.timestampUs, encodedAudioFrameData.sampleRate.value(), encodedAudioFrameData.channelNum.value(), encodedAudioFrameData.frameSizeMs, null, 0);
                }
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, pushExternalEncodedAudioFrame failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int pushExternalVideoFrame(VideoFrameData videoFrameData) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                if (videoFrameData == null) {
                    LogUtil.i("RtcVideoImpl", "pushExternalVideoFrame: videoFrame is null, drop frame.");
                    iValue = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
                } else {
                    iValue = ReturnStatus.fromId(NativeRTCVideoFunctions.nativePushExternalVideoFrame(this.mNativeEngine, videoFrameData)).value();
                }
            } else {
                LogUtil.e("RtcVideoImpl", "pushExternalVideoFrame: native engine is invalid, pushExternalVideoFrame failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int pushReferenceAudioPCMData(AudioFrame audioFrame) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                iValue = NativeRTCVideoFunctions.nativePushReferenceAudioPCMData(this.mNativeEngine, audioFrame.buffer, audioFrame.samples, audioFrame.sampleRate.value(), audioFrame.channel.value());
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, pushReferenceAudioPCMData failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int pushScreenAudioFrame(AudioFrame audioFrame) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                iValue = NativeRTCVideoFunctions.nativePushScreenAudioFrame(this.mNativeEngine, audioFrame.buffer, audioFrame.samples, audioFrame.sampleRate.value(), audioFrame.channel.value());
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, PushScreenAudioFrame failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int pushScreenVideoFrame(VideoFrameData videoFrameData) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                if (videoFrameData == null) {
                    LogUtil.i("RtcVideoImpl", "pushScreenVideoFrame: videoFrame is null, drop frame.");
                    iValue = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
                } else {
                    iValue = ReturnStatus.fromId(NativeRTCVideoFunctions.nativePushScreenFrame(this.mNativeEngine, videoFrameData)).value();
                }
            } else {
                LogUtil.e("RtcVideoImpl", "pushScreenVideoFrame: native engine is invalid, pushExternalVideoFrame failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setAnsMode(AnsMode ansMode) {
        int iNativeSetAnsMode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAnsMode:");
        sb.append(ansMode);
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setAnsMode failed.");
                iNativeSetAnsMode = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (ansMode == null) {
                LogUtil.e("RtcVideoImpl", "ansMode is invalid, setAnsMode failed.");
                iNativeSetAnsMode = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                iNativeSetAnsMode = NativeRTCVideoFunctions.nativeSetAnsMode(this.mNativeEngine, ansMode.value());
            }
            return iNativeSetAnsMode;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setAudioProfile(AudioProfileType audioProfileType) {
        int iNativeSetAudioProfile;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioProfile:");
        sb.append(audioProfileType);
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setAudioProfile failed.");
                iNativeSetAudioProfile = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (audioProfileType == null) {
                LogUtil.e("RtcVideoImpl", "audioProfile is invalid, setAudioProfile failed.");
                iNativeSetAudioProfile = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                iNativeSetAudioProfile = NativeRTCVideoFunctions.nativeSetAudioProfile(this.mNativeEngine, audioProfileType.value());
            }
            return iNativeSetAudioProfile;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setAudioRoute(AudioRoute audioRoute) {
        int iNativeSetAudioRoute;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioRoute: ");
        sb.append(audioRoute.value());
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setAudioRoute failed.");
                iNativeSetAudioRoute = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetAudioRoute = NativeRTCVideoFunctions.nativeSetAudioRoute(this.mNativeEngine, audioRoute.value());
            }
            return iNativeSetAudioRoute;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setAudioScenario(AudioScenarioType audioScenarioType) {
        int iNativeSetAudioScenario;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioScenario...audioScenario: ");
        sb.append(audioScenarioType);
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setAudioScenario failed.");
                iNativeSetAudioScenario = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetAudioScenario = NativeRTCVideoFunctions.nativeSetAudioScenario(this.mNativeEngine, audioScenarioType.value());
            }
            return iNativeSetAudioScenario;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setDefaultAudioRoute(AudioRoute audioRoute) {
        int iNativeSetDefaultAudioRoute;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDefaultAudioRoute: ");
        sb.append(audioRoute.value());
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setDefaultAudioRoute failed.");
                iNativeSetDefaultAudioRoute = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetDefaultAudioRoute = NativeRTCVideoFunctions.nativeSetDefaultAudioRoute(this.mNativeEngine, audioRoute.value());
            }
            return iNativeSetDefaultAudioRoute;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setLocalProxy(List<LocalProxyConfiguration> list) {
        LogUtil.d("RtcVideoImpl", "setLocalProxy");
        this.mJniReadLock.lock();
        try {
            if (this.mNativeEngine != -1 && this.mState != State.DESTORY) {
                ArrayList arrayList = new ArrayList();
                Iterator<LocalProxyConfiguration> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new InternalLocalProxyConfiguration(it.next()));
                }
                return NativeRTCVideoFunctions.nativeSetLocalProxy(this.mNativeEngine, arrayList);
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, setLocalProxy failed.");
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setLocalVoiceEqualization(VoiceEqualizationConfig voiceEqualizationConfig) {
        int iNativeSetLocalVoiceEqualization;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLocalVoiceEqualization...frequency : ");
        sb.append(voiceEqualizationConfig.frequency);
        sb.append(", gain: ");
        sb.append(voiceEqualizationConfig.gain);
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setLocalVoiceEqualization failed.");
                iNativeSetLocalVoiceEqualization = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetLocalVoiceEqualization = NativeRTCVideoFunctions.nativeSetLocalVoiceEqualization(this.mNativeEngine, voiceEqualizationConfig.frequency.value(), voiceEqualizationConfig.gain);
            }
            return iNativeSetLocalVoiceEqualization;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setLocalVoiceReverbParam(VoiceReverbConfig voiceReverbConfig) {
        int iNativeSetLocalVoiceReverbParam;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLocalVoiceReverbParam...roomSize: ");
        sb.append(voiceReverbConfig.roomSize);
        sb.append(", decayTime: ");
        sb.append(voiceReverbConfig.decayTime);
        sb.append(", damping:");
        sb.append(voiceReverbConfig.damping);
        sb.append(", wetGain:");
        sb.append(voiceReverbConfig.wetGain);
        sb.append(", dryGain:");
        sb.append(voiceReverbConfig.dryGain);
        sb.append(", preDelay:");
        sb.append(voiceReverbConfig.preDelay);
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setLocalVoiceReverbParam failed.");
                iNativeSetLocalVoiceReverbParam = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetLocalVoiceReverbParam = NativeRTCVideoFunctions.nativeSetLocalVoiceReverbParam(this.mNativeEngine, voiceReverbConfig.roomSize, voiceReverbConfig.decayTime, voiceReverbConfig.damping, voiceReverbConfig.wetGain, voiceReverbConfig.dryGain, voiceReverbConfig.preDelay);
            }
            return iNativeSetLocalVoiceReverbParam;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setPublishFallbackOption(PublishFallbackOption publishFallbackOption) {
        int iNativeSetPublishFallbackOption;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPublishFallbackOption: option: ");
        sb.append(publishFallbackOption);
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setPublishFallbackOption failed.");
                iNativeSetPublishFallbackOption = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetPublishFallbackOption = NativeRTCVideoFunctions.nativeSetPublishFallbackOption(this.mNativeEngine, publishFallbackOption.value());
            }
            return iNativeSetPublishFallbackOption;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setSubscribeFallbackOption(SubscribeFallbackOptions subscribeFallbackOptions) {
        int iNativeSetRemoteSubscribeFallbackOption;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteSubscribeFallbackOption: option: ");
        sb.append(subscribeFallbackOptions);
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setRemoteSubscribeFallbackOption failed.");
                iNativeSetRemoteSubscribeFallbackOption = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetRemoteSubscribeFallbackOption = NativeRTCVideoFunctions.nativeSetRemoteSubscribeFallbackOption(this.mNativeEngine, subscribeFallbackOptions.value());
            }
            return iNativeSetRemoteSubscribeFallbackOption;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVideoDenoiser(VideoDenoiseMode videoDenoiseMode) {
        int iNativeSetVideoDenoiser;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoDenoiser: ");
        sb.append(videoDenoiseMode.toString());
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setVideoDenoiser failed.");
                iNativeSetVideoDenoiser = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetVideoDenoiser = NativeRTCVideoFunctions.nativeSetVideoDenoiser(this.mNativeEngine, videoDenoiseMode.value());
            }
            return iNativeSetVideoDenoiser;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVoiceChangerType(VoiceChangerType voiceChangerType) {
        int iNativeSetVoiceChangerType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVoiceChangerType...voiceChanger: ");
        sb.append(voiceChangerType);
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setVoiceChangerType failed.");
                iNativeSetVoiceChangerType = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetVoiceChangerType = NativeRTCVideoFunctions.nativeSetVoiceChangerType(this.mNativeEngine, voiceChangerType.value());
            }
            return iNativeSetVoiceChangerType;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVoiceReverbType(VoiceReverbType voiceReverbType) {
        int iNativeSetVoiceReverbType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVoiceReverbType...voiceReverb: ");
        sb.append(voiceReverbType);
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setVoiceReverbType failed.");
                iNativeSetVoiceReverbType = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetVoiceReverbType = NativeRTCVideoFunctions.nativeSetVoiceReverbType(this.mNativeEngine, voiceReverbType.value());
            }
            return iNativeSetVoiceReverbType;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startAudioRecording(AudioRecordingConfig audioRecordingConfig) {
        int iNativeStartAudioRecording;
        LogUtil.d("RtcVideoImpl", "startAudioRecording");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, startFileRecording failed.");
                iNativeStartAudioRecording = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStartAudioRecording = NativeRTCVideoFunctions.nativeStartAudioRecording(this.mNativeEngine, audioRecordingConfig.absoluteFileName, audioRecordingConfig.sampleRate.value(), audioRecordingConfig.channel.value(), audioRecordingConfig.frameSource.value(), audioRecordingConfig.quality.value());
            }
            return iNativeStartAudioRecording;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startCloudProxy(List<CloudProxyInfo> list) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                if (list == null) {
                    iValue = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator<CloudProxyInfo> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(new InternalCloudProxyInfo(it.next()));
                    }
                    iValue = NativeRTCVideoFunctions.nativeStartCloudProxy(this.mNativeEngine, arrayList);
                }
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, startCloudProxy failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public synchronized IMediaPlayer getMediaPlayer(int i) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, getMediaPlayer");
                return null;
            }
            Map<Integer, RtcMediaPlayer> map = this.mRtcMediaPlayerMap;
            if (map != null && map.containsKey(Integer.valueOf(i))) {
                return this.mRtcMediaPlayerMap.get(Integer.valueOf(i));
            }
            long jNativeGetMediaPlayer = NativeRTCVideoFunctions.nativeGetMediaPlayer(this.mNativeEngine, i);
            if (jNativeGetMediaPlayer == 0) {
                LogUtil.e("RtcVideoImpl", "getMediaPlayer failed");
                return null;
            }
            RtcMediaPlayer rtcMediaPlayer = new RtcMediaPlayer(jNativeGetMediaPlayer, this.mNativeEngine);
            if (this.mRtcMediaPlayerMap == null) {
                this.mRtcMediaPlayerMap = new HashMap();
            }
            this.mRtcMediaPlayerMap.put(Integer.valueOf(i), rtcMediaPlayer);
            return rtcMediaPlayer;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVideoCaptureConfig(VideoCaptureConfig videoCaptureConfig) {
        int iNativeSetVideoCaptureConfig;
        this.mJniReadLock.lock();
        try {
            if (videoCaptureConfig == null) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid or videoCaptureConfig is null, setVideoCaptureConfig failed.");
                iNativeSetVideoCaptureConfig = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid or videoCaptureConfig is null, setVideoCaptureConfig failed.");
                iNativeSetVideoCaptureConfig = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setVideoCaptureConfig: ");
                sb.append(videoCaptureConfig.toString());
                LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
                iNativeSetVideoCaptureConfig = NativeRTCVideoFunctions.nativeSetVideoCaptureConfig(this.mNativeEngine, new InternalVideoCaptureConfig(videoCaptureConfig.capturePreference.getValue(), videoCaptureConfig.width, videoCaptureConfig.height, videoCaptureConfig.frameRate));
            }
            return iNativeSetVideoCaptureConfig;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public void doDestroy(boolean z) {
        LogUtil.d("RtcVideoImpl", "destroy RtcEngineImpl.");
        this.mJniWriteLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, no need to destroy now.");
                return;
            }
            long j = this.mNativeEngine;
            this.mNativeEngine = 0L;
            this.mJniWriteLock.unlock();
            this.mState = State.DESTORY;
            SingScoringManager singScoringManager = this.mSingScoringManager;
            if (singScoringManager instanceof SingScoringManager) {
                singScoringManager.destroy();
            }
            SimilaritySingScoringManager similaritySingScoringManager = this.mSimilaritySingScoringManager;
            if (similaritySingScoringManager instanceof SimilaritySingScoringManager) {
                similaritySingScoringManager.destroy();
            }
            KTVManagerImpl kTVManagerImpl = this.mKTVManager;
            if (kTVManagerImpl instanceof KTVManagerImpl) {
                kTVManagerImpl.destroy();
            }
            WTNStream wTNStream = this.mWTNStream;
            if (wTNStream instanceof WTNStream) {
                wTNStream.destroy();
            }
            RTCAudioDeviceManager rTCAudioDeviceManager = this.mAudioDeviceManagerInterval;
            if (rTCAudioDeviceManager instanceof RTCAudioDeviceManager) {
                rTCAudioDeviceManager.destroy();
            }
            Map<String, RTCRoomImpl> map = this.mRoomMap;
            if (map != null) {
                Iterator<RTCRoomImpl> it = map.values().iterator();
                while (it.hasNext()) {
                    it.next().destroyFinal();
                }
            }
            List<RTSRoomImpl> list = this.mRoomRtsLists;
            if (list != null) {
                Iterator<RTSRoomImpl> it2 = list.iterator();
                while (it2.hasNext()) {
                    it2.next().destroy();
                }
            }
            AudioEffectPlayer audioEffectPlayer = this.mAudioEffectPlayer;
            boolean z2 = audioEffectPlayer instanceof AudioEffectPlayer;
            if (z2) {
                audioEffectPlayer.setEventHandler(null);
            }
            Map<Integer, RtcMediaPlayer> map2 = this.mRtcMediaPlayerMap;
            if (map2 != null) {
                for (RtcMediaPlayer rtcMediaPlayer : map2.values()) {
                    rtcMediaPlayer.setEventHandler(null);
                    rtcMediaPlayer.preDestroy();
                }
            }
            Map<String, GameRoomImpl> map3 = this.mGameRoomMap;
            if (map3 != null) {
                Iterator<GameRoomImpl> it3 = map3.values().iterator();
                while (it3.hasNext()) {
                    it3.next().destroy();
                }
            }
            if (z) {
                destroyRTCVideoMulti(j);
            } else if (!this.isExEngine) {
                destroyRTCVideo(j);
            } else {
                destroyRTCVideoEx(j);
            }
            if (z2) {
                audioEffectPlayer.destroy();
            }
            Map<Integer, RtcMediaPlayer> map4 = this.mRtcMediaPlayerMap;
            if (map4 != null) {
                Iterator<RtcMediaPlayer> it4 = map4.values().iterator();
                while (it4.hasNext()) {
                    it4.next().destroy();
                }
            }
            this.mIsFront = true;
            RTCVideoEffect rTCVideoEffect = this.mAdvanceVideoEffect;
            if (rTCVideoEffect instanceof RTCVideoEffect) {
                rTCVideoEffect.destroy();
                this.mAdvanceVideoEffect = null;
            }
            AmazingEffect amazingEffect = this.mAmazingEffect;
            if (amazingEffect != null) {
                amazingEffect.dispose();
                this.mAmazingEffect = null;
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "RTCEngineImpl_doDestroy");
            transmitHandler.post(new Runnable() { // from class: X.1IRz
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$doDestroy$4();
                }
            });
            AppMonitor appMonitor = AppMonitor.get(this.mContext);
            appMonitor.unRegister(this.appStateCallback);
            appMonitor.release(this.mContext);
            this.mRtcVideoPreprocessor.dispose();
            this.mRtcVideoPreprocessor = null;
            ThreadUtils.invokeAtFrontUninterruptibly(this.mEglHandler, new Runnable() { // from class: X.1IS0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$doDestroy$5();
                }
            });
            HandlerThread handlerThread = this.mEglThread;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            VideoSinkTask videoSinkTask = this.mVideoSinkTask;
            if (videoSinkTask != null) {
                videoSinkTask.exit();
            }
            KTVManagerImpl kTVManagerImpl2 = this.mKTVManager;
            if (kTVManagerImpl2 != null) {
                kTVManagerImpl2.destroy();
                this.mKTVManager = null;
            }
            LogUtil.setLoggerSink(null);
        } finally {
            this.mJniWriteLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enableAudioFrameCallback(AudioFrameCallbackMethod audioFrameCallbackMethod, AudioFormat audioFormat) {
        int iNativeEnableAudioFrameCallback;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, enableAudioFrameCallback failed.");
                iNativeEnableAudioFrameCallback = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeEnableAudioFrameCallback = NativeRTCVideoFunctions.nativeEnableAudioFrameCallback(this.mNativeEngine, audioFrameCallbackMethod.value(), audioFormat.sampleRate.value(), audioFormat.channel.value());
            }
            return iNativeEnableAudioFrameCallback;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enableAudioProcessor(AudioProcessorMethod audioProcessorMethod, AudioFormat audioFormat) {
        int iNativeEnableAudioProcessor;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, enableAudioProcessor failed.");
                iNativeEnableAudioProcessor = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeEnableAudioProcessor = NativeRTCVideoFunctions.nativeEnableAudioProcessor(this.mNativeEngine, audioProcessorMethod.value(), audioFormat.sampleRate.value(), audioFormat.channel.value(), audioFormat.samplesPerCall);
            }
            return iNativeEnableAudioProcessor;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enableHardWareDecoderByCodec(VideoCodecType videoCodecType, boolean z) {
        int iNativeEnableHardWareDecoderByCodec;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, enableHardWareDecoderByCodec failed.");
                iNativeEnableHardWareDecoderByCodec = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeEnableHardWareDecoderByCodec = NativeRTCVideoFunctions.nativeEnableHardWareDecoderByCodec(this.mNativeEngine, videoCodecType.value(), z);
            }
            return iNativeEnableHardWareDecoderByCodec;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int login(String str, String str2) {
        int iNativeLogin;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, sendBinaryMessage failed.");
                iNativeLogin = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeLogin = NativeRTCVideoFunctions.nativeLogin(this.mNativeEngine, str, str2);
            }
            return iNativeLogin;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int muteAudioCapture(StreamIndex streamIndex, boolean z) {
        int iNativeMuteAudioCapture;
        LogUtil.d("RtcVideoImpl", "muteAudioCapture");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, muteAudioCapture failed.");
                iNativeMuteAudioCapture = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeMuteAudioCapture = NativeRTCVideoFunctions.nativeMuteAudioCapture(this.mNativeEngine, streamIndex.value(), z);
            }
            return iNativeMuteAudioCapture;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int sendStreamSyncInfo(byte[] bArr, StreamSycnInfoConfig streamSycnInfoConfig) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                iValue = NativeRTCVideoFunctions.nativeSendStreamSyncInfo(this.mNativeEngine, bArr, streamSycnInfoConfig.streamIndex.value(), streamSycnInfoConfig.repeatCount, 0);
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, SendStreamSyncInfo failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public int setAudioContentType(StreamIndex streamIndex, AudioContentTypeConfig audioContentTypeConfig) {
        int iNativeSetAudioContentType;
        LogUtil.d("RtcVideoImpl", "SetAudioContentType");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, SetAudioContentType failed.");
                iNativeSetAudioContentType = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetAudioContentType = NativeRTCVideoFunctionsEx.nativeSetAudioContentType(this.mNativeEngine, streamIndex.value(), audioContentTypeConfig.hasMic, audioContentTypeConfig.hasScreenAudio, audioContentTypeConfig.hasMediaPlayer);
            }
            return iNativeSetAudioContentType;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public int setAudioSourceVolume(StreamIndex streamIndex, int i) {
        LogUtil.d("RtcVideoImpl", "setSourceVolume");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctionsEx.nativeSetAudioSourceVolume(this.mNativeEngine, streamIndex.value(), i);
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, setSourceVolume failed.");
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setBeautyIntensity(EffectBeautyMode effectBeautyMode, float f) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setBeautyIntensity failed.");
                this.mJniReadLock.unlock();
                return 1000;
            }
            return NativeRTCVideoFunctions.nativeSetBeautyIntensity(this.mNativeEngine, effectBeautyMode.value(), f);
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setCameraExposurePosition(float f, float f2) {
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeSetCameraExposurePosition(this.mNativeEngine, f, f2);
            }
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setCameraFocusPosition(float f, float f2) {
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctions.nativeSetCameraFocusPosition(this.mNativeEngine, f, f2);
            }
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setEncryptInfo(int i, String str) {
        int iNativeSetEncryptInfo;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setEncryptInfo failed.");
                iNativeSetEncryptInfo = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetEncryptInfo = NativeRTCVideoFunctions.nativeSetEncryptInfo(this.mNativeEngine, i, str);
            }
            return iNativeSetEncryptInfo;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public int setLocalStreamPriority(StreamIndex streamIndex, StreamPriority streamPriority) {
        LogUtil.d("RtcVideoImpl", "setLocalStreamPriority");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctionsEx.nativeSetLocalStreamPriority(this.mNativeEngine, streamIndex.value(), streamPriority.value());
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, setLocalStreamPriority failed.");
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setRemoteVideoMirrorType(RemoteStreamKey remoteStreamKey, RemoteMirrorType remoteMirrorType) {
        int iNativeSetRemoteVideoMirrorType;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setLocalVideoMirrorType failed.");
                iNativeSetRemoteVideoMirrorType = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetRemoteVideoMirrorType = NativeRTCVideoFunctions.nativeSetRemoteVideoMirrorType(this.mNativeEngine, remoteStreamKey.getRoomId(), remoteStreamKey.getUserId(), remoteStreamKey.getStreamIndex().value(), remoteMirrorType.value());
            }
            return iNativeSetRemoteVideoMirrorType;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setServerParams(String str, String str2) {
        int iNativeSetServerParams;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, sendBinaryMessage failed.");
                iNativeSetServerParams = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetServerParams = NativeRTCVideoFunctions.nativeSetServerParams(this.mNativeEngine, str, str2);
            }
            return iNativeSetServerParams;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVideoDecoderConfig(RemoteStreamKey remoteStreamKey, VideoDecoderConfig videoDecoderConfig) {
        int iNativeSetVideoDecoderConfig;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, SetVideoDecoderConfig failed.");
                iNativeSetVideoDecoderConfig = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetVideoDecoderConfig = NativeRTCVideoFunctions.nativeSetVideoDecoderConfig(this.mNativeEngine, remoteStreamKey.getRoomId(), remoteStreamKey.getUserId(), remoteStreamKey.getStreamIndex().value(), videoDecoderConfig.value());
            }
            return iNativeSetVideoDecoderConfig;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVideoDigitalZoomConfig(ZoomConfigType zoomConfigType, float f) {
        int iNativeSetVideoDigitalZoomConfig;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setVideoDigitalZoomConfig failed.");
                iNativeSetVideoDigitalZoomConfig = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetVideoDigitalZoomConfig = NativeRTCVideoFunctions.nativeSetVideoDigitalZoomConfig(this.mNativeEngine, zoomConfigType.value(), f);
            }
            return iNativeSetVideoDigitalZoomConfig;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVideoEncoderConfig(VideoEncoderConfig videoEncoderConfig, JSONObject jSONObject) {
        int iNativeSetVideoEncoderConfigV1;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setVideoResolutions failed.");
                iNativeSetVideoEncoderConfigV1 = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                if (jSONObject != null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                }
                iNativeSetVideoEncoderConfigV1 = NativeRTCVideoFunctions.nativeSetVideoEncoderConfigV1(this.mNativeEngine, new InternalVideoEncoderConfig(videoEncoderConfig), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
            return iNativeSetVideoEncoderConfigV1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVideoSourceType(StreamIndex streamIndex, VideoSourceType videoSourceType) {
        int iNativeSetVideoSourceTypeWithStreamId;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setVideoInputType failed.");
                iNativeSetVideoSourceTypeWithStreamId = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetVideoSourceTypeWithStreamId = NativeRTCVideoFunctions.nativeSetVideoSourceTypeWithStreamId(this.mNativeEngine, streamIndex.value(), videoSourceType.value());
            }
            return iNativeSetVideoSourceTypeWithStreamId;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startEchoTest(EchoTestConfig echoTestConfig, int i) {
        int iNativeStartEchoTest;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, startEchoTest failed.");
                iNativeStartEchoTest = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                LogUtil.d("RtcVideoImpl", "startEchoTest");
                iNativeStartEchoTest = NativeRTCVideoFunctions.nativeStartEchoTest(this.mNativeEngine, echoTestConfig, i);
            }
            return iNativeStartEchoTest;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startPushSingleStream(String str, PushSingleStreamParam pushSingleStreamParam) {
        int iNativeStartPushSingleStream;
        this.mJniReadLock.lock();
        try {
            LogUtil.d("RtcVideoImpl", "startPushSingleStream...");
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, startPushSingleStream failed.");
                iNativeStartPushSingleStream = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStartPushSingleStream = NativeRTCVideoFunctions.nativeStartPushSingleStream(this.mNativeEngine, str, pushSingleStreamParam.roomId, pushSingleStreamParam.userId, pushSingleStreamParam.url, pushSingleStreamParam.isScreen);
            }
            return iNativeStartPushSingleStream;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startScreenCapture(ScreenMediaType screenMediaType, Intent intent) {
        int iNativeStartScreenCapture;
        LogUtil.d("RtcVideoImpl", "StartScreenAudioCapture");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, StopScreenAudioCapture failed.");
                iNativeStartScreenCapture = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStartScreenCapture = NativeRTCVideoFunctions.nativeStartScreenCapture(this.mNativeEngine, screenMediaType.value(), intent);
            }
            return iNativeStartScreenCapture;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public int startVideoCapture(StreamIndex streamIndex, String str) {
        LogUtil.d("RtcVideoImpl", "startVideoCapture");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctionsEx.nativeStartVideoCapture(this.mNativeEngine, streamIndex.value(), str);
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, startVideoCapture failed.");
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int stopPushMixedStream(String str, MixedStreamPushTargetType mixedStreamPushTargetType) {
        int iNativeStopPushMixedStream;
        LogUtil.d("RtcVideoImpl", "stopPushMixedStream...");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, stopPushMixedStream failed.");
                iNativeStopPushMixedStream = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStopPushMixedStream = NativeRTCVideoFunctions.nativeStopPushMixedStream(this.mNativeEngine, str, mixedStreamPushTargetType.value());
            }
            return iNativeStopPushMixedStream;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public long takeLocalSnapshot(StreamIndex streamIndex, ISnapshotResultCallback iSnapshotResultCallback) {
        long jNativeTakeLocalSnapshot;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, takeLocalSnapshot failed.");
                jNativeTakeLocalSnapshot = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                jNativeTakeLocalSnapshot = NativeRTCVideoFunctions.nativeTakeLocalSnapshot(this.mNativeEngine, streamIndex.value(), iSnapshotResultCallback);
            }
            return jNativeTakeLocalSnapshot;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    public static boolean loadNativeLib(String str, String str2) {
        LogUtil.i("RtcVideoImpl", O.C("Loading library: ", str2));
        String strC = O.C("lib", str2, ".so");
        new StringBuilder();
        String strC2 = O.C(str, strC);
        RTCNativeLibraryLoader rTCNativeLibraryLoader = RTCEngine.mRtcNativeLibraryLoader;
        if (rTCNativeLibraryLoader != null) {
            return rTCNativeLibraryLoader.load(str2);
        }
        try {
            if (TextUtils.isEmpty(str)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str2);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_load_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_load(strC2);
            }
            LogUtil.i("RtcVideoImpl", O.C("loadNativeLib: Success Load ", str2));
            return true;
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.eng3.rtc", "lonatlib1", "java/lang/NullPointerException", ProfileManager.VERSION);
            LogUtil.e("RtcVideoImpl", O.C("loadNativeLib: Failed to load native library: ", str2), e);
            return false;
        } catch (SecurityException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.byt.eng.eng3.rtc", "lonatlib1", "java/lang/SecurityException", ProfileManager.VERSION);
            LogUtil.e("RtcVideoImpl", O.C("loadNativeLib: Failed to load native library: ", str2), e2);
            return false;
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.byt.eng.eng3.rtc", "lonatlib1", "java/lang/Exception", ProfileManager.VERSION);
            LogUtil.e("RtcVideoImpl", O.C("loadNativeLib: Failed to load native library: ", str2), e3);
            return false;
        } catch (UnsatisfiedLinkError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.byt.eng.eng3.rtc", "lonatlib1", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
            LogUtil.e("RtcVideoImpl", O.C("loadNativeLib: Failed to load native library: ", str2), e4);
            return false;
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int enableAlphaChannelVideoEncode(StreamIndex streamIndex, AlphaLayout alphaLayout) {
        int iValue;
        LogUtil.d("RtcVideoImpl", "enableAlphaChannelVideoEncode");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                if (alphaLayout == null) {
                    iValue = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
                } else {
                    iValue = NativeRTCVideoFunctions.nativeEnableAlphaChannelVideoEncode(this.mNativeEngine, streamIndex.value(), alphaLayout.value());
                }
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, enableAlphaChannelVideoEncode failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int feedback(List<ProblemFeedbackOption> list, ProblemFeedbackInfo problemFeedbackInfo) {
        int iNativeReportFeedback;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, SetRuntimeParameters failed.");
                iNativeReportFeedback = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                long j = 0;
                for (int i = 0; i < list.size(); i++) {
                    j |= list.get(i).value;
                }
                iNativeReportFeedback = NativeRTCVideoFunctions.nativeReportFeedback(this.mNativeEngine, j, problemFeedbackInfo);
            }
            return iNativeReportFeedback;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int pushClientMixedStreamExternalVideoFrame(String str, VideoFrameData videoFrameData) {
        int iValue;
        LogUtil.d("RtcVideoImpl", "pushExternalVideoFrame");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                if (videoFrameData == null) {
                    LogUtil.i("RtcVideoImpl", "pushClientMixedStreamExternalVideoFrame: videoFrame is null, drop frame.");
                    iValue = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
                } else {
                    iValue = ReturnStatus.fromId(NativeRTCVideoFunctions.nativePushClientMixedStreamExternalVideoFrame(this.mNativeEngine, str, videoFrameData)).value();
                }
            } else {
                LogUtil.e("RtcVideoImpl", "pushClientMixedStreamExternalVideoFrame: native engine is invalid, pushExternalVideoFrame failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int registerLocalVideoProcessor(IVideoProcessor iVideoProcessor, VideoPreprocessorConfig videoPreprocessorConfig) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, registerLocalVideoProcessor failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                if (videoPreprocessorConfig == null) {
                    videoPreprocessorConfig = new VideoPreprocessorConfig();
                }
                RTCVideoProcessor rTCVideoProcessor = this.mRtcVideoPreprocessor;
                if (rTCVideoProcessor == null) {
                    iValue = ReturnStatus.RETURN_STATUS_WRONG_STATE.value();
                } else {
                    VideoPixelFormat videoPixelFormat = videoPreprocessorConfig.requiredPixelFormat;
                    VideoBufferType videoBufferType = videoPreprocessorConfig.requiredBufferType;
                    if (iVideoProcessor == null) {
                        rTCVideoProcessor = null;
                    }
                    int iNativeRegisterLocalVideoProcessor = NativeRTCVideoFunctions.nativeRegisterLocalVideoProcessor(this.mNativeEngine, rTCVideoProcessor, videoBufferType.value(), videoPixelFormat.value());
                    if (iNativeRegisterLocalVideoProcessor == 0) {
                        this.mRtcVideoPreprocessor.registerLocalVideoProcessor(iVideoProcessor);
                    }
                    return iNativeRegisterLocalVideoProcessor;
                }
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setAudioAlignmentProperty(RemoteStreamKey remoteStreamKey, AudioAlignmentMode audioAlignmentMode) {
        int iNativeSetAudioAlignmentProperty;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setAudioAlignmentProperty failed.");
                iNativeSetAudioAlignmentProperty = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (remoteStreamKey == null) {
                LogUtil.e("RtcVideoImpl", "setAudioAlignmentProperty: streamKey is null");
                iNativeSetAudioAlignmentProperty = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                iNativeSetAudioAlignmentProperty = NativeRTCVideoFunctions.nativeSetAudioAlignmentProperty(this.mNativeEngine, remoteStreamKey.getRoomId(), remoteStreamKey.getUserId(), remoteStreamKey.getStreamIndex().value(), audioAlignmentMode.value());
            }
            return iNativeSetAudioAlignmentProperty;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public int setAudioEncodeConfig(StreamIndex streamIndex, AudioEncodeConfig audioEncodeConfig) {
        int iNativeSetAudioEncodeConfig;
        LogUtil.d("RtcVideoImpl", "SetAudioEncodeConfig");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, SetAudioEncodeConfig failed.");
                iNativeSetAudioEncodeConfig = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetAudioEncodeConfig = NativeRTCVideoFunctionsEx.nativeSetAudioEncodeConfig(this.mNativeEngine, streamIndex.value(), audioEncodeConfig.codecType, audioEncodeConfig.encMode, audioEncodeConfig.channelNum, audioEncodeConfig.encBitrate, audioEncodeConfig.useDtx, audioEncodeConfig.useInbandfec, audioEncodeConfig.sampleRate, audioEncodeConfig.packetSize);
            }
            return iNativeSetAudioEncodeConfig;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setCaptureVolume(StreamIndex streamIndex, int i) {
        int iNativeSetCaptureVolume;
        LogUtil.d("RtcVideoImpl", "setCaptureVolume");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setCaptureVolume failed.");
                iNativeSetCaptureVolume = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetCaptureVolume = NativeRTCVideoFunctions.nativeSetCaptureVolume(this.mNativeEngine, i, streamIndex.value());
            }
            return iNativeSetCaptureVolume;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setEarMonitorMode(EarMonitorMode earMonitorMode, int i) {
        int iNativeSetEarMonitorMode2;
        LogUtil.d("RtcVideoImpl", "setEarMonitorMode");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setEarMonitorMode failed.");
                iNativeSetEarMonitorMode2 = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetEarMonitorMode2 = NativeRTCVideoFunctions.nativeSetEarMonitorMode2(this.mNativeEngine, earMonitorMode.value(), i);
            }
            return iNativeSetEarMonitorMode2;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setLocalSimulcastMode(VideoSimulcastMode videoSimulcastMode, VideoEncoderConfig[] videoEncoderConfigArr) {
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setVideoEncoderConfig failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (videoEncoderConfigArr != null && videoSimulcastMode != null) {
                ArrayList arrayList = new ArrayList();
                int length = videoEncoderConfigArr.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        VideoEncoderConfig videoEncoderConfig = videoEncoderConfigArr[i];
                        if (!videoEncoderConfig.isValid()) {
                            LogUtil.e("RtcVideoImpl", "setVideoEncoderConfig with illegal params");
                            iValue = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
                            break;
                        }
                        arrayList.add(new InternalVideoEncoderConfig(videoEncoderConfig));
                        i++;
                    } else {
                        iValue = NativeRTCVideoFunctions.nativeSetLocalSimulcastModeV1(this.mNativeEngine, videoSimulcastMode.value(), arrayList);
                        break;
                    }
                }
            } else {
                iValue = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setLocalVideoCanvas(StreamIndex streamIndex, VideoCanvas videoCanvas) {
        int iNativeSetLocalVideoCanvas;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setLocalVideoCanvas failed.");
                iNativeSetLocalVideoCanvas = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                if (videoCanvas == null) {
                    videoCanvas = new VideoCanvas();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setLocalVideoCanvas, renderView: ");
                sb.append(videoCanvas.renderView);
                LogUtil.e("RtcVideoImpl", StringBuilderCache.release(sb));
                iNativeSetLocalVideoCanvas = NativeRTCVideoFunctions.nativeSetLocalVideoCanvas(this.mNativeEngine, streamIndex.value(), videoCanvas.renderView, videoCanvas.renderSurface, videoCanvas.renderMode, videoCanvas.backgroundColor);
            }
            return iNativeSetLocalVideoCanvas;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setRemoteAudioPlaybackVolume(RemoteStreamKey remoteStreamKey, int i) {
        LogUtil.d("RtcVideoImpl", "setRemoteAudioPlaybackVolume");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                if (remoteStreamKey.getRoomId() == null) {
                    LogUtil.e("RtcVideoImpl", "setRemoteAudioPlaybackVolume: roomId is null adjust failed");
                    return ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
                }
                if (remoteStreamKey.getUserId() == null) {
                    LogUtil.e("RtcVideoImpl", "setRemoteAudioPlaybackVolume: uid is null adjust failed");
                    return ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
                }
                return NativeRTCVideoFunctions.nativeSetRemoteAudioPlaybackVolume(this.mNativeEngine, remoteStreamKey.getRoomId(), remoteStreamKey.getUserId(), remoteStreamKey.getStreamIndex().value(), i);
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, setRemoteAudioPlaybackVolume failed.");
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004d A[Catch: all -> 0x005e, TRY_LEAVE, TryCatch #0 {all -> 0x005e, blocks: (B:4:0x0009, B:6:0x000f, B:8:0x0015, B:10:0x0023, B:11:0x0028, B:12:0x004d), top: B:18:0x0009 }] */
    @Override // com.ss.bytertc.engine.RTCEngine
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int setRemoteVideoCanvas(com.ss.bytertc.engine.data.RemoteStreamKey r12, com.ss.bytertc.engine.VideoCanvas r13) {
        /*
            r11 = this;
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r11.mJniReadLock
            r0.lock()
            java.lang.String r1 = "RtcVideoImpl"
            if (r12 == 0) goto L4d
            boolean r0 = r12.hasNullProperty()     // Catch: java.lang.Throwable -> L5e
            if (r0 != 0) goto L4d
            boolean r0 = r11.engineInvalid()     // Catch: java.lang.Throwable -> L5e
            if (r0 == 0) goto L21
            java.lang.String r0 = "native engine is invalid, setRemoteVideoCanvas failed."
            com.ss.bytertc.engine.utils.LogUtil.e(r1, r0)     // Catch: java.lang.Throwable -> L5e
            com.ss.bytertc.engine.data.ReturnStatus r0 = com.ss.bytertc.engine.data.ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID     // Catch: java.lang.Throwable -> L5e
            int r1 = r0.value()     // Catch: java.lang.Throwable -> L5e
            goto L58
        L21:
            if (r13 != 0) goto L28
            com.ss.bytertc.engine.VideoCanvas r13 = new com.ss.bytertc.engine.VideoCanvas     // Catch: java.lang.Throwable -> L5e
            r13.<init>()     // Catch: java.lang.Throwable -> L5e
        L28:
            long r1 = r11.mNativeEngine     // Catch: java.lang.Throwable -> L5e
            java.lang.String r3 = r12.getRoomId()     // Catch: java.lang.Throwable -> L5e
            java.lang.String r4 = r12.getUserId()     // Catch: java.lang.Throwable -> L5e
            com.ss.bytertc.engine.data.StreamIndex r0 = r12.getStreamIndex()     // Catch: java.lang.Throwable -> L5e
            int r5 = r0.value()     // Catch: java.lang.Throwable -> L5e
            android.view.View r6 = r13.renderView     // Catch: java.lang.Throwable -> L5e
            android.view.Surface r7 = r13.renderSurface     // Catch: java.lang.Throwable -> L5e
            int r8 = r13.renderMode     // Catch: java.lang.Throwable -> L5e
            int r9 = r13.backgroundColor     // Catch: java.lang.Throwable -> L5e
            com.ss.bytertc.engine.data.VideoRotation r0 = r13.renderRotation     // Catch: java.lang.Throwable -> L5e
            int r10 = r0.value()     // Catch: java.lang.Throwable -> L5e
            int r1 = com.ss.bytertc.engine.NativeRTCVideoFunctions.nativeSetRemoteVideoCanvas(r1, r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L5e
            goto L58
        L4d:
            java.lang.String r0 = "EventType: setupRemoteVideo stream_key has null property"
            com.ss.bytertc.engine.utils.LogUtil.i(r1, r0)     // Catch: java.lang.Throwable -> L5e
            com.ss.bytertc.engine.data.ReturnStatus r0 = com.ss.bytertc.engine.data.ReturnStatus.RETURN_STATUS_PARAMETER_ERR     // Catch: java.lang.Throwable -> L5e
            int r1 = r0.value()     // Catch: java.lang.Throwable -> L5e
        L58:
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r11.mJniReadLock
            r0.unlock()
            return r1
        L5e:
            r1 = move-exception
            java.util.concurrent.locks.ReentrantReadWriteLock$ReadLock r0 = r11.mJniReadLock
            r0.unlock()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.bytertc.engine.engineimpl.RTCEngineImpl.setRemoteVideoCanvas(com.ss.bytertc.engine.data.RemoteStreamKey, com.ss.bytertc.engine.VideoCanvas):int");
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setRemoteVideoSuperResolution(RemoteStreamKey remoteStreamKey, VideoSuperResolutionMode videoSuperResolutionMode) {
        int iNativeSetRemoteVideoSuperResolution;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteVideoSuperResolution: ");
        sb.append(remoteStreamKey.toString());
        sb.append(" ");
        sb.append(videoSuperResolutionMode.toString());
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setRemoteVideoSuperResolution failed.");
                iNativeSetRemoteVideoSuperResolution = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSetRemoteVideoSuperResolution = NativeRTCVideoFunctions.nativeSetRemoteVideoSuperResolution(this.mNativeEngine, remoteStreamKey.getRoomId(), remoteStreamKey.getUserId(), remoteStreamKey.getStreamIndex().value(), videoSuperResolutionMode.value());
            }
            return iNativeSetRemoteVideoSuperResolution;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public int setVideoCaptureConfig(StreamIndex streamIndex, VideoCaptureConfig videoCaptureConfig) {
        LogUtil.d("RtcVideoImpl", "setVideoCaptureConfig");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctionsEx.nativeSetVideoCaptureConfig(this.mNativeEngine, streamIndex.value(), new InternalVideoCaptureConfig(videoCaptureConfig.capturePreference.getValue(), videoCaptureConfig.width, videoCaptureConfig.height, videoCaptureConfig.frameRate));
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, setVideoCaptureConfig failed.");
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public int setVideoEncoderConfig(StreamIndex streamIndex, List<VideoEncoderConfig> list) {
        int iNativeSetVideoEncoderConfig;
        this.mJniReadLock.lock();
        if (list == null) {
            try {
                list = new ArrayList<>();
            } finally {
                this.mJniReadLock.unlock();
            }
        }
        if (engineInvalid()) {
            LogUtil.e("RtcVideoImpl", "native engine is invalid, setVideoResolutions failed.");
            iNativeSetVideoEncoderConfig = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
        } else {
            ArrayList arrayList = new ArrayList();
            Iterator<VideoEncoderConfig> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    VideoEncoderConfig next = it.next();
                    if (streamIndex == StreamIndex.STREAM_INDEX_MAIN && !next.isValid()) {
                        LogUtil.e("RtcVideoImpl", "setVideoResolutions with illegal params");
                        iNativeSetVideoEncoderConfig = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
                        break;
                    }
                    arrayList.add(new InternalVideoEncoderConfig(next));
                } else {
                    iNativeSetVideoEncoderConfig = NativeRTCVideoFunctionsEx.nativeSetVideoEncoderConfig(this.mNativeEngine, streamIndex.value(), arrayList);
                    break;
                }
            }
        }
        return iNativeSetVideoEncoderConfig;
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public int setVideoSource(StreamIndex streamIndex, InternalVideoSourceConfig internalVideoSourceConfig) {
        LogUtil.d("RtcVideoImpl", "setVideoSource");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                return NativeRTCVideoFunctionsEx.nativeSetVideoSource(this.mNativeEngine, streamIndex.value(), internalVideoSourceConfig.getVideoSourceType(), internalVideoSourceConfig.getVideoSourceCategory());
            }
            LogUtil.e("RtcVideoImpl", "native engine is invalid, setVideoSource failed.");
            this.mJniReadLock.unlock();
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startChorusCacheSync(ChorusCacheSyncConfig chorusCacheSyncConfig, IChorusCacheSyncObserver iChorusCacheSyncObserver) {
        int iNativeStartChorusCacheSync;
        this.mJniReadLock.lock();
        if (iChorusCacheSyncObserver != null) {
            try {
                this.mChorusObserver.setUserObserver(iChorusCacheSyncObserver);
            } finally {
                this.mJniReadLock.unlock();
            }
        }
        LogUtil.d("RtcVideoImpl", "startChorusCacheSync...");
        if (chorusCacheSyncConfig == null) {
            LogUtil.d("RtcVideoImpl", "startChorusCacheSync...chorusConfig is null, no effect, please check.");
            iNativeStartChorusCacheSync = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
        } else if (engineInvalid()) {
            LogUtil.e("RtcVideoImpl", "native engine is invalid, startChorusCacheSync failed.");
            iNativeStartChorusCacheSync = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
        } else {
            iNativeStartChorusCacheSync = NativeRTCVideoFunctions.nativeStartChorusCacheSync(this.mNativeEngine, chorusCacheSyncConfig, this.mChorusObserver);
        }
        return iNativeStartChorusCacheSync;
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public long takeRemoteSnapshot(RemoteStreamKey remoteStreamKey, ISnapshotResultCallback iSnapshotResultCallback) {
        long jNativeTakeRemoteSnapshot;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, takeRemoteSnapshot failed.");
                jNativeTakeRemoteSnapshot = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                if (remoteStreamKey == null) {
                    LogUtil.e("RtcVideoImpl", "EventType: setupRemoteRenderInternal, streamKey is null");
                } else if (remoteStreamKey.getStreamIndex() == null) {
                    LogUtil.e("RtcVideoImpl", "EventType: setupRemoteRenderInternal, streamIndex is null");
                } else {
                    jNativeTakeRemoteSnapshot = NativeRTCVideoFunctions.nativeTakeRemoteSnapshot(this.mNativeEngine, remoteStreamKey.getRoomId(), remoteStreamKey.getUserId(), remoteStreamKey.getStreamIndex().value(), iSnapshotResultCallback);
                }
                return -1L;
            }
            return jNativeTakeRemoteSnapshot;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int updateRemoteStreamVideoCanvas(RemoteStreamKey remoteStreamKey, RemoteVideoRenderConfig remoteVideoRenderConfig) {
        int iNativeUpdateRemoteVideoCanvas;
        this.mJniReadLock.lock();
        try {
            if (remoteStreamKey == null) {
                LogUtil.e("RtcVideoImpl", "EventType: updateRemoteStreamVideoCanvas, streamKey is null");
                iNativeUpdateRemoteVideoCanvas = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else if (remoteStreamKey.hasNullProperty()) {
                LogUtil.e("RtcVideoImpl", "EventType: updateRemoteStreamVideoCanvas, hasNullProperty");
                iNativeUpdateRemoteVideoCanvas = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, updateRemoteStreamVideoCanvas failed.");
                iNativeUpdateRemoteVideoCanvas = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeUpdateRemoteVideoCanvas = NativeRTCVideoFunctions.nativeUpdateRemoteVideoCanvas(this.mNativeEngine, remoteStreamKey.getRoomId(), remoteStreamKey.getUserId(), remoteStreamKey.getStreamIndex().value(), remoteVideoRenderConfig.renderMode, remoteVideoRenderConfig.backgroundColor, remoteVideoRenderConfig.renderRotation.value());
            }
            return iNativeUpdateRemoteVideoCanvas;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public IGameRoom createGameRoom(String str, GameRoomConfig gameRoomConfig) {
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, createGameRoom failed.");
            } else {
                if (str == null) {
                    str = "";
                }
                Map<String, GameRoomImpl> map = this.mGameRoomMap;
                if (map != null && map.containsKey(str)) {
                    if (this.mGameRoomMap.get(str).getNativeHandle() == 0) {
                        this.mGameRoomMap.get(str);
                        this.mGameRoomMap.remove(str);
                    } else {
                        return this.mGameRoomMap.get(str);
                    }
                }
                long jNativeCreateGameRoom = NativeRTCVideoFunctions.nativeCreateGameRoom(this.mNativeEngine, str, gameRoomConfig);
                if (jNativeCreateGameRoom == 0) {
                    LogUtil.e("RtcVideoImpl", "createRoom failed, native room is invalid");
                } else {
                    GameRoomImpl gameRoomImpl = new GameRoomImpl(str, jNativeCreateGameRoom);
                    if (this.mGameRoomMap == null) {
                        this.mGameRoomMap = new HashMap();
                    }
                    this.mGameRoomMap.put(str, gameRoomImpl);
                    return gameRoomImpl;
                }
            }
            return null;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngineEx
    public int pushExternalVideoFrame(StreamIndex streamIndex, VideoFrameData videoFrameData) {
        int iValue;
        LogUtil.d("RtcVideoImpl", "pushExternalVideoFrame");
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                if (videoFrameData == null) {
                    LogUtil.i("RtcVideoImpl", "pushExternalVideoFrame: videoFrame is null, drop frame.");
                    iValue = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
                } else {
                    iValue = ReturnStatus.fromId(NativeRTCVideoFunctionsEx.nativePushExternalVideoFrame(this.mNativeEngine, streamIndex.value(), videoFrameData)).value();
                }
            } else {
                LogUtil.e("RtcVideoImpl", "pushExternalVideoFrame: native engine is invalid, pushExternalVideoFrame failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int updateRemoteStreamVideoCanvas(RemoteStreamKey remoteStreamKey, int i, int i2) {
        RemoteVideoRenderConfig remoteVideoRenderConfig = new RemoteVideoRenderConfig();
        remoteVideoRenderConfig.renderMode = i;
        remoteVideoRenderConfig.backgroundColor = i2;
        return updateRemoteStreamVideoCanvas(remoteStreamKey, remoteVideoRenderConfig);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(LogUtil.LogLevel logLevel, String str, Throwable th) {
        IRTCEngineEventHandler rtcEngineHandler = getRtcEngineHandler();
        if (rtcEngineHandler != null) {
            try {
                rtcEngineHandler.onLoggerMessage(logLevel, str, th);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.byt.eng.eng3.rtc", "lam22", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int sendSEIMessage(StreamIndex streamIndex, byte[] bArr, int i) {
        int iNativeSendSEIMessage;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, registerMetadataObserver failed.");
                iNativeSendSEIMessage = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSendSEIMessage = NativeRTCVideoFunctions.nativeSendSEIMessage(this.mNativeEngine, streamIndex.value(), bArr, i);
            }
            return iNativeSendSEIMessage;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public long sendUserBinaryMessageOutsideRoom(String str, byte[] bArr, MessageConfig messageConfig) {
        long jNativeSendUserBinaryMessageOutsideRoom;
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, sendBinaryMessage failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (str == null) {
                LogUtil.e("RtcVideoImpl", "sendUserBinaryMessageOutsideRoom: uid is null send failed");
                iValue = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                jNativeSendUserBinaryMessageOutsideRoom = NativeRTCVideoFunctions.nativeSendUserBinaryMessageOutsideRoom(this.mNativeEngine, str, bArr, messageConfig.value());
                return jNativeSendUserBinaryMessageOutsideRoom;
            }
            jNativeSendUserBinaryMessageOutsideRoom = iValue;
            return jNativeSendUserBinaryMessageOutsideRoom;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public long sendUserMessageOutsideRoom(String str, String str2, MessageConfig messageConfig) {
        long jNativeSendUserMessageOutsideRoom;
        int iValue;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, sendBinaryMessage failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (str == null) {
                LogUtil.e("RtcVideoImpl", "sendUserMessageOutsideRoom: uid is null send failed");
                iValue = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                jNativeSendUserMessageOutsideRoom = NativeRTCVideoFunctions.nativeSendUserMessageOutsideRoom(this.mNativeEngine, str, str2, messageConfig.value());
                return jNativeSendUserMessageOutsideRoom;
            }
            jNativeSendUserMessageOutsideRoom = iValue;
            return jNativeSendUserMessageOutsideRoom;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int updateLocalVideoCanvas(StreamIndex streamIndex, int i, int i2) {
        int iNativeUpdateLocalVideoCanvas;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, updateLocalVideoCanvas failed.");
                iNativeUpdateLocalVideoCanvas = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeUpdateLocalVideoCanvas = NativeRTCVideoFunctions.nativeUpdateLocalVideoCanvas(this.mNativeEngine, streamIndex.value(), i, i2);
            }
            return iNativeUpdateLocalVideoCanvas;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    private void reportAndThrowError(String str, String str2, int i) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event_key", "rtc_error");
            jSONObject.put("rtc_app_id", str);
            jSONObject.put("device_id", mDeviceId);
            jSONObject.put("error_code", i);
            jSONObject.put("message", str2);
            jSONObject.put("timestamp", System.currentTimeMillis());
            jSONObject.put("rtc_timestamp", System.currentTimeMillis());
            jSONObject.put("os", "android");
            jSONObject.put("product_line", "rtc");
            jSONObject.put("report_version", 5);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.eng3.rtc", "randthr2er", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        IRTCEngineEventHandler iRTCEngineEventHandler = this.mRtcEngineHandler;
        if (iRTCEngineEventHandler != null) {
            iRTCEngineEventHandler.onLogReport("live_webrtc_monitor_log", jSONObject);
            this.mRtcEngineHandler.onError(i);
        }
        LogUtil.e("RtcVideoImpl", str2);
        throw new IllegalStateException(O.C("Create engine failed ", str2));
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int pushExternalEncodedVideoFrame(StreamIndex streamIndex, int i, RTCEncodedVideoFrame rTCEncodedVideoFrame) {
        int iNativePushExternalEncodedVideoFrame;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, PushExternalEncodedVideoFrame failed.");
                iNativePushExternalEncodedVideoFrame = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativePushExternalEncodedVideoFrame = NativeRTCVideoFunctions.nativePushExternalEncodedVideoFrame(this.mNativeEngine, streamIndex.value(), i, rTCEncodedVideoFrame.buffer, rTCEncodedVideoFrame.timestampUs, rTCEncodedVideoFrame.timestampDtsUs, rTCEncodedVideoFrame.width, rTCEncodedVideoFrame.height, rTCEncodedVideoFrame.videoCodecType.value(), rTCEncodedVideoFrame.videoPictureType.value(), rTCEncodedVideoFrame.videoRotation.value());
            }
            return iNativePushExternalEncodedVideoFrame;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setLocalVideoSink(StreamIndex streamIndex, IVideoSink iVideoSink, int i) {
        VideoSinkAdapter videoSinkAdapter;
        int iNativeSetLocalVideoSink;
        this.mJniReadLock.lock();
        try {
            if (streamIndex == null) {
                LogUtil.e("RtcVideoImpl", "EventType: setLocalVideoSink, streamIndex is null");
                iNativeSetLocalVideoSink = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setLocalVideoSink failed.");
                iNativeSetLocalVideoSink = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                if (iVideoSink == null) {
                    videoSinkAdapter = null;
                } else {
                    videoSinkAdapter = new VideoSinkAdapter(iVideoSink);
                }
                iNativeSetLocalVideoSink = NativeRTCVideoFunctions.nativeSetLocalVideoSink(this.mNativeEngine, streamIndex.value(), videoSinkAdapter, i);
            }
            return iNativeSetLocalVideoSink;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setRemoteUserPriority(String str, String str2, RemoteUserPriority remoteUserPriority) {
        int iNativeSetRemoteUserPriority;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteUserPriority: uid: ");
        sb.append(str2);
        sb.append(", priority: ");
        sb.append(remoteUserPriority);
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setRemoteUserPriority failed.");
                iNativeSetRemoteUserPriority = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (str2 == null) {
                LogUtil.e("RtcVideoImpl", "setRemoteUserPriority: uid is null set failed");
                iNativeSetRemoteUserPriority = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                iNativeSetRemoteUserPriority = NativeRTCVideoFunctions.nativeSetRemoteUserPriority(this.mNativeEngine, str, str2, remoteUserPriority.value());
            }
            return iNativeSetRemoteUserPriority;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setRemoteVideoSink(RemoteStreamKey remoteStreamKey, IVideoSink iVideoSink, int i) {
        VideoSinkAdapter videoSinkAdapter;
        int iNativeSetRemoteVideoSink;
        this.mJniReadLock.lock();
        try {
            if (remoteStreamKey == null) {
                LogUtil.e("RtcVideoImpl", "EventType: setupRemoteRenderInternal, streamKey is null");
                iNativeSetRemoteVideoSink = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else if (remoteStreamKey.getStreamIndex() == null) {
                LogUtil.e("RtcVideoImpl", "EventType: setupRemoteRenderInternal, streamIndex is null");
                iNativeSetRemoteVideoSink = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setRemoteVideoSink failed.");
                iNativeSetRemoteVideoSink = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                String roomId = remoteStreamKey.getRoomId();
                if (iVideoSink != null) {
                    videoSinkAdapter = new VideoSinkAdapter(iVideoSink);
                } else {
                    videoSinkAdapter = null;
                }
                iNativeSetRemoteVideoSink = NativeRTCVideoFunctions.nativeSetRemoteVideoSink(this.mNativeEngine, roomId, remoteStreamKey.getUserId(), remoteStreamKey.getStreamIndex().value(), videoSinkAdapter, i);
            }
            return iNativeSetRemoteVideoSink;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setVideoWatermark(StreamIndex streamIndex, String str, RTCWatermarkConfig rTCWatermarkConfig) {
        int iValue;
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        this.mJniReadLock.lock();
        try {
            if (!engineInvalid() && this.mState != State.DESTORY) {
                ByteWatermark byteWatermark = rTCWatermarkConfig.positionInLandscapeMode;
                float f8 = 0.0f;
                if (byteWatermark != null) {
                    f = byteWatermark.x;
                    f2 = byteWatermark.y;
                    f3 = byteWatermark.width;
                    f4 = byteWatermark.height;
                } else {
                    f = 0.0f;
                    f2 = 0.0f;
                    f3 = 0.0f;
                    f4 = 0.0f;
                }
                ByteWatermark byteWatermark2 = rTCWatermarkConfig.positionInPortraitMode;
                if (byteWatermark2 != null) {
                    f8 = byteWatermark2.x;
                    f5 = byteWatermark2.y;
                    f6 = byteWatermark2.width;
                    f7 = byteWatermark2.height;
                } else {
                    f5 = 0.0f;
                    f6 = 0.0f;
                    f7 = 0.0f;
                }
                iValue = NativeRTCVideoFunctions.nativeSetVideoWatermark(this.mNativeEngine, streamIndex.value(), str, rTCWatermarkConfig.visibleInPreview, f, f2, f3, f4, f8, f5, f6, f7);
            } else {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, muteAudioPlayback failed.");
                iValue = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            }
            return iValue;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startClientMixedStream(String str, MixedStreamConfig mixedStreamConfig, ClientMixedStreamConfig clientMixedStreamConfig) {
        this.mJniReadLock.lock();
        try {
            LogUtil.d("RtcVideoImpl", "startClientMixedStream...");
            if (mixedStreamConfig != null && clientMixedStreamConfig != null) {
                if (engineInvalid()) {
                    LogUtil.e("RtcVideoImpl", "native engine is invalid, startClientMixedStream failed.");
                } else {
                    this.mEnableTranscode = true;
                    if (mixedStreamConfig.getTranscodeMessage() != null) {
                        LogUtil.d("RtcVideoImpl", "startClientMixedStream...");
                        return NativeRTCVideoFunctions.nativeStartClientMixedStream(this.mNativeEngine, str, mixedStreamConfig, clientMixedStreamConfig);
                    }
                }
            } else {
                LogUtil.d("RtcVideoImpl", "startClientMixedStream...liveTranscode is null, no effect, please check.");
            }
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startFileRecording(StreamIndex streamIndex, RecordingConfig recordingConfig, RecordingType recordingType) {
        int iNativeStartFileRecording;
        LogUtil.d("RtcVideoImpl", "startFileRecording");
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, startFileRecording failed.");
                iNativeStartFileRecording = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStartFileRecording = NativeRTCVideoFunctions.nativeStartFileRecording(this.mNativeEngine, streamIndex.value(), recordingConfig.dirPath, recordingConfig.recordingFileType.value(), recordingType.value());
            }
            return iNativeStartFileRecording;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startPushMixedStream(String str, MixedStreamPushTargetConfig mixedStreamPushTargetConfig, MixedStreamConfig mixedStreamConfig) {
        this.mJniReadLock.lock();
        try {
            LogUtil.d("RtcVideoImpl", "startPushMixedStream...");
            if (mixedStreamConfig == null) {
                LogUtil.d("RtcVideoImpl", "startPushMixedStream...liveTranscode is null, no effect, please check.");
            } else if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, startPushMixedStream failed.");
            } else {
                this.mEnableTranscode = true;
                if (mixedStreamConfig.getTranscodeMessage() != null) {
                    LogUtil.d("RtcVideoImpl", "startPushMixedStream...");
                    return NativeRTCVideoFunctions.nativeStartPushMixedStream(this.mNativeEngine, str, mixedStreamPushTargetConfig, mixedStreamConfig);
                }
            }
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int updateClientMixedStream(String str, MixedStreamConfig mixedStreamConfig, ClientMixedStreamConfig clientMixedStreamConfig) {
        this.mJniReadLock.lock();
        try {
            LogUtil.d("RtcVideoImpl", "updateClientMixedStream...");
            if (mixedStreamConfig != null && clientMixedStreamConfig != null) {
                if (engineInvalid()) {
                    LogUtil.e("RtcVideoImpl", "native engine is invalid, updateClientMixedStream failed.");
                } else if (mixedStreamConfig.getTranscodeMessage() != null) {
                    LogUtil.d("RtcVideoImpl", "updateClientMixedStream...");
                    return NativeRTCVideoFunctions.nativeUpdateClientMixedStream(this.mNativeEngine, str, mixedStreamConfig, clientMixedStreamConfig);
                }
            } else {
                LogUtil.d("RtcVideoImpl", "updateClientMixedStream...mLiveTranscoding is null, no effect, please check.");
            }
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int updatePushMixedStream(String str, MixedStreamPushTargetConfig mixedStreamPushTargetConfig, MixedStreamConfig mixedStreamConfig) {
        this.mJniReadLock.lock();
        try {
            LogUtil.d("RtcVideoImpl", "updatePushMixedStream...");
            if (mixedStreamConfig == null) {
                LogUtil.d("RtcVideoImpl", "updatePushMixedStream...mLiveTranscoding is null, no effect, please check.");
            } else if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, updatePushMixedStream failed.");
            } else if (mixedStreamConfig.getTranscodeMessage() != null) {
                LogUtil.d("RtcVideoImpl", "updatePushMixedStream...");
                return NativeRTCVideoFunctions.nativeUpdatePushMixedStream(this.mNativeEngine, str, mixedStreamPushTargetConfig, mixedStreamConfig);
            }
            return -1;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setLocalVideoSink(StreamIndex streamIndex, IVideoSink iVideoSink, LocalVideoSinkConfig localVideoSinkConfig) {
        VideoSinkAdapter videoSinkAdapter;
        int iNativesetLocalVideoSink;
        this.mJniReadLock.lock();
        try {
            if (streamIndex == null) {
                LogUtil.e("RtcVideoImpl", "EventType: setLocalVideoSink, streamIndex is null");
                iNativesetLocalVideoSink = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setLocalVideoSink failed.");
                iNativesetLocalVideoSink = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (localVideoSinkConfig.pixelFormat.value() != VideoPixelFormat.I420.value() && localVideoSinkConfig.pixelFormat.value() != VideoPixelFormat.RGBA.value() && localVideoSinkConfig.pixelFormat.value() != VideoPixelFormat.UNKNOWN.value()) {
                iNativesetLocalVideoSink = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                if (iVideoSink == null) {
                    videoSinkAdapter = null;
                } else {
                    videoSinkAdapter = new VideoSinkAdapter(iVideoSink);
                }
                iNativesetLocalVideoSink = NativeRTCVideoFunctions.nativesetLocalVideoSink(this.mNativeEngine, streamIndex.value(), videoSinkAdapter, localVideoSinkConfig.pixelFormat.value(), localVideoSinkConfig.position.getValue());
            }
            return iNativesetLocalVideoSink;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int setRemoteVideoSink(RemoteStreamKey remoteStreamKey, IVideoSink iVideoSink, RemoteVideoSinkConfig remoteVideoSinkConfig) {
        VideoSinkAdapter videoSinkAdapter;
        int iNativesetRemoteVideoSink;
        this.mJniReadLock.lock();
        try {
            if (remoteStreamKey == null) {
                LogUtil.e("RtcVideoImpl", "EventType: setupRemoteRenderInternal, streamKey is null");
                iNativesetRemoteVideoSink = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else if (remoteStreamKey.getStreamIndex() == null) {
                LogUtil.e("RtcVideoImpl", "EventType: setupRemoteRenderInternal, streamIndex is null");
                iNativesetRemoteVideoSink = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, setRemoteVideoSink failed.");
                iNativesetRemoteVideoSink = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else if (remoteVideoSinkConfig.pixelFormat.value() != VideoPixelFormat.I420.value() && remoteVideoSinkConfig.pixelFormat.value() != VideoPixelFormat.RGBA.value() && remoteVideoSinkConfig.pixelFormat.value() != VideoPixelFormat.UNKNOWN.value()) {
                iNativesetRemoteVideoSink = ReturnStatus.RETURN_STATUS_PARAMETER_ERR.value();
            } else {
                String roomId = remoteStreamKey.getRoomId();
                if (iVideoSink != null) {
                    videoSinkAdapter = new VideoSinkAdapter(iVideoSink);
                } else {
                    videoSinkAdapter = null;
                }
                iNativesetRemoteVideoSink = NativeRTCVideoFunctions.nativesetRemoteVideoSink(this.mNativeEngine, roomId, remoteStreamKey.getUserId(), remoteStreamKey.getStreamIndex().value(), videoSinkAdapter, remoteVideoSinkConfig.pixelFormat.value(), remoteVideoSinkConfig.position.getValue(), remoteVideoSinkConfig.applyRotation.getValue(), remoteVideoSinkConfig.mirrorType.getValue());
            }
            return iNativesetRemoteVideoSink;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int startNetworkDetection(boolean z, int i, boolean z2, int i2) {
        int iNativeStartNetworkProbe;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, sendCustomMessage failed.");
                iNativeStartNetworkProbe = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeStartNetworkProbe = NativeRTCVideoFunctions.nativeStartNetworkProbe(this.mNativeEngine, z, i, z2, i2);
            }
            return iNativeStartNetworkProbe;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    @Override // com.ss.bytertc.engine.RTCEngine
    public int sendSEIMessage(StreamIndex streamIndex, byte[] bArr, int i, SEICountPerFrame sEICountPerFrame) {
        int iNativeSendMultiSEIMessagePerVideoFrame;
        this.mJniReadLock.lock();
        try {
            if (engineInvalid()) {
                LogUtil.e("RtcVideoImpl", "native engine is invalid, registerMetadataObserver failed.");
                iNativeSendMultiSEIMessagePerVideoFrame = ReturnStatus.RETURN_STATUS_NATIVE_IN_VALID.value();
            } else {
                iNativeSendMultiSEIMessagePerVideoFrame = NativeRTCVideoFunctions.nativeSendMultiSEIMessagePerVideoFrame(this.mNativeEngine, streamIndex.value(), bArr, i, sEICountPerFrame.value());
            }
            return iNativeSendMultiSEIMessagePerVideoFrame;
        } finally {
            this.mJniReadLock.unlock();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [com.ss.bytertc.engine.RTCEngineEx, com.ss.bytertc.engine.engineimpl.RTCEngineImpl] */
    /* JADX WARN: Type inference failed for: r11v4, types: [com.ss.bytertc.engine.engineimpl.RTCEngineImpl] */
    /* JADX WARN: Type inference failed for: r11v6 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    public RTCEngineImpl(EngineConfig engineConfig, IRTCEngineEventHandler iRTCEngineEventHandler, IRTCEngineEventHandlerEx iRTCEngineEventHandlerEx, boolean z, boolean z2) throws JSONException {
        RTCEngineImpl rTCEngineImpl;
        final RTCEngineImpl rTCEngineEx = new RTCEngineEx();
        rTCEngineEx.mIsFront = true;
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        rTCEngineEx.mReadWriteLock = reentrantReadWriteLock;
        rTCEngineEx.mJniReadLock = reentrantReadWriteLock.readLock();
        rTCEngineEx.mJniWriteLock = reentrantReadWriteLock.writeLock();
        rTCEngineEx.mLoggerSink = new LogUtil.ILoggerSink() { // from class: X.1IRx
            @Override // com.ss.bytertc.engine.utils.LogUtil.ILoggerSink
            public final void onLoggerMessage(LogUtil.LogLevel logLevel, String str, Throwable th) {
                this.LIZ.lambda$new$0(logLevel, str, th);
            }
        };
        rTCEngineEx.appStateCallback = new AppMonitor.Callback() { // from class: X.1IS2
            @Override // com.ss.bytertc.engine.utils.AppMonitor.Callback
            public final void callback(int i) {
                this.LIZ.lambda$new$1(i);
            }
        };
        Context context = engineConfig.context;
        String str = engineConfig.appID;
        Boolean boolValueOf = Boolean.valueOf(engineConfig.isGameScene);
        Object obj = engineConfig.eglContext;
        JSONObject jSONObject = engineConfig.parameters;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create RtcEngineImpl with appId: ");
        sb.append(str);
        LogUtil.d("RtcVideoImpl", StringBuilderCache.release(sb));
        if (obj != null && !(obj instanceof android.opengl.EGLContext)) {
            throw new IllegalArgumentException("eglContext is not an instance of android.opengl.EGLContext");
        }
        if (!mLibraryLoaded) {
            rTCEngineEx.reportAndThrowError(str, "rtc sdk load so failed", -1072);
        }
        if (str == null) {
            rTCEngineEx.reportAndThrowError(str, "app id is null", -1005);
        }
        try {
            PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("rtc_egl_thread");
            rTCEngineEx.mEglThread = pthreadHandlerThreadV2;
            try {
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                VideoSinkTask videoSinkTask = new VideoSinkTask();
                rTCEngineEx.mVideoSinkTask = videoSinkTask;
                videoSinkTask.init();
                TransmitHandler transmitHandler = new TransmitHandler(rTCEngineEx.mEglThread.getLooper());
                QmiHandler.setName2(transmitHandler, "RTCEngineImpl_<init>_mEglHandler");
                rTCEngineEx.mEglHandler = transmitHandler;
                if (obj != null) {
                    rTCEngineEx.mEglBaseCtx = new EglBase14.Context((android.opengl.EGLContext) obj);
                } else if (((Boolean) ThreadUtils.invokeAtFrontUninterruptibly(transmitHandler, new Callable() { // from class: X.1IRy
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return this.a.lambda$new$2();
                    }
                })).booleanValue()) {
                    rTCEngineEx.mEglBaseCtx = rTCEngineEx.mRootEglBase.getEglBaseContext();
                } else {
                    throw new IllegalStateException("init egl context failed");
                }
                rTCEngineEx.mRtcVideoPreprocessor = new RTCVideoProcessor();
                rTCEngineEx.mContext = context.getApplicationContext();
                rTCEngineEx.mState = State.IDLE;
                rTCEngineEx.mRtcEngineHandler = iRTCEngineEventHandler;
                rTCEngineEx.mRtcEngineHandlerEx = iRTCEngineEventHandlerEx;
                LogUtil.setLoggerSink(rTCEngineEx.mLoggerSink);
                rTCEngineEx.mEngineEventHandler = new RTCVideoEventHandler(rTCEngineEx);
                rTCEngineEx.mRtcLocalEncodedVideoFrameObserver = new RTCLocalEncodedVideoFrameObserver(rTCEngineEx);
                rTCEngineEx.mRtcRemoteEncodedVideoFrameObserver = new RTCRemoteEncodedVideoFrameObserver(rTCEngineEx);
                rTCEngineEx.mChorusObserver = new ChorusCacheSyncObserver();
                rTCEngineEx.mMixedStreamToCDNObserver = new PushMixedStreamToCDNObserver();
                rTCEngineEx.mRtcExVideoEncoderHandler = new RTCExternalVideoEncoderEventHandler(rTCEngineEx);
                rTCEngineEx.mRoomMap = new HashMap();
                rTCEngineEx.mRoomRtsLists = new ArrayList();
                try {
                    if (z2) {
                        Context applicationContext = rTCEngineEx.mContext.getApplicationContext();
                        RTCVideoEventHandler rTCVideoEventHandler = rTCEngineEx.mEngineEventHandler;
                        RTCEngineImpl rTCEngineImpl2 = rTCEngineEx;
                        str = str;
                        rTCEngineImpl2.mNativeEngine = rTCEngineImpl2.createRTCVideoMulti(applicationContext, str, rTCVideoEventHandler, jSONObject != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject) : "", rTCEngineEx.mEglBaseCtx, engineConfig.nativeLoadPath);
                        rTCEngineEx = rTCEngineImpl2;
                    } else {
                        rTCEngineEx.isExEngine = z;
                        if (!z) {
                            rTCEngineEx.mNativeEngine = rTCEngineEx.createRTCVideo(rTCEngineEx.mContext.getApplicationContext(), str, boolValueOf.booleanValue(), rTCEngineEx.mEngineEventHandler, jSONObject != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject) : "", rTCEngineEx.mEglBaseCtx, engineConfig.nativeLoadPath);
                            rTCEngineEx = rTCEngineEx;
                        } else {
                            Context applicationContext2 = rTCEngineEx.mContext.getApplicationContext();
                            RTCVideoEventHandler rTCVideoEventHandler2 = rTCEngineEx.mEngineEventHandler;
                            RTCEngineImpl rTCEngineImpl3 = rTCEngineEx;
                            str = str;
                            rTCEngineImpl3.mNativeEngine = rTCEngineImpl3.createRTCVideoEx(applicationContext2, str, rTCVideoEventHandler2, jSONObject != null ? GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject) : "", rTCEngineEx.mEglBaseCtx, engineConfig.nativeLoadPath);
                            rTCEngineEx = rTCEngineImpl3;
                        }
                    }
                    boolean zEngineInvalid = rTCEngineEx.engineInvalid();
                    rTCEngineImpl = rTCEngineEx;
                    if (zEngineInvalid) {
                        throw new IllegalStateException("create native engine error.");
                    }
                } catch (UnsatisfiedLinkError e) {
                    CatcherTrace.reportThrowable(e, "c.s.byt.eng.eng3.rtc", "<i", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("rtc loader info:");
                    sb2.append(sRtcLoaderInfo.toString());
                    sb2.append(" exception info:");
                    sb2.append(e.getStackTrace().toString());
                    throw new UnsatisfiedLinkError(StringBuilderCache.release(sb2));
                }
            } catch (OutOfMemoryError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.byt.eng.eng3.rtc", "<i", "java/lang/OutOfMemoryError", ProfileManager.VERSION);
                throw new IllegalStateException("egl thread create thread failed as out of memory");
            }
        } catch (IllegalStateException e3) {
            CatcherTrace.reportThrowable(e3, "c.s.byt.eng.eng3.rtc", "<i", "java/lang/IllegalStateException", ProfileManager.VERSION);
            LogUtil.e("RtcVideoImpl", "create native engine error, native engine is invalid.");
            rTCEngineEx.doDestroyOnCreate();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("system resources check failed. ");
            sb3.append(e3.getMessage());
            rTCEngineEx.reportAndThrowError(str, StringBuilderCache.release(sb3), 0);
            rTCEngineImpl = rTCEngineEx;
        }
        rTCEngineImpl.mAdvanceVideoEffect = new RTCVideoEffect(rTCEngineImpl.mNativeEngine);
        LogRecover.getInstance().startTimer();
        AppMonitor.get(context).register(context, rTCEngineImpl.appStateCallback);
    }

    public long createRTCVideoEx(Context context, String str, RTCVideoEventHandler rTCVideoEventHandler, String str2, EglBase.Context context2, String str3) {
        return NativeRTCVideoFunctionsEx.nativeCreateRTCVideoEx(context, str, rTCVideoEventHandler, str2, context2, str3);
    }

    public long createRTCVideoMulti(Context context, String str, RTCVideoEventHandler rTCVideoEventHandler, String str2, EglBase.Context context2, String str3) {
        return NativeRTCVideoFunctions.nativeCreateRTCVideoMulti(context, str, rTCVideoEventHandler, str2, context2, str3);
    }

    public long createRTCVideo(Context context, String str, boolean z, RTCVideoEventHandler rTCVideoEventHandler, String str2, EglBase.Context context2, String str3) {
        return NativeRTCVideoFunctions.nativeCreateRTCVideo(context, str, z, rTCVideoEventHandler, str2, context2, str3);
    }
}
