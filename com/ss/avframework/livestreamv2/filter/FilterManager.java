package com.ss.avframework.livestreamv2.filter;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.view.OrientationEventListener;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.GlTextureFrameBuffer;
import com.ss.avframework.buffer.RoiInfo;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.effect.AudioDrivePicture;
import com.ss.avframework.effect.EffectImageInfo;
import com.ss.avframework.effect.EffectWrapper;
import com.ss.avframework.effect.ExternalEffectBridge;
import com.ss.avframework.effect.IAudioStrangeVoice;
import com.ss.avframework.effect.IExternalEffectProcessor;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.AudioTrack;
import com.ss.avframework.engine.MediaEngineFactory;
import com.ss.avframework.engine.VideoProcessor;
import com.ss.avframework.livestreamv2.AudioFrameAvailableSink;
import com.ss.avframework.livestreamv2.IInputAudioStream;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.filter.FilterManager;
import com.ss.avframework.livestreamv2.filter.FilterVideoBufferPool;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.filter.VideoCatcher;
import com.ss.avframework.livestreamv2.filter.bmf.BmfColorHistFilter;
import com.ss.avframework.livestreamv2.filter.bmf.BmfNoiseEvaluateFilter;
import com.ss.avframework.livestreamv2.filter.bmf.BmfVQScoreFilter;
import com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter;
import com.ss.avframework.livestreamv2.utils.ImageLoadUtils;
import com.ss.avframework.livestreamv2.utils.TimerTaskUtils;
import com.ss.avframework.livestreamv2.utils.VideoDumpProxy;
import com.ss.avframework.livestreamv2.utils.ZlibCompressUtils;
import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.YuvConverter;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.ScopeMonitor;
import com.ss.avframework.utils.ThreadUtils;
import com.ss.avframework.utils.TimeUtils;
import java.lang.ref.WeakReference;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class FilterManager extends VideoProcessor implements IFilterManager, ILiveStream.IAudioFrameAvailableListener, TextureBufferImpl.ToI420Interface, VideoCatcher.VideoCatcherCallback, VideoAnalysisCallback {
    public int catchMediaTaskMax;
    public long effectAlgorithmRequirment;
    public long effectAlgorithmRequirmentParams;
    public AudioDeviceModule mAdm;
    public AlgorithmProcessor mAlgorithmProcessor;
    public AudioDrivePicture mAudioDrivePicture;
    public Object mAudioEffectLock;
    public AudioFrameAvailableSink mAudioFrameAvailableSink;
    public boolean mAudioGraphStickerIsEnable;
    public boolean mAudioRecognizing;
    public IInputAudioStream mAudioStreamObserver;
    public boolean mBgModeLastFrameUseProcessedFrame;
    public int mBlackFrameBlockSize;
    public int mBlackFrameCountAfterEffect;
    public int mBlackFrameCountBeforeEffect;
    public int mBlackFrameCounter;
    public int mBlackFrameDetectResult;
    public int mBlackFrameDetectThreshold;
    public BmfFilterManager mBmfMgr;
    public final FilterVideoBufferPool mBufferPool;
    public final int mBufferPoolMaxSize;
    public ILiveStream.CatchMediaDataCallback mCatchVideoCallback;
    public int mCatchVideoFrameCount;
    public int mCatchVideoFrameInterval;
    public final ArrayList<CatchVideoTask> mCatchVideoTasks;
    public final Context mContext;
    public IFilterManager.ContourDataCallBack mContourDataCallBack;
    public int mContourDataSendInterval;
    public String mContourInfoInteractId;
    public final FilterVideoBufferPool mCropBufferPool;
    public int mCurrentOut2dTex;
    public IVideoEffectProcessor mEffect;
    public long mEffectAudioTimestampMs;
    public float mEffectAudioVolume;
    public VideoCatcher mEffectFrameCatcher;
    public List<EffectTrack> mEffectTrackList;
    public boolean mEnableAudioDriverPictureV2;
    public boolean mEnableDropFrameWhenNoBuffer;
    public boolean mEnableFindContour;
    public boolean mEnableFixEffectAudioIssue;
    public boolean mEnableOesTo2DAsync;
    public boolean mEnableOptimizeAudioMicObserver;
    public boolean mEnableSeiProcessor;
    public boolean mEnableThreeBuffer;
    public boolean mEnableVideoBlackFrameCheck;
    public boolean mEnabled;
    public boolean mEnalbeAudioGraphSticker;
    public IFilterManager.ErrorListener mErrorListener;
    public long mExtrDataFlags;
    public int mExtraDataGop;
    public IFilterManager.FindContourListener mFindContourListener;
    public boolean mForceOutput2DTex;
    public boolean mForceSticker;
    public GLThread mGLThread;
    public Handler mHandler;
    public int mHeight;
    public IKaraokFilterForAudioEffect mKaraokFilter;
    public boolean mKeepVideoCatcherAlive;
    public long mLastCatchTimestamp;
    public FilterVideoBufferPool.Recycle mLastRecycle;
    public IVideoEffectProcessor.EffectMsgListener mMsgListener;
    public int mNoBufferCount;
    public int mNoExtraSendFrameCounts;
    public GlRenderDrawer mOffscreenDraw;
    public int mOrientation;
    public AlbumOrientationEventListener mOrientationListener;
    public long mOriginAudioRenderQuirks;
    public VideoCatcher mOriginFrameCatcher;
    public FilterVideoBufferPool.Recycle mOut2DTexRecycle;
    public ILiveStream.CatchPicCallback mPicCallback;
    public int mProcessErrorCount;
    public final int mProcessType;
    public VideoFrame.TextureBuffer mProcessedBuffer;
    public final VideoDumpProxy.RawVideoDumperProxy[] mRawVideoDumpers;
    public boolean mRecognizeIsEnable;
    public boolean mReleased;
    public boolean mRoiEnabled;
    public int mRoiSwitch;
    public IFilterManager.SEIPayloadListener mSEIPayloadListener;
    public int mSeiProcessorInterval;
    public boolean mSeiProcessorSendRoi;
    public int mSendContourInfoType;
    public boolean mShouldCatch;
    public boolean mShowRoiRegion;
    public boolean mSkipAllVideoProcess;
    public boolean mStretchRoi;
    public FilterVideoBufferPool.Recycle mTextureFrameBufferRecycle;
    public boolean mUseAudioGraphStickerOutput;
    public boolean mUseExternalEffect;
    public VideoAnalysis mVideoAnalysis;
    public VideoAnalysisCallback mVideoAnalysisCallback;
    public int mVideoAnalysisCycle;
    public int mVideoAnalysisSitiMaxFrameArea;
    public boolean mVpassEnableFindContour;
    public int mVqscoreSwitch;
    public int mWidth;
    public Handler mWorkHandler;
    public Handler mYuvConvertHandler;
    public GLThread mYuvConvertThread;
    public YuvConverter mYuvConverter;
    public int mYuvHeight;
    public int[] mYuvTexs;
    public int mYuvWidth;
    public OnFrameProcessedListener onProcessedListener;

    public interface OnFrameProcessedListener {
        void onFrameProcessedListener(VideoFrame videoFrame);
    }

    private void CheckStatusAndRegisterAudioConsume() {
    }

    private void DeCheckStatusAndRegisterAudioConsume() {
    }

    private void dumpOriginFrame(VideoFrame.Buffer buffer) {
    }

    private String getCallInfo(Object... objArr) {
        return "";
    }

    private void onVideoDumpTextureFrame(VideoDumpProxy.RawVideoDumperProxy rawVideoDumperProxy, int i, boolean z, int i2, int i3, int i4, float[] fArr, String str) {
    }

    private void showRoiRegion(RoiInfo roiInfo, int i, int i2) {
    }

    public void releaseRawVideoDumpers() {
    }

    public void setDumpFrameParams(JSONObject jSONObject) {
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int startEffectAudio() {
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int stopEffectAudio() {
        return -1;
    }

    public AudioDrivePicture getAudioDrivePicture() {
        return this.mAudioDrivePicture;
    }

    public int getBlackFrameDetectResult() {
        return this.mBlackFrameDetectResult;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public BmfFilterManager getBmfFilterManager() {
        return this.mBmfMgr;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public float getEffectAudioVolume() {
        return this.mEffectAudioVolume;
    }

    public VideoFrame.TextureBuffer getProcessedBuffer() {
        return this.mProcessedBuffer;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public IVideoEffectProcessor getVideoEffectProcessor() {
        return this.mEffect;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public boolean isEnable() {
        return this.mEnabled;
    }

    public boolean isEnableVideoBlackFrameCheck() {
        return this.mEnableVideoBlackFrameCheck;
    }

    public static IFilterManager createDummy() {
        return new IFilterManager() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.1
            public BmfFilterManager dummy;

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void SetAudioFrameAvailableSink(Handler handler, AudioFrameAvailableSink audioFrameAvailableSink, boolean z) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerAppendNodes(String[] strArr, int i) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2, boolean z, boolean z2, boolean z3, boolean z4) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerAppendNodesWithTags(String[] strArr, int i, String[] strArr2, boolean z, boolean z2, boolean z3, boolean z4, float f, float f2) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerCheckNodeExclusion(String str, String str2, int[] iArr) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerExclusionCompare(String str, String str2, String str3, int[] iArr) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerReloadNodes(String[] strArr, int i) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerReloadNodesWithTags(String[] strArr, int i, String[] strArr2) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerRemoveNodes(String[] strArr, int i) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerReplaceNodesWithTags(String[] strArr, int i, String[] strArr2, int i2, String[] strArr3) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerSetMode(int i, int i2) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerSetNodes(String[] strArr, int i) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerSetNodesWithTags(String[] strArr, int i, String[] strArr2) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerSetNodesWithTags(String[] strArr, int i, String[] strArr2, boolean z, boolean z2, boolean z3, boolean z4) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerUpdateMultipleNodes(int i, String[] strArr, String[] strArr2, float[] fArr) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int composerUpdateNode(String str, String str2, float f) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public IAudioStrangeVoice createAudioStrangeVoice(AudioDeviceModule.AudioRenderSink audioRenderSink, int i, int i2) {
                return null;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public IEffectTrack createEffectTrack() {
                return null;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public IFilterManager.ISharedNativeObject createSharedNativeObject(int i) {
                return null;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void destroyAudioGraphStickerContext() {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public boolean detectFaceFromBitMap(Bitmap bitmap) {
                return false;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void enable(boolean z) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void enableExpressionDetect(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int enableFindContour(boolean z, String str) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int enableMockFace(boolean z) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void forceOutput2DTex(boolean z) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public String getABDefaultInfoFromEffect(String str) {
                return null;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public IFilterManager.ContourDataCallBack getContourDataCallBack() {
                return null;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public long getEffectAudioQuirk() {
                return 0L;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public float getEffectAudioVolume() {
                return 0.0f;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public EffectImageInfo getEffectCapturedImagewithKey(String str) {
                return null;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public long getEffectNativeHandler() {
                return 0L;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public String getEffectVersion() {
                return null;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public String getEventTrackingData(int i) {
                return null;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int getFaceCount() {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public float getFilterIntensity(String str) {
                return 0.0f;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public String getFrameCostStatistics() {
                return null;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public String getVersion() {
                return "";
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public IVideoEffectProcessor getVideoEffectProcessor() {
                return null;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public boolean isEnable() {
                return true;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public boolean isEnableFindContour() {
                return false;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public boolean isValid() {
                return false;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public String name() {
                return "DummyFilter";
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int notifyKeyboardHide(boolean z) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int pauseEffect() {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void processDoubleClickEvent(float f, float f2) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void processLongPressEvent(float f, float f2) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void processPanEvent(float f, float f2, float f3, float f4, float f5) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void processRotationEvent(float f, float f2) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void processScaleEvent(float f, float f2) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void processTouchDownEvent(float f, float f2, int i) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void processTouchEvent(float f, float f2) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void processTouchEventWithTouchType(long j, float f, float f2, float f3, float f4, int i, int i2) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void processTouchUpEvent(float f, float f2, int i) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void releaseContetDetector() {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void releaseSharedNativeObject(int i) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void removeEffectTrack(IEffectTrack iEffectTrack) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int resetEventTrackingData(int i) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int resetFrameCostStatistics() {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int resumeEffect() {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int sendEffectMsg(int i, int i2, int i3, String str) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setABInfoToEffect(JSONObject jSONObject, String str) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setAudioRecognizeDict(Map<String, String[]> map) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setBeautify(String str, float f, float f2) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setBeautify(String str, float f, float f2, float f3) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setContourDataCallBack(IFilterManager.ContourDataCallBack contourDataCallBack) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setContourDataSendInterval(int i) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setContourInfoIndex(String str) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setCustomEffect(String str, String str2) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setCustomEffectOrientation(String str, int i) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setCustomEffectWithUri(String str, String str2, int i, int i2) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setDoubleViewRect(double d, double d2, double d3, double d4) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setEffect(String str) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setEffect(String str, boolean z) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setEffectAudioQuirk(long j) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setEffectAudioVolume(float f) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setEffectInfoChangeListener(IVideoEffectProcessor.IEffectInfoChangeListener iEffectInfoChangeListener) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setEffectMsgListener(IFilterManager.EffectMsgListener effectMsgListener) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setErrorListener(IFilterManager.ErrorListener errorListener) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setExpressionDetectListener(IFilterManager.ExpressionDetectListener expressionDetectListener) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setFaceAttribute(boolean z) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setFaceDetectListener(IFilterManager.FaceDetectListener faceDetectListener) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setFilter(String str, float f) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setFilter(String str, float f, boolean z) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setFilter(String str, String str2, float f, float f2, float f3) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setFilter(String str, String str2, float f, float f2, float f3, boolean z) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setFindContourListener(IFilterManager.FindContourListener findContourListener) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setIProcessorForFilterManager(IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setInputText(String str, int i, int i2, String str2) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setLicenseToEffect(String str) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setLicenseToEffect(String str, boolean z) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setMicrophoneDetectListener(IFilterManager.MicrophoneDetectListener microphoneDetectListener) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setMusicNodeFilePath(String str) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setRenderCacheInt(String str, int i) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setRenderCacheString(String str, String str2) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setRenderSinkOnlyMixWithRTC(boolean z) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int setReshape(String str, float f, float f2) {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setSEIPayloadListener(IFilterManager.SEIPayloadListener sEIPayloadListener) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setSendContourInfoType(int i) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setVideoAnalysisObserver(VideoAnalysisCallback videoAnalysisCallback) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setVideoAnalysisSitiCycle(int i) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setVideoAnalysisSitiMaxFrameArea(int i) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setupAudioGraphStickerContext(boolean z, boolean z2, boolean z3) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setupAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void setupAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int startAudioRecognize() {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int startEffectAudio() {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int stopAudioRecognize() {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public int stopEffectAudio() {
                return 0;
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void updateAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void updateAudioGraphStickerContext(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public void updateEffAudioTimestampMs(long j) {
            }

            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
            public synchronized BmfFilterManager getBmfFilterManager() {
                BmfFilterManager bmfFilterManagerCreateDummy;
                bmfFilterManagerCreateDummy = this.dummy;
                if (bmfFilterManagerCreateDummy == null) {
                    bmfFilterManagerCreateDummy = BmfFilterManager.createDummy();
                    this.dummy = bmfFilterManagerCreateDummy;
                }
                return bmfFilterManagerCreateDummy;
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$1() {
        this.mOffscreenDraw = new GlRenderDrawer();
    }

    public int getNoBufferCountAndClear() {
        int i = this.mNoBufferCount;
        this.mNoBufferCount = 0;
        return i;
    }

    public class CatchVideoTask implements Runnable {
        public CallbackRunnable _d_p;
        public ILiveStream.CatchMediaDataCallback mCatchVideoCallback;
        public boolean mCheckTask;
        public int mCode;
        public VideoCatcher mEffectFrameCatcher;
        public MediaEngineFactory mFactory;
        public String mMsg;
        public VideoCatcher mOriginFrameCatcher;
        public Bundle mParam;
        public ILiveStream.CatchPicCallback mPicCallback;
        public int mStopLaterCount;

        @Override // java.lang.Runnable
        public void run() {
            if (checkWriteFileResult()) {
                stop();
            }
        }

        private boolean checkWriteFileResult() {
            VideoCatcher videoCatcher = this.mOriginFrameCatcher;
            if (videoCatcher != null && videoCatcher.getWriteFileProcess()) {
                int i = this.mStopLaterCount;
                this.mStopLaterCount = i + 1;
                if (i < 5) {
                    FilterManager.this.mHandler.postDelayed(this, 500L);
                    return false;
                }
            }
            VideoCatcher videoCatcher2 = this.mEffectFrameCatcher;
            if (videoCatcher2 != null && videoCatcher2.getWriteFileProcess()) {
                int i2 = this.mStopLaterCount;
                this.mStopLaterCount = i2 + 1;
                if (i2 < 5) {
                    FilterManager.this.mHandler.postDelayed(this, 500L);
                    return false;
                }
                return true;
            }
            return true;
        }

        public void stop() {
            VideoCatcher videoCatcher = this.mOriginFrameCatcher;
            if (videoCatcher != null) {
                this.mCode = videoCatcher.stop(this.mCode);
                this.mOriginFrameCatcher = null;
            }
            VideoCatcher videoCatcher2 = this.mEffectFrameCatcher;
            if (videoCatcher2 != null) {
                this.mCode = videoCatcher2.stop(this.mCode);
                this.mEffectFrameCatcher = null;
            }
            ILiveStream.CatchMediaDataCallback catchMediaDataCallback = this.mCatchVideoCallback;
            if (catchMediaDataCallback != null) {
                int i = this.mCode;
                if (i == 0) {
                    catchMediaDataCallback.onComplete();
                } else {
                    catchMediaDataCallback.onError(i, this.mMsg);
                }
                this.mCatchVideoCallback = null;
            }
            ILiveStream.CatchPicCallback catchPicCallback = this.mPicCallback;
            if (catchPicCallback != null) {
                int i2 = this.mCode;
                if (i2 == 0) {
                    catchPicCallback.onComplete();
                } else {
                    catchPicCallback.onError(i2, this.mMsg);
                }
                this.mPicCallback = null;
            }
            if (this.mCheckTask) {
                FilterManager.this.checkCatchTaskList();
            }
        }

        public CatchVideoTask(Bundle bundle, ILiveStream.CatchPicCallback catchPicCallback) {
            this.mParam = new Bundle(bundle);
            this.mPicCallback = catchPicCallback;
        }

        public CatchVideoTask(Bundle bundle, ILiveStream.CatchMediaDataCallback catchMediaDataCallback, MediaEngineFactory mediaEngineFactory) {
            this.mParam = new Bundle(bundle);
            this.mCatchVideoCallback = catchMediaDataCallback;
            this.mFactory = mediaEngineFactory;
        }

        public CatchVideoTask(ILiveStream.CatchMediaDataCallback catchMediaDataCallback, ILiveStream.CatchPicCallback catchPicCallback, VideoCatcher videoCatcher, VideoCatcher videoCatcher2, int i, String str, boolean z) {
            this.mCatchVideoCallback = catchMediaDataCallback;
            this.mPicCallback = catchPicCallback;
            this.mOriginFrameCatcher = videoCatcher;
            this.mEffectFrameCatcher = videoCatcher2;
            this.mCode = i;
            this.mMsg = str;
            this.mCheckTask = z;
        }
    }

    private boolean isGlFenceSyncEnabled() {
        if (GLThreadManager.isEnableForceGLFence() && !needPostProcess()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseContetDetector$5() {
        if (isValid()) {
            this.mEffect.releaseContetDetector();
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public IFilterManager.ContourDataCallBack getContourDataCallBack() {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager) {
            return ((ExternalEffectBridge.ExternalEffectBridgeFilterManager) iVideoEffectProcessor).getContourDataCallBack();
        }
        return this.mContourDataCallBack;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public long getEffectNativeHandler() {
        if (isValid()) {
            return this.mEffect.getEffectNativeHandler();
        }
        return 0L;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public String getEffectVersion() {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor == null) {
            return "";
        }
        return iVideoEffectProcessor.getEffectVersion();
    }

    public Object getEffectWrapperObj() {
        if (this.mUseExternalEffect) {
            return ((ExternalEffectBridge.ExternalEffectBridgeFilterManager) this.mEffect).getEffectWrapper();
        }
        return this.mEffect;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public String getVersion() {
        if (isValid()) {
            return this.mEffect.getEffectVersion();
        }
        return "";
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public boolean isEnableFindContour() {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager) {
            return ((ExternalEffectBridge.ExternalEffectBridgeFilterManager) iVideoEffectProcessor).isEnableFindContour();
        }
        return this.mEnableFindContour;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public boolean isValid() {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null && iVideoEffectProcessor.valid()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public String name() {
        if (isValid()) {
            return this.mEffect.name();
        }
        return "";
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void releaseContetDetector() {
        this.mHandler.post(new Runnable() { // from class: X.0OgP
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$releaseContetDetector$5();
            }
        });
    }

    public synchronized void releaseEffectWrapper() {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IVideoEffectProcessor iVideoEffectProcessor = FilterManager.this.mEffect;
                if (iVideoEffectProcessor != null) {
                    iVideoEffectProcessor.release();
                    FilterManager.this.mEffect.setEffectMsgListener(null);
                    FilterManager filterManager = FilterManager.this;
                    filterManager.mEffect = null;
                    IVideoEffectProcessor.EffectMsgListener effectMsgListener = filterManager.mMsgListener;
                    if (effectMsgListener != null) {
                        effectMsgListener.onMessageReceived(2139095042, 0, 0, null);
                    }
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int resetFrameCostStatistics() {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.74
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iResetFrameCostStatistics;
                if (FilterManager.this.isValid() && (iResetFrameCostStatistics = FilterManager.this.mEffect.resetFrameCostStatistics()) != 0) {
                    FilterManager.this.mErrorListener.onError(iResetFrameCostStatistics, null);
                }
            }
        });
        return 0;
    }

    static {
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("effect");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.FilterManager", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private boolean needPostProcess() {
        BmfFilterManager bmfFilterManager = this.mBmfMgr;
        if (bmfFilterManager.mBrightenFilter == null && bmfFilterManager.mNoiseEvaluateFilter == null && bmfFilterManager.mColorHistFilter == null) {
            if ((this.mEffectFrameCatcher == null || !this.mShouldCatch) && !this.mEnableVideoBlackFrameCheck) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public IEffectTrack createEffectTrack() {
        if (this.mHandler != null && isValid()) {
            final EffectTrack[] effectTrackArr = new EffectTrack[1];
            ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.78
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    EffectTrack[] effectTrackArr2 = effectTrackArr;
                    FilterManager filterManager = FilterManager.this;
                    effectTrackArr2[0] = new EffectTrack(filterManager.mEffect, filterManager.mHandler, filterManager.mWidth, filterManager.mHeight);
                    FilterManager filterManager2 = FilterManager.this;
                    if (filterManager2.mEffectTrackList == null) {
                        filterManager2.mEffectTrackList = new ArrayList();
                    }
                    FilterManager.this.mEffectTrackList.add(effectTrackArr[0]);
                }
            });
            return effectTrackArr[0];
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void destroyAudioGraphStickerContext() {
        if (this.mEnableAudioDriverPictureV2 && this.mAudioDrivePicture != null) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.29
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AudioDrivePicture audioDrivePicture;
                    FilterManager filterManager = FilterManager.this;
                    if (filterManager.mEnableAudioDriverPictureV2 && (audioDrivePicture = filterManager.mAudioDrivePicture) != null) {
                        audioDrivePicture.stop();
                    }
                    IKaraokFilterForAudioEffect iKaraokFilterForAudioEffect = FilterManager.this.mKaraokFilter;
                    if (iKaraokFilterForAudioEffect != null) {
                        iKaraokFilterForAudioEffect.stopAudioDrivePicture();
                    }
                }
            });
        } else {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.30
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    Handler handler;
                    FilterManager filterManager = FilterManager.this;
                    AudioTrack audioTrack = null;
                    if (!filterManager.mEnalbeAudioGraphSticker) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("destroyAudioGraphStickerContext failed! mEnalbeAudioGraphSticker: ");
                        sb.append(FilterManager.this.mEnalbeAudioGraphSticker);
                        AVLog.logKibana(5, "FilterManager", StringBuilderCache.release(sb), null);
                        return;
                    }
                    if (filterManager.isValid()) {
                        synchronized (FilterManager.this.mAudioEffectLock) {
                            FilterManager.this.mEnalbeAudioGraphSticker = false;
                            AVLog.logKibana(5, "FilterManager", "mEnalbeAudioGraphSticker is set to false in destroyAudioGraphStickerContext", null);
                        }
                        FilterManager filterManager2 = FilterManager.this;
                        if (filterManager2.mEnableOptimizeAudioMicObserver && (handler = filterManager2.mWorkHandler) != null) {
                            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.30.1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass30 anonymousClass30 = AnonymousClass30.this;
                                    FilterManager filterManager3 = FilterManager.this;
                                    filterManager3.mAudioGraphStickerIsEnable = false;
                                    if (!filterManager3.mRecognizeIsEnable) {
                                        filterManager3.mAudioFrameAvailableSink.removeListener(this);
                                    }
                                }
                            });
                        }
                        IInputAudioStream iInputAudioStream = FilterManager.this.mAudioStreamObserver;
                        if (iInputAudioStream != null) {
                            audioTrack = iInputAudioStream.getAudioTrack();
                        }
                        if (!FilterManager.this.mUseAudioGraphStickerOutput && audioTrack != null) {
                            audioTrack.setEnable(true);
                        }
                        int iDestroyEffectAudioHandler = FilterManager.this.mEffect.destroyEffectAudioHandler();
                        if (iDestroyEffectAudioHandler != 0) {
                            FilterManager.this.mErrorListener.onError(iDestroyEffectAudioHandler, "");
                        }
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public long getEffectAudioQuirk() {
        AudioDeviceModule.AudioRenderSink effectAudioRender;
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null && (effectAudioRender = iVideoEffectProcessor.getEffectAudioRender()) != null) {
            return effectAudioRender.getQuirks() & 7;
        }
        return 0L;
    }

    public String getExternalEffectError() {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null && (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager)) {
            return ((ExternalEffectBridge) iVideoEffectProcessor).getErrorCount();
        }
        return "";
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int getFaceCount() {
        final int[] iArr = {-1};
        if (isValid()) {
            ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.47
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    iArr[0] = FilterManager.this.mEffect.getFaceCount();
                }
            });
        }
        return iArr[0];
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public String getFrameCostStatistics() {
        final String[] strArr = {""};
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.75
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    strArr[0] = FilterManager.this.mEffect.getFrameCostStatistics();
                }
            }
        });
        return strArr[0];
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int pauseEffect() {
        final String callInfo = getCallInfo(new Object[0]);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.60
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    int iPauseEffect = FilterManager.this.mEffect.pauseEffect();
                    if (iPauseEffect != 0) {
                        FilterManager.this.mErrorListener.onError(iPauseEffect, callInfo);
                    }
                    AudioDrivePicture audioDrivePicture = FilterManager.this.mAudioDrivePicture;
                    if (audioDrivePicture != null) {
                        audioDrivePicture.pause(true);
                        IKaraokFilterForAudioEffect iKaraokFilterForAudioEffect = FilterManager.this.mKaraokFilter;
                        if (iKaraokFilterForAudioEffect != null) {
                            iKaraokFilterForAudioEffect.pauseAudioDrivePicture(true);
                        }
                    }
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int resumeEffect() {
        final String callInfo = getCallInfo(new Object[0]);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.61
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    int iResumeEffect = FilterManager.this.mEffect.resumeEffect();
                    if (iResumeEffect != 0) {
                        FilterManager.this.mErrorListener.onError(iResumeEffect, callInfo);
                    }
                    AudioDrivePicture audioDrivePicture = FilterManager.this.mAudioDrivePicture;
                    if (audioDrivePicture != null) {
                        audioDrivePicture.pause(false);
                        IKaraokFilterForAudioEffect iKaraokFilterForAudioEffect = FilterManager.this.mKaraokFilter;
                        if (iKaraokFilterForAudioEffect != null) {
                            iKaraokFilterForAudioEffect.pauseAudioDrivePicture(false);
                        }
                    }
                }
            }
        });
        return 0;
    }

    private void checkIfNeedCatch() {
        this.mShouldCatch = false;
        if (this.mCatchVideoFrameCount > 0) {
            if (this.mOriginFrameCatcher != null || this.mEffectFrameCatcher != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.mLastCatchTimestamp > this.mCatchVideoFrameInterval) {
                    this.mShouldCatch = true;
                    this.mLastCatchTimestamp = jCurrentTimeMillis;
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initGlThread$3() {
        if (!GlUtil.nativeIsOpenGlThread()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Thread is not a gl thread.");
            sb.append(ThreadMethodProxy.getLooperThread(this.mHandler.getLooper()).getName());
            AVLog.logKibana(5, "FilterManager", StringBuilderCache.release(sb), null);
            this.mHandler = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: sendAlgorithmSwitch, reason: merged with bridge method [inline-methods] */
    public void lambda$initSeiProcessor$2() {
        IFilterManager.SEIPayloadListener sEIPayloadListener;
        AlgorithmProcessor algorithmProcessor = this.mAlgorithmProcessor;
        if (algorithmProcessor != null) {
            if (algorithmProcessor.checkSwitchChanged(this.mRoiSwitch, this.mVqscoreSwitch, 0, 0)) {
                algorithmProcessor.setTagSwitch(1, this.mRoiSwitch);
                algorithmProcessor.setTagSwitch(2, this.mVqscoreSwitch);
                algorithmProcessor.setSwitchChanged(1);
            } else {
                algorithmProcessor.setSwitchChanged(0);
            }
            ByteBuffer sEIPayload = algorithmProcessor.getSEIPayload();
            sEIPayload.position(0);
            if (sEIPayload.capacity() > 0 && (sEIPayloadListener = this.mSEIPayloadListener) != null) {
                sEIPayloadListener.onSEIPayload(sEIPayload);
            }
        }
    }

    public void checkCatchTaskList() {
        if (this.mCatchVideoTasks.isEmpty()) {
            return;
        }
        CatchVideoTask catchVideoTaskRemove = this.mCatchVideoTasks.remove(0);
        if (catchVideoTaskRemove.mCatchVideoCallback != null) {
            catchVideo(catchVideoTaskRemove.mFactory, catchVideoTaskRemove.mParam, catchVideoTaskRemove.mCatchVideoCallback);
        } else {
            catchPic(catchVideoTaskRemove.mParam, catchVideoTaskRemove.mPicCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int startAudioRecognize() {
        Handler handler;
        if (this.mAudioRecognizing) {
            return -1;
        }
        IVideoEffectProcessor.EffectMsgListener effectMsgListener = this.mMsgListener;
        if (effectMsgListener != null) {
            effectMsgListener.onMessageReceived(20, 2139095043, 0, "");
        }
        this.mAudioRecognizing = true;
        if (this.mEnableOptimizeAudioMicObserver && (handler = this.mWorkHandler) != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.22
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    FilterManager filterManager = FilterManager.this;
                    filterManager.mRecognizeIsEnable = true;
                    filterManager.mAudioFrameAvailableSink.addListener(this);
                }
            });
        }
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int stopAudioRecognize() {
        Handler handler;
        if (!this.mAudioRecognizing) {
            return -1;
        }
        IVideoEffectProcessor.EffectMsgListener effectMsgListener = this.mMsgListener;
        if (effectMsgListener != null) {
            effectMsgListener.onMessageReceived(20, 2139095044, 0, "");
        }
        this.mAudioRecognizing = false;
        if (this.mEnableOptimizeAudioMicObserver && (handler = this.mWorkHandler) != null) {
            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.23
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    FilterManager filterManager = FilterManager.this;
                    filterManager.mRecognizeIsEnable = false;
                    if (!filterManager.mAudioGraphStickerIsEnable) {
                        filterManager.mAudioFrameAvailableSink.removeListener(this);
                    }
                }
            });
        }
        return 0;
    }

    public JSONObject getStatus() {
        IFilterManager.SEIPayloadListener sEIPayloadListener;
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject status = this.mBmfMgr.getStatus(jSONObject);
            AlgorithmProcessor algorithmProcessor = this.mAlgorithmProcessor;
            int i2 = 1;
            if (algorithmProcessor != null) {
                if (this.mRoiEnabled) {
                    i = 1;
                } else {
                    i = 0;
                }
                this.mRoiSwitch = i;
            }
            BmfVQScoreFilter bmfVQScoreFilter = this.mBmfMgr.mVQScoreFilter;
            if (bmfVQScoreFilter != null && algorithmProcessor != null) {
                if (!bmfVQScoreFilter.enable()) {
                    i2 = 0;
                }
                this.mVqscoreSwitch = i2;
                float fOptInt = status.optInt("noise_value", -1);
                float fOptInt2 = status.optInt("vqscore_value", -1);
                if (fOptInt != -1.0f || fOptInt2 != -1.0f) {
                    algorithmProcessor.setVqscoreTagContent(fOptInt, fOptInt2, 0.1f, 0.1f);
                    ByteBuffer sEIPayload = algorithmProcessor.getSEIPayload();
                    sEIPayload.position(0);
                    if (sEIPayload.capacity() > 0 && (sEIPayloadListener = this.mSEIPayloadListener) != null) {
                        sEIPayloadListener.onSEIPayload(sEIPayload);
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.FilterManager", "gsta", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (jSONObject.length() <= 0) {
            return null;
        }
        return jSONObject;
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        Handler handler;
        if (this.mReleased) {
            return;
        }
        if (this.mEnableFindContour) {
            enableFindContour(false, null);
        }
        List<EffectTrack> list = this.mEffectTrackList;
        if (list != null) {
            for (EffectTrack effectTrack : list) {
                if (effectTrack != null) {
                    effectTrack.release();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("release effect track index:");
                sb.append(this.mEffectTrackList.indexOf(effectTrack));
                AVLog.ioe("FilterManager", StringBuilderCache.release(sb));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Release filterManager ");
        sb2.append(this);
        AVLog.ioi("FilterManager", StringBuilderCache.release(sb2));
        this.mReleased = true;
        stopEffectAudio();
        final YuvConverter yuvConverter = this.mYuvConverter;
        this.mYuvConverter = null;
        if (yuvConverter != null && ((handler = this.mYuvConvertHandler) == null || !handler.post(new Runnable() { // from class: X.0OgO
            @Override // java.lang.Runnable
            public final void run() {
                FilterManager.lambda$release$4(yuvConverter);
            }
        }))) {
            AVLog.ioe("FilterManager", "YuvConverter mem leak!");
        }
        GLThread gLThread = this.mYuvConvertThread;
        if (gLThread != null) {
            SafeHandlerThreadPoolExecutor.unlockThread(gLThread);
            this.mYuvConvertThread = null;
        }
        this.mYuvConvertHandler = null;
        this.mHandler.post(new AnonymousClass5());
        GLThread gLThread2 = this.mGLThread;
        if (gLThread2 != null) {
            SafeHandlerThreadPoolExecutor.unlockThread(gLThread2);
            this.mGLThread = null;
        } else {
            ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                }
            });
        }
        AlbumOrientationEventListener albumOrientationEventListener = this.mOrientationListener;
        if (albumOrientationEventListener != null) {
            albumOrientationEventListener.disable();
            this.mOrientationListener = null;
        }
        IInputAudioStream iInputAudioStream = this.mAudioStreamObserver;
        if (iInputAudioStream != null) {
            iInputAudioStream.release();
            this.mAudioStreamObserver = null;
        }
        if (this.mFindContourListener != null) {
            this.mFindContourListener = null;
        }
        if (this.mContourDataCallBack != null) {
            this.mContourDataCallBack = null;
        }
        if (this.mAdm != null) {
            this.mAdm = null;
        }
        FilterVideoBufferPool filterVideoBufferPool = this.mBufferPool;
        if (filterVideoBufferPool != null) {
            filterVideoBufferPool.release();
        }
        super.release();
    }

    /* renamed from: com.ss.avframework.livestreamv2.filter.FilterManager$5, reason: invalid class name */
    public class AnonymousClass5 implements Runnable {
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public void run() {
            AudioDrivePicture audioDrivePicture;
            FilterManager filterManager = FilterManager.this;
            if (filterManager.catchMediaTaskMax != 0) {
                filterManager.stopCatchTask(-100, "Video catching is interrupted.", false);
                Iterator<CatchVideoTask> it = FilterManager.this.mCatchVideoTasks.iterator();
                while (it.hasNext()) {
                    CatchVideoTask next = it.next();
                    next.mMsg = "Video catching is interrupted.";
                    next.mCode = -100;
                    next.stop();
                }
            } else {
                filterManager.stopCatchTask(-100, "Video catching is interrupted.");
            }
            FilterManager filterManager2 = FilterManager.this;
            if (filterManager2.mEnableAudioDriverPictureV2 && (audioDrivePicture = filterManager2.mAudioDrivePicture) != null) {
                audioDrivePicture.stop();
                FilterManager filterManager3 = FilterManager.this;
                filterManager3.mAudioDrivePicture = null;
                IKaraokFilterForAudioEffect iKaraokFilterForAudioEffect = filterManager3.mKaraokFilter;
                if (iKaraokFilterForAudioEffect != null) {
                    iKaraokFilterForAudioEffect.stopAudioDrivePicture();
                }
            }
            IVideoEffectProcessor iVideoEffectProcessor = FilterManager.this.mEffect;
            if (iVideoEffectProcessor != null) {
                iVideoEffectProcessor.release();
                FilterManager.this.mEffect.setEffectMsgListener(null);
                FilterManager filterManager4 = FilterManager.this;
                filterManager4.mEffect = null;
                IVideoEffectProcessor.EffectMsgListener effectMsgListener = filterManager4.mMsgListener;
                if (effectMsgListener != null) {
                    effectMsgListener.onMessageReceived(2139095042, 0, 0, null);
                }
            }
            FilterManager filterManager5 = FilterManager.this;
            filterManager5.mMsgListener = null;
            filterManager5.mErrorListener = new IFilterManager.ErrorListener() { // from class: X.0OgU
                @Override // com.ss.avframework.livestreamv2.filter.IFilterManager.ErrorListener
                public final void onError(int i, String str) {
                    FilterManager.AnonymousClass5.lambda$run$0(i, str);
                }
            };
            GlRenderDrawer glRenderDrawer = filterManager5.mOffscreenDraw;
            if (glRenderDrawer != null) {
                glRenderDrawer.release();
                FilterManager.this.mOffscreenDraw = null;
            }
            FilterVideoBufferPool filterVideoBufferPool = FilterManager.this.mBufferPool;
            if (filterVideoBufferPool != null) {
                FilterVideoBufferPool.Recycle recyclePop = filterVideoBufferPool.pop();
                while (recyclePop != null) {
                    if (recyclePop.getRefCounts() != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Texture buffer(");
                        sb.append(recyclePop.toString());
                        sb.append(") not release");
                        AVLog.e("FilterManager", StringBuilderCache.release(sb));
                    }
                    GlTextureFrameBuffer buffer = recyclePop.getBuffer();
                    recyclePop.release();
                    buffer.release();
                    if (recyclePop.getExtraData() != null) {
                        recyclePop.getExtraData().releaseExtraData(recyclePop.getExtraData());
                    }
                    recyclePop = FilterManager.this.mBufferPool.pop();
                }
            }
            int[] iArr = FilterManager.this.mYuvTexs;
            if (iArr != null) {
                GLES20.glDeleteTextures(iArr.length, iArr, 0);
                FilterManager.this.mYuvTexs = null;
            }
            FilterManager.this.releaseRawVideoDumpers();
            if (!FilterManager.this.mBmfMgr.isDummy()) {
                FilterManager.this.mBmfMgr.release();
                FilterManager.this.mBmfMgr = BmfFilterManager.createDummy();
            }
            if (FilterManager.this.mAlgorithmProcessor != null) {
                TimerTaskUtils.removeTask("ReportSeiAlgorithmSwitchStatus");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("mAlgorithmProcessor.release() : ");
                sb2.append(FilterManager.this.mAlgorithmProcessor);
                AVLog.logKibana(4, "FilterManager", StringBuilderCache.release(sb2), null);
                FilterManager.this.mAlgorithmProcessor.release();
                FilterManager.this.mAlgorithmProcessor = null;
            }
            FilterManager filterManager6 = FilterManager.this;
            filterManager6.mProcessedBuffer = null;
            filterManager6.mVideoAnalysisCycle = -1;
            VideoAnalysis videoAnalysis = filterManager6.mVideoAnalysis;
            if (videoAnalysis != null) {
                videoAnalysis.release();
                FilterManager.this.mVideoAnalysis = null;
            }
        }

        public AnonymousClass5() {
        }

        public static /* synthetic */ void lambda$run$0(int i, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Effect api return error: ");
            sb.append(i);
            sb.append(". Calling info: ");
            sb.append(str);
            AVLog.ioe("FilterManager", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int enableMockFace(boolean z) {
        this.mForceSticker = z;
        return 0;
    }

    public void enableRoi(boolean z) {
        this.mRoiEnabled = z;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void forceOutput2DTex(boolean z) {
        this.mForceOutput2DTex = z;
    }

    public void setBgModeLastFrameUseProcessedFrame(boolean z) {
        this.mBgModeLastFrameUseProcessedFrame = z;
    }

    public void setBlackFrameDetectThreshold(int i) {
        this.mBlackFrameDetectThreshold = i;
    }

    public void setEnableVideoBlackFrameCheck(boolean z) {
        this.mEnableVideoBlackFrameCheck = z;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setErrorListener(IFilterManager.ErrorListener errorListener) {
        this.mErrorListener = errorListener;
    }

    public void setKaraokFilter(IKaraokFilterForAudioEffect iKaraokFilterForAudioEffect) {
        this.mKaraokFilter = iKaraokFilterForAudioEffect;
    }

    public void setOnFrameProcessedListener(OnFrameProcessedListener onFrameProcessedListener) {
        this.onProcessedListener = onFrameProcessedListener;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setSEIPayloadListener(IFilterManager.SEIPayloadListener sEIPayloadListener) {
        this.mSEIPayloadListener = sEIPayloadListener;
    }

    public void setSkipAllVideoProcess(boolean z) {
        this.mSkipAllVideoProcess = z;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setVideoAnalysisObserver(VideoAnalysisCallback videoAnalysisCallback) {
        this.mVideoAnalysisCallback = videoAnalysisCallback;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setVideoAnalysisSitiCycle(int i) {
        this.mVideoAnalysisCycle = i;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setVideoAnalysisSitiMaxFrameArea(int i) {
        this.mVideoAnalysisSitiMaxFrameArea = i;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void updateEffAudioTimestampMs(long j) {
        this.mEffectAudioTimestampMs = j;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setEffectInfoChangeListener$6(IVideoEffectProcessor.IEffectInfoChangeListener iEffectInfoChangeListener) {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null) {
            iVideoEffectProcessor.setEffectInfoChangeListener(iEffectInfoChangeListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.VideoAnalysisCallback
    public void onVideoSiResult(float f) {
        VideoAnalysisCallback videoAnalysisCallback = this.mVideoAnalysisCallback;
        if (videoAnalysisCallback != null) {
            videoAnalysisCallback.onVideoSiResult(f);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.VideoAnalysisCallback
    public void onVideoTiResult(float f) {
        VideoAnalysisCallback videoAnalysisCallback = this.mVideoAnalysisCallback;
        if (videoAnalysisCallback != null) {
            videoAnalysisCallback.onVideoTiResult(f);
        }
    }

    public VideoFrame processOnJava(VideoFrame videoFrame) {
        return process(videoFrame);
    }

    public void setCatchMediaTaskMax(int i) {
        if (i <= 0) {
            i = 0;
        }
        this.catchMediaTaskMax = i;
    }

    public static /* synthetic */ void lambda$release$4(YuvConverter yuvConverter) {
        yuvConverter.release();
        AVLog.iow("FilterManager", "YuvConverter release");
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public boolean detectFaceFromBitMap(Bitmap bitmap) {
        if (isValid()) {
            return this.mEffect.detectFaceFromBitMap(bitmap);
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public String getABDefaultInfoFromEffect(String str) {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null) {
            return iVideoEffectProcessor.getEffectABInfo(str);
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public float getFilterIntensity(String str) {
        if (isValid()) {
            return this.mEffect.getFilterIntensity(str);
        }
        return 0.0f;
    }

    public synchronized void initEffectWrapper(final AudioDeviceModule audioDeviceModule) {
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IInputAudioStream iInputAudioStream;
                FilterManager filterManager = FilterManager.this;
                if (filterManager.mEffect == null) {
                    filterManager.mEffect = new EffectWrapper(audioDeviceModule);
                    if (!FilterManager.this.mEffect.valid()) {
                        FilterManager.this.mEffect.release();
                        FilterManager.this.mEffect = null;
                        return;
                    }
                    AudioDeviceModule.AudioRenderSink effectAudioRender = FilterManager.this.mEffect.getEffectAudioRender();
                    if (effectAudioRender != null && (iInputAudioStream = FilterManager.this.mAudioStreamObserver) != null) {
                        effectAudioRender.setAudioTrack(iInputAudioStream.getAudioTrack());
                        effectAudioRender.setVolume(FilterManager.this.mEffectAudioVolume);
                        AudioMixer.AudioMixerDescription mixerDescription = FilterManager.this.mAudioStreamObserver.getMixerDescription();
                        FilterManager filterManager2 = FilterManager.this;
                        mixerDescription.volumeCoeff = filterManager2.mEffectAudioVolume;
                        filterManager2.mAudioStreamObserver.start();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Using Effect info ");
                    sb.append(FilterManager.this.mEffect.name());
                    sb.append(" ");
                    sb.append(FilterManager.this.mEffect.getEffectVersion());
                    AVLog.iow("FilterManager", StringBuilderCache.release(sb));
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void releaseSharedNativeObject(int i) {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null && (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager)) {
            ((ExternalEffectBridge.ExternalEffectBridgeFilterManager) iVideoEffectProcessor).releaseSharedNativeObject(i, this.mHandler);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void removeEffectTrack(final IEffectTrack iEffectTrack) {
        Handler handler = this.mHandler;
        if (handler == null) {
            return;
        }
        handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.79
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.mEffectTrackList != null) {
                    for (int i = 0; i < FilterManager.this.mEffectTrackList.size(); i++) {
                        if (FilterManager.this.mEffectTrackList.get(i) == iEffectTrack) {
                            FilterManager.this.mEffectTrackList.get(i).release();
                            FilterManager.this.mEffectTrackList.remove(i);
                        }
                    }
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setContourDataCallBack(IFilterManager.ContourDataCallBack contourDataCallBack) {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager) {
            ((ExternalEffectBridge.ExternalEffectBridgeFilterManager) iVideoEffectProcessor).setContourDataCallBack(contourDataCallBack);
        } else {
            this.mContourDataCallBack = contourDataCallBack;
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setContourDataSendInterval(int i) {
        this.mContourDataSendInterval = i;
        enableExtData(8L, i - 1);
    }

    public void setEffectAlgorithmAB(final boolean z) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    FilterManager.this.mEffect.setAlgorithmAB(z);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setEffectInfoChangeListener(final IVideoEffectProcessor.IEffectInfoChangeListener iEffectInfoChangeListener) {
        this.mHandler.post(new Runnable() { // from class: X.0OgN
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$setEffectInfoChangeListener$6(iEffectInfoChangeListener);
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setEffectMsgListener(final IFilterManager.EffectMsgListener effectMsgListener) {
        this.mMsgListener = effectMsgListener;
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.63
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IVideoEffectProcessor iVideoEffectProcessor = FilterManager.this.mEffect;
                if (iVideoEffectProcessor != null) {
                    iVideoEffectProcessor.setEffectMsgListener(effectMsgListener);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setExpressionDetectListener(final IFilterManager.ExpressionDetectListener expressionDetectListener) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.66
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IVideoEffectProcessor iVideoEffectProcessor = FilterManager.this.mEffect;
                if (iVideoEffectProcessor != null) {
                    iVideoEffectProcessor.setExpressionDetectListener(expressionDetectListener);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setFaceDetectListener(final IFilterManager.FaceDetectListener faceDetectListener) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.64
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IVideoEffectProcessor iVideoEffectProcessor = FilterManager.this.mEffect;
                if (iVideoEffectProcessor != null) {
                    iVideoEffectProcessor.setFaceDetectListener(faceDetectListener);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setFindContourListener(IFilterManager.FindContourListener findContourListener) {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager) {
            ((ExternalEffectBridge.ExternalEffectBridgeFilterManager) iVideoEffectProcessor).setFindContourListener(findContourListener);
        } else {
            this.mFindContourListener = findContourListener;
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setIProcessorForFilterManager(IExternalEffectProcessor.IProcessorForFilterManager iProcessorForFilterManager) {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null && (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager)) {
            ((ExternalEffectBridge.ExternalEffectBridgeFilterManager) iVideoEffectProcessor).setIProcessorForFilterManager(iProcessorForFilterManager);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setMicrophoneDetectListener(final IFilterManager.MicrophoneDetectListener microphoneDetectListener) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.67
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IVideoEffectProcessor iVideoEffectProcessor = FilterManager.this.mEffect;
                if (iVideoEffectProcessor != null) {
                    iVideoEffectProcessor.setMicrophoneDetectListener(microphoneDetectListener);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setMusicNodeFilePath(final String str) {
        if (str == null) {
            str = "";
        }
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.68
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IVideoEffectProcessor iVideoEffectProcessor = FilterManager.this.mEffect;
                if (iVideoEffectProcessor != null) {
                    iVideoEffectProcessor.setMusicNodeFilePath(str);
                }
            }
        });
    }

    public class AlbumOrientationEventListener extends OrientationEventListener {
        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            if (i == -1) {
                return;
            }
            int i2 = (((i + 45) / 90) * 90) % 360;
            FilterManager filterManager = FilterManager.this;
            if (i2 != filterManager.mOrientation) {
                filterManager.mOrientation = i2;
            }
        }

        public AlbumOrientationEventListener(Context context) {
            super(context);
            try {
                if (canDetectOrientation()) {
                    enable();
                } else {
                    AVLog.e("FilterManager", "Can't Detect Orientation");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.FilterManager$AlbumOrientationEventListener", "<i", "java/lang/Exception", ProfileManager.VERSION);
                AVLog.logKibana(6, "FilterManager", "AlbumOrientationEventListener register failed:", e);
            }
        }
    }

    private VideoFrame returnCurrent2dTex(VideoFrame videoFrame) {
        FilterVideoBufferPool.Recycle recycleWithTexId;
        int i = this.mCurrentOut2dTex;
        if (i > 0 && (recycleWithTexId = this.mBufferPool.getRecycleWithTexId(i)) != null) {
            return wrapperFrame(recycleWithTexId, videoFrame, null, null);
        }
        return videoFrame;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public IFilterManager.ISharedNativeObject createSharedNativeObject(int i) {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null && (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager)) {
            return ((ExternalEffectBridge.ExternalEffectBridgeFilterManager) iVideoEffectProcessor).createSharedNativeObject(i, this.mHandler, this.mAdm, this.mAudioStreamObserver, this.mEffectAudioVolume);
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public EffectImageInfo getEffectCapturedImagewithKey(String str) {
        IVideoEffectProcessor iVideoEffectProcessor;
        if (isValid() && (iVideoEffectProcessor = this.mEffect) != null) {
            return iVideoEffectProcessor.getEffectCapturedImagewithKey(str);
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public String getEventTrackingData(final int i) {
        final String[] strArr = {""};
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.76
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    strArr[0] = FilterManager.this.mEffect.getEventTrackingData(i);
                }
            }
        });
        return strArr[0];
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int notifyKeyboardHide(final boolean z) {
        final String callInfo = getCallInfo(Boolean.valueOf(z));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.73
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iNotifyKeyboardHide;
                if (FilterManager.this.isValid() && (iNotifyKeyboardHide = FilterManager.this.mEffect.notifyKeyboardHide(z)) != 0) {
                    FilterManager.this.mErrorListener.onError(iNotifyKeyboardHide, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int resetEventTrackingData(final int i) {
        final int[] iArr = {-1};
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.77
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    iArr[0] = FilterManager.this.mEffect.resetEventTrackingData(i);
                }
            }
        });
        return iArr[0];
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setAudioRecognizeDict(final Map<String, String[]> map) {
        final String callInfo = getCallInfo(map);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.24
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int audioRecognizeDict;
                if (FilterManager.this.isValid() && (audioRecognizeDict = FilterManager.this.mEffect.setAudioRecognizeDict(map)) != 0) {
                    FilterManager.this.mErrorListener.onError(audioRecognizeDict, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setEffectAudioQuirk(long j) {
        AudioDeviceModule.AudioRenderSink effectAudioRender;
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null && (effectAudioRender = iVideoEffectProcessor.getEffectAudioRender()) != null) {
            effectAudioRender.setQuirks(j & 7);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setEffectAudioVolume(float f) {
        AudioDeviceModule.AudioRenderSink effectAudioRender;
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null && (effectAudioRender = iVideoEffectProcessor.getEffectAudioRender()) != null) {
            this.mEffectAudioVolume = f;
            effectAudioRender.setVolume(f);
        }
        IInputAudioStream iInputAudioStream = this.mAudioStreamObserver;
        if (iInputAudioStream != null) {
            AudioMixer.AudioMixerDescription mixerDescription = iInputAudioStream.getMixerDescription();
            mixerDescription.volumeCoeff = f;
            iInputAudioStream.setMixerDescription(mixerDescription);
        }
    }

    public void setEffectLogLevel(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEffectLogLevel : ");
        sb.append(i);
        AVLog.logKibana(4, "FilterManager", StringBuilderCache.release(sb), null);
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null) {
            iVideoEffectProcessor.setEffectLogLevel(i);
        }
    }

    public void setEnableAlgorithmSyncer(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableAlgorithmSyncer : ");
        sb.append(z);
        AVLog.logKibana(4, "FilterManager", StringBuilderCache.release(sb), null);
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null) {
            iVideoEffectProcessor.setEnableAlgorithmSyncer(z);
        }
    }

    public void setEnableDropFrameWhenNoBuffer(boolean z) {
        this.mEnableDropFrameWhenNoBuffer = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableDropFrameWhenNoBuffer : ");
        sb.append(z);
        AVLog.logKibana(4, "FilterManager", StringBuilderCache.release(sb), null);
    }

    public void setEnableOesTo2DAsync(boolean z) {
        this.mEnableOesTo2DAsync = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableOesTo2DAsync : ");
        sb.append(z);
        AVLog.logKibana(4, "FilterManager", StringBuilderCache.release(sb), null);
    }

    public void setEnableVpassEnableFindContour(boolean z) {
        this.mVpassEnableFindContour = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableVpassEnableFindContour. enable = ");
        sb.append(z);
        AVLog.ioi("FilterManager", StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setFaceAttribute(final boolean z) {
        final String callInfo = getCallInfo(Boolean.valueOf(z));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int faceAttribute;
                if (FilterManager.this.isValid() && (faceAttribute = FilterManager.this.mEffect.setFaceAttribute(z)) != 0) {
                    FilterManager.this.mErrorListener.onError(faceAttribute, callInfo);
                }
            }
        });
        return 0;
    }

    public void setSeiProcessorMixStream(int i) {
        IFilterManager.SEIPayloadListener sEIPayloadListener;
        AlgorithmProcessor algorithmProcessor = this.mAlgorithmProcessor;
        if (algorithmProcessor != null && algorithmProcessor.setMixStream(i)) {
            ByteBuffer sEIPayload = algorithmProcessor.getSEIPayload();
            sEIPayload.position(0);
            if (sEIPayload.capacity() > 0 && (sEIPayloadListener = this.mSEIPayloadListener) != null) {
                sEIPayloadListener.onSEIPayload(sEIPayload);
            }
        }
    }

    private void initGlThread(Handler handler) {
        this.mHandler = handler;
        if (handler != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: X.0OgS
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$initGlThread$3();
                }
            });
        }
        if (this.mHandler == null) {
            GLThread gLThreadLockGLThread = SafeHandlerThreadPoolExecutor.lockGLThread("LSFilterThread");
            this.mGLThread = gLThreadLockGLThread;
            ThreadMethodProxy.start(gLThreadLockGLThread);
            this.mHandler = this.mGLThread.getHandler();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0035, code lost:
    
        if (r0 == false) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean needOriginFrame(com.ss.avframework.buffer.VideoFrame.Buffer r6) {
        /*
            r5 = this;
            boolean r1 = r6 instanceof com.ss.avframework.buffer.VideoFrame.TextureBuffer
            boolean r0 = r5.mEnabled
            r4 = 0
            r3 = 1
            if (r0 == 0) goto Le
            boolean r0 = r5.isValid()
            if (r0 != 0) goto L16
        Le:
            if (r1 == 0) goto L17
            com.ss.avframework.livestreamv2.filter.BmfFilterManager r0 = r5.mBmfMgr
            com.ss.avframework.livestreamv2.filter.bmf.BmfVideoDenoiseFilter r0 = r0.mVideoDenoiseFilter
            if (r0 == 0) goto L17
        L16:
            return r4
        L17:
            boolean r0 = r5.mForceOutput2DTex
            if (r0 == 0) goto L37
            if (r1 == 0) goto L16
            r2 = r6
            com.ss.avframework.buffer.VideoFrame$TextureBuffer r2 = (com.ss.avframework.buffer.VideoFrame.TextureBuffer) r2
            com.ss.avframework.buffer.VideoFrame$TextureBuffer$Type r1 = r2.getType()
            com.ss.avframework.buffer.VideoFrame$TextureBuffer$Type r0 = com.ss.avframework.buffer.VideoFrame.TextureBuffer.Type.RGB
            if (r1 != r0) goto L3b
            r1 = 1
        L29:
            android.graphics.Matrix r0 = r2.getTransformMatrix()
            boolean r0 = r0.isIdentity()
            r0 = r0 ^ 1
            if (r1 == 0) goto L16
            if (r0 != 0) goto L16
        L37:
            r5.dumpOriginFrame(r6)
            return r3
        L3b:
            r1 = 0
            goto L29
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.filter.FilterManager.needOriginFrame(com.ss.avframework.buffer.VideoFrame$Buffer):boolean");
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void enable(boolean z) {
        AudioDeviceModule.AudioRenderSink effectAudioRender;
        if (!isValid()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enable ");
        sb.append(this.mEnabled);
        sb.append(" -> ");
        sb.append(z);
        AVLog.iod("FilterManager", StringBuilderCache.release(sb));
        this.mEnabled = z;
        if (!z) {
            this.mBmfMgr.enableAutoBrightenFilter(false);
        }
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null && (effectAudioRender = iVideoEffectProcessor.getEffectAudioRender()) != null) {
            effectAudioRender.setMute(!z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.VideoCatcher.VideoCatcherCallback
    public boolean onCatchedBuffer(VideoCatcher videoCatcher) {
        Object originCallback;
        if (this.catchMediaTaskMax != 0) {
            if (videoCatcher == null || (originCallback = videoCatcher.getOriginCallback()) == null || !(originCallback instanceof ILiveStream.CatchPicCallback)) {
                return false;
            }
            ((ILiveStream.CatchPicCallback) originCallback).onCatchedPic(videoCatcher.getEffect(), videoCatcher);
            return true;
        }
        ILiveStream.CatchPicCallback catchPicCallback = this.mPicCallback;
        if (catchPicCallback != null) {
            if (videoCatcher == this.mOriginFrameCatcher) {
                catchPicCallback.onCatchedPic(false, videoCatcher);
            } else if (videoCatcher == this.mEffectFrameCatcher) {
                catchPicCallback.onCatchedPic(true, videoCatcher);
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setContourInfoIndex(String str) {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager) {
            ((ExternalEffectBridge.ExternalEffectBridgeFilterManager) iVideoEffectProcessor).setContourInfoIndex(str);
            return;
        }
        if (!isValid()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setContourInfoIndex fail. mEffect = ");
            sb.append(this.mEffect);
            AVLog.iow("FilterManager", StringBuilderCache.release(sb));
            return;
        }
        this.mContourInfoInteractId = str;
        this.mEffect.setContourInfoIndex(str);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setEffect(final String str) {
        final String callInfo = getCallInfo(str);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.14
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int effect;
                if (FilterManager.this.isValid() && (effect = FilterManager.this.mEffect.setEffect(str)) != 0) {
                    FilterManager.this.mErrorListener.onError(effect, callInfo);
                }
            }
        });
        return 0;
    }

    public void setEnableThreeBuffer(boolean z) {
        this.mEnableThreeBuffer = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setEnableThreeBuffer : ");
        sb.append(z);
        AVLog.logKibana(4, "FilterManager", StringBuilderCache.release(sb), null);
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null) {
            iVideoEffectProcessor.setEnableThreeBuffer(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setLicenseToEffect(final String str) {
        final String callInfo = getCallInfo(str);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.70
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int effectLicense;
                if (FilterManager.this.isValid() && (effectLicense = FilterManager.this.mEffect.setEffectLicense(str)) != 0) {
                    FilterManager.this.mErrorListener.onError(effectLicense, callInfo);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setRenderSinkOnlyMixWithRTC(boolean z) {
        AudioDeviceModule.AudioRenderSink effectAudioRender;
        long j;
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager) {
            ((ExternalEffectBridge.ExternalEffectBridgeFilterManager) iVideoEffectProcessor).setRenderSinkOnlyMixWithRTC(z);
            return;
        }
        if (iVideoEffectProcessor != null && (effectAudioRender = iVideoEffectProcessor.getEffectAudioRender()) != null) {
            if (z) {
                this.mOriginAudioRenderQuirks = effectAudioRender.getQuirks();
                j = 4;
            } else {
                j = this.mOriginAudioRenderQuirks;
            }
            effectAudioRender.setQuirks(j);
        }
    }

    @Override // com.ss.avframework.buffer.TextureBufferImpl.ToI420Interface
    public VideoFrame.I420Buffer toI420(final VideoFrame.TextureBuffer textureBuffer) {
        final VideoFrame.I420Buffer[] i420BufferArr = new VideoFrame.I420Buffer[1];
        if (this.mYuvConvertHandler == null) {
            if (this.mYuvConvertThread == null) {
                GLThread gLThreadLockGLThread = SafeHandlerThreadPoolExecutor.lockGLThread("LSFilterYuvConvertThread");
                this.mYuvConvertThread = gLThreadLockGLThread;
                ThreadMethodProxy.start(gLThreadLockGLThread);
            }
            this.mYuvConvertHandler = this.mYuvConvertThread.getHandler();
        }
        Handler handler = this.mYuvConvertHandler;
        if (handler != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: X.0OgM
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$toI420$7(i420BufferArr, textureBuffer);
                }
            });
        }
        return i420BufferArr[0];
    }

    private void checkIfNeedSaveProcessedFrame(VideoFrame videoFrame) {
        if (this.mBgModeLastFrameUseProcessedFrame && !this.mSkipAllVideoProcess && videoFrame != null && videoFrame.getBuffer() != null && (videoFrame.getBuffer() instanceof VideoFrame.TextureBuffer)) {
            VideoFrame.Buffer buffer = videoFrame.getBuffer();
            if (this.mProcessedBuffer != null) {
                this.mProcessedBuffer = null;
            }
            int width = buffer.getWidth();
            int height = buffer.getHeight();
            VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
            this.mProcessedBuffer = new TextureBufferImpl(width, height, textureBuffer.getType(), textureBuffer.getTextureId(), textureBuffer.getTransformMatrix(), (TextureBufferImpl.ToI420Interface) null, (Runnable) null);
        }
    }

    public VideoFrame processInternalV3(VideoFrame videoFrame) {
        int textureId;
        FilterVideoBufferPool.Recycle recycle;
        int rotatedWidth = videoFrame.getRotatedWidth();
        int rotatedHeight = videoFrame.getRotatedHeight();
        FilterVideoBufferPool.Recycle buffer = this.mBufferPool.getBuffer(rotatedWidth, rotatedHeight);
        this.mOut2DTexRecycle = buffer;
        if (buffer == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("No enough out buffer space and drop frame at ");
            sb.append(videoFrame.getTimestampNs());
            AVLog.ioe("FilterManager", StringBuilderCache.release(sb));
            this.mNoBufferCount++;
            return null;
        }
        if (this.mEnabled && isValid() && (recycle = this.mOut2DTexRecycle) != null) {
            recycle.setSize(rotatedWidth, rotatedHeight);
            textureId = this.mOut2DTexRecycle.getBuffer().getTextureId();
        } else {
            textureId = -1;
        }
        return onProcess(videoFrame, this.mTextureFrameBufferRecycle.getBuffer().getTextureId(), textureId, isGlFenceSyncEnabled());
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setSendContourInfoType(int i) {
        if (!isValid()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setSendContourInfoType fail. mEffect = ");
            sb.append(this.mEffect);
            AVLog.iow("FilterManager", StringBuilderCache.release(sb));
            return;
        }
        if (i == 1 || i == 2) {
            this.mEffect.setSendContourInfoType(i);
            this.mSendContourInfoType = i;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setSendContourInfoType success. type = ");
            sb2.append(i);
            AVLog.ioi("FilterManager", StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("setSendContourInfoType fail. type = ");
        sb3.append(i);
        AVLog.iow("FilterManager", StringBuilderCache.release(sb3));
    }

    @Override // com.ss.avframework.engine.VideoProcessor
    public VideoFrame process(final VideoFrame videoFrame) {
        int i;
        checkIfNeedCatch();
        videoFrame.retain();
        int i2 = this.mVideoAnalysisCycle;
        if (i2 > 0) {
            VideoAnalysis videoAnalysis = this.mVideoAnalysis;
            if (videoAnalysis == null) {
                VideoAnalysis videoAnalysis2 = new VideoAnalysis();
                this.mVideoAnalysis = videoAnalysis2;
                videoAnalysis2.init();
            } else {
                videoAnalysis.setSitiFrameCycle(i2);
                this.mVideoAnalysis.setSitiMaxFrameArea(this.mVideoAnalysisSitiMaxFrameArea);
                this.mVideoAnalysis.setVideoAnalysisObserver(this);
                this.mVideoAnalysis.videoProcessAsync(videoFrame);
            }
        }
        if (this.mBgModeLastFrameUseProcessedFrame && this.mSkipAllVideoProcess) {
            return videoFrame;
        }
        if (needOriginFrame(videoFrame.getBuffer())) {
            checkIfNeedSaveProcessedFrame(videoFrame);
            return videoFrame;
        }
        final VideoFrame[] videoFrameArr = new VideoFrame[1];
        final FilterVideoBufferPool.Recycle recycle = null;
        if (this.mProcessType == 3) {
            FilterVideoBufferPool.Recycle buffer = this.mCropBufferPool.getBuffer(videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight());
            if (buffer == null) {
                videoFrame.release();
                return null;
            }
            cropAndScale(buffer, videoFrame, false);
            if (!this.mEnabled) {
                videoFrame.release();
                VideoFrame videoFrameWrapperFrame = wrapperFrame(buffer, videoFrame, null, null);
                checkIfNeedSaveProcessedFrame(videoFrameWrapperFrame);
                return videoFrameWrapperFrame;
            }
            recycle = buffer;
        }
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.84
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                OnFrameProcessedListener onFrameProcessedListener;
                FilterManager filterManager = FilterManager.this;
                int i3 = filterManager.mProcessType;
                if (i3 == 3) {
                    filterManager.mTextureFrameBufferRecycle = recycle;
                    videoFrameArr[0] = filterManager.processInternalV3(videoFrame);
                } else if (i3 == 2) {
                    videoFrameArr[0] = filterManager.processInternalV2(videoFrame);
                } else {
                    videoFrameArr[0] = filterManager.processInternalV1(videoFrame);
                }
                VideoFrame videoFrame2 = videoFrameArr[0];
                if (videoFrame2 != null && (onFrameProcessedListener = FilterManager.this.onProcessedListener) != null) {
                    onFrameProcessedListener.onFrameProcessedListener(videoFrame2);
                }
                FilterVideoBufferPool.Recycle recycle2 = FilterManager.this.mTextureFrameBufferRecycle;
                if (recycle2 != null) {
                    recycle2.decRef();
                    FilterManager.this.mTextureFrameBufferRecycle = null;
                }
                FilterVideoBufferPool.Recycle recycle3 = FilterManager.this.mOut2DTexRecycle;
                if (recycle3 != null) {
                    recycle3.decRef();
                    FilterManager.this.mOut2DTexRecycle = null;
                }
            }
        });
        if (this.mShouldCatch && (i = this.mCatchVideoFrameCount) > 0) {
            int i3 = i - 1;
            this.mCatchVideoFrameCount = i3;
            if (i3 <= 0) {
                if (this.catchMediaTaskMax != 0) {
                    this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.85
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            FilterManager.this.stopCatchTask(0, null, true);
                        }
                    });
                } else if (!this.mKeepVideoCatcherAlive) {
                    this.mHandler.postDelayed(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.86
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            FilterManager.this.stopCatchTask(0, null);
                        }
                    }, 1000L);
                }
            }
        }
        if (videoFrameArr[0] != videoFrame) {
            videoFrame.release();
        }
        checkIfNeedSaveProcessedFrame(videoFrameArr[0]);
        return videoFrameArr[0];
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.avframework.buffer.VideoFrame processInternalV1(com.ss.avframework.buffer.VideoFrame r9) {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.filter.FilterManager.processInternalV1(com.ss.avframework.buffer.VideoFrame):com.ss.avframework.buffer.VideoFrame");
    }

    public VideoFrame processInternalV2(VideoFrame videoFrame) {
        FilterVideoBufferPool.Recycle recycle;
        int textureId;
        try {
            int rotatedWidth = videoFrame.getRotatedWidth();
            int rotatedHeight = videoFrame.getRotatedHeight();
            if (!getBufferCnt(rotatedWidth, rotatedHeight)) {
                if (this.mEnableDropFrameWhenNoBuffer) {
                    return null;
                }
                return returnCurrent2dTex(videoFrame);
            }
            boolean zIsGlFenceSyncEnabled = isGlFenceSyncEnabled();
            int iCropAndScale = cropAndScale(this.mTextureFrameBufferRecycle, videoFrame, zIsGlFenceSyncEnabled);
            if (!this.mEnabled) {
                FilterVideoBufferPool.Recycle recycle2 = this.mTextureFrameBufferRecycle;
                if (recycle2 != null) {
                    return wrapperFrame(recycle2, videoFrame, null, null);
                }
            } else {
                if (isValid() && (recycle = this.mOut2DTexRecycle) != null) {
                    recycle.setSize(rotatedWidth, rotatedHeight);
                    textureId = this.mOut2DTexRecycle.getBuffer().getTextureId();
                }
                return onProcess(videoFrame, iCropAndScale, textureId, zIsGlFenceSyncEnabled);
            }
            textureId = -1;
            return onProcess(videoFrame, iCropAndScale, textureId, zIsGlFenceSyncEnabled);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.FilterManager", "processInternalV2", "java/lang/Throwable", ProfileManager.VERSION);
            this.mProcessErrorCount++;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("FilterManager process error:");
            sb.append(this.mProcessErrorCount);
            AVLog.logKibana(6, "FilterManager", StringBuilderCache.release(sb), th);
            if (this.mProcessErrorCount <= 30) {
                if (this.mEnableDropFrameWhenNoBuffer) {
                    return null;
                }
                return returnCurrent2dTex(videoFrame);
            }
            throw new AndroidRuntimeException("EffectProcess", th);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.VideoCatcher.VideoCatcherCallback
    public void onError(int i, String str) {
        onCatchError(i, str);
    }

    private void onCatchError(int i, String str) {
        if (this.catchMediaTaskMax != 0) {
            stopCatchTask(i, str, true);
        } else {
            stopCatchTask(i, str);
        }
    }

    public void catchPic(final Bundle bundle, final ILiveStream.CatchPicCallback catchPicCallback) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.80
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                FilterManager filterManager = FilterManager.this;
                if (filterManager.catchMediaTaskMax != 0 && (filterManager.mOriginFrameCatcher != null || filterManager.mEffectFrameCatcher != null)) {
                    int size = filterManager.mCatchVideoTasks.size() + 1;
                    FilterManager filterManager2 = FilterManager.this;
                    if (size >= filterManager2.catchMediaTaskMax) {
                        ILiveStream.CatchPicCallback catchPicCallback2 = catchPicCallback;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Already started");
                        sb.append(FilterManager.this.catchMediaTaskMax);
                        sb.append("catching task");
                        catchPicCallback2.onError(-2, StringBuilderCache.release(sb));
                        return;
                    }
                    filterManager2.mCatchVideoTasks.add(filterManager2.new CatchVideoTask(bundle, catchPicCallback));
                    return;
                }
                int i = bundle.getInt("width");
                int i2 = bundle.getInt("height");
                boolean z = bundle.getBoolean("outputPixelBufferOrigin");
                boolean z2 = bundle.getBoolean("outputPixelBufferWithEffect");
                FilterManager.this.mKeepVideoCatcherAlive = bundle.getBoolean("keepVideoCatcherAlive");
                FilterManager filterManager3 = FilterManager.this;
                filterManager3.mPicCallback = catchPicCallback;
                if (z) {
                    if (filterManager3.mOriginFrameCatcher == null) {
                        filterManager3.mOriginFrameCatcher = new VideoCatcher();
                        FilterManager filterManager4 = FilterManager.this;
                        filterManager4.mOriginFrameCatcher.start(false, i, i2, filterManager4, catchPicCallback, filterManager4.mHandler);
                    }
                } else {
                    VideoCatcher videoCatcher = filterManager3.mOriginFrameCatcher;
                    if (videoCatcher != null) {
                        videoCatcher.stop(0);
                        FilterManager.this.mOriginFrameCatcher = null;
                    }
                }
                if (z2) {
                    FilterManager filterManager5 = FilterManager.this;
                    if (filterManager5.mEffectFrameCatcher == null) {
                        filterManager5.mEffectFrameCatcher = new VideoCatcher();
                        FilterManager filterManager6 = FilterManager.this;
                        filterManager6.mEffectFrameCatcher.start(true, i, i2, filterManager6, catchPicCallback, filterManager6.mHandler);
                    }
                } else {
                    VideoCatcher videoCatcher2 = FilterManager.this.mEffectFrameCatcher;
                    if (videoCatcher2 != null) {
                        videoCatcher2.stop(0);
                        FilterManager.this.mEffectFrameCatcher = null;
                    }
                }
                if (z || z2) {
                    FilterManager.this.mCatchVideoFrameCount = bundle.getInt("frameCount");
                    FilterManager.this.mCatchVideoFrameInterval = (int) (bundle.getFloat("interval") * 1000.0f);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processDoubleClickEvent(final float f, final float f2) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.55
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    FilterManager.this.mEffect.processDoubleClickEvent(f, f2);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processLongPressEvent(final float f, final float f2) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.54
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    FilterManager.this.mEffect.processLongPressEvent(f, f2);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processRotationEvent(final float f, final float f2) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.59
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    FilterManager.this.mEffect.processRotationEvent(f, f2);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processScaleEvent(final float f, final float f2) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.58
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    FilterManager.this.mEffect.processScaleEvent(f, f2);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processTouchEvent(final float f, final float f2) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.51
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    FilterManager.this.mEffect.processTouchEvent(f, f2);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setRenderCacheInt(String str, int i) {
        if (isValid()) {
            this.mEffect.setRenderCacheInt(str, i);
        }
    }

    public static /* synthetic */ void lambda$new$0(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Effect api return error: ");
        sb.append(i);
        sb.append(". Calling info: ");
        sb.append(str);
        AVLog.ioe("FilterManager", StringBuilderCache.release(sb));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toI420$7(VideoFrame.I420Buffer[] i420BufferArr, VideoFrame.TextureBuffer textureBuffer) {
        if (this.mYuvConverter == null) {
            this.mYuvConverter = new YuvConverter();
        }
        i420BufferArr[0] = this.mYuvConverter.convert(textureBuffer);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerAppendNodes(final String[] strArr, final int i) {
        final String callInfo = getCallInfo(strArr, Integer.valueOf(i));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.38
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iComposerAppendNodes;
                if (FilterManager.this.isValid() && (iComposerAppendNodes = FilterManager.this.mEffect.composerAppendNodes(strArr, i)) != 0) {
                    FilterManager.this.mErrorListener.onError(iComposerAppendNodes, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerReloadNodes(final String[] strArr, final int i) {
        final String callInfo = getCallInfo(strArr, Integer.valueOf(i));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.37
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iComposerReloadNodes;
                if (FilterManager.this.isValid() && (iComposerReloadNodes = FilterManager.this.mEffect.composerReloadNodes(strArr, i)) != 0) {
                    FilterManager.this.mErrorListener.onError(iComposerReloadNodes, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerRemoveNodes(final String[] strArr, final int i) {
        final String callInfo = getCallInfo(strArr, Integer.valueOf(i));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.39
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iComposerRemoveNodes;
                if (FilterManager.this.isValid() && (iComposerRemoveNodes = FilterManager.this.mEffect.composerRemoveNodes(strArr, i)) != 0) {
                    FilterManager.this.mErrorListener.onError(iComposerRemoveNodes, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerSetMode(final int i, final int i2) {
        final String callInfo = getCallInfo(Integer.valueOf(i), Integer.valueOf(i2));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.33
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iComposerSetMode;
                if (FilterManager.this.isValid() && (iComposerSetMode = FilterManager.this.mEffect.composerSetMode(i, i2)) != 0) {
                    FilterManager.this.mErrorListener.onError(iComposerSetMode, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerSetNodes(final String[] strArr, final int i) {
        final String callInfo = getCallInfo(strArr, Integer.valueOf(i));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.34
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iComposerSetNodes;
                if (FilterManager.this.isValid() && (iComposerSetNodes = FilterManager.this.mEffect.composerSetNodes(strArr, i)) != 0) {
                    FilterManager.this.mErrorListener.onError(iComposerSetNodes, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setABInfoToEffect(final JSONObject jSONObject, final String str) {
        final String callInfo = getCallInfo(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), str);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.69
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int effectABInfo;
                if (FilterManager.this.isValid() && (effectABInfo = FilterManager.this.mEffect.setEffectABInfo(jSONObject, str)) != 0) {
                    FilterManager.this.mErrorListener.onError(effectABInfo, callInfo);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setCustomEffect(final String str, final String str2) {
        final String callInfo = getCallInfo(str, str2);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.15
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int customEffect;
                if (FilterManager.this.isValid() && (customEffect = FilterManager.this.mEffect.setCustomEffect(str, str2)) != 0) {
                    FilterManager.this.mErrorListener.onError(customEffect, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setCustomEffectOrientation(final String str, final int i) {
        final String callInfo = getCallInfo(str, Integer.valueOf(i));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.17
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int customEffectOrientation;
                if (FilterManager.this.isValid() && (customEffectOrientation = FilterManager.this.mEffect.setCustomEffectOrientation(str, i)) != 0) {
                    FilterManager.this.mErrorListener.onError(customEffectOrientation, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setEffect(final String str, final boolean z) {
        final String callInfo = getCallInfo(str, Boolean.valueOf(z));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    FilterManager filterManager = FilterManager.this;
                    filterManager.mForceSticker = z;
                    int effect = filterManager.mEffect.setEffect(str);
                    if (effect != 0) {
                        FilterManager.this.mErrorListener.onError(effect, callInfo);
                    }
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setFilter(final String str, final float f) {
        final String callInfo = getCallInfo(str, Float.valueOf(f));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.18
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int filter;
                if (FilterManager.this.isValid() && (filter = FilterManager.this.mEffect.setFilter(str, f)) != 0) {
                    FilterManager.this.mErrorListener.onError(filter, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setLicenseToEffect(final String str, boolean z) {
        if (z) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.71
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (FilterManager.this.isValid()) {
                        FilterManager.this.mEffect.insertEffectLicense(str);
                    }
                }
            });
        } else {
            setLicenseToEffect(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setRenderCacheString(String str, String str2) {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager) {
            iVideoEffectProcessor.setRenderCacheString(str, str2);
        } else if (isValid()) {
            this.mEffect.setRenderCacheString(str, str2);
        }
    }

    private boolean getBufferCnt(int i, int i2) {
        FilterVideoBufferPool.Recycle buffer = this.mBufferPool.getBuffer(i, i2);
        this.mTextureFrameBufferRecycle = buffer;
        if (buffer == null) {
            AVLog.ioe("FilterManager", "No enough in buffer space and drop frame");
            this.mNoBufferCount++;
            return false;
        }
        if (this.mEnabled || this.mForceOutput2DTex) {
            FilterVideoBufferPool.Recycle buffer2 = this.mBufferPool.getBuffer(i, i2);
            this.mOut2DTexRecycle = buffer2;
            if (buffer2 == null) {
                AVLog.ioe("FilterManager", "No enough out buffer space and drop frame");
                this.mNoBufferCount++;
                return false;
            }
        }
        return true;
    }

    public void enableExtData(long j, int i) {
        this.mExtrDataFlags |= j;
        if (i >= 0 && i < this.mExtraDataGop) {
            this.mExtraDataGop = i;
        }
        this.mExtraDataGop = i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableExtData ");
        sb.append(j);
        sb.append(" gop ");
        sb.append(i);
        AVLog.iod("FilterManager", StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int enableFindContour(boolean z, String str) {
        if (!this.mVpassEnableFindContour) {
            return -2;
        }
        if (isValid()) {
            int iEnableFindContour = this.mEffect.enableFindContour(z, str);
            if (iEnableFindContour == 0) {
                this.mEnableFindContour = z;
                enableExtData(8L, this.mContourDataSendInterval - 1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enableFindContour. enable = ");
                sb.append(z);
                AVLog.ioi("FilterManager", StringBuilderCache.release(sb));
            }
            return iEnableFindContour;
        }
        return -1;
    }

    private int brightnControl(VideoFrame videoFrame, int i) {
        if (this.mBmfMgr.mBrightenFilter == null) {
            return i;
        }
        FilterVideoBufferPool.Recycle buffer = this.mBufferPool.getBuffer(videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight());
        if (buffer == null) {
            return i;
        }
        buffer.setSize(videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight());
        GLES20.glBindFramebuffer(36160, buffer.getBuffer().getFrameBufferId());
        int iProcess = this.mBmfMgr.mBrightenFilter.process(i, buffer.getBuffer().getTextureId(), videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight(), videoFrame.getTimestampNs() / 1000000);
        GLES20.glBindFramebuffer(36160, 0);
        if (iProcess == 0) {
            this.mOut2DTexRecycle.decRef();
            this.mOut2DTexRecycle = buffer;
            return buffer.getBuffer().getTextureId();
        }
        buffer.decRef();
        return i;
    }

    public void stopCatchTask(final int i, final String str) {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mHandler.getLooper())) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.82
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    FilterManager.this.stopCatchTask(i, str);
                }
            });
            return;
        }
        VideoCatcher videoCatcher = this.mOriginFrameCatcher;
        if (videoCatcher != null) {
            videoCatcher.stop(i);
            this.mOriginFrameCatcher = null;
        }
        VideoCatcher videoCatcher2 = this.mEffectFrameCatcher;
        if (videoCatcher2 != null) {
            videoCatcher2.stop(i);
            this.mEffectFrameCatcher = null;
        }
        ILiveStream.CatchMediaDataCallback catchMediaDataCallback = this.mCatchVideoCallback;
        if (catchMediaDataCallback != null) {
            if (i == 0) {
                catchMediaDataCallback.onComplete();
            } else {
                catchMediaDataCallback.onError(i, str);
            }
            this.mCatchVideoCallback = null;
        }
        ILiveStream.CatchPicCallback catchPicCallback = this.mPicCallback;
        if (catchPicCallback != null) {
            if (i == 0) {
                catchPicCallback.onComplete();
            } else {
                catchPicCallback.onError(i, str);
            }
            this.mPicCallback = null;
        }
        this.mCatchVideoFrameCount = 0;
    }

    public FilterManager(LiveStreamBuilder liveStreamBuilder, Handler handler) throws JSONException {
        this.mAudioEffectLock = new Object();
        this.mWorkHandler = null;
        this.mRecognizeIsEnable = false;
        this.mAudioGraphStickerIsEnable = false;
        this.mEnableOptimizeAudioMicObserver = false;
        this.mExtrDataFlags = 0L;
        this.mExtraDataGop = 0;
        this.mNoExtraSendFrameCounts = 0;
        this.mRawVideoDumpers = new VideoDumpProxy.RawVideoDumperProxy[2];
        this.mShowRoiRegion = false;
        this.mStretchRoi = false;
        this.catchMediaTaskMax = 0;
        this.mCatchVideoTasks = new ArrayList<>();
        this.mVideoAnalysisCycle = -1;
        this.mVideoAnalysisSitiMaxFrameArea = 0;
        this.mEffectAudioVolume = 1.0f;
        this.mKeepVideoCatcherAlive = false;
        this.mFindContourListener = null;
        this.mEnableFindContour = false;
        this.mVpassEnableFindContour = true;
        this.mContourDataCallBack = null;
        this.mContourDataSendInterval = 1;
        this.mContourInfoInteractId = "";
        this.mSendContourInfoType = 2;
        this.mCurrentOut2dTex = -1;
        this.mProcessErrorCount = 0;
        this.mSEIPayloadListener = null;
        this.mEnableSeiProcessor = false;
        this.mSeiProcessorInterval = -1;
        this.mSeiProcessorSendRoi = false;
        this.mRoiSwitch = 0;
        this.mBmfMgr = BmfFilterManager.createDummy();
        this.mVqscoreSwitch = 0;
        this.mAlgorithmProcessor = null;
        this.mEnableThreeBuffer = false;
        this.mEnableOesTo2DAsync = false;
        this.mEnableDropFrameWhenNoBuffer = false;
        this.mEnableVideoBlackFrameCheck = false;
        this.mBlackFrameBlockSize = 4;
        this.mBlackFrameDetectThreshold = 10;
        this.mBlackFrameCounter = 0;
        this.mBlackFrameCountBeforeEffect = 0;
        this.mBlackFrameCountAfterEffect = 0;
        this.mBlackFrameDetectResult = 0;
        this.mOriginAudioRenderQuirks = 0L;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mKaraokFilter = null;
        this.mUseExternalEffect = false;
        this.mBgModeLastFrameUseProcessedFrame = false;
        this.mSkipAllVideoProcess = false;
        this.mProcessedBuffer = null;
        this.mContext = liveStreamBuilder.getContext();
        int filterBufferPoolSize = liveStreamBuilder.getFilterBufferPoolSize() > 0 ? liveStreamBuilder.getFilterBufferPoolSize() : 4;
        this.mBufferPoolMaxSize = filterBufferPoolSize;
        this.mProcessType = 1;
        initSeiProcessor(liveStreamBuilder.getSeiProcessor(), liveStreamBuilder.getSeiProcessorInterval(), liveStreamBuilder.getSeiProcessorSendRoi());
        initGlThread(handler);
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: X.0OgQ
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$new$1();
            }
        });
        this.mBufferPool = new FilterVideoBufferPool(filterBufferPoolSize, liveStreamBuilder.isFilterBufferPoolSyncMode());
        this.mCropBufferPool = new FilterVideoBufferPool(3, liveStreamBuilder.isFilterBufferPoolSyncMode());
        this.mBmfMgr = new BmfFilterManager(handler);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void SetAudioFrameAvailableSink(Handler handler, AudioFrameAvailableSink audioFrameAvailableSink, boolean z) {
        this.mWorkHandler = handler;
        this.mAudioFrameAvailableSink = audioFrameAvailableSink;
        this.mEnableOptimizeAudioMicObserver = z;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public IAudioStrangeVoice createAudioStrangeVoice(AudioDeviceModule.AudioRenderSink audioRenderSink, int i, int i2) {
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null) {
            return new AudioStrangeVoice(audioRenderSink, iVideoEffectProcessor, i, i2);
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processTouchDownEvent(final float f, final float f2, final int i) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.56
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    FilterManager.this.mEffect.processTouchDownEvent(f, f2, i);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processTouchUpEvent(final float f, final float f2, final int i) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.57
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    FilterManager.this.mEffect.processTouchUpEvent(f, f2, i);
                }
            }
        });
    }

    public void catchVideo(final MediaEngineFactory mediaEngineFactory, final Bundle bundle, final ILiveStream.CatchMediaDataCallback catchMediaDataCallback) {
        final WeakReference weakReference = new WeakReference(mediaEngineFactory);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.81
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int i;
                FilterManager filterManager = FilterManager.this;
                if (filterManager.mOriginFrameCatcher == null && filterManager.mEffectFrameCatcher == null) {
                    MediaEngineFactory mediaEngineFactory2 = (MediaEngineFactory) weakReference.get();
                    int i2 = bundle.getInt("mode", -1);
                    int i3 = bundle.getInt("width");
                    int i4 = bundle.getInt("height");
                    int i5 = bundle.getInt("fps");
                    boolean z = bundle.getBoolean("hardwareEncode", true);
                    String string = bundle.getString("outputPathOrigin");
                    String string2 = bundle.getString("outputPathWithEffect");
                    FilterManager.this.mCatchVideoFrameCount = bundle.getInt("frameCount");
                    if (i2 == 0 && bundle.containsKey("duration")) {
                        FilterManager.this.mCatchVideoFrameCount = (int) (bundle.getFloat("duration") * i5);
                    }
                    FilterManager.this.mCatchVideoFrameInterval = (int) (bundle.getFloat("interval") * 1000.0f);
                    FilterManager.this.mCatchVideoCallback = catchMediaDataCallback;
                    if (!TextUtils.isEmpty(string)) {
                        FilterManager.this.mOriginFrameCatcher = new VideoCatcher();
                        FilterManager filterManager2 = FilterManager.this;
                        i = i5;
                        filterManager2.mOriginFrameCatcher.start(i2, false, i3, i4, i5, filterManager2.mCatchVideoFrameCount, z, string, filterManager2, null, mediaEngineFactory2, filterManager2.mHandler);
                    } else {
                        i = i5;
                    }
                    if (!TextUtils.isEmpty(string2)) {
                        FilterManager.this.mEffectFrameCatcher = new VideoCatcher();
                        FilterManager filterManager3 = FilterManager.this;
                        filterManager3.mEffectFrameCatcher.start(i2, true, i3, i4, i, filterManager3.mCatchVideoFrameCount, z, string2, filterManager3, null, mediaEngineFactory2, filterManager3.mHandler);
                        return;
                    }
                    return;
                }
                if (filterManager.catchMediaTaskMax != 0) {
                    int size = filterManager.mCatchVideoTasks.size() + 1;
                    FilterManager filterManager4 = FilterManager.this;
                    if (size >= filterManager4.catchMediaTaskMax) {
                        ILiveStream.CatchMediaDataCallback catchMediaDataCallback2 = catchMediaDataCallback;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Already started");
                        sb.append(FilterManager.this.catchMediaTaskMax);
                        sb.append("catching task");
                        catchMediaDataCallback2.onError(-2, StringBuilderCache.release(sb));
                        return;
                    }
                    filterManager4.mCatchVideoTasks.add(filterManager4.new CatchVideoTask(bundle, catchMediaDataCallback, mediaEngineFactory));
                    return;
                }
                ILiveStream.CatchMediaDataCallback catchMediaDataCallback3 = catchMediaDataCallback;
                if (catchMediaDataCallback3 != null) {
                    catchMediaDataCallback3.onError(-2, "Already started a catching task");
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerAppendNodesWithTags(final String[] strArr, final int i, final String[] strArr2) {
        final String callInfo = getCallInfo(strArr, strArr2);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.45
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iComposerAppendNodesWithTags;
                if (FilterManager.this.isValid() && (iComposerAppendNodesWithTags = FilterManager.this.mEffect.composerAppendNodesWithTags(strArr, i, strArr2)) != 0) {
                    FilterManager.this.mErrorListener.onError(iComposerAppendNodesWithTags, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setupAudioGraphStickerContext(final boolean z, final boolean z2, final boolean z3) {
        if (this.mEnableAudioDriverPictureV2 && this.mAudioDrivePicture != null) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.25
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSinkV2 = FilterManager.this.mAdm.createRenderSinkV2();
                    FilterManager filterManager = FilterManager.this;
                    AudioDrivePicture audioDrivePicture = filterManager.mAudioDrivePicture;
                    IVideoEffectProcessor iVideoEffectProcessor = filterManager.mEffect;
                    boolean z4 = z;
                    boolean z5 = z2;
                    boolean z6 = z3;
                    audioDrivePicture.start(audioRenderSinkCreateRenderSinkV2, iVideoEffectProcessor, z4, z5, z6, z6);
                    IKaraokFilterForAudioEffect iKaraokFilterForAudioEffect = FilterManager.this.mKaraokFilter;
                    if (iKaraokFilterForAudioEffect != null) {
                        boolean z7 = z;
                        boolean z8 = z2;
                        boolean z9 = z3;
                        iKaraokFilterForAudioEffect.startAudioDrivePicture(audioRenderSinkCreateRenderSinkV2, z7, z8, z9, z9, -1.0f, -1.0f);
                    }
                }
            });
        } else {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.26
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    Handler handler;
                    FilterManager filterManager = FilterManager.this;
                    if (filterManager.mEnalbeAudioGraphSticker) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("setupAudioGraphStickerContext failed! mEnalbeAudioGraphSticker: ");
                        sb.append(FilterManager.this.mEnalbeAudioGraphSticker);
                        AVLog.logKibana(5, "FilterManager", StringBuilderCache.release(sb), null);
                        return;
                    }
                    if (filterManager.isValid()) {
                        FilterManager filterManager2 = FilterManager.this;
                        filterManager2.mUseAudioGraphStickerOutput = z3;
                        int i = filterManager2.mEffect.setupEffectAudioHandler();
                        if (i != 0) {
                            FilterManager.this.mErrorListener.onError(i, "");
                        }
                        synchronized (FilterManager.this.mAudioEffectLock) {
                            FilterManager.this.mEnalbeAudioGraphSticker = true;
                            AVLog.logKibana(5, "FilterManager", "mEnalbeAudioGraphSticker is set to true in setupAudioGraphStickerContext", null);
                        }
                        FilterManager filterManager3 = FilterManager.this;
                        if (filterManager3.mEnableOptimizeAudioMicObserver && (handler = filterManager3.mWorkHandler) != null) {
                            handler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.26.1
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public void run() {
                                    FilterManager.this.mAudioGraphStickerIsEnable = true;
                                }
                            });
                        }
                        FilterManager.this.mEffect.effectAudioSetPlaybackDeviceType(1);
                        FilterManager filterManager4 = FilterManager.this;
                        if (filterManager4.mUseAudioGraphStickerOutput) {
                            IInputAudioStream iInputAudioStream = filterManager4.mAudioStreamObserver;
                            if (iInputAudioStream != null && iInputAudioStream.getAudioTrack() != null) {
                                FilterManager.this.mAudioStreamObserver.getAudioTrack().setEnable(true);
                                return;
                            }
                            return;
                        }
                        IInputAudioStream iInputAudioStream2 = filterManager4.mAudioStreamObserver;
                        if (iInputAudioStream2 == null || iInputAudioStream2.getAudioTrack() == null) {
                            return;
                        }
                        FilterManager.this.mAudioStreamObserver.getAudioTrack().setEnable(false);
                    }
                }
            });
        }
    }

    private boolean blackFrameCheck(int i, int i2, int i3) {
        int i4 = this.mBlackFrameBlockSize;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i4 * i4 * 4);
        int i5 = (i / 2) - i3;
        if (i5 <= 0) {
            i5 = 0;
        }
        int i6 = (i2 / 2) - i3;
        if (i6 <= 0) {
            i6 = 0;
        }
        int i7 = this.mBlackFrameBlockSize;
        if (i7 + i5 > i) {
            i5 = i - i7;
        }
        if (i7 + i6 > i2) {
            i6 = i2 - i7;
        }
        GLES20.glReadPixels(i5, i6, i7, i7, 6408, 5121, byteBufferAllocateDirect);
        int i8 = 0;
        while (true) {
            int i9 = this.mBlackFrameBlockSize;
            if (i8 < i9 * i9) {
                if (byteBufferAllocateDirect.getInt() != 0) {
                    return false;
                }
                i8++;
            } else {
                return true;
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerCheckNodeExclusion(final String str, final String str2, final int[] iArr) {
        final String callInfo = getCallInfo(str, str2, iArr);
        if (isValid() && iArr.length > 0) {
            ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.48
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    int iComposerCheckNodeExclusion = FilterManager.this.mEffect.composerCheckNodeExclusion(str, str2, iArr);
                    if (iComposerCheckNodeExclusion != 0) {
                        FilterManager.this.mErrorListener.onError(iComposerCheckNodeExclusion, callInfo);
                    }
                }
            });
        }
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerReloadNodesWithTags(final String[] strArr, final int i, final String[] strArr2) {
        final String callInfo = getCallInfo(strArr, Integer.valueOf(i), strArr2);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.42
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iComposerReloadNodesWithTags;
                if (FilterManager.this.isValid() && (iComposerReloadNodesWithTags = FilterManager.this.mEffect.composerReloadNodesWithTags(strArr, i, strArr2)) != 0) {
                    FilterManager.this.mErrorListener.onError(iComposerReloadNodesWithTags, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerSetNodesWithTags(final String[] strArr, final int i, final String[] strArr2) {
        final String callInfo = getCallInfo(strArr, Integer.valueOf(i), strArr2);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.41
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iComposerSetNodesWithTags;
                if (FilterManager.this.isValid() && (iComposerSetNodesWithTags = FilterManager.this.mEffect.composerSetNodesWithTags(strArr, i, strArr2)) != 0) {
                    FilterManager.this.mErrorListener.onError(iComposerSetNodesWithTags, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerUpdateNode(final String str, final String str2, final float f) {
        final String callInfo = getCallInfo(str, str2, Float.valueOf(f));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.35
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iComposerUpdateNode;
                if (FilterManager.this.isValid() && (iComposerUpdateNode = FilterManager.this.mEffect.composerUpdateNode(str, str2, f)) != 0) {
                    FilterManager.this.mErrorListener.onError(iComposerUpdateNode, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setReshape(final String str, final float f, final float f2) {
        final String callInfo = getCallInfo(str, Float.valueOf(f), Float.valueOf(f2));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int reshape;
                if (FilterManager.this.isValid() && (reshape = FilterManager.this.mEffect.setReshape(str, f, f2)) != 0) {
                    FilterManager.this.mErrorListener.onError(reshape, callInfo);
                }
            }
        });
        return 0;
    }

    private void initSeiProcessor(boolean z, int i, boolean z2) throws JSONException {
        this.mEnableSeiProcessor = z;
        this.mSeiProcessorInterval = i;
        this.mSeiProcessorSendRoi = z2;
        if (z && this.mAlgorithmProcessor == null) {
            this.mAlgorithmProcessor = new AlgorithmProcessor();
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("AlgorithmProcessor", this.mAlgorithmProcessor);
                jSONObject.put("EnableSeiProcessor", this.mEnableSeiProcessor);
                jSONObject.put("SeiProcessorInterval", this.mSeiProcessorInterval);
                jSONObject.put("SeiProcessorSendRoi", this.mSeiProcessorSendRoi);
                AVLog.logKibanaEventJson(4, "FilterManager", "live_sdk_log", true, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.FilterManager", "initSeiProcessor", "org/json/JSONException", ProfileManager.VERSION);
                AVLog.logKibana(6, "FilterManager", "upload SeiProcessor log error", null);
            }
            if (this.mSeiProcessorInterval > 0) {
                TimerTaskUtils.removeTask("ReportSeiAlgorithmSwitchStatus");
                TimerTaskUtils.addTask(new Runnable() { // from class: X.0OgR
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$initSeiProcessor$2();
                    }
                }, this.mSeiProcessorInterval * 1000, "ReportSeiAlgorithmSwitchStatus");
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setBeautify(final String str, final float f, final float f2) {
        final String callInfo = getCallInfo(str, Float.valueOf(f), Float.valueOf(f2));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int beautify;
                if (FilterManager.this.isValid() && (beautify = FilterManager.this.mEffect.setBeautify(str, f, f2)) != 0) {
                    FilterManager.this.mErrorListener.onError(beautify, callInfo);
                }
            }
        });
        return 0;
    }

    private JSONObject getRoiRegion(RoiInfo roiInfo, int i, int i2) throws JSONException {
        int[] stretchedRoi;
        if (roiInfo != null) {
            if (roiInfo.getRoiWidth() > 0 && roiInfo.getRoiHeight() > 0 && i > 0 && i2 > 0) {
                int centerPosX = roiInfo.getCenterPosX() - (roiInfo.getRoiWidth() / 2);
                int roiWidth = roiInfo.getRoiWidth() + centerPosX;
                int centerPosY = roiInfo.getCenterPosY() - (roiInfo.getRoiHeight() / 2);
                int roiHeight = roiInfo.getRoiHeight() + centerPosY;
                if (this.mStretchRoi && (stretchedRoi = roiInfo.getStretchedRoi()) != null && stretchedRoi.length >= 4) {
                    centerPosX = stretchedRoi[0];
                    centerPosY = stretchedRoi[1];
                    roiWidth = stretchedRoi[2];
                    roiHeight = stretchedRoi[3];
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("frameWidth", i);
                    jSONObject.put("frameHeight", i2);
                    jSONObject.put("roiLeft", Math.max(0, centerPosX));
                    jSONObject.put("roiRight", Math.min(i - 1, roiWidth));
                    jSONObject.put("roiTop", Math.max(0, centerPosY));
                    jSONObject.put("roiBottom", Math.min(i2 - 1, roiHeight));
                    return jSONObject;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.FilterManager", "getRoiRegion", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return jSONObject;
                }
            }
            return new JSONObject();
        }
        return new JSONObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void pureDarkFrameCheck(com.ss.avframework.buffer.VideoFrame.Buffer r7, int r8, int r9) {
        /*
            r6 = this;
            int r0 = r6.mBlackFrameCounter
            if (r0 != 0) goto L88
            com.ss.avframework.livestreamv2.filter.FilterVideoBufferPool$Recycle r0 = r6.mOut2DTexRecycle
            r2 = 0
            if (r0 == 0) goto L9e
            com.ss.avframework.buffer.GlTextureFrameBuffer r0 = r0.getBuffer()
            int r0 = r0.getTextureId()
            if (r9 != r0) goto L9e
            com.ss.avframework.livestreamv2.filter.FilterVideoBufferPool$Recycle r0 = r6.mOut2DTexRecycle
            com.ss.avframework.buffer.GlTextureFrameBuffer r0 = r0.getBuffer()
            int r5 = r0.getFrameBufferId()
        L1d:
            if (r5 <= 0) goto L88
            java.security.SecureRandom r1 = new java.security.SecureRandom
            r1.<init>()
            r0 = 100
            int r4 = r1.nextInt(r0)
            r3 = 36160(0x8d40, float:5.0671E-41)
            android.opengl.GLES20.glBindFramebuffer(r3, r5)
            int r1 = r7.getWidth()
            int r0 = r7.getHeight()
            boolean r0 = r6.blackFrameCheck(r1, r0, r4)
            android.opengl.GLES20.glBindFramebuffer(r3, r2)
            if (r0 == 0) goto L99
            int r0 = r6.mBlackFrameCountAfterEffect
            int r0 = r0 + 1
            r6.mBlackFrameCountAfterEffect = r0
            if (r8 <= 0) goto L94
            android.opengl.GLES20.glBindFramebuffer(r3, r8)
            int r1 = r7.getWidth()
            int r0 = r7.getHeight()
            boolean r0 = r6.blackFrameCheck(r1, r0, r4)
            android.opengl.GLES20.glBindFramebuffer(r3, r2)
            if (r0 == 0) goto L94
            int r0 = r6.mBlackFrameCountBeforeEffect
            int r0 = r0 + 1
            r6.mBlackFrameCountBeforeEffect = r0
            r0 = -102(0xffffffffffffff9a, float:NaN)
            r6.mBlackFrameDetectResult = r0
        L67:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "black frame check. beforeEffect = "
            r1.append(r0)
            int r0 = r6.mBlackFrameCountBeforeEffect
            r1.append(r0)
            java.lang.String r0 = ", afterEffect = "
            r1.append(r0)
            int r0 = r6.mBlackFrameCountAfterEffect
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "FilterManager"
            com.ss.avframework.utils.AVLog.ioi(r0, r1)
        L88:
            int r0 = r6.mBlackFrameCounter
            int r1 = r0 + 1
            r6.mBlackFrameCounter = r1
            int r0 = r6.mBlackFrameDetectThreshold
            int r1 = r1 % r0
            r6.mBlackFrameCounter = r1
            return
        L94:
            r0 = -101(0xffffffffffffff9b, float:NaN)
            r6.mBlackFrameDetectResult = r0
            goto L67
        L99:
            r6.mBlackFrameCountAfterEffect = r2
            r6.mBlackFrameCountBeforeEffect = r2
            goto L88
        L9e:
            com.ss.avframework.livestreamv2.filter.FilterVideoBufferPool$Recycle r0 = r6.mTextureFrameBufferRecycle
            com.ss.avframework.buffer.GlTextureFrameBuffer r0 = r0.getBuffer()
            int r0 = r0.getTextureId()
            if (r9 != r0) goto L88
            com.ss.avframework.livestreamv2.filter.FilterVideoBufferPool$Recycle r0 = r6.mTextureFrameBufferRecycle
            com.ss.avframework.buffer.GlTextureFrameBuffer r0 = r0.getBuffer()
            int r5 = r0.getFrameBufferId()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.filter.FilterManager.pureDarkFrameCheck(com.ss.avframework.buffer.VideoFrame$Buffer, int, int):void");
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setFilter(final String str, final float f, final boolean z) {
        final String callInfo = getCallInfo(str, Float.valueOf(f), Boolean.valueOf(z));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.19
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int filter;
                if (FilterManager.this.isValid() && (filter = FilterManager.this.mEffect.setFilter(str, f, z)) != 0) {
                    FilterManager.this.mErrorListener.onError(filter, callInfo);
                }
            }
        });
        return 0;
    }

    public void stopCatchTask(final int i, final String str, final boolean z) {
        if (ThreadMethodProxy.currentThread() != ThreadMethodProxy.getLooperThread(this.mHandler.getLooper())) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.83
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    FilterManager.this.stopCatchTask(i, str, z);
                }
            });
            return;
        }
        CatchVideoTask catchVideoTask = new CatchVideoTask(this.mCatchVideoCallback, this.mPicCallback, this.mOriginFrameCatcher, this.mEffectFrameCatcher, i, str, z);
        this.mCatchVideoCallback = null;
        this.mPicCallback = null;
        this.mOriginFrameCatcher = null;
        this.mEffectFrameCatcher = null;
        this.mCatchVideoFrameCount = 0;
        if (!z) {
            catchVideoTask.stop();
            return;
        }
        this.mHandler.postDelayed(catchVideoTask, 1000L);
        if (catchVideoTask.mPicCallback != null) {
            checkCatchTaskList();
        }
    }

    public void setConfig(String[] strArr, boolean[] zArr, JSONObject jSONObject) {
        long j;
        long j2;
        IVideoEffectProcessor iVideoEffectProcessor = this.mEffect;
        if (iVideoEffectProcessor != null) {
            if (iVideoEffectProcessor instanceof EffectWrapper) {
                if (strArr != null) {
                    if (zArr != null) {
                        long algorithmRequirment = ((EffectWrapper) iVideoEffectProcessor).getAlgorithmRequirment();
                        this.effectAlgorithmRequirment = algorithmRequirment;
                        long algorithmRequirmentParams = ((EffectWrapper) this.mEffect).getAlgorithmRequirmentParams();
                        this.effectAlgorithmRequirmentParams = algorithmRequirmentParams;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Current requirment ");
                        sb.append(Long.toHexString(algorithmRequirment));
                        AVLog.iod("FilterManager", StringBuilderCache.release(sb));
                        for (String str : strArr) {
                            for (boolean z : zArr) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("Requirment name ");
                                sb2.append(str);
                                sb2.append(" enable ");
                                sb2.append(z);
                                AVLog.ioi("FilterManager", StringBuilderCache.release(sb2));
                                if (str.equalsIgnoreCase("animoji")) {
                                    if (z) {
                                        j2 = 17592186044416L;
                                        algorithmRequirment |= j2;
                                    } else {
                                        j = -17592186044417L;
                                        algorithmRequirment &= j;
                                    }
                                } else if (str.equalsIgnoreCase("faceinfo")) {
                                    if (z) {
                                        j2 = 1;
                                        algorithmRequirment |= j2;
                                    } else {
                                        j = -2;
                                        algorithmRequirment &= j;
                                    }
                                } else if (str.equalsIgnoreCase("mouthPout")) {
                                    algorithmRequirmentParams |= 67108864;
                                }
                            }
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("update requirment ");
                        sb3.append(Long.toHexString(algorithmRequirment));
                        sb3.append(", flagsParams:");
                        sb3.append(Long.toHexString(algorithmRequirmentParams));
                        AVLog.iod("FilterManager", StringBuilderCache.release(sb3));
                        ((EffectWrapper) this.mEffect).refreshAlgorithmRequirment(algorithmRequirment, algorithmRequirmentParams);
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("after requirment ");
                        sb4.append(Long.toHexString(((EffectWrapper) this.mEffect).getAlgorithmRequirment()));
                        sb4.append(", flagsParams:");
                        sb4.append(Long.toHexString(((EffectWrapper) this.mEffect).getAlgorithmRequirmentParams()));
                        AVLog.iod("FilterManager", StringBuilderCache.release(sb4));
                        return;
                    }
                    return;
                }
            } else if (strArr != null) {
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("restore requirment ");
            sb5.append(Long.toHexString(this.effectAlgorithmRequirment));
            sb5.append(",flagsParams:");
            sb5.append(Long.toHexString(this.effectAlgorithmRequirmentParams));
            AVLog.iod("FilterManager", StringBuilderCache.release(sb5));
            ((EffectWrapper) this.mEffect).refreshAlgorithmRequirment(this.effectAlgorithmRequirment, this.effectAlgorithmRequirmentParams);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int cropAndScale(com.ss.avframework.livestreamv2.filter.FilterVideoBufferPool.Recycle r28, com.ss.avframework.buffer.VideoFrame r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 576
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.filter.FilterManager.cropAndScale(com.ss.avframework.livestreamv2.filter.FilterVideoBufferPool$Recycle, com.ss.avframework.buffer.VideoFrame, boolean):int");
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerExclusionCompare(final String str, final String str2, final String str3, final int[] iArr) {
        final String callInfo = getCallInfo(str, str2, str3, iArr);
        if (isValid() && iArr.length > 0) {
            ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.49
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    int iComposerExclusionCompare = FilterManager.this.mEffect.composerExclusionCompare(str, str2, str3, iArr);
                    if (iComposerExclusionCompare != 0) {
                        FilterManager.this.mErrorListener.onError(iComposerExclusionCompare, callInfo);
                    }
                }
            });
        }
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerUpdateMultipleNodes(final int i, final String[] strArr, final String[] strArr2, final float[] fArr) {
        final String callInfo = getCallInfo(Integer.valueOf(i), strArr, strArr2, fArr);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.36
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iComposerUpdateMultipleNodes;
                if (FilterManager.this.isValid() && (iComposerUpdateMultipleNodes = FilterManager.this.mEffect.composerUpdateMultipleNodes(i, strArr, strArr2, fArr)) != 0) {
                    FilterManager.this.mErrorListener.onError(iComposerUpdateMultipleNodes, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int sendEffectMsg(final int i, final int i2, final int i3, final String str) {
        final String callInfo = getCallInfo(Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf(i3), str);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.62
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iSendEffectMsg;
                if (FilterManager.this.isValid() && (iSendEffectMsg = FilterManager.this.mEffect.sendEffectMsg(i, i2, i3, str)) != 0) {
                    FilterManager.this.mErrorListener.onError(iSendEffectMsg, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setBeautify(final String str, final float f, final float f2, final float f3) {
        final String callInfo = getCallInfo(str, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int beautify;
                if (FilterManager.this.isValid() && (beautify = FilterManager.this.mEffect.setBeautify(str, f, f2, f3)) != 0) {
                    FilterManager.this.mErrorListener.onError(beautify, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setCustomEffectWithUri(final String str, final String str2, final int i, final int i2) {
        final String callInfo = getCallInfo(str, str2, Integer.valueOf(i), Integer.valueOf(i2));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.16
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    Bitmap bitmapLoadBitmapCompat = ImageLoadUtils.loadBitmapCompat(FilterManager.this.mContext, str2, i, i2);
                    if (bitmapLoadBitmapCompat == null) {
                        AVLog.ioe("FilterManager", "loadBitmapCompat failed");
                        return;
                    }
                    int customEffectBitmap = FilterManager.this.mEffect.setCustomEffectBitmap(str, bitmapLoadBitmapCompat);
                    if (customEffectBitmap == 0) {
                        return;
                    }
                    FilterManager.this.mErrorListener.onError(customEffectBitmap, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setDoubleViewRect(final double d, final double d2, final double d3, final double d4) {
        getCallInfo(Double.valueOf(d), Double.valueOf(d2), Double.valueOf(d3), Double.valueOf(d4));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.50
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    FilterManager.this.mEffect.setDoubleViewRect(d, d2, d3, d4);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setInputText(final String str, final int i, final int i2, final String str2) {
        final String callInfo = getCallInfo(str, Integer.valueOf(i), Integer.valueOf(i2), str2);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.72
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int inputText;
                if (FilterManager.this.isValid() && (inputText = FilterManager.this.mEffect.setInputText(str, i, i2, str2)) != 0) {
                    FilterManager.this.mErrorListener.onError(inputText, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void updateAudioGraphStickerContext(final boolean z, final boolean z2, final boolean z3, final boolean z4) {
        if (this.mEnableAudioDriverPictureV2 && this.mAudioDrivePicture != null) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.31
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    FilterManager.this.mAudioDrivePicture.update(z, z2, z3, z4);
                    IKaraokFilterForAudioEffect iKaraokFilterForAudioEffect = FilterManager.this.mKaraokFilter;
                    if (iKaraokFilterForAudioEffect != null) {
                        iKaraokFilterForAudioEffect.updateAudioStrange(z, z2, z3, z4, -1.0f, -1.0f);
                    }
                }
            });
        }
    }

    private VideoFrame wrapperFrame(FilterVideoBufferPool.Recycle recycle, VideoFrame videoFrame, RoiInfo roiInfo, VideoFrame.IExtraData iExtraData) {
        Matrix matrix = new Matrix();
        matrix.reset();
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preScale(1.0f, -1.0f);
        matrix.preTranslate(-0.5f, -0.5f);
        int textureId = recycle.getBuffer().getTextureId();
        recycle.addRef();
        TextureBufferImpl textureBufferImpl = new TextureBufferImpl(videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight(), VideoFrame.TextureBuffer.Type.RGB, textureId, matrix, this, recycle, iExtraData);
        textureBufferImpl.updateCaptureMs(videoFrame.getBuffer().getCaptureMs());
        textureBufferImpl.setROIInfo(roiInfo);
        return new VideoFrame(textureBufferImpl, 0, videoFrame.getTimestampNs());
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setupAudioGraphStickerContext(final boolean z, final boolean z2, final boolean z3, final boolean z4) {
        if (this.mEnableAudioDriverPictureV2 && this.mAudioDrivePicture != null) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.27
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSinkV2 = FilterManager.this.mAdm.createRenderSinkV2();
                    FilterManager filterManager = FilterManager.this;
                    filterManager.mAudioDrivePicture.start(audioRenderSinkCreateRenderSinkV2, filterManager.mEffect, z, z2, z3, z4);
                    IKaraokFilterForAudioEffect iKaraokFilterForAudioEffect = FilterManager.this.mKaraokFilter;
                    if (iKaraokFilterForAudioEffect != null) {
                        iKaraokFilterForAudioEffect.startAudioDrivePicture(audioRenderSinkCreateRenderSinkV2, z, z2, z3, z4, -1.0f, -1.0f);
                    }
                }
            });
        }
    }

    private EffectWrapper.AlgorithmResult postExtraDataProcess(int i, long j, int i2, int i3) {
        boolean z;
        EffectWrapper.AlgorithmResult algorithmResult;
        ByteBuffer contourInfo;
        int i4 = this.mNoExtraSendFrameCounts;
        if (i4 >= this.mExtraDataGop) {
            z = true;
            this.mNoExtraSendFrameCounts = 0;
        } else {
            z = false;
            this.mNoExtraSendFrameCounts = i4 + 1;
        }
        long j2 = this.mExtrDataFlags;
        if (j2 != 0 && z && (this.mEffect instanceof EffectWrapper)) {
            if (i == this.mTextureFrameBufferRecycle.getBuffer().getTextureId()) {
                algorithmResult = (EffectWrapper.AlgorithmResult) this.mTextureFrameBufferRecycle.getExtraData();
                if (algorithmResult == null) {
                    algorithmResult = ((EffectWrapper) this.mEffect).getAlgorithmResult(j2);
                    this.mTextureFrameBufferRecycle.setExtrData(algorithmResult);
                } else {
                    ((EffectWrapper) this.mEffect).getAlgorithmResult(algorithmResult, j2);
                }
            } else {
                algorithmResult = (EffectWrapper.AlgorithmResult) this.mOut2DTexRecycle.getExtraData();
                if (algorithmResult == null) {
                    algorithmResult = ((EffectWrapper) this.mEffect).getAlgorithmResult(j2);
                    this.mOut2DTexRecycle.setExtrData(algorithmResult);
                } else {
                    ((EffectWrapper) this.mEffect).getAlgorithmResult(algorithmResult, j2);
                }
            }
            if (this.mEnableFindContour && algorithmResult != null && (contourInfo = this.mEffect.getContourInfo(algorithmResult)) != null && contourInfo.capacity() > 0) {
                IFilterManager.FindContourListener findContourListener = this.mFindContourListener;
                if (findContourListener != null) {
                    findContourListener.onSendFindContourSei(contourInfo, j, this.mSendContourInfoType);
                }
                if (this.mContourDataCallBack != null) {
                    this.mContourDataCallBack.onReceivedLocalData(ZlibCompressUtils.getContourInfoFromByteBuffer(contourInfo));
                }
            }
            return algorithmResult;
        }
        return null;
    }

    private VideoFrame onProcess(VideoFrame videoFrame, int i, int i2, boolean z) throws JSONException {
        VideoFrame videoFrameReturnCurrent2dTex;
        VideoFrame.Buffer buffer = videoFrame.getBuffer();
        int rotatedWidth = videoFrame.getRotatedWidth();
        int rotatedHeight = videoFrame.getRotatedHeight();
        this.mWidth = rotatedWidth;
        this.mHeight = rotatedHeight;
        if (this.mShouldCatch && this.mOriginFrameCatcher != null) {
            VideoFrame videoFrameWrapperFrame = wrapperFrame(this.mTextureFrameBufferRecycle, videoFrame, null, null);
            catchFrame(this.mOriginFrameCatcher, videoFrameWrapperFrame, this.mTextureFrameBufferRecycle.getBuffer().getFrameBufferId(), buffer.getWidth(), buffer.getHeight());
            videoFrameWrapperFrame.release();
        }
        int i3 = i;
        onVideoDumpTextureFrame(this.mRawVideoDumpers[0], i3, false, rotatedWidth, rotatedHeight, 15, null, "BeforeEffect");
        BmfVideoDenoiseFilter bmfVideoDenoiseFilter = this.mBmfMgr.mVideoDenoiseFilter;
        if (bmfVideoDenoiseFilter != null && bmfVideoDenoiseFilter.isInplaceProcess2D()) {
            i3 = i3;
            rotatedWidth = rotatedWidth;
            rotatedHeight = rotatedHeight;
            this.mBmfMgr.mVideoDenoiseFilter.process(i3, false, rotatedWidth, rotatedHeight, null, null);
        }
        if (i3 > 0 && i2 > 0 && i3 != i2) {
            videoFrameReturnCurrent2dTex = processEffect(videoFrame, i3, i2, z);
            this.mCurrentOut2dTex = i2;
        } else if (this.mEnabled) {
            videoFrameReturnCurrent2dTex = returnCurrent2dTex(videoFrame);
        } else {
            videoFrameReturnCurrent2dTex = videoFrame;
        }
        if (needPostProcess()) {
            BmfNoiseEvaluateFilter bmfNoiseEvaluateFilter = this.mBmfMgr.mNoiseEvaluateFilter;
            if (bmfNoiseEvaluateFilter != null) {
                bmfNoiseEvaluateFilter.process(i2, rotatedWidth, rotatedHeight);
            }
            BmfColorHistFilter bmfColorHistFilter = this.mBmfMgr.mColorHistFilter;
            if (bmfColorHistFilter != null) {
                bmfColorHistFilter.process(i2, false, rotatedWidth, rotatedHeight, null, videoFrame.getTimestampNs() / 1000000);
            }
            VideoCatcher videoCatcher = this.mEffectFrameCatcher;
            if (videoCatcher != null && this.mShouldCatch) {
                catchFrame(videoCatcher, videoFrameReturnCurrent2dTex, this.mOut2DTexRecycle.getBuffer().getFrameBufferId(), rotatedWidth, rotatedHeight);
            }
            if (this.mEnableVideoBlackFrameCheck) {
                pureDarkFrameCheck(buffer, i3, i2);
            }
        }
        ScopeMonitor.CalcElapse(7, videoFrame.getBuffer().getCaptureMs(), TimeUtils.currentTimeMs());
        if (GLThreadManager.isNeedFinish() && !z) {
            GLES20.glFinish();
        } else {
            GLES20.glFlush();
        }
        ScopeMonitor.CalcElapse(8, videoFrame.getBuffer().getCaptureMs(), TimeUtils.currentTimeMs());
        return videoFrameReturnCurrent2dTex;
    }

    private VideoFrame processEffect(VideoFrame videoFrame, int i, int i2, boolean z) throws JSONException {
        RoiInfo roiInfo;
        int i3;
        int iProcess;
        VideoFrame.IExtraData iExtraDataPostExtraDataProcess;
        FilterVideoBufferPool.Recycle recycle;
        IFilterManager.SEIPayloadListener sEIPayloadListener;
        int iBrightnControl = i2;
        int rotatedWidth = videoFrame.getRotatedWidth();
        int rotatedHeight = videoFrame.getRotatedHeight();
        long timestampNs = videoFrame.getTimestampNs();
        long captureMs = videoFrame.getBuffer().getCaptureMs();
        FilterManager filterManager = this;
        if (filterManager.mRoiEnabled) {
            roiInfo = new RoiInfo();
        } else {
            roiInfo = null;
        }
        IVideoEffectProcessor iVideoEffectProcessor = filterManager.mEffect;
        if (iVideoEffectProcessor instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager) {
            iProcess = ((ExternalEffectBridge.ExternalEffectBridgeFilterManager) iVideoEffectProcessor).process(videoFrame, i, iBrightnControl, filterManager.mOrientation / 90, roiInfo, filterManager.mForceSticker, filterManager.mEffectAudioTimestampMs, filterManager.mTextureFrameBufferRecycle);
            ScopeMonitor.CalcElapse(6, videoFrame.getBuffer().getCaptureMs(), TimeUtils.currentTimeMs());
            i3 = 1;
        } else {
            if (filterManager.mEnableThreeBuffer) {
                i3 = 1;
                long[] jArr = {videoFrame.getTimestampNs()};
                iProcess = filterManager.mEffect.processV2(i, videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight(), iBrightnControl, filterManager.mOrientation / 90, roiInfo, jArr, filterManager.mForceSticker, filterManager.mEffectAudioTimestampMs);
                videoFrame.setTimestampNs(jArr[0]);
            } else {
                i3 = 1;
                iProcess = iVideoEffectProcessor.process(i, videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight(), iBrightnControl, filterManager.mOrientation / 90, roiInfo, videoFrame.getTimestampNs(), filterManager.mForceSticker, filterManager.mEffectAudioTimestampMs);
            }
            if (filterManager.mEnableThreeBuffer && iProcess == i3) {
                iProcess = filterManager.mEffect.process(i, videoFrame.getRotatedWidth(), videoFrame.getRotatedHeight(), iBrightnControl, filterManager.mOrientation / 90, roiInfo, videoFrame.getTimestampNs(), filterManager.mForceSticker, filterManager.mEffectAudioTimestampMs);
            }
            ScopeMonitor.CalcElapse(6, videoFrame.getBuffer().getCaptureMs(), TimeUtils.currentTimeMs());
            if (filterManager.mEnableThreeBuffer) {
                FilterVideoBufferPool.Recycle recycle2 = filterManager.mLastRecycle;
                filterManager.mLastRecycle = null;
                if (recycle2 != null) {
                    recycle2.decRef();
                }
                FilterVideoBufferPool.Recycle recycle3 = filterManager.mTextureFrameBufferRecycle;
                if (recycle3 != null) {
                    recycle3.addRef();
                }
                filterManager.mLastRecycle = recycle3;
            }
        }
        if (iProcess != 0) {
            AVLog.logToIODevice2(6, "FilterManager", "effect process failed", (Throwable) null, 22, 30000);
            return filterManager.wrapperFrame(filterManager.mTextureFrameBufferRecycle, videoFrame, null, null);
        }
        IVideoEffectProcessor iVideoEffectProcessor2 = filterManager.mEffect;
        if (iVideoEffectProcessor2 instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager) {
            ((ExternalEffectBridge.ExternalEffectBridgeFilterManager) iVideoEffectProcessor2).trackListProcess(videoFrame);
        } else if (filterManager.mEffectTrackList != null) {
            for (int i4 = 0; i4 < filterManager.mEffectTrackList.size(); i4++) {
                filterManager.mEffectTrackList.get(i4).onFrame(rotatedWidth, rotatedHeight);
            }
        }
        ScopeMonitor.CalcElapse(6, captureMs, TimeUtils.currentTimeMs());
        if (filterManager.mBmfMgr.mBrightenFilter != null) {
            iBrightnControl = filterManager.brightnControl(videoFrame, iBrightnControl);
        }
        AVLog.logToIODevice2(3, "FilterManager", "effect process success", (Throwable) null, 21, 30000);
        filterManager.showRoiRegion(roiInfo, rotatedWidth, rotatedHeight);
        int i5 = iBrightnControl;
        filterManager.onVideoDumpTextureFrame(filterManager.mRawVideoDumpers[i3], i5, false, rotatedWidth, rotatedHeight, 15, null, "AfterEffect");
        if (filterManager.mSeiProcessorSendRoi && roiInfo != null) {
            JSONObject roiRegion = filterManager.getRoiRegion(roiInfo, rotatedWidth, rotatedHeight);
            AlgorithmProcessor algorithmProcessor = filterManager.mAlgorithmProcessor;
            if (algorithmProcessor != null && roiRegion != null && roiRegion.has("frameWidth") && roiRegion.has("frameHeight") && roiRegion.has("frameWidth") && roiRegion.has("roiLeft") && roiRegion.has("roiLeft") && roiRegion.has("roiTop") && roiRegion.has("roiBottom")) {
                try {
                    algorithmProcessor.setRoiTagContent(JSONObjectProtectorUtils.getInt(roiRegion, "frameWidth"), JSONObjectProtectorUtils.getInt(roiRegion, "frameHeight"), JSONObjectProtectorUtils.getInt(roiRegion, "roiLeft"), JSONObjectProtectorUtils.getInt(roiRegion, "roiLeft"), JSONObjectProtectorUtils.getInt(roiRegion, "roiTop"), JSONObjectProtectorUtils.getInt(roiRegion, "roiBottom"));
                    ByteBuffer sEIPayload = algorithmProcessor.getSEIPayload();
                    sEIPayload.position(0);
                    if (sEIPayload.capacity() > 0 && (sEIPayloadListener = filterManager.mSEIPayloadListener) != null) {
                        sEIPayloadListener.onSEIPayload(sEIPayload);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.FilterManager", "processEffect", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        if (filterManager.mEffect instanceof ExternalEffectBridge.ExternalEffectBridgeFilterManager) {
            if (i5 == filterManager.mTextureFrameBufferRecycle.getBuffer().getTextureId()) {
                recycle = filterManager.mTextureFrameBufferRecycle;
            } else {
                recycle = filterManager.mOut2DTexRecycle;
            }
            iExtraDataPostExtraDataProcess = ((ExternalEffectBridge.ExternalEffectBridgeFilterManager) filterManager.mEffect).postExtraDataProcess(i5, timestampNs, rotatedWidth, rotatedHeight, recycle.getExtraData(), 0L);
            recycle.setExtrData(iExtraDataPostExtraDataProcess);
        } else {
            filterManager = filterManager;
            iExtraDataPostExtraDataProcess = filterManager.postExtraDataProcess(i5, timestampNs, rotatedWidth, rotatedHeight);
        }
        return filterManager.wrapperFrame(filterManager.mOut2DTexRecycle, videoFrame, roiInfo, iExtraDataPostExtraDataProcess);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processPanEvent(final float f, final float f2, final float f3, final float f4, final float f5) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.53
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    FilterManager.this.mEffect.processPanEvent(f, f2, f3, f4, f5);
                }
            }
        });
    }

    public static IFilterManager create(IInputAudioStream iInputAudioStream, Context context, Handler handler, IVideoEffectProcessor iVideoEffectProcessor, AudioDeviceModule audioDeviceModule) {
        return new FilterManager(iInputAudioStream, context, handler, iVideoEffectProcessor, audioDeviceModule, 4, false, 1, false, -1, false, false, false, false, false);
    }

    private void catchFrame(VideoCatcher videoCatcher, VideoFrame videoFrame, int i, int i2, int i3) {
        if (videoCatcher != null) {
            if (videoCatcher.getMode() == 0) {
                videoCatcher.onFrame(videoFrame);
            } else {
                if (videoCatcher.getMode() != 1) {
                    return;
                }
                GLES20.glBindFramebuffer(36160, i);
                videoCatcher.readPixels(i2, i3);
                GLES20.glBindFramebuffer(36160, 0);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerReplaceNodesWithTags(final String[] strArr, final int i, final String[] strArr2, final int i2, final String[] strArr3) {
        final String callInfo = getCallInfo(strArr, Integer.valueOf(i), strArr2, Integer.valueOf(i2), strArr3);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.46
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int iComposerReplaceNodesWithTags;
                if (FilterManager.this.isValid() && (iComposerReplaceNodesWithTags = FilterManager.this.mEffect.composerReplaceNodesWithTags(strArr, i, strArr2, i2, strArr3)) != 0) {
                    FilterManager.this.mErrorListener.onError(iComposerReplaceNodesWithTags, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setFilter(final String str, final String str2, final float f, final float f2, final float f3) {
        final String callInfo = getCallInfo(str, str2, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.20
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int filter;
                if (FilterManager.this.isValid() && (filter = FilterManager.this.mEffect.setFilter(str, str2, f2, f3, f)) != 0) {
                    FilterManager.this.mErrorListener.onError(filter, callInfo);
                }
            }
        });
        return 0;
    }

    public static IFilterManager create(LiveStreamBuilder liveStreamBuilder, Handler handler, IVideoEffectProcessor iVideoEffectProcessor, AudioDeviceModule audioDeviceModule, Callable<IInputAudioStream> callable) {
        IInputAudioStream iInputAudioStreamCall;
        if (!liveStreamBuilder.hasEffectProcessor() && iVideoEffectProcessor == null) {
            if (liveStreamBuilder.hasBmfAlgorithms()) {
                return new FilterManager(liveStreamBuilder, handler);
            }
            return createDummy();
        }
        try {
            iInputAudioStreamCall = callable.call();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.FilterManager", "c", "java/lang/Throwable", ProfileManager.VERSION);
            iInputAudioStreamCall = null;
        }
        return new FilterManager(iInputAudioStreamCall, liveStreamBuilder.getContext(), handler, iVideoEffectProcessor, audioDeviceModule, liveStreamBuilder.getFilterBufferPoolSize(), liveStreamBuilder.isFilterBufferPoolSyncMode(), liveStreamBuilder.getFilterProcessType(), liveStreamBuilder.getSeiProcessor(), liveStreamBuilder.getSeiProcessorInterval(), liveStreamBuilder.getSeiProcessorSendRoi(), liveStreamBuilder.usingMainGLThreadConvertYuv(), liveStreamBuilder.getEnableExternalEffect(), liveStreamBuilder.getPushBase().enableAudioDriverPictureV2, liveStreamBuilder.getPushBase().enableFixEffectAudioIssue);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.IAudioFrameAvailableListener
    public void onAudioFrameAvailable(Buffer buffer, int i, int i2, int i3, long j) {
        AudioDeviceModule audioDeviceModule;
        AudioDeviceModule.AudioRenderSink effectAudioRender;
        int iStartAudioRecognize;
        if ((buffer instanceof ByteBuffer) && buffer.isDirect()) {
            if (i * 100 == i2) {
                if (!this.mAudioRecognizing && !this.mEnalbeAudioGraphSticker) {
                    return;
                }
                if (isValid() && this.mEffect.isAudioRecognizeAvailable() && (iStartAudioRecognize = this.mEffect.startAudioRecognize((ByteBuffer) buffer, i, i2, i3)) != 0) {
                    IFilterManager.ErrorListener errorListener = this.mErrorListener;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("startAudioRecognize(ByteBuffer, ");
                    sb.append(i);
                    sb.append(", ");
                    sb.append(i2);
                    sb.append(", ");
                    sb.append(i3);
                    sb.append(")");
                    errorListener.onError(iStartAudioRecognize, StringBuilderCache.release(sb));
                }
                if (this.mEnableAudioDriverPictureV2 && this.mAudioDrivePicture != null) {
                    return;
                }
                synchronized (this.mAudioEffectLock) {
                    if (isValid() && this.mEnalbeAudioGraphSticker) {
                        int iEffectAudioProcessData = this.mEffect.effectAudioProcessData((ByteBuffer) buffer, i, i2, i3, null);
                        if (iEffectAudioProcessData != 0) {
                            this.mErrorListener.onError(iEffectAudioProcessData, "");
                        }
                        if (this.mUseAudioGraphStickerOutput && (audioDeviceModule = this.mAdm) != null && audioDeviceModule.isEchoMode() && (effectAudioRender = this.mEffect.getEffectAudioRender()) != null) {
                            effectAudioRender.onData(buffer, i, i2, i3, j);
                            effectAudioRender.setQuirks(1L);
                        }
                    }
                }
                return;
            }
            throw new AndroidRuntimeException("Audio data should be 10ms per frame!");
        }
        throw new AndroidRuntimeException("Audio buffer should be a direct byte buffer!");
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void enableExpressionDetect(final boolean z, final boolean z2, final boolean z3, final boolean z4, final boolean z5, final boolean z6) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.65
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IVideoEffectProcessor iVideoEffectProcessor = FilterManager.this.mEffect;
                if (iVideoEffectProcessor != null) {
                    iVideoEffectProcessor.enableExpressionDetect(z, z2, z3, z4, z5, z6);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void updateAudioGraphStickerContext(final boolean z, final boolean z2, final boolean z3, final boolean z4, final float f, final float f2) {
        if (this.mEnableAudioDriverPictureV2 && this.mAudioDrivePicture != null) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.32
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    FilterManager.this.mAudioDrivePicture.update(z, z2, z3, z4, f, f2);
                    IKaraokFilterForAudioEffect iKaraokFilterForAudioEffect = FilterManager.this.mKaraokFilter;
                    if (iKaraokFilterForAudioEffect != null) {
                        iKaraokFilterForAudioEffect.updateAudioStrange(z, z2, z3, z4, f, f2);
                    }
                }
            });
        }
    }

    public static IFilterManager create(IInputAudioStream iInputAudioStream, Context context, Handler handler, IVideoEffectProcessor iVideoEffectProcessor, AudioDeviceModule audioDeviceModule, LiveStreamBuilder liveStreamBuilder) {
        return new FilterManager(iInputAudioStream, context, handler, iVideoEffectProcessor, audioDeviceModule, liveStreamBuilder.getFilterBufferPoolSize(), liveStreamBuilder.isFilterBufferPoolSyncMode(), liveStreamBuilder.getFilterProcessType(), liveStreamBuilder.getSeiProcessor(), liveStreamBuilder.getSeiProcessorInterval(), liveStreamBuilder.getSeiProcessorSendRoi(), liveStreamBuilder.usingMainGLThreadConvertYuv(), liveStreamBuilder.getEnableExternalEffect(), liveStreamBuilder.getPushBase().enableAudioDriverPictureV2, liveStreamBuilder.getPushBase().enableFixEffectAudioIssue);
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void setupAudioGraphStickerContext(final boolean z, final boolean z2, final boolean z3, final boolean z4, final float f, final float f2) {
        if (this.mEnableAudioDriverPictureV2 && this.mAudioDrivePicture != null) {
            this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.28
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AudioDeviceModule.AudioRenderSink audioRenderSinkCreateRenderSinkV2 = FilterManager.this.mAdm.createRenderSinkV2();
                    FilterManager filterManager = FilterManager.this;
                    filterManager.mAudioDrivePicture.start(audioRenderSinkCreateRenderSinkV2, filterManager.mEffect, z, z2, z3, z4, f, f2);
                    IKaraokFilterForAudioEffect iKaraokFilterForAudioEffect = FilterManager.this.mKaraokFilter;
                    if (iKaraokFilterForAudioEffect != null) {
                        iKaraokFilterForAudioEffect.startAudioDrivePicture(audioRenderSinkCreateRenderSinkV2, z, z2, z3, z4, f, f2);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int setFilter(final String str, final String str2, final float f, final float f2, final float f3, final boolean z) {
        final String callInfo = getCallInfo(str, str2, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3), Boolean.valueOf(z));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.21
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                int filter;
                if (FilterManager.this.isValid() && (filter = FilterManager.this.mEffect.setFilter(str, str2, f2, f3, f, z)) != 0) {
                    FilterManager.this.mErrorListener.onError(filter, callInfo);
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public void processTouchEventWithTouchType(final long j, final float f, final float f2, final float f3, final float f4, final int i, final int i2) {
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.52
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    FilterManager.this.mEffect.processTouchEventWithTouchType(j, f, f2, f3, f4, i, i2);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerSetNodesWithTags(final String[] strArr, final int i, final String[] strArr2, final boolean z, final boolean z2, final boolean z3, final boolean z4) {
        getCallInfo(strArr, Integer.valueOf(i), strArr2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("composerSetNodesWithTags, inMic: ");
        sb.append(z);
        sb.append(" inMusic: ");
        sb.append(z2);
        sb.append(" useOutPlay: ");
        sb.append(z3);
        sb.append(" useOutPublish");
        sb.append(z4);
        AVLog.logKibana(4, "FilterManager", StringBuilderCache.release(sb), null);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.40
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    boolean z5 = z;
                    if (!z5 && !z2) {
                        FilterManager.this.composerSetNodesWithTags(strArr, i, strArr2);
                    } else {
                        FilterManager.this.setupAudioGraphStickerContext(z5, z2, z3, z4);
                        FilterManager.this.composerSetNodesWithTags(strArr, i, strArr2);
                    }
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerAppendNodesWithTags(final String[] strArr, final int i, final String[] strArr2, final boolean z, final boolean z2, final boolean z3, final boolean z4) {
        getCallInfo(strArr, Integer.valueOf(i), strArr2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("composerAppendNodesWithTags, inMic: ");
        sb.append(z);
        sb.append(" inMusic: ");
        sb.append(z2);
        sb.append(" useOutPlay: ");
        sb.append(z3);
        sb.append(" useOutPublish");
        sb.append(z4);
        AVLog.logKibana(4, "FilterManager", StringBuilderCache.release(sb), null);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.44
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    boolean z5 = z;
                    if (!z5 && !z2) {
                        FilterManager.this.composerAppendNodesWithTags(strArr, i, strArr2);
                    } else {
                        FilterManager.this.setupAudioGraphStickerContext(z5, z2, z3, z4);
                        FilterManager.this.composerAppendNodesWithTags(strArr, i, strArr2);
                    }
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.filter.IFilterManager
    public int composerAppendNodesWithTags(final String[] strArr, final int i, final String[] strArr2, final boolean z, final boolean z2, final boolean z3, final boolean z4, final float f, final float f2) {
        getCallInfo(strArr, Integer.valueOf(i), strArr2);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("composerAppendNodesWithTags, inMic: ");
        sb.append(z);
        sb.append(" inMusic: ");
        sb.append(z2);
        sb.append(" useOutPlay: ");
        sb.append(z3);
        sb.append(" useOutPublish");
        sb.append(z4);
        AVLog.logKibana(4, "FilterManager", StringBuilderCache.release(sb), null);
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.43
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    boolean z5 = z;
                    if (!z5 && !z2) {
                        FilterManager.this.composerAppendNodesWithTags(strArr, i, strArr2);
                    } else {
                        FilterManager.this.setupAudioGraphStickerContext(z5, z2, z3, z4, f, f2);
                        FilterManager.this.composerAppendNodesWithTags(strArr, i, strArr2);
                    }
                }
            }
        });
        return 0;
    }

    public void configEffect(final int i, final int i2, final String str, final String str2, final boolean z, final boolean z2, final String str3, final AssetManager assetManager, final Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Config effect: width ");
        sb.append(i);
        sb.append(", height ");
        sb.append(i2);
        sb.append(", model ");
        sb.append(str);
        sb.append(", useTTFaceDetect ");
        sb.append(z);
        sb.append(", useNewEngine ");
        sb.append(z2);
        sb.append(", platformConfig ");
        sb.append(str3);
        sb.append(", assetManager ");
        sb.append(assetManager);
        sb.append(", resourceFinder ");
        sb.append(obj);
        AVLog.ioi("FilterManager", StringBuilderCache.release(sb));
        this.mHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.7
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (FilterManager.this.isValid()) {
                    Object obj2 = obj;
                    if (obj2 != null) {
                        FilterManager.this.mEffect.setResourceFinder(obj2);
                    }
                    AssetManager assetManager2 = assetManager;
                    if (assetManager2 != null) {
                        FilterManager.this.mEffect.setAssetManager(assetManager2);
                    }
                    FilterManager.this.mEffect.configEffect(i, i2, str, str2, z, z2, str3);
                    IVideoEffectProcessor.EffectMsgListener effectMsgListener = FilterManager.this.mMsgListener;
                    if (effectMsgListener != null) {
                        effectMsgListener.onMessageReceived(2139095041, 0, 0, null);
                    }
                }
            }
        });
    }

    public FilterManager(IInputAudioStream iInputAudioStream, Context context, Handler handler, final IVideoEffectProcessor iVideoEffectProcessor, final AudioDeviceModule audioDeviceModule, int i, boolean z, int i2, boolean z2, int i3, boolean z3, boolean z4, final boolean z5, boolean z6, boolean z7) throws JSONException {
        Handler handler2;
        this.mAudioEffectLock = new Object();
        this.mWorkHandler = null;
        this.mRecognizeIsEnable = false;
        this.mAudioGraphStickerIsEnable = false;
        this.mEnableOptimizeAudioMicObserver = false;
        this.mExtrDataFlags = 0L;
        this.mExtraDataGop = 0;
        this.mNoExtraSendFrameCounts = 0;
        this.mRawVideoDumpers = new VideoDumpProxy.RawVideoDumperProxy[2];
        this.mShowRoiRegion = false;
        this.mStretchRoi = false;
        this.catchMediaTaskMax = 0;
        this.mCatchVideoTasks = new ArrayList<>();
        this.mVideoAnalysisCycle = -1;
        this.mVideoAnalysisSitiMaxFrameArea = 0;
        this.mEffectAudioVolume = 1.0f;
        this.mKeepVideoCatcherAlive = false;
        this.mFindContourListener = null;
        this.mEnableFindContour = false;
        this.mVpassEnableFindContour = true;
        this.mContourDataCallBack = null;
        this.mContourDataSendInterval = 1;
        this.mContourInfoInteractId = "";
        this.mSendContourInfoType = 2;
        this.mCurrentOut2dTex = -1;
        this.mProcessErrorCount = 0;
        this.mSEIPayloadListener = null;
        this.mEnableSeiProcessor = false;
        this.mSeiProcessorInterval = -1;
        this.mSeiProcessorSendRoi = false;
        this.mRoiSwitch = 0;
        this.mBmfMgr = BmfFilterManager.createDummy();
        this.mVqscoreSwitch = 0;
        this.mAlgorithmProcessor = null;
        this.mEnableThreeBuffer = false;
        this.mEnableOesTo2DAsync = false;
        this.mEnableDropFrameWhenNoBuffer = false;
        this.mEnableVideoBlackFrameCheck = false;
        this.mBlackFrameBlockSize = 4;
        this.mBlackFrameDetectThreshold = 10;
        this.mBlackFrameCounter = 0;
        this.mBlackFrameCountBeforeEffect = 0;
        this.mBlackFrameCountAfterEffect = 0;
        this.mBlackFrameDetectResult = 0;
        this.mOriginAudioRenderQuirks = 0L;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mKaraokFilter = null;
        this.mUseExternalEffect = false;
        this.mBgModeLastFrameUseProcessedFrame = false;
        this.mSkipAllVideoProcess = false;
        this.mProcessedBuffer = null;
        this.mContext = context;
        int i4 = i > 0 ? i : 4;
        this.mBufferPoolMaxSize = i4;
        this.mProcessType = i2;
        initSeiProcessor(z2, i3, z3);
        if (i2 == 3) {
            handler2 = null;
        } else {
            handler2 = handler;
        }
        initGlThread(handler2);
        this.mAdm = audioDeviceModule;
        this.mAudioStreamObserver = iInputAudioStream;
        this.mEnableFixEffectAudioIssue = z7;
        this.mYuvConvertHandler = z4 ? GLThreadManager.getMainGlHandle() : null;
        this.mOrientationListener = new AlbumOrientationEventListener(context);
        this.mEnableAudioDriverPictureV2 = z6;
        this.mUseExternalEffect = z5;
        this.mErrorListener = new IFilterManager.ErrorListener() { // from class: X.0OgT
            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager.ErrorListener
            public final void onError(int i5, String str) {
                FilterManager.lambda$new$0(i5, str);
            }
        };
        ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.livestreamv2.filter.FilterManager.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IInputAudioStream iInputAudioStream2;
                if (z5) {
                    FilterManager.this.mEffect = new ExternalEffectBridge.ExternalEffectBridgeFilterManager(audioDeviceModule);
                } else {
                    IVideoEffectProcessor iVideoEffectProcessor2 = iVideoEffectProcessor;
                    if (iVideoEffectProcessor2 != null) {
                        FilterManager.this.mEffect = iVideoEffectProcessor2;
                    }
                    FilterManager.this.mEffect = new EffectWrapper(audioDeviceModule);
                }
                if (!FilterManager.this.mEffect.valid()) {
                    FilterManager.this.mEffect.release();
                    FilterManager.this.mEffect = null;
                    return;
                }
                AudioDeviceModule.AudioRenderSink effectAudioRender = FilterManager.this.mEffect.getEffectAudioRender();
                if (effectAudioRender != null && (iInputAudioStream2 = FilterManager.this.mAudioStreamObserver) != null) {
                    effectAudioRender.setAudioTrack(iInputAudioStream2.getAudioTrack());
                    effectAudioRender.setVolume(FilterManager.this.mEffectAudioVolume);
                    AudioMixer.AudioMixerDescription mixerDescription = FilterManager.this.mAudioStreamObserver.getMixerDescription();
                    FilterManager filterManager = FilterManager.this;
                    mixerDescription.volumeCoeff = filterManager.mEffectAudioVolume;
                    filterManager.mAudioStreamObserver.start();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Using Effect info ");
                sb.append(FilterManager.this.mEffect.name());
                sb.append(" ");
                sb.append(FilterManager.this.mEffect.getEffectVersion());
                AVLog.iow("FilterManager", StringBuilderCache.release(sb));
                FilterManager.this.mOffscreenDraw = new GlRenderDrawer();
                FilterManager filterManager2 = FilterManager.this;
                if (filterManager2.mEnableAudioDriverPictureV2) {
                    filterManager2.mAudioDrivePicture = new AudioDrivePicture(filterManager2.mEnableFixEffectAudioIssue);
                }
            }
        });
        this.mBufferPool = new FilterVideoBufferPool(i4, z);
        this.mCropBufferPool = new FilterVideoBufferPool(3, z);
        this.mBmfMgr = new BmfFilterManager(handler);
    }
}
