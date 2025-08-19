package com.ss.avframework.livestreamv2;

import O.O;
import X.C0OYQ;
import X.C0OYR;
import X.C0OYT;
import X.C0OYU;
import X.C0OYW;
import X.C0OYX;
import X.C0OYY;
import X.C0OYZ;
import X.C0OZ8;
import X.C0OZ9;
import X.C0OZB;
import X.C0OZF;
import X.C0OZG;
import X.C0OZJ;
import X.C0OZK;
import X.C0OZL;
import X.C0OZM;
import X.C0OZO;
import X.C0OZP;
import X.C625370OYa;
import X.C625380OYb;
import X.C625390OYc;
import X.C625420OYf;
import X.C625520OYp;
import X.C625770OZo;
import X.C625880OZz;
import X.C625990OaA;
import X.C626160OaR;
import X.C626330Oai;
import X.C627170Oc4;
import X.InterfaceC625670OZe;
import X.InterfaceC625910Oa2;
import X.RunnableC626000OaB;
import android.content.Context;
import android.content.Intent;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.media.AudioManager;
import android.media.AudioRecordingConfiguration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.velivepusher.engine.NativeObject;
import com.ss.android.ttvecamera.TEFrameSizei;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.audio.AudioCapturer;
import com.ss.avframework.capture.audio.AudioCapturerAudioRecord;
import com.ss.avframework.capture.audio.AudioCapturerOpensles;
import com.ss.avframework.capture.audio.AudioRecordThread;
import com.ss.avframework.capture.video.ExternalVideoCapturer;
import com.ss.avframework.capture.video.VideoCapturer;
import com.ss.avframework.codec.DefaultAudioDecoderFactory;
import com.ss.avframework.codec.DefaultAudioEncoderFactory;
import com.ss.avframework.codec.DefaultVideoEncoderFactory;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDecodeFrameSink;
import com.ss.avframework.engine.AudioDecoderFactory;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioEncoderFactory;
import com.ss.avframework.engine.AudioSource;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.engine.MediaEncodeStream;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.MediaSource;
import com.ss.avframework.engine.MediaTrack;
import com.ss.avframework.engine.SITICalculator;
import com.ss.avframework.engine.Transport;
import com.ss.avframework.engine.VideoEncoderFactory;
import com.ss.avframework.engine.VideoFrameStatistics;
import com.ss.avframework.engine.VideoProcessor;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.engine.VideoSource;
import com.ss.avframework.engine.VideoTrack;
import com.ss.avframework.engine.VsyncModule;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.InputAudioStream;
import com.ss.avframework.livestreamv2.InputVideoStream;
import com.ss.avframework.livestreamv2.LiveStream;
import com.ss.avframework.livestreamv2.audioeffect.AudioCatcher;
import com.ss.avframework.livestreamv2.capture.AudioCapturerExternal;
import com.ss.avframework.livestreamv2.capture.CameraVideoCapturer;
import com.ss.avframework.livestreamv2.capture.IExternalCameraControl;
import com.ss.avframework.livestreamv2.control.IVideoCapturerControl;
import com.ss.avframework.livestreamv2.core.PreMixControl;
import com.ss.avframework.livestreamv2.core.audiorecord.IAudioRecordManager;
import com.ss.avframework.livestreamv2.filter.BmfFilterManager;
import com.ss.avframework.livestreamv2.filter.FilterManager;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.filter.VideoAnalysisCallback;
import com.ss.avframework.livestreamv2.filter.VideoFrameDispatcher;
import com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter;
import com.ss.avframework.livestreamv2.log.LiveStreamConnectResultEventResult;
import com.ss.avframework.livestreamv2.log.LiveStreamConnectResultEventSource;
import com.ss.avframework.livestreamv2.log.LiveStreamEventTracker;
import com.ss.avframework.livestreamv2.log.LiveStreamLogService;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import com.ss.avframework.livestreamv2.recorder.RecorderManager;
import com.ss.avframework.livestreamv2.utils.DeprecatedLogReportHelper;
import com.ss.avframework.livestreamv2.utils.NetworkUtils;
import com.ss.avframework.livestreamv2.utils.NumberInit;
import com.ss.avframework.livestreamv2.utils.PrivacyCertManager;
import com.ss.avframework.livestreamv2.utils.SladarBugReportUtils;
import com.ss.avframework.livestreamv2.utils.VideoDumpProxy;
import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.statics.StaticsReport;
import com.ss.avframework.transport.ABRManager;
import com.ss.avframework.transport.BandwidthCoordinator;
import com.ss.avframework.transport.LibRTMPTransport;
import com.ss.avframework.transport.PushStreamStallRecorder;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.JsonUtils;
import com.ss.avframework.utils.LibraryLoader;
import com.ss.avframework.utils.MiscUtils;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;
import com.ss.avframework.utils.TimeUtils;
import com.ss.optimizer.live.sdk.dns.IDns;
import com.ss.videoarch.strategy.INodeListener;
import com.ss.videoarch.strategy.LiveStrategyManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.net.URI;
import java.net.URISyntaxException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LiveStream implements ILiveStream, InterfaceC625910Oa2, Transport.EventObserver, MediaEncodeStream.Observer, C0OZ8, VideoAnalysisCallback, AudioSource.PowerObserver, AudioCapturer.AudioCaptureObserver {
    public final int REDIRECT_STATUS_UNINIT;
    public final int TRI_STATE_FALSE;
    public AsyncContext _async_context;
    public SafeHandlerThread dataNotifyThread;
    public final IVideoEffectProcessor effectProcessor;
    public int mABRCloseOnlineCostStrategy;
    public int mABRDowngradeLevelLimit;
    public int mABRExternalLevelInstantApply;
    public int mABRInitialLevel;
    public int mABRLevelSwitchInterval;
    public ABRManager mABRManager;
    public int mABRMaxLevel;
    public int mABRMinLevel;
    public int mABRScene;
    public int mABRSmoothWindowSize;
    public int mABRSwitchLowerThreshold;
    public int mABRSwitchUpperThreshold;
    public int mABRUpgradeLevelLimit;
    public int mABRVersion;
    public ArrayList<ILiveStream.CaptureAdaptedSizeChangedCallback> mAdaptedSizeChangedCallbacks;
    public ILiveStream.ILiveStreamAddSeiListener mAddSeiListener;
    public volatile long mAdjustBitrate;
    public volatile int mAnchorValue;
    public AudioCapturer mAudioCapture;
    public AudioDecodeFrameSink mAudioDecodeFrameSink;
    public AudioDecoderFactory mAudioDecoderFactory;
    public final AudioDeviceModule mAudioDeviceModule;
    public String mAudioEncodeVsyncName;
    public AudioEncoderFactory mAudioEncoderFactory;
    public IAudioFilterManager mAudioFilterManager;
    public AudioFrameAvailableSink mAudioFrameAvailableSink;
    public SafeHandlerThread mAudioFrameConsumeThread;
    public final Handler mAudioFrameConsumeThreadHandler;
    public boolean mAudioMixer;
    public IAudioRecordManager mAudioRecordManager;
    public AudioManager.AudioRecordingCallback mAudioRecordingCallback;
    public AudioTrack mAudioTrack;
    public String mAudioTrackId;
    public Runnable mAutoRepushDetectTask;
    public LiveStreamAutoRepushManager mAutoRepushManager;
    public String[] mAvailableAudioEncoders;
    public String[] mAvailableVideoEncoders;
    public C627170Oc4 mBRTable;
    public final LiveStreamBpsFpsUpdater mBpsFpsUpdater;
    public BandwidthCoordinator mBwCoordinator;
    public int mBwCoordinatorVer;
    public boolean mCameraReceivedErrrCode;
    public ILiveStream.CameraResolutionListener mCameraResolutionCallback;
    public ILiveStream.ILiveStreamCaptureListener mCaptureListener;
    public C625990OaA mCaptureMonitor;
    public volatile int mClarityRatingVersion;
    public int mCurrentResolutionLevel;
    public ILiveStream.ILiveStreamDataListener mDataListener;
    public final Handler mDataNotifyThreadHandler;
    public IDns mDns;
    public int mEanbleReportStallLog;
    public boolean mEnableAbortRequest;
    public boolean mEnableAddSeiListener;
    public boolean mEnableFixConnecFailCDNIP;
    public boolean mEnablePreMix;
    public boolean mEnableRtmpConnectRedirect;
    public boolean mEnableRtmpSendRedirect;
    public C0OZ9 mEncodeFpsAdjustStrategy;
    public VideoDumpProxy.RawVideoDumperProxy mEncodeFrameDumper;
    public VideoSink mEncodeFrameSink;
    public TEBundle mEncodeStreamOpt;
    public ILiveStream.ILiveStreamErrorListener mErrorListener;
    public ILiveStream.IAudioFrameAvailableListener mExternalAudioFrameListener;
    public C0OZJ mExternalCameraController;
    public IFilterManager mFilterManager;
    public volatile int mFluencyRatingVersion;
    public C0OZL mFpsLevelStrategy;
    public ILiveStream.ILiveStreamInfoListener mInfoListener;
    public ArrayList<IInputAudioStream> mInputAudioStreams;
    public JSONObject mInputVideoStreamReport;
    public ArrayList<IInputVideoStream> mInputVideoStreams;
    public LiveStreamBuilder mLiveStreamBuilder;
    public final LiveStreamEventTracker mLiveStreamEventTracker;
    public C625380OYb mLiveStreamStrategy;
    public HashMap<String, String> mLocalCacheTransferIPMap;
    public MediaEncodeStream mMediaEncodeStream;
    public VideoSink mMediaEncoderStreamVideoSink;
    public MediaEngineFactory mMediaEngineFactory;
    public final Handler mMiscThreadHandler;
    public volatile boolean mMuted;
    public volatile int mNetworkRatingVersion;
    public NetworkUtils mNetworkUtils;
    public Handler mNodeProbeRequestHandler;
    public SafeHandlerThread mNodeProbeRequestThread;
    public HashMap<String, String> mOptUrlMap;
    public final boolean mOptimizedRemoveTrack;
    public AudioMixer.AudioMixerDescription mOriginAudioStreamDescription;
    public VideoMixer.VideoMixerDescription mOriginVideoStreamDescription;
    public volatile boolean mPaused;
    public C0OZK mPerfAwareFpsStrategy;
    public volatile int mPerformanceRatingVersion;
    public PreMixControl mPreMixControl;
    public VideoMixer mPreVideoMixer;
    public boolean mPublishPlanarRender;
    public PushStreamStallRecorder mPushStreamStallRecorder;
    public Transport mRTMPTransport;
    public volatile int mRcBitrateAdjustFrequency;
    public volatile int mRcBitrateEnablePsnr;
    public volatile int mRcBitrateEntrance;
    public volatile int mRcBitrateStrategyVersion;
    public volatile int mRcFpsAdjustFrequency;
    public volatile int mRcFpsDetectFrequency;
    public volatile int mRcFpsEntrance;
    public volatile int mRcFpsStrategyVersion;
    public volatile int mRcInteractBrMinBps;
    public volatile int mRcPreference;
    public volatile int mRcTargetMaxFps;
    public volatile int mRcVersion;
    public RecorderManager mRecorderManager;
    public VideoSink mRenderView;
    public volatile int mRtmpConnectRedirectCount;
    public int mRtmpReConnectCounts;
    public AtomicInteger mRtmpRedirectStatus;
    public volatile int mRtmpSendRedirectCount;
    public SITICalculator mSITICalculator;
    public ILiveStream.IAudioDecodedDataListener mSendAudioPacketListener;
    public AtomicInteger mStatus;
    public LiveStreamLogService mStreamLogService;
    public String mStreamUuid;
    public TextureFrameAvailableSink mTextureFrameAvailableSink;
    public TEBundle mTransportOpt;
    public long mUploadLogInterval;
    public String mUri;
    public List<String> mUris;
    public long mUrlPriority;
    public final HashMap<String, UserMetadata> mUserMetadata;
    public TEBundle mVideoAdaptParams;
    public C0OZM mVideoAlgorithmStrategy;
    public final Handler mVideoCaptureHandler;
    public C625770OZo mVideoCapturer;
    public String mVideoEncodeVsyncName;
    public VideoEncoderFactory mVideoEncoderFactory;
    public VideoTrack mVideoTrack;
    public String mVideoTrackId;
    public final Handler mWorkThreadHandler;
    public SafeHandlerThread miscThread;
    public final Runnable rtmpReconnectRunnable;
    public SafeHandlerThread workThread;
    public final int STATUS_INIT = 1;
    public final int STATUS_STARTED = 2;
    public final int STATUS_STARTING = 3;
    public final int STATUS_STOPED = 4;
    public final int STATUS_END = 7;
    public final int STATUS_ERROR = 8;
    public final int REDIRECT_STATUS_CONNECT_STARTING = 1;
    public final int REDIRECT_STATUS_CONNECT_STARTED = 2;
    public final int REDIRECT_STATUS_SEND_STARTING = 3;
    public final int REDIRECT_STATUS_SEND_STARTED = 4;
    public final int REDIRECT_STATUS_STOPPED = 5;
    public final int REDIRECT_IN_CONNECT = 1;
    public final int REDIRECT_IN_SEND = 2;
    public final int velive_pusher_start = 1;
    public final int velive_pusher_stop = 2;
    public final int velive_pusher_rtc_transcode_invoked = 3;
    public final int TRI_STATE_DEFAULT = -1;
    public final int TRI_STATE_TRUE = 1;
    public final Object mRTMPTransportFence = new Object();
    public boolean tryOpenAudioCaptureOnLater = true;
    public boolean mEffectInited = false;
    public int mUriReachable = -1;
    public int mOptUrlReachable = -1;
    public boolean mProtocolDownGradeFlag = false;
    public int mProtocolDownGradeType = 0;
    public boolean mEnableProtocolDownGrade = false;
    public boolean mAbkeyEnableProtocolDownGrade = false;
    public int mRtmpReConnectCountsThreshold = 3;
    public int mErrorCodeQuicDownGrade = 0;
    public boolean mRtmpqDownGrade = false;
    public boolean mEableDownGradeInSend = false;
    public final ReentrantReadWriteLock mReportFence = new ReentrantReadWriteLock();
    public boolean mFirstConnectAction = true;
    public int mHasFirstConnected = 0;
    public boolean mPushStreamStart = true;
    public RoiSwitch mRoiSwitch = new RoiSwitch(this);
    public final Object mInputStreamListFence = new Object();
    public HashMap<String, List<String>> mPreparedIpList = null;
    public int mNodeIndex = 0;
    public String mOptimizedIp = "";
    public String mLastTryConnectIP = "";
    public boolean mEnableUrlFallBack = true;
    public boolean mDnsOptOpen = false;
    public boolean mDnsOptHit = false;
    public boolean mStrategyDnsOptOpen = false;
    public String mEvaluatorSymbol = "";
    public JSONObject mEvaluatorSymbolMap = null;
    public String mRequestId = "none";
    public final String mInvalidOptUrl = "INVALID_URL";
    public JSONObject mStrategynodeOptimizerInfos = null;
    public final Object mReleaseFence = new Object();
    public boolean mVideoMixer = true;
    public int mVideoMixBgColor = 0;
    public int mAudioRecordMode = 1;
    public boolean mIsRadioMode = false;
    public boolean mFirstFrameRendered = false;
    public final int[] mLiveBitrateSave = new int[3];
    public long mSeiCurrentShiftDiffTime = 0;
    public int mAddSeiCount = 0;
    public long mLastAddSeiStatTime = 0;
    public long mCreateEncodeCount = 0;
    public int mQuicFlag = -1;
    public long mRcFpsDetectTime = System.currentTimeMillis() / 1000;
    public int mRcTargetMinFpsSum = 0;
    public int mRcTargetMinFpsCount = 0;
    public int mThroughputVideoFpsSum = 0;
    public int mThroughputVideoFpsCount = 0;
    public String mHybridRcMsg = "";
    public String mRtmpRedirectUrl = "";
    public volatile int mClarityRatingResult = -1;
    public volatile int mRcTargetMinBitrate = -1;
    public volatile int mRcTargetDefaultBitrate = -1;
    public volatile int mRcTargetMaxBitrate = -1;
    public volatile int mNetworkRatingResult = -1;
    public volatile long mRtmCcResult = -1;
    public volatile long mRtmpsCcResult = -1;
    public volatile long mRcResultMetaVideoBitrate = -1;
    public volatile long mLiveBrAlloc = -1;
    public volatile long mInteractBrAlloc = -1;
    public volatile int mBwCompeteState = -1;
    public volatile int mBottleneckBwe = -1;
    public volatile double mLiveBackgroundLoss = -1.0d;
    public int mBwCoordinatorIsValid = -1;
    public volatile int mLiveWidth = -1;
    public volatile int mLiveHeight = -1;
    public volatile int mLiveFps = -1;
    public volatile int mLiveVideoMaxBw = -1;
    public volatile int mLiveVideoMinBw = -1;
    public volatile int mLiveAudioMinBw = -1;
    public volatile int mLiveMinBw = -1;
    public volatile int mLiveMaxBw = -1;
    public volatile int mRtcWidth = -1;
    public volatile int mRtcHeight = -1;
    public volatile int mRtcFps = -1;
    public volatile int mRtcVideoMaxBw = -1;
    public volatile int mRtcVideoMinBw = -1;
    public volatile int mRtcMinBw = -1;
    public volatile int mRtcMaxBw = -1;
    public volatile double mRtcBrRatio = 0.0d;
    public volatile int mRedistributionMethod = -1;
    public volatile int mFluencyRatingResult = -1;
    public volatile int mRcTargetMinFps = -1;
    public volatile int mRcPerformanceRatingResult = -1;
    public volatile int mExternalPerformanceRatingResult = -1;
    public volatile int mRcResultMetaVideoFps = 15;
    public volatile int mRealVideoFps = 15;
    public int mSingleFrameTime = 33;
    public volatile int mThroughputVideoFps = 15;
    public int mABRIsValid = 0;
    public int mABRTargetBr = 0;
    public int mABRSwitchLevelBr = 0;
    public long mABRMaxBitrateRange = 5000000;
    public long mABRMinBitrateRange = com.xiaomi.mipush.sdk.Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public long mABRLastSwitchTimeMS = -1;
    public int mABRSwitchDurationS = -1;
    public int mABRLevelChangeReason = -1;
    public int mABRInitLevelCnt = 0;
    public int mSwitchLevelTotalCnt = 0;
    public int mSwitchLevelCntFromNetwork = 0;
    public int mSwitchLevelCntFromExternal = 0;
    public boolean mEnalbeReconnect = true;
    public boolean mPushStreamAfterServerMix = false;
    public TEBundle pushStallConfigBundle = new TEBundle();
    public INodeListener mNodeListenerInternal = null;
    public NodeListenerImpl mNodeListener = null;
    public String mLastSourceSeiValue = "TTLiveSDK_Android";
    public String mVideoEncoderInfo = "";
    public String mAudioEncoderInfo = "";
    public final Object mAdaptedSizeFence = new Object();
    public VideoFrameDispatcher videoFrameDispatcher = new VideoFrameDispatcher();
    public boolean mEnableInputVideoDetect = false;
    public boolean mInitNetworkNetect = false;
    public long mKeyFrameOnlyIndex = 0;
    public long mVideoSeiPtsBaseTime = 0;
    public long mUpdateVideoEncodeTrackIdCount = 0;
    public final Object mNodeProbeRequestObject = new Object();
    public ILiveStream.AudioInterruptMode mAudioInterruptMode = ILiveStream.AudioInterruptMode.AUDIO_INTERRUPT_MODE_SDK_CONTROLLED;
    public IInputAudioStream mOrigInputAudioStream = new IInputAudioStream() { // from class: com.ss.avframework.livestreamv2.LiveStream.51
        @Override // com.ss.avframework.livestreamv2.IInputAudioStream
        public void release() {
        }

        @Override // com.ss.avframework.livestreamv2.IInputAudioStream
        public int start() {
            return 0;
        }

        @Override // com.ss.avframework.livestreamv2.IInputAudioStream
        public int stop() {
            return 0;
        }

        @Override // com.ss.avframework.livestreamv2.IInputAudioStream
        public AudioTrack getAudioTrack() {
            return LiveStream.this.mAudioTrack;
        }

        @Override // com.ss.avframework.livestreamv2.IInputAudioStream
        public AudioMixer.AudioMixerDescription getMixerDescription() {
            return LiveStream.this.mOriginAudioStreamDescription;
        }

        @Override // com.ss.avframework.livestreamv2.IInputAudioStream
        public int getChannel() {
            return LiveStream.this.mLiveStreamBuilder.getAudioChannel();
        }

        @Override // com.ss.avframework.livestreamv2.IInputAudioStream
        public int getSample() {
            return LiveStream.this.mLiveStreamBuilder.getAudioSampleHZ();
        }

        @Override // com.ss.avframework.livestreamv2.IInputAudioStream
        public String name() {
            String str = LiveStream.this.mAudioTrackId;
            if (str == null) {
                return "";
            }
            return str;
        }

        @Override // com.ss.avframework.livestreamv2.IInputAudioStream
        public void setMixerDescription(AudioMixer.AudioMixerDescription audioMixerDescription) {
            LiveStream liveStream = LiveStream.this;
            liveStream.mOriginAudioStreamDescription = audioMixerDescription;
            MediaEncodeStream mediaEncodeStream = liveStream.mMediaEncodeStream;
            if (mediaEncodeStream != null) {
                mediaEncodeStream.setAudioMixerDescription(name(), LiveStream.this.mOriginAudioStreamDescription);
            }
        }

        @Override // com.ss.avframework.livestreamv2.IInputAudioStream
        public int pushAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
            return LiveStream.this.pushAudioFrame(byteBuffer, i, i2, i3, i4, j);
        }
    };
    public IInputVideoStream mOriginInputVideoStream = new IInputVideoStream() { // from class: com.ss.avframework.livestreamv2.LiveStream.52
        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public void disableDropFrame(boolean z) {
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public VideoMixer.CropRegion getMixerCropRegion() {
            return null;
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public int getRealFps() {
            return 0;
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public void release() {
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public void setInputCropRegion(VideoMixer.CropRegion cropRegion) {
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public int start() {
            return 0;
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public int stop() {
            return 0;
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public VideoMixer.VideoMixerDescription getMixerDescription() {
            return LiveStream.this.mOriginVideoStreamDescription;
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public int fps() {
            return LiveStream.this.mLiveStreamBuilder.getVideoFps();
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public int getHeight() {
            return LiveStream.this.mLiveStreamBuilder.getVideoHeight();
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public int getWidth() {
            return LiveStream.this.mLiveStreamBuilder.getVideoWidth();
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public String name() {
            String str = LiveStream.this.mVideoTrackId;
            if (str == null) {
                return "";
            }
            return str;
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public void setMixerDescription(VideoMixer.VideoMixerDescription videoMixerDescription) {
            LiveStream.this.mOriginVideoStreamDescription.copy(videoMixerDescription);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(name());
            sb.append("(origin) update mix description: ");
            sb.append(videoMixerDescription);
            AVLog.iow("LiveStream", StringBuilderCache.release(sb));
            MediaEncodeStream mediaEncodeStream = LiveStream.this.mMediaEncodeStream;
            if (mediaEncodeStream != null) {
                mediaEncodeStream.setVideoMixerDescription(name(), LiveStream.this.mOriginVideoStreamDescription);
            }
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
            return LiveStream.this.pushVideoFrame(byteBuffer, i, i2, i3, j);
        }

        @Override // com.ss.avframework.livestreamv2.IInputVideoStream
        public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j) {
            return LiveStream.this.pushVideoFrame(i, z, i2, i3, i4, fArr, j);
        }
    };

    public static void com_ss_avframework_engine_Transport_fork_by_transmit_setEventObserver(Transport transport, Transport.EventObserver eventObserver) {
        if (eventObserver != null) {
            CallbackContextCarrier.captureAndSet(eventObserver);
        }
        transport.setEventObserver(eventObserver);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public final /* synthetic */ void enableAudioDeviceInputMonitor(boolean z, int i) {
        ILiveStream.CC.$default$enableAudioDeviceInputMonitor(this, z, i);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableScreenAudioCaptureEchoCancellation(boolean z) {
    }

    public long getNativeVeLivePusher() {
        return 0L;
    }

    public int getResolutionLevel(int i, int i2) {
        long j = i * i2;
        if (j < 307200) {
            return 1;
        }
        if (j < 451200) {
            return 2;
        }
        return j < 720000 ? 3 : 4;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int getVideoCaptureDevice() {
        return 0;
    }

    @Override // com.ss.avframework.engine.Transport.EventObserver
    public void onTransportEvent(int i, int i2, long j, String str) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ss_avframework_livestreamv2_LiveStream_fork_by_transmit_onTransportEvent(i, i2, j, str);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public final /* synthetic */ void setAudioDeviceInfoListener(ILiveStream.ILiveStreamAudioDeviceInfoListener iLiveStreamAudioDeviceInfoListener) {
        ILiveStream.CC.$default$setAudioDeviceInfoListener(this, iLiveStreamAudioDeviceInfoListener);
    }

    public void setNativeVeLivePusherStatus(int i, String str) {
    }

    public static class NodeListenerImpl implements INodeListener {
        public long mBeginWaitStrategyTime;
        public CountDownLatch mCountDownLatch;
        public long mEndWaitStrategyTime;
        public WeakReference<INodeListener> mNodeListener;
        public boolean mStrategyTimeout;
        public long mWaitStrategyCallbackMs;

        public long getWaitStrategyCallbackMs() {
            return this.mWaitStrategyCallbackMs;
        }

        public void beforeNodeOptimize() {
            this.mStrategyTimeout = false;
            this.mCountDownLatch = new CountDownLatch(1);
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.mBeginWaitStrategyTime = jCurrentTimeMillis;
            this.mEndWaitStrategyTime = jCurrentTimeMillis - 1;
        }

        @Override // com.ss.videoarch.strategy.INodeListener
        public void onMessage(JSONObject jSONObject) {
            INodeListener iNodeListener = this.mNodeListener.get();
            if (iNodeListener != null) {
                iNodeListener.onMessage(jSONObject);
            }
        }

        public NodeListenerImpl(final LiveStream liveStream) {
            this.mCountDownLatch = new CountDownLatch(1);
            this.mBeginWaitStrategyTime = 0L;
            this.mEndWaitStrategyTime = 0L;
            this.mWaitStrategyCallbackMs = 0L;
            this.mStrategyTimeout = false;
            liveStream.mNodeListenerInternal = new INodeListener() { // from class: X.0OYd
                @Override // com.ss.videoarch.strategy.INodeListener
                public final void onMessage(JSONObject jSONObject) {
                    this.LIZ.lambda$new$0(liveStream, jSONObject);
                }
            };
            this.mNodeListener = new WeakReference<>(liveStream.mNodeListenerInternal);
        }

        public void waitForNodeOptimizeResult(int i) throws InterruptedException {
            try {
                this.mCountDownLatch.await(i + 100, TimeUnit.MILLISECONDS);
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv490", "wafonodopt3res", "java/lang/InterruptedException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            synchronized (this) {
                this.mStrategyTimeout = true;
                this.mWaitStrategyCallbackMs = this.mEndWaitStrategyTime - this.mBeginWaitStrategyTime;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$new$0(LiveStream liveStream, JSONObject jSONObject) {
            synchronized (this) {
                if (!this.mStrategyTimeout) {
                    this.mEndWaitStrategyTime = System.currentTimeMillis();
                    liveStream.mStrategynodeOptimizerInfos = jSONObject;
                    CountDownLatch countDownLatch = this.mCountDownLatch;
                    if (countDownLatch != null) {
                        countDownLatch.countDown();
                    }
                }
            }
        }
    }

    public class SharedEncoderRecorder implements IRecorderManager {
        public IRecorderManager.Config mConfig;
        public String mFile;
        public IRecorderManager.IRecorderListener mIRecorderListener;
        public WeakReference<LiveStream> mLiveStreamWeak;

        @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
        public void addAudioTrack(AudioTrack audioTrack) {
        }

        @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
        public Canvas lock(Rect rect) {
            return null;
        }

        @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
        public void release() {
        }

        @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
        public void removeAudioTrack(AudioTrack audioTrack) {
        }

        @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
        public void setupAudioSource(AudioCapturer audioCapturer) {
        }

        @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
        public void setupVideoSource(VideoCapturer videoCapturer) {
        }

        @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
        public void unlockAndPost(Canvas canvas) {
        }

        @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
        public IRecorderManager.Config getConfig() {
            return this.mConfig;
        }

        @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
        public void stop() {
            if (this.mLiveStreamWeak.get() != null) {
                this.mLiveStreamWeak.get().stopRecorder();
            } else {
                onEvent(11, 0, 0L, "stream publish no start.");
            }
        }

        public SharedEncoderRecorder(WeakReference<LiveStream> weakReference) {
            this.mLiveStreamWeak = weakReference;
        }

        @Override // com.ss.avframework.livestreamv2.recorder.IRecorderManager
        public void start(String str, IRecorderManager.IRecorderListener iRecorderListener, IRecorderManager.Config config, int i) {
            this.mFile = str;
            this.mIRecorderListener = iRecorderListener;
            this.mConfig = config;
            if (this.mLiveStreamWeak.get() != null) {
                this.mLiveStreamWeak.get().startRecorder(this.mFile);
            }
        }

        public void onEvent(int i, int i2, long j, String str) {
            IRecorderManager.IRecorderListener iRecorderListener = this.mIRecorderListener;
            if (iRecorderListener == null) {
            }
            switch (i) {
                case 9:
                    iRecorderListener.onRecorderStarted();
                    break;
                case 10:
                    if (!new File(this.mFile).canRead()) {
                        IRecorderManager.IRecorderListener iRecorderListener2 = this.mIRecorderListener;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Unknown record error event(");
                        sb.append(i);
                        sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(i2);
                        sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(j);
                        sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
                        sb.append(str);
                        sb.append(")");
                        iRecorderListener2.onRecorderError(i2, new Exception(StringBuilderCache.release(sb)));
                        break;
                    } else {
                        this.mIRecorderListener.onRecorderStoped(this.mFile);
                        break;
                    }
                case 11:
                    iRecorderListener.onRecorderError(i2, new Exception(str));
                    break;
            }
        }
    }

    private int getCurrentRetryCount() {
        return this.mRtmpReConnectCounts;
    }

    public String getAudioEncoderInfo() {
        return this.mAudioEncoderInfo;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IAudioFilterManager getAudioFilterMgr() {
        return this.mAudioFilterManager;
    }

    public BandwidthCoordinator getBandwidthCoordinator() {
        return this.mBwCoordinator;
    }

    public long getCreateEncodeCount() {
        return this.mCreateEncodeCount;
    }

    public String getEvaluatorSymbol() {
        return this.mEvaluatorSymbol;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IExternalCameraControl getExternalCameraController() {
        return this.mExternalCameraController;
    }

    public C0OZL getFpsLevelStrategy() {
        return this.mFpsLevelStrategy;
    }

    public int[] getLiveStreamBitrateSave() {
        return this.mLiveBitrateSave;
    }

    public LiveStreamBuilder getLiveStreamBuilder() {
        return this.mLiveStreamBuilder;
    }

    public LiveStreamEventTracker getLiveStreamEventTracker() {
        return this.mLiveStreamEventTracker;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputAudioStream getOriginInputAudioStream() {
        return this.mOrigInputAudioStream;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputVideoStream getOriginInputVideoStream() {
        return this.mOriginInputVideoStream;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IPreMixControl getPreMixControl() {
        return this.mPreMixControl;
    }

    public HashMap<String, List<String>> getPreparedList() {
        return this.mPreparedIpList;
    }

    public boolean getPushStreamStart() {
        return this.mPushStreamStart;
    }

    public boolean getQuicDownGradeFlag() {
        return this.mProtocolDownGradeFlag;
    }

    public int getQuicDownGradeType() {
        return this.mProtocolDownGradeType;
    }

    public int getQuicFlag() {
        return this.mQuicFlag;
    }

    public int getRcFpsEntrance() {
        return this.mRcFpsEntrance;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IRecorderManager getRecorderMgr() {
        return this.mRecorderManager;
    }

    public String getRequestId() {
        return this.mRequestId;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public SITICalculator getSITICalculator() {
        return this.mSITICalculator;
    }

    public JSONObject getStrategynodeOptimizerInfos() {
        return this.mStrategynodeOptimizerInfos;
    }

    public String getVideoEncoderInfo() {
        return this.mVideoEncoderInfo;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IFilterManager getVideoFilterMgr() {
        return this.mFilterManager;
    }

    public long getVideoMetaBitRate() {
        return this.mAdjustBitrate;
    }

    public boolean isDnsOptHit() {
        return this.mDnsOptHit;
    }

    public boolean isDnsOptOpen() {
        return this.mDnsOptOpen;
    }

    private void updateUrlPriority() {
        this.mUrlPriority = System.currentTimeMillis();
    }

    public void clearNetInfo() {
        Transport transport = this.mRTMPTransport;
        if (transport != null) {
            transport.clearNetInfoInt64Value();
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputAudioStream createInputAudioStream() {
        return createInputAudioStream(null);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputVideoStream createInputVideoStream() {
        return createInputVideoStream(null);
    }

    public String getNodeOptRequestId() {
        String str = this.mRequestId;
        if (str == null) {
            return "none";
        }
        return str;
    }

    public void onRtmpSendTooSlow() {
        AVLog.d("LiveStream", "Net is too weak.");
    }

    public int status() {
        return this.mStatus.get();
    }

    private void abortRequest() {
        Handler handler = this.mMiscThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.60
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    try {
                        synchronized (LiveStream.this.mRTMPTransportFence) {
                            Transport transport = LiveStream.this.mRTMPTransport;
                            if (transport != null) {
                                transport.abortRequest();
                            }
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStream$60", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        AVLog.ioe("LiveStream", "abort request failed, error: " + e);
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doTriggerEncoderParams() {
        setTransportBaseParams();
        setupEncodeBaseParam();
        this.mLiveStreamBuilder.getPushBase();
    }

    private int getConnectResultSource() {
        if (this.mPushStreamAfterServerMix) {
            this.mPushStreamAfterServerMix = false;
            return 5;
        }
        return 2;
    }

    private int getCurrentCaptureStatus() {
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null) {
            return c625770OZo.n;
        }
        return -1;
    }

    private int getStreamRetryCount() {
        LiveStreamLogService liveStreamLogService = this.mStreamLogService;
        if (liveStreamLogService != null) {
            return liveStreamLogService.getReconnectTime();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startVideoCapture$7() {
        if (this.mStatus.get() != 7) {
            doStartVideoSource();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopVideoCapture$9() {
        if (this.mStatus.get() != 7) {
            doStopVideoSource();
        }
    }

    private void setProtocolDownGradeFlag() {
        if (this.mRtmpReConnectCounts >= this.mRtmpReConnectCountsThreshold) {
            this.mProtocolDownGradeFlag = true;
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int getAudioBitrate() {
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null) {
            return mediaEncodeStream.getAudioBitrate();
        }
        return -1;
    }

    public int getChangeVideoFpsCount() {
        C0OZ9 c0oz9 = this.mEncodeFpsAdjustStrategy;
        if (c0oz9 != null) {
            return ((C625390OYc) c0oz9).LIZJ;
        }
        return 0;
    }

    public int getFilterNoBufferCountAndClear() {
        IFilterManager iFilterManager = this.mFilterManager;
        if (iFilterManager instanceof FilterManager) {
            return ((FilterManager) iFilterManager).getNoBufferCountAndClear();
        }
        return 0;
    }

    public JSONObject getFpsOfInputVideoStreams() {
        JSONObject jSONObject = this.mInputVideoStreamReport;
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.45
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                synchronized (LiveStream.this.mInputStreamListFence) {
                    if (LiveStream.this.mInputVideoStreams == null) {
                        return;
                    }
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        JSONObject jSONObject3 = new JSONObject();
                        Iterator<IInputVideoStream> it = LiveStream.this.mInputVideoStreams.iterator();
                        while (it.hasNext()) {
                            IInputVideoStream next = it.next();
                            if (next instanceof InputVideoStream) {
                                jSONObject3.put(next.name(), next.getRealFps());
                            }
                        }
                        jSONObject2.put("fps", jSONObject3);
                        jSONObject2.put("size", LiveStream.this.mInputVideoStreams.size());
                        IInputVideoStream iInputVideoStream = LiveStream.this.mOriginInputVideoStream;
                        if (iInputVideoStream != null) {
                            jSONObject2.put("origin", iInputVideoStream.name());
                        }
                        LiveStream.this.mInputVideoStreamReport = jSONObject2;
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStream$45", "ru", "org/json/JSONException", ProfileManager.VERSION);
                    }
                }
            }
        });
        return jSONObject;
    }

    public String getNetworkDetectReport() {
        Transport transport = this.mRTMPTransport;
        if (transport != null) {
            return transport.getNetworkDetectReport();
        }
        return "";
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IVideoCapturerControl getVideoCapturerControl() {
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null) {
            c625770OZo.getClass();
            return c625770OZo;
        }
        return null;
    }

    public long getWaitStrategyCallbackMs() {
        NodeListenerImpl nodeListenerImpl = this.mNodeListener;
        if (nodeListenerImpl != null) {
            return nodeListenerImpl.getWaitStrategyCallbackMs();
        }
        return -1L;
    }

    public boolean isRtmPush() {
        return isRtsUrl(getOriginUrl());
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean isStreaming() {
        int i = this.mStatus.get();
        if (i != 2 && i != 3) {
            return false;
        }
        return true;
    }

    public void reportInputVideoStreamLayersInfo() {
        VideoMixer videoMixer;
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null && (videoMixer = mediaEncodeStream.getVideoMixer()) != null) {
            videoMixer.reportLayersInfo();
        }
    }

    /* renamed from: com.ss.avframework.livestreamv2.LiveStream$16, reason: invalid class name */
    public class AnonymousClass16 implements BmfVideoDenoiseFilter.Callback {
        @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter.Callback
        public int getCameraFacing() {
            C625770OZo c625770OZo = LiveStream.this.mVideoCapturer;
            if (c625770OZo != null) {
                int i = c625770OZo.f;
                if (i == 1) {
                    return 0;
                }
                if (i == 2) {
                    return 1;
                }
                if (i == 3) {
                    return 2;
                }
                return -1;
            }
            return -1;
        }

        @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter.Callback
        public int getCameraISO() {
            LiveStream liveStream = LiveStream.this;
            C625770OZo c625770OZo = liveStream.mVideoCapturer;
            if (c625770OZo != null && c625770OZo.f == 3) {
                return 100;
            }
            IVideoCapturerControl videoCapturerControl = liveStream.getVideoCapturerControl();
            if (videoCapturerControl != null) {
                return (int) videoCapturerControl.getISOInfo();
            }
            return -1;
        }

        @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter.Callback
        public int[] getPushStreamSize() {
            return new int[]{LiveStream.this.mLiveStreamBuilder.getVideoWidth(), LiveStream.this.mLiveStreamBuilder.getVideoHeight()};
        }

        public AnonymousClass16() {
        }

        @Override // com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter.Callback
        public void onBitrateRatioChange(final float f) {
            LiveStream.this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OYi
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onBitrateRatioChange$0(f);
                }
            });
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onBitrateRatioChange$0(float f) {
            TEBundle tEBundle = new TEBundle();
            tEBundle.setString("from", "videoDenoise");
            tEBundle.setDouble("bitrateRatio", f);
            LiveStream.this.updateSdkParams(tEBundle);
        }
    }

    public static class RoiSwitch {
        public WeakReference<LiveStream> liveStreamWeakReference;

        public void checkRoiSwitch() {
            IFilterManager videoFilterMgr;
            LiveStream liveStream = this.liveStreamWeakReference.get();
            if (liveStream != null && (videoFilterMgr = liveStream.getVideoFilterMgr()) != null && (videoFilterMgr instanceof FilterManager)) {
                ((FilterManager) videoFilterMgr).enableRoi(shouldOpenRoi());
            }
        }

        public boolean shouldOpenRoi() {
            LiveStreamBuilder liveStreamBuilder;
            LiveStream liveStream = this.liveStreamWeakReference.get();
            if (liveStream != null) {
                liveStreamBuilder = liveStream.getLiveStreamBuilder();
            } else {
                liveStreamBuilder = null;
            }
            if (liveStreamBuilder == null || liveStreamBuilder.getRoiOn() != 1) {
                return false;
            }
            return true;
        }

        public RoiSwitch(LiveStream liveStream) {
            this.liveStreamWeakReference = new WeakReference<>(liveStream);
        }
    }

    private void cancelSITIBitrateFrameRate() {
        this.mBpsFpsUpdater.calculateBitrateRange(0, 0, 0, "siti");
        if (!this.mLiveStreamBuilder.getPushBase().sitiConfig.LIZ()) {
            this.mBpsFpsUpdater.calculateFrameRate(0, "siti");
        } else {
            lambda$adaptVideoFpsForEncode$6(0, "siti");
        }
    }

    private int chooseAudioProfileLevel() {
        int audioProfile = this.mLiveStreamBuilder.getAudioProfile();
        if (audioProfile == 1) {
            return 1;
        }
        if (audioProfile != 2 && audioProfile == 3) {
            return 4;
        }
        return 3;
    }

    private String getSoftVideoCodec() {
        if (this.mLiveStreamBuilder == null || !codecAvailable("video/bytevc0", false)) {
            return null;
        }
        return "video/bytevc0";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$2() throws JSONException {
        rtmpReconnect();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Rtmp reconnecting... with current status ");
        sb.append(this.mStatus);
        AVLog.iod("LiveStream", StringBuilderCache.release(sb));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startAudioCapture$8() throws JSONException {
        if (this.mStatus.get() == 7 || !checkAudioCaptureCert(true)) {
            return;
        }
        doStartAudioSource();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$stopAudioCapture$14() {
        if (this.mStatus.get() != 7) {
            checkAudioCaptureCert(false);
            doStopAudioSource();
        }
    }

    private int stopNetworkDetect() {
        Transport transport;
        if (this.mLiveStreamBuilder.getPushBase().networkDetectParam != null && (transport = this.mRTMPTransport) != null) {
            this.mInitNetworkNetect = false;
            return transport.stopNetworkDetect();
        }
        return -1;
    }

    private void stopRecord() {
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.18
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RecorderManager recorderManager = LiveStream.this.mRecorderManager;
                    if (recorderManager != null) {
                        recorderManager.stop();
                        LiveStream.this.mRecorderManager.release();
                        LiveStream.this.mRecorderManager = null;
                    }
                }
            });
        }
    }

    private void updateLiveParamChangeForInteract() {
        if (this.mEncodeStreamOpt.getInt("video_fps") != this.mLiveStreamBuilder.getVideoFps()) {
            reportLiveCoreInfo(34, this.mLiveStreamBuilder.getVideoFps(), 0);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean audioMute() {
        AudioCapturer audioCapturer = this.mAudioCapture;
        if (audioCapturer != null) {
            return audioCapturer.isMute();
        }
        AVLog.ioi("LiveStream", "audioMute mAudioCapture is null!");
        return false;
    }

    public void captureFirstFrameNotify() {
        if (!this.mFirstFrameRendered) {
            reportLiveCoreInfo(30, getLiveStreamBuilder().getVideoCaptureDevice(), 0);
            this.mFirstFrameRendered = true;
        }
    }

    public int getCurCplxCategory() {
        if (this.mMediaEncodeStream == null) {
            return -3;
        }
        SITICalculator sITICalculator = this.mSITICalculator;
        if (sITICalculator == null) {
            return -2;
        }
        return sITICalculator.getCurPlxCategory();
    }

    public VsyncModule getEncodeStreamVsyncModule() {
        final VsyncModule[] vsyncModuleArr = new VsyncModule[1];
        ThreadUtils.invokeAtFrontUninterruptibly(this.mWorkThreadHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.55
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MediaEncodeStream mediaEncodeStream = LiveStream.this.mMediaEncodeStream;
                if (mediaEncodeStream != null) {
                    vsyncModuleArr[0] = mediaEncodeStream.getVsyncModule();
                }
            }
        });
        return vsyncModuleArr[0];
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public LiveStreamOption getOption() {
        final LiveStreamOption[] liveStreamOptionArr = new LiveStreamOption[1];
        if (this.mStatus.get() != 7) {
            ThreadUtils.invokeAtFrontUninterruptibly(this.mWorkThreadHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.26
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MediaEncodeStream mediaEncodeStream = LiveStream.this.mMediaEncodeStream;
                    if (mediaEncodeStream != null) {
                        liveStreamOptionArr[0] = new LiveStreamOption(mediaEncodeStream.getParameter());
                    }
                }
            });
        }
        return liveStreamOptionArr[0];
    }

    public String getOriginUrl() {
        String str;
        String str2 = this.mUri;
        if (str2 == null) {
            List<String> list = this.mUris;
            if (list == null || list.isEmpty() || (str = this.mUris.get(0)) == null) {
                return "";
            }
            return str;
        }
        return str2;
    }

    public List<String> getUrls() {
        ArrayList arrayList = new ArrayList();
        String str = this.mUri;
        if (str != null) {
            arrayList.add(str);
        } else {
            List<String> list = this.mUris;
            if (list != null && !list.isEmpty()) {
                return this.mUris;
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC625910Oa2
    public void onVideoCaptureStopped() {
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.31
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    int videoCaptureDevice;
                    LiveStream liveStream = LiveStream.this;
                    C625770OZo c625770OZo = liveStream.mVideoCapturer;
                    if (c625770OZo != null) {
                        videoCaptureDevice = c625770OZo.f;
                        Deque<Integer> deque = c625770OZo.f1920O;
                        if (deque != null && ((LinkedList) deque).size() != 0) {
                            videoCaptureDevice = ((Integer) ((LinkedList) c625770OZo.f1920O).removeFirst()).intValue();
                        }
                    } else {
                        videoCaptureDevice = liveStream.mLiveStreamBuilder.getVideoCaptureDevice();
                    }
                    liveStream.reportLiveCoreInfo(6, videoCaptureDevice, 0);
                }
            });
        }
        this.mFirstFrameRendered = false;
        RecorderManager recorderManager = this.mRecorderManager;
        if (recorderManager != null) {
            recorderManager.setupVideoSource(null);
        }
    }

    public void reportPushStreamResult() {
        LiveStreamLogService liveStreamLogService = this.mStreamLogService;
        if (!this.mPushStreamStart && liveStreamLogService != null) {
            liveStreamLogService.setStopPushStreamManually(1);
            liveStreamLogService.removePushStreamResultTimer();
            liveStreamLogService.reportPushStreamResult();
            liveStreamLogService.resetPushStreamResultVariable();
            this.mPushStreamStart = true;
        }
    }

    public void reportRtmpPublishSuccess() {
        long streamPublishSuccessInterval;
        LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
        if (liveStreamBuilder != null) {
            streamPublishSuccessInterval = liveStreamBuilder.getStreamPublishSuccessInterval() * 1000;
        } else {
            streamPublishSuccessInterval = PageSessionHandleDelay.DEFAULT;
        }
        Handler handler = this.mWorkThreadHandler;
        if (handler != null) {
            handler.postDelayed(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.36
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (LiveStream.this.isStreaming()) {
                        LiveStream.this.reportLiveCoreInfo(42, 0, 0);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("reportRtmpPublishSuccess, success = ");
                        sb.append(LiveStream.this.isStreaming());
                        AVLog.ioi("LiveStream", StringBuilderCache.release(sb));
                    }
                }
            }, streamPublishSuccessInterval);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void stopAudioCapture() {
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new PrivacyCertManager.RunnableWithCert(new Runnable() { // from class: X.0OYz
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$stopAudioCapture$14();
                }
            }, new int[]{1}));
        }
    }

    public void stopRecorder() {
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.54
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MediaEncodeStream mediaEncodeStream = LiveStream.this.mMediaEncodeStream;
                    if (mediaEncodeStream != null) {
                        mediaEncodeStream.stopRecord();
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void stopVideoCapture() {
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new PrivacyCertManager.RunnableWithCert(new Runnable() { // from class: X.0OZ0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$stopVideoCapture$9();
                }
            }, new int[]{0}));
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void unregisterScreenAudioPlayBack() {
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null) {
            c625770OZo.i.post(new C0OZB(c625770OZo, null, 0));
        }
    }

    private void checkProtocolDownGrade() {
        int i;
        this.mProtocolDownGradeFlag = false;
        if (this.mEnableProtocolDownGrade && (i = this.mErrorCodeQuicDownGrade) != 0) {
            if (i != -31007 && i != -31002) {
                if (i != -10007) {
                    if (i < -30000) {
                        setProtocolDownGradeFlag();
                        return;
                    }
                    return;
                }
                this.mProtocolDownGradeFlag = true;
                return;
            }
            setProtocolDownGradeFlag();
        }
    }

    private int chooseProfileLevel() {
        int videoProfile = this.mLiveStreamBuilder.getVideoProfile();
        if (this.mLiveStreamBuilder.getVideoEncoder() == 1) {
            if (videoProfile != 1) {
                if (videoProfile == 2) {
                    return 2;
                }
                if (videoProfile == 3) {
                    return 3;
                }
                this.mLiveStreamBuilder.setVideoProfile(1);
            }
            return 1;
        }
        if (this.mLiveStreamBuilder.getVideoEncoder() == 2) {
            if (videoProfile == 4) {
                return 4;
            }
            this.mLiveStreamBuilder.setVideoProfile(4);
            return 4;
        }
        return -1;
    }

    private boolean enableRtmpRedirect() {
        if ((this.mEnableRtmpConnectRedirect && this.mRtmpRedirectStatus.get() == 2) || (this.mEnableRtmpSendRedirect && this.mRtmpRedirectStatus.get() == 4)) {
            return !TextUtils.isEmpty(this.mRtmpRedirectUrl);
        }
        return false;
    }

    private void initSITICalculator() {
        if (this.mLiveStreamBuilder.getPushBase().enableSiti) {
            SITICalculator sITICalculator = new SITICalculator(this.mWorkThreadHandler, this.mLiveStreamBuilder.getPushBase().siti_strategy_ver, -1);
            this.mSITICalculator = sITICalculator;
            if (sITICalculator.isValid()) {
                setupSITIParameter();
                this.mSITICalculator.setSITIEventObserver(new SITICalculator.ISITIEventObserver() { // from class: X.0OZ7
                    @Override // com.ss.avframework.engine.SITICalculator.ISITIEventObserver
                    public final void onBitrateChanged(int i, String str) throws NumberFormatException {
                        this.LIZ.lambda$initSITICalculator$5(i, str);
                    }
                });
                AVLog.ioi("LiveStream", "STIICalculator Created");
                return;
            }
            AVLog.ioe("LiveStream", "STIICalculator is not valid");
        }
    }

    private boolean isUsingOptimizedUrl() {
        HashMap<String, String> map;
        String originUrl = getOriginUrl();
        if (TextUtils.isEmpty(originUrl) || !this.mDnsOptOpen || !this.mDnsOptHit || (map = this.mOptUrlMap) == null || !map.containsKey(originUrl)) {
            return false;
        }
        String str = this.mOptUrlMap.get(originUrl);
        if (TextUtils.isEmpty(str) || str.equals("INVALID_URL")) {
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        if (this.mLiveStreamBuilder.getPushBase().enableOptimizeAudioMicObserver) {
            this.mFilterManager.SetAudioFrameAvailableSink(this.mWorkThreadHandler, this.mAudioFrameAvailableSink, this.mLiveStreamBuilder.getPushBase().enableOptimizeAudioMicObserver);
        } else {
            this.mAudioFrameAvailableSink.addListener((FilterManager) this.mFilterManager);
        }
    }

    private void removeCapturedAudioFrameSinks() {
        AudioFrameAvailableSink audioFrameAvailableSink;
        if (this.mLiveStreamBuilder.getPushBase().enableOptimizeAudioMicObserver) {
            return;
        }
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null && audioDeviceModule.isSeperateRecordingCallback()) {
            AudioFrameAvailableSink audioFrameAvailableSink2 = this.mAudioFrameAvailableSink;
            if (audioFrameAvailableSink2 != null) {
                this.mAudioDeviceModule.removeAudioSink(3, audioFrameAvailableSink2);
                return;
            }
            return;
        }
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack == null || (audioFrameAvailableSink = this.mAudioFrameAvailableSink) == null) {
            return;
        }
        audioTrack.removeAudioSink(audioFrameAvailableSink);
    }

    private void setupEncodeFrameSink() {
        VideoMixer videoMixer;
        final JSONObject dumpFrameParams = this.mLiveStreamBuilder.getDumpFrameParams();
        final JSONObject jSONObject = this.mLiveStreamBuilder.getPushBase().vqScoreParams;
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null && (videoMixer = mediaEncodeStream.getVideoMixer()) != null && jSONObject != null) {
            VideoSink videoSink = this.mEncodeFrameSink;
            if (videoSink != null) {
                videoMixer.removeVideoSink(videoSink);
                this.mEncodeFrameSink.release();
            }
            final boolean z = false;
            VideoSink videoSink2 = new VideoSink() { // from class: com.ss.avframework.livestreamv2.LiveStream.11
                @Override // com.ss.avframework.engine.VideoSink
                public void OnDiscardedFrame() {
                }

                @Override // com.ss.avframework.engine.VideoSink
                public void onFrame(VideoFrame videoFrame) {
                    BmfFilterManager bmfFilterManager;
                    VideoFrame.I420Buffer i420;
                    boolean z2;
                    if (LiveStream.this.mStatus.get() != 7 && LiveStream.this.mStatus.get() != 8) {
                        VideoFrame.Buffer buffer = videoFrame.getBuffer();
                        int width = buffer.getWidth();
                        int height = buffer.getHeight();
                        if (z) {
                            LiveStream liveStream = LiveStream.this;
                            if (liveStream.mEncodeFrameDumper == null) {
                                liveStream.mEncodeFrameDumper = new VideoDumpProxy.RawVideoDumperProxy(dumpFrameParams, "dumpEncodeFrames");
                            }
                        }
                        VideoDumpProxy.RawVideoDumperProxy rawVideoDumperProxy = LiveStream.this.mEncodeFrameDumper;
                        if (rawVideoDumperProxy != null && rawVideoDumperProxy.checkFrameCount()) {
                            int videoFps = LiveStream.this.mLiveStreamBuilder.getVideoFps();
                            if (buffer.isTexture()) {
                                VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
                                int textureId = textureBuffer.getTextureId();
                                if (textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES) {
                                    z2 = true;
                                } else {
                                    z2 = false;
                                }
                                LiveStream.this.mEncodeFrameDumper.onTextureFrame(textureId, z2, width, height, videoFps, null, "EncodeFrames");
                            } else {
                                if (buffer instanceof VideoFrame.I420Buffer) {
                                    i420 = (VideoFrame.I420Buffer) buffer;
                                } else {
                                    i420 = buffer.toI420();
                                }
                                LiveStream.this.mEncodeFrameDumper.onYuvFrame(i420.getDataY(), i420.getStrideY(), i420.getDataU(), i420.getStrideU(), i420.getDataV(), i420.getStrideV(), width, height, videoFps, "EncodeFrames");
                            }
                        }
                        IFilterManager iFilterManager = LiveStream.this.mFilterManager;
                        if (iFilterManager != null) {
                            bmfFilterManager = iFilterManager.getBmfFilterManager();
                        } else {
                            bmfFilterManager = null;
                        }
                        if (jSONObject != null && buffer.isTexture() && bmfFilterManager != null) {
                            bmfFilterManager.VQScoreProcess(((VideoFrame.TextureBuffer) buffer).getTextureId(), width, height);
                        }
                    }
                }
            };
            this.mEncodeFrameSink = videoSink2;
            videoMixer.addVideoSink(videoSink2);
        }
    }

    private void setupVsyncParameter() {
        VsyncModule vsyncModule = this.mMediaEncodeStream.getVsyncModule();
        if (vsyncModule == null) {
            return;
        }
        vsyncModule.setEnable(true);
        TEBundle option = vsyncModule.getOption();
        option.setInt("vsync_max_intveval_than_frame_ms", this.mLiveStreamBuilder.getVsyncModuleMaxIntevalOnFrameMs());
        option.setInt("vsync_max_intveval_than_now_ms", this.mLiveStreamBuilder.getVsyncModuleMaxIntevalOnNowMs());
        vsyncModule.setOption(option);
        vsyncModule.registerObserver(new VsyncModule.Observer() { // from class: com.ss.avframework.livestreamv2.LiveStream.10
            @Override // com.ss.avframework.engine.VsyncModule.Observer
            public void onEvent(int i, int i2, long j, String str) {
                VsyncModule vsyncModule2;
                MediaEncodeStream mediaEncodeStream = LiveStream.this.mMediaEncodeStream;
                if (mediaEncodeStream != null && (vsyncModule2 = mediaEncodeStream.getVsyncModule()) != null) {
                    LiveStream.this.vsyncEvent(vsyncModule2, i, i2, j, str);
                }
            }
        });
    }

    public void addCapturedAudioFrameSinks() {
        AudioFrameAvailableSink audioFrameAvailableSink;
        if (this.mLiveStreamBuilder.getPushBase().enableOptimizeAudioMicObserver) {
            return;
        }
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null && audioDeviceModule.isSeperateRecordingCallback()) {
            AudioFrameAvailableSink audioFrameAvailableSink2 = this.mAudioFrameAvailableSink;
            if (audioFrameAvailableSink2 != null) {
                this.mAudioDeviceModule.addAudioSink(3, audioFrameAvailableSink2);
                return;
            }
            return;
        }
        AudioTrack audioTrack = this.mAudioTrack;
        if (audioTrack == null || (audioFrameAvailableSink = this.mAudioFrameAvailableSink) == null) {
            return;
        }
        audioTrack.addAudioSink(audioFrameAvailableSink);
    }

    public void doStopAudioSource() {
        AudioManager.AudioRecordingCallback audioRecordingCallback;
        if (this.mAudioCapture != null) {
            AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
            if (audioDeviceModule != null && (audioRecordingCallback = this.mAudioRecordingCallback) != null) {
                audioDeviceModule.unRegisterAudioRecordingCallback(audioRecordingCallback);
            }
            destroyAudioTrack();
            RecorderManager recorderManager = this.mRecorderManager;
            if (recorderManager != null) {
                recorderManager.setupAudioSource(null);
            }
            reportLiveCoreInfo(9, 0, 0);
        }
    }

    public void doStopVideoSource() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Call stopVideoCapture. VideoCaptureDevice: ");
        sb.append(this.mLiveStreamBuilder.getVideoCaptureDevice());
        AVLog.logKibana(4, "LiveStream", StringBuilderCache.release(sb), null);
        destroyVideoTrack();
    }

    public String getRtmpTcUrl() {
        if (isUsingOptimizedUrl() || this.mLiveStreamBuilder.isEnableLocalIPTransfer()) {
            String originUrl = getOriginUrl();
            try {
                return originUrl.substring(0, originUrl.lastIndexOf(47) + 1);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.liv5", "grtmtcur", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return null;
            }
        }
        return null;
    }

    public String getStreamUniqueId() {
        if (!TextUtils.isEmpty(this.mStreamUuid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mStreamUuid);
            sb.append(".");
            sb.append(this.mUrlPriority);
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    public int getVideoGop() {
        LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
        if (liveStreamBuilder == null) {
            return 0;
        }
        float videoGopSec = liveStreamBuilder.getVideoGopSec();
        int videoGop = this.mLiveStreamBuilder.getVideoGop();
        int videoFps = this.mLiveStreamBuilder.getVideoFps();
        if (videoGopSec > 0.0f) {
            return Math.round(videoGopSec * videoFps);
        }
        if (videoGop > 0) {
            return videoGop;
        }
        this.mLiveStreamBuilder.setVideoGopSec(2.0f);
        int i = videoFps * 2;
        this.mLiveStreamBuilder.setVideoGop(i);
        return i;
    }

    public boolean onCanEncodeStream() {
        if (this.mStatus.get() == 2) {
            boolean z = true;
            if (this.mLiveStreamBuilder.getVideoCaptureDevice() != 0) {
                C625770OZo c625770OZo = this.mVideoCapturer;
                if (c625770OZo != null && c625770OZo.n == 1) {
                    z = true;
                } else {
                    return false;
                }
            }
            if (this.mLiveStreamBuilder.getAudioCaptureDevice() != 0) {
                AudioCapturer audioCapturer = this.mAudioCapture;
                if (audioCapturer == null || audioCapturer.status() != 1) {
                    return false;
                }
                return true;
            }
            return z;
        }
        return false;
    }

    public void onRtmpConncted() {
        this.mStatus.set(2);
        if (onCanEncodeStream()) {
            addTrackToEncodeStream();
        }
        this.mRtmpReConnectCounts = 0;
        if (isUsingOptimizedUrl()) {
            this.mOptUrlReachable = 1;
        } else {
            this.mUriReachable = 1;
        }
        reportLiveCoreInfo(2, 0, 0);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void pause() {
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new PrivacyCertManager.RunnableWithCert(new Runnable() { // from class: X.0OZ5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.doBackgroundPause();
                }
            }, new int[]{0, 1}));
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void requestKeyFrame() {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mWorkThreadHandler.getLooper())) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OYt
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.requestKeyFrame();
                }
            });
            return;
        }
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null) {
            mediaEncodeStream.requestIDRFrame();
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void resume() {
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new PrivacyCertManager.RunnableWithCert(new Runnable() { // from class: X.0OYx
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.doBackgroundResume();
                }
            }, new int[]{1, 0}));
        }
    }

    public void sendConnectResultWhenConnected() {
        if (this.mStreamLogService != null) {
            if (this.mFirstConnectAction) {
                this.mFirstConnectAction = false;
                sendSourceToLiveStreamEventTracker(1, 0, 0, 0L, null);
            }
            int i = this.mHasFirstConnected;
            this.mHasFirstConnected = 1;
            sendResultToLiveStreamEventTracker(1, getCurrentRetryCount(), getStreamRetryCount());
            this.mStreamLogService.onRTMPConnectResult(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void startAudioCapture() {
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new PrivacyCertManager.RunnableWithCert(new Runnable() { // from class: X.0OZ1
                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.lambda$startAudioCapture$8();
                }
            }, new int[]{1}));
        } else {
            AVLog.ioe("LiveStream", "Try to start audio capture while mStatus is STATUS_END");
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void startVideoCapture() {
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new PrivacyCertManager.RunnableWithCert(new Runnable() { // from class: X.0OYq
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$startVideoCapture$7();
                }
            }, new int[]{0}));
        } else {
            AVLog.ioe("LiveStream", "Try to start video capture while mStatus is STATUS_END");
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void stop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stop,status:");
        sb.append(this.mStatus.get());
        AVLog.logKibana(4, "LiveStream", StringBuilderCache.release(sb), null);
        if (this.mStatus.get() != 7) {
            if (this.mEnableAbortRequest) {
                abortRequest();
            }
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.14
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LiveStream liveStream = LiveStream.this;
                    liveStream.mEnalbeReconnect = false;
                    liveStream.reportPushStreamResult();
                    PushStreamStallRecorder pushStreamStallRecorder = LiveStream.this.mPushStreamStallRecorder;
                    if (pushStreamStallRecorder != null) {
                        pushStreamStallRecorder.stop();
                    }
                    LiveStreamLogService liveStreamLogService = LiveStream.this.mStreamLogService;
                    if (liveStreamLogService != null) {
                        liveStreamLogService.stopPeriodReport();
                    }
                    LiveStream.this.doStop("CallStop");
                }
            });
        }
    }

    private void destroyAudioTrack() {
        AudioTrack audioTrack;
        this.mReportFence.writeLock().lock();
        IAudioRecordManager iAudioRecordManager = this.mAudioRecordManager;
        if (iAudioRecordManager != null) {
            iAudioRecordManager.release();
            this.mAudioRecordManager = null;
        }
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null && (audioTrack = this.mAudioTrack) != null) {
            mediaEncodeStream.removeTrack(audioTrack);
            removeStreamsFromEncodeStream(false);
        }
        AudioCapturer audioCapturer = this.mAudioCapture;
        if (audioCapturer != null) {
            audioCapturer.setCalculatePcmPowerEventObserver(null);
            this.mAudioCapture.pause();
            this.mAudioCapture.stop();
            AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
            if (audioDeviceModule != null && audioDeviceModule.isExternalRecording()) {
                this.mAudioDeviceModule.stopRecording();
            }
            this.mAudioCapture.release();
            this.mAudioCapture = null;
            AVLog.ioi("LiveStream", "Stop audio capture success");
        }
        if (this.mAudioTrack != null) {
            removeCapturedAudioFrameSinks();
            this.mAudioTrack.setAudioProcessor(null);
            this.mAudioTrack.release();
            this.mAudioTrack = null;
        }
        this.mReportFence.writeLock().unlock();
    }

    private void initVideoCapturerPauseSetting() {
        boolean z;
        AVLog.ioi("LiveStream", "initVideoCapturerPauseSetting()");
        C625770OZo c625770OZo = this.mVideoCapturer;
        int pauseFps = this.mLiveStreamBuilder.getPauseFps();
        c625770OZo.getClass();
        if (pauseFps > 0 && pauseFps < 15) {
            c625770OZo.Z = pauseFps;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setBackgroundFps: ");
            sb.append(pauseFps);
            AVLog.ioi("LiveStreamVideoCapture", StringBuilderCache.release(sb));
        }
        this.mVideoCapturer.L0 = this.mLiveStreamBuilder.isPauseDisableEffectSwitch();
        C625770OZo c625770OZo2 = this.mVideoCapturer;
        c625770OZo2.H0 = this.mFilterManager;
        int bgMode = this.mLiveStreamBuilder.getBgMode();
        c625770OZo2.q = bgMode;
        if (c625770OZo2.g1 && bgMode == 2) {
            z = true;
        } else {
            z = false;
        }
        c625770OZo2.p1 = z;
        IFilterManager iFilterManager = c625770OZo2.H0;
        if (iFilterManager != null && (iFilterManager instanceof FilterManager)) {
            ((FilterManager) iFilterManager).setBgModeLastFrameUseProcessedFrame(z);
        }
    }

    private void invalidateOptimizedUrl() {
        HashMap<String, String> map;
        if ((this.mDns != null || this.mStrategyDnsOptOpen) && (map = this.mOptUrlMap) != null && !map.isEmpty()) {
            String originUrl = getOriginUrl();
            if (!TextUtils.isEmpty(originUrl) && this.mOptUrlMap.containsKey(originUrl) && !this.mOptUrlMap.get(originUrl).equals("INVALID_URL")) {
                String str = this.mOptUrlMap.get(originUrl);
                this.mOptUrlMap.put(originUrl, "INVALID_URL");
                this.mOptUrlReachable = 0;
                this.mDnsOptOpen = false;
                this.mDnsOptHit = false;
                this.mEvaluatorSymbol = "";
                StringBuilder sb = StringBuilderCache.get();
                sb.append("optimized url ");
                sb.append(str);
                sb.append(" is invalidated.");
                AVLog.iow("LiveStream", StringBuilderCache.release(sb));
            }
        }
    }

    private void rateControlFpsAdjustStrategy() {
        int rcResultMetaVideoFps;
        if (this.mRcVersion == 1 && this.mRcFpsStrategyVersion == 1) {
            if (this.mPerformanceRatingVersion == 0) {
                rcResultMetaVideoFps = getRcResultMetaVideoFps(this.mPerformanceRatingVersion, -1);
            } else if (this.mPerformanceRatingVersion == 1) {
                rcResultMetaVideoFps = getRcResultMetaVideoFps(this.mPerformanceRatingVersion, this.mRcPerformanceRatingResult);
            } else if (this.mPerformanceRatingVersion == 2) {
                rcResultMetaVideoFps = getRcResultMetaVideoFps(this.mPerformanceRatingVersion, this.mExternalPerformanceRatingResult);
            } else {
                rcResultMetaVideoFps = 15;
            }
            int i = this.mRcResultMetaVideoFps;
            if (rcResultMetaVideoFps != i && rcResultMetaVideoFps > 0 && rcResultMetaVideoFps <= this.mRcTargetMaxFps) {
                this.mRcResultMetaVideoFps = rcResultMetaVideoFps;
                lambda$adaptVideoFpsForEncode$6(rcResultMetaVideoFps, "rate-control");
                reportFpsAdjust(i, rcResultMetaVideoFps, "rate-control");
            }
        }
    }

    private void reconnectWithBackoff() {
        LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
        if (liveStreamBuilder == null) {
            return;
        }
        long jMin = Math.min(liveStreamBuilder.getRtmpReconnectIntervalSeconds() * (1 << this.mRtmpReConnectCounts), liveStreamBuilder.getMaxReconnectInterval());
        if (liveStreamBuilder.getReconnectImmediately() && this.mRtmpReConnectCounts == 0) {
            this.mWorkThreadHandler.post(this.rtmpReconnectRunnable);
        } else {
            this.mWorkThreadHandler.postDelayed(this.rtmpReconnectRunnable, 1000 * jMin);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reconnect with backoff，interval: ");
        sb.append(jMin);
        sb.append(", immediately: ");
        sb.append(liveStreamBuilder.getReconnectImmediately());
        sb.append(", reconnect count: ");
        sb.append(this.mRtmpReConnectCounts);
        AVLog.iow("LiveStream", StringBuilderCache.release(sb));
    }

    private boolean startAudioSourceOnBackgroundOrMute() {
        if (this.mAudioCapture instanceof C626330Oai) {
            if (this.mPaused || this.mMuted) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("startAudioSourceOnBackgroundOrMute: paused ");
                sb.append(this.mPaused);
                sb.append(", muted ");
                sb.append(this.mMuted);
                AVLog.logKibana(4, "LiveStream", StringBuilderCache.release(sb), null);
                final C626330Oai c626330Oai = (C626330Oai) this.mAudioCapture;
                final boolean z = this.mPaused;
                final boolean z2 = this.mMuted;
                synchronized (c626330Oai) {
                    c626330Oai.e.post(new Runnable() { // from class: X.0Oaf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            boolean z3;
                            if (c626330Oai.C.get()) {
                                return;
                            }
                            if (!z2) {
                                if (z) {
                                }
                                c626330Oai.mADM.startRecording();
                                AVLog.iod("LiveStreamAudioCaptureFromADM", "start recording.");
                                c626330Oai.A = true;
                            }
                            c626330Oai.mADM.setMicMute(true);
                            if (z) {
                                C626330Oai c626330Oai2 = c626330Oai;
                                AudioDeviceModule audioDeviceModule = c626330Oai2.mADM;
                                if (c626330Oai2.d == 4) {
                                    z3 = true;
                                } else {
                                    z3 = false;
                                }
                                audioDeviceModule.disableLocalAudioStream(z3);
                                c626330Oai.mADM.pause();
                            }
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("startOnBackgroundOrMute: paused ");
                            sb2.append(z);
                            sb2.append(", muted ");
                            sb2.append(z2);
                            AVLog.iod("LiveStreamAudioCaptureFromADM", StringBuilderCache.release(sb2));
                            c626330Oai.mADM.startRecording();
                            AVLog.iod("LiveStreamAudioCaptureFromADM", "start recording.");
                            c626330Oai.A = true;
                        }
                    });
                }
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean startVideoSourceOnBackground() {
        if (this.mPaused) {
            if (this.mVideoCapturer.q != this.mLiveStreamBuilder.getBgMode()) {
                initVideoCapturerPauseSetting();
            }
            if (this.mLiveStreamBuilder.getBgMode() != 1) {
                AVLog.logKibana(4, "LiveStream", "startVideoSourceOnBackground", null);
                C625770OZo c625770OZo = this.mVideoCapturer;
                int videoCaptureWidth = this.mLiveStreamBuilder.getVideoCaptureWidth();
                int videoCaptureHeight = this.mLiveStreamBuilder.getVideoCaptureHeight();
                int videoCaptureFps = this.mLiveStreamBuilder.getVideoCaptureFps();
                c625770OZo.j = videoCaptureWidth;
                c625770OZo.k = videoCaptureHeight;
                c625770OZo.l = videoCaptureFps;
                synchronized (c625770OZo.o) {
                    if (c625770OZo.n == 1) {
                        return true;
                    }
                    c625770OZo.n = 1;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startOnBackground: width ");
                    sb.append(videoCaptureWidth);
                    sb.append(", height ");
                    sb.append(videoCaptureHeight);
                    sb.append(", fps ");
                    sb.append(videoCaptureFps);
                    AVLog.iod("LiveStreamVideoCapture", StringBuilderCache.release(sb));
                    c625770OZo.pause();
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public Transport createTransport() {
        String str;
        boolean z;
        String liveStreamUrl = getLiveStreamUrl();
        if (isRtmPush()) {
            if (this.mLiveStreamBuilder.getPushBase().useRtmPluginTransport) {
                str = "RtmPluginTransport";
            } else {
                str = "RTSV2Transport";
            }
        } else if ((isRtmpUrl(liveStreamUrl) || isRtmpsUrl(liveStreamUrl)) && this.mLiveStreamBuilder.getPushBase().useRtmpPluginTransport) {
            str = "RtmpPluginTransport";
        } else {
            str = "LibRTMPTransport";
        }
        boolean z2 = false;
        if (this.mLiveStreamBuilder.getVideoCaptureDevice() != 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.mLiveStreamBuilder.getAudioCaptureDevice() != 0) {
            z2 = true;
        }
        return new LibRTMPTransport(true, z, z2, str, 2, getNativeVeLivePusher());
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IAudioRecordManager getAudioRecorderMgr() {
        if (this.mAudioRecordManager == null) {
            try {
                Constructor constructor = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.avframework.livestreamv2.core.audiorecord.AudioRecordManager").getConstructor(MediaEngineFactory.class, AudioCapturer.class, IVideoEffectProcessor.class);
                constructor.setAccessible(true);
                Object[] objArr = new Object[3];
                objArr[0] = this.mMediaEngineFactory;
                objArr[1] = this.mAudioCapture;
                IVideoEffectProcessor videoEffectProcessor = this.effectProcessor;
                if (videoEffectProcessor == null) {
                    videoEffectProcessor = this.mFilterManager.getVideoEffectProcessor();
                }
                objArr[2] = videoEffectProcessor;
                this.mAudioRecordManager = (IAudioRecordManager) constructor.newInstance(objArr);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.liv5", "gaurec9mg", "java/lang/Throwable", ProfileManager.VERSION);
                AVLog.iow("LiveStream", "AudioRecordManager not found !! ");
            }
        }
        return this.mAudioRecordManager;
    }

    public void onReleaseSafe() {
        AudioFrameAvailableSink audioFrameAvailableSink = this.mAudioFrameAvailableSink;
        if (audioFrameAvailableSink != null) {
            audioFrameAvailableSink.release();
            this.mAudioFrameAvailableSink = null;
        }
        TextureFrameAvailableSink textureFrameAvailableSink = this.mTextureFrameAvailableSink;
        if (textureFrameAvailableSink != null) {
            textureFrameAvailableSink.release();
            this.mTextureFrameAvailableSink = null;
        }
        IFilterManager iFilterManager = this.mFilterManager;
        if (iFilterManager != null) {
            if (iFilterManager instanceof FilterManager) {
                AudioFrameAvailableSink audioFrameAvailableSink2 = this.mAudioFrameAvailableSink;
                if (audioFrameAvailableSink2 != null) {
                    audioFrameAvailableSink2.removeListener((FilterManager) iFilterManager);
                }
                ((NativeObject) this.mFilterManager).release();
                this.mEffectInited = false;
            }
            this.mFilterManager = null;
        }
        MediaEngineFactory mediaEngineFactory = this.mMediaEngineFactory;
        if (mediaEngineFactory != null) {
            mediaEngineFactory.release();
            this.mMediaEngineFactory = null;
        }
        IAudioFilterManager iAudioFilterManager = this.mAudioFilterManager;
        if (iAudioFilterManager != null) {
            iAudioFilterManager.release();
            this.mAudioFilterManager = null;
        }
        this.mStatus.set(7);
    }

    @Override // X.InterfaceC625910Oa2
    public void onVideoCaptureStarted() {
        if (this.mCameraReceivedErrrCode) {
            this.mCameraReceivedErrrCode = false;
            AVLog.logKibana(6, "LiveStream", "retrying start camera success!!", null);
            reportLiveCoreInfo(45, 0, 0);
        }
        RecorderManager recorderManager = this.mRecorderManager;
        if (recorderManager != null) {
            VideoSink sharedSink = recorderManager.getSharedSink();
            VideoTrack videoTrack = this.mVideoTrack;
            if (videoTrack != null && sharedSink != null) {
                videoTrack.addVideoSink(sharedSink);
            }
        }
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.29
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (LiveStream.this.onCanEncodeStream()) {
                    LiveStream.this.addTrackToEncodeStream();
                }
            }
        });
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.30
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    int validCaptureFps;
                    int videoCaptureDevice;
                    C625770OZo c625770OZo = LiveStream.this.mVideoCapturer;
                    if (c625770OZo != null) {
                        CameraVideoCapturer cameraVideoCapturerLIZIZ = c625770OZo.LIZIZ();
                        if (cameraVideoCapturerLIZIZ != null) {
                            validCaptureFps = cameraVideoCapturerLIZIZ.getValidCaptureFps();
                        } else {
                            validCaptureFps = c625770OZo.l;
                        }
                    } else {
                        validCaptureFps = 0;
                    }
                    LiveStream liveStream = LiveStream.this;
                    C625770OZo c625770OZo2 = liveStream.mVideoCapturer;
                    if (c625770OZo2 != null) {
                        videoCaptureDevice = c625770OZo2.f;
                    } else {
                        videoCaptureDevice = liveStream.mLiveStreamBuilder.getVideoCaptureDevice();
                    }
                    liveStream.reportLiveCoreInfo(5, videoCaptureDevice, validCaptureFps);
                }
            });
        }
    }

    public void rateControlFpsDetect() {
        int targetMinFps;
        int i;
        if (this.mRcFpsDetectFrequency > 0 && this.mRcFpsAdjustFrequency > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            if (jCurrentTimeMillis - this.mRcFpsDetectTime > this.mRcFpsAdjustFrequency && (i = this.mRcTargetMinFpsCount) != 0 && this.mThroughputVideoFpsCount != 0) {
                this.mRcFpsDetectTime = jCurrentTimeMillis;
                this.mRcTargetMinFps = this.mRcTargetMinFpsSum / i;
                this.mThroughputVideoFps = this.mThroughputVideoFpsSum / this.mThroughputVideoFpsCount;
                this.mRcTargetMinFpsSum = 0;
                this.mRcTargetMinFpsCount = 0;
                this.mThroughputVideoFpsSum = 0;
                this.mThroughputVideoFpsCount = 0;
                rateControlFpsAdjustStrategy();
                return;
            }
            SITICalculator sITICalculator = this.mSITICalculator;
            if (sITICalculator != null && (targetMinFps = sITICalculator.getTargetMinFps()) > 0 && targetMinFps < this.mRcTargetMaxFps) {
                this.mRcTargetMinFpsSum += targetMinFps;
                this.mRcTargetMinFpsCount++;
            }
            int i2 = this.mSingleFrameTime;
            if (i2 == 0) {
                return;
            }
            this.mThroughputVideoFpsSum += Math.min(1000 / i2, this.mRcTargetMaxFps);
            this.mThroughputVideoFpsCount++;
        }
    }

    private String chooseAudioEncode() {
        boolean z;
        if (this.mAvailableAudioEncoders == null) {
            String strGetSupportedFormats = this.mAudioEncoderFactory.GetSupportedFormats();
            if (strGetSupportedFormats != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Supports audio encoder list: ");
                sb.append(strGetSupportedFormats);
                AVLog.d("LiveStream", StringBuilderCache.release(sb));
                this.mAvailableAudioEncoders = strGetSupportedFormats.split(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
            } else {
                throw new AndroidRuntimeException("Not found any valid audio encoder");
            }
        }
        String[] strArr = this.mAvailableAudioEncoders;
        int length = strArr.length;
        int i = 0;
        while (true) {
            if (i < length) {
                if (!TextUtils.isEmpty(strArr[i])) {
                    z = true;
                    break;
                }
                i++;
            } else {
                z = false;
                break;
            }
        }
        if (!z) {
            return null;
        }
        while (true) {
            if (this.mLiveStreamBuilder.getAudioEncoder() == 3) {
                for (String str : this.mAvailableAudioEncoders) {
                    if (str.contains("audio_type=audio/aac")) {
                        return "audio/aac";
                    }
                }
                AVLog.iow("LiveStream", "ffmpeg audio encoder not found, try fdk-aac.");
                this.mLiveStreamBuilder.setAudioEncoder(1);
            } else if (this.mLiveStreamBuilder.getAudioEncoder() == 2) {
                for (String str2 : this.mAvailableAudioEncoders) {
                    if (str2.contains("audio_type=audio/mp4a-latm")) {
                        return "audio/mp4a-latm";
                    }
                }
                AVLog.iow("LiveStream", "MediaCodec aac encoder not found, try fdk-aac.");
                this.mLiveStreamBuilder.setAudioEncoder(1);
            } else {
                if (this.mLiveStreamBuilder.getAudioEncoder() == 1) {
                    for (String str3 : this.mAvailableAudioEncoders) {
                        if (str3.contains("audio_type=audio/faac")) {
                            return "audio/faac";
                        }
                    }
                    AVLog.iow("LiveStream", "fdk-aac audio encoder not found, break.");
                    return null;
                }
                if (this.mLiveStreamBuilder.getAudioEncoder() == 4) {
                    for (String str4 : this.mAvailableAudioEncoders) {
                        if (str4.contains("audio_type=audio/fdkaac-plugin")) {
                            return "audio/fdkaac-plugin";
                        }
                    }
                    AVLog.iow("LiveStream", "core-fdk-aac audio encoder not found, break.");
                    return null;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doBackgroundPause() {
        int bgMode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Switch to background: VideoCaptureDevice ");
        sb.append(getCurrentCaptureDevice(true));
        sb.append(", AudioCaptureDevice ");
        sb.append(getCurrentCaptureDevice(false));
        sb.append(", BgMode ");
        LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
        if (liveStreamBuilder == null) {
            bgMode = -1;
        } else {
            bgMode = liveStreamBuilder.getBgMode();
        }
        sb.append(bgMode);
        sb.append(", status ");
        sb.append(this.mStatus.get());
        sb.append(", VideoCaptureStatus ");
        sb.append(getCurrentCaptureStatus());
        String strRelease = StringBuilderCache.release(sb);
        AVLog.ioi("LiveStream", strRelease);
        AVLog.logKibana(5, "LiveStream", strRelease, null);
        this.mPaused = true;
        LiveStreamBuilder liveStreamBuilder2 = this.mLiveStreamBuilder;
        if (this.mStatus.get() != 7 && liveStreamBuilder2 != null) {
            C625770OZo c625770OZo = this.mVideoCapturer;
            if (c625770OZo != null && c625770OZo.q != liveStreamBuilder2.getBgMode()) {
                initVideoCapturerPauseSetting();
            }
            if (this.mVideoCapturer != null && liveStreamBuilder2.getBgMode() != 1) {
                this.mVideoCapturer.pause();
            }
            IFilterManager iFilterManager = this.mFilterManager;
            if (iFilterManager != null) {
                iFilterManager.pauseEffect();
            }
            AudioCapturer audioCapturer = this.mAudioCapture;
            if (audioCapturer != null && (audioCapturer instanceof C626160OaR) && this.mLiveStreamBuilder.getBgMode() != 1 && !this.mLiveStreamBuilder.isAllowMicCaptureOnBackground()) {
                checkAudioCaptureCert(false);
                ((C626160OaR) this.mAudioCapture).LJIILIIL();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$15() {
        AudioTrack audioTrack;
        VideoTrack videoTrack;
        AVLog.ioi("LiveStream", "livestream release");
        this.mPaused = false;
        this.mMuted = false;
        VideoEncoderFactory videoEncoderFactory = this.mVideoEncoderFactory;
        if (videoEncoderFactory != null) {
            videoEncoderFactory.release();
            this.mVideoEncoderFactory = null;
        }
        AudioEncoderFactory audioEncoderFactory = this.mAudioEncoderFactory;
        if (audioEncoderFactory != null) {
            audioEncoderFactory.release();
            this.mAudioEncoderFactory = null;
        }
        AudioDecoderFactory audioDecoderFactory = this.mAudioDecoderFactory;
        if (audioDecoderFactory != null) {
            audioDecoderFactory.release();
            this.mAudioDecoderFactory = null;
        }
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            audioDeviceModule.setAudioProcessor(null);
        }
        PushStreamStallRecorder pushStreamStallRecorder = this.mPushStreamStallRecorder;
        if (pushStreamStallRecorder != null) {
            pushStreamStallRecorder.release();
            this.mPushStreamStallRecorder = null;
        }
        TEBundle tEBundle = this.pushStallConfigBundle;
        if (tEBundle != null) {
            tEBundle.release();
            this.pushStallConfigBundle = null;
        }
        ABRManager aBRManager = this.mABRManager;
        if (aBRManager != null) {
            aBRManager.release();
            this.mABRManager = null;
        }
        BandwidthCoordinator bandwidthCoordinator = this.mBwCoordinator;
        if (bandwidthCoordinator != null) {
            bandwidthCoordinator.release();
            this.mBwCoordinator = null;
        }
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null && (videoTrack = this.mVideoTrack) != null) {
            mediaEncodeStream.removeTrack(videoTrack);
            removeStreamsFromEncodeStream(true);
        }
        MediaEncodeStream mediaEncodeStream2 = this.mMediaEncodeStream;
        if (mediaEncodeStream2 != null && (audioTrack = this.mAudioTrack) != null) {
            mediaEncodeStream2.removeTrack(audioTrack);
            removeStreamsFromEncodeStream(false);
        }
        MediaEncodeStream mediaEncodeStream3 = this.mMediaEncodeStream;
        if (mediaEncodeStream3 != null) {
            mediaEncodeStream3.registerObserver(null);
            this.mMediaEncodeStream.release();
            this.mMediaEncodeStream = null;
        }
        AudioDecodeFrameSink audioDecodeFrameSink = this.mAudioDecodeFrameSink;
        if (audioDecodeFrameSink != null) {
            audioDecodeFrameSink.release();
            this.mAudioDecodeFrameSink = null;
        }
    }

    private void rtmpReconnect() throws JSONException {
        if (this.mStatus.get() != 8 && this.mStatus.get() != 7) {
            this.mStatus.set(3);
            this.mStreamLogService.onReconnect();
            int i = this.mRtmpReConnectCounts + 1;
            this.mRtmpReConnectCounts = i;
            if (!this.mAbkeyEnableProtocolDownGrade) {
                this.mProtocolDownGradeFlag = false;
            }
            reportLiveCoreInfo(15, i, 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Reconnect with ");
            sb.append(getLiveStreamUrl());
            sb.append(", current reconnect count ");
            sb.append(this.mRtmpReConnectCounts);
            AVLog.ioi("LiveStream", StringBuilderCache.release(sb));
            if (this.mStatus.get() != 2 && this.mStatus.get() != 3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mStatus status is ");
                sb2.append(this.mStatus.get());
                sb2.append(" on rtmpReconnect");
                AVLog.ioe("LiveStream", StringBuilderCache.release(sb2));
                doStop("RtmpReconnectNewRound");
                return;
            }
            destroyEncodeStream("RtmpReconnectNewRound");
            if (!this.mLiveStreamBuilder.getInteract().enablePushStreamSwitchAfterServerMixStream) {
                updateUrlPriority();
            }
            getOptimizedUrl();
            if (this.mRtmpqDownGrade && !this.mProtocolDownGradeFlag) {
                checkProtocolDownGrade();
            }
            createEncoderStream();
            setupTransport();
            MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
            if (mediaEncodeStream == null) {
                return;
            }
            mediaEncodeStream.start();
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Try to reconnect rtmp while mStatus is ");
        sb3.append(this.mStatus.get());
        AVLog.ioe("LiveStream", StringBuilderCache.release(sb3));
        reportLiveCoreError(1, -103, new Exception("Error status call on rtmpReconnect"));
    }

    private void setTransportBaseParams() {
        TEBundle tEBundle;
        Transport transport = this.mRTMPTransport;
        if (transport != null && (tEBundle = this.mTransportOpt) != null) {
            tEBundle.setLong("rtmp_init_video_bitrate", this.mLiveStreamBuilder.getVideoBitrate());
            this.mTransportOpt.setLong("rtmp_max_video_bitrate", this.mLiveStreamBuilder.getVideoMaxBitrate());
            this.mTransportOpt.setLong("rtmp_min_video_bitrate", this.mLiveStreamBuilder.getVideoMinBitrate());
            this.mTransportOpt.setInt("video_width", this.mLiveStreamBuilder.getVideoWidth());
            this.mTransportOpt.setInt("video_height", this.mLiveStreamBuilder.getVideoHeight());
            this.mTransportOpt.setInt("video_fps", this.mLiveStreamBuilder.getVideoFps());
            this.mTransportOpt.setBool("transport_enable_new_update_send_cache_config", this.mLiveStreamBuilder.getPushBase().newSendCacheConfig);
            this.mTransportOpt.setBool("video_enable_accelera", this.mLiveStreamBuilder.isEnableVideoEncodeAccelera());
            if (this.mLiveStreamBuilder.isNetFpsAdaptiveEnable()) {
                updateRtmpCacheCfg(this.mLiveStreamBuilder.getRtmpCacheCfgParams().LIZ);
            }
            transport.setParameter(this.mTransportOpt);
        }
    }

    private void setupEncodeBaseParam() {
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null && this.mEncodeStreamOpt != null) {
            updateLiveParamChangeForInteract();
            this.mEncodeStreamOpt.setString("video_type", chooseVideoEncode());
            this.mEncodeStreamOpt.setBool("video_enable_accelera", this.mLiveStreamBuilder.isEnableVideoEncodeAccelera());
            this.mEncodeStreamOpt.setInt("video_width", this.mLiveStreamBuilder.getVideoWidth());
            this.mEncodeStreamOpt.setInt("video_height", this.mLiveStreamBuilder.getVideoHeight());
            this.mEncodeStreamOpt.setLong("video_min_bitrate", this.mLiveStreamBuilder.getVideoMinBitrate());
            this.mEncodeStreamOpt.setLong("video_max_bitrate", this.mLiveStreamBuilder.getVideoMaxBitrate());
            this.mEncodeStreamOpt.setInt("video_fps", this.mLiveStreamBuilder.getVideoFps());
            this.mEncodeStreamOpt.setBool("vmixer_planar_render", this.mPublishPlanarRender);
            this.mEncodeStreamOpt.setBool("vmixer_redraw_with_rect_size", this.mLiveStreamBuilder.getPushBase().videoMixerRedrawWithRectSize);
            this.mEncodeStreamOpt.setBool("vmixer_disable_mix_when_single_layer_only", this.mLiveStreamBuilder.getPushBase().disableMixWhenSingleLayerOnly);
            this.mEncodeStreamOpt.setBool("vmixer_auto_fit_alpha_planar", this.mLiveStreamBuilder.getPushBase().enableAutoFitAlphaPlanar);
            JSONObject jSONObjectLIZ = this.mLiveStreamBuilder.getPushBase().LIZ();
            if (jSONObjectLIZ != null) {
                this.mEncodeStreamOpt.setString("videoEncoderStrategy", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
            }
            if (!this.mLiveStreamBuilder.getPushBase().enableHardwareQPSetting) {
                this.mEncodeStreamOpt.setBool("enable_video_qp_range", this.mLiveStreamBuilder.getPushBase().enableHardwareQPSetting);
            }
            TEBundle roiSettings = this.mLiveStreamBuilder.getRoiSettings();
            if (roiSettings != null) {
                this.mEncodeStreamOpt.setBundle("roi_settings", roiSettings);
            }
            this.mEncodeStreamOpt.setInt("video_cae_category", getCurCplxCategory());
            mediaEncodeStream.setParameter(this.mEncodeStreamOpt);
        }
    }

    private void setupMixerParameter() {
        AudioMixer audioMixer = this.mMediaEncodeStream.getAudioMixer();
        VideoMixer videoMixer = this.mMediaEncodeStream.getVideoMixer();
        audioMixer.setEnable(this.mAudioMixer);
        videoMixer.setEnable(this.mVideoMixer);
        if (this.mLiveStreamBuilder.getPushBase().isScreenRecordDisableMixer && this.mLiveStreamBuilder.getVideoCaptureDevice() == 3) {
            videoMixer.setEnable(false);
        }
        TEBundle tEBundle = new TEBundle();
        videoMixer.getParameter(tEBundle);
        tEBundle.setInt("vmixer_bg_color", this.mVideoMixBgColor);
        tEBundle.setBool("vmixer_planar_render", this.mPublishPlanarRender);
        tEBundle.setBool("draw_with_diff_size", true);
        tEBundle.setBool("vmixer_redraw_with_rect_size", this.mLiveStreamBuilder.getPushBase().videoMixerRedrawWithRectSize);
        tEBundle.setBool("vmixer_disable_mix_when_single_layer_only", this.mLiveStreamBuilder.getPushBase().disableMixWhenSingleLayerOnly);
        tEBundle.setBool("vmixer_auto_fit_alpha_planar", this.mLiveStreamBuilder.getPushBase().enableAutoFitAlphaPlanar);
        tEBundle.setBool("vmixer_deliver_on_thread", this.mLiveStreamBuilder.getPushBase().videoMixerAlwaysDeliverOnThread);
        videoMixer.setParameter(tEBundle);
        tEBundle.release();
    }

    public void addTrackToEncodeStream() {
        AudioTrack audioTrack;
        VideoTrack videoTrack;
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null && (videoTrack = this.mVideoTrack) != null) {
            if (!this.mOptimizedRemoveTrack) {
                mediaEncodeStream.removeTrack(videoTrack);
                removeStreamsFromEncodeStream(true);
            }
            this.mMediaEncodeStream.addTrack(this.mVideoTrack);
            this.mMediaEncodeStream.setOriginVideoTrack(this.mVideoTrack.id());
            reportLiveCoreInfo(40, 0, 0);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setOriginVideoTrack to:");
            sb.append(this.mVideoTrack.id());
            sb.append(",Orig Track is:");
            sb.append(getOriginInputVideoStream().name());
            AVLog.iow("LiveStream-StreamTrace", StringBuilderCache.release(sb));
            addStreamsToEncodeStream(true);
            this.mMediaEncodeStream.setVideoMixerDescription(this.mVideoTrack.id(), this.mOriginVideoStreamDescription);
            lambda$adaptVideoFpsForEncode$6(0, null);
        }
        MediaEncodeStream mediaEncodeStream2 = this.mMediaEncodeStream;
        if (mediaEncodeStream2 != null && (audioTrack = this.mAudioTrack) != null) {
            if (!this.mOptimizedRemoveTrack) {
                mediaEncodeStream2.removeTrack(audioTrack);
                removeStreamsFromEncodeStream(false);
            }
            this.mMediaEncodeStream.addTrack(this.mAudioTrack);
            this.mMediaEncodeStream.setOriginAudioTrack(this.mAudioTrack.id());
            reportLiveCoreInfo(41, 0, 0);
            addStreamsToEncodeStream(false);
            this.mMediaEncodeStream.setAudioMixerDescription(this.mAudioTrack.id(), this.mOriginAudioStreamDescription);
            AudioCapturer audioCapturer = this.mAudioCapture;
            if (audioCapturer != null) {
                audioCapturer.resume();
            }
        }
        IAudioFilterManager iAudioFilterManager = this.mAudioFilterManager;
        if (iAudioFilterManager != null) {
            iAudioFilterManager.start();
        }
    }

    public void doStart() {
        boolean z = true;
        if (this.mStatus.get() == 8) {
            AVLog.ioe("LiveStream", "Try to start live stream while mStatus is STATUS_ERROR");
            reportLiveCoreError(1, -102, new Exception("Error status call on start"));
            return;
        }
        if (this.mStatus.get() != 3 && this.mStatus.get() != 2) {
            this.mStatus.set(3);
            if (this.mPushStreamStart) {
                this.mPushStreamStart = false;
                this.mStreamLogService.reportPushStreamResultLater();
                PushStreamStallRecorder pushStreamStallRecorder = this.mPushStreamStallRecorder;
                if (pushStreamStallRecorder != null) {
                    pushStreamStallRecorder.start();
                }
            }
            this.mRtmpReConnectCounts = 0;
            this.mUriReachable = -1;
            this.mOptUrlReachable = -1;
            C0OYZ nodeOptParams = this.mLiveStreamBuilder.getNodeOptParams();
            if (nodeOptParams != null) {
                boolean zLJFF = nodeOptParams.LJFF();
                this.mStrategyDnsOptOpen = zLJFF;
                if (zLJFF && this.mOptUrlMap == null) {
                    this.mOptUrlMap = new HashMap<>();
                    AVLog.ioe("LiveStream", "dostart mOptUrlMap is not null");
                }
            }
            if (this.mDns == null && !this.mStrategyDnsOptOpen) {
                z = false;
            }
            this.mDnsOptOpen = z;
            this.mDnsOptHit = false;
            this.mEvaluatorSymbol = "";
            updateUrlPriority();
            getOptimizedUrl();
            createEncoderStream();
            setupTransport();
            MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
            if (mediaEncodeStream != null) {
                mediaEncodeStream.start();
            }
        }
    }

    public void doStartVideoSource() {
        PreMixControl preMixControl;
        if (this.mStatus.get() == 8) {
            AVLog.ioe("LiveStream", "Try to start video capture while mStatus is STATUS_ERROR");
            reportLiveCoreError(1, -101, new Exception("Error status call on start"));
            return;
        }
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null && c625770OZo.n == 1) {
            AVLog.iow("LiveStream", "Already start video capture");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Call startVideoCapture. VideoCaptureDevice");
        sb.append(this.mLiveStreamBuilder.getVideoCaptureDevice());
        AVLog.logKibana(4, "LiveStream", StringBuilderCache.release(sb), null);
        creatVideoTrack();
        if (this.mVideoTrack != null && this.mRenderView != null) {
            if ((this.mFilterManager instanceof FilterManager) && getLiveStreamBuilder().getPreviewRenderSinkSkipJni() && ((preMixControl = this.mPreMixControl) == null || !preMixControl.isEnablePreMix())) {
                this.videoFrameDispatcher.addVideoSink(VideoFrameDispatcher.SinkType.TYPE_PREVIEW_RENDER_SINK, this.mRenderView);
            } else {
                this.mVideoTrack.addVideoSink(this.mRenderView);
            }
        }
        if (this.mVideoCapturer != null) {
            reportLiveCoreInfo(4, 0, 0);
            this.mVideoCapturer.p = this.mLiveStreamBuilder.getScreenCaptureIntent();
            adaptedVideoResolution(this.mLiveStreamBuilder.getCaptureAdaptedWidth(), this.mLiveStreamBuilder.getCaptureAdaptedHeight(), this.mLiveStreamBuilder.getVideoFps());
            if (!startVideoSourceOnBackground()) {
                this.mVideoCapturer.start(this.mLiveStreamBuilder.getVideoCaptureWidth(), this.mLiveStreamBuilder.getVideoCaptureHeight(), this.mLiveStreamBuilder.getVideoCaptureFps());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0032 A[PHI: r1
      0x0032: PHI (r1v5 java.lang.String) = (r1v0 java.lang.String), (r1v7 java.lang.String) binds: [B:50:0x00be, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getLiveStreamUrl() {
        /*
            r7 = this;
            java.lang.String r3 = r7.getOriginUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            java.lang.String r2 = "INVALID_URL"
            if (r0 != 0) goto La4
            boolean r0 = r7.mDnsOptOpen
            if (r0 == 0) goto La4
            boolean r0 = r7.mDnsOptHit
            if (r0 == 0) goto La4
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r7.mOptUrlMap
            if (r0 == 0) goto La4
            boolean r0 = r0.containsKey(r3)
            if (r0 == 0) goto La4
            java.util.HashMap<java.lang.String, java.lang.String> r0 = r7.mOptUrlMap
            java.lang.Object r1 = r0.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L33
            boolean r0 = r1.equals(r2)
            if (r0 != 0) goto L33
        L32:
            r3 = r1
        L33:
            java.lang.String r2 = r7.getDisPatchedUrl(r3)
            boolean r0 = r7.enableRtmpRedirect()
            if (r0 == 0) goto L3f
            java.lang.String r2 = r7.mRtmpRedirectUrl
        L3f:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L57
            long r5 = r7.mUrlPriority
            r3 = 0
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 == 0) goto L57
            java.lang.String r1 = "pri"
            java.lang.String r0 = java.lang.String.valueOf(r5)
            java.lang.String r2 = com.ss.avframework.livestreamv2.utils.UrlUtils.AddParam(r2, r1, r0)
        L57:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L71
            java.lang.String r0 = r7.getStreamUniqueId()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L71
            java.lang.String r1 = "_session_id"
            java.lang.String r0 = r7.getStreamUniqueId()
            java.lang.String r2 = com.ss.avframework.livestreamv2.utils.UrlUtils.AddParam(r2, r1, r0)
        L71:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L91
            boolean r0 = r7.isRtsUrl(r2)
            if (r0 == 0) goto L91
            com.ss.avframework.livestreamv2.LiveStreamBuilder r0 = r7.mLiveStreamBuilder
            boolean r0 = r0.isEnableAddRtmNackList()
            if (r0 == 0) goto L91
            com.ss.avframework.livestreamv2.LiveStreamBuilder r0 = r7.mLiveStreamBuilder
            java.lang.String r1 = r0.getRtmNackListParam()
            java.lang.String r0 = "nack_list_param"
            java.lang.String r2 = com.ss.avframework.livestreamv2.utils.UrlUtils.AddParam(r2, r0, r1)
        L91:
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto La3
            com.ss.avframework.livestreamv2.LiveStreamAutoRepushManager r0 = r7.mAutoRepushManager
            if (r0 == 0) goto La3
            java.lang.String r1 = "autoRepush"
            java.lang.String r0 = "True"
            java.lang.String r2 = com.ss.avframework.livestreamv2.utils.UrlUtils.AddParam(r2, r1, r0)
        La3:
            return r2
        La4:
            boolean r0 = r7.mDnsOptHit
            if (r0 != 0) goto L33
            com.ss.avframework.livestreamv2.LiveStreamBuilder r0 = r7.mLiveStreamBuilder
            boolean r0 = r0.isEnableLocalIPTransfer()
            if (r0 == 0) goto L33
            java.lang.String r1 = r7.getLocalCacheTransferUrl(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L33
            boolean r0 = r1.equals(r2)
            if (r0 != 0) goto L33
            goto L32
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.LiveStream.getLiveStreamUrl():java.lang.String");
    }

    public void getOptimizedUrl() {
        HashMap<String, String> map;
        String str;
        String originUrl = getOriginUrl();
        if (TextUtils.isEmpty(originUrl)) {
            return;
        }
        boolean zIsNodeOptDisabled = isNodeOptDisabled(originUrl);
        if ((this.mDns == null && !this.mStrategyDnsOptOpen) || zIsNodeOptDisabled) {
            StringBuilder sb = new StringBuilder("Dns optimize disabled: mDns ");
            sb.append(this.mDns);
            sb.append(", mStrategyDnsOptOpen ");
            sb.append(this.mStrategyDnsOptOpen);
            sb.append(", protocol ");
            if (zIsNodeOptDisabled) {
                str = "unsupported.";
            } else {
                str = "supported.";
            }
            sb.append(str);
            AVLog.iow("LiveStream", sb.toString());
            this.mDnsOptOpen = false;
        }
        if (this.mDnsOptOpen && (map = this.mOptUrlMap) != null && map.containsKey(originUrl) && this.mOptUrlMap.get(originUrl).equals("INVALID_URL")) {
            this.mDnsOptOpen = false;
            AVLog.iow("LiveStream", "Dns optimize disabled: the optimized url is unreachable.");
        }
        this.mDnsOptHit = false;
        this.mEvaluatorSymbol = "";
        if (this.mDnsOptOpen && this.mOptUrlMap != null) {
            try {
                String[] optUrlAndEvaluateSymbol = getOptUrlAndEvaluateSymbol(this.mDns, originUrl);
                if (optUrlAndEvaluateSymbol.length == 2 && !TextUtils.isEmpty(optUrlAndEvaluateSymbol[0])) {
                    this.mOptUrlMap.put(originUrl, optUrlAndEvaluateSymbol[0]);
                    this.mDnsOptHit = true;
                    String str2 = optUrlAndEvaluateSymbol[1];
                    this.mEvaluatorSymbol = str2;
                    if (TextUtils.isEmpty(str2)) {
                        this.mEvaluatorSymbol = "sdk_previous_dns";
                    }
                    AVLog.ioi("LiveStream", "Dns optimize enabled and hit: optimized url " + optUrlAndEvaluateSymbol[0] + ", evaluate symbol " + optUrlAndEvaluateSymbol[1] + ".");
                    return;
                }
                AVLog.iow("LiveStream", "Dns optimize enabled but missed.");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "gopt8ur", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void setupTransport() {
        if (this.mRtmpRedirectStatus.get() == 1) {
            this.mRtmpRedirectStatus.set(2);
        } else if (this.mRtmpRedirectStatus.get() == 3) {
            this.mRtmpRedirectStatus.set(4);
        }
        Transport transport = this.mRTMPTransport;
        if (transport != null) {
            com_ss_avframework_engine_Transport_fork_by_transmit_setEventObserver(transport, this);
            String liveStreamUrl = getLiveStreamUrl();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Rtmp(");
            sb.append(this.mRTMPTransport);
            sb.append(") setUrl ");
            sb.append(liveStreamUrl);
            AVLog.iod("LiveStream", StringBuilderCache.release(sb));
            this.mRTMPTransport.setupUrl(liveStreamUrl);
            if (this.mABRVersion > 0 && isRtmPush() && this.mABRMinBitrateRange > 0 && this.mABRMaxBitrateRange > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ABRManager mRTMPTransport.UpdateRealxBitrateRangeForABR mABRMinBitrateRange ");
                sb2.append(this.mABRMinBitrateRange);
                sb2.append("  mABRMaxBitrateRange ");
                sb2.append(this.mABRMaxBitrateRange);
                AVLog.ioi("LiveStream", StringBuilderCache.release(sb2));
                this.mRTMPTransport.UpdateRealxBitrateRangeForABR(this.mABRMinBitrateRange, this.mABRMaxBitrateRange);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00a3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String chooseVideoEncode() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.LiveStream.chooseVideoEncode():java.lang.String");
    }

    private void createAudioTrack() throws JSONException {
        int audioCaptureDevice = this.mLiveStreamBuilder.getAudioCaptureDevice();
        if (audioCaptureDevice == 1) {
            this.mAudioCapture = new C626160OaR(this.mAudioRecordMode, audioCaptureDevice, this.mLiveStreamBuilder.getScreenAudioCaptureDelayMicPackage(), this.mLiveStreamBuilder.getAudioCaptureSampleHZ(), this.mLiveStreamBuilder.getAudioCaptureChannel(), this.mLiveStreamBuilder.getAudioCaptureBitwidth(), this, this.mMediaEngineFactory, this.mLiveStreamBuilder.getBgMode(), this.mInfoListener);
        } else if (audioCaptureDevice == 4) {
            this.mAudioCapture = new AudioCapturerExternal(this.mLiveStreamBuilder.getAudioCaptureSampleHZ(), this.mLiveStreamBuilder.getAudioCaptureChannel(), this.mLiveStreamBuilder.getAudioCaptureBitwidth(), null, this);
        } else {
            this.mAudioCapture = new C626330Oai(this.mAudioRecordMode, audioCaptureDevice, this.mLiveStreamBuilder.getScreenAudioCaptureDelayMicPackage(), this.mLiveStreamBuilder.getAudioCaptureSampleHZ(), this.mLiveStreamBuilder.getAudioCaptureChannel(), this.mLiveStreamBuilder.getAudioCaptureBitwidth(), this, this.mLiveStreamBuilder.getBgMode(), this.mAudioDeviceModule, this.mLiveStreamBuilder.getPushBase().enableADMCloseMicFix);
        }
        if (this.mAudioDeviceModule != null) {
            if (Build.VERSION.SDK_INT >= 24) {
                AudioRecordingCallback audioRecordingCallback = new AudioRecordingCallback(this.mStreamLogService);
                this.mAudioRecordingCallback = audioRecordingCallback;
                this.mAudioDeviceModule.registerAudioRecordingCallback(audioRecordingCallback, this.mWorkThreadHandler);
            }
            this.mAudioCapture.setAudioDeviceModule(this.mAudioDeviceModule);
            AudioCapturer audioCapturer = this.mAudioCapture;
            if (audioCapturer instanceof C626160OaR) {
                ((C626160OaR) audioCapturer).z = this.mAudioInterruptMode;
            }
        }
        AudioCapturer audioCapturer2 = this.mAudioCapture;
        if (audioCapturer2 != null) {
            AudioTrack audioTrackCreateAudioTrack = this.mMediaEngineFactory.createAudioTrack(audioCapturer2);
            this.mAudioTrack = audioTrackCreateAudioTrack;
            this.mAudioTrackId = audioTrackCreateAudioTrack.id();
            if (this.mAudioDeviceModule != null) {
                if (this.mLiveStreamBuilder.getAudioCaptureDevice() == 5) {
                    this.mAudioDeviceModule.setExternalRecording(false);
                } else {
                    this.mAudioDeviceModule.setExternalRecording(true, this.mAudioCapture);
                }
            }
            this.mAudioCapture.setCalculatePcmPowerEventObserver(this);
            this.mAudioCapture.setAudioQuantizeGapPeriod(this.mLiveStreamBuilder.getAudioQuantizeGapPeriod());
        }
        AudioCapturer audioCapturer3 = this.mAudioCapture;
        if (audioCapturer3 != null) {
            audioCapturer3.setOutputFormat(this.mLiveStreamBuilder.getAudioSampleHZ(), this.mLiveStreamBuilder.getAudioChannel(), this.mLiveStreamBuilder.getAudioBitwidth());
            AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
            if (audioDeviceModule != null) {
                TEBundle parameter = audioDeviceModule.getParameter();
                parameter.setInt("audio_sample", this.mLiveStreamBuilder.getAudioCaptureSampleHZ());
                parameter.setInt("audio_channels", this.mLiveStreamBuilder.getAudioCaptureChannel());
                parameter.setInt("audio_bit_width", this.mLiveStreamBuilder.getAudioBitwidth());
                this.mAudioDeviceModule.setParameter(parameter);
            }
        }
        if (this.mLiveStreamBuilder.getPushBase().enableCaptureListener) {
            AudioCapturer audioCapturer4 = this.mAudioCapture;
            if (audioCapturer4 instanceof C626330Oai) {
                audioCapturer4.setCaptureMonitor(this.mCaptureMonitor);
            }
        }
    }

    private void destroyVideoTrack() {
        PreMixControl preMixControl;
        PreMixControl preMixControl2;
        VideoTrack videoTrack;
        if (this.mCameraResolutionCallback != null) {
            registerCameraResolutionListener(null);
        }
        this.mReportFence.writeLock().lock();
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null && (videoTrack = this.mVideoTrack) != null) {
            mediaEncodeStream.removeTrack(videoTrack);
            removeStreamsFromEncodeStream(true);
        }
        if (this.mVideoTrack != null) {
            if (this.mRenderView != null) {
                if ((this.mFilterManager instanceof FilterManager) && getLiveStreamBuilder().getPreviewRenderSinkSkipJni() && ((preMixControl2 = this.mPreMixControl) == null || !preMixControl2.isEnablePreMix())) {
                    this.videoFrameDispatcher.removeVideoSink(VideoFrameDispatcher.SinkType.TYPE_PREVIEW_RENDER_SINK);
                } else {
                    this.mVideoTrack.removeVideoSink(this.mRenderView);
                }
            }
            if (this.mTextureFrameAvailableSink != null) {
                if ((this.mFilterManager instanceof FilterManager) && this.mLiveStreamBuilder.getInteractRenderSinkSkipJni() && ((preMixControl = this.mPreMixControl) == null || !preMixControl.isEnablePreMix())) {
                    this.videoFrameDispatcher.removeVideoSink(VideoFrameDispatcher.SinkType.TYPE_INTERACT_RENDER_SINK);
                } else {
                    this.mVideoTrack.removeVideoSink(this.mTextureFrameAvailableSink);
                }
            }
            RecorderManager recorderManager = this.mRecorderManager;
            if (recorderManager != null) {
                this.mVideoTrack.removeVideoSink(recorderManager.getSharedSink());
            }
        }
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null) {
            c625770OZo.stop();
            this.mVideoCapturer.release();
            this.mVideoCapturer = null;
        }
        PreMixControl preMixControl3 = this.mPreMixControl;
        if (preMixControl3 != null) {
            this.mEnablePreMix = preMixControl3.isEnablePreMix();
            this.mPreMixControl.release();
            this.mPreMixControl = null;
        }
        VideoTrack videoTrack2 = this.mVideoTrack;
        if (videoTrack2 != null) {
            videoTrack2.setVideoProcessor(null);
            if ((this.mFilterManager instanceof FilterManager) && (this.mLiveStreamBuilder.getPreviewRenderSinkSkipJni() || this.mLiveStreamBuilder.getInteractRenderSinkSkipJni())) {
                this.mVideoTrack.setBindVideoSourceStable(false);
            }
            this.mVideoTrack.release();
            this.mVideoTrack = null;
        }
        C0OZL c0ozl = this.mFpsLevelStrategy;
        if (c0ozl != null) {
            C0OZK c0ozk = this.mPerfAwareFpsStrategy;
            if (c0ozk != null) {
                c0ozk.LIZIZ(c0ozl);
            }
            this.mFpsLevelStrategy = null;
        }
        C0OZM c0ozm = this.mVideoAlgorithmStrategy;
        if (c0ozm != null) {
            C0OZK c0ozk2 = this.mPerfAwareFpsStrategy;
            if (c0ozk2 != null) {
                c0ozk2.LIZIZ(c0ozm);
            }
            this.mVideoAlgorithmStrategy = null;
        }
        C0OZK c0ozk3 = this.mPerfAwareFpsStrategy;
        if (c0ozk3 != null) {
            Handler handler = c0ozk3.LIZIZ;
            if (handler != null) {
                QmiHandler.removeCallbacks2(handler, c0ozk3.LJFF);
            }
            this.mPerfAwareFpsStrategy = null;
        }
        this.mReportFence.writeLock().unlock();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doBackgroundResume() {
        int bgMode;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Switch to frontground: VideoCaptureDevice ");
        sb.append(getCurrentCaptureDevice(true));
        sb.append(", AudioCaptureDevice ");
        sb.append(getCurrentCaptureDevice(false));
        sb.append(", BgMode ");
        LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
        if (liveStreamBuilder == null) {
            bgMode = -1;
        } else {
            bgMode = liveStreamBuilder.getBgMode();
        }
        sb.append(bgMode);
        sb.append(", status ");
        sb.append(this.mStatus.get());
        sb.append(", VideoCaptureStatus ");
        sb.append(getCurrentCaptureStatus());
        String strRelease = StringBuilderCache.release(sb);
        AVLog.ioi("LiveStream", strRelease);
        AVLog.logKibana(5, "LiveStream", strRelease, null);
        this.mPaused = false;
        LiveStreamBuilder liveStreamBuilder2 = this.mLiveStreamBuilder;
        if (this.mStatus.get() != 7 && liveStreamBuilder2 != null) {
            if (this.mVideoCapturer != null && liveStreamBuilder2.getBgMode() != 1) {
                final C625770OZo c625770OZo = this.mVideoCapturer;
                synchronized (c625770OZo.o) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Resume capture, status ");
                    sb2.append(c625770OZo.n);
                    sb2.append("; useProcessedFrame:");
                    sb2.append(c625770OZo.p1);
                    AVLog.iod("LiveStreamVideoCapture", StringBuilderCache.release(sb2));
                    c625770OZo.u = true;
                    QmiHandler.removeMessages2(c625770OZo.d, 10001);
                    C625420OYf c625420OYf = new C625420OYf(c625770OZo);
                    c625420OYf.LIZ = c625770OZo.p;
                    c625420OYf.LIZIZ = PrivacyCertManager.getInstance().popCert(0);
                    c625770OZo.d.sendMessage(c625770OZo.d.obtainMessage(10001, 1, 0, c625420OYf));
                    if (c625770OZo.H0 != null && c625770OZo.L0) {
                        if (c625770OZo.P0) {
                            AVLog.ioi("LiveStreamVideoCapture", "resumeRecoverEffect --> recover effect");
                            c625770OZo.P0 = false;
                            c625770OZo.H0.enable(true);
                        } else {
                            AVLog.ioi("LiveStreamVideoCapture", "resumeRecoverEffect --> not recover effect");
                        }
                    } else {
                        AVLog.ioi("LiveStreamVideoCapture", "resumeRecoverEffect --> switch close");
                    }
                    if (c625770OZo.p1) {
                        c625770OZo.i.post(new Runnable() { // from class: X.0OZ6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c625770OZo.u1 = false;
                            }
                        });
                    }
                    C625990OaA c625990OaA = c625770OZo.v1;
                    if (c625990OaA != null) {
                        int i = c625770OZo.q;
                        Handler handler = c625990OaA.LIZIZ;
                        if (handler != null) {
                            handler.post(new RunnableC626000OaB(c625990OaA, false, i));
                        }
                    }
                }
            }
            IFilterManager iFilterManager = this.mFilterManager;
            if (iFilterManager != null) {
                iFilterManager.resumeEffect();
            }
            AudioCapturer audioCapturer = this.mAudioCapture;
            if (audioCapturer == null || !(audioCapturer instanceof C626160OaR) || this.mLiveStreamBuilder.getBgMode() == 1 || this.mLiveStreamBuilder.isAllowMicCaptureOnBackground() || !checkAudioCaptureCert(true)) {
                return;
            }
            ((C626160OaR) this.mAudioCapture).LJIILJJIL();
        }
    }

    public void createEncoderStream() throws JSONException {
        MediaEngineFactory mediaEngineFactory;
        if (this.mVideoEncoderFactory == null) {
            this.mVideoEncoderFactory = new DefaultVideoEncoderFactory();
        }
        if (this.mAudioEncoderFactory == null) {
            this.mAudioEncoderFactory = new DefaultAudioEncoderFactory();
        }
        if (this.mAudioDecoderFactory == null) {
            this.mAudioDecoderFactory = new DefaultAudioDecoderFactory();
        }
        if (this.mRTMPTransport == null) {
            Transport transportCreateTransport = createTransport();
            this.mRTMPTransport = transportCreateTransport;
            PushStreamStallRecorder pushStreamStallRecorder = this.mPushStreamStallRecorder;
            if (pushStreamStallRecorder != null && this.pushStallConfigBundle != null) {
                transportCreateTransport.setPushStreamStallRecorder(pushStreamStallRecorder);
            }
            if (this.mABRManager != null && this.mLiveStreamBuilder.getPushBase().rateControlConfig.LJIIL() > 0) {
                this.mRTMPTransport.setABRManager(this.mABRManager);
            }
            if (this.mBwCoordinator != null && this.mLiveStreamBuilder.getPushBase().rateControlConfig.LJIILJJIL() > 0) {
                this.mRTMPTransport.setBandwidthCoordinator(this.mBwCoordinator);
            }
            Iterator<Map.Entry<String, UserMetadata>> it = this.mUserMetadata.entrySet().iterator();
            while (it.hasNext()) {
                UserMetadata value = it.next().getValue();
                this.mRTMPTransport.addUserMetaData(value.key, value.value, value.flag);
            }
            this.mTransportOpt = this.mRTMPTransport.getParameter();
        }
        if (this.mMediaEncodeStream == null && (mediaEngineFactory = this.mMediaEngineFactory) != null) {
            this.mMediaEncodeStream = mediaEngineFactory.createMediaEncodeStream(this.mVideoEncoderFactory, this.mAudioEncoderFactory, getNativeVeLivePusher());
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create encode stream: MediaEngineFactory ");
            sb.append(this.mMediaEngineFactory);
            sb.append(", MediaEncodeStream ");
            sb.append(this.mMediaEncodeStream);
            AVLog.ioi("LiveStream", StringBuilderCache.release(sb));
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Create encode stream skipped! MediaEngineFactory ");
            sb2.append(this.mMediaEngineFactory);
            sb2.append(", MediaEncodeStream ");
            sb2.append(this.mMediaEncodeStream);
            AVLog.iow("LiveStream", StringBuilderCache.release(sb2));
        }
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream == null) {
            return;
        }
        mediaEncodeStream.setupTransport(this.mRTMPTransport);
        this.mEncodeStreamOpt = this.mMediaEncodeStream.getParameter();
        if (this.mSendAudioPacketListener != null && this.mLiveStreamBuilder.getPushBase().enableAudioDecodedDataCallback) {
            TEBundle tEBundle = new TEBundle();
            tEBundle.setInt("audio_sample", this.mLiveStreamBuilder.getPushBase().audioDecodeSampleRate);
            tEBundle.setInt("audio_channels", this.mLiveStreamBuilder.getPushBase().audioDecodeChannels);
            tEBundle.setString("audio_type", "audio/faac");
            tEBundle.setBool("audio_enable_accelera", false);
            this.mMediaEncodeStream.createAudioDecodeStream(this.mAudioDecoderFactory, tEBundle);
            tEBundle.release();
            this.mMediaEncodeStream.setAudioDecodeDataListener(this.mAudioDecodeFrameSink);
        }
        this.mMediaEncodeStream.registerObserver(this);
        this.mMediaEncodeStream.setEstimateTimeInterval((int) this.mUploadLogInterval);
        addMediaEncoderStreamVideoSink(this.mMediaEncoderStreamVideoSink);
        if (this.mLiveStreamStrategy == null) {
            LiveStreamStrategy liveStreamStrategy = new LiveStreamStrategy(this.mEncodeStreamOpt, this.mTransportOpt, this);
            liveStreamStrategy.setLiveStreamBuilder(this.mLiveStreamBuilder);
            this.mLiveStreamStrategy = liveStreamStrategy;
        }
        setupParameter();
    }

    public void doStartAudioSource() throws JSONException {
        int iStartRecording;
        if (this.mStatus.get() == 8) {
            AVLog.ioe("LiveStream", "Try to start audio capture while mStatus is STATUS_ERROR");
            reportLiveCoreError(1, -100, new Exception("Error status call on start"));
            return;
        }
        if (this.mStatus.get() == 7) {
            return;
        }
        AudioCapturer audioCapturer = this.mAudioCapture;
        if (audioCapturer != null && audioCapturer.status() == 1) {
            AVLog.iow("LiveStream", "Already start audio capture");
            return;
        }
        createAudioTrack();
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null && audioDeviceModule.isExternalRecording() && (iStartRecording = this.mAudioDeviceModule.startRecording()) != 0) {
            this.mStatus.set(8);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AudioDeviceModule.startRecording() failed: ");
            sb.append(iStartRecording);
            AVLog.ioe("LiveStream", StringBuilderCache.release(sb));
            reportLiveCoreError(7, iStartRecording, new Exception("ADM startRecording error."));
            return;
        }
        if (this.mAudioTrack != null) {
            reportLiveCoreInfo(7, 0, 0);
            try {
                if (!startAudioSourceOnBackgroundOrMute()) {
                    this.mAudioCapture.start();
                }
                int iUpdateChannel = this.mAudioCapture.updateChannel();
                if (iUpdateChannel != this.mLiveStreamBuilder.getAudioCaptureChannel()) {
                    reportLiveCoreInfo(17, iUpdateChannel, 0);
                }
                this.mLiveStreamBuilder.setAudioCaptureChannel(iUpdateChannel);
                this.tryOpenAudioCaptureOnLater = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "dostauso", "java/lang/Exception", ProfileManager.VERSION);
                if (this.tryOpenAudioCaptureOnLater) {
                    this.tryOpenAudioCaptureOnLater = false;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Open capture failed(");
                    sb2.append(e.getCause());
                    sb2.append("(");
                    sb2.append(Log.getStackTraceString(e));
                    sb2.append(")) with try open audio capture at after ");
                    sb2.append(400L);
                    sb2.append(" ms later");
                    AVLog.iow("LiveStream", StringBuilderCache.release(sb2));
                    this.mWorkThreadHandler.postDelayed(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.15
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() throws JSONException {
                            LiveStream.this.doStopAudioSource();
                            LiveStream.this.doStartAudioSource();
                        }
                    }, 400L);
                    return;
                }
                this.mStatus.set(8);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Start audio capture failed: ");
                sb3.append(e.toString());
                AVLog.ioe("LiveStream", StringBuilderCache.release(sb3));
                reportLiveCoreError(3, -300, e);
            }
            if (this.mAudioCapture.status() == 1) {
                RecorderManager recorderManager = this.mRecorderManager;
                if (recorderManager != null) {
                    recorderManager.setupAudioSource(this.mAudioCapture);
                }
                addCapturedAudioFrameSinks();
                if (this.mAudioFrameAvailableSink != null) {
                    this.mAudioCapture.resume();
                }
                AVLog.ioi("LiveStream", "Start audio capture success");
                reportLiveCoreInfo(8, 0, 0);
            } else {
                this.mStatus.set(8);
                AVLog.ioe("LiveStream", "Start audio capture failed: mAudioCapture's status is " + this.mAudioCapture.status());
                reportLiveCoreError(3, -301, new Exception("Audio capture start fail"));
            }
        }
        if (onCanEncodeStream()) {
            addTrackToEncodeStream();
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public synchronized void release() {
        NetworkUtils networkUtils;
        stopVideoCapture();
        stopAudioCapture();
        stopRecord();
        stop();
        VideoMixer videoMixer = this.mPreVideoMixer;
        if (videoMixer != null) {
            videoMixer.release();
        }
        if (this.mAudioRecordingCallback != null) {
            this.mAudioRecordingCallback = null;
        }
        AudioCatcher.Stop(this.mWorkThreadHandler);
        SITICalculator sITICalculator = this.mSITICalculator;
        if (sITICalculator != null) {
            sITICalculator.release();
        }
        LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
        if (liveStreamBuilder != null && liveStreamBuilder.getPushBase().nodeProbeFixIspIssue && (networkUtils = this.mNetworkUtils) != null) {
            networkUtils.stopNetworkMonitoring();
        }
        this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OZ4
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$release$15();
            }
        });
        final boolean[] zArr = {true};
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.17
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LiveStream.this.onReleaseSafe();
                    synchronized (LiveStream.this.mReleaseFence) {
                        zArr[0] = false;
                        LiveStream.this.mReleaseFence.notifyAll();
                    }
                }
            });
            synchronized (this.mReleaseFence) {
                try {
                    this.mReleaseFence.wait(PageSessionHandleDelay.DEFAULT);
                    if (zArr[0]) {
                        AVLog.iow("LiveStream", "Waiting work thread timeout with dump thread stack:");
                        dumpJavaThreadStackIfNeed(ThreadMethodProxy.getLooperThread(this.mWorkThreadHandler.getLooper()), "LiveStream");
                        Handler handler = this.mVideoCaptureHandler;
                        if (handler != null) {
                            dumpJavaThreadStackIfNeed(ThreadMethodProxy.getLooperThread(handler.getLooper()), "LiveStream");
                        }
                    }
                } finally {
                }
            }
        }
        this.mStatus.set(7);
        if (zArr[0]) {
            AudioCapturer audioCapturer = this.mAudioCapture;
            if (audioCapturer != null) {
                audioCapturer.stop();
            }
            C625770OZo c625770OZo = this.mVideoCapturer;
            if (c625770OZo != null) {
                c625770OZo.stop();
            }
            AVLog.iow("LiveStream", "Release on work thread timeout.");
        }
        LiveStreamLogService liveStreamLogService = this.mStreamLogService;
        if (liveStreamLogService != null) {
            liveStreamLogService.stopPeriodReport();
        }
        SladarBugReportUtils.unregisterReportListener();
        SafeHandlerThread safeHandlerThread = this.workThread;
        if (safeHandlerThread != null) {
            this.workThread = null;
            SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThread);
        }
        SafeHandlerThreadPoolExecutor.unlockThread(this.dataNotifyThread);
        this.dataNotifyThread = null;
        SafeHandlerThreadPoolExecutor.unlockThread(this.miscThread);
        this.miscThread = null;
        SafeHandlerThread safeHandlerThread2 = this.mNodeProbeRequestThread;
        if (safeHandlerThread2 != null) {
            SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThread2);
            this.mNodeProbeRequestThread = null;
        }
        this.mInfoListener = null;
        this.mErrorListener = null;
        this.mCaptureMonitor = null;
        this.mLiveStreamBuilder.releaseHandles();
        this.mUserMetadata.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.0OZM] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0OZM, X.0OZO] */
    private void creatVideoTrack() throws JSONException {
        PreMixControl preMixControl;
        BmfFilterManager bmfFilterManager;
        boolean z;
        int videoCaptureDevice = this.mLiveStreamBuilder.getVideoCaptureDevice();
        boolean z2 = false;
        if (videoCaptureDevice != 0) {
            if (videoCaptureDevice == 5) {
                z = true;
            } else {
                z = false;
            }
            this.mIsRadioMode = z;
            C625770OZo c625770OZo = new C625770OZo(videoCaptureDevice, this.mVideoCaptureHandler, this, this.mLiveStreamBuilder);
            this.mVideoCapturer = c625770OZo;
            c625770OZo.v1 = this.mCaptureMonitor;
            initVideoCapturerPauseSetting();
            C625770OZo c625770OZo2 = this.mVideoCapturer;
            JSONObject dumpFrameParams = this.mLiveStreamBuilder.getDumpFrameParams();
            c625770OZo2.I = dumpFrameParams;
            CameraVideoCapturer cameraVideoCapturerLIZIZ = c625770OZo2.LIZIZ();
            if (cameraVideoCapturerLIZIZ != null) {
                cameraVideoCapturerLIZIZ.setDumpFrameParams(dumpFrameParams);
            }
            this.mVideoCapturer.x1 = this.mLiveStreamBuilder.isAllowVideoCaptureOnBackground();
            this.mVideoCapturer.f1919J = this.mLiveStreamBuilder.getScreenVirtualDisplayName();
            this.mVideoCapturer.K = this.mLiveStreamBuilder.isEnableScreenPermissionOpt();
            ILiveStream.CameraResolutionListener cameraResolutionListener = this.mCameraResolutionCallback;
            if (cameraResolutionListener != null) {
                this.mVideoCapturer.V0 = cameraResolutionListener;
            }
            C0OZJ c0ozj = this.mExternalCameraController;
            if (c0ozj != null) {
                this.mVideoCapturer.L = c0ozj;
            }
        }
        if (this.mVideoCapturer != null) {
            if (this.mPreVideoMixer == null) {
                this.mPreVideoMixer = new VideoMixer();
            }
            VideoTrack videoTrackCreateVideoTrack = this.mMediaEngineFactory.createVideoTrack(this.mVideoCapturer, this.mPreVideoMixer);
            this.mVideoTrack = videoTrackCreateVideoTrack;
            this.mVideoTrackId = videoTrackCreateVideoTrack.id();
            if ((this.mFilterManager instanceof FilterManager) && (this.mLiveStreamBuilder.getPreviewRenderSinkSkipJni() || this.mLiveStreamBuilder.getInteractRenderSinkSkipJni())) {
                this.mVideoTrack.setBindVideoSourceStable(true);
            }
            VideoTrack videoTrack = this.mVideoTrack;
            VideoFrameDispatcher videoFrameDispatcher = this.videoFrameDispatcher;
            if (this.mLiveStreamBuilder.getPreviewRenderSinkSkipJni() || this.mLiveStreamBuilder.getInteractRenderSinkSkipJni()) {
                z2 = true;
            }
            PreMixControl preMixControl2 = new PreMixControl(videoTrack, videoFrameDispatcher, z2);
            this.mPreMixControl = preMixControl2;
            preMixControl2.setOutputSize(this.mLiveStreamBuilder.getCaptureAdaptedWidth(), this.mLiveStreamBuilder.getCaptureAdaptedHeight());
            this.mPreMixControl.enablePreMix(this.mEnablePreMix);
            try {
                Integer num = (Integer) JsonUtils.valueForKeyPath(this.mLiveStreamBuilder.mSdkParams, "Switch/fixPreMixControlCrash");
                if (num != null) {
                    this.mPreMixControl.fixPreMixControlCrash(num.intValue());
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.liv5", "creatVideoTrack", "java/lang/Throwable", ProfileManager.VERSION);
            }
            IFilterManager iFilterManager = this.mFilterManager;
            AssetManager assetManager = null;
            if ((iFilterManager instanceof FilterManager) && !this.mEffectInited) {
                FilterManager filterManager = (FilterManager) iFilterManager;
                filterManager.setEffectAlgorithmAB(this.mLiveStreamBuilder.getEffectAlgorithmAB());
                this.mRoiSwitch.checkRoiSwitch();
                if (this.mLiveStreamBuilder.getAssetManager() instanceof AssetManager) {
                    assetManager = (AssetManager) this.mLiveStreamBuilder.getAssetManager();
                }
                filterManager.configEffect(this.mLiveStreamBuilder.getVideoWidth(), this.mLiveStreamBuilder.getVideoHeight(), this.mLiveStreamBuilder.getEffectModePath(), Build.MODEL, this.mLiveStreamBuilder.isUseTTFaceDetect(), this.mLiveStreamBuilder.isUseNewEffectEngine(), this.mLiveStreamBuilder.getEffectPlatformConfig(), assetManager, this.mLiveStreamBuilder.getEffectResourceFinder());
                this.mEffectInited = true;
                filterManager.setDumpFrameParams(this.mLiveStreamBuilder.getDumpFrameParams());
            }
            IFilterManager iFilterManager2 = this.mFilterManager;
            if (iFilterManager2 != null && (bmfFilterManager = iFilterManager2.getBmfFilterManager()) != null) {
                initBmfVideoFilters(bmfFilterManager);
            }
            Object obj = this.mFilterManager;
            if (obj instanceof VideoProcessor) {
                this.mVideoTrack.setVideoProcessor((VideoProcessor) obj);
                this.mFilterManager.setVideoAnalysisObserver(this);
            }
            if (this.mTextureFrameAvailableSink != null) {
                if ((this.mFilterManager instanceof FilterManager) && this.mLiveStreamBuilder.getInteractRenderSinkSkipJni() && ((preMixControl = this.mPreMixControl) == null || !preMixControl.isEnablePreMix())) {
                    this.videoFrameDispatcher.addVideoSink(VideoFrameDispatcher.SinkType.TYPE_INTERACT_RENDER_SINK, this.mTextureFrameAvailableSink);
                } else {
                    this.mVideoTrack.addVideoSink(this.mTextureFrameAvailableSink);
                }
            }
        }
        LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
        if (liveStreamBuilder != null && liveStreamBuilder.getRedundantCallbackOpt()) {
            if (this.mFpsLevelStrategy == null && liveStreamBuilder.getPushBase().liveFallbackFps) {
                this.mFpsLevelStrategy = new C0OZL(this);
            }
            if (this.mVideoAlgorithmStrategy == null && liveStreamBuilder.getSdkSetting().switchParams.LJIILIIL()) {
                this.mVideoAlgorithmStrategy = new C0OZO(this) { // from class: X.0OZM
                    public static final String LIZLLL = C0OZM.class.getSimpleName();
                    public final WeakReference<LiveStream> LIZ;
                    public final WeakReference<BmfFilterManager> LIZIZ;
                    public final C0OZP LIZJ;

                    {
                        try {
                            if (this.getLiveStreamBuilder().getSdkSetting().switchParams.LJIILIIL()) {
                                this.LIZ = new WeakReference<>(this);
                                this.LIZJ = this.getLiveStreamBuilder().getPushBase();
                                this.LIZIZ = new WeakReference<>(this.getVideoFilterMgr().getBmfFilterManager());
                                return;
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.av.liv2.str.VideoAlgorithmStrategy", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                        }
                        AVLog.iow(LIZLLL, "perfAwareSwitch is off.");
                    }

                    @Override // X.C0OZO
                    public final void LIZ(List<C0OZN> list) {
                        LiveStream liveStream;
                        int size;
                        int i;
                        WeakReference<LiveStream> weakReference = this.LIZ;
                        BmfFilterManager bmfFilterManager2 = null;
                        if (weakReference != null) {
                            liveStream = weakReference.get();
                        } else {
                            liveStream = null;
                        }
                        WeakReference<BmfFilterManager> weakReference2 = this.LIZIZ;
                        if (weakReference2 != null) {
                            bmfFilterManager2 = weakReference2.get();
                        }
                        if (liveStream != null && bmfFilterManager2 != null && (size = list.size()) >= 3) {
                            int i2 = list.get(size - 1).LIZLLL;
                            double d = (r2.LIZIZ * 1.0d) / i2;
                            double d2 = (r2.LIZJ * 1.0d) / i2;
                            double[] dArr = {0.1d, 0.3d, 0.6d};
                            double d3 = 0.0d;
                            double d4 = 0.0d;
                            double d5 = 0.0d;
                            double d6 = 0.0d;
                            int i3 = 0;
                            do {
                                double d7 = list.get((size - 3) + i3).LIZ;
                                double d8 = dArr[i3];
                                d6 += d7 * d8;
                                d3 += r11.LIZIZ * d8;
                                d5 += r11.LIZJ * d8;
                                d4 += r11.LIZLLL * d8;
                                i3++;
                            } while (i3 < 3);
                            double d9 = d3 / d4;
                            double d10 = d5 / d4;
                            if (d <= 0.9d && d9 <= 0.7d && d6 >= this.LIZJ.fps - 0.7d) {
                                i = 0;
                            } else {
                                i = -1;
                            }
                            if (d2 <= 0.9d && d10 <= 0.7d && d6 >= this.LIZJ.fps - 2) {
                                if (i >= 0) {
                                    if (size >= 10) {
                                        for (int i4 = size - 1; i4 >= size - 10 && i4 >= 0; i4--) {
                                            if (list.get(i4).LIZ + 0.2d < this.LIZJ.fps) {
                                                return;
                                            }
                                        }
                                        bmfFilterManager2.onFpsPerformanceLevel(1);
                                        return;
                                    }
                                    return;
                                }
                            } else {
                                i = -2;
                            }
                            bmfFilterManager2.onFpsPerformanceLevel(i);
                        }
                    }
                };
            }
            if ((this.mVideoAlgorithmStrategy != null || this.mFpsLevelStrategy != null) && this.mPerfAwareFpsStrategy == null) {
                C0OZK c0ozk = new C0OZK(this, this.mWorkThreadHandler);
                this.mPerfAwareFpsStrategy = c0ozk;
                C0OZM c0ozm = this.mVideoAlgorithmStrategy;
                if (c0ozm != null) {
                    c0ozk.LIZ(c0ozm);
                }
                C0OZL c0ozl = this.mFpsLevelStrategy;
                if (c0ozl != null) {
                    this.mPerfAwareFpsStrategy.LIZ(c0ozl);
                    return;
                }
                return;
            }
            return;
        }
        if (this.mPerfAwareFpsStrategy == null) {
            this.mPerfAwareFpsStrategy = new C0OZK(this, this.mWorkThreadHandler);
        }
        if (this.mFpsLevelStrategy == null) {
            C0OZL c0ozl2 = new C0OZL(this);
            this.mFpsLevelStrategy = c0ozl2;
            C0OZK c0ozk2 = this.mPerfAwareFpsStrategy;
            if (c0ozk2 != null) {
                c0ozk2.LIZ(c0ozl2);
            }
        }
        if (this.mVideoAlgorithmStrategy != null) {
            return;
        }
        ?? r1 = new C0OZO(this) { // from class: X.0OZM
            public static final String LIZLLL = C0OZM.class.getSimpleName();
            public final WeakReference<LiveStream> LIZ;
            public final WeakReference<BmfFilterManager> LIZIZ;
            public final C0OZP LIZJ;

            {
                try {
                    if (this.getLiveStreamBuilder().getSdkSetting().switchParams.LJIILIIL()) {
                        this.LIZ = new WeakReference<>(this);
                        this.LIZJ = this.getLiveStreamBuilder().getPushBase();
                        this.LIZIZ = new WeakReference<>(this.getVideoFilterMgr().getBmfFilterManager());
                        return;
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.av.liv2.str.VideoAlgorithmStrategy", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                }
                AVLog.iow(LIZLLL, "perfAwareSwitch is off.");
            }

            @Override // X.C0OZO
            public final void LIZ(List<C0OZN> list) {
                LiveStream liveStream;
                int size;
                int i;
                WeakReference<LiveStream> weakReference = this.LIZ;
                BmfFilterManager bmfFilterManager2 = null;
                if (weakReference != null) {
                    liveStream = weakReference.get();
                } else {
                    liveStream = null;
                }
                WeakReference<BmfFilterManager> weakReference2 = this.LIZIZ;
                if (weakReference2 != null) {
                    bmfFilterManager2 = weakReference2.get();
                }
                if (liveStream != null && bmfFilterManager2 != null && (size = list.size()) >= 3) {
                    int i2 = list.get(size - 1).LIZLLL;
                    double d = (r2.LIZIZ * 1.0d) / i2;
                    double d2 = (r2.LIZJ * 1.0d) / i2;
                    double[] dArr = {0.1d, 0.3d, 0.6d};
                    double d3 = 0.0d;
                    double d4 = 0.0d;
                    double d5 = 0.0d;
                    double d6 = 0.0d;
                    int i3 = 0;
                    do {
                        double d7 = list.get((size - 3) + i3).LIZ;
                        double d8 = dArr[i3];
                        d6 += d7 * d8;
                        d3 += r11.LIZIZ * d8;
                        d5 += r11.LIZJ * d8;
                        d4 += r11.LIZLLL * d8;
                        i3++;
                    } while (i3 < 3);
                    double d9 = d3 / d4;
                    double d10 = d5 / d4;
                    if (d <= 0.9d && d9 <= 0.7d && d6 >= this.LIZJ.fps - 0.7d) {
                        i = 0;
                    } else {
                        i = -1;
                    }
                    if (d2 <= 0.9d && d10 <= 0.7d && d6 >= this.LIZJ.fps - 2) {
                        if (i >= 0) {
                            if (size >= 10) {
                                for (int i4 = size - 1; i4 >= size - 10 && i4 >= 0; i4--) {
                                    if (list.get(i4).LIZ + 0.2d < this.LIZJ.fps) {
                                        return;
                                    }
                                }
                                bmfFilterManager2.onFpsPerformanceLevel(1);
                                return;
                            }
                            return;
                        }
                    } else {
                        i = -2;
                    }
                    bmfFilterManager2.onFpsPerformanceLevel(i);
                }
            }
        };
        this.mVideoAlgorithmStrategy = r1;
        C0OZK c0ozk3 = this.mPerfAwareFpsStrategy;
        if (c0ozk3 == 0) {
            return;
        }
        c0ozk3.LIZ(r1);
    }

    private void setupSITIParameter() {
        int iLJJI;
        int iLJJII;
        TEBundle tEBundle = new TEBundle();
        try {
            C0OZF sdkSetting = this.mLiveStreamBuilder.getSdkSetting();
            C0OZP pushBase = this.mLiveStreamBuilder.getPushBase();
            if (pushBase.enableSiti) {
                int videoFps = this.mLiveStreamBuilder.getVideoFps();
                if (sdkSetting.rtmpCacheConfig != null && this.mLiveStreamBuilder.isNetFpsAdaptiveEnable()) {
                    if (NumberInit.isDefined(Integer.valueOf(sdkSetting.rtmpCacheConfig.LJJII())) && sdkSetting.rtmpCacheConfig.LJJII() < videoFps) {
                        iLJJII = sdkSetting.rtmpCacheConfig.LJJII();
                    } else {
                        iLJJII = videoFps;
                    }
                    if (NumberInit.isDefined(Integer.valueOf(sdkSetting.rtmpCacheConfig.LJJI())) && sdkSetting.rtmpCacheConfig.LJJI() > videoFps) {
                        iLJJI = sdkSetting.rtmpCacheConfig.LJJI();
                    } else {
                        iLJJI = videoFps;
                    }
                } else {
                    iLJJI = videoFps;
                    iLJJII = videoFps;
                }
                TEBundle tEBundle2 = new TEBundle();
                tEBundle2.setInt("resize_width", this.mLiveStreamBuilder.getVideoWidth());
                tEBundle2.setInt("resize_height", this.mLiveStreamBuilder.getVideoHeight());
                tEBundle2.setInt("publish_width", this.mLiveStreamBuilder.getVideoWidth());
                tEBundle2.setInt("publish_height", this.mLiveStreamBuilder.getVideoHeight());
                TEBundle tEBundle3 = new TEBundle();
                tEBundle3.setInt("cur_cplx_category", -1);
                tEBundle3.setInt("publish_width", this.mLiveStreamBuilder.getVideoWidth());
                tEBundle3.setInt("publish_height", this.mLiveStreamBuilder.getVideoHeight());
                tEBundle3.setInt("publish_def_bitrate", this.mLiveStreamBuilder.getVideoBitrate());
                tEBundle3.setInt("publish_min_bitrate", this.mLiveStreamBuilder.getVideoMinBitrate());
                tEBundle3.setInt("publish_max_bitrate", this.mLiveStreamBuilder.getVideoMaxBitrate());
                tEBundle3.setInt("init_video_fps", videoFps);
                tEBundle3.setInt("min_video_fps", iLJJII);
                tEBundle3.setInt("max_video_fps", iLJJI);
                tEBundle3.setInt("qulity_mode", pushBase.encStrategyConfig.LJFF());
                tEBundle3.setInt("strategy_adjust_mode", pushBase.encStrategyConfig.LJII());
                tEBundle3.setInt("bitrate_mode", pushBase.encStrategyConfig.LIZ());
                if (!pushBase.encStrategyConfig.LIZJ().isEmpty()) {
                    tEBundle3.setString("category_params", pushBase.encStrategyConfig.LIZJ());
                }
                if (!pushBase.encStrategyConfig.LIZIZ().isEmpty()) {
                    tEBundle3.setString("bitrate_ratios", pushBase.encStrategyConfig.LIZIZ());
                }
                if (!pushBase.encStrategyConfig.LIZIZ().isEmpty()) {
                    tEBundle3.setString("max_bps", pushBase.encStrategyConfig.LJ());
                }
                if (!pushBase.encStrategyConfig.LIZLLL().isEmpty()) {
                    tEBundle3.setString("fps_ratios", pushBase.encStrategyConfig.LIZLLL());
                }
                if (!pushBase.encStrategyConfig.LJI().isEmpty()) {
                    tEBundle3.setString("siti_type", pushBase.encStrategyConfig.LJI());
                }
                C0OYU c0oyu = pushBase.sitiConfig;
                tEBundle2.setBool("using_gpu", c0oyu.LJIIJ());
                tEBundle2.setBool("using_arm", c0oyu.LJIIIZ());
                tEBundle2.setInt("thread_count", c0oyu.LJIIIIZZ());
                tEBundle2.setInt("period_ms", c0oyu.LJI());
                int videoFps2 = this.mLiveStreamBuilder.getVideoFps() / (c0oyu.LJ() / c0oyu.LIZIZ());
                tEBundle2.setInt("extract_frame_gap", videoFps2);
                tEBundle2.setInt("frames_counts_calc_siti", c0oyu.LJ());
                tEBundle2.setInt("siti_flag", c0oyu.LJII());
                tEBundle2.setBool("enable_siti_log", pushBase.enableSitiLog);
                tEBundle2.setBool("enable_motion_sense", pushBase.enableMotionSense);
                tEBundle2.setBool("enable_tdi_lite", pushBase.enableTdiLite);
                tEBundle2.setInt("video_width", pushBase.width);
                tEBundle2.setInt("video_height", pushBase.height);
                tEBundle2.setBool("feature_down_sampling", c0oyu.LIZJ());
                tEBundle2.setString("feature_down_sampling_ratio", c0oyu.LIZLLL());
                C0OYY c0oyy = pushBase.motionSenseConfig;
                tEBundle2.setInt("motion_sense_algo_type", c0oyy.LIZ());
                tEBundle2.setInt("motion_sense_num_threads", c0oyy.LJ());
                tEBundle2.setInt("motion_sense_bytenn_forward_type", c0oyy.LIZIZ());
                tEBundle2.setString("motion_sense_model_path", c0oyy.LIZLLL());
                tEBundle2.setInt("motion_sense_log_state", c0oyy.LIZJ());
                tEBundle2.setInt("motion_sense_reserved_param", c0oyy.LJFF());
                C0OYX c0oyx = pushBase.TdiLiteConfig;
                tEBundle2.setString("tdi_lite_recommend_fps", c0oyx.LJFF());
                tEBundle2.setInt("tdi_lite_algo_type", c0oyx.LIZ());
                tEBundle2.setInt("tdi_lite_bytenn_forward_type", c0oyx.LIZIZ());
                tEBundle2.setInt("tdi_lite_fps_strategy_id", c0oyx.LIZJ());
                tEBundle2.setString("tdi_lite_str_params_threshold", c0oyx.LJII());
                tEBundle2.setString("tdi_lite_model_path", c0oyx.LJ());
                tEBundle2.setString("tdi_lite_model_name", c0oyx.LIZLLL());
                tEBundle2.setInt("tdi_lite_reserved_param", c0oyx.LJI());
                tEBundle.setBundle("siti_config", tEBundle2);
                tEBundle.setBundle("enc_strategy_config", tEBundle3);
                this.mSITICalculator.setParameters(tEBundle);
                AVLog.iod("LiveStream", "SITIStrategy siti config extract_frame_gap:" + videoFps2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "set3sitipar1", "java/lang/Exception", ProfileManager.VERSION);
        }
        tEBundle.release();
    }

    public JSONObject getRateControlStatus() throws JSONException {
        if (this.mRcVersion > 0) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("rc_ver", this.mRcVersion);
                jSONObject.put("rc_bitrate_stra_ver", this.mRcBitrateStrategyVersion);
                jSONObject.put("rc_fps_stra_ver", this.mRcFpsStrategyVersion);
                jSONObject.put("rc_preference", this.mRcPreference);
                jSONObject.put("anchor_value", this.mAnchorValue);
                jSONObject.put("rc_bitrate_entrance", this.mRcBitrateEntrance);
                jSONObject.put("rc_bitrate_enable_psnr", this.mRcBitrateEnablePsnr);
                jSONObject.put("rc_bitrate_adjust_freq", this.mRcBitrateAdjustFrequency);
                jSONObject.put("rc_fps_entrance", this.mRcFpsEntrance);
                jSONObject.put("rc_fps_detect_freq", this.mRcFpsDetectFrequency);
                jSONObject.put("rc_fps_adjust_freq", this.mRcFpsAdjustFrequency);
                jSONObject.put("clarity_rating_ver", this.mClarityRatingVersion);
                jSONObject.put("clarity_rating_res", this.mClarityRatingResult);
                jSONObject.put("rc_target_min_bitrate", this.mRcTargetMinBitrate);
                jSONObject.put("rc_target_default_bitrate", this.mRcTargetDefaultBitrate);
                jSONObject.put("rc_target_max_bitrate", this.mRcTargetMaxBitrate);
                jSONObject.put("network_rating_ver", this.mNetworkRatingVersion);
                jSONObject.put("network_rating_res", this.mNetworkRatingResult);
                jSONObject.put("rtmps_cc_result", this.mRtmpsCcResult);
                jSONObject.put("target_video_enc_bps_from_realx", this.mRtmCcResult);
                jSONObject.put("rc_result_meta_video_bitrate", this.mRcResultMetaVideoBitrate);
                jSONObject.put("fluency_rating_ver", this.mFluencyRatingVersion);
                jSONObject.put("fluency_rating_res", this.mFluencyRatingResult);
                jSONObject.put("rc_target_min_fps", this.mRcTargetMinFps);
                jSONObject.put("rc_target_max_fps", this.mRcTargetMaxFps);
                jSONObject.put("single_frame_time", this.mSingleFrameTime);
                jSONObject.put("throughput_fps", this.mThroughputVideoFps);
                jSONObject.put("performance_rating_version", this.mPerformanceRatingVersion);
                jSONObject.put("internal_perf_rating_res", this.mRcPerformanceRatingResult);
                jSONObject.put("external_perf_rating_res", this.mExternalPerformanceRatingResult);
                jSONObject.put("rc_result_meta_video_fps", this.mRcResultMetaVideoFps);
                jSONObject.put("hybrid_rc", this.mHybridRcMsg);
                jSONObject.put("abr_target_br", this.mABRTargetBr);
                jSONObject.put("abr_switch_level_br", this.mABRSwitchLevelBr);
                jSONObject.put("abr_min_bitrate_range", this.mABRMinBitrateRange);
                jSONObject.put("abr_max_bitrate_range", this.mABRMaxBitrateRange);
                jSONObject.put("current_level", this.mCurrentResolutionLevel);
                jSONObject.put(MiPushCommandMessage.KEY_REASON, this.mABRLevelChangeReason);
                jSONObject.put("init_level_cnt", this.mABRInitLevelCnt);
                jSONObject.put("switch_level_total_cnt", this.mSwitchLevelTotalCnt);
                jSONObject.put("switch_level_cnt_from_network", this.mSwitchLevelCntFromNetwork);
                jSONObject.put("switch_level_cnt_from_external", this.mSwitchLevelCntFromExternal);
                jSONObject.put("last_switch_time_ms", this.mABRLastSwitchTimeMS);
                jSONObject.put("level_switch_duration_s", this.mABRSwitchDurationS);
                jSONObject.put("upgrade_level_limit", this.mABRUpgradeLevelLimit);
                jSONObject.put("downgrade_level_limit", this.mABRDowngradeLevelLimit);
                jSONObject.put("switch_upper_threshold", this.mABRSwitchUpperThreshold);
                jSONObject.put("switch_lower_threshold", this.mABRSwitchLowerThreshold);
                jSONObject.put("smooth_window_size", this.mABRSmoothWindowSize);
                jSONObject.put("level_switch_interval", this.mABRLevelSwitchInterval);
                jSONObject.put("external_level_instant_apply", this.mABRExternalLevelInstantApply);
                jSONObject.put(Scene.SCENE_SERVICE, this.mABRScene);
                jSONObject.put("abr_version", this.mABRVersion);
                jSONObject.put("is_valid", this.mABRIsValid);
                jSONObject.put("close_online_cost_stra", this.mABRCloseOnlineCostStrategy);
                jSONObject.put("abr_initial_level", this.mABRInitialLevel);
                jSONObject.put("abr_min_level", this.mABRMinLevel);
                jSONObject.put("abr_max_level", this.mABRMaxLevel);
                jSONObject.put("bw_coordinator_version", this.mBwCoordinatorVer);
                jSONObject.put("bottleneck_bwe", this.mBottleneckBwe);
                jSONObject.put("interact_br_ratio", this.mRtcBrRatio);
                jSONObject.put("live_br_alloc", this.mLiveBrAlloc);
                jSONObject.put("interact_br_alloc", this.mInteractBrAlloc);
                jSONObject.put("compete_state", this.mBwCompeteState);
                jSONObject.put("bw_coordinator_is_valid", this.mBwCoordinatorIsValid);
                jSONObject.put("live_background_loss", this.mLiveBackgroundLoss);
                jSONObject.put("live_width", this.mLiveWidth);
                jSONObject.put("live_height", this.mLiveHeight);
                jSONObject.put("live_fps", this.mLiveFps);
                jSONObject.put("live_video_max_bw", this.mLiveVideoMaxBw);
                jSONObject.put("live_video_min_bw", this.mLiveVideoMinBw);
                jSONObject.put("live_audio_min_bw", this.mLiveAudioMinBw);
                jSONObject.put("rtc_width", this.mRtcWidth);
                jSONObject.put("rtc_height", this.mRtcHeight);
                jSONObject.put("rtc_fps", this.mRtcFps);
                jSONObject.put("rtc_video_max_bw", this.mRtcVideoMaxBw);
                jSONObject.put("rtc_video_min_bw", this.mRtcVideoMinBw);
                jSONObject.put("min_rtc_bwe", this.mRcInteractBrMinBps);
                jSONObject.put("rtc_video_min_bw", this.mRtcVideoMinBw);
                jSONObject.put("live_audio_min_bw", this.mLiveAudioMinBw);
                jSONObject.put("live_video_min_bw", this.mLiveVideoMinBw);
                jSONObject.put("rtc_br_min_bw", this.mRtcMinBw);
                jSONObject.put("rtc_br_max_bw", this.mRtcMaxBw);
                jSONObject.put("live_br_min_bw", this.mLiveMinBw);
                jSONObject.put("live_br_max_bw", this.mLiveMaxBw);
                jSONObject.put("redistribution_method", this.mRedistributionMethod);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "gratcon10sta", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
        }
        return null;
    }

    private void setupParameter() throws JSONException {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        TEBundle tEBundle;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        int validCaptureFps;
        int validCaptureFps2;
        String strChooseVideoEncode = chooseVideoEncode();
        boolean zIsEnableVideoEncodeAccelera = this.mLiveStreamBuilder.isEnableVideoEncodeAccelera();
        int iChooseProfileLevel = chooseProfileLevel();
        String strChooseAudioEncode = chooseAudioEncode();
        boolean zIsEnableAudioEncodeAccelera = this.mLiveStreamBuilder.isEnableAudioEncodeAccelera();
        int iChooseAudioProfileLevel = chooseAudioProfileLevel();
        LiveStreamLogService liveStreamLogService = this.mStreamLogService;
        if (this.mRTMPTransport != null) {
            AVLog.d("LiveStream", "Dump default rtmp config:");
            this.mTransportOpt.dump();
            this.mTransportOpt.setLong("sei_ntp_time_shift", this.mSeiCurrentShiftDiffTime);
            this.mTransportOpt.setBool("video_enable_sei_callback", this.mLiveStreamBuilder.getPushBase().enableAddSeiListener);
            this.mTransportOpt.setLong("rtmp_init_audio_bitrate", this.mLiveStreamBuilder.getAudioBitrate());
            this.mTransportOpt.setLong("rtmp_init_video_bitrate", this.mLiveStreamBuilder.getVideoBitrate());
            this.mTransportOpt.setLong("rtmp_max_video_bitrate", this.mLiveStreamBuilder.getVideoMaxBitrate());
            this.mTransportOpt.setLong("rtmp_min_video_bitrate", this.mLiveStreamBuilder.getVideoMinBitrate());
            if (this.mProtocolDownGradeFlag && this.mLiveStreamBuilder.getBitrateAdaptStrategy() == 3) {
                this.mTransportOpt.setInt("rtmp_bw_est_strategy", 0);
            } else {
                this.mTransportOpt.setInt("rtmp_bw_est_strategy", this.mLiveStreamBuilder.getBitrateAdaptStrategy());
            }
            this.mTransportOpt.setString("qos_id", this.mLiveStreamBuilder.getQosId());
            this.mTransportOpt.setBool("transport_enable_new_update_send_cache_config", this.mLiveStreamBuilder.getPushBase().newSendCacheConfig);
            if (this.mLiveStreamBuilder.getLiveAuthString() != null) {
                this.mTransportOpt.setString("live_auth_string", this.mLiveStreamBuilder.getLiveAuthString());
            }
            this.mTransportOpt.setBool("video_enable_ntp", false);
            this.mTransportOpt.setString("video_type", strChooseVideoEncode);
            this.mTransportOpt.setBool("video_enable_accelera", zIsEnableVideoEncodeAccelera);
            this.mTransportOpt.setInt("video_width", this.mLiveStreamBuilder.getVideoWidth());
            this.mTransportOpt.setInt("video_height", this.mLiveStreamBuilder.getVideoHeight());
            this.mTransportOpt.setInt("video_profileLevel", iChooseProfileLevel);
            this.mTransportOpt.setInt("video_fps", this.mLiveStreamBuilder.getVideoFps());
            this.mTransportOpt.setInt("video_cap_fps", this.mLiveStreamBuilder.getVideoCaptureFps());
            this.mTransportOpt.setInt("video_gop", getVideoGop());
            this.mTransportOpt.setString("audio_type", strChooseAudioEncode);
            this.mTransportOpt.setBool("audio_enable_accelera", zIsEnableAudioEncodeAccelera);
            this.mTransportOpt.setInt("audio_channels", this.mLiveStreamBuilder.getAudioChannel());
            this.mTransportOpt.setInt("audio_sample", this.mLiveStreamBuilder.getAudioSampleHZ());
            this.mTransportOpt.setInt("audio_bit_width", this.mLiveStreamBuilder.getAudioBitwidth());
            this.mTransportOpt.setLong("audio_bit_rate", this.mLiveStreamBuilder.getAudioBitrate());
            this.mTransportOpt.setInt("audio_profileLevel", iChooseAudioProfileLevel);
            C625770OZo c625770OZo = this.mVideoCapturer;
            if (c625770OZo != null) {
                CameraVideoCapturer cameraVideoCapturerLIZIZ = c625770OZo.LIZIZ();
                if (cameraVideoCapturerLIZIZ != null) {
                    validCaptureFps = cameraVideoCapturerLIZIZ.getValidCaptureFps();
                } else {
                    validCaptureFps = c625770OZo.l;
                }
                if (validCaptureFps != 0) {
                    TEBundle tEBundle2 = this.mTransportOpt;
                    C625770OZo c625770OZo2 = this.mVideoCapturer;
                    CameraVideoCapturer cameraVideoCapturerLIZIZ2 = c625770OZo2.LIZIZ();
                    if (cameraVideoCapturerLIZIZ2 != null) {
                        validCaptureFps2 = cameraVideoCapturerLIZIZ2.getValidCaptureFps();
                    } else {
                        validCaptureFps2 = c625770OZo2.l;
                    }
                    tEBundle2.setInt("video_cap_fps", validCaptureFps2);
                }
            }
            this.mTransportOpt.setBool("hit_node_optimize", this.mDnsOptHit);
            String rtmpTcUrl = getRtmpTcUrl();
            if (!TextUtils.isEmpty(rtmpTcUrl)) {
                this.mTransportOpt.setString("rtmp_tc_url", rtmpTcUrl);
            }
            this.mTransportOpt.setString("session_id", getStreamUniqueId());
            this.mTransportOpt.setBool("rts_enable_dtls", this.mLiveStreamBuilder.rtsEnableDtls());
            this.mTransportOpt.setBool("rtm_enable_https", this.mLiveStreamBuilder.rtmEnableHttps());
            this.mTransportOpt.setBool("rtm_fix_sigslot_crash", this.mLiveStreamBuilder.rtmFixSigslotCrash());
            this.mTransportOpt.setInt("rtm_send_packet_protect", this.mLiveStreamBuilder.rtmSendPacketProtect());
            this.mTransportOpt.setInt("rts_http_port", this.mLiveStreamBuilder.rtsHttpPort());
            this.mTransportOpt.setString("rts_config", this.mLiveStreamBuilder.rtsConfig());
            this.mTransportOpt.setInt("rts_bwe_threshhold", this.mLiveStreamBuilder.getPushBase().rtsBweThreshhold);
            this.mTransportOpt.setString("liveio_settings", this.mLiveStreamBuilder.liveioSettings());
            this.mTransportOpt.setBool("rtm_network_report_enable", this.mLiveStreamBuilder.rtmNetReport());
            this.mTransportOpt.setDouble("rtm_network_poor_los", this.mLiveStreamBuilder.rtmNetPoorLos());
            this.mTransportOpt.setDouble("rtm_network_bad_los", this.mLiveStreamBuilder.rtmNetBadLos());
            this.mTransportOpt.setInt("rtm_network_poor_rtt", this.mLiveStreamBuilder.rtmNetPoorRtt());
            this.mTransportOpt.setInt("rtm_network_bad_rtt", this.mLiveStreamBuilder.rtmNetBadRtt());
            this.mTransportOpt.setInt("rtm_network_poor_interval", this.mLiveStreamBuilder.rtmNetPoorInterval());
            this.mTransportOpt.setInt("rtm_network_bad_interval", this.mLiveStreamBuilder.rtmNetBadInterval());
            this.mTransportOpt.setInt("rtm_stat_interval", this.mLiveStreamBuilder.getSdkSetting().switchParams.LJJI());
            TEBundle tEBundle3 = this.mTransportOpt;
            if (this.mEnableRtmpConnectRedirect && this.mRtmpConnectRedirectCount > 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            tEBundle3.setBool("enable_rtmp_connect_redirect", z5);
            TEBundle tEBundle4 = this.mTransportOpt;
            if (this.mEnableRtmpSendRedirect && this.mRtmpSendRedirectCount > 0) {
                z6 = true;
            } else {
                z6 = false;
            }
            tEBundle4.setBool("enable_rtmp_send_redirect", z6);
            try {
                this.mTransportOpt.setBool("disableAVSyncCheckOpt", JSONObjectProtectorUtils.getBoolean(JSONObjectProtectorUtils.getJSONObject(this.mLiveStreamBuilder.getSdkParams(), "PushBase"), "disableAVSyncCheckOpt"));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.liv5", "set3par1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                updateQuicParams(liveStreamLogService);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "set3par1", "java/lang/Exception", ProfileManager.VERSION);
                AVLog.ioe("LiveStream", "update quic params failed, error: " + e);
            }
            if (this.mLiveStreamBuilder.getRtmpCacheCfgParams() != null) {
                updateRtmpCacheCfg(this.mLiveStreamBuilder.getVideoFps());
            }
            this.mTransportOpt.setBool("rtmp_tcp_cork", this.mLiveStreamBuilder.getPushBase().enableTcpCork);
            try {
                if (((Boolean) JsonUtils.valueForKeyPath(this.mLiveStreamBuilder.mSdkParams, "Switch/fixRtsUpdateVideoBitrateBug")).booleanValue()) {
                    this.mTransportOpt.setBool("fixRtsUpdateVideoBitrateBug", true);
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.av.liv2.liv5", "set3par1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                Boolean bool = (Boolean) JsonUtils.valueForKeyPath(this.mLiveStreamBuilder.mSdkParams, "Switch/transportEnableOptLock");
                TEBundle tEBundle5 = this.mTransportOpt;
                if (bool != null && bool.booleanValue()) {
                    z8 = true;
                } else {
                    z8 = false;
                }
                tEBundle5.setBool("transportEnableOptLock", z8);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.av.liv2.liv5", "set3par1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                Boolean bool2 = (Boolean) JsonUtils.valueForKeyPath(this.mLiveStreamBuilder.mSdkParams, "Switch/enableMetadataCheck");
                TEBundle tEBundle6 = this.mTransportOpt;
                if (bool2 != null && bool2.booleanValue()) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                tEBundle6.setBool("enableMetadataCheck", z7);
            } catch (Throwable th4) {
                CatcherTrace.reportThrowable(th4, "c.s.av.liv2.liv5", "set3par1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            this.mRTMPTransport.setParameter(this.mTransportOpt);
            AVLog.d("LiveStream", "Dump update rtmp config:");
            this.mTransportOpt.dump();
        }
        TEBundle tEBundle7 = this.mEncodeStreamOpt;
        if (tEBundle7 != null) {
            tEBundle7.setString("video_type", strChooseVideoEncode);
            TEBundle tEBundle8 = this.mEncodeStreamOpt;
            if (zIsEnableVideoEncodeAccelera && this.mLiveStreamBuilder.isHWEncodeOesDirectly()) {
                z = true;
            } else {
                z = false;
            }
            tEBundle8.setBool("oes_texture_frame", z);
            this.mEncodeStreamOpt.setBool("video_enable_accelera", zIsEnableVideoEncodeAccelera);
            this.mEncodeStreamOpt.setInt("video_width", this.mLiveStreamBuilder.getVideoWidth());
            this.mEncodeStreamOpt.setInt("video_height", this.mLiveStreamBuilder.getVideoHeight());
            this.mEncodeStreamOpt.setInt("video_profileLevel", iChooseProfileLevel);
            this.mEncodeStreamOpt.setInt("video_fps", this.mLiveStreamBuilder.getVideoFps());
            this.mEncodeStreamOpt.setLong("video_bitrate", this.mLiveStreamBuilder.getVideoBitrate());
            this.mEncodeStreamOpt.setInt("video_gop", getVideoGop());
            this.mEncodeStreamOpt.setBool("enableBFrame", this.mLiveStreamBuilder.isEnableVideoBFrame());
            this.mEncodeStreamOpt.setInt("video_enable_hard_enc_bframe", this.mLiveStreamBuilder.getPushBase().enableHardEncBFrame);
            this.mEncodeStreamOpt.setBundle("roi_settings", this.mLiveStreamBuilder.getRoiSettings());
            this.mEncodeStreamOpt.setInt("video_hard_enc_bitrate_mode", this.mLiveStreamBuilder.getVideoBitrateMode());
            this.mEncodeStreamOpt.setInt("configuration_type", 1);
            this.mEncodeStreamOpt.setBool("video_no_drop_frame", this.mLiveStreamBuilder.isDropFramesDisabled());
            this.mEncodeStreamOpt.setBool("video_fix_hardware_enc_dts", false);
            this.mEncodeStreamOpt.setInt("check_encode_fps_interval", this.mLiveStreamBuilder.getCheckEncodeFpsInterval());
            this.mEncodeStreamOpt.setInt("change_encode_fps_threshold", this.mLiveStreamBuilder.getChangeEncodeFpsThreshold());
            this.mEncodeStreamOpt.setDouble("vfr_supported_ratio", this.mLiveStreamBuilder.getVfrSupportedRatio());
            this.mEncodeStreamOpt.setInt("bytevc1_mosaic_issue_optimize_level", this.mLiveStreamBuilder.getByteVC1MosaicIssueOptimize());
            this.mEncodeStreamOpt.setInt("frame_rate_mode", this.mLiveStreamBuilder.getFrameRateMode());
            this.mEncodeStreamOpt.setInt("software_encoder_min_max_bitrate_adjust", this.mLiveStreamBuilder.getSoftwareEncoderMinMaxBitrateAdjust());
            this.mEncodeStreamOpt.setDouble("software_encoder_bitrate_ratio_max_to_default", this.mLiveStreamBuilder.getSoftwareEncoderBitRateRatioMaxtoDefault());
            this.mEncodeStreamOpt.setDouble("software_encoder_bitrate_ratio_min_to_default", this.mLiveStreamBuilder.getSoftwareEncoderBitRateRatioMintoDefault());
            this.mEncodeStreamOpt.setInt("video_min_bitrate", this.mLiveStreamBuilder.getVideoMinBitrate());
            this.mEncodeStreamOpt.setInt("video_max_bitrate", this.mLiveStreamBuilder.getVideoMaxBitrate());
            this.mEncodeStreamOpt.setInt("bytevc1_preset", this.mLiveStreamBuilder.getByteVC1Preset());
            this.mEncodeStreamOpt.setBool("video_mark_layered_bframe", this.mLiveStreamBuilder.getPushBase().markLayerBFrame);
            this.mEncodeStreamOpt.setBool("video_encode_perf_prior", false);
            this.mEncodeStreamOpt.setBool("video_encoder_get_frame_qp", this.mLiveStreamBuilder.getPushBase().enableGetFrameQP);
            this.mEncodeStreamOpt.setBool("vmixer_planar_render", this.mPublishPlanarRender);
            this.mEncodeStreamOpt.setBool("vmixer_redraw_with_rect_size", this.mLiveStreamBuilder.getPushBase().videoMixerRedrawWithRectSize);
            this.mEncodeStreamOpt.setInt("rc_bitrate_entrance", this.mLiveStreamBuilder.getPushBase().rateControlConfig.LJIL());
            this.mEncodeStreamOpt.setInt("rc_bitrate_enable_psnr", this.mLiveStreamBuilder.getPushBase().rateControlConfig.LJIJJLI());
            this.mEncodeStreamOpt.setInt("bitrate_adjust_freq", this.mLiveStreamBuilder.getPushBase().rateControlConfig.LJIJJ());
            this.mEncodeStreamOpt.setDouble("bytevc1_i_size_factor", this.mLiveStreamBuilder.getPushBase().iSizeFactor);
            JSONObject jSONObjectLIZ = this.mLiveStreamBuilder.getPushBase().LIZ();
            if (jSONObjectLIZ != null) {
                this.mEncodeStreamOpt.setString("videoEncoderStrategy", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
            }
            this.mEncodeStreamOpt.setString("audio_type", strChooseAudioEncode);
            this.mEncodeStreamOpt.setBool("audio_enable_accelera", zIsEnableAudioEncodeAccelera);
            this.mEncodeStreamOpt.setInt("audio_channels", this.mLiveStreamBuilder.getAudioChannel());
            this.mEncodeStreamOpt.setInt("audio_sample", this.mLiveStreamBuilder.getAudioSampleHZ());
            this.mEncodeStreamOpt.setInt("audio_bit_width", this.mLiveStreamBuilder.getAudioBitwidth());
            this.mEncodeStreamOpt.setInt("audio_profileLevel", iChooseAudioProfileLevel);
            this.mEncodeStreamOpt.setLong("audio_bit_rate", this.mLiveStreamBuilder.getAudioBitrate());
            this.mEncodeStreamOpt.setBool("audio_variable_bitrate_switch", this.mLiveStreamBuilder.getAudioVariableBitrateSwitch());
            this.mEncodeStreamOpt.setInt("audio_variable_bitrate_mode", this.mLiveStreamBuilder.getAudioVariableBitrateMode());
            this.mEncodeStreamOpt.setInt("audio_db_cal_switch", this.mLiveStreamBuilder.getAudioCalDBSwitch());
            this.mEncodeStreamOpt.setBool("estream_transport_delay_enable", this.mLiveStreamBuilder.getPushBase().enableRenderStallStats);
            SetupPSNRParameter(this.mEncodeStreamOpt);
            if (this.mLiveStreamBuilder.isEnableConstantTimePeriodGop()) {
                this.mEncodeStreamOpt.setBool("video_const_time_period_gop", true);
            } else if (this.mLiveStreamBuilder.getEnableMaxTimePeriodGopSec() > 0.0d) {
                this.mEncodeStreamOpt.setDouble("video_gop_sec_max", this.mLiveStreamBuilder.getEnableMaxTimePeriodGopSec());
            }
            SITICalculator sITICalculator = this.mSITICalculator;
            if (sITICalculator != null) {
                this.mMediaEncodeStream.setSITICaculator(sITICalculator);
            }
            this.mEncodeStreamOpt.setBool("enable_video_qp_range", this.mLiveStreamBuilder.getPushBase().enableHardwareQPSetting);
            JSONObject jSONObject = this.mLiveStreamBuilder.getPushBase().hardwareEncodeQPCfg;
            if (this.mLiveStreamBuilder.getPushBase().enableHardwareQPSetting && jSONObject != null && (tEBundle = this.mEncodeStreamOpt) != null) {
                tEBundle.setString("video_qp_settings", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            try {
                Boolean bool3 = (Boolean) JsonUtils.valueForKeyPath(this.mLiveStreamBuilder.mSdkParams, "Switch/fixEncoderOptCrash");
                TEBundle tEBundle9 = this.mEncodeStreamOpt;
                if (bool3 != null && bool3.booleanValue()) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                tEBundle9.setBool("fixEncoderOptCrash", z4);
            } catch (Throwable th5) {
                CatcherTrace.reportThrowable(th5, "c.s.av.liv2.liv5", "set3par1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (this.mLiveStreamBuilder.getPushBase().videoFrameDetectParams != null) {
                SetupVideoFrameDetectParam(this.mEncodeStreamOpt);
            }
            try {
                Boolean bool4 = (Boolean) JsonUtils.valueForKeyPath(this.mLiveStreamBuilder.mSdkParams, "Switch/enableVsyncModuleRWLock");
                TEBundle tEBundle10 = this.mEncodeStreamOpt;
                if (bool4 != null && bool4.booleanValue()) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                tEBundle10.setBool("enableVsyncModuleRWLock", z3);
            } catch (Throwable th6) {
                CatcherTrace.reportThrowable(th6, "c.s.av.liv2.liv5", "set3par1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            try {
                Boolean bool5 = (Boolean) JsonUtils.valueForKeyPath(this.mLiveStreamBuilder.mSdkParams, "Switch/optRegisterEncodedObserver");
                TEBundle tEBundle11 = this.mEncodeStreamOpt;
                if (bool5 != null && bool5.booleanValue()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                tEBundle11.setBool("optRegisterEncodedObserver", z2);
            } catch (Throwable th7) {
                CatcherTrace.reportThrowable(th7, "c.s.av.liv2.liv5", "set3par1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            AVLog.iod("LiveStream", "Dump all encodeStream config:" + this.mEncodeStreamOpt.toString());
            this.mMediaEncodeStream.setParameter(this.mEncodeStreamOpt);
            setupMixerParameter();
            setupVsyncParameter();
            setupEncodeFrameSink();
        }
    }

    private boolean enableUrlFallBack(int i) {
        return this.mEnableUrlFallBack;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void registerCameraResolutionListener(ILiveStream.CameraResolutionListener cameraResolutionListener) {
        this.mCameraResolutionCallback = cameraResolutionListener;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setCaptureListener(ILiveStream.ILiveStreamCaptureListener iLiveStreamCaptureListener) {
        this.mCaptureListener = iLiveStreamCaptureListener;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setDataListener(ILiveStream.ILiveStreamDataListener iLiveStreamDataListener) {
        this.mDataListener = iLiveStreamDataListener;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setErrorListener(ILiveStream.ILiveStreamErrorListener iLiveStreamErrorListener) {
        this.mErrorListener = iLiveStreamErrorListener;
    }

    public void setPushStreamStart(boolean z) {
        this.mPushStreamStart = z;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setRadioModeBgBitmap(Bitmap bitmap) {
        setBackGroundPhotoPath(bitmap);
    }

    public void setSingleFrameTime(int i) {
        this.mSingleFrameTime = i;
    }

    public void setStreamUniqueIdentifier(String str) {
        this.mStreamUuid = str;
    }

    public void setupLogServer(LiveStreamLogService liveStreamLogService) {
        this.mStreamLogService = liveStreamLogService;
    }

    public class ResolutionLevel {
        public ResolutionLevel() {
        }
    }

    private boolean isRtmpUrl(String str) {
        return str.startsWith("rtmp://");
    }

    private boolean isRtmpqUrl(String str) {
        return str.startsWith("rtmpq://");
    }

    private boolean isRtmpsUrl(String str) {
        return str.startsWith("rtmps://");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(VideoFrame videoFrame) {
        this.videoFrameDispatcher.dispatchFrame(videoFrame);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateSITIConfig$4(boolean z) {
        SITICalculator sITICalculator = this.mSITICalculator;
        if (sITICalculator != null) {
            sITICalculator.enable(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableScreenAudioCaptureStereo(boolean z) {
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null) {
            c625770OZo.T = z;
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setBackGroundPhotoPath(Bitmap bitmap) {
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null) {
            c625770OZo.LJIIJ(bitmap);
        }
    }

    public void setRoiSwitch(RoiSwitch roiSwitch) {
        if (roiSwitch != null) {
            this.mRoiSwitch = roiSwitch;
        }
    }

    public void updateDetectNetworkQuality(int i) {
        Transport transport = this.mRTMPTransport;
        if (transport != null) {
            transport.updateNetworkQuality(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateSdkParams(String str) {
        throw new AndroidRuntimeException("BUG! should not be here!");
    }

    public static class AudioRecordingCallback extends AudioManager.AudioRecordingCallback {
        public final WeakReference<LiveStreamLogService> mStreamLogService;

        public AudioRecordingCallback(LiveStreamLogService liveStreamLogService) {
            this.mStreamLogService = new WeakReference<>(liveStreamLogService);
        }

        @Override // android.media.AudioManager.AudioRecordingCallback
        public void onRecordingConfigChanged(List<AudioRecordingConfiguration> list) {
            LiveStreamLogService liveStreamLogService;
            super.onRecordingConfigChanged(list);
            if (list.size() > 0 && !DeprecatedLogReportHelper.disableLog()) {
                AudioRecordingConfiguration audioRecordingConfiguration = list.get(0);
                if (Build.VERSION.SDK_INT >= 29 && (liveStreamLogService = this.mStreamLogService.get()) != null && audioRecordingConfiguration != null) {
                    liveStreamLogService.onSessionInterrupt(audioRecordingConfiguration.isClientSilenced());
                }
            }
        }
    }

    private boolean checkAudioCaptureCert(boolean z) {
        return checkAudioCaptureCert(this.mLiveStreamBuilder.getAudioCaptureDevice(), z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$null$12(JSONObject jSONObject) {
        addSeiField("video_color_hist", jSONObject, 1, false, true);
    }

    private void updateAudioBitrate(final int i) {
        Handler handler = this.mWorkThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.61
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    TEBundle tEBundle;
                    LiveStream liveStream = LiveStream.this;
                    if (liveStream.mRTMPTransport != null && (tEBundle = liveStream.mTransportOpt) != null) {
                        tEBundle.setInt("audio_bit_rate", i);
                        LiveStream.this.mTransportOpt.setInt("rtmp_init_audio_bitrate", i);
                        LiveStream.this.mRTMPTransport.updateAudioBitrate(i);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void addAudioFrameAvailableListener(final ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener) {
        Handler handler = this.mWorkThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.43
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener2;
                    AudioFrameAvailableSink audioFrameAvailableSink;
                    if (LiveStream.this.mStatus.get() != 7 && (iAudioFrameAvailableListener2 = iAudioFrameAvailableListener) != null && (audioFrameAvailableSink = LiveStream.this.mAudioFrameAvailableSink) != null) {
                        audioFrameAvailableSink.addListener(iAudioFrameAvailableListener2);
                    }
                }
            });
        }
    }

    public void getVideoFrameElapseInfo(StaticsReport staticsReport) {
        if (this.mLiveStreamBuilder != null && staticsReport != null) {
            VideoFrameStatistics.getStaticsReport(staticsReport);
        }
    }

    public boolean getVideoPreviewFps(LiveStreamReport liveStreamReport) {
        VideoTrack videoTrack = this.mVideoTrack;
        if (videoTrack != null) {
            videoTrack.getStaticsReport(liveStreamReport);
            return true;
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean isMirror(boolean z) {
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null) {
            if (z) {
                return c625770OZo.C;
            }
            return c625770OZo.D;
        }
        return false;
    }

    @Override // com.ss.avframework.engine.AudioSource.PowerObserver
    public void onCalculatePcmPowerEvent(final int i) {
        Handler handler = this.mDataNotifyThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.34
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ILiveStream.ILiveStreamDataListener iLiveStreamDataListener = LiveStream.this.mDataListener;
                    if (iLiveStreamDataListener != null) {
                        iLiveStreamDataListener.onData(1, i, 0);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.engine.Transport.EventObserver
    public void onTransportSeiEventBaseTimeChanged(final long j) {
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.22
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LiveStream.this.mVideoSeiPtsBaseTime = j;
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void removeAudioFrameAvailableListener(final ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener) {
        Handler handler = this.mWorkThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.44
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener2;
                    AudioFrameAvailableSink audioFrameAvailableSink;
                    if (LiveStream.this.mStatus.get() != 7 && (iAudioFrameAvailableListener2 = iAudioFrameAvailableListener) != null && (audioFrameAvailableSink = LiveStream.this.mAudioFrameAvailableSink) != null) {
                        audioFrameAvailableSink.removeListener(iAudioFrameAvailableListener2);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAddSeiListener(final ILiveStream.ILiveStreamAddSeiListener iLiveStreamAddSeiListener) {
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.23
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LiveStream.this.mAddSeiListener = iLiveStreamAddSeiListener;
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int setAudioBitrate(int i) {
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null) {
            int audioBitrate = mediaEncodeStream.setAudioBitrate(i);
            if (audioBitrate > 0) {
                updateAudioBitrate(i);
            }
            return audioBitrate;
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioDecodedDataListener(ILiveStream.IAudioDecodedDataListener iAudioDecodedDataListener) {
        this.mSendAudioPacketListener = iAudioDecodedDataListener;
        AudioDecodeFrameSink audioDecodeFrameSink = this.mAudioDecodeFrameSink;
        if (audioDecodeFrameSink != null) {
            audioDecodeFrameSink.registerDataListener(new AudioDecodeFrameSink.DataListener() { // from class: com.ss.avframework.livestreamv2.LiveStream.46
                @Override // com.ss.avframework.engine.AudioDecodeFrameSink.DataListener
                public void onData(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
                    ILiveStream.IAudioDecodedDataListener iAudioDecodedDataListener2 = LiveStream.this.mSendAudioPacketListener;
                    if (iAudioDecodedDataListener2 != null) {
                        iAudioDecodedDataListener2.onAudioDecodedDataAvailable(byteBuffer, i, i2, i3, j);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioFrameAvailableListener(final ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener) {
        Handler handler = this.mWorkThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.42
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (LiveStream.this.mStatus.get() == 7) {
                        return;
                    }
                    if (iAudioFrameAvailableListener == null) {
                        LiveStream liveStream = LiveStream.this;
                        ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener2 = liveStream.mExternalAudioFrameListener;
                        if (iAudioFrameAvailableListener2 != null) {
                            AudioFrameAvailableSink audioFrameAvailableSink = liveStream.mAudioFrameAvailableSink;
                            if (audioFrameAvailableSink != null) {
                                audioFrameAvailableSink.removeListener(iAudioFrameAvailableListener2);
                            }
                            LiveStream.this.mExternalAudioFrameListener = null;
                            return;
                        }
                        return;
                    }
                    LiveStream liveStream2 = LiveStream.this;
                    if (liveStream2.mAudioFrameAvailableSink == null) {
                        liveStream2.mAudioFrameAvailableSink = new AudioFrameAvailableSink(liveStream2.mWorkThreadHandler, liveStream2.mAudioFrameConsumeThreadHandler, liveStream2.mAudioDeviceModule, liveStream2.mLiveStreamBuilder.getPushBase().enableOptimizeAudioMicObserver);
                    }
                    LiveStream liveStream3 = LiveStream.this;
                    ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener3 = iAudioFrameAvailableListener;
                    liveStream3.mExternalAudioFrameListener = iAudioFrameAvailableListener3;
                    liveStream3.mAudioFrameAvailableSink.addListener(iAudioFrameAvailableListener3);
                    LiveStream.this.addCapturedAudioFrameSinks();
                    AudioCapturer audioCapturer = LiveStream.this.mAudioCapture;
                    if (audioCapturer != null) {
                        audioCapturer.resume();
                    }
                }
            });
        }
    }

    public void setAudioRecordMode(int i) {
        this.mAudioRecordMode = i;
        AudioCapturer audioCapturer = this.mAudioCapture;
        if (audioCapturer != null && (audioCapturer instanceof C626160OaR)) {
            audioCapturer.setMode(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setBackGroundPhotoPath(String str) {
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null) {
            c625770OZo.LJIIJ(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setDns(final IDns iDns) {
        Handler handler = this.mWorkThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.40
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    boolean z;
                    LiveStream liveStream = LiveStream.this;
                    IDns iDns2 = iDns;
                    liveStream.mDns = iDns2;
                    if (iDns2 != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    liveStream.mDnsOptOpen = z;
                    liveStream.mOptUrlMap = new HashMap<>();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("execute setDns, mDnsOptOpen ");
                    sb.append(LiveStream.this.mDnsOptOpen);
                    AVLog.logKibana(5, "LiveStream", StringBuilderCache.release(sb), null);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("execute setDns, mDnsOptOpen ");
                    sb2.append(LiveStream.this.mDnsOptOpen);
                    AVLog.ioi("LiveStream", StringBuilderCache.release(sb2));
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setOriginAudioTrack(final String str) {
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (LiveStream.this.mMediaEncodeStream != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setOriginAudioTrack to:");
                    sb.append(str);
                    sb.append(",Orig Track is:");
                    sb.append(LiveStream.this.getOriginInputAudioStream().name());
                    AVLog.iow("LiveStream-StreamTrace", StringBuilderCache.release(sb));
                    LiveStream.this.mMediaEncodeStream.setOriginAudioTrack(str);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setOriginVideoTrack(final String str) {
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (LiveStream.this.mMediaEncodeStream != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setOriginVideoTrack to:");
                    sb.append(str);
                    sb.append(",Orig Track is:");
                    sb.append(LiveStream.this.getOriginInputVideoStream().name());
                    AVLog.iow("LiveStream-StreamTrace", StringBuilderCache.release(sb));
                    LiveStream.this.mMediaEncodeStream.setOriginVideoTrack(str);
                }
            }
        });
    }

    public void setPushStreamAfterServerMix(final boolean z) {
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LiveStream.this.mPushStreamAfterServerMix = z;
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setTextureFrameAvailableListener(final ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener) {
        Handler handler = this.mWorkThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.41
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PreMixControl preMixControl;
                    if (LiveStream.this.mStatus.get() == 7) {
                        return;
                    }
                    LiveStream liveStream = LiveStream.this;
                    if (liveStream.mTextureFrameAvailableSink == null) {
                        liveStream.mTextureFrameAvailableSink = new TextureFrameAvailableSink();
                    }
                    LiveStream.this.mTextureFrameAvailableSink.setListener(iTextureFrameAvailableListener);
                    LiveStream liveStream2 = LiveStream.this;
                    if (liveStream2.mVideoTrack != null) {
                        if ((liveStream2.mFilterManager instanceof FilterManager) && liveStream2.mLiveStreamBuilder.getInteractRenderSinkSkipJni() && ((preMixControl = LiveStream.this.mPreMixControl) == null || !preMixControl.isEnablePreMix())) {
                            LiveStream liveStream3 = LiveStream.this;
                            liveStream3.videoFrameDispatcher.addVideoSink(VideoFrameDispatcher.SinkType.TYPE_INTERACT_RENDER_SINK, liveStream3.mTextureFrameAvailableSink);
                        } else {
                            LiveStream liveStream4 = LiveStream.this;
                            liveStream4.mVideoTrack.addVideoSink(liveStream4.mTextureFrameAvailableSink);
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void unRegisterAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback) {
        AudioCapturer audioCapturer = this.mAudioCapture;
        if (audioCapturer != null && (audioCapturer instanceof C626160OaR)) {
            audioCapturer.unRegisterAudioRecordingCallback(audioRecordingCallback);
        }
    }

    private int align(int i) {
        int i2;
        if (this.mLiveStreamBuilder.isAlignTo16()) {
            i2 = 16;
        } else {
            i2 = 2;
        }
        return (((i + i2) - 1) / i2) * i2;
    }

    private String getLocalCacheTransferUrl(String str) {
        if (this.mLocalCacheTransferIPMap != null && !TextUtils.isEmpty(str) && this.mLocalCacheTransferIPMap.containsKey(str)) {
            return this.mLocalCacheTransferIPMap.get(str);
        }
        return "INVALID_URL";
    }

    private void initAutoRepushManager(JSONObject jSONObject) {
        this.mAutoRepushManager = new LiveStreamAutoRepushManager(jSONObject);
        Runnable runnable = new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LiveStream liveStream = LiveStream.this;
                liveStream.mAutoRepushManager.detect(liveStream.getStaticsInfoWithKey("estream_venc_real_fps"), LiveStream.this.getStaticsInfoWithKey("estream_transport_real_fps"));
                if (LiveStream.this.mAutoRepushManager.getResult()) {
                    AVLog.ioe("LiveStream", "AutoRepushManager reconnect.");
                    LiveStream.this.mAutoRepushManager.ignoreDetect();
                    LiveStream liveStream2 = LiveStream.this;
                    QmiHandler.removeCallbacks2(liveStream2.mWorkThreadHandler, liveStream2.rtmpReconnectRunnable);
                    LiveStream.this.destroyEncodeStream("AutoRepush");
                    LiveStream liveStream3 = LiveStream.this;
                    liveStream3.mWorkThreadHandler.post(liveStream3.rtmpReconnectRunnable);
                }
                LiveStream liveStream4 = LiveStream.this;
                liveStream4.mWorkThreadHandler.postDelayed(liveStream4.mAutoRepushDetectTask, liveStream4.mAutoRepushManager.getDetectIntervalMs());
            }
        };
        this.mAutoRepushDetectTask = runnable;
        this.mWorkThreadHandler.postDelayed(runnable, this.mAutoRepushManager.getDetectIntervalMs());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setAudioMute$17(boolean z) {
        if (this.mAudioCapture != null) {
            if (!checkAudioCaptureCert(!z) && !z) {
                return;
            } else {
                this.mAudioCapture.mute(z);
            }
        }
        this.mMuted = z;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$updateSITIConfig$3(TEBundle tEBundle) {
        SITICalculator sITICalculator = this.mSITICalculator;
        if (sITICalculator == null) {
            return;
        }
        boolean zIsEnabled = sITICalculator.isEnabled();
        this.mSITICalculator.enable(false);
        this.mSITICalculator.setParameters(tEBundle);
        if (zIsEnabled) {
            this.mSITICalculator.enable(true);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void addCaptureAdaptedSizeChangedCallback(ILiveStream.CaptureAdaptedSizeChangedCallback captureAdaptedSizeChangedCallback) {
        synchronized (this.mAdaptedSizeFence) {
            if (this.mAdaptedSizeChangedCallbacks == null) {
                this.mAdaptedSizeChangedCallbacks = new ArrayList<>();
            }
            if (!this.mAdaptedSizeChangedCallbacks.contains(captureAdaptedSizeChangedCallback)) {
                this.mAdaptedSizeChangedCallbacks.add(captureAdaptedSizeChangedCallback);
            }
        }
    }

    public boolean addMediaEncoderStreamVideoSink(VideoSink videoSink) {
        this.mMediaEncoderStreamVideoSink = videoSink;
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null) {
            mediaEncodeStream.getVideoMixer().addVideoSink(this.mMediaEncoderStreamVideoSink);
            return true;
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean getAdaptedVideoResolution(int[] iArr) {
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo == null || iArr == null || iArr.length <= 1) {
            return false;
        }
        iArr[0] = c625770OZo.W;
        iArr[1] = c625770OZo.f1921X;
        return true;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public long getAudioEncodeTimeStamp(long j) {
        VsyncModule vsyncModule;
        String str = this.mAudioEncodeVsyncName;
        Transport transport = this.mRTMPTransport;
        if (transport != null) {
            vsyncModule = transport.getVsyncModule();
        } else {
            vsyncModule = null;
        }
        if (str != null && vsyncModule != null) {
            return vsyncModule.convertToNowMills(str, j);
        }
        return 0L;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public long getTimestampForKey(int i) {
        Transport transport;
        if (i != 6) {
            if (i == 7 && (transport = this.mRTMPTransport) != null) {
                return transport.getInt64Value(7);
            }
            return 0L;
        }
        Transport transport2 = this.mRTMPTransport;
        if (transport2 != null) {
            return transport2.getInt64Value(6);
        }
        return 0L;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean isEnableMixer(boolean z) {
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null) {
            if (z) {
                return mediaEncodeStream.getAudioMixer().enable();
            }
            return mediaEncodeStream.getVideoMixer().enable();
        }
        return false;
    }

    public boolean isRtsUrl(String str) {
        String[] strArrSplit = str.split("\\?");
        if (strArrSplit == null || strArrSplit.length < 1) {
            return false;
        }
        return strArrSplit[0].contains(".sdp");
    }

    @Override // com.ss.avframework.livestreamv2.filter.VideoAnalysisCallback
    public void onVideoSiResult(float f) {
        addSeiField("video_analysis_si", Float.valueOf(f), 1, false, true);
        reportLiveCoreInfo(104, Math.round(f * 100.0f), 0);
    }

    @Override // com.ss.avframework.livestreamv2.filter.VideoAnalysisCallback
    public void onVideoTiResult(float f) {
        addSeiField("video_analysis_ti", Float.valueOf(f), 1, false, true);
        reportLiveCoreInfo(105, Math.round(f * 100.0f), 0);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void removeCaptureAdaptedSizeChangedCallback(ILiveStream.CaptureAdaptedSizeChangedCallback captureAdaptedSizeChangedCallback) {
        synchronized (this.mAdaptedSizeFence) {
            ArrayList<ILiveStream.CaptureAdaptedSizeChangedCallback> arrayList = this.mAdaptedSizeChangedCallbacks;
            if (arrayList != null && arrayList.contains(captureAdaptedSizeChangedCallback)) {
                this.mAdaptedSizeChangedCallbacks.remove(captureAdaptedSizeChangedCallback);
            }
        }
    }

    public boolean removeMediaEncoderStreamVideoSink(VideoSink videoSink) {
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null) {
            mediaEncodeStream.getVideoMixer().removeVideoSink(videoSink);
            this.mMediaEncoderStreamVideoSink = null;
            return true;
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setOption(LiveStreamOption liveStreamOption) {
        final TEBundle opt = liveStreamOption.getOpt();
        if (this.mStatus.get() != 7) {
            ThreadUtils.invokeAtFrontUninterruptibly(this.mWorkThreadHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.27
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MediaEncodeStream mediaEncodeStream = LiveStream.this.mMediaEncodeStream;
                    if (mediaEncodeStream != null) {
                        mediaEncodeStream.setParameter(opt);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setPublishMixBgColor(int i) {
        VideoMixer videoMixer;
        this.mVideoMixBgColor = i;
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null && (videoMixer = mediaEncodeStream.getVideoMixer()) != null) {
            TEBundle tEBundle = new TEBundle();
            videoMixer.getParameter(tEBundle);
            tEBundle.setInt("vmixer_bg_color", i);
            videoMixer.setParameter(tEBundle);
            tEBundle.release();
        }
    }

    public void setRenderSink(final VideoSink videoSink) {
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.25
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    PreMixControl preMixControl;
                    PreMixControl preMixControl2;
                    VideoSink videoSink2 = videoSink;
                    LiveStream liveStream = LiveStream.this;
                    if (liveStream.mVideoTrack != null && liveStream.mRenderView != null) {
                        if ((liveStream.mFilterManager instanceof FilterManager) && liveStream.mLiveStreamBuilder.getPreviewRenderSinkSkipJni() && ((preMixControl2 = LiveStream.this.mPreMixControl) == null || !preMixControl2.isEnablePreMix())) {
                            LiveStream.this.videoFrameDispatcher.removeVideoSink(VideoFrameDispatcher.SinkType.TYPE_PREVIEW_RENDER_SINK);
                        } else {
                            LiveStream liveStream2 = LiveStream.this;
                            liveStream2.mVideoTrack.removeVideoSink(liveStream2.mRenderView);
                        }
                        LiveStream.this.mRenderView.release();
                        LiveStream.this.mRenderView = null;
                    }
                    VideoSink videoSink3 = LiveStream.this.mRenderView;
                    if (videoSink3 != null) {
                        videoSink3.release();
                        LiveStream.this.mRenderView = null;
                    }
                    LiveStream liveStream3 = LiveStream.this;
                    liveStream3.mRenderView = videoSink2;
                    if (liveStream3.mVideoTrack != null && videoSink2 != null) {
                        if ((liveStream3.mFilterManager instanceof FilterManager) && liveStream3.mLiveStreamBuilder.getPreviewRenderSinkSkipJni() && ((preMixControl = LiveStream.this.mPreMixControl) == null || !preMixControl.isEnablePreMix())) {
                            LiveStream liveStream4 = LiveStream.this;
                            liveStream4.videoFrameDispatcher.addVideoSink(VideoFrameDispatcher.SinkType.TYPE_PREVIEW_RENDER_SINK, liveStream4.mRenderView);
                        } else {
                            LiveStream liveStream5 = LiveStream.this;
                            liveStream5.mVideoTrack.addVideoSink(liveStream5.mRenderView);
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setSeiCurrentShiftDiffTime(long j) {
        TEBundle tEBundle;
        this.mSeiCurrentShiftDiffTime = j;
        if (this.mRTMPTransport != null && (tEBundle = this.mTransportOpt) != null) {
            tEBundle.setLong("sei_ntp_time_shift", j);
            this.mRTMPTransport.setParameter(this.mTransportOpt);
        }
    }

    public void setVideoMixBgColor(int i) {
        VideoMixer videoMixer;
        this.mVideoMixBgColor = i;
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null && (videoMixer = mediaEncodeStream.getVideoMixer()) != null) {
            TEBundle tEBundle = new TEBundle();
            videoMixer.getParameter(tEBundle);
            tEBundle.setInt("vmixer_bg_color", i);
            videoMixer.setParameter(tEBundle);
            tEBundle.release();
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void switchAudioCapture(int i) {
        AudioCapturer audioCapturer = this.mAudioCapture;
        if (audioCapturer == null || !(audioCapturer instanceof C626160OaR) || !checkAudioCaptureCert(i, true)) {
            return;
        }
        ((C626160OaR) this.mAudioCapture).LJIIL(i);
    }

    private int getCurrentCaptureDevice(boolean z) {
        if (z) {
            C625770OZo c625770OZo = this.mVideoCapturer;
            if (c625770OZo == null) {
                return 0;
            }
            return c625770OZo.f;
        }
        AudioCapturer audioCapturer = this.mAudioCapture;
        if (audioCapturer == null) {
            return 0;
        }
        if (audioCapturer instanceof C626160OaR) {
            return ((C626160OaR) audioCapturer).LIZ();
        }
        if (audioCapturer instanceof AudioCapturerOpensles) {
            return 2;
        }
        if (!(audioCapturer instanceof AudioCapturerAudioRecord)) {
            return 0;
        }
        return 1;
    }

    private String getDisPatchedUrl(String str) {
        LiveStreamBuilder liveStreamBuilder = getLiveStreamBuilder();
        if (liveStreamBuilder != null && !isRtsUrl(str)) {
            String pushUrlPrefix = liveStreamBuilder.getPushUrlPrefix();
            int rtmpPort = liveStreamBuilder.getRtmpPort();
            if (pushUrlPrefix.length() > 0 && rtmpPort > 0) {
                String urlPrefixAndPort = setUrlPrefixAndPort(pushUrlPrefix, rtmpPort, str);
                if (!this.mProtocolDownGradeFlag && tryLoadQuicLibrary(urlPrefixAndPort)) {
                    return urlPrefixAndPort;
                }
            }
        }
        return str;
    }

    public static int tellIpVersion(String str) {
        try {
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(\\d+\\.){3}\\d+").matcher(str).matches()) {
                return 4;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(::)?(([0-9A-Fa-f]+)(:|::))*([0-9A-Fa-f]+)(::)?").matcher(str).matches()) {
                return 6;
            }
            return 0;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.liv5", "telipve", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return 0;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r1v3 */
    private boolean tryLoadQuicLibrary(String str) {
        ?? r1;
        if (!str.startsWith("rtmpq")) {
            return false;
        }
        try {
            if (LibraryLoader.loadLibrary("vcbasekit") && LibraryLoader.loadLibrary("ttquic")) {
                r1 = 1;
                AVLog.ioi("LiveStream", "ttquic lib is load success");
            } else {
                r1 = 0;
                AVLog.ioi("LiveStream", "ttquic lib is load fail");
            }
            this.mQuicFlag = r1;
            return r1;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.liv5", "trloqui5lib", "java/lang/Throwable", ProfileManager.VERSION);
            this.mQuicFlag = 0;
            AVLog.ioi("LiveStream", "ttquic lib is load failed，change to nomal tcp");
            return false;
        }
    }

    public void SetEnableVideoFrameDetect(boolean z) {
        VideoTrack videoTrack;
        VideoTrack videoTrack2 = this.mVideoTrack;
        if (videoTrack2 != null) {
            videoTrack2.setEnableDetect(z);
        }
        synchronized (this.mInputStreamListFence) {
            Iterator<IInputVideoStream> it = this.mInputVideoStreams.iterator();
            while (it.hasNext()) {
                IInputVideoStream next = it.next();
                if ((next instanceof InputVideoStream) && (videoTrack = ((InputVideoStream) next).getVideoTrack()) != null) {
                    videoTrack.setEnableDetect(z);
                }
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputAudioStream createInputAudioStream(String str) {
        MediaEngineFactory mediaEngineFactory = this.mMediaEngineFactory;
        if (mediaEngineFactory == null) {
            AVLog.iow("LiveStream", "createInputAudioStream error: mMediaEngineFactory is null");
            return null;
        }
        final InputAudioStream inputAudioStream = new InputAudioStream(mediaEngineFactory, new InputAudioStream.Observer() { // from class: com.ss.avframework.livestreamv2.LiveStream.47
            @Override // com.ss.avframework.livestreamv2.InputAudioStream.Observer
            public void updateVolume(final InputAudioStream inputAudioStream2) {
                LiveStream.this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.47.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        MediaEncodeStream mediaEncodeStream;
                        InputAudioStream inputAudioStream3 = inputAudioStream2;
                        if (inputAudioStream3 != null && (mediaEncodeStream = LiveStream.this.mMediaEncodeStream) != null) {
                            mediaEncodeStream.setAudioMixerDescription(inputAudioStream3.name(), inputAudioStream2.getMixerDescription());
                        }
                    }
                });
            }

            @Override // com.ss.avframework.livestreamv2.InputAudioStream.Observer
            public void releaseInputStream(final InputAudioStream inputAudioStream2) {
                synchronized (LiveStream.this.mInputStreamListFence) {
                    LiveStream.this.mInputAudioStreams.remove(inputAudioStream2);
                }
                ThreadUtils.invokeAtFrontUninterruptibly(LiveStream.this.mWorkThreadHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.47.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        MediaEncodeStream mediaEncodeStream;
                        AudioTrack audioTrack = inputAudioStream2.getAudioTrack();
                        if (audioTrack != null && (mediaEncodeStream = LiveStream.this.mMediaEncodeStream) != null) {
                            mediaEncodeStream.removeTrack(audioTrack);
                        }
                    }
                });
            }
        }, this.mLiveStreamBuilder.getAudioSampleHZ(), this.mLiveStreamBuilder.getAudioChannel(), null, str);
        synchronized (this.mInputStreamListFence) {
            this.mInputAudioStreams.add(inputAudioStream);
        }
        ThreadUtils.invokeAtFrontUninterruptibly(this.mWorkThreadHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.48
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MediaEncodeStream mediaEncodeStream = LiveStream.this.mMediaEncodeStream;
                if (mediaEncodeStream != null) {
                    mediaEncodeStream.addTrack(inputAudioStream.getAudioTrack());
                    LiveStream.this.mMediaEncodeStream.setAudioMixerDescription(inputAudioStream.name(), inputAudioStream.getMixerDescription());
                }
            }
        });
        return inputAudioStream;
    }

    public JSONObject getIpInfoFromStrategy(String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("host", str);
            jSONObject.put("stream_session_vv_id", getLiveStreamUrl());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "gipifstr3", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        JSONObject jSONObject2 = (JSONObject) LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(1, 13, null, jSONObject);
        this.mStrategynodeOptimizerInfos = jSONObject2;
        return jSONObject2;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public double getStaticsInfoWithKey(String str) {
        VideoTrack videoTrack;
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if ((str.equals("estream_transport_real_fps") || str.equals("estream_transport_real_bps") || str.equals("estream_venc_real_fps")) && mediaEncodeStream != null) {
            return mediaEncodeStream.getStaticsInfoWithKey(str);
        }
        if ((str.equals("vsourc_deliver_fps") || str.equals("vsourc_drop_fps")) && (videoTrack = this.mVideoTrack) != null) {
            return videoTrack.getStaticsInfoWithKey(str);
        }
        return 0.0d;
    }

    public String getStringValue(int i) {
        SITICalculator sITICalculator;
        if (i != 21) {
            if (i == 3400 && (sITICalculator = this.mSITICalculator) != null && this.mMediaEncodeStream != null) {
                return sITICalculator.GetPerformance();
            }
            return "";
        }
        synchronized (this.mRTMPTransportFence) {
            Transport transport = this.mRTMPTransport;
            if (transport != null) {
                return transport.getString(i);
            }
            return "";
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioInterruptMode(ILiveStream.AudioInterruptMode audioInterruptMode) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("mode", audioInterruptMode);
            AVLog.onLiveCoreAPI("setAudioInterruptMode", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "setAudioInterruptMode", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AudioCapturer audioCapturer = this.mAudioCapture;
        if (audioCapturer != null && (audioCapturer instanceof C626160OaR)) {
            ((C626160OaR) audioCapturer).z = audioInterruptMode;
        }
        this.mAudioInterruptMode = audioInterruptMode;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioMute(final boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioMute(");
        sb.append(z);
        sb.append(")");
        AVLog.logKibana(4, "LiveStream", StringBuilderCache.release(sb), new Throwable());
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new PrivacyCertManager.RunnableWithCert(new Runnable() { // from class: X.0OYv
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$setAudioMute$17(z);
                }
            }, new int[]{1}));
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioScenario(final int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAudioScenario(");
        sb.append(i);
        sb.append(")");
        AVLog.ioi("LiveStream", StringBuilderCache.release(sb));
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.19
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    AudioDeviceModule audioDeviceModule = LiveStream.this.mAudioDeviceModule;
                    if (audioDeviceModule != null) {
                        audioDeviceModule.setAudioScenario(i);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setEnableServerMix(final boolean z) throws JSONException {
        if (this.mWorkThreadHandler != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enable", z);
                AVLog.onLiveCoreAPI("setEnableServerMix", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "seenaser1mix", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.64
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (z) {
                        LiveStream.this.mStreamLogService.setStatus(2);
                        LiveStream.this.setNativeVeLivePusherStatus(3, "unknown");
                    } else {
                        LiveStream.this.mStreamLogService.resetPushStreamResultVariableByServiceMix();
                        LiveStream.this.mStreamLogService.setStatus(1);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setLowPowerLevel(int i) {
        C625380OYb c625380OYb = this.mLiveStreamStrategy;
        if (c625380OYb != null) {
            if (i != 1 && i != 2 && i != 3) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setLowPowerLevel wrong level:");
                sb.append(i);
                AVLog.logKibana(6, "LiveStream", StringBuilderCache.release(sb), null);
                return;
            }
            c625380OYb.onInfo(1, 1, i);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setLowPowerLevel with level: ");
            sb2.append(i);
            AVLog.logKibana(6, "LiveStream", StringBuilderCache.release(sb2), null);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setShouldAutoReconnect(final boolean z) throws JSONException {
        if (this.mWorkThreadHandler != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enable", z);
                AVLog.onLiveCoreAPI("setShouldAutoReconnect", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "seshoautrec22", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.63
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LiveStream.this.mEnalbeReconnect = z;
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void start(String str) {
        if (this.mStatus.get() != 7) {
            this.mUri = str;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try to start live stream with ");
            sb.append(str);
            AVLog.ioi("LiveStream", StringBuilderCache.release(sb));
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LiveStream liveStream = LiveStream.this;
                    liveStream.mEnalbeReconnect = true;
                    liveStream.doStart();
                    LiveStream.this.mStreamLogService.reset();
                    LiveStream.this.mStreamLogService.startPeriodReport();
                    LiveStream liveStream2 = LiveStream.this;
                    liveStream2.mStreamLogService.setReportStallLog(liveStream2.mEanbleReportStallLog);
                }
            });
            return;
        }
        AVLog.ioe("LiveStream", "Try to start live stream while mStatus is STATUS_END");
    }

    public int startNetworkDetect(String str) {
        if (this.mLiveStreamBuilder.getPushBase().networkDetectParam != null && this.mRTMPTransport != null) {
            if (!this.mInitNetworkNetect) {
                TEBundle tEBundle = new TEBundle();
                setupNetworkDetectOption(tEBundle);
                this.mRTMPTransport.initNetworkDetect(tEBundle);
                this.mInitNetworkNetect = true;
            }
            return this.mRTMPTransport.startNetworkDetect(str);
        }
        return -1;
    }

    private void SetupPSNRParameter(TEBundle tEBundle) {
        tEBundle.setBool("estream_psnr_enable", this.mLiveStreamBuilder.isEnablePSNR());
        if (this.mLiveStreamBuilder.isEnablePSNR()) {
            int pSNRPeriodSeconds = this.mLiveStreamBuilder.getPSNRPeriodSeconds();
            int pSNRStatisticsFrames = this.mLiveStreamBuilder.getPSNRStatisticsFrames();
            C625370OYa c625370OYa = this.mLiveStreamBuilder.getSdkSetting().psnrStatisics;
            tEBundle.setInt("psnr_statistic_frames", pSNRStatisticsFrames);
            tEBundle.setInt("psnr_statistic_period_seconds", pSNRPeriodSeconds);
            tEBundle.setBool("psnr_use_bytevc1_psnr", c625370OYa.LJI());
            tEBundle.setBool("psnr_use_bytevc0_psnr", c625370OYa.LJFF());
            tEBundle.setDouble("psnr_lower_limit", c625370OYa.LIZJ());
            tEBundle.setBool("psnr_report_list", c625370OYa.LJIIIIZZ());
            tEBundle.setBool("psnr_report_frame_spec", c625370OYa.LJII());
        }
    }

    private void addStreamsToEncodeStream(boolean z) {
        AudioTrack audioTrack;
        VideoTrack videoTrack;
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream == null) {
            return;
        }
        if (z) {
            synchronized (this.mInputStreamListFence) {
                Iterator<IInputVideoStream> it = this.mInputVideoStreams.iterator();
                while (it.hasNext()) {
                    IInputVideoStream next = it.next();
                    if ((next instanceof InputVideoStream) && (videoTrack = ((InputVideoStream) next).getVideoTrack()) != null) {
                        mediaEncodeStream.addTrack(videoTrack);
                        mediaEncodeStream.setVideoMixerDescription(next.name(), next.getMixerDescription());
                    }
                }
            }
            return;
        }
        synchronized (this.mInputStreamListFence) {
            Iterator<IInputAudioStream> it2 = this.mInputAudioStreams.iterator();
            while (it2.hasNext()) {
                IInputAudioStream next2 = it2.next();
                if ((next2 instanceof InputAudioStream) && (audioTrack = ((InputAudioStream) next2).getAudioTrack()) != null) {
                    mediaEncodeStream.addTrack(audioTrack);
                    mediaEncodeStream.setAudioMixerDescription(next2.name(), next2.getMixerDescription());
                }
            }
        }
    }

    private String getDifferentIpFromIpList(List<String> list) {
        while (this.mNodeIndex < list.size()) {
            int i = this.mNodeIndex;
            this.mNodeIndex = i + 1;
            String str = list.get(i);
            if (TextUtils.equals(str, this.mLastTryConnectIP)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get the same ip with last time. mLastConnectIP:");
                sb.append(this.mLastTryConnectIP);
                sb.append(", ip:");
                sb.append(str);
                sb.append(", mNodeIndex:");
                sb.append(this.mNodeIndex - 1);
                AVLog.ioe("LiveStream", StringBuilderCache.release(sb));
            } else {
                return str;
            }
        }
        return "";
    }

    private String getStackTrack(String str) {
        String strRelease = "\n";
        for (StackTraceElement stackTraceElement : ThreadMethodProxy.currentThread().getStackTrace()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strRelease);
            sb.append(str);
            sb.append("    at ");
            sb.append(stackTraceElement.getClassName());
            sb.append(".");
            sb.append(stackTraceElement.getMethodName());
            sb.append("(");
            sb.append(stackTraceElement.getFileName());
            sb.append(" :");
            sb.append(stackTraceElement.getLineNumber());
            sb.append(")\n");
            strRelease = StringBuilderCache.release(sb);
        }
        return strRelease;
    }

    private boolean isNodeOptDisabled(String str) {
        C0OYZ nodeOptParams;
        LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
        if (liveStreamBuilder != null) {
            nodeOptParams = liveStreamBuilder.getNodeOptParams();
        } else {
            nodeOptParams = null;
        }
        if (liveStreamBuilder == null || nodeOptParams == null) {
            return false;
        }
        String pushUrlPrefix = liveStreamBuilder.getPushUrlPrefix();
        if (pushUrlPrefix.length() > 0 && liveStreamBuilder.getRtmpPort() > 0) {
            str = pushUrlPrefix;
        }
        if ((!str.startsWith("rtmp://") || !NumberInit.isDefined(Integer.valueOf(nodeOptParams.LIZJ())) || nodeOptParams.LIZJ() != 0) && ((!str.startsWith("rtmps://") || !NumberInit.isDefined(Integer.valueOf(nodeOptParams.LJ())) || nodeOptParams.LJ() != 0) && (!str.startsWith("rtmpq://") || !NumberInit.isDefined(Integer.valueOf(nodeOptParams.LIZLLL())) || nodeOptParams.LIZLLL() != 0))) {
            return false;
        }
        return true;
    }

    private void removeStreamsFromEncodeStream(boolean z) {
        AudioTrack audioTrack;
        VideoTrack videoTrack;
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream == null) {
            return;
        }
        if (z) {
            synchronized (this.mInputStreamListFence) {
                Iterator<IInputVideoStream> it = this.mInputVideoStreams.iterator();
                while (it.hasNext()) {
                    IInputVideoStream next = it.next();
                    if ((next instanceof InputVideoStream) && (videoTrack = ((InputVideoStream) next).getVideoTrack()) != null) {
                        mediaEncodeStream.removeTrack(videoTrack);
                    }
                }
            }
            return;
        }
        synchronized (this.mInputStreamListFence) {
            Iterator<IInputAudioStream> it2 = this.mInputAudioStreams.iterator();
            while (it2.hasNext()) {
                IInputAudioStream next2 = it2.next();
                if ((next2 instanceof InputAudioStream) && (audioTrack = ((InputAudioStream) next2).getAudioTrack()) != null) {
                    mediaEncodeStream.removeTrack(audioTrack);
                }
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputVideoStream createInputVideoStream(String str) {
        MediaEngineFactory mediaEngineFactory = this.mMediaEngineFactory;
        if (mediaEngineFactory == null) {
            AVLog.logKibana(6, "LiveStream", "createInputVideoStream error: mMediaEngineFactory is null", null);
            return null;
        }
        Handler handler = this.mVideoCaptureHandler;
        if (handler == null) {
            AVLog.logKibana(6, "LiveStream", "createInputVideoStream error: mVideoCaptureHandler is null", null);
            return null;
        }
        final InputVideoStream inputVideoStream = new InputVideoStream(mediaEngineFactory, handler, this.mCaptureMonitor, new InputVideoStream.Observer() { // from class: com.ss.avframework.livestreamv2.LiveStream.49
            @Override // com.ss.avframework.livestreamv2.InputVideoStream.Observer
            public void releaseInputStream(final InputVideoStream inputVideoStream2) {
                synchronized (LiveStream.this.mInputStreamListFence) {
                    LiveStream.this.mInputVideoStreams.remove(inputVideoStream2);
                }
                final boolean z = LiveStream.this.mLiveStreamBuilder.getPushBase().UnReleaseInInputStream;
                ThreadUtils.invokeAtFrontUninterruptibly(LiveStream.this.mWorkThreadHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.49.2
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        MediaEncodeStream mediaEncodeStream;
                        VideoTrack videoTrack = inputVideoStream2.getVideoTrack();
                        if (videoTrack != null && (mediaEncodeStream = LiveStream.this.mMediaEncodeStream) != null) {
                            mediaEncodeStream.removeTrack(videoTrack);
                            if (z) {
                                videoTrack.release();
                            }
                        }
                    }
                });
            }

            @Override // com.ss.avframework.livestreamv2.InputVideoStream.Observer
            public void onMixerDescriptionChange(final InputVideoStream inputVideoStream2, final VideoMixer.VideoMixerDescription videoMixerDescription) {
                ThreadUtils.invokeAtFrontUninterruptibly(LiveStream.this.mWorkThreadHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.49.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        MediaEncodeStream mediaEncodeStream;
                        if (inputVideoStream2.getVideoTrack() != null && (mediaEncodeStream = LiveStream.this.mMediaEncodeStream) != null) {
                            mediaEncodeStream.setVideoMixerDescription(inputVideoStream2.name(), videoMixerDescription);
                        }
                    }
                });
            }
        }, this.mLiveStreamBuilder.getVideoWidth(), this.mLiveStreamBuilder.getVideoHeight(), this.mLiveStreamBuilder.getVideoFps(), str, this.mLiveStreamBuilder.getPushBase().UnReleaseInInputStream);
        if (this.mEnableInputVideoDetect) {
            inputVideoStream.getVideoTrack().setEnableDetect(true);
        }
        synchronized (this.mInputStreamListFence) {
            this.mInputVideoStreams.add(inputVideoStream);
        }
        ThreadUtils.invokeAtFrontUninterruptibly(this.mWorkThreadHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.50
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                MediaEncodeStream mediaEncodeStream = LiveStream.this.mMediaEncodeStream;
                if (mediaEncodeStream != null) {
                    mediaEncodeStream.addTrack(inputVideoStream.getVideoTrack());
                    LiveStream.this.mMediaEncodeStream.setVideoMixerDescription(inputVideoStream.name(), inputVideoStream.getMixerDescription());
                }
            }
        });
        return inputVideoStream;
    }

    public void doStop(String str) {
        if (this.mStatus.get() == 4) {
            return;
        }
        if (this.mEnableInputVideoDetect) {
            SetEnableVideoFrameDetect(false);
        }
        if (this.mLiveStreamBuilder.getPushBase().networkDetectParam != null) {
            stopNetworkDetect();
        }
        this.mNodeListenerInternal = null;
        this.mNodeListener = null;
        this.mPreparedIpList = null;
        this.mNodeIndex = 0;
        destroyEncodeStream(str);
        QmiHandler.removeCallbacks2(this.mWorkThreadHandler, this.rtmpReconnectRunnable);
        if (this.mStatus.get() != 8) {
            this.mStatus.set(4);
            reportLiveCoreInfo(3, 0, 0);
        } else {
            AVLog.iow("LiveStream", "Try to stop live stream while mStatus is STATUS_ERROR");
        }
    }

    public long getInt64Value(int i) {
        if (i != 1 && i != 1001 && i != 3003 && i != 3 && i != 4 && i != 5 && i != 6 && i != 7 && i != 2999 && i != 3000) {
            switch (i) {
                case com.xiaomi.mipush.sdk.Constants.ASSEMBLE_PUSH_RETRY_INTERVAL /* 2000 */:
                case 2001:
                case 2002:
                    break;
                default:
                    return 0L;
            }
        }
        synchronized (this.mRTMPTransportFence) {
            Transport transport = this.mRTMPTransport;
            if (transport == null) {
                return 0L;
            }
            return transport.getInt64Value(i);
        }
    }

    public void onAudioEncodeProfileChanged(int i) {
        TEBundle tEBundle;
        TEBundle tEBundle2;
        if (i != 1) {
            if (i != 3) {
                if (i != 4) {
                    return;
                } else {
                    this.mLiveStreamBuilder.getPushBase().LJ = 3;
                }
            } else {
                this.mLiveStreamBuilder.getPushBase().LJ = 2;
            }
        } else {
            this.mLiveStreamBuilder.getPushBase().LJ = 1;
        }
        if (this.mMediaEncodeStream != null && (tEBundle2 = this.mEncodeStreamOpt) != null) {
            tEBundle2.setInt("audio_profileLevel", i);
            this.mMediaEncodeStream.setParameter(this.mEncodeStreamOpt);
        }
        if (this.mRTMPTransport != null && (tEBundle = this.mTransportOpt) != null) {
            tEBundle.setInt("audio_profileLevel", i);
            this.mRTMPTransport.setParameter(this.mTransportOpt);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void sendSdkControlMsg(String str) {
        AVLog.onLiveCoreAPI("sendSdkControlMsg", str);
        try {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            JSONObject jSONObject = new JSONObject(str);
            if (!jSONObject.isNull("type") && "push".equals(JSONObjectProtectorUtils.getString(jSONObject, "type"))) {
                final String string = JSONObjectProtectorUtils.getString(jSONObject, MiPushCommandMessage.KEY_COMMAND);
                final JSONObject jSONObject2 = new JSONObject(JSONObjectProtectorUtils.getString(jSONObject, "params"));
                this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.56
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            LiveStream.this.sendSdkControlMsgInternal(string, jSONObject2);
                            AVLog.ioi("LiveStream", "sendSdkControlMsg end!");
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStream$56", "ru", "org/json/JSONException", ProfileManager.VERSION);
                            AVLog.ioe("LiveStream", "sendSdkControlMsgInternal error:" + e);
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "sensdcon10ms", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sendSdkControlMsg error:");
            sb.append(e);
            AVLog.ioe("LiveStream", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setInfoListener(ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener) {
        LiveStreamBuilder liveStreamBuilder;
        this.mInfoListener = iLiveStreamInfoListener;
        if (this.mBwCoordinatorVer > 0 && iLiveStreamInfoListener != null) {
            synchronized (this) {
                liveStreamBuilder = this.mLiveStreamBuilder;
            }
            if (liveStreamBuilder != null) {
                try {
                    iLiveStreamInfoListener.onInfo(51, liveStreamBuilder.getVideoWidth(), liveStreamBuilder.getVideoHeight());
                    iLiveStreamInfoListener.onInfo(52, liveStreamBuilder.getVideoMinBitrate(), liveStreamBuilder.getVideoMaxBitrate());
                    iLiveStreamInfoListener.onInfo(53, liveStreamBuilder.getAudioBitrate(), liveStreamBuilder.getVideoFps());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "setInfoListener", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setPublishPlanarRender(boolean z) {
        VideoMixer videoMixer;
        boolean z2;
        LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
        if (liveStreamBuilder != null) {
            if (z && liveStreamBuilder.getPushBase().publishPlanarRender) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.mPublishPlanarRender = z2;
        } else {
            this.mPublishPlanarRender = z;
        }
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null && (videoMixer = mediaEncodeStream.getVideoMixer()) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPublishPlanarRender:");
            sb.append(z);
            AVLog.logKibana(4, "LiveStream", StringBuilderCache.release(sb), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setPublishPlanarRender:");
            sb2.append(z);
            AVLog.w("LiveStream", StringBuilderCache.release(sb2));
            TEBundle tEBundle = new TEBundle();
            videoMixer.getParameter(tEBundle);
            tEBundle.setBool("vmixer_planar_render", this.mPublishPlanarRender);
            videoMixer.setParameter(tEBundle);
            tEBundle.release();
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void start(List<String> list) {
        if (this.mStatus.get() != 7) {
            this.mUris = list;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Try to start live stream with ");
            sb.append(list);
            AVLog.ioi("LiveStream", StringBuilderCache.release(sb));
            int i = 0;
            while (i < this.mUris.size()) {
                if (this.mUris.get(i).isEmpty()) {
                    this.mUris.remove(i);
                } else {
                    i++;
                }
            }
            if (this.mUris.isEmpty()) {
                return;
            }
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.8
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LiveStream liveStream = LiveStream.this;
                    liveStream.mEnalbeReconnect = true;
                    LiveStreamLogService liveStreamLogService = liveStream.mStreamLogService;
                    if (liveStreamLogService != null) {
                        liveStreamLogService.reset();
                        liveStreamLogService.startPeriodReport();
                        liveStreamLogService.setReportStallLog(LiveStream.this.mEanbleReportStallLog);
                    }
                    List<String> list2 = LiveStream.this.mUris;
                    if (list2 != null && list2.size() > 1) {
                        LiveStream liveStream2 = LiveStream.this;
                        if (liveStream2.isRtsUrl(liveStream2.mUris.get(0)) && !LibRTMPTransport.TryLoadRtsLibrary()) {
                            LiveStream.this.mUris.remove(0);
                        }
                    }
                    LiveStream.this.doStart();
                }
            });
        }
    }

    public void startRecorder(final String str) {
        boolean zPost;
        if (this.mStatus.get() != 7) {
            zPost = this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.53
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LiveStream liveStream = LiveStream.this;
                    MediaEncodeStream mediaEncodeStream = liveStream.mMediaEncodeStream;
                    if (mediaEncodeStream != null) {
                        mediaEncodeStream.startRecord(str);
                        return;
                    }
                    IRecorderManager externRecordMgr = liveStream.mRecorderManager.getExternRecordMgr();
                    if (!(externRecordMgr instanceof SharedEncoderRecorder)) {
                        return;
                    }
                    ((SharedEncoderRecorder) externRecordMgr).onEvent(11, 0, 0L, "EncodeStream is null, maybe publish no start.");
                }
            });
        } else {
            zPost = false;
        }
        RecorderManager recorderManager = this.mRecorderManager;
        if (!zPost && recorderManager != null) {
            IRecorderManager externRecordMgr = recorderManager.getExternRecordMgr();
            if (externRecordMgr instanceof SharedEncoderRecorder) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Publiser status exception(");
                sb.append(this.mStatus);
                sb.append(")");
                ((SharedEncoderRecorder) externRecordMgr).onEvent(11, 0, 0L, StringBuilderCache.release(sb));
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void switchAudioMode(int i) {
        Object objValueOf;
        if (i != 6 && this.mLiveStreamBuilder.getVideoCaptureDevice() == 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Screen mode ignore switch, current mode ");
            sb.append(this.mAudioRecordMode);
            sb.append(", mode=");
            AudioCapturer audioCapturer = this.mAudioCapture;
            if (audioCapturer != null) {
                objValueOf = Integer.valueOf(audioCapturer.getMode());
            } else {
                objValueOf = GeckoXAdapter.INVALID_BUCKET_ID;
            }
            sb.append(objValueOf);
            AVLog.iod("LiveStream", StringBuilderCache.release(sb));
            return;
        }
        setAudioRecordMode(i);
        AudioCapturer audioCapturer2 = this.mAudioCapture;
        if (audioCapturer2 != null && (audioCapturer2 instanceof C626160OaR)) {
            ((C626160OaR) audioCapturer2).LJIIJJI(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void switchVideoCapture(final int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Call switchVideoCapture.from");
        sb.append(this.mLiveStreamBuilder.getVideoCaptureDevice());
        sb.append(" ,to ");
        sb.append(i);
        AVLog.ioi("CameraVideoCapturer", StringBuilderCache.release(sb));
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new PrivacyCertManager.RunnableWithCert(new Runnable() { // from class: X.0OYu
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$switchVideoCapture$16(i);
                }
            }, new int[]{0}));
        }
    }

    private void adjustParameters(LiveStreamBuilder liveStreamBuilder) {
        int videoMaxBitrate = liveStreamBuilder.getVideoMaxBitrate();
        int videoMinBitrate = liveStreamBuilder.getVideoMinBitrate();
        int videoBitrate = liveStreamBuilder.getVideoBitrate();
        if (videoMaxBitrate < videoBitrate) {
            videoMaxBitrate = (videoBitrate * 5) / 3;
        }
        if (videoMinBitrate < 1 || videoMinBitrate > videoBitrate) {
            videoMinBitrate = (videoBitrate * 2) / 5;
        }
        int bitrateAdjustSwitch = liveStreamBuilder.getBitrateAdjustSwitch();
        if (liveStreamBuilder.getSetInitBitrateToMax() > 0) {
            videoBitrate = videoMaxBitrate;
        }
        if (bitrateAdjustSwitch > 0) {
            videoMinBitrate = videoMaxBitrate;
            videoBitrate = videoMaxBitrate;
        }
        this.mLiveStreamBuilder.setVideoMaxBitrate(videoMaxBitrate);
        this.mLiveStreamBuilder.setVideoMinBitrate(videoMinBitrate);
        this.mLiveStreamBuilder.setVideoBitrate(videoBitrate);
        int[] iArr = this.mLiveBitrateSave;
        iArr[0] = videoBitrate;
        iArr[1] = videoMinBitrate;
        iArr[2] = videoMaxBitrate;
        getVideoGop();
        int videoWidth = liveStreamBuilder.getVideoWidth();
        int videoHeight = liveStreamBuilder.getVideoHeight();
        int iAlign = align(videoWidth);
        int iAlign2 = align(videoHeight);
        this.mLiveStreamBuilder.setVideoWidth(iAlign);
        this.mLiveStreamBuilder.setVideoHeight(iAlign2);
        this.mAdjustBitrate = this.mLiveStreamBuilder.getVideoBitrate();
        int vsyncModuleMaxIntevalOnNowMs = this.mLiveStreamBuilder.getVsyncModuleMaxIntevalOnNowMs();
        if (this.mLiveStreamBuilder.getVsyncModuleMaxIntevalOnFrameMs() < 300) {
            this.mLiveStreamBuilder.setVsyncModuleMaxIntevalOnFrameMs(300);
        }
        if (vsyncModuleMaxIntevalOnNowMs < 300) {
            this.mLiveStreamBuilder.setVsyncModuleMaxIntevalOnNowMs(300);
        }
        int captureAdaptedWidth = this.mLiveStreamBuilder.getCaptureAdaptedWidth();
        if (this.mLiveStreamBuilder.getCaptureAdaptedHeight() < 1 || captureAdaptedWidth < 1) {
            int videoHeight2 = this.mLiveStreamBuilder.getVideoHeight();
            this.mLiveStreamBuilder.setCaptureAdaptedWidth(this.mLiveStreamBuilder.getVideoWidth());
            this.mLiveStreamBuilder.setCaptureAdaptedHeight(videoHeight2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void checkBitrateFrameRateForUpdate(com.ss.avframework.utils.TEBundle r13) {
        /*
            r12 = this;
            java.lang.String r1 = "from"
            boolean r0 = r13.contains(r1)
            if (r0 == 0) goto Lda
            java.lang.String r8 = r13.getString(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r8)
            if (r0 != 0) goto Lda
        L12:
            java.lang.String r2 = "width"
            boolean r0 = r13.contains(r2)
            r11 = 0
            r10 = 1
            if (r0 == 0) goto Ld7
            java.lang.String r1 = "height"
            boolean r0 = r13.contains(r1)
            if (r0 == 0) goto Ld7
            int r2 = r13.getInt(r2)
            int r1 = r13.getInt(r1)
            com.ss.avframework.livestreamv2.LiveStreamBuilder r0 = r12.mLiveStreamBuilder
            int r0 = r0.getVideoWidth()
            if (r2 != r0) goto L3c
            com.ss.avframework.livestreamv2.LiveStreamBuilder r0 = r12.mLiveStreamBuilder
            int r0 = r0.getVideoHeight()
            if (r1 == r0) goto Ld7
        L3c:
            r4 = 1
        L3d:
            java.lang.String r6 = "defaultBitrate"
            boolean r0 = r13.contains(r6)
            java.lang.String r2 = "maxBitrate"
            java.lang.String r5 = "minBitrate"
            if (r0 == 0) goto Ld5
            boolean r0 = r13.contains(r5)
            if (r0 == 0) goto Ld5
            boolean r0 = r13.contains(r2)
            if (r0 == 0) goto Ld5
            com.ss.avframework.livestreamv2.LiveStreamBpsFpsUpdater r7 = r12.mBpsFpsUpdater
            int r3 = r13.getInt(r6)
            int r1 = r13.getInt(r5)
            int r0 = r13.getInt(r2)
            r7.calculateBitrateRange(r3, r1, r0, r8)
            r1 = 1
        L67:
            java.lang.String r9 = "bitrateRatio"
            boolean r0 = r13.contains(r9)
            if (r0 == 0) goto L7d
            com.ss.avframework.livestreamv2.LiveStreamBpsFpsUpdater r7 = r12.mBpsFpsUpdater
            double r0 = r13.getDouble(r9)
            float r3 = (float) r0
            r7.calculateBitrateRatio(r3, r8)
            r13.remove(r9)
            r1 = 1
        L7d:
            java.lang.String r3 = "fps"
            boolean r0 = r13.contains(r3)
            if (r0 == 0) goto L8f
            com.ss.avframework.livestreamv2.LiveStreamBpsFpsUpdater r1 = r12.mBpsFpsUpdater
            int r0 = r13.getInt(r3)
            r1.calculateFrameRate(r0, r8)
            r1 = 1
        L8f:
            boolean r0 = r12.updateSITIConfig(r13, r4)
            if (r0 != 0) goto L97
            if (r1 == 0) goto Lcb
        L97:
            com.ss.avframework.livestreamv2.LiveStreamBpsFpsUpdater r0 = r12.mBpsFpsUpdater
            int[] r1 = r0.getBitrateRangeForUpdate()
            if (r1 == 0) goto Lcb
            r0 = r1[r11]
            r13.setInt(r6, r0)
            r0 = r1[r10]
            r13.setInt(r5, r0)
            r0 = 2
            r0 = r1[r0]
            r13.setInt(r2, r0)
        Laf:
            com.ss.avframework.livestreamv2.LiveStreamBpsFpsUpdater r0 = r12.mBpsFpsUpdater
            int r2 = r0.getFpsForUpdate()
            if (r2 <= 0) goto Lc7
            r13.setInt(r3, r2)
        Lba:
            if (r4 == 0) goto Lc6
            X.0OZL r1 = r12.mFpsLevelStrategy
            if (r1 == 0) goto Lc6
            int r0 = r1.LIZJ
            if (r2 == r0) goto Lc6
            r1.LIZJ = r2
        Lc6:
            return
        Lc7:
            r13.remove(r3)
            goto Lba
        Lcb:
            r13.remove(r6)
            r13.remove(r5)
            r13.remove(r2)
            goto Laf
        Ld5:
            r1 = 0
            goto L67
        Ld7:
            r4 = 0
            goto L3d
        Lda:
            java.lang.String r8 = "user"
            goto L12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.LiveStream.checkBitrateFrameRateForUpdate(com.ss.avframework.utils.TEBundle):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$switchVideoCapture$16(int i) {
        boolean z;
        boolean z2;
        LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
        if (this.mStatus.get() != 7 && liveStreamBuilder != null) {
            boolean z3 = false;
            if (i == 5) {
                z = true;
            } else {
                z = false;
            }
            this.mIsRadioMode = z;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Call switchVideoCapture. from ");
            sb.append(this.mLiveStreamBuilder.getVideoCaptureDevice());
            sb.append(", to ");
            sb.append(i);
            AVLog.logKibana(4, "LiveStream", StringBuilderCache.release(sb), null);
            liveStreamBuilder.setVideoCaptureDevice(i);
            C625770OZo c625770OZo = this.mVideoCapturer;
            if (c625770OZo != null) {
                if (c625770OZo.n != 2) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Switch video capture to ");
                    sb2.append(i);
                    AVLog.ioi("LiveStream", StringBuilderCache.release(sb2));
                    C625770OZo c625770OZo2 = this.mVideoCapturer;
                    Intent screenCaptureIntent = liveStreamBuilder.getScreenCaptureIntent();
                    int i2 = c625770OZo2.f;
                    if (i2 != 1 && i2 != 2) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    boolean z4 = !z2;
                    if (i == 1 || i == 2) {
                        z3 = true;
                    }
                    boolean z5 = !z3;
                    if ((z2 && z5) || (z4 && z3)) {
                        c625770OZo2.U = true;
                    }
                    c625770OZo2.LJIILIIL(i, screenCaptureIntent);
                    return;
                }
                AVLog.logKibana(6, "LiveStream-VideoCapture", "mVideoCapturer status error.", null);
                return;
            }
            AVLog.logKibana(6, "LiveStream-VideoCapture", "Maybe video capture already to stopped.", null);
        }
    }

    private void setupNetworkDetectOption(TEBundle tEBundle) {
        JSONObject jSONObject = this.mLiveStreamBuilder.getPushBase().networkDetectParam;
        if (jSONObject == null) {
            return;
        }
        if (jSONObject.has("enable_network_detect")) {
            tEBundle.setBool("enable_network_detect", jSONObject.optBoolean("enable_network_detect", false));
        }
        if (jSONObject.has("first_ttl")) {
            tEBundle.setInt("first_ttl", jSONObject.optInt("first_ttl", 1));
        }
        if (jSONObject.has("max_ttl")) {
            tEBundle.setInt("max_ttl", jSONObject.optInt("max_ttl", 32));
        }
        if (jSONObject.has("probes_per_hop")) {
            tEBundle.setInt("probes_per_hop", jSONObject.optInt("probes_per_hop", 3));
        }
        if (jSONObject.has("probe_timeout_ms")) {
            tEBundle.setInt("probe_timeout_ms", jSONObject.optInt("probe_timeout_ms", LivePhotoEditExperiments.DEFAULT));
        }
        if (jSONObject.has("min_detect_interval")) {
            tEBundle.setInt("min_detect_interval", jSONObject.optInt("min_detect_interval", 5000));
        }
        if (jSONObject.has("max_detect_interval")) {
            tEBundle.setInt("max_detect_interval", jSONObject.optInt("max_detect_interval", 5000));
        }
        if (jSONObject.has("enable_ping_target")) {
            tEBundle.setBool("enable_ping_target", jSONObject.optBoolean("enable_ping_target", false));
        }
        if (jSONObject.has("ping_probe_count")) {
            tEBundle.setInt("ping_probe_count", jSONObject.optInt("ping_probe_count", 10));
        }
        if (jSONObject.has("enable_ipv6")) {
            tEBundle.setBool("enable_ipv6", jSONObject.optBoolean("enable_ipv6", false));
        }
        if (jSONObject.has("fix_destroy_issue")) {
            tEBundle.setBool("fix_destroy_issue", jSONObject.optBoolean("fix_destroy_issue", false));
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean getLiveStreamInfo(LiveStreamReport liveStreamReport) {
        try {
            if (this.mReportFence.readLock().tryLock(100L, TimeUnit.MILLISECONDS)) {
                liveStreamReport.clear();
                liveStreamReport.setTransportAdjustBps(this.mAdjustBitrate);
                synchronized (this.mReportFence.readLock()) {
                    MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
                    if (mediaEncodeStream != null) {
                        mediaEncodeStream.getStaticsReport(liveStreamReport);
                        liveStreamReport.setAudioMixerCostTimePerFrameMs(this.mMediaEncodeStream.getAudioMixer().getAvgCostTimePerFrameMs());
                        liveStreamReport.setVideoMixerCostTimePerFrameMs(this.mMediaEncodeStream.getVideoMixer().getAvgCostTimePerFrameMs());
                    }
                }
                VideoTrack videoTrack = this.mVideoTrack;
                if (videoTrack != null) {
                    videoTrack.getStaticsReport(liveStreamReport);
                }
                AudioTrack audioTrack = this.mAudioTrack;
                if (audioTrack != null) {
                    audioTrack.getStaticsReport(liveStreamReport);
                }
                C625770OZo c625770OZo = this.mVideoCapturer;
                if (c625770OZo != null) {
                    c625770OZo.getStaticsReport(liveStreamReport);
                }
                synchronized (this.mRTMPTransportFence) {
                    Transport transport = this.mRTMPTransport;
                    if (transport != null) {
                        transport.getStaticsReport(liveStreamReport);
                    }
                }
                if (this.mLiveStreamBuilder != null) {
                    VideoFrameStatistics.getStaticsReport(liveStreamReport);
                }
                this.mReportFence.readLock().unlock();
                return true;
            }
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "glivstr1i", "java/lang/InterruptedException", ProfileManager.VERSION);
        }
        AVLog.w("LiveStream", "Maybe be stream will be release.");
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateSdkParams(final TEBundle tEBundle) {
        if (tEBundle == null) {
            AVLog.ioe("LiveStream", "updateSdkParams with a null TEBundle");
            return;
        }
        if (!tEBundle.contains("from")) {
            tEBundle.setString("from", "user");
        }
        int videoFps = this.mLiveStreamBuilder.getVideoFps();
        checkBitrateFrameRateForUpdate(tEBundle);
        boolean zCheckParamsForUpdate = this.mLiveStreamBuilder.checkParamsForUpdate(tEBundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSdkParams-Bundle");
        sb.append(tEBundle);
        AVLog.logKibana(5, "LiveStream", StringBuilderCache.release(sb), null);
        int videoFps2 = this.mLiveStreamBuilder.getVideoFps();
        ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener = this.mInfoListener;
        if (videoFps != videoFps2 && iLiveStreamInfoListener != null) {
            iLiveStreamInfoListener.onInfo(34, videoFps2, 0);
        }
        if (this.mAudioDeviceModule != null && tEBundle.contains("adm_ns_type")) {
            this.mAudioDeviceModule.setParameter(tEBundle);
        }
        adaptedVideoResolution(this.mLiveStreamBuilder.getCaptureAdaptedWidth(), this.mLiveStreamBuilder.getCaptureAdaptedHeight(), this.mLiveStreamBuilder.getVideoFps());
        updateCaptureVideoResolution(this.mLiveStreamBuilder.getVideoCaptureWidth(), this.mLiveStreamBuilder.getVideoCaptureHeight());
        if (tEBundle.contains("audioBitrate")) {
            final int i = tEBundle.getInt("audioBitrate");
            tEBundle.setInt("rtmp_init_audio_bitrate", i);
            tEBundle.setInt("audio_bit_rate", i);
            tEBundle.remove("audioBitrate");
            if (this.mLiveStreamBuilder.getSdkSetting().switchParams.LJI()) {
                tEBundle = new TEBundle(tEBundle);
            }
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.57
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    MediaEncodeStream mediaEncodeStream = LiveStream.this.mMediaEncodeStream;
                    if (mediaEncodeStream != null) {
                        mediaEncodeStream.setAudioBitrate(i);
                    }
                    Transport transport = LiveStream.this.mRTMPTransport;
                    if (transport != null) {
                        transport.setParameter(tEBundle);
                    }
                    LiveStream.this.mLiveStreamBuilder.setAudioBitrate(i);
                }
            });
        }
        if (zCheckParamsForUpdate && this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OZ3
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.doTriggerEncoderParams();
                }
            });
        }
    }

    private void SetupVideoFrameDetectParam(TEBundle tEBundle) {
        JSONObject jSONObject = this.mLiveStreamBuilder.getPushBase().videoFrameDetectParams;
        if (jSONObject == null) {
            return;
        }
        if (jSONObject.has("enable_input_detect")) {
            boolean zOptBoolean = jSONObject.optBoolean("enable_input_detect", false);
            tEBundle.setBool("enable_input_video_detect", zOptBoolean);
            this.mEnableInputVideoDetect = zOptBoolean;
        }
        if (jSONObject.has("enable_encode_detect")) {
            tEBundle.setBool("enable_encode_video_detect", jSONObject.optBoolean("enable_encode_detect", false));
        }
        if (jSONObject.has("width")) {
            tEBundle.setInt("detect_width", jSONObject.optInt("width", 0));
        }
        if (jSONObject.has("height")) {
            tEBundle.setInt("detect_height", jSONObject.optInt("height", 0));
        }
        if (jSONObject.has("y_threshold")) {
            tEBundle.setDouble("y_threshold", jSONObject.optDouble("y_threshold", 1.0d));
        }
        if (jSONObject.has("uv_threshold")) {
            tEBundle.setDouble("uv_threshold", jSONObject.optDouble("uv_threshold", 1.0d));
        }
        if (jSONObject.has("uv_color_ratio")) {
            tEBundle.setDouble("uv_color_ratio", jSONObject.optDouble("uv_color_ratio", 0.0d));
        }
        if (jSONObject.has("y_color_ratio")) {
            tEBundle.setDouble("y_color_ratio", jSONObject.optDouble("y_color_ratio", 0.0d));
        }
        if (jSONObject.has("detect_interval")) {
            tEBundle.setInt("detect_interval", jSONObject.optInt("detect_interval", 0));
        }
        if (jSONObject.has("report_performance")) {
            tEBundle.setBool("report_performance", jSONObject.optBoolean("report_performance", false));
        }
        if (jSONObject.has("report_verbose")) {
            tEBundle.setBool("report_verbose", jSONObject.optBoolean("report_verbose", false));
        }
        if (jSONObject.has("max_detect_elapsed")) {
            tEBundle.setInt("max_detect_elapse_ms", jSONObject.optInt("max_detect_elapsed", 0));
        }
        if (jSONObject.has("max_detect_node_num")) {
            tEBundle.setInt("max_detect_num", jSONObject.optInt("max_detect_node_num", 0));
        }
        if (jSONObject.has("enable_yuv_detect")) {
            tEBundle.setBool("enable_yuv_detect", jSONObject.optBoolean("enable_yuv_detect", false));
        }
        if (jSONObject.has("max_detect_slow_times")) {
            tEBundle.setInt("max_detect_slow_times", jSONObject.optInt("max_detect_slow_times", 0));
        }
        if (jSONObject.has("histogram_bin_step")) {
            tEBundle.setInt("histogram_bin_step", jSONObject.optInt("histogram_bin_step", 0));
        }
        if (jSONObject.has("report_detect_count")) {
            tEBundle.setBool("report_detect_count", jSONObject.optBoolean("report_detect_count", false));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fc A[Catch: Exception -> 0x0131, TRY_LEAVE, TryCatch #5 {Exception -> 0x0131, blocks: (B:44:0x00ed, B:46:0x00fc), top: B:85:0x00ed }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x011f A[Catch: Exception -> 0x0133, TryCatch #2 {Exception -> 0x0133, blocks: (B:47:0x0101, B:49:0x011f, B:50:0x0122), top: B:79:0x0101 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0189 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0146 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void initBmfVideoFilters(com.ss.avframework.livestreamv2.filter.BmfFilterManager r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.LiveStream.initBmfVideoFilters(com.ss.avframework.livestreamv2.filter.BmfFilterManager):void");
    }

    public void destroyEncodeStream(String str) {
        VideoMixer videoMixer;
        VideoSink videoSink;
        AudioTrack audioTrack;
        VideoTrack videoTrack;
        if (this.mLiveStreamBuilder.getPushBase().networkDetectParam != null) {
            stopNetworkDetect();
        }
        C625380OYb c625380OYb = this.mLiveStreamStrategy;
        if (c625380OYb != null) {
            c625380OYb.release();
            this.mLiveStreamStrategy = null;
        }
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null) {
            mediaEncodeStream.stop();
            this.mMediaEncodeStream.registerObserver(null);
        }
        if (!this.mOptimizedRemoveTrack) {
            this.mReportFence.writeLock().lock();
            MediaEncodeStream mediaEncodeStream2 = this.mMediaEncodeStream;
            if (mediaEncodeStream2 != null && (videoTrack = this.mVideoTrack) != null) {
                mediaEncodeStream2.removeTrack(videoTrack);
                removeStreamsFromEncodeStream(true);
            }
            MediaEncodeStream mediaEncodeStream3 = this.mMediaEncodeStream;
            if (mediaEncodeStream3 != null && (audioTrack = this.mAudioTrack) != null) {
                mediaEncodeStream3.removeTrack(audioTrack);
                removeStreamsFromEncodeStream(false);
            }
            MediaEncodeStream mediaEncodeStream4 = this.mMediaEncodeStream;
            if (mediaEncodeStream4 != null) {
                VideoMixer videoMixer2 = mediaEncodeStream4.getVideoMixer();
                if (videoMixer2 != null && (videoSink = this.mEncodeFrameSink) != null) {
                    videoMixer2.removeVideoSink(videoSink);
                }
                this.mMediaEncodeStream.release();
                this.mMediaEncodeStream = null;
            }
            this.mReportFence.writeLock().unlock();
        }
        this.mReportFence.writeLock().lock();
        TEBundle tEBundle = this.mEncodeStreamOpt;
        if (tEBundle != null) {
            tEBundle.release();
            this.mEncodeStreamOpt = null;
        }
        TEBundle tEBundle2 = this.mTransportOpt;
        if (tEBundle2 != null) {
            tEBundle2.release();
            this.mTransportOpt = null;
        }
        if (this.mEncodeFrameSink != null) {
            MediaEncodeStream mediaEncodeStream5 = this.mMediaEncodeStream;
            if (mediaEncodeStream5 != null && (videoMixer = mediaEncodeStream5.getVideoMixer()) != null) {
                videoMixer.removeVideoSink(this.mEncodeFrameSink);
            }
            this.mEncodeFrameSink.release();
            this.mEncodeFrameSink = null;
        }
        VideoDumpProxy.RawVideoDumperProxy rawVideoDumperProxy = this.mEncodeFrameDumper;
        if (rawVideoDumperProxy != null) {
            rawVideoDumperProxy.release();
            this.mEncodeFrameDumper = null;
        }
        synchronized (this.mRTMPTransportFence) {
            Transport transport = this.mRTMPTransport;
            if (transport != null) {
                if (this.mPushStreamStallRecorder != null) {
                    transport.setPushStreamStallRecorder(null);
                }
                if (this.mABRManager != null) {
                    this.mRTMPTransport.setABRManager(null);
                }
                if (this.mBwCoordinator != null) {
                    this.mRTMPTransport.setBandwidthCoordinator(null);
                }
                this.mRTMPTransport.release();
                this.mRTMPTransport = null;
            }
        }
        this.mReportFence.writeLock().unlock();
        IAudioFilterManager iAudioFilterManager = this.mAudioFilterManager;
        if (iAudioFilterManager != null) {
            iAudioFilterManager.stop();
        }
        if (this.mRtmpRedirectStatus.get() == 2 || this.mRtmpRedirectStatus.get() == 4) {
            this.mRtmpRedirectStatus.set(5);
        }
        LiveStreamLogService liveStreamLogService = this.mStreamLogService;
        if (liveStreamLogService != null) {
            liveStreamLogService.onConnectEnd(this.mStatus.get(), str);
        }
    }

    private void updateQuicParams(LiveStreamLogService liveStreamLogService) {
        boolean z;
        boolean z2;
        if (this.mLiveStreamBuilder.getQuicParams() != null) {
            C0OYR quicParams = this.mLiveStreamBuilder.getQuicParams();
            boolean z3 = false;
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJIII()))) {
                if (quicParams.LJJIII() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                this.mEnableProtocolDownGrade = z2;
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJIIJ()))) {
                this.mRtmpReConnectCountsThreshold = quicParams.LJJIIJ();
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIIIIZZ()))) {
                if (quicParams.LJIIIIZZ() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                this.mEableDownGradeInSend = z;
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJIII()))) {
                if (quicParams.LIZ() == 1) {
                    z3 = true;
                }
                this.mAbkeyEnableProtocolDownGrade = z3;
            }
            TEBundle tEBundle = new TEBundle();
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIIL()))) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.mLiveStreamBuilder.getContext().getApplicationContext()).getAbsolutePath());
                sb.append(File.separator);
                sb.append("pushstream.scfg");
                tEBundle.setString("scfg_address", StringBuilderCache.release(sb));
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJ()))) {
                tEBundle.setInt("congestion_type", quicParams.LJ());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIL()))) {
                tEBundle.setInt("loss_detection_type", quicParams.LJIL());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJIIZI()))) {
                tEBundle.setInt("quic_version", quicParams.LJJIIZI());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIJJLI()))) {
                tEBundle.setInt("log_level", quicParams.LJIJJLI());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LIZIZ()))) {
                tEBundle.setInt("adapt_est_bw_to_quic_bw", quicParams.LIZIZ());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJII()))) {
                tEBundle.setInt("enable_cert_verify", quicParams.LJII());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIJI()))) {
                tEBundle.setInt("init_mtu", quicParams.LJIJI());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIIJ()))) {
                tEBundle.setInt("enable_mtu_discovery", quicParams.LJIIJ());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIJ()))) {
                tEBundle.setInt("init_cwnd", quicParams.LJIJ());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJFF()))) {
                tEBundle.setInt("default_retransmit_time", quicParams.LJFF());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIILLIIL()))) {
                tEBundle.setInt("fix_stream_fin_and_rst", quicParams.LJIILLIIL());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJIJL()))) {
                tEBundle.setInt("send_buffer_size", quicParams.LJJIJL());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJIJ()))) {
                tEBundle.setInt("recv_buffer_size", quicParams.LJJIJ());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIILL()))) {
                tEBundle.setInt("fix_packet_writer", quicParams.LJIILL());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIIZILJ()))) {
                tEBundle.setInt("ignore_socket_write_error", quicParams.LJIIZILJ());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LIZLLL()))) {
                tEBundle.setInt("bw_window_size", quicParams.LIZLLL());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJIJIIJIL()))) {
                tEBundle.setInt("rtt_window_size", quicParams.LIZLLL());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJIFFI()))) {
                tEBundle.setInt("probe_bw_random_cycle_length", quicParams.LJJIFFI());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJII()))) {
                tEBundle.setInt("probe_rtt_gain", quicParams.LJJII());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIJJ()))) {
                tEBundle.setInt("init_quic_type", quicParams.LJIJJ());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIIIZ()))) {
                tEBundle.setInt("enable_ip_switch_opt", quicParams.LJIIIZ());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJI()))) {
                tEBundle.setInt("disable_ipv6", quicParams.LJI());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJIJIIJI()))) {
                tEBundle.setInt("retry_count", quicParams.LJJIJIIJI());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIILIIL()))) {
                tEBundle.setInt("enable_bbrinfo_report", quicParams.LJIILIIL());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIILJJIL()))) {
                tEBundle.setInt("enable_bbr_optimize", quicParams.LJIILJJIL());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJI()))) {
                tEBundle.setInt("open_timeout", quicParams.LJJI());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJIJIL()))) {
                tEBundle.setInt("read_write_timeout", quicParams.LJJIJIL());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJIIJJI()))) {
                tEBundle.setInt("enable_optimize_memory_copy", quicParams.LJIIJJI());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJIJLIJ()))) {
                tEBundle.setInt("use_quic_time_v2", quicParams.LJJIJLIJ());
            }
            if (NumberInit.isDefined(Integer.valueOf(quicParams.LJJ()))) {
                tEBundle.setInt("lsquic_open_block", quicParams.LJJ());
            }
            JSONObject jSONObjectLJJIIZ = quicParams.LJJIIZ();
            if (jSONObjectLJJIIZ != null) {
                tEBundle.setString("quic_engine_param", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIIZ));
            }
            JSONObject jSONObjectLJJIIJZLJL = quicParams.LJJIIJZLJL();
            if (jSONObjectLJJIIJZLJL != null) {
                tEBundle.setString("quic_config_json", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJJIIJZLJL));
            }
            this.mTransportOpt.setBundle("quic_params", tEBundle);
            tEBundle.release();
        }
    }

    private void updateRtmpCacheCfg(int i) {
        int i2;
        C0OYQ rtmpCacheCfgParams = this.mLiveStreamBuilder.getRtmpCacheCfgParams();
        C0OYT rtmpBwEstCfgParams = this.mLiveStreamBuilder.getRtmpBwEstCfgParams();
        C0OYW rtmpLWReconnectCfgParams = this.mLiveStreamBuilder.getRtmpLWReconnectCfgParams();
        TEBundle tEBundle = new TEBundle();
        TEBundle tEBundle2 = new TEBundle();
        TEBundle tEBundle3 = new TEBundle();
        LiveStreamLogService liveStreamLogService = this.mStreamLogService;
        tEBundle.setInt("real_video_fps", this.mLiveStreamBuilder.getVideoFps());
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJJII()))) {
            tEBundle.setInt("min_video_fps", rtmpCacheCfgParams.LJJII());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJJI()))) {
            tEBundle.setInt("max_video_fps", rtmpCacheCfgParams.LJJI());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJJII())) || NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJJI()))) {
            tEBundle.setInt("init_video_fps", i);
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJJ()))) {
            tEBundle.setInt("max_interleave_delta", rtmpCacheCfgParams.LJJ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIIL()))) {
            tEBundle.setInt("drop_video_frame_threshold_I", rtmpCacheCfgParams.LJIIL());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIILIIL()))) {
            tEBundle.setInt("drop_video_frame_threshold_P", rtmpCacheCfgParams.LJIILIIL());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIIJJI()))) {
            tEBundle.setInt("drop_video_frame_threshold_B", rtmpCacheCfgParams.LJIIJJI());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LIZIZ()))) {
            tEBundle.setInt("audio_send_stall_threshold", rtmpCacheCfgParams.LIZIZ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJJIJIL()))) {
            tEBundle.setInt("video_send_stall_threshold", rtmpCacheCfgParams.LJJIJIL());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIJJLI()))) {
            tEBundle.setInt("log_interval_ms", rtmpCacheCfgParams.LJIJJLI());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LIZ()))) {
            tEBundle.setInt("android_net_info_opt", rtmpCacheCfgParams.LIZ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIIZILJ()))) {
            int iLJIIZILJ = rtmpCacheCfgParams.LJIIZILJ();
            this.mEanbleReportStallLog = iLJIIZILJ;
            tEBundle.setInt("enable_report_stall_log", iLJIIZILJ);
            if (liveStreamLogService != null && (i2 = this.mEanbleReportStallLog) > 0) {
                liveStreamLogService.setReportStallLog(i2);
            }
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJJIJIIJIL()))) {
            tEBundle.setInt("use_pkt_inTime", rtmpCacheCfgParams.LJJIJIIJIL());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIJI()))) {
            tEBundle.setInt("enable_report_net_info", rtmpCacheCfgParams.LJIJI());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIILL()))) {
            tEBundle.setInt("enable_refactor_report_net_info", rtmpCacheCfgParams.LJIILL());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIILJJIL()))) {
            tEBundle.setInt("enable_fps_adjust", rtmpCacheCfgParams.LJIILJJIL());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJJIII()))) {
            tEBundle.setInt("open_timeout", rtmpCacheCfgParams.LJJIII());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJJIJ()))) {
            tEBundle.setInt("read_write_timeout", rtmpCacheCfgParams.LJJIJ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJJIIZ()))) {
            tEBundle.setInt("rtmp_time_rotation", rtmpCacheCfgParams.LJJIIZ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIJ()))) {
            tEBundle.setInt("enable_rtmp_stopPoll", rtmpCacheCfgParams.LJIJ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIILLIIL()))) {
            tEBundle.setInt("enable_report_bw_time", rtmpCacheCfgParams.LJIILLIIL());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJ()))) {
            tEBundle.setInt("bw_time_report_threshold", rtmpCacheCfgParams.LJ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LIZLLL()))) {
            tEBundle.setInt("bw_time_report_keep_win", rtmpCacheCfgParams.LIZLLL());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJII()))) {
            tEBundle.setInt("disable_dns_parse_with_ip", rtmpCacheCfgParams.LJII());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJI()))) {
            tEBundle.setInt("chunk_send_opt", rtmpCacheCfgParams.LJI());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJJIIZI()))) {
            tEBundle.setInt("rtmps_noblock_io", rtmpCacheCfgParams.LJJIIZI());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIIIIZZ()))) {
            tEBundle.setInt("disable_drop_frame", rtmpCacheCfgParams.LJIIIIZZ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJFF()))) {
            tEBundle.setInt("change_drop_frame_order", rtmpCacheCfgParams.LJFF());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LIZJ()))) {
            tEBundle.setInt("bw_keep_win_for_fps", rtmpCacheCfgParams.LIZJ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJJIJIIJI()))) {
            tEBundle.setInt("set_fps_opt", rtmpCacheCfgParams.LJJIJIIJI());
        }
        if (NumberInit.isDefined(Double.valueOf(rtmpCacheCfgParams.LJIL()))) {
            tEBundle.setDouble("max_fps_factor", rtmpCacheCfgParams.LJIL());
        }
        if (NumberInit.isDefined(Double.valueOf(rtmpCacheCfgParams.LJJIFFI()))) {
            tEBundle.setDouble("min_fps_factor", rtmpCacheCfgParams.LJJIFFI());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIIIZ()))) {
            tEBundle.setInt("dns_timeout", rtmpCacheCfgParams.LJIIIZ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpCacheCfgParams.LJIJJ()))) {
            tEBundle.setInt("getaddrinfo_opt", rtmpCacheCfgParams.LJIJJ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpBwEstCfgParams.LJI()))) {
            tEBundle2.setInt("bw_go_down_window_size", rtmpBwEstCfgParams.LJI());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpBwEstCfgParams.LJIIJ()))) {
            tEBundle2.setInt("bw_go_up_window_size", rtmpBwEstCfgParams.LJIIJ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpBwEstCfgParams.LJIIIIZZ()))) {
            tEBundle2.setInt("bw_go_up_packet_thresh", rtmpBwEstCfgParams.LJIIIIZZ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpBwEstCfgParams.LJFF()))) {
            tEBundle2.setInt("bw_go_down_score", rtmpBwEstCfgParams.LJFF());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpBwEstCfgParams.LIZ()))) {
            tEBundle2.setInt("bitrate_adjust_interval", rtmpBwEstCfgParams.LIZ());
        }
        if (NumberInit.isDefined(Double.valueOf(rtmpBwEstCfgParams.LJ()))) {
            tEBundle2.setDouble("bw_go_down_ratio", rtmpBwEstCfgParams.LJ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpBwEstCfgParams.LJIIL()))) {
            tEBundle2.setInt("bw_long_period_opt", rtmpBwEstCfgParams.LJIIL());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpBwEstCfgParams.LJIILIIL()))) {
            tEBundle2.setInt("bw_long_period_queue_size", rtmpBwEstCfgParams.LJIILIIL());
        }
        if (NumberInit.isDefined(Double.valueOf(rtmpBwEstCfgParams.LJIILJJIL()))) {
            tEBundle2.setDouble("bw_long_period_score", rtmpBwEstCfgParams.LJIILJJIL());
        }
        if (NumberInit.isDefined(Double.valueOf(rtmpBwEstCfgParams.LJIIJJI()))) {
            tEBundle2.setDouble("bw_long_period_alpha", rtmpBwEstCfgParams.LJIIJJI());
        }
        if (NumberInit.isDefined(Double.valueOf(rtmpBwEstCfgParams.LJIIIZ()))) {
            tEBundle2.setDouble("bw_go_up_ratio", rtmpBwEstCfgParams.LJIIIZ());
        }
        if (NumberInit.isDefined(Double.valueOf(rtmpBwEstCfgParams.LIZJ()))) {
            tEBundle2.setDouble("bw_drop_frame_ratio", rtmpBwEstCfgParams.LIZJ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpBwEstCfgParams.LJII()))) {
            tEBundle2.setInt("bw_go_up_bw_thresh", rtmpBwEstCfgParams.LJII());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpBwEstCfgParams.LIZLLL()))) {
            tEBundle2.setInt("bw_go_down_bw_thresh", rtmpBwEstCfgParams.LIZLLL());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpBwEstCfgParams.LJIILL()))) {
            tEBundle2.setInt("bw_start_up_opt", rtmpBwEstCfgParams.LJIILL());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpBwEstCfgParams.LIZIZ()))) {
            tEBundle2.setInt("bw_adjust_step_opt", rtmpBwEstCfgParams.LIZIZ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpLWReconnectCfgParams.LIZJ()))) {
            tEBundle3.setInt("lw_reconnect_drop_frame_thresh", rtmpLWReconnectCfgParams.LIZJ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpLWReconnectCfgParams.LIZLLL()))) {
            tEBundle3.setInt("lw_reconnect_enable_drop_frame", rtmpLWReconnectCfgParams.LIZLLL());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpLWReconnectCfgParams.LJFF()))) {
            tEBundle3.setInt("lw_reconnect_open_timeout", rtmpLWReconnectCfgParams.LJFF());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpLWReconnectCfgParams.LJ()))) {
            tEBundle3.setInt("lw_reconnect_enable_request_Iframe", rtmpLWReconnectCfgParams.LJ());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpLWReconnectCfgParams.LJI()))) {
            tEBundle3.setInt("lw_reconnect_request_Iframe_thresh", rtmpLWReconnectCfgParams.LJI());
        }
        if (NumberInit.isDefined(Integer.valueOf(rtmpLWReconnectCfgParams.LIZIZ()))) {
            tEBundle3.setInt("lw_reconnect_close_abr_drop_frame", rtmpLWReconnectCfgParams.LIZIZ());
        }
        tEBundle3.setInt("enable_lw_reconnect", rtmpLWReconnectCfgParams.LIZ() ? 1 : 0);
        tEBundle.setBundle("lw_reconnect_cfg", tEBundle3);
        tEBundle.setBundle("bw_est_cfg", tEBundle2);
        this.mTransportOpt.setBundle("rtmp_cache_cfg", tEBundle);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void catchVideo(Bundle bundle, ILiveStream.CatchVideoCallback catchVideoCallback) {
        catchMediaData(bundle, catchVideoCallback);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$null$10(int i, String str) {
        reportLiveCoreInfo(35, i, str);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void adaptedVideoResolution(int i, int i2) {
        adaptedVideoResolution(i, i2, 0);
    }

    private int getRcResultMetaVideoFps(int i, int i2) {
        if (i != 0) {
            return 15;
        }
        return Math.min(this.mThroughputVideoFps, this.mRcTargetMinFps);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initBmfVideoFilters$13(final JSONObject jSONObject, long j) {
        this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OYl
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$null$12(jSONObject);
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableMirror(final boolean z, final boolean z2) {
        final Throwable th = new Throwable();
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.28
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Object objValueOf;
                boolean z3;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Call enableMirror(");
                sb.append(z);
                sb.append(", ");
                sb.append(z2);
                sb.append("), last mirror status: ");
                C625770OZo c625770OZo = LiveStream.this.mVideoCapturer;
                if (c625770OZo != null) {
                    if (z2) {
                        z3 = c625770OZo.C;
                    } else {
                        z3 = c625770OZo.D;
                    }
                    objValueOf = Boolean.valueOf(z3);
                } else {
                    objValueOf = "null";
                }
                sb.append(objValueOf);
                sb.append(". ");
                AVLog.logKibana(4, "LiveStream", StringBuilderCache.release(sb), th);
                final C625770OZo c625770OZo2 = LiveStream.this.mVideoCapturer;
                if (c625770OZo2 != null) {
                    final boolean z4 = z;
                    final boolean z5 = z2;
                    c625770OZo2.i.post(new Runnable() { // from class: X.0OZD
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (z5) {
                                c625770OZo2.C = z4;
                            } else {
                                c625770OZo2.D = z4;
                            }
                            c625770OZo2.LJIIJJI();
                        }
                    });
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void registerAudioRecordingCallback(Executor executor, AudioManager.AudioRecordingCallback audioRecordingCallback) {
        AudioCapturer audioCapturer = this.mAudioCapture;
        if (audioCapturer != null && (audioCapturer instanceof C626160OaR)) {
            audioCapturer.registerAudioRecordingCallback(executor, audioRecordingCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void registerScreenAudioPlayBack(AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver, int i) {
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null) {
            c625770OZo.i.post(new C0OZB(c625770OZo, iAudioRecordThreadObserver, i));
        }
    }

    public MediaTrack createTrack(MediaSource mediaSource, String str) {
        MediaEngineFactory mediaEngineFactory = this.mMediaEngineFactory;
        if (mediaEngineFactory != null && mediaSource != null) {
            if (mediaSource instanceof VideoSource) {
                return mediaEngineFactory.createVideoTrack((VideoSource) mediaSource, str);
            }
            if (mediaSource instanceof AudioSource) {
                return mediaEngineFactory.createAudioTrack((AudioSource) mediaSource, str);
            }
            return null;
        }
        return null;
    }

    public boolean isExists(int[] iArr, int i) {
        if (iArr != null && iArr.length != 0) {
            for (int i2 : iArr) {
                if (i2 == i) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.ss.avframework.capture.audio.AudioCapturer.AudioCaptureObserver
    public void onAudioCaptureError(final int i, final Exception exc) {
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.39
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAudioCaptureError: code ");
                    sb.append(i);
                    sb.append(", message ");
                    sb.append(exc.toString());
                    AVLog.ioe("LiveStream", StringBuilderCache.release(sb));
                    LiveStream.this.mStatus.set(8);
                    LiveStream.this.reportLiveCoreError(3, i, exc);
                }
            });
        }
    }

    @Override // X.InterfaceC625910Oa2
    public void onVideoCaptureError(final int i, final Exception exc) {
        if (this.mStatus.get() != 7) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.32
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onVideoCaptureError: code ");
                    sb.append(i);
                    sb.append(", message ");
                    sb.append(exc.toString());
                    AVLog.ioe("LiveStream", StringBuilderCache.release(sb));
                    LiveStreamBuilder liveStreamBuilder = LiveStream.this.mLiveStreamBuilder;
                    int i2 = i;
                    if (i2 != -401 && i2 != -405) {
                        if (liveStreamBuilder != null) {
                        }
                        LiveStream.this.reportLiveCoreError(2, i, exc);
                    }
                    if (liveStreamBuilder.isEnableRetryOnceOpenCamera()) {
                        LiveStream liveStream = LiveStream.this;
                        if (!liveStream.mCameraReceivedErrrCode) {
                            liveStream.mCameraReceivedErrrCode = true;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("retrying start camera with code: ");
                            sb2.append(i);
                            AVLog.logKibana(6, "LiveStream", StringBuilderCache.release(sb2), exc);
                            LiveStream.this.reportLiveCoreInfo(44, i, -1);
                            LiveStream.this.mVideoCapturer.stop();
                            LiveStream liveStream2 = LiveStream.this;
                            liveStream2.mVideoCapturer.start(liveStream2.mLiveStreamBuilder.getVideoCaptureWidth(), LiveStream.this.mLiveStreamBuilder.getVideoCaptureHeight(), LiveStream.this.mLiveStreamBuilder.getVideoCaptureFps());
                            return;
                        }
                    }
                    if (liveStreamBuilder.getEnableScreenCaptureRetry()) {
                        LiveStream liveStream3 = LiveStream.this;
                        C625770OZo c625770OZo = liveStream3.mVideoCapturer;
                        int i3 = liveStream3.mStatus.get();
                        LiveStream.this.mStatus.set(8);
                        if (c625770OZo != null) {
                            if (LiveStream.this.isExists(Constants.VIDEO_CAPTURE_ERROR_ALLOW_RETRY, i) && c625770OZo.f == 3) {
                                LiveStream.this.mStatus.set(i3);
                            }
                        } else if (LiveStream.this.isExists(Constants.VIDEO_CAPTURE_ERROR_ALLOW_RETRY, i) && liveStreamBuilder.getVideoCaptureDevice() == 3) {
                            LiveStream.this.mStatus.set(i3);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("onVideoCaptureError: code ");
                        sb3.append(i);
                        sb3.append(" mStatus:");
                        sb3.append(LiveStream.this.mStatus.get());
                        AVLog.logKibana(6, "LiveStream", StringBuilderCache.release(sb3), exc);
                    }
                    LiveStream.this.reportLiveCoreError(2, i, exc);
                }
            });
        }
    }

    private void catchAudioInternal(Bundle bundle, ILiveStream.CatchMediaDataCallback catchMediaDataCallback) {
        AudioCapturer audioCapturer = this.mAudioCapture;
        if (audioCapturer != null && audioCapturer.status() == 1) {
            if (this.mAudioDeviceModule != null && this.mWorkThreadHandler != null) {
                AudioCatcher.CatchAudio(this.mAudioDeviceModule, this.mWorkThreadHandler, bundle, catchMediaDataCallback);
                return;
            } else {
                if (catchMediaDataCallback == null) {
                    return;
                }
                catchMediaDataCallback.onError(-202, "AudioDeviceModule is not ready.");
                return;
            }
        }
        if (catchMediaDataCallback == null) {
            return;
        }
        catchMediaDataCallback.onError(-202, "Maybe AudioCapture not started.");
    }

    private void checkIfChangeSource(String str, Object obj) {
        String str2;
        String str3 = "null";
        if (obj == null) {
            obj = "null";
        }
        if ("source".equals(str) && (str2 = this.mLastSourceSeiValue) != null && !str2.equals(obj)) {
            if (obj instanceof String) {
                str3 = (String) obj;
            }
            this.mLastSourceSeiValue = str3;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sei source change. value:");
            sb.append(this.mLastSourceSeiValue);
            AVLog.logKibana(4, "LiveStream", StringBuilderCache.release(sb), null);
        }
    }

    private boolean codecAvailable(String str, boolean z) {
        for (String str2 : this.mAvailableVideoEncoders) {
            if (z == str2.contains("video_enable_accelera=true")) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("video_type=");
                sb.append(str);
                if (str2.contains(StringBuilderCache.release(sb))) {
                    return true;
                }
            }
        }
        return false;
    }

    private void disableAudioEncoder(String str, boolean z) {
        if (this.mAvailableAudioEncoders != null) {
            int i = 0;
            while (true) {
                String[] strArr = this.mAvailableAudioEncoders;
                if (i < strArr.length) {
                    String str2 = strArr[i];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("audio_type=");
                    sb.append(str);
                    if (str2.contains(StringBuilderCache.release(sb)) && z == this.mAvailableAudioEncoders[i].contains("audio_enable_accelera=true")) {
                        this.mAvailableAudioEncoders[i] = "";
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    private void disableVideoEncoder(String str, boolean z) {
        if (this.mAvailableVideoEncoders != null) {
            int i = 0;
            while (true) {
                String[] strArr = this.mAvailableVideoEncoders;
                if (i < strArr.length) {
                    String str2 = strArr[i];
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("video_type=");
                    sb.append(str);
                    if (str2.contains(StringBuilderCache.release(sb)) && z == this.mAvailableVideoEncoders[i].contains("video_enable_accelera=true")) {
                        this.mAvailableVideoEncoders[i] = "";
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    private void uploadVideoEncoderChangeLog(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("key", "Change videoEncoder");
            jSONObject.put("lastEncoder", str);
            jSONObject.put("newEncoder", str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "upvienc2chal", "java/lang/Exception", ProfileManager.VERSION);
        }
        AVLog.logKibana(4, "Change videoEncoder", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void catchMediaData(Bundle bundle, ILiveStream.CatchMediaDataCallback catchMediaDataCallback) {
        int i;
        if (bundle != null) {
            i = bundle.getInt("mode", -1);
            if (i >= 0) {
                if (i == 10) {
                    catchAudioInternal(bundle, catchMediaDataCallback);
                    return;
                } else {
                    catchVideoInternal(bundle, catchMediaDataCallback);
                    return;
                }
            }
        } else {
            i = -2;
        }
        if (catchMediaDataCallback != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("param error: mode ");
            sb.append(i);
            sb.append(", param ");
            sb.append(bundle);
            catchMediaDataCallback.onError(-1, StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x001e, code lost:
    
        if (r3 != false) goto L10;
     */
    @Override // com.ss.avframework.livestreamv2.ILiveStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void enableMixer(boolean r3, boolean r4) {
        /*
            r2 = this;
            if (r3 != 0) goto Le
            boolean r0 = r2.mIsRadioMode
            if (r0 == 0) goto Le
            java.lang.String r1 = "LiveStream"
            java.lang.String r0 = "Can not set VideoMixerMode In BlackFrameMode,Set it to false."
            com.ss.avframework.utils.AVLog.iow(r1, r0)
            r4 = 0
        Le:
            com.ss.avframework.engine.MediaEncodeStream r0 = r2.mMediaEncodeStream
            if (r0 == 0) goto L1e
            if (r3 == 0) goto L21
            com.ss.avframework.mixer.AudioMixer r0 = r0.getAudioMixer()
            r0.setEnable(r4)
        L1b:
            r2.mAudioMixer = r4
            return
        L1e:
            if (r3 == 0) goto L28
            goto L1b
        L21:
            com.ss.avframework.mixer.VideoMixer r0 = r0.getVideoMixer()
            r0.setEnable(r4)
        L28:
            r2.mVideoMixer = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.LiveStream.enableMixer(boolean, boolean):void");
    }

    private void catchVideoInternal(Bundle bundle, ILiveStream.CatchMediaDataCallback catchMediaDataCallback) {
        IFilterManager iFilterManager;
        int i;
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null && c625770OZo.n == 1) {
            if (this.mMediaEngineFactory != null && (iFilterManager = this.mFilterManager) != null && (iFilterManager instanceof FilterManager)) {
                int[] iArr = new int[2];
                if (getAdaptedVideoResolution(iArr) && (i = iArr[0]) > 0 && iArr[1] > 0) {
                    bundle.putInt("width", i);
                    bundle.putInt("height", iArr[1]);
                    bundle.putInt("fps", this.mLiveStreamBuilder.getVideoFps());
                    ((FilterManager) this.mFilterManager).catchVideo(this.mMediaEngineFactory, bundle, catchMediaDataCallback);
                    return;
                }
                if (catchMediaDataCallback != null) {
                    catchMediaDataCallback.onError(-2, "getAdaptedVideoResolution fail.");
                    return;
                }
                return;
            }
            if (catchMediaDataCallback == null) {
                return;
            }
            catchMediaDataCallback.onError(-2, "FilterManager is not ready.");
            return;
        }
        if (catchMediaDataCallback == null) {
            return;
        }
        catchMediaDataCallback.onError(-2, "Maybe VideoCapture not started.");
    }

    private boolean checkAudioCaptureCert(int i, boolean z) {
        PrivacyCertManager.CertUnit certUnitPopCert;
        if ((i != 1 && i != 2 && i != 5) || (certUnitPopCert = PrivacyCertManager.getInstance().popCert(1)) == null) {
            return true;
        }
        try {
            certUnitPopCert.check();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "chaucapcer", "java/lang/Exception", ProfileManager.VERSION);
            AVLog.logToIODevice(6, "LiveStream", O.C("Method \"", certUnitPopCert.methodName, "\" check audio cert failed."), e);
            if (z) {
                this.mStatus.set(8);
                reportLiveCoreError(3, 1128616533, e);
                return false;
            }
            return false;
        }
    }

    private boolean compareIpList(List<String> list, List<String> list2) {
        if (this.mPreparedIpList == null) {
            this.mPreparedIpList = new HashMap<>();
        } else if (list.size() >= 1 && list2 != null) {
            if (this.mNodeIndex < list2.size() && list2.size() == list.size()) {
                for (int i = 0; i < list2.size(); i++) {
                    if (list2.get(i).equals(list.get(i))) {
                    }
                }
                return false;
            }
        } else {
            return false;
        }
        return true;
    }

    private String makeSureGetDiffIpWhenUpdateIPList(String str, String str2) {
        if (this.mLiveStreamBuilder != null && TextUtils.equals(str2, this.mLastTryConnectIP)) {
            AVLog.iow("LiveStream", "makeSureGetDiffIpWhenUpdateIPList find same ip case.");
            int i = this.mNodeIndex;
            this.mNodeIndex = i + 1;
            String differentIpFromIpList = getDifferentIpFromIpList(this.mPreparedIpList.get(str));
            if (TextUtils.isEmpty(differentIpFromIpList)) {
                this.mNodeIndex = i;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fetch new ip list but get same ip. list:");
                sb.append(this.mPreparedIpList.get(str));
                sb.append(", mRequestID:");
                sb.append(this.mRequestId);
                AVLog.iow("LiveStream", StringBuilderCache.release(sb));
            } else {
                JSONObject jSONObject = this.mEvaluatorSymbolMap;
                if (jSONObject != null && jSONObject.has(differentIpFromIpList)) {
                    this.mEvaluatorSymbol = this.mEvaluatorSymbolMap.optString(differentIpFromIpList);
                }
                return differentIpFromIpList;
            }
        }
        return str2;
    }

    public static String replaceUriHostToIP(String str, String str2) {
        try {
            int iTellIpVersion = tellIpVersion(str2);
            if (iTellIpVersion == 6) {
                str2 = O.C("[", str2, "]");
            } else if (iTellIpVersion != 4) {
                return null;
            }
            String host = new URI(str).getHost();
            if (host == null) {
                return null;
            }
            return str.replace(host, host.replaceAll(host, str2));
        } catch (URISyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "repurihostip", "java/net/URISyntaxException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.liv5", "repurihostip", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    private String updateIpInfo(String str, JSONObject jSONObject) {
        String strOptString;
        if (jSONObject.has("Ip")) {
            strOptString = jSONObject.optString("Ip");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get ip from strategy sdk, ip: ");
            sb.append(strOptString);
            AVLog.ioi("LiveStream", StringBuilderCache.release(sb));
        } else {
            strOptString = "";
        }
        if (jSONObject.has("RequestId")) {
            this.mRequestId = jSONObject.optString("RequestId");
        }
        if (jSONObject.has("EvaluatorSymbol")) {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("EvaluatorSymbol");
            this.mEvaluatorSymbolMap = jSONObjectOptJSONObject;
            if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.has(strOptString)) {
                this.mEvaluatorSymbol = this.mEvaluatorSymbolMap.optString(strOptString);
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("get backup ip: ");
        sb2.append(strOptString);
        sb2.append(" ipList:");
        sb2.append(this.mPreparedIpList.get(str));
        sb2.append(" NodeIndex:");
        sb2.append(this.mNodeIndex);
        AVLog.logKibana(5, "LiveStream", StringBuilderCache.release(sb2), null);
        return strOptString;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void catchMediaData(Bundle bundle, ILiveStream.CatchPicCallback catchPicCallback) {
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null && c625770OZo.n == 1) {
            if (this.mFilterManager instanceof FilterManager) {
                bundle.putInt("width", this.mLiveStreamBuilder.getVideoWidth());
                bundle.putInt("height", this.mLiveStreamBuilder.getVideoHeight());
                ((FilterManager) this.mFilterManager).catchPic(bundle, catchPicCallback);
                return;
            } else {
                if (catchPicCallback == null) {
                    return;
                }
                catchPicCallback.onError(-2, "FilterManager is not ready.");
                return;
            }
        }
        if (catchPicCallback == null) {
            return;
        }
        catchPicCallback.onError(-2, "Maybe VideoCapture not started.");
    }

    public static void dumpJavaThreadStackIfNeed(Thread thread, String str) {
        if (thread != null) {
            String str2 = "{status:" + thread.getState() + ",id:" + thread.getId() + ",name:" + thread.getName() + "}";
            String str3 = str + ".ANR";
            AVLog.iow(str3, str2);
            AVLog.w(str3, str2);
            StringBuffer stringBuffer = new StringBuffer();
            try {
                for (StackTraceElement stackTraceElement : thread.getStackTrace()) {
                    stringBuffer.append(stackTraceElement.getFileName());
                    stringBuffer.append(stackTraceElement.getMethodName());
                    stringBuffer.append("\n");
                    String str4 = "    at " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + "(" + stackTraceElement.getFileName() + " :" + stackTraceElement.getLineNumber() + ")\n";
                    AVLog.iow(str3, str4);
                    AVLog.w(str3, str4);
                }
                AVLog.logKibana(6, "ANR@" + str, stringBuffer.toString(), null);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.liv5", "dumjathsta4ifnee", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private void updateCaptureVideoResolution(final int i, final int i2) {
        TEFrameSizei adaptedFrameSize;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Encode Params changed(updateCaptureVideoResolution): Change to:(");
        sb.append(i);
        sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i2);
        sb.append(")");
        AVLog.iod("LiveStream", StringBuilderCache.release(sb));
        final C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null && c625770OZo.a) {
            if (i != c625770OZo.j || i2 != c625770OZo.k) {
                VideoCapturer videoCapturer = c625770OZo.w;
                if ((videoCapturer instanceof CameraVideoCapturer) && (adaptedFrameSize = ((CameraVideoCapturer) videoCapturer).getAdaptedFrameSize(i, i2)) != null && c625770OZo.j == adaptedFrameSize.a && c625770OZo.k == adaptedFrameSize.b) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("no need to updateCaptureVideoResolution: ");
                    sb2.append(i);
                    sb2.append("x");
                    sb2.append(i2);
                    AVLog.logKibana(5, "LiveStreamVideoCapture", StringBuilderCache.release(sb2), null);
                    return;
                }
                c625770OZo.j = i;
                c625770OZo.k = i2;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("updateCaptureVideoResolution: ");
                sb3.append(i);
                sb3.append("x");
                sb3.append(i2);
                AVLog.logKibana(5, "LiveStreamVideoCapture", StringBuilderCache.release(sb3), null);
                c625770OZo.i.post(new Runnable() { // from class: X.0OZC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C625770OZo c625770OZo2 = c625770OZo;
                        if (!c625770OZo2.b) {
                            VideoCapturer videoCapturer2 = c625770OZo2.w;
                            if (videoCapturer2 instanceof CameraVideoCapturer) {
                                ((CameraVideoCapturer) videoCapturer2).updateCaptureResolution(i, i2);
                                return;
                            }
                            return;
                        }
                        c625770OZo2.LJFF(c625770OZo2.E, true);
                    }
                });
            }
        }
    }

    private void updateIPListIfNeeded(String str, String str2) throws JSONException {
        boolean z;
        JSONArray jSONArrayOptJSONArray;
        NetworkUtils networkUtils = this.mNetworkUtils;
        if (networkUtils != null && networkUtils.isNetworkStatusChanged()) {
            z = true;
        } else {
            z = false;
        }
        List<String> list = null;
        if (z) {
            LiveStrategyManager.inst().executeCommand(1, 57, 0, null);
            NetworkUtils networkUtils2 = this.mNetworkUtils;
            if (networkUtils2 != null) {
                networkUtils2.resetNetworkStatus();
            }
        }
        JSONObject ipInfoFromStrategy = getIpInfoFromStrategy(str2);
        HashMap<String, List<String>> map = this.mPreparedIpList;
        if (map != null) {
            list = map.get(str);
        }
        ArrayList arrayList = new ArrayList();
        if (ipInfoFromStrategy.has("RemoteResult") && (jSONArrayOptJSONArray = ipInfoFromStrategy.optJSONArray("RemoteResult")) != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
        }
        boolean zCompareIpList = compareIpList(arrayList, list);
        if (zCompareIpList) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("livestream_opt_ip_list ip list have been update. because ip list is not allequal. old:");
            sb.append(list);
            sb.append(", new:");
            sb.append(arrayList);
            AVLog.ioi("LiveStream", StringBuilderCache.release(sb));
            this.mNodeIndex = 0;
            String strUpdateIpInfo = updateIpInfo(str, ipInfoFromStrategy);
            if (arrayList.size() == 0 && !TextUtils.isEmpty(strUpdateIpInfo)) {
                arrayList.add(strUpdateIpInfo);
                AVLog.ioi("LiveStream", "livestream_opt_ip_list newIpList.size() < 0 why?");
            }
            if (arrayList.size() > 0) {
                this.mPreparedIpList.put(str, arrayList);
            }
        }
        uploadUpdateIpListMessage("updateIPListIfNeeded", zCompareIpList, z, list, arrayList);
    }

    /* renamed from: adaptVideoFpsForEncode, reason: merged with bridge method [inline-methods] */
    public void lambda$adaptVideoFpsForEncode$6(final int i, final String str) {
        VideoTrack videoTrack;
        if (this.mWorkThreadHandler == null) {
            return;
        }
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mWorkThreadHandler.getLooper())) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OYy
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$adaptVideoFpsForEncode$6(i, str);
                }
            });
            return;
        }
        if (this.mRcFpsEntrance <= 0 || str == null || str.equals("rate-control")) {
            this.mBpsFpsUpdater.calculateFpsForEncode(i, str);
        } else {
            this.mBpsFpsUpdater.calculateFpsForEncode(i, str);
        }
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null && (videoTrack = this.mVideoTrack) != null && mediaEncodeStream.containTrack(videoTrack)) {
            TEBundle tEBundle = new TEBundle();
            TEBundle tEBundle2 = new TEBundle();
            int fpsForEncode = this.mBpsFpsUpdater.getFpsForEncode();
            LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
            if (liveStreamBuilder != null) {
                liveStreamBuilder.setVideoFpsForEncode(fpsForEncode);
                boolean z = this.mLiveStreamBuilder.getPushBase().videoAdapterEnableSmooth;
                tEBundle2.setString("trackId", this.mVideoTrack.id());
                tEBundle2.setInt("video_fps", fpsForEncode);
                tEBundle2.setBool("video_adapter_enable_smooth", z);
                tEBundle.setBundle("video_fps_param_for_encode", tEBundle2);
                if (str != null && !TextUtils.isEmpty(str) && "strategy".equals(str)) {
                    tEBundle.setInt("frame_rate_mode", this.mLiveStreamBuilder.getFrameRateMode());
                    tEBundle.setDouble("vfr_supported_ratio", this.mLiveStreamBuilder.getVfrSupportedRatio());
                }
            }
            this.mMediaEncodeStream.setParameter(tEBundle);
            tEBundle.release();
            tEBundle2.release();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.avframework.livestreamv2.LiveStream$1] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    private String getNodeOptResultFromStrategySDK(String str, String str2) throws JSONException, InterruptedException {
        boolean zLIZ;
        JSONArray jSONArrayOptJSONArray;
        int iLJI;
        String str3 = 0;
        String strOptString = null;
        this.mStrategynodeOptimizerInfos = null;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("host", str);
            jSONObject.put("stream_session_vv_id", getLiveStreamUrl());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "gnodoptresfstr3sdk", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        C0OYZ nodeOptParams = this.mLiveStreamBuilder.getNodeOptParams();
        if (nodeOptParams != null) {
            zLIZ = nodeOptParams.LIZ();
        } else {
            zLIZ = false;
        }
        if (zLIZ) {
            if (nodeOptParams != null) {
                iLJI = nodeOptParams.LJI();
            } else {
                iLJI = 1000;
            }
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(iLJI);
                sb.append("");
                jSONObject.put("timeout", StringBuilderCache.release(sb));
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.av.liv2.liv5", "gnodoptresfstr3sdk", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
            if (this.mNodeListener == null) {
                this.mNodeListener = new NodeListenerImpl();
            }
            this.mNodeListener.beforeNodeOptimize();
            LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(1, 13, this.mNodeListener, jSONObject);
            this.mNodeListener.waitForNodeOptimizeResult(iLJI);
        } else {
            this.mStrategynodeOptimizerInfos = (JSONObject) LiveStrategyManager.inst().getConfigAndStrategyByKeyInt(1, 13, null, jSONObject);
        }
        JSONObject jSONObject2 = this.mStrategynodeOptimizerInfos;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("get strategy node optimizer infos with enableWaitStrategyCallback ");
        sb2.append(zLIZ);
        sb2.append(": ");
        sb2.append(jSONObject2);
        AVLog.ioi("LiveStream", StringBuilderCache.release(sb2));
        if (jSONObject2 != null) {
            if (jSONObject2.has("Ip")) {
                strOptString = jSONObject2.optString("Ip");
            }
            if (jSONObject2.has("RemoteResult") && this.mPreparedIpList != null && (jSONArrayOptJSONArray = jSONObject2.optJSONArray("RemoteResult")) != null) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i));
                }
                this.mPreparedIpList.put(str2, arrayList);
            }
            if (jSONObject2.has("RequestId")) {
                this.mRequestId = jSONObject2.optString("RequestId");
            }
            str3 = strOptString;
            if (jSONObject2.has("EvaluatorSymbol")) {
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject("EvaluatorSymbol");
                this.mEvaluatorSymbolMap = jSONObjectOptJSONObject;
                str3 = strOptString;
                if (jSONObjectOptJSONObject != null) {
                    boolean zHas = jSONObjectOptJSONObject.has(strOptString);
                    str3 = strOptString;
                    if (zHas) {
                        this.mEvaluatorSymbol = this.mEvaluatorSymbolMap.optString(strOptString);
                        str3 = strOptString;
                    }
                }
            }
        }
        return str3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:23:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ void lambda$initSITICalculator$5(int r17, java.lang.String r18) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.LiveStream.lambda$initSITICalculator$5(int, java.lang.String):void");
    }

    private void updateIPListIfNeedForceUpdate(String str, final String str2) {
        long j;
        JSONArray jSONArrayOptJSONArray;
        NetworkUtils networkUtils = this.mNetworkUtils;
        if (networkUtils != null && networkUtils.isNetworkStatusChanged()) {
            if (this.mNodeProbeRequestThread == null) {
                SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread("LSNodeProbeRequestThread");
                this.mNodeProbeRequestThread = safeHandlerThreadLockThread;
                ThreadMethodProxy.start(safeHandlerThreadLockThread);
                this.mNodeProbeRequestHandler = this.mNodeProbeRequestThread.getHandler();
            }
            Handler handler = this.mNodeProbeRequestHandler;
            if (handler != null && this.mNodeProbeRequestThread != null) {
                final boolean[] zArr = {false};
                List<String> list = null;
                final JSONObject[] jSONObjectArr = {null};
                handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("host", str2);
                            jSONObjectArr[0] = LiveStrategyManager.inst().executeCommand(1, 58, 0, jSONObject);
                            zArr[0] = true;
                            synchronized (LiveStream.this.mNodeProbeRequestObject) {
                                LiveStream.this.mNodeProbeRequestObject.notifyAll();
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.av.liv2.LiveStream$6", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                try {
                    synchronized (this.mNodeProbeRequestObject) {
                        Object obj = this.mNodeProbeRequestObject;
                        LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
                        if (liveStreamBuilder != null) {
                            j = liveStreamBuilder.getPushBase().waitNodeOptFetchIpListTime;
                        } else {
                            j = 1000;
                        }
                        obj.wait(j);
                        if (jSONObjectArr[0] != null) {
                            NetworkUtils networkUtils2 = this.mNetworkUtils;
                            if (networkUtils2 != null) {
                                networkUtils2.resetNetworkStatus();
                            }
                            HashMap<String, List<String>> map = this.mPreparedIpList;
                            if (map != null) {
                                list = map.get(str);
                            }
                            ArrayList arrayList = new ArrayList();
                            if (jSONObjectArr[0].has("EvaluatorSymbol")) {
                                JSONObject jSONObjectOptJSONObject = jSONObjectArr[0].optJSONObject("EvaluatorSymbol");
                                if (jSONObjectOptJSONObject.has("http_dns") && (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("http_dns")) != null) {
                                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                        arrayList.add(jSONArrayOptJSONArray.optString(i));
                                    }
                                }
                            }
                            boolean zCompareIpList = compareIpList(arrayList, list);
                            if (zCompareIpList) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("livestream_opt_ip_list ip list have been update. because ip list is not allequal. old:");
                                sb.append(list);
                                sb.append(", new:");
                                sb.append(arrayList);
                                AVLog.ioi("LiveStream", StringBuilderCache.release(sb));
                                this.mNodeIndex = 0;
                                if (jSONObjectArr[0].has("RequestId")) {
                                    this.mRequestId = jSONObjectArr[0].optString("RequestId");
                                }
                                this.mEvaluatorSymbol = "http_dns";
                                if (arrayList.size() > 0) {
                                    this.mPreparedIpList.put(str, arrayList);
                                }
                            }
                            uploadUpdateIpListMessage("updateIPListIfNeedForceUpdate", zCompareIpList, zArr[0], list, arrayList);
                        }
                    }
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "uipliifneefor2u", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            }
        }
    }

    private boolean updateSITIConfig(TEBundle tEBundle, boolean z) {
        boolean z2;
        int i;
        int iLJJI;
        int iLJJII;
        if (z) {
            final TEBundle tEBundle2 = new TEBundle();
            TEBundle tEBundle3 = new TEBundle();
            TEBundle tEBundle4 = new TEBundle();
            if (tEBundle.contains("width") && tEBundle.contains("height")) {
                int i2 = tEBundle.getInt("width");
                int i3 = tEBundle.getInt("height");
                tEBundle3.setInt("resize_width", i2);
                tEBundle3.setInt("resize_height", i3);
                tEBundle3.setInt("publish_width", i2);
                tEBundle3.setInt("publish_height", i3);
                tEBundle4.setInt("publish_width", i2);
                tEBundle4.setInt("publish_height", i3);
            }
            if (tEBundle.contains("defaultBitrate") && tEBundle.contains("minBitrate") && tEBundle.contains("maxBitrate")) {
                int i4 = tEBundle.getInt("defaultBitrate");
                int i5 = tEBundle.getInt("minBitrate");
                int i6 = tEBundle.getInt("maxBitrate");
                tEBundle4.setInt("publish_def_bitrate", i4);
                tEBundle4.setInt("publish_min_bitrate", i5);
                tEBundle4.setInt("publish_max_bitrate", i6);
            }
            if (tEBundle.contains("fps")) {
                int i7 = tEBundle.getInt("fps");
                C0OYQ c0oyq = this.mLiveStreamBuilder.getSdkSetting().rtmpCacheConfig;
                if (c0oyq != null && this.mLiveStreamBuilder.isNetFpsAdaptiveEnable()) {
                    if (NumberInit.isDefined(Integer.valueOf(c0oyq.LJJII())) && c0oyq.LJJII() < i7) {
                        iLJJII = c0oyq.LJJII();
                    } else {
                        iLJJII = i7;
                    }
                    if (NumberInit.isDefined(Integer.valueOf(c0oyq.LJJI())) && c0oyq.LJJI() > i7) {
                        iLJJI = c0oyq.LJJI();
                    } else {
                        iLJJI = i7;
                    }
                } else {
                    iLJJI = i7;
                    iLJJII = i7;
                }
                tEBundle4.setInt("init_video_fps", i7);
                tEBundle4.setInt("max_video_fps", iLJJI);
                tEBundle4.setInt("min_video_fps", iLJJII);
            }
            tEBundle2.setBundle("siti_config", tEBundle3);
            tEBundle2.setBundle("enc_strategy_config", tEBundle4);
            this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OYk
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$updateSITIConfig$3(tEBundle2);
                }
            });
            cancelSITIBitrateFrameRate();
            z2 = true;
        } else {
            z2 = false;
        }
        try {
            if (tEBundle.contains("enc_strategy_config")) {
                JSONObject jSONObject = new JSONObject(tEBundle.getString("enc_strategy_config"));
                if (!jSONObject.isNull("strategy_adjust_mode") && (i = JSONObjectProtectorUtils.getInt(jSONObject, "strategy_adjust_mode")) >= 0 && i != this.mLiveStreamBuilder.getPushBase().encStrategyConfig.LJII()) {
                    TEBundle tEBundle5 = new TEBundle();
                    TEBundle tEBundle6 = new TEBundle();
                    tEBundle6.setInt("strategy_adjust_mode", i);
                    tEBundle5.setBundle("enc_strategy_config", tEBundle6);
                    this.mSITICalculator.setParameters(tEBundle5);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "usiticon", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (tEBundle.contains("enable_siti")) {
            final boolean bool = tEBundle.getBool("enable_siti");
            SITICalculator sITICalculator = this.mSITICalculator;
            if (sITICalculator != null && sITICalculator.isEnabled() != bool) {
                this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OZ2
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$updateSITIConfig$4(bool);
                    }
                });
                if (!bool) {
                    cancelSITIBitrateFrameRate();
                    return true;
                }
            }
        }
        return z2;
    }

    public void changeResolution(int i, int i2) {
        C627170Oc4 c627170Oc4;
        LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
        if (this.mABRVersion > 0 && isRtmPush() && (c627170Oc4 = this.mBRTable) != null && liveStreamBuilder != null) {
            C0OZG c0ozgLIZ = c627170Oc4.LIZ(i);
            if (c0ozgLIZ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("changeResolution() failed: level ");
                sb.append(i);
                sb.append(" not found in BRTable");
                AVLog.e("LiveStream", StringBuilderCache.release(sb));
                return;
            }
            this.mCurrentResolutionLevel = i;
            this.mSwitchLevelTotalCnt++;
            if (this.mABRLastSwitchTimeMS == -1) {
                this.mABRLastSwitchTimeMS = System.currentTimeMillis();
            } else {
                long jCurrentTimeMillis = System.currentTimeMillis();
                this.mABRSwitchDurationS = ((int) (jCurrentTimeMillis - this.mABRLastSwitchTimeMS)) / 1000;
                this.mABRLastSwitchTimeMS = jCurrentTimeMillis;
            }
            if (i2 == 1) {
                this.mSwitchLevelCntFromNetwork++;
            } else if (i2 == 2) {
                this.mSwitchLevelCntFromExternal++;
            }
            TEBundle tEBundle = new TEBundle();
            tEBundle.setInt("width", c0ozgLIZ.LJIIIZ());
            tEBundle.setInt("height", c0ozgLIZ.LIZLLL());
            tEBundle.setInt("cap_adapted_width", c0ozgLIZ.LJIIIZ());
            tEBundle.setInt("cap_adapted_height", c0ozgLIZ.LIZLLL());
            tEBundle.setInt("videoCaptureWidth", c0ozgLIZ.LJIIIIZZ());
            tEBundle.setInt("videoCaptureHeight", c0ozgLIZ.LJII());
            tEBundle.setInt("defaultBitrate", c0ozgLIZ.LIZIZ());
            tEBundle.setInt("minBitrate", c0ozgLIZ.LJFF());
            tEBundle.setInt("maxBitrate", c0ozgLIZ.LJ());
            tEBundle.setInt("fps", c0ozgLIZ.LIZJ());
            tEBundle.setInt("cap_adapted_quirks", 1);
            updateSdkParams(tEBundle);
            tEBundle.release();
            AVLog.ioi("LiveStream", "changeResolution() updateSdkParams to level" + i);
            ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener = this.mInfoListener;
            if (this.mBwCoordinatorVer > 0 && iLiveStreamInfoListener != null) {
                iLiveStreamInfoListener.onInfo(51, c0ozgLIZ.LJIIIZ(), c0ozgLIZ.LIZLLL());
                iLiveStreamInfoListener.onInfo(52, c0ozgLIZ.LJFF(), c0ozgLIZ.LJ());
                iLiveStreamInfoListener.onInfo(53, liveStreamBuilder.getAudioBitrate(), liveStreamBuilder.getVideoFps());
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onVideoEncodeFpsAdjust(int r10, int r11) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.LiveStream.onVideoEncodeFpsAdjust(int, int):void");
    }

    public void sendSdkControlMsgInternal(String str, JSONObject jSONObject) throws JSONException {
        String string;
        boolean z;
        if ("push_restart".equals(str)) {
            String string2 = null;
            if (!jSONObject.isNull("sdk_params")) {
                string = JSONObjectProtectorUtils.getString(jSONObject, "sdk_params");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sdkParams:");
                sb.append(string);
                AVLog.ioi("LiveStream", StringBuilderCache.release(sb));
            } else {
                string = null;
            }
            if (!jSONObject.isNull("force_switch_node")) {
                z = JSONObjectProtectorUtils.getBoolean(jSONObject, "force_switch_node");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("forceSwitchNode:");
                sb2.append(z);
                AVLog.ioi("LiveStream", StringBuilderCache.release(sb2));
            } else {
                z = false;
            }
            if (!jSONObject.isNull("url")) {
                string2 = JSONObjectProtectorUtils.getString(jSONObject, "url");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("url:");
                sb3.append(z);
                AVLog.ioi("LiveStream", StringBuilderCache.release(sb3));
            }
            if (!TextUtils.isEmpty(string2)) {
                this.mUri = string2;
            }
            updateUrlPriority();
            getOptimizedUrl();
            if (!TextUtils.isEmpty(string)) {
                LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
                liveStreamBuilder.setupSdkParams(string);
                this.mLiveStreamBuilder = liveStreamBuilder;
                adjustParameters(liveStreamBuilder);
                AVLog.ioi("LiveStream", String.format(Locale.getDefault(), "publish params change to [fps:%d,width:%d,height:%d,mix_width:%d,mix_height:%d,min_bitrate:%d,max_bitrate:%d]", Integer.valueOf(this.mLiveStreamBuilder.getVideoFps()), Integer.valueOf(this.mLiveStreamBuilder.getVideoWidth()), Integer.valueOf(this.mLiveStreamBuilder.getVideoHeight()), 0, 0, Integer.valueOf(this.mLiveStreamBuilder.getVideoMinBitrate()), Integer.valueOf(this.mLiveStreamBuilder.getVideoMaxBitrate())));
            }
            if (this.mStatus.get() != 2 && this.mStatus.get() != 3) {
                reportLiveCoreInfo(39, 0, 0);
            } else {
                restartPublish(string, z, string2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x0040 A[EDGE_INSN: B:111:0x0040->B:23:0x0040 BREAK  A[LOOP:0: B:6:0x0019->B:19:0x0037], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0037 A[LOOP:0: B:6:0x0019->B:19:0x0037, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:21:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String[] getOptUrlAndEvaluateSymbol(com.ss.optimizer.live.sdk.dns.IDns r14, java.lang.String r15) throws org.json.JSONException, java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.LiveStream.getOptUrlAndEvaluateSymbol(com.ss.optimizer.live.sdk.dns.IDns, java.lang.String):java.lang.String[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0257 A[Catch: JSONException -> 0x025e, TryCatch #1 {JSONException -> 0x025e, blocks: (B:3:0x0024, B:6:0x0042, B:8:0x0048, B:10:0x0067, B:12:0x006d, B:14:0x0073, B:21:0x009d, B:23:0x00a3, B:24:0x00ab, B:26:0x00b1, B:27:0x00bb, B:29:0x00c5, B:31:0x00cf, B:32:0x00d2, B:34:0x00da, B:36:0x00e4, B:37:0x00e7, B:39:0x00ed, B:41:0x00f3, B:43:0x00f9, B:44:0x010f, B:46:0x0115, B:47:0x011d, B:49:0x0125, B:50:0x0131, B:52:0x0139, B:53:0x0145, B:55:0x014d, B:57:0x0155, B:59:0x015b, B:60:0x0165, B:62:0x016d, B:64:0x0177, B:68:0x0181, B:69:0x0184, B:78:0x01b8, B:80:0x01c0, B:82:0x01c8, B:83:0x01d4, B:85:0x01dc, B:87:0x01e4, B:88:0x01f4, B:91:0x01fe, B:94:0x0217, B:96:0x021f, B:97:0x022b, B:99:0x0233, B:100:0x023e, B:103:0x024c, B:106:0x0257, B:107:0x025a, B:93:0x0204, B:77:0x01a6, B:15:0x0082, B:17:0x0088, B:19:0x008e, B:71:0x018c, B:73:0x0194, B:75:0x019a), top: B:116:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x018c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:118:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x00a3 A[Catch: JSONException -> 0x025e, TryCatch #1 {JSONException -> 0x025e, blocks: (B:3:0x0024, B:6:0x0042, B:8:0x0048, B:10:0x0067, B:12:0x006d, B:14:0x0073, B:21:0x009d, B:23:0x00a3, B:24:0x00ab, B:26:0x00b1, B:27:0x00bb, B:29:0x00c5, B:31:0x00cf, B:32:0x00d2, B:34:0x00da, B:36:0x00e4, B:37:0x00e7, B:39:0x00ed, B:41:0x00f3, B:43:0x00f9, B:44:0x010f, B:46:0x0115, B:47:0x011d, B:49:0x0125, B:50:0x0131, B:52:0x0139, B:53:0x0145, B:55:0x014d, B:57:0x0155, B:59:0x015b, B:60:0x0165, B:62:0x016d, B:64:0x0177, B:68:0x0181, B:69:0x0184, B:78:0x01b8, B:80:0x01c0, B:82:0x01c8, B:83:0x01d4, B:85:0x01dc, B:87:0x01e4, B:88:0x01f4, B:91:0x01fe, B:94:0x0217, B:96:0x021f, B:97:0x022b, B:99:0x0233, B:100:0x023e, B:103:0x024c, B:106:0x0257, B:107:0x025a, B:93:0x0204, B:77:0x01a6, B:15:0x0082, B:17:0x0088, B:19:0x008e, B:71:0x018c, B:73:0x0194, B:75:0x019a), top: B:116:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00b1 A[Catch: JSONException -> 0x025e, TryCatch #1 {JSONException -> 0x025e, blocks: (B:3:0x0024, B:6:0x0042, B:8:0x0048, B:10:0x0067, B:12:0x006d, B:14:0x0073, B:21:0x009d, B:23:0x00a3, B:24:0x00ab, B:26:0x00b1, B:27:0x00bb, B:29:0x00c5, B:31:0x00cf, B:32:0x00d2, B:34:0x00da, B:36:0x00e4, B:37:0x00e7, B:39:0x00ed, B:41:0x00f3, B:43:0x00f9, B:44:0x010f, B:46:0x0115, B:47:0x011d, B:49:0x0125, B:50:0x0131, B:52:0x0139, B:53:0x0145, B:55:0x014d, B:57:0x0155, B:59:0x015b, B:60:0x0165, B:62:0x016d, B:64:0x0177, B:68:0x0181, B:69:0x0184, B:78:0x01b8, B:80:0x01c0, B:82:0x01c8, B:83:0x01d4, B:85:0x01dc, B:87:0x01e4, B:88:0x01f4, B:91:0x01fe, B:94:0x0217, B:96:0x021f, B:97:0x022b, B:99:0x0233, B:100:0x023e, B:103:0x024c, B:106:0x0257, B:107:0x025a, B:93:0x0204, B:77:0x01a6, B:15:0x0082, B:17:0x0088, B:19:0x008e, B:71:0x018c, B:73:0x0194, B:75:0x019a), top: B:116:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00c5 A[Catch: JSONException -> 0x025e, TryCatch #1 {JSONException -> 0x025e, blocks: (B:3:0x0024, B:6:0x0042, B:8:0x0048, B:10:0x0067, B:12:0x006d, B:14:0x0073, B:21:0x009d, B:23:0x00a3, B:24:0x00ab, B:26:0x00b1, B:27:0x00bb, B:29:0x00c5, B:31:0x00cf, B:32:0x00d2, B:34:0x00da, B:36:0x00e4, B:37:0x00e7, B:39:0x00ed, B:41:0x00f3, B:43:0x00f9, B:44:0x010f, B:46:0x0115, B:47:0x011d, B:49:0x0125, B:50:0x0131, B:52:0x0139, B:53:0x0145, B:55:0x014d, B:57:0x0155, B:59:0x015b, B:60:0x0165, B:62:0x016d, B:64:0x0177, B:68:0x0181, B:69:0x0184, B:78:0x01b8, B:80:0x01c0, B:82:0x01c8, B:83:0x01d4, B:85:0x01dc, B:87:0x01e4, B:88:0x01f4, B:91:0x01fe, B:94:0x0217, B:96:0x021f, B:97:0x022b, B:99:0x0233, B:100:0x023e, B:103:0x024c, B:106:0x0257, B:107:0x025a, B:93:0x0204, B:77:0x01a6, B:15:0x0082, B:17:0x0088, B:19:0x008e, B:71:0x018c, B:73:0x0194, B:75:0x019a), top: B:116:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00da A[Catch: JSONException -> 0x025e, TryCatch #1 {JSONException -> 0x025e, blocks: (B:3:0x0024, B:6:0x0042, B:8:0x0048, B:10:0x0067, B:12:0x006d, B:14:0x0073, B:21:0x009d, B:23:0x00a3, B:24:0x00ab, B:26:0x00b1, B:27:0x00bb, B:29:0x00c5, B:31:0x00cf, B:32:0x00d2, B:34:0x00da, B:36:0x00e4, B:37:0x00e7, B:39:0x00ed, B:41:0x00f3, B:43:0x00f9, B:44:0x010f, B:46:0x0115, B:47:0x011d, B:49:0x0125, B:50:0x0131, B:52:0x0139, B:53:0x0145, B:55:0x014d, B:57:0x0155, B:59:0x015b, B:60:0x0165, B:62:0x016d, B:64:0x0177, B:68:0x0181, B:69:0x0184, B:78:0x01b8, B:80:0x01c0, B:82:0x01c8, B:83:0x01d4, B:85:0x01dc, B:87:0x01e4, B:88:0x01f4, B:91:0x01fe, B:94:0x0217, B:96:0x021f, B:97:0x022b, B:99:0x0233, B:100:0x023e, B:103:0x024c, B:106:0x0257, B:107:0x025a, B:93:0x0204, B:77:0x01a6, B:15:0x0082, B:17:0x0088, B:19:0x008e, B:71:0x018c, B:73:0x0194, B:75:0x019a), top: B:116:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0115 A[Catch: JSONException -> 0x025e, TryCatch #1 {JSONException -> 0x025e, blocks: (B:3:0x0024, B:6:0x0042, B:8:0x0048, B:10:0x0067, B:12:0x006d, B:14:0x0073, B:21:0x009d, B:23:0x00a3, B:24:0x00ab, B:26:0x00b1, B:27:0x00bb, B:29:0x00c5, B:31:0x00cf, B:32:0x00d2, B:34:0x00da, B:36:0x00e4, B:37:0x00e7, B:39:0x00ed, B:41:0x00f3, B:43:0x00f9, B:44:0x010f, B:46:0x0115, B:47:0x011d, B:49:0x0125, B:50:0x0131, B:52:0x0139, B:53:0x0145, B:55:0x014d, B:57:0x0155, B:59:0x015b, B:60:0x0165, B:62:0x016d, B:64:0x0177, B:68:0x0181, B:69:0x0184, B:78:0x01b8, B:80:0x01c0, B:82:0x01c8, B:83:0x01d4, B:85:0x01dc, B:87:0x01e4, B:88:0x01f4, B:91:0x01fe, B:94:0x0217, B:96:0x021f, B:97:0x022b, B:99:0x0233, B:100:0x023e, B:103:0x024c, B:106:0x0257, B:107:0x025a, B:93:0x0204, B:77:0x01a6, B:15:0x0082, B:17:0x0088, B:19:0x008e, B:71:0x018c, B:73:0x0194, B:75:0x019a), top: B:116:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0125 A[Catch: JSONException -> 0x025e, TryCatch #1 {JSONException -> 0x025e, blocks: (B:3:0x0024, B:6:0x0042, B:8:0x0048, B:10:0x0067, B:12:0x006d, B:14:0x0073, B:21:0x009d, B:23:0x00a3, B:24:0x00ab, B:26:0x00b1, B:27:0x00bb, B:29:0x00c5, B:31:0x00cf, B:32:0x00d2, B:34:0x00da, B:36:0x00e4, B:37:0x00e7, B:39:0x00ed, B:41:0x00f3, B:43:0x00f9, B:44:0x010f, B:46:0x0115, B:47:0x011d, B:49:0x0125, B:50:0x0131, B:52:0x0139, B:53:0x0145, B:55:0x014d, B:57:0x0155, B:59:0x015b, B:60:0x0165, B:62:0x016d, B:64:0x0177, B:68:0x0181, B:69:0x0184, B:78:0x01b8, B:80:0x01c0, B:82:0x01c8, B:83:0x01d4, B:85:0x01dc, B:87:0x01e4, B:88:0x01f4, B:91:0x01fe, B:94:0x0217, B:96:0x021f, B:97:0x022b, B:99:0x0233, B:100:0x023e, B:103:0x024c, B:106:0x0257, B:107:0x025a, B:93:0x0204, B:77:0x01a6, B:15:0x0082, B:17:0x0088, B:19:0x008e, B:71:0x018c, B:73:0x0194, B:75:0x019a), top: B:116:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0139 A[Catch: JSONException -> 0x025e, TryCatch #1 {JSONException -> 0x025e, blocks: (B:3:0x0024, B:6:0x0042, B:8:0x0048, B:10:0x0067, B:12:0x006d, B:14:0x0073, B:21:0x009d, B:23:0x00a3, B:24:0x00ab, B:26:0x00b1, B:27:0x00bb, B:29:0x00c5, B:31:0x00cf, B:32:0x00d2, B:34:0x00da, B:36:0x00e4, B:37:0x00e7, B:39:0x00ed, B:41:0x00f3, B:43:0x00f9, B:44:0x010f, B:46:0x0115, B:47:0x011d, B:49:0x0125, B:50:0x0131, B:52:0x0139, B:53:0x0145, B:55:0x014d, B:57:0x0155, B:59:0x015b, B:60:0x0165, B:62:0x016d, B:64:0x0177, B:68:0x0181, B:69:0x0184, B:78:0x01b8, B:80:0x01c0, B:82:0x01c8, B:83:0x01d4, B:85:0x01dc, B:87:0x01e4, B:88:0x01f4, B:91:0x01fe, B:94:0x0217, B:96:0x021f, B:97:0x022b, B:99:0x0233, B:100:0x023e, B:103:0x024c, B:106:0x0257, B:107:0x025a, B:93:0x0204, B:77:0x01a6, B:15:0x0082, B:17:0x0088, B:19:0x008e, B:71:0x018c, B:73:0x0194, B:75:0x019a), top: B:116:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x016d A[Catch: JSONException -> 0x025e, TryCatch #1 {JSONException -> 0x025e, blocks: (B:3:0x0024, B:6:0x0042, B:8:0x0048, B:10:0x0067, B:12:0x006d, B:14:0x0073, B:21:0x009d, B:23:0x00a3, B:24:0x00ab, B:26:0x00b1, B:27:0x00bb, B:29:0x00c5, B:31:0x00cf, B:32:0x00d2, B:34:0x00da, B:36:0x00e4, B:37:0x00e7, B:39:0x00ed, B:41:0x00f3, B:43:0x00f9, B:44:0x010f, B:46:0x0115, B:47:0x011d, B:49:0x0125, B:50:0x0131, B:52:0x0139, B:53:0x0145, B:55:0x014d, B:57:0x0155, B:59:0x015b, B:60:0x0165, B:62:0x016d, B:64:0x0177, B:68:0x0181, B:69:0x0184, B:78:0x01b8, B:80:0x01c0, B:82:0x01c8, B:83:0x01d4, B:85:0x01dc, B:87:0x01e4, B:88:0x01f4, B:91:0x01fe, B:94:0x0217, B:96:0x021f, B:97:0x022b, B:99:0x0233, B:100:0x023e, B:103:0x024c, B:106:0x0257, B:107:0x025a, B:93:0x0204, B:77:0x01a6, B:15:0x0082, B:17:0x0088, B:19:0x008e, B:71:0x018c, B:73:0x0194, B:75:0x019a), top: B:116:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0204 A[Catch: JSONException -> 0x025e, TryCatch #1 {JSONException -> 0x025e, blocks: (B:3:0x0024, B:6:0x0042, B:8:0x0048, B:10:0x0067, B:12:0x006d, B:14:0x0073, B:21:0x009d, B:23:0x00a3, B:24:0x00ab, B:26:0x00b1, B:27:0x00bb, B:29:0x00c5, B:31:0x00cf, B:32:0x00d2, B:34:0x00da, B:36:0x00e4, B:37:0x00e7, B:39:0x00ed, B:41:0x00f3, B:43:0x00f9, B:44:0x010f, B:46:0x0115, B:47:0x011d, B:49:0x0125, B:50:0x0131, B:52:0x0139, B:53:0x0145, B:55:0x014d, B:57:0x0155, B:59:0x015b, B:60:0x0165, B:62:0x016d, B:64:0x0177, B:68:0x0181, B:69:0x0184, B:78:0x01b8, B:80:0x01c0, B:82:0x01c8, B:83:0x01d4, B:85:0x01dc, B:87:0x01e4, B:88:0x01f4, B:91:0x01fe, B:94:0x0217, B:96:0x021f, B:97:0x022b, B:99:0x0233, B:100:0x023e, B:103:0x024c, B:106:0x0257, B:107:0x025a, B:93:0x0204, B:77:0x01a6, B:15:0x0082, B:17:0x0088, B:19:0x008e, B:71:0x018c, B:73:0x0194, B:75:0x019a), top: B:116:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x021f A[Catch: JSONException -> 0x025e, TryCatch #1 {JSONException -> 0x025e, blocks: (B:3:0x0024, B:6:0x0042, B:8:0x0048, B:10:0x0067, B:12:0x006d, B:14:0x0073, B:21:0x009d, B:23:0x00a3, B:24:0x00ab, B:26:0x00b1, B:27:0x00bb, B:29:0x00c5, B:31:0x00cf, B:32:0x00d2, B:34:0x00da, B:36:0x00e4, B:37:0x00e7, B:39:0x00ed, B:41:0x00f3, B:43:0x00f9, B:44:0x010f, B:46:0x0115, B:47:0x011d, B:49:0x0125, B:50:0x0131, B:52:0x0139, B:53:0x0145, B:55:0x014d, B:57:0x0155, B:59:0x015b, B:60:0x0165, B:62:0x016d, B:64:0x0177, B:68:0x0181, B:69:0x0184, B:78:0x01b8, B:80:0x01c0, B:82:0x01c8, B:83:0x01d4, B:85:0x01dc, B:87:0x01e4, B:88:0x01f4, B:91:0x01fe, B:94:0x0217, B:96:0x021f, B:97:0x022b, B:99:0x0233, B:100:0x023e, B:103:0x024c, B:106:0x0257, B:107:0x025a, B:93:0x0204, B:77:0x01a6, B:15:0x0082, B:17:0x0088, B:19:0x008e, B:71:0x018c, B:73:0x0194, B:75:0x019a), top: B:116:0x0024, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0233 A[Catch: JSONException -> 0x025e, TryCatch #1 {JSONException -> 0x025e, blocks: (B:3:0x0024, B:6:0x0042, B:8:0x0048, B:10:0x0067, B:12:0x006d, B:14:0x0073, B:21:0x009d, B:23:0x00a3, B:24:0x00ab, B:26:0x00b1, B:27:0x00bb, B:29:0x00c5, B:31:0x00cf, B:32:0x00d2, B:34:0x00da, B:36:0x00e4, B:37:0x00e7, B:39:0x00ed, B:41:0x00f3, B:43:0x00f9, B:44:0x010f, B:46:0x0115, B:47:0x011d, B:49:0x0125, B:50:0x0131, B:52:0x0139, B:53:0x0145, B:55:0x014d, B:57:0x0155, B:59:0x015b, B:60:0x0165, B:62:0x016d, B:64:0x0177, B:68:0x0181, B:69:0x0184, B:78:0x01b8, B:80:0x01c0, B:82:0x01c8, B:83:0x01d4, B:85:0x01dc, B:87:0x01e4, B:88:0x01f4, B:91:0x01fe, B:94:0x0217, B:96:0x021f, B:97:0x022b, B:99:0x0233, B:100:0x023e, B:103:0x024c, B:106:0x0257, B:107:0x025a, B:93:0x0204, B:77:0x01a6, B:15:0x0082, B:17:0x0088, B:19:0x008e, B:71:0x018c, B:73:0x0194, B:75:0x019a), top: B:116:0x0024, inners: #0 }] */
    @Override // com.ss.avframework.livestreamv2.ILiveStream
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateSdkParams(java.lang.String r26, com.ss.avframework.livestreamv2.ILiveStream.ISdkParamsUpdateCallback r27) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.LiveStream.updateSdkParams(java.lang.String, com.ss.avframework.livestreamv2.ILiveStream$ISdkParamsUpdateCallback):void");
    }

    private void reportLiveCoreInfoWithNew(int i, int i2, int i3) {
        reportLiveCoreInfo(i, i2, i3);
    }

    private void sendResultToLiveStreamEventTracker(int i, int i2, int i3) {
        if (this.mLiveStreamEventTracker != null) {
            this.mLiveStreamEventTracker.handleRtmpConnectResult(new LiveStreamConnectResultEventResult(i, i2, i3));
        }
    }

    private void updateVideoBitrate(final long j, final long j2, final long j3) {
        Handler handler = this.mWorkThreadHandler;
        if (handler != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.62
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LiveStream liveStream = LiveStream.this;
                    Transport transport = liveStream.mRTMPTransport;
                    if (transport != null && liveStream.mTransportOpt != null) {
                        transport.UpdateVideoBitrate(j, j2, j3);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int addSeiField(String str, Object obj, int i) {
        return addSeiField(str, obj, i, true, true);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void addUserMetaData(final String str, final String str2, final int i) {
        this.mUserMetadata.put(str, new UserMetadata(str, str2, i));
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.24
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                Transport transport = LiveStream.this.mRTMPTransport;
                if (transport != null) {
                    transport.addUserMetaData(str, str2, i);
                }
            }
        });
    }

    public void reportLiveCoreError(int i, int i2, Exception exc) {
        ILiveStream.ILiveStreamErrorListener iLiveStreamErrorListener = this.mErrorListener;
        if (iLiveStreamErrorListener != null) {
            try {
                iLiveStreamErrorListener.onError(i, i2, exc);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.liv5", "rlivcorer", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void reportLiveCoreInfo(int i, int i2, int i3) {
        ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener = this.mInfoListener;
        if (iLiveStreamInfoListener != null) {
            try {
                iLiveStreamInfoListener.onInfo(i, i2, i3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.liv5", "rlivcori", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private void reportLiveCoreInfo(int i, int i2, String str) {
        ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener = this.mInfoListener;
        if (iLiveStreamInfoListener != null) {
            try {
                iLiveStreamInfoListener.onInfo(i, i2, str);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.liv5", "rlivcori", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void onAVFrameSyncError(int i, int i2, long j) {
        if (i == 8) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("avSync error before encoding: audio timestamp ");
            sb.append(i2 + j);
            sb.append(", video timestamp ");
            sb.append(j);
            AVLog.ioe("LiveStream", StringBuilderCache.release(sb));
        }
    }

    public void reportBitrateAdjust(int i, long j, String str) {
        int i2;
        String str2 = str;
        LiveStreamLogService liveStreamLogService = this.mStreamLogService;
        if (liveStreamLogService != null) {
            int videoMinBitrate = this.mLiveStreamBuilder.getVideoMinBitrate();
            int videoMaxBitrate = this.mLiveStreamBuilder.getVideoMaxBitrate();
            if (i == 1) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            if (TextUtils.isEmpty(str2)) {
                str2 = "unknown";
            }
            liveStreamLogService.onBitrateAdjust(j, i2, videoMinBitrate, videoMaxBitrate, str2, this.mHybridRcMsg);
        }
    }

    public void reportFpsAdjust(int i, int i2, String str) {
        int iLJJII;
        int iLJJI;
        String str2;
        LiveStreamLogService liveStreamLogService = this.mStreamLogService;
        if (liveStreamLogService != null) {
            C0OYQ rtmpCacheCfgParams = this.mLiveStreamBuilder.getRtmpCacheCfgParams();
            if (rtmpCacheCfgParams != null && this.mLiveStreamBuilder.isNetFpsAdaptiveEnable()) {
                iLJJII = rtmpCacheCfgParams.LJJII();
                iLJJI = rtmpCacheCfgParams.LJJI();
            } else {
                iLJJII = 0;
                iLJJI = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            if (i2 > i) {
                str2 = "up-";
            } else {
                str2 = "down-";
            }
            sb.append(str2);
            sb.append(str);
            liveStreamLogService.onFpsAdjust(i, i2, iLJJII, iLJJI, StringBuilderCache.release(sb));
        }
    }

    private String setUrlPrefixAndPort(String str, int i, String str2) {
        String strSubstring;
        int iIndexOf = str2.indexOf("://");
        if (iIndexOf > 0) {
            str2 = str2.substring(iIndexOf + 3);
        }
        int iIndexOf2 = str2.indexOf("/", 0);
        int iIndexOf3 = str2.indexOf(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR, 0);
        if (iIndexOf2 > 0) {
            if (iIndexOf3 <= 0) {
                iIndexOf3 = iIndexOf2;
            }
            String strSubstring2 = str2.substring(0, iIndexOf3);
            strSubstring = str2.substring(iIndexOf2);
            str2 = strSubstring2;
        } else {
            strSubstring = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(str2);
        sb.append(com.xiaomi.mipush.sdk.Constants.COLON_SEPARATOR);
        sb.append(i);
        sb.append(strSubstring);
        return StringBuilderCache.release(sb);
    }

    private boolean shouldReconnectWitchCurrentUrl(int i, int i2, long j) {
        if (isUsingOptimizedUrl()) {
            if (this.mOptUrlReachable != 1) {
                this.mOptUrlReachable = 0;
            }
        } else if (this.mUriReachable != 1) {
            this.mUriReachable = 0;
        }
        if (isUsingOptimizedUrl()) {
            if (this.mRtmpReConnectCounts >= (this.mLiveStreamBuilder.getRtmpReconnectCounts() + 1) / 2) {
                invalidateOptimizedUrl();
            }
            return true;
        }
        if (this.mUri != null) {
            if (this.mRtmpReConnectCounts >= this.mLiveStreamBuilder.getRtmpReconnectCounts()) {
                return false;
            }
            return true;
        }
        if (this.mUris == null) {
            return false;
        }
        if ((enableUrlFallBack(i) && this.mUris.size() > 1 && this.mUriReachable == 0) || this.mRtmpReConnectCounts >= this.mLiveStreamBuilder.getRtmpReconnectCounts()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void adaptedVideoResolution(final int i, final int i2, final int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Encode Params changed(changeAdaptedResolution): Change to:(");
        sb.append(i);
        sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i2);
        sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i3);
        sb.append(")");
        AVLog.iod("LiveStream", StringBuilderCache.release(sb));
        Handler handler = this.mWorkThreadHandler;
        Runnable runnable = new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.58
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                boolean z;
                int i4;
                int i5;
                int i6;
                LiveStream liveStream = LiveStream.this;
                C625770OZo c625770OZo = liveStream.mVideoCapturer;
                int videoFps = i3;
                LiveStreamBuilder liveStreamBuilder = liveStream.mLiveStreamBuilder;
                if (liveStreamBuilder != null) {
                    int resolutionAdaptedQuirks = liveStreamBuilder.getResolutionAdaptedQuirks();
                    if (videoFps < 1) {
                        videoFps = liveStreamBuilder.getVideoFps();
                    }
                    if (liveStreamBuilder.isDropFramesDisabled()) {
                        videoFps = -1;
                    }
                    TEBundle tEBundle = LiveStream.this.mVideoAdaptParams;
                    if (tEBundle != null) {
                        tEBundle.setBool("video_adapter_enable_smooth", false);
                        LiveStream.this.mVideoAdaptParams.setBool("video_adapter_enable_drop_adapt", false);
                        LiveStream.this.mVideoAdaptParams.setBool("video_adapter_disable_drop_frame", false);
                        LiveStream.this.mVideoAdaptParams.setInt("video_adapter_ext_fps", 0);
                    }
                    boolean z2 = liveStreamBuilder.getPushBase().videoAdapterEnableDropAdapter;
                    boolean z3 = liveStreamBuilder.getPushBase().videoAdapterDisableDropFrame;
                    boolean z4 = liveStreamBuilder.getPushBase().videoAdapterEnableSmooth;
                    int i7 = liveStreamBuilder.getPushBase().videoAdapterExtFps;
                    if (i7 > 0 && liveStreamBuilder.getVideoFps() >= liveStreamBuilder.getVideoCaptureFps()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z3 || z2 || z4 || z) {
                        LiveStream liveStream2 = LiveStream.this;
                        if (liveStream2.mVideoAdaptParams == null) {
                            liveStream2.mVideoAdaptParams = new TEBundle();
                        }
                        LiveStream.this.mVideoAdaptParams.setBool("video_adapter_enable_smooth", z4);
                        LiveStream.this.mVideoAdaptParams.setBool("video_adapter_enable_drop_adapt", z2);
                        LiveStream.this.mVideoAdaptParams.setBool("video_adapter_disable_drop_frame", z3);
                        TEBundle tEBundle2 = LiveStream.this.mVideoAdaptParams;
                        if (!z) {
                            i7 = 0;
                        }
                        tEBundle2.setInt("video_adapter_ext_fps", i7);
                        if (z2) {
                            long j = liveStreamBuilder.getPushBase().videoAdapterMaxFluFps;
                            long j2 = liveStreamBuilder.getPushBase().videoAdapterDropCheckIntervalNs;
                            LiveStream.this.mVideoAdaptParams.setLong("video_adapter_drop_adapt_max_flu_fps", j);
                            LiveStream.this.mVideoAdaptParams.setLong("video_adapter_drop_adapt_check_interval", j2);
                        }
                    }
                    int i8 = liveStreamBuilder.getPushBase().videoAdapterCropMode;
                    if (i8 == 1) {
                        LiveStream liveStream3 = LiveStream.this;
                        if (liveStream3.mLiveStreamBuilder != null) {
                            if (liveStream3.mVideoAdaptParams == null) {
                                liveStream3.mVideoAdaptParams = new TEBundle();
                            }
                            int videoWidth = LiveStream.this.mLiveStreamBuilder.getVideoWidth();
                            int videoHeight = LiveStream.this.mLiveStreamBuilder.getVideoHeight();
                            int videoCaptureWidth = (LiveStream.this.mLiveStreamBuilder.getVideoCaptureWidth() * videoHeight) / videoWidth;
                            int i9 = (i * videoCaptureWidth) / i2;
                            LiveStream.this.mVideoAdaptParams.setInt("video_adapter_crop_mode", i8);
                            LiveStream.this.mVideoAdaptParams.setInt("video_adapter_crop_w", i9);
                            LiveStream.this.mVideoAdaptParams.setInt("video_adapter_crop_h", videoCaptureWidth);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("video adapter crop mode:1, cropW:");
                            sb2.append(i9);
                            sb2.append(", cropH:");
                            sb2.append(videoCaptureWidth);
                            sb2.append(", width:");
                            sb2.append(i);
                            sb2.append(", height:");
                            sb2.append(i2);
                            sb2.append(", pushWidth:");
                            sb2.append(videoWidth);
                            sb2.append(", pushHeight:");
                            sb2.append(videoHeight);
                            sb2.append(", capWidth:");
                            sb2.append(LiveStream.this.mLiveStreamBuilder.getVideoCaptureWidth());
                            sb2.append(", capHeight:");
                            sb2.append(LiveStream.this.mLiveStreamBuilder.getVideoCaptureHeight());
                            AVLog.iow("LiveStream", StringBuilderCache.release(sb2));
                        }
                    }
                    LiveStream liveStream4 = LiveStream.this;
                    TEBundle tEBundle3 = liveStream4.mVideoAdaptParams;
                    if (c625770OZo != null) {
                        int[] iArr = {0, 0};
                        if ((resolutionAdaptedQuirks & 1) != 0) {
                            iArr[0] = i;
                            iArr[1] = i2;
                        }
                        if (MiscUtils.chooseBestResolution(liveStream4.mLiveStreamBuilder.getVideoCaptureWidth(), LiveStream.this.mLiveStreamBuilder.getVideoCaptureHeight(), i, i2, iArr, LiveStream.this.mLiveStreamBuilder.getPushBase().enableCapAdaptedChooseStrategyOpt) && (i5 = iArr[0]) > 1 && (i6 = iArr[1]) > 1) {
                            c625770OZo.adaptOutputFormat(i5, i6, videoFps, tEBundle3);
                        } else {
                            c625770OZo.adaptOutputFormat(i, i2, videoFps, tEBundle3);
                        }
                        ArrayList<ILiveStream.CaptureAdaptedSizeChangedCallback> arrayList = LiveStream.this.mAdaptedSizeChangedCallbacks;
                        if (arrayList != null && arrayList.size() > 0) {
                            synchronized (LiveStream.this.mAdaptedSizeFence) {
                                int i10 = i;
                                int i11 = i2;
                                int i12 = iArr[0];
                                if (i12 > 1 && (i4 = iArr[1]) > 1) {
                                    i10 = i12;
                                    i11 = i4;
                                }
                                Iterator<ILiveStream.CaptureAdaptedSizeChangedCallback> it = LiveStream.this.mAdaptedSizeChangedCallbacks.iterator();
                                while (it.hasNext()) {
                                    it.next().onCapAdaptedSizeChanged(i10, i11);
                                }
                            }
                        }
                    }
                }
                PreMixControl preMixControl = LiveStream.this.mPreMixControl;
                if (preMixControl != null) {
                    preMixControl.setOutputSize(i, i2);
                }
            }
        };
        if (handler != null) {
            if (ThreadMethodProxy.getLooperThread(handler.getLooper()) == ThreadMethodProxy.currentThread()) {
                runnable.run();
            } else {
                handler.post(runnable);
            }
        }
    }

    @Override // X.C0OZ8
    public void onLiveOptionChanged(TEBundle tEBundle, TEBundle tEBundle2, TEBundle tEBundle3) {
        BmfFilterManager bmfFilterManager;
        if (tEBundle != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLiveOptionChanged:Encode:");
            sb.append(tEBundle.toString());
            AVLog.logKibana(5, "LiveStream", StringBuilderCache.release(sb), null);
            this.mMediaEncodeStream.setParameter(tEBundle);
        }
        if (tEBundle2 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onLiveOptionChanged:Transport:");
            sb2.append(tEBundle2.toString());
            AVLog.logKibana(5, "LiveStream", StringBuilderCache.release(sb2), null);
            this.mRTMPTransport.setParameter(tEBundle2);
        }
        if (tEBundle3 != null) {
            if (tEBundle3.contains("settings_log_interval")) {
                long j = tEBundle3.getLong("settings_log_interval");
                LiveStreamLogService liveStreamLogService = this.mStreamLogService;
                if (liveStreamLogService != null) {
                    liveStreamLogService.setLogInterval(j);
                }
            }
            if (tEBundle3.contains("settings_auto_brighten")) {
                boolean bool = tEBundle3.getBool("settings_auto_brighten");
                IFilterManager iFilterManager = this.mFilterManager;
                if (iFilterManager != null && (bmfFilterManager = iFilterManager.getBmfFilterManager()) != null) {
                    bmfFilterManager.enableAutoBrightenFilter(bool);
                }
            }
        }
    }

    public void restartPublish(final String str, final boolean z, final String str2) throws JSONException {
        if (this.mStatus.get() != 2 && this.mStatus.get() != 3) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mStatus status is ");
            sb.append(this.mStatus.get());
            sb.append(" on restartPublish");
            AVLog.ioe("LiveStream", StringBuilderCache.release(sb));
            doStop("CallStopByDisasterTolerance");
            return;
        }
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mWorkThreadHandler.getLooper())) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.59
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException {
                    LiveStream.this.restartPublish(str, z, str2);
                }
            });
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkParams", str);
            AVLog.onLiveCoreAPI("restartPublish", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "res12pub", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        destroyEncodeStream("CallStopByDisasterTolerance");
        createEncoderStream();
        setupTransport();
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null) {
            mediaEncodeStream.start();
        }
        AVLog.ioi("LiveStream", "restart publish");
    }

    public void onEncodeCreateEvent(int i, int i2, long j) throws JSONException {
        int videoProfile;
        String strChooseVideoEncode;
        TEBundle tEBundle;
        int i3;
        boolean z = true;
        int i4 = 1;
        if (i == 1) {
            this.mCreateEncodeCount++;
            LiveStreamLogService liveStreamLogService = this.mStreamLogService;
            if (liveStreamLogService != null) {
                liveStreamLogService.setPushStreamFlag(1);
            }
        }
        TEBundle tEBundle2 = this.mEncodeStreamOpt;
        if (tEBundle2 == null) {
            AVLog.iow("LiveStream", "Opt is null and maybe encoder already release.");
            return;
        }
        if (i == 4) {
            if (this.mMediaEncodeStream != null) {
                String string = tEBundle2.getString("audio_type");
                boolean bool = this.mEncodeStreamOpt.getBool("audio_enable_accelera");
                int i5 = this.mEncodeStreamOpt.getInt("audio_profileLevel");
                if (i5 != 1) {
                    if (i5 == 4) {
                        i3 = 3;
                    } else {
                        i3 = 1;
                        if (i5 == 4) {
                        }
                        this.mEncodeStreamOpt.setInt("audio_profileLevel", i3);
                        this.mTransportOpt.setInt("audio_profileLevel", i3);
                        this.mLiveStreamBuilder.setAudioProfile(i4);
                        this.mMediaEncodeStream.setParameter(this.mEncodeStreamOpt);
                        reportLiveCoreInfo(29, i, i2);
                        return;
                    }
                    i4 = 2;
                    this.mEncodeStreamOpt.setInt("audio_profileLevel", i3);
                    this.mTransportOpt.setInt("audio_profileLevel", i3);
                    this.mLiveStreamBuilder.setAudioProfile(i4);
                    this.mMediaEncodeStream.setParameter(this.mEncodeStreamOpt);
                    reportLiveCoreInfo(29, i, i2);
                    return;
                }
                disableAudioEncoder(string, bool);
                String strChooseAudioEncode = chooseAudioEncode();
                boolean zIsEnableAudioEncodeAccelera = this.mLiveStreamBuilder.isEnableAudioEncodeAccelera();
                if (strChooseAudioEncode != null) {
                    this.mEncodeStreamOpt.setString("audio_type", strChooseAudioEncode);
                    this.mEncodeStreamOpt.setBool("audio_enable_accelera", zIsEnableAudioEncodeAccelera);
                    this.mTransportOpt.setString("audio_type", strChooseAudioEncode);
                    this.mTransportOpt.setBool("audio_enable_accelera", zIsEnableAudioEncodeAccelera);
                    this.mMediaEncodeStream.setParameter(this.mEncodeStreamOpt);
                    reportLiveCoreInfo(29, i, i2);
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Audio encoder(");
                sb.append(string);
                sb.append(") created failed");
                String strRelease = StringBuilderCache.release(sb);
                AVLog.ioe("LiveStream", strRelease);
                reportLiveCoreError(6, -600, new Exception(strRelease));
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        String string2 = tEBundle2.getString("video_type");
        boolean bool2 = this.mEncodeStreamOpt.getBool("video_enable_accelera");
        int i6 = this.mEncodeStreamOpt.getInt("video_profileLevel");
        int videoProfile2 = this.mLiveStreamBuilder.getVideoProfile();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("failed encoder:");
        sb2.append(string2);
        sb2.append(", hardware ");
        sb2.append(bool2);
        sb2.append(", profile ");
        sb2.append(i6);
        AVLog.iow("LiveStream", StringBuilderCache.release(sb2));
        if (this.mMediaEncodeStream != null) {
            if (this.mLiveStreamBuilder.getVideoEncoder() == 1) {
                int resolutionLevel = getResolutionLevel(this.mLiveStreamBuilder.getVideoWidth(), this.mLiveStreamBuilder.getVideoHeight());
                if (bool2) {
                    if (videoProfile2 == 1) {
                        disableVideoEncoder(string2, true);
                        strChooseVideoEncode = chooseVideoEncode();
                        videoProfile = this.mLiveStreamBuilder.getVideoProfile();
                    } else if (resolutionLevel != 4) {
                        disableVideoEncoder(string2, true);
                        strChooseVideoEncode = chooseVideoEncode();
                        videoProfile = 3;
                    } else {
                        videoProfile = 1;
                        strChooseVideoEncode = string2;
                    }
                } else {
                    disableVideoEncoder(string2, false);
                    strChooseVideoEncode = chooseVideoEncode();
                    videoProfile = this.mLiveStreamBuilder.getVideoProfile();
                }
            } else if (this.mLiveStreamBuilder.getVideoProfile() == 4) {
                disableVideoEncoder(string2, bool2);
                strChooseVideoEncode = chooseVideoEncode();
                videoProfile = this.mLiveStreamBuilder.getVideoProfile();
            } else {
                videoProfile = 4;
                strChooseVideoEncode = string2;
            }
            if (strChooseVideoEncode != null && !strChooseVideoEncode.isEmpty()) {
                boolean zIsEnableVideoEncodeAccelera = this.mLiveStreamBuilder.isEnableVideoEncodeAccelera();
                this.mLiveStreamBuilder.setVideoProfile(videoProfile);
                int iChooseProfileLevel = chooseProfileLevel();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Video encoder switch to ");
                sb3.append(strChooseVideoEncode);
                sb3.append(", hardware ");
                sb3.append(zIsEnableVideoEncodeAccelera);
                sb3.append(", profile ");
                sb3.append(iChooseProfileLevel);
                AVLog.iow("LiveStream", StringBuilderCache.release(sb3));
                this.mEncodeStreamOpt.setString("video_type", strChooseVideoEncode);
                TEBundle tEBundle3 = this.mEncodeStreamOpt;
                if (!zIsEnableVideoEncodeAccelera || !this.mLiveStreamBuilder.isHWEncodeOesDirectly()) {
                    z = false;
                }
                tEBundle3.setBool("oes_texture_frame", z);
                this.mEncodeStreamOpt.setBool("video_enable_accelera", zIsEnableVideoEncodeAccelera);
                this.mEncodeStreamOpt.setInt("video_profileLevel", iChooseProfileLevel);
                this.mEncodeStreamOpt.setBundle("roi_settings", this.mLiveStreamBuilder.getRoiSettings());
                JSONObject jSONObjectLIZ = this.mLiveStreamBuilder.getPushBase().LIZ();
                if (jSONObjectLIZ != null) {
                    this.mEncodeStreamOpt.setString("videoEncoderStrategy", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ));
                }
                this.mMediaEncodeStream.setParameter(this.mEncodeStreamOpt);
                this.mRoiSwitch.checkRoiSwitch();
                if (this.mRTMPTransport != null && (tEBundle = this.mTransportOpt) != null) {
                    tEBundle.setString("video_type", strChooseVideoEncode);
                    this.mTransportOpt.setBool("video_enable_accelera", zIsEnableVideoEncodeAccelera);
                    this.mTransportOpt.setInt("video_profileLevel", iChooseProfileLevel);
                    this.mTransportOpt.setLong("sei_ntp_time_shift", this.mSeiCurrentShiftDiffTime);
                    this.mRTMPTransport.setParameter(this.mTransportOpt);
                }
                reportLiveCoreInfo(16, i, i2);
                return;
            }
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("Video encoder(");
        sb4.append(string2);
        sb4.append(") created failed and no other encoder available.");
        String strRelease2 = StringBuilderCache.release(sb4);
        AVLog.ioe("LiveStream", strRelease2);
        reportLiveCoreError(5, -500, new Exception(strRelease2));
    }

    public class UserMetadata {
        public int flag;
        public String key;
        public String value;

        public UserMetadata(String str, String str2, int i) {
            this.key = str;
            this.value = str2;
            this.flag = i;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initBmfVideoFilters$11(int i, final int i2, final String str, Throwable th) {
        if (i == 1) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OYw
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$null$10(i2, str);
                }
            });
        }
    }

    @Override // com.ss.avframework.engine.Transport.EventObserver
    public void onTransportSeiEventComposeV2(final long j, final long j2, final boolean z, final Object obj) {
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.21
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ILiveStream.ILiveStreamAddSeiListener iLiveStreamAddSeiListener = LiveStream.this.mAddSeiListener;
                if (iLiveStreamAddSeiListener != null) {
                    Object obj2 = obj;
                    if (obj2 instanceof String) {
                        iLiveStreamAddSeiListener.onAddSei(j, j2, z, (String) obj2);
                    } else {
                        if (!(obj2 instanceof ByteBuffer)) {
                            return;
                        }
                        iLiveStreamAddSeiListener.onAddSei(j, j2, z, (ByteBuffer) obj2);
                    }
                }
            }
        });
    }

    @Override // X.InterfaceC625910Oa2
    public void onVideoCaptureInfo(final int i, final int i2, final int i3, String str) {
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.33
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int i4 = i;
                if (i4 != 2) {
                    if (i4 == 3) {
                        LiveStream.this.reportLiveCoreInfo(38, i2, i3);
                        return;
                    }
                    return;
                }
                LiveStreamBuilder liveStreamBuilder = LiveStream.this.mLiveStreamBuilder;
                if (liveStreamBuilder == null) {
                    return;
                }
                liveStreamBuilder.setVideoCaptureWidth(i2);
                liveStreamBuilder.setVideoCaptureHeight(i3);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("fallback using capture resolution:");
                sb.append(i2);
                sb.append(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(i3);
                AVLog.logKibana(5, "LiveStream", StringBuilderCache.release(sb), null);
                LiveStream.this.reportLiveCoreInfo(37, i2, i3);
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int setAudioBitrateAndProfile(int i, int i2, boolean z, boolean z2) {
        MediaEncodeStream mediaEncodeStream = this.mMediaEncodeStream;
        if (mediaEncodeStream != null) {
            int audioBitrateAndProfile = mediaEncodeStream.setAudioBitrateAndProfile(i, i2, z, z2);
            if (audioBitrateAndProfile > 0) {
                updateAudioBitrate(i);
            }
            return audioBitrateAndProfile;
        }
        return -1;
    }

    public void onRecorderEvent(int i, int i2, long j, String str) {
        IRecorderManager externRecordMgr;
        RecorderManager recorderManager = this.mRecorderManager;
        if (recorderManager != null) {
            externRecordMgr = recorderManager.getExternRecordMgr();
        } else {
            externRecordMgr = null;
        }
        if (externRecordMgr instanceof SharedEncoderRecorder) {
            ((SharedEncoderRecorder) externRecordMgr).onEvent(i, i2, j, str);
        }
    }

    public void onUpLoadRtmpFailedLog(final int i, final int i2, final long j, final String str) {
        if (this.mLiveStreamBuilder == null) {
            return;
        }
        this.mWorkThreadHandler.postDelayed(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.37
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LiveStream.this.mStreamLogService.onRTMPFailed(i, i2, j, str);
            }
        }, r0.getRtmpReconnectIntervalSeconds() * 1000);
    }

    public void com_ss_avframework_livestreamv2_LiveStream_fork_by_transmit_onTransportEvent(final int i, final int i2, final long j, final String str) {
        if (this.mStatus.get() != 7 && this.mStatus.get() != 8) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.35
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    String strRelease;
                    long firstFrameTimestampMs;
                    long firstFrameTimestampMs2;
                    long maxIntevalMs;
                    VsyncModule vsyncModule;
                    String str2;
                    if (LiveStream.this.mStatus.get() != 7 && LiveStream.this.mStatus.get() != 8) {
                        int i3 = i;
                        if (i3 != 14) {
                            if (i3 != 15) {
                                long jLastTimeMills = 0;
                                boolean z = false;
                                String string = "";
                                long int64Value = -1;
                                switch (i3) {
                                    case 0:
                                        AVLog.ioi("LiveStream", "Rtmp start connecting");
                                        LiveStream.this.reportLiveCoreInfo(10, 0, 0);
                                        LiveStream liveStream = LiveStream.this;
                                        if (liveStream.mEnableFixConnecFailCDNIP && !TextUtils.isEmpty(liveStream.mOptimizedIp)) {
                                            LiveStream liveStream2 = LiveStream.this;
                                            liveStream2.mStreamLogService.onRTMPConnecting(liveStream2.mOptimizedIp);
                                            break;
                                        } else {
                                            LiveStream.this.mStreamLogService.onRTMPConnecting();
                                            break;
                                        }
                                        break;
                                    case 1:
                                        LiveStream.this.sendConnectResultWhenConnected();
                                        LiveStream.this.reportLiveCoreInfo(11, 0, 0);
                                        Transport transport = LiveStream.this.mRTMPTransport;
                                        if (transport != null) {
                                            string = transport.getString(21);
                                            if (LiveStream.this.mLiveStreamBuilder.isEnableLocalIPTransfer() && !LiveStream.this.mDnsOptHit && !TextUtils.isEmpty(string)) {
                                                String originUrl = LiveStream.this.getOriginUrl();
                                                String strReplaceUriHostToIP = LiveStream.replaceUriHostToIP(originUrl, string);
                                                if (!TextUtils.isEmpty(strReplaceUriHostToIP)) {
                                                    LiveStream liveStream3 = LiveStream.this;
                                                    if (liveStream3.mLocalCacheTransferIPMap == null) {
                                                        liveStream3.mLocalCacheTransferIPMap = new HashMap<>();
                                                    }
                                                    LiveStream.this.mLocalCacheTransferIPMap.put(originUrl, strReplaceUriHostToIP);
                                                }
                                                StringBuilder sb = StringBuilderCache.get();
                                                sb.append("Using cached remote ip: ");
                                                sb.append(string);
                                                sb.append(", replace host ");
                                                if (strReplaceUriHostToIP != null) {
                                                    str2 = "ok";
                                                } else {
                                                    str2 = "failed";
                                                }
                                                sb.append(str2);
                                                AVLog.logKibana(5, "LiveStream", StringBuilderCache.release(sb), null);
                                            }
                                            int64Value = LiveStream.this.mRTMPTransport.getInt64Value(2);
                                            if (LiveStream.this.mLiveStreamBuilder.getPushBase().networkDetectParam != null) {
                                                LiveStream.this.startNetworkDetect(string);
                                            }
                                        }
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("Rtmp connected: reconnect counts ");
                                        sb2.append(LiveStream.this.mRtmpReConnectCounts);
                                        sb2.append(", remote ip ");
                                        sb2.append(string);
                                        sb2.append(", dns time ");
                                        sb2.append(int64Value);
                                        AVLog.ioi("LiveStream", StringBuilderCache.release(sb2));
                                        LiveStream liveStream4 = LiveStream.this;
                                        liveStream4.mStreamLogService.onRTMPEnd(CameraPositionSearchWaitTime.DEFAULT, liveStream4.mRtmpReConnectCounts, string, int64Value, str);
                                        LiveStream liveStream5 = LiveStream.this;
                                        liveStream5.mRtmpqDownGrade = false;
                                        liveStream5.mProtocolDownGradeType = 0;
                                        liveStream5.onRtmpConncted();
                                        LiveStream.this.reportRtmpPublishSuccess();
                                        LiveStream liveStream6 = LiveStream.this;
                                        if (liveStream6.mEnableInputVideoDetect) {
                                            liveStream6.SetEnableVideoFrameDetect(true);
                                            break;
                                        }
                                        break;
                                    case 2:
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("Rtmp send too slow: send delay ");
                                        sb3.append(i2);
                                        AVLog.ioi("LiveStream", StringBuilderCache.release(sb3));
                                        LiveStream.this.reportLiveCoreInfo(13, i2, 0);
                                        LiveStream.this.mStreamLogService.onSendPktSlow(i2);
                                        LiveStream.this.onRtmpSendTooSlow();
                                        break;
                                    case 3:
                                        LiveStream liveStream7 = LiveStream.this;
                                        liveStream7.mRtmpqDownGrade = true;
                                        liveStream7.mProtocolDownGradeType = 1;
                                        liveStream7.sendConnectResultWhenConnectFailed(i3, i2, j, str);
                                        LiveStream liveStream8 = LiveStream.this;
                                        if (liveStream8.mRtmpReConnectCounts >= liveStream8.mLiveStreamBuilder.getRtmpReconnectCounts()) {
                                            Transport transport2 = LiveStream.this.mRTMPTransport;
                                            if (transport2 != null) {
                                                string = transport2.getString(21);
                                                int64Value = LiveStream.this.mRTMPTransport.getInt64Value(2);
                                            }
                                            LiveStream liveStream9 = LiveStream.this;
                                            liveStream9.mStreamLogService.onRTMPEnd(i2, liveStream9.mRtmpReConnectCounts, string, int64Value, str);
                                        }
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("Rtmp connecting failed: code2 ");
                                        sb4.append(i2);
                                        sb4.append(", code3 ");
                                        sb4.append(j);
                                        sb4.append(", reconnect counts ");
                                        sb4.append(LiveStream.this.mRtmpReConnectCounts);
                                        sb4.append(". error msg: ");
                                        sb4.append(str);
                                        AVLog.ioe("LiveStream", StringBuilderCache.release(sb4));
                                        LiveStream.this.onRtmpFailed(i, i2, j, str, "RtmpConnectFail");
                                        LiveStream liveStream10 = LiveStream.this;
                                        liveStream10.onUpLoadRtmpFailedLog(i2, liveStream10.mRtmpReConnectCounts, int64Value, str);
                                        break;
                                    case 4:
                                        if (TextUtils.isEmpty(str)) {
                                            StringBuilder sb5 = StringBuilderCache.get();
                                            sb5.append("avSync error: ptsDiff ");
                                            sb5.append(j);
                                            sb5.append(". ");
                                            strRelease = StringBuilderCache.release(sb5);
                                        } else {
                                            strRelease = str;
                                        }
                                        MediaEncodeStream mediaEncodeStream = LiveStream.this.mMediaEncodeStream;
                                        if (mediaEncodeStream != null && (vsyncModule = mediaEncodeStream.getVsyncModule()) != null) {
                                            firstFrameTimestampMs = vsyncModule.getFirstFrameTimestampMs(LiveStream.this.getOriginInputVideoStream().name());
                                            firstFrameTimestampMs2 = vsyncModule.getFirstFrameTimestampMs(LiveStream.this.getOriginInputAudioStream().name());
                                            jLastTimeMills = vsyncModule.lastTimeMills(LiveStream.this.getOriginInputVideoStream().name());
                                            maxIntevalMs = vsyncModule.getMaxIntevalMs(LiveStream.this.getOriginInputVideoStream().name());
                                        } else {
                                            firstFrameTimestampMs = 0;
                                            firstFrameTimestampMs2 = 0;
                                            maxIntevalMs = 0;
                                        }
                                        C625770OZo c625770OZo = LiveStream.this.mVideoCapturer;
                                        if (c625770OZo != null) {
                                            z = !c625770OZo.u;
                                        }
                                        long jNowNanos = VsyncModule.nowNanos() / 1000000;
                                        StringBuilder sb6 = StringBuilderCache.get();
                                        sb6.append(strRelease);
                                        sb6.append("last vpts ");
                                        sb6.append(jLastTimeMills);
                                        sb6.append(" video maxFI ");
                                        sb6.append(maxIntevalMs);
                                        sb6.append(" bgm ");
                                        sb6.append(z);
                                        sb6.append(" CurrTimeMs ");
                                        sb6.append(jNowNanos);
                                        sb6.append(" vFirst ");
                                        sb6.append(firstFrameTimestampMs);
                                        sb6.append(" aFirst ");
                                        sb6.append(firstFrameTimestampMs2);
                                        String strRelease2 = StringBuilderCache.release(sb6);
                                        AVLog.ioe("LiveStream", strRelease2);
                                        LiveStream.this.mStreamLogService.onPushStreamFail(i, i2, strRelease2);
                                        LiveStream.this.onRtmpFailed(i, i2, j, str, "RtmpAvSyncError");
                                        break;
                                    case 5:
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("interleave fail: error code ");
                                        sb7.append(i2);
                                        String strRelease3 = StringBuilderCache.release(sb7);
                                        AVLog.ioe("LiveStream", strRelease3);
                                        LiveStream.this.mStreamLogService.onPushStreamFail(i, i2, strRelease3);
                                        LiveStream.this.onRtmpFailed(i, i2, j, str, "RtmpInterleaveFail");
                                        break;
                                    case 6:
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("Rtmp send package failed: error code ");
                                        sb8.append(i2);
                                        sb8.append(", code3 ");
                                        sb8.append(j);
                                        sb8.append(", msg: ");
                                        sb8.append(str);
                                        String strRelease4 = StringBuilderCache.release(sb8);
                                        AVLog.ioe("LiveStream", strRelease4);
                                        LiveStream.this.mStreamLogService.onPushStreamFail(i, i2, strRelease4);
                                        long pushDuration = LiveStream.this.mStreamLogService.getPushDuration();
                                        LiveStream liveStream11 = LiveStream.this;
                                        if (liveStream11.mEableDownGradeInSend && pushDuration <= ImSdkSlowDbOpCostLimitSettings.DEFAULT) {
                                            liveStream11.mRtmpqDownGrade = true;
                                            liveStream11.mProtocolDownGradeType = 2;
                                        }
                                        liveStream11.onRtmpFailed(i, i2, j, str, "RtmpSendPacketFail");
                                        break;
                                    case 7:
                                        AVLog.ioi("LiveStream", "Rtmp pushing stopped");
                                        LiveStream.this.reportLiveCoreInfo(14, 0, 0);
                                        break;
                                    case 8:
                                        LiveStream.this.mStreamLogService.onKCPMessage(str);
                                        break;
                                    default:
                                        switch (i3) {
                                            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                                LiveStream.this.mStreamLogService.onPushStreamStall(true, i2, j);
                                                break;
                                            case 18:
                                                LiveStream.this.mStreamLogService.onPushStreamStall(false, i2, j);
                                                break;
                                            case 19:
                                                LiveStream.this.mStreamLogService.onRTMPMessage(str);
                                                break;
                                            case 20:
                                                if (!DeprecatedLogReportHelper.disableLog()) {
                                                    LiveStream.this.mStreamLogService.onReportBwAdjustTime(i2, j);
                                                    break;
                                                }
                                                break;
                                            case 21:
                                                LiveStream.this.mStreamLogService.onReportAvoCache(i2, j);
                                                break;
                                            default:
                                                switch (i3) {
                                                    case 28:
                                                        long j2 = j;
                                                        if (j2 == 0) {
                                                            LiveStream.this.mRtmCcResult = i2;
                                                        } else if (j2 == 1) {
                                                            LiveStream.this.mRtmpsCcResult = i2;
                                                        }
                                                        LiveStream.this.mStreamLogService.onReportCCResult(i2);
                                                        break;
                                                    case 29:
                                                        LiveStream.this.mHybridRcMsg = str;
                                                        break;
                                                    case 30:
                                                        int i4 = i2;
                                                        int i5 = (int) j;
                                                        if (LiveStream.this.mABRVersion > 0) {
                                                            if (i5 == 0) {
                                                                StringBuilder sb9 = StringBuilderCache.get();
                                                                sb9.append("onTransportEvent ABRInitLevelChange to ");
                                                                sb9.append(i4);
                                                                AVLog.ioi("LiveStream", StringBuilderCache.release(sb9));
                                                                LiveStream liveStream12 = LiveStream.this;
                                                                liveStream12.mCurrentResolutionLevel = i4;
                                                                liveStream12.mABRInitLevelCnt++;
                                                                break;
                                                            } else {
                                                                StringBuilder sb10 = StringBuilderCache.get();
                                                                sb10.append("onTransportEvent ABRLevelChange to ");
                                                                sb10.append(i4);
                                                                AVLog.ioi("LiveStream", StringBuilderCache.release(sb10));
                                                                LiveStream.this.changeResolution(i4, i5);
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                    case 31:
                                                        LiveStream liveStream13 = LiveStream.this;
                                                        liveStream13.mABRMinBitrateRange = i2;
                                                        liveStream13.mABRMaxBitrateRange = j;
                                                        StringBuilder sb11 = StringBuilderCache.get();
                                                        sb11.append("onTransportEvent ABRBitrateRange mABRMinBitrateRange ");
                                                        sb11.append(LiveStream.this.mABRMinBitrateRange);
                                                        sb11.append(" mABRMaxBitrateRange ");
                                                        sb11.append(LiveStream.this.mABRMaxBitrateRange);
                                                        AVLog.ioi("LiveStream", StringBuilderCache.release(sb11));
                                                        LiveStream liveStream14 = LiveStream.this;
                                                        if (liveStream14.mABRVersion > 0 && liveStream14.isRtmPush() && LiveStream.this.mRTMPTransport != null) {
                                                            StringBuilder sb12 = StringBuilderCache.get();
                                                            sb12.append("ABRManager mRTMPTransport.UpdateRealxBitrateRangeForABR mABRMinBitrateRange ");
                                                            sb12.append(LiveStream.this.mABRMinBitrateRange);
                                                            sb12.append("  mABRMaxBitrateRange ");
                                                            sb12.append(LiveStream.this.mABRMaxBitrateRange);
                                                            AVLog.ioi("LiveStream", StringBuilderCache.release(sb12));
                                                            LiveStream liveStream15 = LiveStream.this;
                                                            liveStream15.mRTMPTransport.UpdateRealxBitrateRangeForABR(liveStream15.mABRMinBitrateRange, liveStream15.mABRMaxBitrateRange);
                                                            break;
                                                        }
                                                        break;
                                                    case 32:
                                                        LiveStream liveStream16 = LiveStream.this;
                                                        liveStream16.mABRTargetBr = i2;
                                                        liveStream16.mABRIsValid = (int) j;
                                                        break;
                                                    case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                                                        LiveStream.this.mABRSwitchLevelBr = i2;
                                                        break;
                                                    case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                                                        LiveStream liveStream17 = LiveStream.this;
                                                        liveStream17.mRtmpRedirectUrl = str;
                                                        int i6 = i2;
                                                        if (i6 == 1) {
                                                            liveStream17.mRtmpConnectRedirectCount--;
                                                            LiveStream.this.mRtmpRedirectStatus.set(1);
                                                            LiveStream.this.mStreamLogService.setRedirectStatus(1);
                                                        } else if (i6 == 2) {
                                                            liveStream17.mRtmpSendRedirectCount--;
                                                            LiveStream.this.mStreamLogService.setRedirectStatus(2);
                                                            LiveStream.this.mRtmpRedirectStatus.set(3);
                                                        }
                                                        LiveStream.this.onRtmpFailed(i, i2, j, str, "RtmpRedirect");
                                                        break;
                                                    case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                                                        LiveStream.this.mBwCompeteState = i2;
                                                        LiveStream.this.mBottleneckBwe = (int) j;
                                                        StringBuilder sb13 = StringBuilderCache.get();
                                                        sb13.append("BandwidthCoordinator [STATE] event received | code2(mBwCompeteState)=");
                                                        sb13.append(i2);
                                                        sb13.append(", code3(mBottleneckBwe)=");
                                                        sb13.append(j);
                                                        AVLog.ioi("LiveStream", StringBuilderCache.release(sb13));
                                                        LiveStream liveStream18 = LiveStream.this;
                                                        ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener = liveStream18.mInfoListener;
                                                        if (iLiveStreamInfoListener != null) {
                                                            iLiveStreamInfoListener.onInfo(50, liveStream18.mBwCompeteState, 0);
                                                            StringBuilder sb14 = StringBuilderCache.get();
                                                            sb14.append("BandwidthCoordinator [STATE] onInfo callback sent | mBwCompeteState=");
                                                            sb14.append(LiveStream.this.mBwCompeteState);
                                                            AVLog.ioi("LiveStream", StringBuilderCache.release(sb14));
                                                            break;
                                                        }
                                                        break;
                                                    case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                                                        LiveStream.this.mBottleneckBwe = i2;
                                                        LiveStream.this.mInteractBrAlloc = j;
                                                        LiveStream.this.mLiveBrAlloc = r5.mBottleneckBwe - LiveStream.this.mInteractBrAlloc;
                                                        LiveStream liveStream19 = LiveStream.this;
                                                        ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener2 = liveStream19.mInfoListener;
                                                        if (liveStream19.mInteractBrAlloc >= LiveStream.this.mRcInteractBrMinBps && LiveStream.this.mRcInteractBrMinBps > 0 && iLiveStreamInfoListener2 != null) {
                                                            if (LiveStream.this.mInteractBrAlloc > 2147483647L) {
                                                                AVLog.ioe("LiveStream", "BandwidthCoordinator mInteractBrAlloc overflow, skip onInfo");
                                                                break;
                                                            } else {
                                                                iLiveStreamInfoListener2.onInfo(48, (int) LiveStream.this.mInteractBrAlloc, LiveStream.this.mRcInteractBrMinBps);
                                                                break;
                                                            }
                                                        }
                                                        break;
                                                    case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                                                        LiveStream.this.mLiveBackgroundLoss = i2 / 10000.0d;
                                                        LiveStream liveStream20 = LiveStream.this;
                                                        liveStream20.mBwCoordinatorIsValid = (int) j;
                                                        ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener3 = liveStream20.mInfoListener;
                                                        int i7 = i2;
                                                        if (i7 >= 0 && iLiveStreamInfoListener3 != null) {
                                                            iLiveStreamInfoListener3.onInfo(49, i7, 0);
                                                            break;
                                                        }
                                                        break;
                                                    case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                                                        LiveStream.this.mLiveMinBw = i2;
                                                        LiveStream.this.mLiveMaxBw = (int) j;
                                                        break;
                                                    case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                                                        LiveStream.this.mRtcMinBw = i2;
                                                        LiveStream.this.mRtcMaxBw = (int) j;
                                                        break;
                                                    case 40:
                                                        LiveStream.this.mRtcBrRatio = i2 / 100.0d;
                                                        LiveStream.this.mRedistributionMethod = (int) j;
                                                        break;
                                                }
                                        }
                                }
                                return;
                            }
                            LiveStream.this.mStreamLogService.onReportSendFirstVideoFrame();
                            return;
                        }
                        LiveStream.this.mStreamLogService.onOtherMessage(str);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.engine.MediaEncodeStream.Observer
    public void onMediaEncodeStreamEvent(final int i, final int i2, final long j, final String str) {
        if (this.mStatus.get() != 7 && this.mStatus.get() != 8) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.38
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() throws JSONException, NumberFormatException {
                    String strRelease;
                    String str2;
                    int i3 = i;
                    if (i3 != 24) {
                        if (i3 != 31) {
                            if (i3 != 32) {
                                switch (i3) {
                                    case 1:
                                        LiveStream.this.mVideoEncodeVsyncName = str;
                                        break;
                                    case 2:
                                    case 4:
                                        LiveStream.this.onEncodeCreateEvent(i3, i2, j);
                                        break;
                                    case 3:
                                        LiveStream.this.mAudioEncodeVsyncName = str;
                                        break;
                                    case 5:
                                    case 6:
                                        LiveStream.this.onEncodeFormatChanged(i3, i2, j, str);
                                        break;
                                    default:
                                        switch (i3) {
                                            case 8:
                                                LiveStream.this.onAVFrameSyncError(i3, i2, j);
                                                break;
                                            case 9:
                                            case 10:
                                            case 11:
                                                LiveStream.this.onRecorderEvent(i3, i2, j, str);
                                                break;
                                            default:
                                                switch (i3) {
                                                    case 14:
                                                        StringBuilder sb = StringBuilderCache.get();
                                                        sb.append("Video Encoder Error: code");
                                                        sb.append(i2);
                                                        strRelease = StringBuilderCache.release(sb);
                                                        break;
                                                    case 15:
                                                        strRelease = "Audio";
                                                        break;
                                                    case 16:
                                                        StringBuilder sb2 = StringBuilderCache.get();
                                                        if (LiveStream.this.mLiveStreamBuilder.isEnableVideoEncodeAccelera()) {
                                                            str2 = "Hardware ";
                                                        } else {
                                                            str2 = "Software ";
                                                        }
                                                        sb2.append(str2);
                                                        sb2.append("roi is disabled, reason: ");
                                                        sb2.append(i2);
                                                        AVLog.iow("LiveStream", StringBuilderCache.release(sb2));
                                                        if (LiveStream.this.mLiveStreamBuilder.getRoiOn() == 1) {
                                                            LiveStream.this.mLiveStreamBuilder.setRoiOn(i2);
                                                        }
                                                        LiveStream.this.reportLiveCoreInfo(16, 16, i2);
                                                        break;
                                                    case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                                                        StringBuilder sb3 = StringBuilderCache.get();
                                                        sb3.append("Encode frame invalid(");
                                                        sb3.append(i2);
                                                        sb3.append("x");
                                                        sb3.append(j);
                                                        sb3.append(") VS Encoder(");
                                                        sb3.append(LiveStream.this.mLiveStreamBuilder.getVideoWidth());
                                                        sb3.append("x");
                                                        sb3.append(LiveStream.this.mLiveStreamBuilder.getVideoHeight());
                                                        sb3.append(")");
                                                        AVLog.logToIODevice2(5, "LiveStream", StringBuilderCache.release(sb3), (Throwable) null, 35, 1000);
                                                        LiveStream.this.reportLiveCoreInfo(43, i, i2);
                                                        break;
                                                    case 18:
                                                        LiveStream.this.onVideoEncodeFpsAdjust(i2, (int) j);
                                                        break;
                                                    case 19:
                                                        TEBundle tEBundle = new TEBundle();
                                                        if (!LiveStream.this.mLiveStreamBuilder.getRtmpCacheCfgParams().LJIIJ()) {
                                                            tEBundle.setInt("fps", (int) j);
                                                            tEBundle.setString("from", "netAdapt");
                                                            LiveStream.this.updateSdkParams(tEBundle);
                                                        } else {
                                                            LiveStream.this.lambda$adaptVideoFpsForEncode$6((int) j, "netAdapt");
                                                        }
                                                        tEBundle.release();
                                                        LiveStream.this.reportFpsAdjust(i2, (int) j, "net");
                                                        break;
                                                    case 20:
                                                        LiveStream.this.onAudioEncodeProfileChanged(i2);
                                                        break;
                                                }
                                                AVLog.logKibana(6, "LiveStream", strRelease, null);
                                                break;
                                        }
                                }
                                return;
                            }
                            LiveStream.this.mAudioEncoderInfo = str;
                            return;
                        }
                        LiveStream.this.mVideoEncoderInfo = str;
                        return;
                    }
                    LiveStream.this.addSeiField("max_sub_layers_minus1", Integer.valueOf(i2 - 1), -1, true, true);
                }
            });
        }
    }

    public void sendConnectResultWhenConnectFailed(int i, int i2, long j, String str) {
        if (this.mStreamLogService != null) {
            if (this.mFirstConnectAction) {
                this.mFirstConnectAction = false;
                sendSourceToLiveStreamEventTracker(1, i, i2, j, str);
            }
            sendResultToLiveStreamEventTracker(0, getCurrentRetryCount(), getStreamRetryCount());
            this.mStreamLogService.onRTMPConnectResult(this.mHasFirstConnected);
        }
    }

    public void onEncodeFormatChanged(int i, int i2, long j, String str) throws NumberFormatException {
        TEBundle tEBundle;
        if (i == 5) {
            if (i2 != 1 && i2 != 2) {
                if (i2 == 5) {
                    try {
                        int iIndexOf = str.indexOf(120);
                        int i3 = Integer.parseInt(str.substring(0, iIndexOf));
                        int i4 = Integer.parseInt(str.substring(iIndexOf + 1));
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Video encode size change to ");
                        sb.append(str);
                        AVLog.ioi("LiveStream", StringBuilderCache.release(sb));
                        TEBundle tEBundle2 = this.mEncodeStreamOpt;
                        if (tEBundle2 != null && this.mMediaEncodeStream != null) {
                            tEBundle2.setInt("video_width", i3);
                            this.mEncodeStreamOpt.setInt("video_height", i4);
                            this.mMediaEncodeStream.setParameter(this.mEncodeStreamOpt);
                        }
                        if (this.mRTMPTransport != null && (tEBundle = this.mTransportOpt) != null) {
                            tEBundle.setInt("video_width", i3);
                            this.mTransportOpt.setInt("video_height", i4);
                            this.mRTMPTransport.setParameter(this.mTransportOpt);
                        }
                        reportLiveCoreInfo(27, i3, i4);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "oencforcha1", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Video encode bitrate adjust from ");
                sb2.append(this.mAdjustBitrate);
                sb2.append(" to ");
                sb2.append(j);
                AVLog.ioi("LiveStream", StringBuilderCache.release(sb2));
                reportBitrateAdjust(i2, j, str);
                this.mAdjustBitrate = j;
                if (str.equals("rate-control")) {
                    this.mRcResultMetaVideoBitrate = this.mAdjustBitrate;
                }
                TEBundle tEBundle3 = this.mEncodeStreamOpt;
                if (tEBundle3 != null) {
                    tEBundle3.setLong("video_bitrate", this.mAdjustBitrate);
                }
            }
            reportLiveCoreInfo(16, i, i2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateRtcResolutionStats(int i, int i2, int i3, int i4, int i5) {
        this.mRtcWidth = i;
        this.mRtcHeight = i2;
        this.mRtcFps = i3;
        this.mRtcVideoMaxBw = i4;
        this.mRtcVideoMinBw = i5;
    }

    private void sendSourceToLiveStreamEventTracker(int i, int i2, int i3, long j, String str) {
        if (this.mLiveStreamEventTracker != null) {
            this.mLiveStreamEventTracker.createRtmpConnectBySource(new LiveStreamConnectResultEventSource(i, i2, i3, j, str));
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int addSeiField(String str, Object obj, int i, boolean z, boolean z2) {
        return addSeiField(str, obj, i, z, z2, 0);
    }

    private void uploadUpdateIpListMessage(String str, boolean z, boolean z2, List<String> list, List<String> list2) throws JSONException {
        int i;
        String string;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("event_key", "LiveCoreAPI");
            jSONObject.put("api", str);
            int i2 = 1;
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("update_ip_list", i);
            if (!z2) {
                i2 = 0;
            }
            jSONObject.put("sync_dns_request", i2);
            JSONObject jSONObject2 = new JSONObject();
            String string2 = "null";
            if (list == null) {
                string = "null";
            } else {
                string = list.toString();
            }
            jSONObject2.put("oldNodeProbeInfoList", string);
            if (list2 != null) {
                string2 = list2.toString();
            }
            jSONObject2.put("newNodeProbeInfoList", string2);
            jSONObject.put("value", jSONObject2);
            LiveStreamLogService liveStreamLogService = this.mStreamLogService;
            if (liveStreamLogService != null) {
                liveStreamLogService.uploadCustomizeLog(jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "upuiplime", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        VideoCapturer videoCapturer;
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo == null || ((c625770OZo.q != 1 && !c625770OZo.u) || (videoCapturer = c625770OZo.w) == null || !(videoCapturer instanceof C625880OZz))) {
            return -1;
        }
        return ((ExternalVideoCapturer) videoCapturer).pushVideoFrame(byteBuffer, i, i2, i3, TimeUtils.nanoTime() / 1000, TimeUtils.currentTimeMs());
    }

    public void onRtmpFailed(int i, int i2, long j, String str, String str2) {
        if (this.mStatus.get() != 8 && this.mEnalbeReconnect) {
            LiveStreamBuilder liveStreamBuilder = this.mLiveStreamBuilder;
            if (liveStreamBuilder == null) {
                return;
            }
            destroyEncodeStream(str2);
            QmiHandler.removeCallbacks2(this.mWorkThreadHandler, this.rtmpReconnectRunnable);
            this.mErrorCodeQuicDownGrade = i2;
            if (shouldReconnectWitchCurrentUrl(i, i2, j)) {
                AVLog.iow("LiveStream", "shouldReconnectWitchCurrentUrl");
                sendSourceToLiveStreamEventTracker(getConnectResultSource(), i, i2, j, str);
                if (liveStreamBuilder.getBackoffReconnect()) {
                    reconnectWithBackoff();
                    return;
                } else {
                    this.mWorkThreadHandler.postDelayed(this.rtmpReconnectRunnable, liveStreamBuilder.getRtmpReconnectIntervalSeconds() * 1000);
                    return;
                }
            }
            List<String> list = this.mUris;
            if (list != null) {
                boolean z = true;
                if (list.size() > 1 && enableUrlFallBack(i)) {
                    this.mUris.remove(0);
                    this.mUriReachable = -1;
                    this.mOptUrlReachable = -1;
                    this.mRtmpReConnectCounts = -1;
                    if (this.mDns == null && !this.mStrategyDnsOptOpen) {
                        z = false;
                    }
                    this.mDnsOptOpen = z;
                    this.mDnsOptHit = false;
                    this.mEvaluatorSymbol = "";
                    sendSourceToLiveStreamEventTracker(getConnectResultSource(), i, i2, j, str);
                    if (!liveStreamBuilder.getBackoffReconnect()) {
                        this.mWorkThreadHandler.postDelayed(this.rtmpReconnectRunnable, liveStreamBuilder.getRtmpReconnectIntervalSeconds() * 1000);
                    } else {
                        reconnectWithBackoff();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Switched to next url: ");
                    sb.append(getLiveStreamUrl());
                    AVLog.iow("LiveStream", StringBuilderCache.release(sb));
                    return;
                }
            }
            AVLog.ioe("LiveStream", "Rtmp connecting failed too many times");
            reportLiveCoreError(4, i2, new Exception("Rtmp connection fail"));
            doStop(str2);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Reconnect returned! mStatus: ");
        sb2.append(this.mStatus.get());
        sb2.append(" , mEnalbeReconnect : ");
        sb2.append(this.mEnalbeReconnect);
        AVLog.iow("LiveStream", StringBuilderCache.release(sb2));
    }

    public void vsyncEvent(VsyncModule vsyncModule, int i, int i2, long j, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Vsync event  arg1 ");
        sb.append(i);
        sb.append(" arg2 ");
        sb.append(i2);
        sb.append(" arg3 ");
        sb.append(j);
        sb.append(" msg ");
        sb.append(str);
        AVLog.iod("LiveStream", StringBuilderCache.release(sb));
        if (i != 100) {
            if (i == 101) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Timestamp exception(diff:");
                sb2.append(i2);
                sb2.append(") at track(");
                sb2.append(str);
                sb2.append(")");
                AVLog.logToIODevice2(5, "LiveStream", StringBuilderCache.release(sb2), (Throwable) null, 33, 10000);
                return;
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Timestamp exception(diff:");
        sb3.append(i2);
        sb3.append(") at track(");
        sb3.append(str);
        sb3.append(") with reset stream");
        AVLog.logToIODevice2(5, "LiveStream", StringBuilderCache.release(sb3), (Throwable) null, 34, 10000);
        vsyncModule.reset(str);
    }

    public LiveStream(LiveStreamBuilder liveStreamBuilder, Handler handler, Handler handler2, AudioDeviceModule audioDeviceModule, IVideoEffectProcessor iVideoEffectProcessor) {
        IFilterManager iFilterManager;
        LiveStreamBuilder liveStreamBuilder2;
        this.mAudioFrameConsumeThread = null;
        String str = "";
        this.mUploadLogInterval = 0L;
        this.mEanbleReportStallLog = 0;
        this.mRcVersion = 0;
        this.mRcBitrateStrategyVersion = 0;
        this.mRcFpsStrategyVersion = 0;
        this.mRcPreference = 0;
        this.mAnchorValue = 0;
        this.mRcBitrateEntrance = 0;
        this.mRcBitrateEnablePsnr = 0;
        this.mRcBitrateAdjustFrequency = -1;
        this.mRcFpsEntrance = 0;
        this.mRcFpsAdjustFrequency = -1;
        this.mRcFpsDetectFrequency = 0;
        this.mEnableRtmpConnectRedirect = false;
        this.mRtmpConnectRedirectCount = 0;
        this.mEnableRtmpSendRedirect = false;
        this.mRtmpSendRedirectCount = 0;
        this.mClarityRatingVersion = 0;
        this.mNetworkRatingVersion = 0;
        this.mRcInteractBrMinBps = 400000;
        this.mFluencyRatingVersion = 0;
        this.mRcTargetMaxFps = 30;
        this.mPerformanceRatingVersion = 0;
        this.mABRVersion = 0;
        this.mCurrentResolutionLevel = 3;
        this.mABRUpgradeLevelLimit = 1;
        this.mABRDowngradeLevelLimit = 1;
        this.mABRSwitchUpperThreshold = 3;
        this.mABRSwitchLowerThreshold = 2;
        this.mABRSmoothWindowSize = 5;
        this.mABRLevelSwitchInterval = 10;
        this.mABRExternalLevelInstantApply = -1;
        this.mABRScene = 0;
        this.mABRCloseOnlineCostStrategy = 0;
        this.mABRInitialLevel = 0;
        this.mABRMinLevel = -1;
        this.mABRMaxLevel = -1;
        this.mBwCoordinatorVer = 0;
        this.mEnableFixConnecFailCDNIP = true;
        this.effectProcessor = iVideoEffectProcessor;
        this.mLiveStreamBuilder = liveStreamBuilder;
        MediaEngineFactory mediaEngineFactoryCreate = MediaEngineFactory.create();
        this.mMediaEngineFactory = mediaEngineFactoryCreate;
        mediaEngineFactoryCreate.setStatisticsType(this.mLiveStreamBuilder.getStatisticsType());
        this.videoFrameDispatcher.setBuilder(liveStreamBuilder);
        Transport.ResetSeiMgr();
        Transport.EnableVideoFrameStatistics(true);
        Transport.SetSeiSourceAble(false);
        SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread("LSDataNotifyThread");
        this.dataNotifyThread = safeHandlerThreadLockThread;
        ThreadMethodProxy.start(safeHandlerThreadLockThread);
        SafeHandlerThread safeHandlerThreadLockThread2 = SafeHandlerThreadPoolExecutor.lockThread("LSMiscThread");
        this.miscThread = safeHandlerThreadLockThread2;
        ThreadMethodProxy.setPriority(safeHandlerThreadLockThread2, 1);
        ThreadMethodProxy.start(this.miscThread);
        this.mAudioDeviceModule = audioDeviceModule;
        this.mUserMetadata = new HashMap<>();
        this.mPublishPlanarRender = liveStreamBuilder.getPushBase().publishPlanarRender;
        this.mEnableAbortRequest = liveStreamBuilder.getPushBase().enableAbortRequest;
        this.mBpsFpsUpdater = new LiveStreamBpsFpsUpdater(liveStreamBuilder);
        this.mOptimizedRemoveTrack = liveStreamBuilder.getPushBase().optimizedRemoveTrack;
        this.mEnableFixConnecFailCDNIP = liveStreamBuilder.getPushBase().enableFixConnecFailCDNIP;
        this.mRcVersion = liveStreamBuilder.getPushBase().rateControlConfig.LJJIIJZLJL();
        this.mRcBitrateStrategyVersion = liveStreamBuilder.getPushBase().rateControlConfig.LJJ();
        this.mRcFpsStrategyVersion = liveStreamBuilder.getPushBase().rateControlConfig.LJJIII();
        this.mRcPreference = liveStreamBuilder.getPushBase().rateControlConfig.LJJIIJ();
        this.mAnchorValue = liveStreamBuilder.getPushBase().rateControlConfig.LJIILIIL();
        this.mRcBitrateEntrance = liveStreamBuilder.getPushBase().rateControlConfig.LJIL();
        this.mRcBitrateEnablePsnr = liveStreamBuilder.getPushBase().rateControlConfig.LJIJJLI();
        this.mRcBitrateAdjustFrequency = liveStreamBuilder.getPushBase().rateControlConfig.LJIJJ();
        this.mRcFpsEntrance = liveStreamBuilder.getPushBase().rateControlConfig.LJJII();
        this.mRcFpsAdjustFrequency = liveStreamBuilder.getPushBase().rateControlConfig.LJJI();
        this.mRcFpsDetectFrequency = liveStreamBuilder.getPushBase().rateControlConfig.LJJIFFI();
        this.mNetworkRatingVersion = liveStreamBuilder.getPushBase().rateControlConfig.LJIJ();
        this.mClarityRatingVersion = liveStreamBuilder.getPushBase().rateControlConfig.LJIILL();
        this.mPerformanceRatingVersion = liveStreamBuilder.getPushBase().rateControlConfig.LJIJI();
        this.mFluencyRatingVersion = liveStreamBuilder.getPushBase().rateControlConfig.LJIILLIIL();
        this.mRcTargetMaxFps = liveStreamBuilder.getPushBase().rateControlConfig.LJJIIZ();
        this.mRcInteractBrMinBps = liveStreamBuilder.getPushBase().rateControlConfig.LJIIZILJ();
        this.mEnableAddSeiListener = liveStreamBuilder.getPushBase().enableAddSeiListener;
        this.mEnableRtmpConnectRedirect = liveStreamBuilder.getPushBase().enableRtmpConnectRedirect;
        this.mRtmpConnectRedirectCount = liveStreamBuilder.getPushBase().rtmpConnectRedirectCount;
        this.mEnableRtmpSendRedirect = liveStreamBuilder.getPushBase().enableRtmpSendRedirect;
        this.mRtmpSendRedirectCount = liveStreamBuilder.getPushBase().rtmpSendRedirectCount;
        this.mABRVersion = liveStreamBuilder.getPushBase().rateControlConfig.LJIIL();
        this.mCurrentResolutionLevel = liveStreamBuilder.getPushBase().rateControlConfig.LIZLLL();
        this.mABRUpgradeLevelLimit = liveStreamBuilder.getPushBase().rateControlConfig.LJIIJJI();
        this.mABRDowngradeLevelLimit = liveStreamBuilder.getPushBase().rateControlConfig.LIZIZ();
        this.mABRSwitchUpperThreshold = liveStreamBuilder.getPushBase().rateControlConfig.LJIIJ();
        this.mABRSwitchLowerThreshold = liveStreamBuilder.getPushBase().rateControlConfig.LJIIIZ();
        this.mABRSmoothWindowSize = liveStreamBuilder.getPushBase().rateControlConfig.LJIIIIZZ();
        this.mABRLevelSwitchInterval = liveStreamBuilder.getPushBase().rateControlConfig.LJ();
        this.mABRCloseOnlineCostStrategy = liveStreamBuilder.getPushBase().rateControlConfig.LIZ();
        this.mABRInitialLevel = liveStreamBuilder.getPushBase().rateControlConfig.LIZLLL();
        this.mABRMinLevel = liveStreamBuilder.getPushBase().rateControlConfig.LJI();
        this.mABRMaxLevel = liveStreamBuilder.getPushBase().rateControlConfig.LJFF();
        this.mABRScene = liveStreamBuilder.getPushBase().rateControlConfig.LJII();
        this.mABRExternalLevelInstantApply = liveStreamBuilder.getPushBase().rateControlConfig.LIZJ();
        if (this.mABRVersion > 0) {
            this.mBRTable = liveStreamBuilder.getPushBase().brTable;
        }
        this.mBwCoordinatorVer = liveStreamBuilder.getPushBase().rateControlConfig.LJIILJJIL();
        if (handler != null) {
            this.mWorkThreadHandler = handler;
            AVLog.w("LiveStream", " Using extern thread as workThread");
        } else {
            SafeHandlerThread safeHandlerThreadLockThread3 = SafeHandlerThreadPoolExecutor.lockThread("LSWorkThread");
            this.workThread = safeHandlerThreadLockThread3;
            ThreadMethodProxy.start(safeHandlerThreadLockThread3);
            this.mWorkThreadHandler = this.workThread.getHandler();
        }
        this.mVideoCaptureHandler = handler2;
        if (liveStreamBuilder.getPushBase().enableCaptureListener) {
            this.mCaptureMonitor = new C625990OaA(this.mWorkThreadHandler, liveStreamBuilder.getEnableExternalCamera(), new InterfaceC625670OZe() { // from class: com.ss.avframework.livestreamv2.LiveStream.1
                @Override // X.InterfaceC625670OZe
                public void onAudioCaptureChanged(ArrayList<Bundle> arrayList) {
                    ILiveStream.ILiveStreamCaptureListener iLiveStreamCaptureListener = LiveStream.this.mCaptureListener;
                    if (iLiveStreamCaptureListener != null) {
                        iLiveStreamCaptureListener.onAudioCaptureChanged(arrayList);
                    }
                }

                @Override // X.InterfaceC625670OZe
                public void onVideoCaptureChanged(ArrayList<Bundle> arrayList) {
                    ILiveStream.ILiveStreamCaptureListener iLiveStreamCaptureListener = LiveStream.this.mCaptureListener;
                    if (iLiveStreamCaptureListener != null) {
                        iLiveStreamCaptureListener.onVideoCaptureChanged(arrayList);
                    }
                }
            });
        }
        if (handler2 != null) {
            try {
                if (ThreadMethodProxy.getLooperThread(handler2.getLooper()).getName().equals("LiveCoreWorkThread")) {
                    AVLog.logKibana(6, "LiveStream", "Why work thread be used as video capture thread? ", new Throwable());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.liv5", "<i", "java/lang/Exception", ProfileManager.VERSION);
                AVLog.logKibana(6, "LiveStream", "exception occurs when get mVideoCaptureHandler's thread name", e);
            }
        }
        this.mDataNotifyThreadHandler = this.dataNotifyThread.getHandler();
        this.mMiscThreadHandler = this.miscThread.getHandler();
        if (this.mLiveStreamBuilder.getPushBase().enableOptimizeAudioMicObserver) {
            SafeHandlerThread safeHandlerThreadLockThread4 = SafeHandlerThreadPoolExecutor.lockThread("LAudioFrameConsumeThread");
            this.mAudioFrameConsumeThread = safeHandlerThreadLockThread4;
            ThreadMethodProxy.setPriority(safeHandlerThreadLockThread4, 5);
            ThreadMethodProxy.start(this.mAudioFrameConsumeThread);
            this.mAudioFrameConsumeThreadHandler = this.mAudioFrameConsumeThread.getHandler();
        } else {
            this.mAudioFrameConsumeThreadHandler = null;
        }
        this.mRtmpRedirectStatus = new AtomicInteger(0);
        this.mStatus = new AtomicInteger(1);
        adjustParameters(this.mLiveStreamBuilder);
        this.mRtmpReConnectCounts = 0;
        this.mUploadLogInterval = liveStreamBuilder.getUploadLogInterval();
        if (liveStreamBuilder.isUseShareRecorder()) {
            this.mRecorderManager = new RecorderManager(this.mLiveStreamBuilder, this.mMediaEngineFactory, new SharedEncoderRecorder(new WeakReference(this)));
        } else {
            this.mRecorderManager = new RecorderManager(this.mLiveStreamBuilder, this.mMediaEngineFactory);
        }
        if (liveStreamBuilder.getEnableExternalCamera()) {
            this.mExternalCameraController = new C0OZJ();
        }
        this.mInputAudioStreams = new ArrayList<>();
        this.mInputVideoStreams = new ArrayList<>();
        this.mOriginAudioStreamDescription = new AudioMixer.AudioMixerDescription();
        this.mOriginVideoStreamDescription = new VideoMixer.VideoMixerDescription();
        if (this.mAudioFrameAvailableSink == null) {
            this.mAudioFrameAvailableSink = new AudioFrameAvailableSink(this.mWorkThreadHandler, this.mAudioFrameConsumeThreadHandler, this.mAudioDeviceModule, this.mLiveStreamBuilder.getPushBase().enableOptimizeAudioMicObserver);
        }
        if (!this.mLiveStreamBuilder.hasEffectProcessor() && iVideoEffectProcessor == null && !this.mLiveStreamBuilder.hasBmfAlgorithms()) {
            this.mFilterManager = FilterManager.createDummy();
        } else {
            this.mFilterManager = FilterManager.create(this.mLiveStreamBuilder, handler2, iVideoEffectProcessor, audioDeviceModule, (Callable<IInputAudioStream>) new Callable() { // from class: X.0OYh
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return this.a.createInputAudioStream();
                }
            });
            if (this.videoFrameDispatcher.isEnabled()) {
                ((FilterManager) this.mFilterManager).setOnFrameProcessedListener(new FilterManager.OnFrameProcessedListener() { // from class: X.0OYm
                    @Override // com.ss.avframework.livestreamv2.filter.FilterManager.OnFrameProcessedListener
                    public final void onFrameProcessedListener(VideoFrame videoFrame) {
                        this.LIZ.lambda$new$0(videoFrame);
                    }
                });
            }
            this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OYr
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$new$1();
                }
            });
            IFilterManager iFilterManager2 = this.mFilterManager;
            if (iFilterManager2 instanceof FilterManager) {
                FilterManager filterManager = (FilterManager) iFilterManager2;
                filterManager.setEnableVpassEnableFindContour(liveStreamBuilder.isEnableFindContour());
                filterManager.setEnableThreeBuffer(liveStreamBuilder.isEnableThreeBuffer());
                filterManager.setEnableAlgorithmSyncer(liveStreamBuilder.isEnableAlgorithmSyncer());
                filterManager.setEnableDropFrameWhenNoBuffer(liveStreamBuilder.isEnableDropFrameWhenNoBuffer());
                filterManager.setEffectLogLevel(liveStreamBuilder.getEffectLogLevel());
                filterManager.setEnableOesTo2DAsync(liveStreamBuilder.getNeedOesTo2D());
            }
        }
        IFilterManager iFilterManager3 = this.mFilterManager;
        if (iFilterManager3 instanceof FilterManager) {
            ((FilterManager) iFilterManager3).setCatchMediaTaskMax(this.mLiveStreamBuilder.getPushBase().catchMediaTaskMax);
        }
        AVLog.iod("LiveStream", "FilterManager " + this.mFilterManager + " is enable " + this.mFilterManager.isEnable() + " is valid " + this.mFilterManager.isValid());
        try {
            if (((Boolean) JsonUtils.valueForKeyPath(this.mLiveStreamBuilder.mSdkParams, "Switch/fixParseSeiStringCrash")).booleanValue()) {
                EffectWrapper.AlgorithmResult.fixParseSeiStringCrash = true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.liv5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            Integer num = (Integer) JsonUtils.valueForKeyPath(this.mLiveStreamBuilder.mSdkParams, "Switch/fixVideoMixerCrash");
            if (num != null) {
                VideoMixer.nativeFixVideoMixerCrash(num.intValue());
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.av.liv2.liv5", "<i", "java/lang/Throwable", ProfileManager.VERSION);
        }
        boolean z = liveStreamBuilder.getPushBase().enableKaraokFilterCpp;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("useKaraokFilterCpp is");
        sb.append(z);
        AVLog.e("LiveStream", StringBuilderCache.release(sb));
        Context context = this.mLiveStreamBuilder.getContext();
        Handler handler3 = this.mWorkThreadHandler;
        AudioDeviceModule audioDeviceModule2 = this.mAudioDeviceModule;
        if (this.mFilterManager.isValid()) {
            iFilterManager = this.mFilterManager;
        } else {
            iFilterManager = null;
        }
        IAudioFilterManager iAudioFilterManagerCreate = IAudioFilterManager.create(context, handler3, audioDeviceModule2, liveStreamBuilder, iFilterManager, z);
        this.mAudioFilterManager = iAudioFilterManagerCreate;
        if (this.mAudioDeviceModule != null && !iAudioFilterManagerCreate.isDummy() && !z) {
            this.mAudioDeviceModule.setAudioProcessor(this.mAudioFilterManager);
        }
        AudioDeviceModule audioDeviceModule3 = this.mAudioDeviceModule;
        if (audioDeviceModule3 != null) {
            audioDeviceModule3.enableCalculateAudioLoudness(liveStreamBuilder.isEnableCalculateAudioLoudness());
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enableCalculateAudioLoudness enable: ");
            sb2.append(liveStreamBuilder.isEnableCalculateAudioLoudness());
            AVLog.iod("LiveStream", StringBuilderCache.release(sb2));
        }
        this.rtmpReconnectRunnable = new Runnable() { // from class: X.0OYs
            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                this.a.lambda$new$2();
            }
        };
        LiveStreamBuilder liveStreamBuilder3 = this.mLiveStreamBuilder;
        if (liveStreamBuilder3 != null && liveStreamBuilder3.getPushStallStatistics() && (liveStreamBuilder2 = this.mLiveStreamBuilder) != null && liveStreamBuilder2.getPushStallConfigParams() != null) {
            this.mEanbleReportStallLog = 1;
            LiveStreamLogService liveStreamLogService = this.mStreamLogService;
            if (liveStreamLogService != null) {
                liveStreamLogService.setReportStallLog(1);
            }
            C625520OYp pushStallConfigParams = this.mLiveStreamBuilder.getPushStallConfigParams();
            TEBundle tEBundle = new TEBundle();
            tEBundle.setLong("audio_threshold", pushStallConfigParams.LIZ());
            tEBundle.setLong("video_threshold", pushStallConfigParams.LIZIZ());
            this.mPushStreamStallRecorder = new PushStreamStallRecorder(tEBundle, new PushStreamStallRecorder.Listener() { // from class: com.ss.avframework.livestreamv2.LiveStream.2
                @Override // com.ss.avframework.transport.PushStreamStallRecorder.Listener
                public void onMessage(int i, int i2, long j, String str2) {
                    LiveStream.this.onTransportEvent(i, i2, j, str2);
                }
            });
            String[] strArr = {"", "LC", "HE", "HEv2"};
            int audioProfile = this.mLiveStreamBuilder.getAudioProfile();
            if (audioProfile >= 0 && audioProfile <= 3) {
                str = strArr[this.mLiveStreamBuilder.getAudioProfile()];
            }
            this.mPushStreamStallRecorder.setAudioProfile(str);
        }
        if (this.mABRVersion > 0 && this.mLiveStreamBuilder != null) {
            this.mABRManager = new ABRManager(new ABRManager.Listener() { // from class: com.ss.avframework.livestreamv2.LiveStream.3
                @Override // com.ss.avframework.transport.ABRManager.Listener
                public void onMessage(int i, int i2, long j, String str2) {
                    LiveStream.this.onTransportEvent(i, i2, j, str2);
                }
            });
            LiveStreamBuilder liveStreamBuilder4 = this.mLiveStreamBuilder;
            JSONObject jSONObject = liveStreamBuilder4.mSdkParams;
            int videoWidth = liveStreamBuilder4.getVideoWidth();
            int videoHeight = this.mLiveStreamBuilder.getVideoHeight();
            if (jSONObject != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("mABRManager.setParameter ");
                sb3.append(jSONObject);
                sb3.append(" enc_w : ");
                sb3.append(videoWidth);
                sb3.append(" enc_h ");
                sb3.append(videoHeight);
                AVLog.ioi("LiveStream", StringBuilderCache.release(sb3));
                this.mABRManager.setParameter(videoWidth, videoHeight, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
        }
        if (this.mBwCoordinatorVer > 0 && this.mLiveStreamBuilder != null) {
            this.mBwCoordinator = new BandwidthCoordinator(new BandwidthCoordinator.Listener() { // from class: com.ss.avframework.livestreamv2.LiveStream.4
                @Override // com.ss.avframework.transport.BandwidthCoordinator.Listener
                public void onMessage(int i, int i2, long j, String str2) {
                    LiveStream.this.onTransportEvent(i, i2, j, str2);
                }
            });
            JSONObject jSONObject2 = this.mLiveStreamBuilder.mSdkParams;
            if (jSONObject2 != null) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("BandwidthCoordinator.setParameter ");
                sb4.append(jSONObject2);
                AVLog.ioi("LiveStream", StringBuilderCache.release(sb4));
                this.mBwCoordinator.setParameter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
        }
        this.mLiveStreamEventTracker = new LiveStreamEventTracker();
        initSITICalculator();
        this.mAudioDecodeFrameSink = new AudioDecodeFrameSink();
        LiveStreamBuilder liveStreamBuilder5 = this.mLiveStreamBuilder;
        if (liveStreamBuilder5 != null && liveStreamBuilder5.getPushBase().nodeProbeFixIspIssue) {
            NetworkUtils networkUtils = new NetworkUtils(this.mLiveStreamBuilder.getContext());
            this.mNetworkUtils = networkUtils;
            networkUtils.startNetworkMonitoring();
        }
        LiveStreamBuilder liveStreamBuilder6 = this.mLiveStreamBuilder;
        if (liveStreamBuilder6 != null && liveStreamBuilder6.getPushBase().autoRepushConfig != null) {
            JSONObject jSONObject3 = this.mLiveStreamBuilder.getPushBase().autoRepushConfig;
            if (!jSONObject3.isNull("enable")) {
                try {
                    if (JSONObjectProtectorUtils.getBoolean(jSONObject3, "enable")) {
                        initAutoRepushManager(JSONObjectProtectorUtils.getJSONObject(jSONObject3, "detectParams"));
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.av.liv2.liv5", "<i", "org/json/JSONException", ProfileManager.VERSION);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("initFpsDetector error. e:");
                    sb5.append(e2);
                    AVLog.ioe("LiveStream", StringBuilderCache.release(sb5));
                }
            }
        }
    }

    @Override // com.ss.avframework.engine.Transport.EventObserver
    public void onTransportSeiEventCompose(final long j, final String str, final Object obj, final int i, final boolean z, final boolean z2) {
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.LiveStream.20
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ILiveStream.ILiveStreamAddSeiListener iLiveStreamAddSeiListener = LiveStream.this.mAddSeiListener;
                if (iLiveStreamAddSeiListener != null) {
                    iLiveStreamAddSeiListener.onAddSei(0, 1, j, str, obj, i, z, z2, 0);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateLiveResolutionStats(int i, int i2, int i3, int i4, int i5, int i6) {
        this.mLiveWidth = i;
        this.mLiveHeight = i2;
        this.mLiveFps = i3;
        this.mLiveVideoMaxBw = i4;
        this.mLiveVideoMinBw = i5;
        this.mLiveAudioMinBw = i6;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        AudioCapturer audioCapturer = this.mAudioCapture;
        if (audioCapturer != null && (audioCapturer instanceof AudioCapturerExternal)) {
            return ((AudioCapturerExternal) audioCapturer).pushAudioFrame(byteBuffer, i, i2, i3, i4, j);
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int addSeiField(final String str, final Object obj, final int i, final boolean z, final boolean z2, final int i2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mLastAddSeiStatTime == 0) {
            this.mLastAddSeiStatTime = jCurrentTimeMillis;
        }
        if (jCurrentTimeMillis - this.mLastAddSeiStatTime > 30000) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("addSeiField is called ");
            sb.append(this.mAddSeiCount);
            sb.append(" times in last 30s.");
            AVLog.ioi("LiveStream", StringBuilderCache.release(sb));
            this.mLastAddSeiStatTime = jCurrentTimeMillis;
            this.mAddSeiCount = 0;
        }
        this.mAddSeiCount++;
        if (this.mRTMPTransport == null) {
            return -1;
        }
        checkIfChangeSource(str, obj);
        final int[] iArr = {0};
        final String str2 = this.mVideoEncodeVsyncName;
        this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OYj
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$addSeiField$18(z, str2, iArr, str, obj, i, z2, i2);
            }
        });
        return iArr[0];
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j) {
        return pushVideoFrame(i, z, i2, i3, i4, fArr, j, null);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2, int i3, long j) {
        VideoCapturer videoCapturer;
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo == null || ((c625770OZo.q != 1 && !c625770OZo.u) || (videoCapturer = c625770OZo.w) == null || !(videoCapturer instanceof C625880OZz))) {
            return -1;
        }
        return ((ExternalVideoCapturer) videoCapturer).pushVideoFrame(byteBuffer, byteBuffer2, byteBuffer3, i, i2, i3, TimeUtils.nanoTime() / 1000, TimeUtils.currentTimeMs());
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Bundle bundle) {
        return pushVideoFrame(i, z, i2, i3, i4, fArr, j, bundle, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$addSeiField$18(boolean z, String str, int[] iArr, String str2, Object obj, int i, boolean z2, int i2) {
        ILiveStream.ILiveStreamAddSeiListener iLiveStreamAddSeiListener;
        long jLastTimeMills;
        ILiveStream.ILiveStreamAddSeiListener iLiveStreamAddSeiListener2;
        VsyncModule vsyncModule;
        MediaEncodeStream mediaEncodeStream;
        Transport transport = this.mRTMPTransport;
        if (transport != null) {
            VideoTrack videoTrack = this.mVideoTrack;
            long j = 0;
            if (!z && videoTrack != null && (vsyncModule = transport.getVsyncModule()) != null && str != null) {
                jLastTimeMills = vsyncModule.lastTimeMills(str);
                if (this.mEnableAddSeiListener && jLastTimeMills == 0) {
                    if (this.mUpdateVideoEncodeTrackIdCount % 10 == 0 && (mediaEncodeStream = this.mMediaEncodeStream) != null) {
                        String videoEncodeTrackId = mediaEncodeStream.getVideoEncodeTrackId();
                        if (!videoEncodeTrackId.equals(this.mVideoEncodeVsyncName)) {
                            this.mVideoEncodeVsyncName = videoEncodeTrackId;
                        }
                    }
                    this.mUpdateVideoEncodeTrackIdCount++;
                }
            } else {
                jLastTimeMills = 0;
            }
            if (this.mEnableAddSeiListener && z) {
                j = this.mKeyFrameOnlyIndex + 1;
                this.mKeyFrameOnlyIndex = j;
            }
            iArr[0] = transport.addSeiField(str2, obj, i, jLastTimeMills, z, z2, i2, j);
            if (this.mEnableAddSeiListener && (iLiveStreamAddSeiListener2 = this.mAddSeiListener) != null && !z) {
                iLiveStreamAddSeiListener2.onAddSei(0, 0, jLastTimeMills - this.mVideoSeiPtsBaseTime, str2, obj, i, z, z2, i2);
                return;
            }
            return;
        }
        iArr[0] = -2;
        if (!this.mEnableAddSeiListener || (iLiveStreamAddSeiListener = this.mAddSeiListener) == null) {
            return;
        }
        iLiveStreamAddSeiListener.onAddSei(-2, 0, 0L, str2, obj, i, z, z2, i2);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Bundle bundle, Map<String, Object> map) {
        VideoCapturer videoCapturer;
        C625770OZo c625770OZo = this.mVideoCapturer;
        if (c625770OZo != null) {
            if ((c625770OZo.q != 1 && !c625770OZo.u) || (videoCapturer = c625770OZo.w) == null || !(videoCapturer instanceof C625880OZz)) {
                return -1;
            }
            return ((C625880OZz) videoCapturer).LJI(i, z, i2, i3, i4, fArr, TimeUtils.nanoTime() / 1000, bundle, TimeUtils.currentTimeMs(), map);
        }
        return -1;
    }
}
