package com.ss.avframework.livestreamv2.core;

import O.O;
import X.InterfaceC627330OcK;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.media.AudioManager;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AndroidRuntimeException;
import android.util.Log;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.velivepusher.app.LiveCoreApp;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.SurfaceWithExtData;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.capture.audio.AudioRecordThread;
import com.ss.avframework.effect.IVideoEffectProcessor;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.engine.MediaSource;
import com.ss.avframework.engine.MediaTrack;
import com.ss.avframework.engine.SITICalculator;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.engine.VsyncModule;
import com.ss.avframework.livestreamv2.IInputAudioStream;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.IPreMixControl;
import com.ss.avframework.livestreamv2.LiveStream;
import com.ss.avframework.livestreamv2.LiveStreamBuilder;
import com.ss.avframework.livestreamv2.LiveStreamOption;
import com.ss.avframework.livestreamv2.LiveStreamReport;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.livestreamv2.capture.IExternalCameraControl;
import com.ss.avframework.livestreamv2.control.IVideoCapturerControl;
import com.ss.avframework.livestreamv2.core.ILayerControlExt;
import com.ss.avframework.livestreamv2.core.LayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.core.LiveCoreImpl;
import com.ss.avframework.livestreamv2.core.audiorecord.IAudioRecordManager;
import com.ss.avframework.livestreamv2.filter.BmfFilterManager;
import com.ss.avframework.livestreamv2.filter.FilterManager;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.log.ILogUploader;
import com.ss.avframework.livestreamv2.log.LiveStreamLogService;
import com.ss.avframework.livestreamv2.recorder.IRecorderManager;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.livestreamv2.render.RenderFilter;
import com.ss.avframework.livestreamv2.render.RenderViewFactory;
import com.ss.avframework.livestreamv2.utils.DeprecatedLogReportHelper;
import com.ss.avframework.livestreamv2.utils.PrivacyCertManager;
import com.ss.avframework.livestreamv2.utils.TimerTaskUtils;
import com.ss.avframework.mixer.AudioMixer;
import com.ss.avframework.mixer.Mixer;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.RenderVideoSink;
import com.ss.avframework.player.IAVPlayer;
import com.ss.avframework.transport.BandwidthCoordinator;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.MatrixUtil;
import com.ss.avframework.utils.MiscUtils;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;
import com.ss.optimizer.live.sdk.dns.IDns;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import javax.microedition.khronos.egl.EGLContext;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class LiveCoreImpl extends LiveCore implements AudioDeviceModule.Observer, LiveCore.ILiveCoreVideoFrameAvailableListener, ILiveStream.IAudioFrameAvailableListener, InterfaceC627330OcK {
    public static final ConcurrentLinkedQueue<String> callStatcks = new ConcurrentLinkedQueue<>();
    public String currentCallStack;
    public IAudioDeviceControl mAudioDeviceControl;
    public ILiveStream.ILiveStreamAudioDeviceInfoListener mAudioDeviceInfoListener;
    public AudioDeviceModule mAudioDeviceModule;
    public ILayerControlExt.ILayerExt mCameraStreamLayer;
    public VideoSink mCameraVideoSink;
    public View mDisplayView;
    public boolean mEnableScreenAudioCaptureEchoCancellation;
    public EncoderStreamCallback mEncoderStreamCallback;
    public ILiveStream.ILiveStreamErrorListener mErrorListener;
    public ILiveStream.ILiveStreamInfoListener mInfoListener;
    public LiveCore.ILiveForInteractListener mInteractEngineListener;
    public ILayerControlExt mLayerControl;
    public ILiveStream mLiveStream;
    public LiveStreamLogService mLiveStreamLogService;
    public String mLocalRenderName;
    public SafeHandlerThread mLogUploadThread;
    public Handler mLogUploadThreadHandler;
    public RenderFilter mRenderFilter;
    public RenderView mRenderView;
    public final LiveCoreRoiSwitch mRoiSwitch;
    public ScreenAudioPlaybackObserver mScreenAudioPlaybackObserver;
    public long mStartTimeMs;
    public SurfaceCallbackManager mSurfaceCallbackManager;
    public int mVideoCaptureDeviceType;
    public Handler mVideoCaptureHandler;
    public GLThread mVideoCaptureThread;
    public boolean mVideoCaptureThreadSelfCreate;
    public boolean mVideoMixDirectDisplay;
    public SafeHandlerThread mWorkThread;
    public Handler mWorkThreadHandler;
    public final List<ILiveStream.ITextureFrameAvailableListener> mTextureFrameListeners = new ArrayList();
    public final List<ILiveStream.IAudioFrameAvailableListener> mAudioFrameListeners = new ArrayList();
    public final Object mTextureFrameListenersFence = new Object();
    public final Object mAudioFrameListenersFence = new Object();
    public boolean mCameraFirstReport = true;
    public boolean mIsPause = false;
    public final AtomicBoolean mReleasing = new AtomicBoolean(false);
    public final LiveStreamReport mLiveStreamReport = new LiveStreamReport();
    public long mLastReportTime = 0;
    public boolean mDisplayPlanarRender = false;
    public int mQuality = 1;
    public boolean mSupportEarMonitor = false;
    public boolean mIsMicRunning = false;
    public boolean mIsCameraRunning = false;
    public boolean mIsScreenCaptureRunning = false;
    public boolean mIsPushingBlackFrame = false;
    public boolean mIsOnlySendSeiToRTC = false;
    public volatile int mLastWidth = -1;
    public volatile int mLastHeight = -1;
    public volatile int mLastMaxVideoBw = -1;
    public volatile int mLastMinVideoBw = -1;
    public volatile int mLastMinAudioBw = -1;
    public volatile int mLastFps = -1;
    public final AtomicInteger reportNetworkQualityStatus = new AtomicInteger(0);

    /* renamed from: com_ss_avframework_livestreamv2_core_LiveCoreImpl_-124392135_com_ss_avframework_livestreamv2_core_LiveCoreImpl_resume, reason: not valid java name */
    public static void m1002x8a23ddff(LiveCoreImpl liveCoreImpl) {
        if (HeliosOptimize.shouldSkip(9200026, liveCoreImpl)) {
            liveCoreImpl.resume();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200026, liveCoreImpl, objArr)) {
            liveCoreImpl.resume();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-124392135);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200026, "com/ss/avframework/livestreamv2/core/LiveCoreImpl", "resume", liveCoreImpl, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCoreImpl.resume();
    }

    /* renamed from: com_ss_avframework_livestreamv2_core_LiveCoreImpl_-1498552199_com_ss_avframework_livestreamv2_core_LiveCoreImpl_stopVideoCapture, reason: not valid java name */
    public static void m1003x88eb8446(LiveCoreImpl liveCoreImpl) {
        if (HeliosOptimize.shouldSkip(9200019, liveCoreImpl)) {
            liveCoreImpl.stopVideoCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200019, liveCoreImpl, objArr)) {
            liveCoreImpl.stopVideoCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(-1498552199);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200019, "com/ss/avframework/livestreamv2/core/LiveCoreImpl", "stopVideoCapture", liveCoreImpl, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCoreImpl.stopVideoCapture();
    }

    /* renamed from: com_ss_avframework_livestreamv2_core_LiveCoreImpl_-1903987987_com_ss_avframework_livestreamv2_core_LiveCoreImpl_setAudioMute, reason: not valid java name */
    public static void m1004x5484853c(LiveCoreImpl liveCoreImpl, boolean z, Object obj) {
        if (HeliosOptimize.shouldSkip(9200025, liveCoreImpl)) {
            liveCoreImpl.setAudioMute(z, obj);
            return;
        }
        Object[] objArr = {Boolean.valueOf(z), obj};
        if (HeliosOptimize.shouldSkip(9200025, liveCoreImpl, objArr)) {
            liveCoreImpl.setAudioMute(z, obj);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(ZLjava/lang/Object;)V");
        extraInfo.setHashTokenValue(-1903987987);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200025, "com/ss/avframework/livestreamv2/core/LiveCoreImpl", "setAudioMute", liveCoreImpl, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCoreImpl.setAudioMute(z, obj);
    }

    public static void com_ss_avframework_livestreamv2_core_LiveCoreImpl_1033448228_com_ss_avframework_livestreamv2_core_LiveCoreImpl_switchVideoCapture(LiveCoreImpl liveCoreImpl, int i) {
        if (HeliosOptimize.shouldSkip(9200021, liveCoreImpl)) {
            liveCoreImpl.switchVideoCapture(i);
            return;
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(9200021, liveCoreImpl, objArr)) {
            liveCoreImpl.switchVideoCapture(i);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)V");
        extraInfo.setHashTokenValue(1033448228);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200021, "com/ss/avframework/livestreamv2/core/LiveCoreImpl", "switchVideoCapture", liveCoreImpl, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCoreImpl.switchVideoCapture(i);
    }

    public static void com_ss_avframework_livestreamv2_core_LiveCoreImpl_1357214910_com_ss_avframework_livestreamv2_core_LiveCoreImpl_stopAudioCapture(LiveCoreImpl liveCoreImpl) {
        if (HeliosOptimize.shouldSkip(9200024, liveCoreImpl)) {
            liveCoreImpl.stopAudioCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200024, liveCoreImpl, objArr)) {
            liveCoreImpl.stopAudioCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1357214910);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200024, "com/ss/avframework/livestreamv2/core/LiveCoreImpl", "stopAudioCapture", liveCoreImpl, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCoreImpl.stopAudioCapture();
    }

    public static void com_ss_avframework_livestreamv2_core_LiveCoreImpl_1900629267_com_ss_avframework_livestreamv2_core_LiveCoreImpl_release(LiveCoreImpl liveCoreImpl) {
        if (HeliosOptimize.shouldSkip(9200022, liveCoreImpl)) {
            liveCoreImpl.release();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200022, liveCoreImpl, objArr)) {
            liveCoreImpl.release();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(1900629267);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200022, "com/ss/avframework/livestreamv2/core/LiveCoreImpl", BuildConfig.BUILD_TYPE, liveCoreImpl, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCoreImpl.release();
    }

    public static void com_ss_avframework_livestreamv2_core_LiveCoreImpl_2028672217_com_ss_avframework_livestreamv2_core_LiveCoreImpl_startVideoCapture(LiveCoreImpl liveCoreImpl) {
        if (HeliosOptimize.shouldSkip(9200018, liveCoreImpl)) {
            liveCoreImpl.startVideoCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200018, liveCoreImpl, objArr)) {
            liveCoreImpl.startVideoCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(2028672217);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200018, "com/ss/avframework/livestreamv2/core/LiveCoreImpl", "startVideoCapture", liveCoreImpl, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCoreImpl.startVideoCapture();
    }

    public static void com_ss_avframework_livestreamv2_core_LiveCoreImpl_302184931_com_ss_avframework_livestreamv2_core_LiveCoreImpl_setAudioMute(LiveCoreImpl liveCoreImpl, boolean z) {
        if (HeliosOptimize.shouldSkip(9200025, liveCoreImpl)) {
            liveCoreImpl.setAudioMute(z);
            return;
        }
        Object[] objArr = {Boolean.valueOf(z)};
        if (HeliosOptimize.shouldSkip(9200025, liveCoreImpl, objArr)) {
            liveCoreImpl.setAudioMute(z);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Z)V");
        extraInfo.setHashTokenValue(302184931);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200025, "com/ss/avframework/livestreamv2/core/LiveCoreImpl", "setAudioMute", liveCoreImpl, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCoreImpl.setAudioMute(z);
    }

    public static void com_ss_avframework_livestreamv2_core_LiveCoreImpl_334983287_com_ss_avframework_livestreamv2_core_LiveCoreImpl_stop(LiveCoreImpl liveCoreImpl) {
        if (HeliosOptimize.shouldSkip(9200027, liveCoreImpl)) {
            liveCoreImpl.stop();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200027, liveCoreImpl, objArr)) {
            liveCoreImpl.stop();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(334983287);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200027, "com/ss/avframework/livestreamv2/core/LiveCoreImpl", "stop", liveCoreImpl, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCoreImpl.stop();
    }

    public static void com_ss_avframework_livestreamv2_core_LiveCoreImpl_334983287_com_ss_avframework_livestreamv2_core_LiveCoreImpl_stopAudioCapture(LiveCoreImpl liveCoreImpl) {
        if (HeliosOptimize.shouldSkip(9200024, liveCoreImpl)) {
            liveCoreImpl.stopAudioCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200024, liveCoreImpl, objArr)) {
            liveCoreImpl.stopAudioCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(334983287);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200024, "com/ss/avframework/livestreamv2/core/LiveCoreImpl", "stopAudioCapture", liveCoreImpl, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCoreImpl.stopAudioCapture();
    }

    public static void com_ss_avframework_livestreamv2_core_LiveCoreImpl_334983287_com_ss_avframework_livestreamv2_core_LiveCoreImpl_stopVideoCapture(LiveCoreImpl liveCoreImpl) {
        if (HeliosOptimize.shouldSkip(9200019, liveCoreImpl)) {
            liveCoreImpl.stopVideoCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200019, liveCoreImpl, objArr)) {
            liveCoreImpl.stopVideoCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(334983287);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200019, "com/ss/avframework/livestreamv2/core/LiveCoreImpl", "stopVideoCapture", liveCoreImpl, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCoreImpl.stopVideoCapture();
    }

    public static void com_ss_avframework_livestreamv2_core_LiveCoreImpl_589472030_com_ss_avframework_livestreamv2_core_LiveCoreImpl_startAudioCapture(LiveCoreImpl liveCoreImpl) {
        if (HeliosOptimize.shouldSkip(9200023, liveCoreImpl)) {
            liveCoreImpl.startAudioCapture();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200023, liveCoreImpl, objArr)) {
            liveCoreImpl.startAudioCapture();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(589472030);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200023, "com/ss/avframework/livestreamv2/core/LiveCoreImpl", "startAudioCapture", liveCoreImpl, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCoreImpl.startAudioCapture();
    }

    public static void com_ss_avframework_livestreamv2_core_LiveCoreImpl_916474626_com_ss_avframework_livestreamv2_core_LiveCoreImpl_pause(LiveCoreImpl liveCoreImpl) {
        if (HeliosOptimize.shouldSkip(9200020, liveCoreImpl)) {
            liveCoreImpl.pause();
            return;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(9200020, liveCoreImpl, objArr)) {
            liveCoreImpl.pause();
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()V");
        extraInfo.setHashTokenValue(916474626);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(9200020, "com/ss/avframework/livestreamv2/core/LiveCoreImpl", "pause", liveCoreImpl, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        liveCoreImpl.pause();
    }

    public static /* synthetic */ SurfaceCallbackManager lambda$semisugar$$init$$0() {
        return new SurfaceCallbackManager();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.engine.AudioDeviceModule.AudioDeviceStatusObserver
    public void audioDeviceStatus(String str) {
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public SITICalculator getSITICalculator() {
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public AudioDeviceModule getADM() {
        return this.mAudioDeviceModule;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public IAudioDeviceControl getAudioDeviceControl() {
        return this.mAudioDeviceControl;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public View getCurrentDisplay() {
        return this.mDisplayView;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public ILayerControl getLayerControl() {
        return this.mLayerControl;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public String getLocalRenderName() {
        return this.mLocalRenderName;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int getVideoCaptureDevice() {
        return this.mVideoCaptureDeviceType;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean isCameraRunning() {
        return this.mIsCameraRunning;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean isMicRunning() {
        return this.mIsMicRunning;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean isPushingBlackFrame() {
        return this.mIsPushingBlackFrame;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean isScreenCaptureRunning() {
        return this.mIsScreenCaptureRunning;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void startVideoCapture() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.startVideoCapture();
        }
    }

    public static class EncoderStreamCallback extends VideoSink {
        public final ILayerControlExt.ILayerExt mEncodeDirectLayer;
        public final WeakReference<LiveStream> mLiveStream;

        @Override // com.ss.avframework.engine.VideoSink
        public void OnDiscardedFrame() {
        }

        @Override // com.bytedance.velivepusher.engine.NativeObject
        public synchronized void release() {
            this.mEncodeDirectLayer.dispose();
        }

        @Override // com.ss.avframework.engine.VideoSink
        public void onFrame(VideoFrame videoFrame) {
            ILayerControlExt.ILayerExt iLayerExt = this.mEncodeDirectLayer;
            if (iLayerExt instanceof LayerControl.DirectLayer) {
                ((LayerControl.Layer) iLayerExt).renderFrame(videoFrame);
            }
        }

        public void enableVideoMixDirectDisplay(boolean z) {
            this.mEncodeDirectLayer.setEnable(z);
            LiveStream liveStream = this.mLiveStream.get();
            if (liveStream != null) {
                if (z) {
                    liveStream.addMediaEncoderStreamVideoSink(this);
                } else {
                    liveStream.removeMediaEncoderStreamVideoSink(this);
                }
            }
        }

        public EncoderStreamCallback(ILayerControlExt iLayerControlExt, LiveStream liveStream) {
            this.mEncodeDirectLayer = iLayerControlExt.createLayerExt("MediaEncodeStream", VideoMixer.VideoMixerDescription.FILL(), 0, 0, 4);
            this.mLiveStream = new WeakReference<>(liveStream);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean audioMute() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null && iLiveStream.audioMute()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public int getAudioBitrate() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            return iLiveStream.getAudioBitrate();
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IAudioFilterManager getAudioFilterMgr() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return null;
        }
        return iLiveStream.getAudioFilterMgr();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IAudioRecordManager getAudioRecorderMgr() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return null;
        }
        return iLiveStream.getAudioRecorderMgr();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IExternalCameraControl getExternalCameraController() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            return iLiveStream.getExternalCameraController();
        }
        return null;
    }

    public synchronized Object[] getLiveCoreCallStacks() {
        return callStatcks.toArray();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public LiveStreamOption getOption() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return null;
        }
        return iLiveStream.getOption();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputAudioStream getOriginInputAudioStream() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return null;
        }
        return iLiveStream.getOriginInputAudioStream();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputVideoStream getOriginInputVideoStream() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return null;
        }
        return iLiveStream.getOriginInputVideoStream();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IPreMixControl getPreMixControl() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            return iLiveStream.getPreMixControl();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IRecorderManager getRecorderMgr() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return null;
        }
        return iLiveStream.getRecorderMgr();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public int getScreenAudioLevel() {
        ScreenAudioPlaybackObserver screenAudioPlaybackObserver = this.mScreenAudioPlaybackObserver;
        if (screenAudioPlaybackObserver != null) {
            return screenAudioPlaybackObserver.getPowerDb();
        }
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public List<String> getUrls() {
        LiveStream liveStream = (LiveStream) this.mLiveStream;
        if (liveStream != null) {
            return liveStream.getUrls();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IVideoCapturerControl getVideoCapturerControl() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return null;
        }
        return iLiveStream.getVideoCapturerControl();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IFilterManager getVideoFilterMgr() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return null;
        }
        return iLiveStream.getVideoFilterMgr();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public VsyncModule getVsyncModule() {
        LiveStream liveStream = (LiveStream) this.mLiveStream;
        if (liveStream != null) {
            return liveStream.getEncodeStreamVsyncModule();
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean isStreaming() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            return iLiveStream.isStreaming();
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void requestKeyFrame() {
        LiveStream liveStream = (LiveStream) this.mLiveStream;
        if (liveStream != null) {
            liveStream.requestKeyFrame();
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void startAudioCapture() {
        AVLog.onLiveCoreAPI("startAudioCapture", "");
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.startAudioCapture();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public int startAudioPlayer() {
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.10
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule audioDeviceModule = LiveCoreImpl.this.mAudioDeviceModule;
                if (audioDeviceModule != null) {
                    int iStartPlayer = audioDeviceModule.startPlayer();
                    if (iStartPlayer != 0) {
                        LiveCoreImpl.this.reportLiveCoreError(8, iStartPlayer, new Exception("ADM startPlayer error"));
                    } else {
                        LiveCoreImpl.this.reportLiveCoreInfo(18, 0, 0);
                    }
                }
            }
        });
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void stop() {
        stopReportNetworkQuality();
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.stop();
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void stopAudioCapture() {
        AVLog.onLiveCoreAPI("stopAudioCapture", "");
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.stopAudioCapture();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public int stopAudioPlayer() {
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.11
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AudioDeviceModule audioDeviceModule = LiveCoreImpl.this.mAudioDeviceModule;
                if (audioDeviceModule != null) {
                    int iStopPlayer = audioDeviceModule.stopPlayer();
                    if (iStopPlayer != 0) {
                        LiveCoreImpl.this.reportLiveCoreError(8, iStopPlayer, new Exception("ADM stopPlayer error"));
                    } else {
                        LiveCoreImpl.this.reportLiveCoreInfo(19, 0, 0);
                    }
                }
            }
        });
        return 0;
    }

    public static class LiveCoreRoiSwitch extends LiveStream.RoiSwitch {
        public volatile HashSet<Integer> roiMap;

        @Override // com.ss.avframework.livestreamv2.LiveStream.RoiSwitch
        public boolean shouldOpenRoi() {
            if (!super.shouldOpenRoi() && this.roiMap.isEmpty()) {
                return false;
            }
            return true;
        }

        public LiveCoreRoiSwitch(LiveStream liveStream) {
            super(liveStream);
            this.roiMap = new HashSet<>();
        }

        public void changeRoiMap(int i, boolean z) {
            synchronized (this.roiMap) {
                if (!z) {
                    this.roiMap.remove(Integer.valueOf(i));
                } else {
                    this.roiMap.add(Integer.valueOf(i));
                }
            }
            checkRoiSwitch();
        }
    }

    private void checkFixedSize() {
        LiveCore.Builder internalBuilder = getInternalBuilder();
        ILayerControlExt iLayerControlExt = this.mLayerControl;
        if (internalBuilder.getPushBase().enable_render_fixed_size && iLayerControlExt != null) {
            iLayerControlExt.setTargetFixedMaxSize(internalBuilder.getVideoWidth(), internalBuilder.getVideoHeight());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$getLiveStreamInfo$5() {
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            int micVolumedB = (int) audioDeviceModule.getMicVolumedB();
            synchronized (this.mLiveStreamReport) {
                this.mLiveStreamReport.setADMMicVolumedB(micVolumedB);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$unregisterScreenAudioPlayBack$3() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.unregisterScreenAudioPlayBack();
        }
        ScreenAudioPlaybackObserver screenAudioPlaybackObserver = this.mScreenAudioPlaybackObserver;
        if (screenAudioPlaybackObserver != null) {
            screenAudioPlaybackObserver.release();
            this.mScreenAudioPlaybackObserver = null;
        }
    }

    private void startReportNetworkQuality() {
        if (!this.reportNetworkQualityStatus.compareAndSet(0, 1)) {
            return;
        }
        TimerTaskUtils.addTask(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (LiveCoreImpl.this.reportNetworkQualityStatus.compareAndSet(1, 2)) {
                    runInternal();
                    LiveCoreImpl.this.reportNetworkQualityStatus.compareAndSet(2, 1);
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0067  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0069  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            private void runInternal() {
                /*
                    r8 = this;
                    com.ss.avframework.livestreamv2.core.LiveCoreImpl r0 = com.ss.avframework.livestreamv2.core.LiveCoreImpl.this
                    com.ss.avframework.livestreamv2.core.LiveCore$Builder r5 = r0.getBuilder()
                    com.ss.avframework.livestreamv2.core.LiveCoreImpl r0 = com.ss.avframework.livestreamv2.core.LiveCoreImpl.this
                    com.ss.avframework.livestreamv2.ILiveStream r7 = r0.mLiveStream
                    boolean r0 = r7 instanceof com.ss.avframework.livestreamv2.LiveStream
                    if (r0 != 0) goto Lf
                    return
                Lf:
                    int r4 = r5.getVideoFps()
                    java.lang.String r0 = "estream_transport_real_fps"
                    double r0 = r7.getStaticsInfoWithKey(r0)
                    int r3 = (int) r0
                    java.lang.String r0 = "estream_transport_real_bps"
                    double r0 = r7.getStaticsInfoWithKey(r0)
                    int r2 = (int) r0
                    com.ss.avframework.livestreamv2.core.LiveCoreImpl r1 = com.ss.avframework.livestreamv2.core.LiveCoreImpl.this
                    r0 = 102(0x66, float:1.43E-43)
                    r6 = 1
                    r1.reportLiveCoreInfo(r0, r6, r3)
                    com.ss.avframework.livestreamv2.core.LiveCoreImpl r1 = com.ss.avframework.livestreamv2.core.LiveCoreImpl.this
                    r0 = 103(0x67, float:1.44E-43)
                    r1.reportLiveCoreInfo(r0, r6, r2)
                    boolean r0 = r5.isEnableNewNetWorkQuality()
                    r5 = 2
                    r1 = 3
                    if (r0 != 0) goto L4c
                    int r0 = r4 * 2
                    int r0 = r0 / r1
                    if (r3 > r0) goto L69
                    if (r0 < r3) goto L67
                    int r4 = r4 / r1
                    if (r3 <= r4) goto L67
                L42:
                    com.ss.avframework.livestreamv2.core.LiveCoreImpl r1 = com.ss.avframework.livestreamv2.core.LiveCoreImpl.this
                    r1.mQuality = r5
                    r0 = 101(0x65, float:1.42E-43)
                    r1.reportLiveCoreInfo(r0, r6, r5)
                    return
                L4c:
                    com.ss.avframework.livestreamv2.LiveStream r7 = (com.ss.avframework.livestreamv2.LiveStream) r7
                    r0 = 3000(0xbb8, float:4.204E-42)
                    long r3 = r7.getInt64Value(r0)
                    r1 = 3
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 == 0) goto L69
                    r1 = 4
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 == 0) goto L69
                    r1 = 2
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 != 0) goto L67
                    goto L42
                L67:
                    r5 = 3
                    goto L42
                L69:
                    r5 = 1
                    goto L42
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.core.LiveCoreImpl.AnonymousClass2.runInternal():void");
            }
        }, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, "ReportNetworkQuality");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputAudioStream createInputAudioStream() {
        AVLog.onLiveCoreAPI("createInputAudioStream", "");
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return null;
        }
        return iLiveStream.createInputAudioStream();
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputVideoStream createInputVideoStream() {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return null;
        }
        return iLiveStream.createInputVideoStream();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public LiveCore.Builder getInternalBuilder() {
        LiveStream liveStream = (LiveStream) this.mLiveStream;
        if (liveStream == null) {
            AVLog.ioe("LiveCoreImpl", "getInternalBuilder() while LiveStream is null", new AndroidRuntimeException("getInternalBuilder() while LiveStream is null"));
            return new LiveCore.Builder();
        }
        return (LiveCore.Builder) liveStream.getLiveStreamBuilder();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean getPreviewFitMode() {
        RenderView renderView = this.mRenderView;
        if (renderView != null) {
            return renderView.isFitMode();
        }
        ILayerControlExt iLayerControlExt = this.mLayerControl;
        if (iLayerControlExt != null) {
            return iLayerControlExt.isFitMode();
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void stopVideoCapture() {
        this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OcE
            @Override // java.lang.Runnable
            public final void run() {
                this.a.unregisterScreenAudioPlayBack();
            }
        });
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.stopVideoCapture();
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void unregisterScreenAudioPlayBack() {
        DeprecatedLogReportHelper.onUnregisterScreenAudioPlayBack();
        if (this.mScreenAudioPlaybackObserver != null) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OcC
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$unregisterScreenAudioPlayBack$3();
                }
            });
        }
    }

    private void stopReportNetworkQuality() {
        TimerTaskUtils.removeTask("ReportNetworkQuality");
        while (!this.reportNetworkQualityStatus.compareAndSet(1, 0) && this.reportNetworkQualityStatus.get() != 0) {
            try {
                Thread.sleep(10L);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.co.liv10", "stornetqua", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public IRenderFilter getRenderFilter() {
        ILayerControlExt iLayerControlExt = this.mLayerControl;
        if (iLayerControlExt != null && this.mRenderFilter == null) {
            this.mRenderFilter = new RenderFilter(this, iLayerControlExt.getRenderView(), this.mWorkThreadHandler);
            LiveCore.Builder builder = getBuilder();
            this.mRenderFilter.setDropFirstFrames(builder.getPushBase().renderFilterDropFirstFrames);
            this.mRenderFilter.setCrashFix(builder.getPushBase().renderFilterCrashFix);
        }
        return this.mRenderFilter;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public IAVPlayer createPlayer() {
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.avframework.livestreamv2.player.AVPlayer");
            Class<?> cls = Integer.TYPE;
            return (IAVPlayer) clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(IAudioDeviceControl.class, cls, cls).newInstance(this.mAudioDeviceControl, Integer.valueOf(getBuilder().getAudioSampleHZ()), Integer.valueOf(getBuilder().getAudioChannel()));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "cpla", "java/lang/Exception", ProfileManager.VERSION);
            AVLog.ioe("LiveCoreImpl", "Not found AVPlayer", e);
            return null;
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void pause() {
        AVLog.onLiveCoreAPI("pause", "");
        AVLog.ioi("LiveCoreImpl", "begin pause");
        this.mIsPause = true;
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.pause();
        }
        ILayerControlExt iLayerControlExt = this.mLayerControl;
        if (iLayerControlExt != null) {
            iLayerControlExt.pause();
        }
        AVLog.ioi("LiveCoreImpl", "end pause");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void resume() {
        AVLog.onLiveCoreAPI("resume", "");
        AVLog.ioi("LiveCoreImpl", "begin resume");
        this.mIsPause = false;
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.resume();
        }
        ILayerControlExt iLayerControlExt = this.mLayerControl;
        if (iLayerControlExt != null) {
            iLayerControlExt.resume();
        }
        AVLog.ioi("LiveCoreImpl", "end resume");
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void resetSdkParams() throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        if (getBuilder().getSdkParams() != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(getBuilder().getSdkParams());
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
        }
        AVLog.logKibana(4, "LiveCoreImpl", O.C("resetSdkParams:", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), null);
        try {
            JSONObject jSONObject = new JSONObject(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "PushBase");
            jSONObject2.put("width", getBuilder().getVideoWidth());
            jSONObject2.put("height", getBuilder().getVideoHeight());
            jSONObject2.put("cap_adapted_width", getBuilder().getVideoWidth());
            jSONObject2.put("cap_adapted_height", getBuilder().getVideoHeight());
            jSONObject2.put("bitrateRatio", 0.0d);
            jSONObject.put("PushBase", jSONObject2);
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "res6sdp", "java/lang/Exception", ProfileManager.VERSION);
        }
        updateSdkParams(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public org.json.JSONObject getDebugInfo() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 450
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.core.LiveCoreImpl.getDebugInfo():org.json.JSONObject");
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public synchronized void release() {
        GLThread gLThread;
        AVLog.onLiveCoreAPI(BuildConfig.BUILD_TYPE, "");
        AVLog.ioi("LiveCoreImpl", "begin release " + this);
        this.mReleasing.set(true);
        LiveCoreApp.setExceptionProcessor(null);
        postLiveCoreLog(false);
        unregisterScreenAudioPlayBack();
        this.mDisplayView = null;
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            ((LiveStream) iLiveStream).setAudioFrameAvailableListener(null);
            ((LiveStream) this.mLiveStream).setTextureFrameAvailableListener(null);
            ((LiveStream) this.mLiveStream).setRenderSink(null);
        }
        synchronized (this.mTextureFrameListenersFence) {
            this.mTextureFrameListeners.clear();
        }
        synchronized (this.mAudioFrameListenersFence) {
            this.mAudioFrameListeners.clear();
        }
        com_ss_avframework_livestreamv2_core_LiveCoreImpl_334983287_com_ss_avframework_livestreamv2_core_LiveCoreImpl_stopAudioCapture(this);
        com_ss_avframework_livestreamv2_core_LiveCoreImpl_334983287_com_ss_avframework_livestreamv2_core_LiveCoreImpl_stopVideoCapture(this);
        stopAudioPlayer();
        if (this.mRenderView != null) {
            ILiveStream iLiveStream2 = this.mLiveStream;
            if (iLiveStream2 instanceof LiveStream) {
                ((LiveStream) iLiveStream2).setRenderSink(null);
            }
        }
        com_ss_avframework_livestreamv2_core_LiveCoreImpl_334983287_com_ss_avframework_livestreamv2_core_LiveCoreImpl_stop(this);
        boolean z = getBuilder().getPushBase().releaseADMEarly;
        if (z) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderFilter renderFilter = LiveCoreImpl.this.mRenderFilter;
                    if (renderFilter != null) {
                        renderFilter.release();
                    }
                    LiveCoreImpl.this.mAudioDeviceModule.stopPlayer();
                    LiveCoreImpl.this.mAudioDeviceModule.stopRecording();
                    LiveCoreImpl.this.mAudioDeviceModule.setSyncRelease(true);
                    LiveCoreImpl.this.mAudioDeviceModule.release();
                    LiveCoreImpl liveCoreImpl = LiveCoreImpl.this;
                    liveCoreImpl.mAudioDeviceModule = null;
                    SurfaceCallbackManager surfaceCallbackManager = liveCoreImpl.mSurfaceCallbackManager;
                    liveCoreImpl.mSurfaceCallbackManager = null;
                    if (surfaceCallbackManager != null) {
                        surfaceCallbackManager.release();
                    }
                }
            });
        }
        ILiveStream iLiveStream3 = this.mLiveStream;
        if (iLiveStream3 != null) {
            iLiveStream3.release();
        }
        RenderView renderView = this.mRenderView;
        if (renderView != null) {
            renderView.release();
            this.mRenderView = null;
        }
        if (!z) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    RenderFilter renderFilter = LiveCoreImpl.this.mRenderFilter;
                    if (renderFilter != null) {
                        renderFilter.release();
                    }
                    LiveCoreImpl.this.mAudioDeviceModule.stopPlayer();
                    LiveCoreImpl.this.mAudioDeviceModule.stopRecording();
                    LiveCoreImpl.this.mAudioDeviceModule.release();
                    LiveCoreImpl liveCoreImpl = LiveCoreImpl.this;
                    liveCoreImpl.mAudioDeviceModule = null;
                    SurfaceCallbackManager surfaceCallbackManager = liveCoreImpl.mSurfaceCallbackManager;
                    liveCoreImpl.mSurfaceCallbackManager = null;
                    if (surfaceCallbackManager != null) {
                        surfaceCallbackManager.release();
                    }
                }
            });
        }
        final Object obj = new Object();
        final boolean[] zArr = {true};
        synchronized (obj) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: X.0Oc9
                @Override // java.lang.Runnable
                public final void run() {
                    LiveCoreImpl.lambda$release$1(obj, zArr);
                }
            });
            try {
                obj.wait(500L);
                if (zArr[0]) {
                    LiveStream.dumpJavaThreadStackIfNeed(ThreadMethodProxy.getLooperThread(this.mWorkThreadHandler.getLooper()), "LiveCoreImpl");
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "rel", "java/lang/InterruptedException", ProfileManager.VERSION);
            }
        }
        SafeHandlerThread safeHandlerThread = this.mWorkThread;
        if (safeHandlerThread != null) {
            SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThread);
            this.mWorkThread = null;
        }
        if (this.mVideoCaptureThreadSelfCreate && (gLThread = this.mVideoCaptureThread) != null) {
            SafeHandlerThreadPoolExecutor.unlockThread(gLThread);
            this.mVideoCaptureThread = null;
        }
        SafeHandlerThread safeHandlerThread2 = this.mLogUploadThread;
        if (safeHandlerThread2 != null) {
            SafeHandlerThreadPoolExecutor.unlockThread(safeHandlerThread2);
            this.mLogUploadThread = null;
        }
        IAudioDeviceControl iAudioDeviceControl = this.mAudioDeviceControl;
        if (iAudioDeviceControl != null) {
            ((AudioDeviceControl) iAudioDeviceControl).release();
            this.mAudioDeviceControl = null;
        }
        ILayerControlExt iLayerControlExt = this.mLayerControl;
        if (iLayerControlExt != null) {
            ((LayerControl) iLayerControlExt).release();
            this.mLayerControl = null;
        }
        VideoSink videoSink = this.mCameraVideoSink;
        if (videoSink != null) {
            videoSink.release();
            this.mCameraVideoSink = null;
        }
        this.mWorkThread = null;
        this.mVideoCaptureThread = null;
        this.mLogUploadThread = null;
        this.mInfoListener = null;
        this.mErrorListener = null;
        this.mLiveStream = null;
        this.mWarningListener = null;
        this.mAudioDeviceInfoListener = null;
        this.mLiveStreamLogService.release();
        Mixer.releaseAllThread();
        VideoMixer.decGLEnvRef();
        ConcurrentLinkedQueue<String> concurrentLinkedQueue = callStatcks;
        synchronized (concurrentLinkedQueue) {
            String str = this.currentCallStack;
            if (str != null) {
                concurrentLinkedQueue.remove(str);
                this.currentCallStack = null;
            }
            Iterator<String> it = concurrentLinkedQueue.iterator();
            while (it.hasNext()) {
                AVLog.ioi("LiveCoreImpl", "current remain livecores:" + it.next());
            }
        }
        AVLog.ioi("LiveCoreImpl", "end release " + this + ": " + callStatcks.size());
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void registerInteractListener(LiveCore.ILiveForInteractListener iLiveForInteractListener) {
        this.mInteractEngineListener = iLiveForInteractListener;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setRadioModeBgBitmap(Bitmap bitmap) {
        setBackGroundPhotoPath(bitmap);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enableScreenAudioCaptureStereo$2(boolean z) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.enableScreenAudioCaptureStereo(z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setSeiCurrentShiftDiffTime$4(long j) {
        this.mLiveStream.setSeiCurrentShiftDiffTime(j);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void addCaptureAdaptedSizeChangedCallback(ILiveStream.CaptureAdaptedSizeChangedCallback captureAdaptedSizeChangedCallback) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.addCaptureAdaptedSizeChangedCallback(captureAdaptedSizeChangedCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void removeCaptureAdaptedSizeChangedCallback(ILiveStream.CaptureAdaptedSizeChangedCallback captureAdaptedSizeChangedCallback) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.removeCaptureAdaptedSizeChangedCallback(captureAdaptedSizeChangedCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void removeSurfaceAvailableListener(SurfaceWithExtData surfaceWithExtData) {
        this.mSurfaceCallbackManager.removeSurface(surfaceWithExtData);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void sendSdkControlMsg(String str) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.sendSdkControlMsg(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void setAddSeiListener(ILiveStream.ILiveStreamAddSeiListener iLiveStreamAddSeiListener) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setAddSeiListener(iLiveStreamAddSeiListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioInterruptMode(ILiveStream.AudioInterruptMode audioInterruptMode) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setAudioInterruptMode(audioInterruptMode);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setBackGroundPhotoPath(Bitmap bitmap) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setBackGroundPhotoPath(bitmap);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void setCaptureListener(ILiveStream.ILiveStreamCaptureListener iLiveStreamCaptureListener) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setCaptureListener(iLiveStreamCaptureListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setDataListener(ILiveStream.ILiveStreamDataListener iLiveStreamDataListener) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setDataListener(iLiveStreamDataListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplay(View view) {
        setDisplay(view, 0L);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setDns(IDns iDns) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setDns(iDns);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setEnableServerMix(boolean z) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setEnableServerMix(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setOption(LiveStreamOption liveStreamOption) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setOption(liveStreamOption);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setOriginVideoTrack(String str) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setOriginVideoTrack(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setShouldAutoReconnect(boolean z) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setShouldAutoReconnect(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setTextureFrameAvailableListener(ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setTextureFrameAvailableListener(iTextureFrameAvailableListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateSdkParams(String str) throws JSONException {
        updateSdkParams(str, null);
    }

    private void changeRoiMap(boolean z) {
        LiveCoreRoiSwitch liveCoreRoiSwitch = this.mRoiSwitch;
        if (liveCoreRoiSwitch != null) {
            liveCoreRoiSwitch.changeRoiMap(hashCode(), z);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            addSeiField("algo_info", byteBuffer, 1);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputVideoStream createInputVideoStream(String str) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return null;
        }
        return iLiveStream.createInputVideoStream(str);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void enableVideoMixDirectDisplay(final boolean z) {
        if (this.mVideoMixDirectDisplay != z) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    LiveCoreImpl liveCoreImpl = LiveCoreImpl.this;
                    boolean z2 = liveCoreImpl.mVideoMixDirectDisplay;
                    boolean z3 = z;
                    if (z2 != z3) {
                        liveCoreImpl.mVideoMixDirectDisplay = z3;
                        liveCoreImpl.mLiveStreamLogService.setVideoMixDirectDisplay(z3);
                        LiveCoreImpl.this.doEnableVideoMixDirectDisplay(z);
                    }
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean getAdaptedVideoResolution(int[] iArr) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            return iLiveStream.getAdaptedVideoResolution(iArr);
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public long getAudioEncodeTimeStamp(long j) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            return iLiveStream.getAudioEncodeTimeStamp(j);
        }
        return 0L;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public double getStaticsInfoWithKey(String str) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            return iLiveStream.getStaticsInfoWithKey(str);
        }
        return -1.0d;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public long getTimestampForKey(int i) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            return iLiveStream.getTimestampForKey(i);
        }
        return 0L;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean isEnableMixer(boolean z) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null && iLiveStream.isEnableMixer(z)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean isMirror(boolean z) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null && iLiveStream.isMirror(z)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void registerCameraResolutionListener(ILiveStream.CameraResolutionListener cameraResolutionListener) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null && cameraResolutionListener != null) {
            iLiveStream.registerCameraResolutionListener(cameraResolutionListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public int setAudioBitrate(int i) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            return iLiveStream.setAudioBitrate(i);
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioMute(boolean z) {
        DeprecatedLogReportHelper.onSetAudioMute(z, null);
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setAudioMute(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setBackGroundPhotoPath(String str) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setBackGroundPhotoPath(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplayMixBgColor(final int i) {
        this.mWorkThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.15
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!LiveCoreImpl.this.mReleasing.get() && LiveCoreImpl.this.mLayerControl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setDisplayMixBgColor:");
                    sb.append(i);
                    AVLog.logKibana(4, "LiveCoreImpl", StringBuilderCache.release(sb), null);
                    VideoMixer videoMixer = LiveCoreImpl.this.mLayerControl.getVideoMixer();
                    if (videoMixer != null) {
                        TEBundle tEBundle = new TEBundle();
                        videoMixer.getParameter(tEBundle);
                        tEBundle.setInt("vmixer_bg_color", i);
                        videoMixer.setParameter(tEBundle);
                        tEBundle.release();
                    }
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplayPlanarRender(final boolean z) {
        this.mDisplayPlanarRender = z;
        this.mWorkThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.14
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (!LiveCoreImpl.this.mReleasing.get() && LiveCoreImpl.this.mLayerControl != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setDisplayPlanarRender:");
                    sb.append(z);
                    AVLog.logKibana(4, "LiveCoreImpl", StringBuilderCache.release(sb), null);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setDisplayPlanarRender:");
                    sb2.append(z);
                    AVLog.w("LiveCoreImpl", StringBuilderCache.release(sb2));
                    VideoMixer videoMixer = LiveCoreImpl.this.mLayerControl.getVideoMixer();
                    if (videoMixer != null) {
                        TEBundle tEBundle = new TEBundle();
                        videoMixer.getParameter(tEBundle);
                        tEBundle.setBool("vmixer_planar_render", LiveCoreImpl.this.mDisplayPlanarRender);
                        videoMixer.setParameter(tEBundle);
                        tEBundle.release();
                    }
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setErrorListener(ILiveStream.ILiveStreamErrorListener iLiveStreamErrorListener) {
        this.mErrorListener = iLiveStreamErrorListener;
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setErrorListener(new ILiveStream.ILiveStreamErrorListener() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.8
                @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamErrorListener
                public void onError(int i, int i2, Exception exc) {
                    LiveStreamLogService liveStreamLogService = LiveCoreImpl.this.mLiveStreamLogService;
                    if (liveStreamLogService != null) {
                        liveStreamLogService.extError(i, i2, exc);
                    }
                    LiveCoreImpl.this.reportLiveCoreError(i, i2, exc);
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setInfoListener(final ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener) {
        ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener2 = new ILiveStream.ILiveStreamInfoListener() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.7
            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
            public void onInfo(int i, int i2, String str) {
                ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener3 = iLiveStreamInfoListener;
                if (iLiveStreamInfoListener3 != null) {
                    iLiveStreamInfoListener3.onInfo(i, i2, str);
                }
            }

            @Override // com.ss.avframework.livestreamv2.ILiveStream.ILiveStreamInfoListener
            public void onInfo(int i, int i2, int i3) {
                boolean z;
                LiveCore.ILiveForInteractListener iLiveForInteractListener = LiveCoreImpl.this.mInteractEngineListener;
                boolean z2 = false;
                if (iLiveForInteractListener != null) {
                    iLiveForInteractListener.onInfo(i, i2, i3, new Object[0]);
                }
                ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener3 = iLiveStreamInfoListener;
                if (iLiveStreamInfoListener3 != null) {
                    iLiveStreamInfoListener3.onInfo(i, i2, i3);
                }
                LiveCoreImpl liveCoreImpl = LiveCoreImpl.this;
                LiveCore.ILiveForInteractListener iLiveForInteractListener2 = liveCoreImpl.mInteractEngineListener;
                if (i != 5) {
                    if (i != 6) {
                        if (i != 32) {
                            switch (i) {
                                case 48:
                                    if (iLiveForInteractListener2 != null) {
                                        if (i3 > 0 && i3 <= i2) {
                                            int i4 = i3 / 1000;
                                            int i5 = i2 / 1000;
                                            Object[] objArr = {Integer.valueOf(i4), Integer.valueOf(i5), Integer.valueOf(i5), 0};
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("BandwidthCoordinator [MSG_INFO_RTC_VIDEO_BR_ALLOC] dispatching onInfo | min=");
                                            sb.append(i4);
                                            sb.append(", init=");
                                            sb.append(i5);
                                            sb.append(", max=");
                                            sb.append(i5);
                                            AVLog.ioe("LiveCoreImpl", StringBuilderCache.release(sb));
                                            iLiveForInteractListener2.onInfo(45, 0, 0, objArr);
                                            break;
                                        } else {
                                            StringBuilder sb2 = StringBuilderCache.get();
                                            sb2.append("BandwidthCoordinator [MSG_INFO_RTC_VIDEO_BR_ALLOC] skipped: invalid bitrate config. code2=");
                                            sb2.append(i2);
                                            sb2.append(", code3=");
                                            sb2.append(i3);
                                            AVLog.w("LiveCoreImpl", StringBuilderCache.release(sb2));
                                            break;
                                        }
                                    }
                                    break;
                                case 49:
                                    if (iLiveForInteractListener2 != null && i2 >= 0) {
                                        iLiveForInteractListener2.onInfo(46, 0, 0, Float.valueOf((float) (i2 / 10000.0d)));
                                        break;
                                    }
                                    break;
                                case 50:
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("BandwidthCoordinator [MSG_INFO_RTC_NETWORK_SETTINGS_UPDATE] received with code2=");
                                    sb3.append(i2);
                                    sb3.append(", listener=");
                                    sb3.append(iLiveForInteractListener2);
                                    AVLog.ioe("LiveCoreImpl", StringBuilderCache.release(sb3));
                                    if (iLiveForInteractListener2 != null) {
                                        if (i2 == 1) {
                                            z = true;
                                        } else {
                                            z = false;
                                        }
                                        Object[] objArr2 = {Boolean.valueOf(z)};
                                        StringBuilder sb4 = StringBuilderCache.get();
                                        sb4.append("BandwidthCoordinator [MSG_INFO_RTC_NETWORK_SETTINGS_UPDATE] dispatching onInfo | bwCompeteStart=");
                                        sb4.append(z);
                                        AVLog.ioe("LiveCoreImpl", StringBuilderCache.release(sb4));
                                        iLiveForInteractListener2.onInfo(47, 0, 0, objArr2);
                                        break;
                                    }
                                    break;
                                case 51:
                                    liveCoreImpl.mLastWidth = i2;
                                    LiveCoreImpl.this.mLastHeight = i3;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("BandwidthCoordinator MSG_INFO_LIVE_STREAM_INFO_RESOLUTION_CHANGE mLastWidth: ");
                                    sb5.append(LiveCoreImpl.this.mLastWidth);
                                    sb5.append(" mLastHeight: ");
                                    sb5.append(LiveCoreImpl.this.mLastHeight);
                                    sb5.append(" listener: ");
                                    sb5.append(iLiveStreamInfoListener);
                                    AVLog.ioe("LiveCoreImpl", StringBuilderCache.release(sb5));
                                    break;
                                case 52:
                                    liveCoreImpl.mLastMinVideoBw = i2;
                                    LiveCoreImpl.this.mLastMaxVideoBw = i3;
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("BandwidthCoordinator MSG_INFO_LIVE_STREAM_INFO_VIDEO_BITRATE_CHANGE mLastMinVideoBw: ");
                                    sb6.append(LiveCoreImpl.this.mLastMinVideoBw);
                                    sb6.append(" mLastMaxVideoBw: ");
                                    sb6.append(LiveCoreImpl.this.mLastMaxVideoBw);
                                    sb6.append(" listener: ");
                                    sb6.append(iLiveStreamInfoListener);
                                    AVLog.ioe("LiveCoreImpl", StringBuilderCache.release(sb6));
                                    break;
                                case 53:
                                    liveCoreImpl.mLastMinAudioBw = i2;
                                    LiveCoreImpl.this.mLastFps = i3;
                                    if (LiveCoreImpl.this.mLastWidth > 0 && LiveCoreImpl.this.mLastHeight > 0) {
                                        LiveCoreImpl liveCoreImpl2 = LiveCoreImpl.this;
                                        liveCoreImpl2.updateLiveResolutionStats(liveCoreImpl2.mLastWidth, LiveCoreImpl.this.mLastHeight, LiveCoreImpl.this.mLastFps, LiveCoreImpl.this.mLastMaxVideoBw, LiveCoreImpl.this.mLastMinVideoBw, LiveCoreImpl.this.mLastMinAudioBw);
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("BandwidthCoordinator Called updateLiveResolutionStats with width=");
                                        sb7.append(LiveCoreImpl.this.mLastWidth);
                                        sb7.append(", height=");
                                        sb7.append(LiveCoreImpl.this.mLastHeight);
                                        sb7.append(", fps=");
                                        sb7.append(LiveCoreImpl.this.mLastFps);
                                        sb7.append(", maxVideoBw=");
                                        sb7.append(LiveCoreImpl.this.mLastMaxVideoBw);
                                        sb7.append(", minVideoBw=");
                                        sb7.append(LiveCoreImpl.this.mLastMinVideoBw);
                                        sb7.append(", minAudioBw=");
                                        sb7.append(LiveCoreImpl.this.mLastMinAudioBw);
                                        AVLog.ioi("LiveCoreImpl", StringBuilderCache.release(sb7));
                                        break;
                                    } else {
                                        StringBuilder sb8 = StringBuilderCache.get();
                                        sb8.append("BandwidthCoordinator Skip updateLiveResolutionStats due to invalid input: width=");
                                        sb8.append(LiveCoreImpl.this.mLastWidth);
                                        sb8.append(", height=");
                                        sb8.append(LiveCoreImpl.this.mLastHeight);
                                        AVLog.ioe("LiveCoreImpl", StringBuilderCache.release(sb8));
                                        break;
                                    }
                            }
                            return;
                        }
                    } else {
                        liveCoreImpl.mVideoCaptureDeviceType = i2;
                        if (i2 == 3) {
                            liveCoreImpl.mIsScreenCaptureRunning = false;
                        } else if (i2 != 1 && i2 != 2) {
                            if (i2 == 5) {
                                liveCoreImpl.mIsPushingBlackFrame = false;
                            }
                        } else {
                            liveCoreImpl.mIsCameraRunning = false;
                        }
                        liveCoreImpl.mIsMicRunning = z2;
                        return;
                    }
                    if (i2 == 1) {
                        z2 = true;
                    }
                    liveCoreImpl.mIsMicRunning = z2;
                    return;
                }
                liveCoreImpl.mVideoCaptureDeviceType = i2;
                if (i2 == 3) {
                    liveCoreImpl.mIsScreenCaptureRunning = true;
                    return;
                }
                if (i2 != 1 && i2 != 2) {
                    if (i2 != 5) {
                        return;
                    }
                    liveCoreImpl.mIsPushingBlackFrame = true;
                    return;
                }
                liveCoreImpl.mIsCameraRunning = true;
            }
        };
        this.mInfoListener = iLiveStreamInfoListener2;
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setInfoListener(iLiveStreamInfoListener2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setLowPowerLevel(final int i) {
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.13
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ILiveStream iLiveStream = LiveCoreImpl.this.mLiveStream;
                if (iLiveStream != null) {
                    iLiveStream.setLowPowerLevel(i);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setPreviewFitMode(boolean z) {
        RenderView renderView = this.mRenderView;
        if (renderView != null) {
            renderView.setFitMode(z);
            return;
        }
        ILayerControlExt iLayerControlExt = this.mLayerControl;
        if (iLayerControlExt == null) {
            return;
        }
        iLayerControlExt.setFitMode(z);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setPublishMixBgColor(final int i) {
        this.mWorkThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.17
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ILiveStream iLiveStream = LiveCoreImpl.this.mLiveStream;
                if (iLiveStream != null) {
                    iLiveStream.setPublishMixBgColor(i);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setPublishPlanarRender(final boolean z) {
        this.mWorkThread.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.16
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ILiveStream iLiveStream = LiveCoreImpl.this.mLiveStream;
                if (iLiveStream != null) {
                    iLiveStream.setPublishPlanarRender(z);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setPushStreamAfterServerMix(boolean z) {
        LiveStream liveStream = (LiveStream) this.mLiveStream;
        if (liveStream != null) {
            liveStream.setPushStreamAfterServerMix(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setSeiCurrentShiftDiffTime(final long j) {
        if (this.mLiveStream != null) {
            this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OcD
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$setSeiCurrentShiftDiffTime$4(j);
                }
            });
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void start(String str) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.start(str);
        }
        startReportNetworkQuality();
    }

    private void bandwidthCoordinatorSetValid(boolean z) {
        BandwidthCoordinator bandwidthCoordinator;
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream instanceof LiveStream) {
            LiveStream liveStream = (LiveStream) iLiveStream;
            if (liveStream.getBandwidthCoordinator() != null && (bandwidthCoordinator = liveStream.getBandwidthCoordinator()) != null) {
                bandwidthCoordinator.setValid(z);
            }
        }
    }

    private void checkSeiProcessorForInteract(boolean z) {
        FilterManager filterManager;
        ILiveStream iLiveStream = this.mLiveStream;
        IFilterManager videoFilterMgr = null;
        if (iLiveStream != null) {
            videoFilterMgr = iLiveStream.getVideoFilterMgr();
        }
        if ((videoFilterMgr instanceof FilterManager) && (filterManager = (FilterManager) videoFilterMgr) != null) {
            filterManager.setSeiProcessorMixStream(z ? 1 : 0);
        }
    }

    private void notifyInteractEventForAdm(boolean z) {
        AudioDeviceModule adm;
        if (getBuilder().getPushBase().mDelayEnableAec && (adm = getADM()) != null) {
            adm.onInteractEvent(z);
        }
    }

    private void updateRtcBusinessId(String str) {
        BandwidthCoordinator bandwidthCoordinator;
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream instanceof LiveStream) {
            LiveStream liveStream = (LiveStream) iLiveStream;
            if (liveStream.getBandwidthCoordinator() != null && (bandwidthCoordinator = liveStream.getBandwidthCoordinator()) != null) {
                bandwidthCoordinator.updateRtcBusinessId(str);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void addSurfaceAvailableListener(SurfaceWithExtData surfaceWithExtData) {
        if (this.mSurfaceCallbackManager == null) {
            this.mSurfaceCallbackManager = (SurfaceCallbackManager) ThreadUtils.invokeAtFrontUninterruptibly(this.mWorkThreadHandler, new Callable() { // from class: X.0OcA
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return LiveCoreImpl.lambda$semisugar$$init$$0();
                }
            });
        }
        SurfaceCallbackManager surfaceCallbackManager = this.mSurfaceCallbackManager;
        if (surfaceCallbackManager != null) {
            surfaceCallbackManager.addSurface(surfaceWithExtData);
        }
    }

    public void doEnableVideoMixDirectDisplay(boolean z) {
        if (this.mEncoderStreamCallback == null) {
            ILiveStream iLiveStream = this.mLiveStream;
            if (iLiveStream instanceof LiveStream) {
                this.mEncoderStreamCallback = new EncoderStreamCallback(this.mLayerControl, (LiveStream) iLiveStream);
            }
        }
        EncoderStreamCallback encoderStreamCallback = this.mEncoderStreamCallback;
        if (encoderStreamCallback != null) {
            encoderStreamCallback.enableVideoMixDirectDisplay(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void enableFpsFallback(boolean z) {
        String str;
        if (z) {
            str = "true";
        } else {
            str = "false";
        }
        AVLog.onLiveCoreAPI("enableFpsFallback", str);
        if (getBuilder().getPushBase().interactFallbackFps) {
            checkFpsFallbackForInteract(z);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public boolean getPreviewMirror(boolean z) {
        RenderView renderView = this.mRenderView;
        if (renderView != null) {
            return renderView.isMirror(z);
        }
        ILayerControlExt iLayerControlExt = this.mLayerControl;
        if (iLayerControlExt != null) {
            return iLayerControlExt.isMirror(z);
        }
        return false;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setScreenInteralAudioVolume(float f) {
        ScreenAudioPlaybackObserver screenAudioPlaybackObserver = this.mScreenAudioPlaybackObserver;
        if (screenAudioPlaybackObserver != null) {
            screenAudioPlaybackObserver.setVolume(f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interal auido volume:");
            sb.append(f);
            AVLog.ioi("LiveCoreImpl", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void start(List<String> list) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.start(list);
        }
        startReportNetworkQuality();
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void startAudioCapture(Object obj) {
        PrivacyCertManager.getInstance().saveCert(1, obj, "LiveCoreImpl.startAudioCapture");
        com_ss_avframework_livestreamv2_core_LiveCoreImpl_589472030_com_ss_avframework_livestreamv2_core_LiveCoreImpl_startAudioCapture(this);
        PrivacyCertManager.getInstance().popCert(1);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void startVideoCapture(Object obj) {
        PrivacyCertManager.getInstance().saveCert(0, obj, "LiveCoreImpl.startVideoCapture");
        com_ss_avframework_livestreamv2_core_LiveCoreImpl_2028672217_com_ss_avframework_livestreamv2_core_LiveCoreImpl_startVideoCapture(this);
        PrivacyCertManager.getInstance().popCert(0);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void stopAudioCapture(Object obj) {
        PrivacyCertManager.getInstance().saveCert(1, obj, "LiveCoreImpl.stopAudioCapture");
        com_ss_avframework_livestreamv2_core_LiveCoreImpl_1357214910_com_ss_avframework_livestreamv2_core_LiveCoreImpl_stopAudioCapture(this);
        PrivacyCertManager.getInstance().popCert(1);
    }

    private void checkDisableColorHistForInteract(boolean z) {
        IFilterManager videoFilterMgr;
        LiveCore.Builder builder = getBuilder();
        ILiveStream iLiveStream = this.mLiveStream;
        BmfFilterManager bmfFilterManager = null;
        if (iLiveStream != null && (videoFilterMgr = iLiveStream.getVideoFilterMgr()) != null) {
            bmfFilterManager = videoFilterMgr.getBmfFilterManager();
        }
        if ((iLiveStream instanceof LiveStream) && builder != null && bmfFilterManager != null) {
            try {
                JSONObject jSONObject = builder.getPushBase().colorHistParams;
                boolean z2 = true;
                if (jSONObject != null && jSONObject.optBoolean("interactDisableColorHist")) {
                    if (z) {
                        z2 = false;
                    }
                    bmfFilterManager.enableColorHist(z2);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.co.liv10", "chdis4colhis1foint4", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private void checkDisableVideoDenoiseForInteract(boolean z) {
        IFilterManager videoFilterMgr;
        LiveCore.Builder builder = getBuilder();
        ILiveStream iLiveStream = this.mLiveStream;
        BmfFilterManager bmfFilterManager = null;
        if (iLiveStream != null && (videoFilterMgr = iLiveStream.getVideoFilterMgr()) != null) {
            bmfFilterManager = videoFilterMgr.getBmfFilterManager();
        }
        if ((iLiveStream instanceof LiveStream) && bmfFilterManager != null) {
            try {
                JSONObject jSONObject = builder.getPushBase().videoDenoiseParams;
                boolean z2 = false;
                if (jSONObject != null && jSONObject.optBoolean("interact_disable_video_denoise", true)) {
                    if (!z) {
                        z2 = true;
                    }
                    bmfFilterManager.enableVideoDenoise(z2, 4);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.co.liv10", "chdis4viden1foint4", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    private void configCameraLayer(String str) {
        ILayerControlExt.ILayerExt iLayerExtCreateLayerExt = this.mLayerControl.createLayerExt(str, null, getBuilder().getVideoCaptureWidth(), getBuilder().getVideoCaptureHeight(), 2);
        this.mLayerControl.setLocalOrigin(str);
        VideoMixer.VideoMixerDescription videoMixerDescriptionFILL = VideoMixer.VideoMixerDescription.FILL();
        videoMixerDescriptionFILL.setMode(2);
        iLayerExtCreateLayerExt.updateDescription(videoMixerDescriptionFILL);
        iLayerExtCreateLayerExt.setEnable(true);
        this.mCameraStreamLayer = iLayerExtCreateLayerExt;
        VideoSink videoSink = new VideoSink() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.18
            @Override // com.ss.avframework.engine.VideoSink
            public void OnDiscardedFrame() {
            }

            @Override // com.ss.avframework.engine.VideoSink
            public void onFrame(VideoFrame videoFrame) {
                LiveCoreImpl liveCoreImpl = LiveCoreImpl.this;
                if (liveCoreImpl.mCameraFirstReport) {
                    liveCoreImpl.reportLiveCoreInfo(28, liveCoreImpl.getBuilder().getVideoCaptureDevice(), 0);
                    LiveCoreImpl.this.mCameraFirstReport = false;
                }
                ILiveStream iLiveStream = LiveCoreImpl.this.mLiveStream;
                if (iLiveStream != null) {
                    ((LiveStream) iLiveStream).captureFirstFrameNotify();
                }
                ILayerControlExt.ILayerExt iLayerExt = LiveCoreImpl.this.mCameraStreamLayer;
                if (iLayerExt != null) {
                    iLayerExt.renderFrame(videoFrame);
                }
            }
        };
        this.mCameraVideoSink = videoSink;
        ((LiveStream) this.mLiveStream).setRenderSink(videoSink);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void addTextureFrameAvailableListener(ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener) {
        IFilterManager videoFilterMgr;
        synchronized (this.mTextureFrameListenersFence) {
            if (iTextureFrameAvailableListener != null) {
                if (!this.mTextureFrameListeners.contains(iTextureFrameAvailableListener)) {
                    if (this.mTextureFrameListeners.isEmpty() && (videoFilterMgr = getVideoFilterMgr()) != null) {
                        videoFilterMgr.forceOutput2DTex(true);
                    }
                    this.mTextureFrameListeners.add(iTextureFrameAvailableListener);
                }
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public IInputAudioStream createInputAudioStream(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("name", str);
            AVLog.onLiveCoreAPI("createInputAudioStream", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "cinpaustr1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return null;
        }
        return iLiveStream.createInputAudioStream(str);
    }

    public void createLogServer(LiveStreamBuilder liveStreamBuilder) {
        if (this.mLiveStreamLogService == null) {
            LiveStreamLogService liveStreamLogService = new LiveStreamLogService((LiveStream) this.mLiveStream, liveStreamBuilder.getLogUploader(), liveStreamBuilder.getUploadLogInterval(), this, this.mWorkThread, this.mLogUploadThread);
            ((LiveStream) this.mLiveStream).setupLogServer(liveStreamLogService);
            this.mLiveStreamLogService = liveStreamLogService;
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableScreenAudioCaptureEchoCancellation(final boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enableAec", z);
            AVLog.onLiveCoreAPI("enableScreenAudioCaptureEchoCancellation", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "enascraucapechcan8", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LiveCoreImpl liveCoreImpl = LiveCoreImpl.this;
                boolean z2 = z;
                liveCoreImpl.mEnableScreenAudioCaptureEchoCancellation = z2;
                ScreenAudioPlaybackObserver screenAudioPlaybackObserver = liveCoreImpl.mScreenAudioPlaybackObserver;
                if (screenAudioPlaybackObserver != null) {
                    screenAudioPlaybackObserver.enableAec(z2);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableScreenAudioCaptureStereo(final boolean z) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enableStereo", z);
            AVLog.onLiveCoreAPI("enableScreenAudioCaptureStereo", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "enascraucapste3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.mWorkThreadHandler.post(new Runnable() { // from class: X.0OcG
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$enableScreenAudioCaptureStereo$2(z);
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void pause(Object obj) {
        PrivacyCertManager.getInstance().saveCert(1, obj, "LiveCoreImpl.pause");
        PrivacyCertManager.getInstance().saveCert(0, obj, "LiveCoreImpl.pause");
        com_ss_avframework_livestreamv2_core_LiveCoreImpl_916474626_com_ss_avframework_livestreamv2_core_LiveCoreImpl_pause(this);
        PrivacyCertManager.getInstance().popCert(0);
        PrivacyCertManager.getInstance().popCert(1);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void release(Object obj) {
        PrivacyCertManager.getInstance().saveCert(0, obj, "LiveCoreImpl.release");
        PrivacyCertManager.getInstance().saveCert(1, obj, "LiveCoreImpl.release");
        com_ss_avframework_livestreamv2_core_LiveCoreImpl_1900629267_com_ss_avframework_livestreamv2_core_LiveCoreImpl_release(this);
        PrivacyCertManager.getInstance().popCert(0);
        PrivacyCertManager.getInstance().popCert(1);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void removeTextureFrameAvailableListener(ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener) {
        IFilterManager videoFilterMgr;
        synchronized (this.mTextureFrameListenersFence) {
            if (iTextureFrameAvailableListener != null) {
                this.mTextureFrameListeners.remove(iTextureFrameAvailableListener);
                if (this.mTextureFrameListeners.isEmpty() && (videoFilterMgr = getVideoFilterMgr()) != null) {
                    videoFilterMgr.forceOutput2DTex(false);
                }
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void resume(Object obj) {
        PrivacyCertManager.getInstance().saveCert(1, obj, "LiveCoreImpl.resume");
        PrivacyCertManager.getInstance().saveCert(0, obj, "LiveCoreImpl.resume");
        m1002x8a23ddff(this);
        PrivacyCertManager.getInstance().popCert(0);
        PrivacyCertManager.getInstance().popCert(1);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioDecodedDataListener(ILiveStream.IAudioDecodedDataListener iAudioDecodedDataListener) throws JSONException {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject();
            if (iAudioDecodedDataListener == null) {
                obj = "";
            } else {
                obj = iAudioDecodedDataListener;
            }
            jSONObject.put("listener", obj);
            AVLog.onLiveCoreAPI("setAudioDecodedDataListener", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "seaudec5dlis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setAudioDecodedDataListener(iAudioDecodedDataListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioDeviceInfoListener(ILiveStream.ILiveStreamAudioDeviceInfoListener iLiveStreamAudioDeviceInfoListener) throws JSONException {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject();
            if (iLiveStreamAudioDeviceInfoListener == null) {
                obj = "";
            } else {
                obj = iLiveStreamAudioDeviceInfoListener;
            }
            jSONObject.put("listener", obj);
            AVLog.onLiveCoreAPI("setAudioDeviceInfoListener", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "seaudevilis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (iLiveStreamAudioDeviceInfoListener != null) {
            this.mAudioDeviceInfoListener = iLiveStreamAudioDeviceInfoListener;
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioFrameAvailableListener(ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener) throws JSONException {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject();
            if (iAudioFrameAvailableListener == null) {
                obj = "";
            } else {
                obj = iAudioFrameAvailableListener;
            }
            jSONObject.put("listener", obj);
            AVLog.onLiveCoreAPI("setAudioFrameAvailableListener", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "seaufraavalis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setAudioFrameAvailableListener(iAudioFrameAvailableListener);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setAudioScenario(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("scenario", i);
            AVLog.onLiveCoreAPI("setAudioScenario", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "seausce3", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setAudioScenario(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void setOriginAudioTrack(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("track", str);
            AVLog.onLiveCoreAPI("setOriginAudioTrack", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "seoriautra", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setOriginAudioTrack(str);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setScreenMicAudioVolume(float f) {
        IInputAudioStream originInputAudioStream = getOriginInputAudioStream();
        if (originInputAudioStream != null) {
            AudioMixer.AudioMixerDescription mixerDescription = originInputAudioStream.getMixerDescription();
            mixerDescription.volumeCoeff = f;
            originInputAudioStream.setMixerDescription(mixerDescription);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interal auido volume:");
            sb.append(f);
            AVLog.ioi("LiveCoreImpl", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void stopVideoCapture(Object obj) {
        PrivacyCertManager.getInstance().saveCert(0, obj, "LiveCoreImpl.stopVideoCapture");
        m1003x88eb8446(this);
        PrivacyCertManager.getInstance().popCert(0);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void switchAudioCapture(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("audioSourceType", i);
            AVLog.onLiveCoreAPI("switchAudioCapture", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "swaucap", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.switchAudioCapture(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void switchAudioMode(int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("modeVoiceCommunication", i);
            AVLog.onLiveCoreAPI("switchAudioMode", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "swaumod1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.switchAudioMode(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void switchVideoCapture(int i) {
        if (this.mIsPause) {
            AVLog.iow("LiveCoreImpl", "can't switchVideoCapture when pause.");
            return;
        }
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.switchVideoCapture(i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void unRegisterAudioRecordingCallback(AudioManager.AudioRecordingCallback audioRecordingCallback) throws JSONException {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject();
            if (audioRecordingCallback == null) {
                obj = "";
            } else {
                obj = audioRecordingCallback;
            }
            jSONObject.put("cb", obj);
            AVLog.onLiveCoreAPI("unRegisterAudioRecordingCallback", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "unregaurec17cal1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null && audioRecordingCallback != null) {
            iLiveStream.unRegisterAudioRecordingCallback(audioRecordingCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateSdkParams(TEBundle tEBundle) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("optBundle", tEBundle);
            AVLog.onLiveCoreAPI("updateSdkParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "usdp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.updateSdkParams(tEBundle);
        }
        checkFixedSize();
    }

    private void checkDisableSitiForInteract(boolean z) {
        LiveCore.Builder builder = getBuilder();
        if (this.mLiveStream instanceof LiveStream) {
            try {
                JSONObject jSONObjectOptJSONObject = builder.getSdkParams().optJSONObject("PushBase");
                boolean z2 = true;
                if (jSONObjectOptJSONObject != null && JSONObjectProtectorUtils.getBoolean(jSONObjectOptJSONObject, "enable_siti") && builder.getPushBase().sitiConfig.LJFF()) {
                    TEBundle tEBundle = new TEBundle();
                    if (z) {
                        z2 = false;
                    }
                    tEBundle.setBool("enable_siti", z2);
                    tEBundle.setString("from", "siti");
                    this.mLiveStream.updateSdkParams(tEBundle);
                    tEBundle.release();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.co.liv10", "chdis4sitfoint4", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void addAudioFrameAvailableListener(ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener) throws JSONException {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject();
            if (iAudioFrameAvailableListener == null) {
                obj = "";
            } else {
                obj = iAudioFrameAvailableListener;
            }
            jSONObject.put("listener", obj);
            AVLog.onLiveCoreAPI("addAudioFrameAvailableListener", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "aaufraavalis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        synchronized (this.mAudioFrameListenersFence) {
            if (getBuilder().getPushBase().enableOptimizeAudioMicObserver) {
                ((LiveStream) this.mLiveStream).addAudioFrameAvailableListener(iAudioFrameAvailableListener);
            } else if (!this.mAudioFrameListeners.contains(iAudioFrameAvailableListener)) {
                this.mAudioFrameListeners.add(iAudioFrameAvailableListener);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.engine.AudioDeviceModule.AudioDeviceStatusObserver
    public void onAudioDeviceStatus(JSONArray jSONArray) {
        if (this.mAudioDeviceInfoListener != null) {
            try {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, 0);
                if (JSONObjectProtectorUtils.getInt(jSONObject, "type") == 1) {
                    this.mAudioDeviceInfoListener.onInfo(JSONObjectProtectorUtils.getInt(jSONObject, "type"), JSONObjectProtectorUtils.getBoolean(jSONObject, "is_mute"), 0, 0);
                } else {
                    this.mAudioDeviceInfoListener.onInfo(JSONObjectProtectorUtils.getInt(jSONObject, "type"), false, JSONObjectProtectorUtils.getInt(jSONObject, "loudness_db"), JSONObjectProtectorUtils.getInt(jSONObject, "abnormal_continue_time_in_ms"));
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "oaudevsta", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void removeAudioFrameAvailableListener(ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener) throws JSONException {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject();
            if (iAudioFrameAvailableListener == null) {
                obj = "";
            } else {
                obj = iAudioFrameAvailableListener;
            }
            jSONObject.put("listener", obj);
            AVLog.onLiveCoreAPI("removeAudioFrameAvailableListener", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "remaufraavalis", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        synchronized (this.mAudioFrameListenersFence) {
            if (getBuilder().getPushBase().enableOptimizeAudioMicObserver) {
                ((LiveStream) this.mLiveStream).removeAudioFrameAvailableListener(iAudioFrameAvailableListener);
            } else {
                this.mAudioFrameListeners.remove(iAudioFrameAvailableListener);
            }
        }
    }

    public void updateByteAudioConfig(JSONObject jSONObject) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null && getBuilder().getPushBase().needUpdateByteAudioConfig) {
            TEBundle parameter = audioDeviceModule.getParameter();
            if (jSONObject != null) {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } else {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
            }
            parameter.setString("adm_server_cfg", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            audioDeviceModule.setParameter(parameter);
            parameter.release();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateByteAudioConfig:");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            AVLog.logKibana(4, "LiveCoreImpl", StringBuilderCache.release(sb), null);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("updateByteAudioConfig:");
            sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            AVLog.w("LiveCoreImpl", StringBuilderCache.release(sb2));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x007e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void checkFpsFallbackForInteract(boolean r15) {
        /*
            r14 = this;
            com.ss.avframework.livestreamv2.ILiveStream r1 = r14.mLiveStream
            boolean r0 = r1 instanceof com.ss.avframework.livestreamv2.LiveStream
            if (r0 == 0) goto La5
            com.ss.avframework.livestreamv2.LiveStream r1 = (com.ss.avframework.livestreamv2.LiveStream) r1
            X.0OZL r0 = r1.getFpsLevelStrategy()
            if (r0 == 0) goto La5
            X.0OZL r6 = r1.getFpsLevelStrategy()
            if (r6 == 0) goto La5
            com.ss.avframework.livestreamv2.LiveStream r0 = r6.LIZLLL()
            r5 = 0
            r9 = -1
            if (r0 == 0) goto L98
            X.0OZP r0 = r6.LIZIZ
            boolean r0 = r0.interactFallbackFps
            if (r0 == 0) goto L98
            java.lang.StringBuilder r0 = r6.LIZLLL
            r0.setLength(r5)
            java.lang.StringBuilder r1 = r6.LIZLLL
            java.lang.String r0 = "fallback: "
            r1.append(r0)
            r1.append(r15)
            java.lang.String r0 = ", fps: "
            r1.append(r0)
            X.0OZP r0 = r6.LIZIZ
            int r4 = r0.fps
            java.lang.String r3 = "checkFpsFallback"
            java.lang.String r8 = " -> "
            if (r15 == 0) goto Lae
            org.json.JSONObject r11 = r0.fallbackFpsMap
            if (r11 == 0) goto Lab
            com.ss.avframework.livestreamv2.LiveStream r0 = r6.LIZLLL()
            if (r0 == 0) goto Lab
            com.ss.avframework.livestreamv2.LiveStreamBuilder r0 = r0.getLiveStreamBuilder()
            if (r0 == 0) goto Lab
            int r12 = r0.getVideoWidth()
            int r0 = r0.getVideoHeight()
            int r12 = r12 * r0
            r10 = 4
            int[] r7 = new int[r10]
            r7 = {x00c8: FILL_ARRAY_DATA , data: [2073600, 921600, 518400, 414720} // fill-array
            java.lang.String r13 = "540P"
            java.lang.String r2 = "480P"
            java.lang.String r1 = "1080P"
            java.lang.String r0 = "720P"
            java.lang.String[] r2 = new java.lang.String[]{r1, r0, r13, r2}
            r1 = 0
        L6c:
            r0 = r7[r1]
            int r0 = r0 * 9
            int r0 = r0 / 10
            if (r12 < r0) goto La6
            r0 = r2[r1]
            int r1 = r11.optInt(r0)
            if (r1 <= 0) goto Lab
        L7c:
            if (r4 <= r1) goto L8d
            java.lang.StringBuilder r0 = r6.LIZLLL
            r0.append(r4)
            r0.append(r8)
            r0.append(r1)
            r6.LIZJ(r4, r1, r3)
        L8c:
            r9 = r1
        L8d:
            java.lang.String r1 = X.C0OZL.LJ
            java.lang.StringBuilder r0 = r6.LIZLLL
            java.lang.String r0 = r0.toString()
            com.ss.avframework.utils.AVLog.iow(r1, r0)
        L98:
            com.ss.avframework.livestreamv2.core.LiveCore$ILiveForInteractListener r2 = r14.mInteractEngineListener
            if (r9 <= 0) goto La5
            if (r2 == 0) goto La5
            r1 = 34
            java.lang.Object[] r0 = new java.lang.Object[r5]
            r2.onInfo(r1, r9, r5, r0)
        La5:
            return
        La6:
            int r1 = r1 + 1
            if (r1 >= r10) goto Lab
            goto L6c
        Lab:
            r1 = 15
            goto L7c
        Lae:
            int r0 = r6.LIZJ
            if (r4 == r0) goto L8d
            java.lang.StringBuilder r1 = r6.LIZLLL
            r1.append(r4)
            r1.append(r8)
            int r0 = r6.LIZJ
            r1.append(r0)
            int r0 = r6.LIZJ
            r6.LIZJ(r4, r0, r3)
            int r1 = r6.LIZJ
            goto L8c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.core.LiveCoreImpl.checkFpsFallbackForInteract(boolean):void");
    }

    private void postLiveCoreLog(boolean z) throws JSONException {
        LiveCore.Builder builder = getBuilder();
        if (builder == null) {
            return;
        }
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObjectPut = new JSONObject().put("report_version", 5).put("product_line", "live").put("timestamp", jCurrentTimeMillis).put("mode", "push").put("project_key", builder.mProjectKey).put("sdk_params", builder.getSdkParams());
            if (z) {
                this.mStartTimeMs = jCurrentTimeMillis;
                jSONObjectPut.put("event_key", "live_core_start");
            } else {
                jSONObjectPut.put("event_key", "live_core_end");
                long j = this.mStartTimeMs;
                if (j != 0) {
                    jSONObjectPut.put("push_duration", jCurrentTimeMillis - j);
                }
                LiveStream liveStream = (LiveStream) this.mLiveStream;
                if (liveStream != null) {
                    jSONObjectPut.put("create_encode_count", liveStream.getCreateEncodeCount());
                    jSONObjectPut.put("change_video_fps_count", liveStream.getChangeVideoFpsCount());
                }
            }
            ILogUploader logUploader = builder.getLogUploader();
            if (logUploader != null) {
                logUploader.uploadLog(jSONObjectPut);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "polivcorl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Create live core log error: ");
            sb.append(e.toString());
            AVLog.ioe("LiveCoreImpl", StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public boolean getLiveStreamInfo(LiveStreamReport liveStreamReport) {
        boolean liveStreamInfo;
        Handler handler;
        ILiveStream iLiveStream = this.mLiveStream;
        if (!this.mReleasing.get() && iLiveStream != null) {
            synchronized (this.mLiveStreamReport) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - this.mLastReportTime >= 1000) {
                    this.mLastReportTime = jCurrentTimeMillis;
                    liveStreamInfo = iLiveStream.getLiveStreamInfo(this.mLiveStreamReport);
                    if (this.mLayerControl != null) {
                        this.mLiveStreamReport.setMiniGameRenderFps(r0.getRealRenderFps());
                    }
                    IVideoCapturerControl videoCapturerControl = iLiveStream.getVideoCapturerControl();
                    if (videoCapturerControl != null) {
                        this.mLiveStreamReport.setCameraAverageExposureTime(videoCapturerControl.getAverageExposureTime());
                        this.mLiveStreamReport.setCameraAvgFps(videoCapturerControl.getAvgFps());
                        this.mLiveStreamReport.setISOInfo(videoCapturerControl.getISOInfo());
                    }
                    if (getBuilder().getPushBase().getLiveStreamInfoSyncGetMicDB) {
                        if (this.mAudioDeviceModule != null && (handler = this.mWorkThreadHandler) != null) {
                            handler.post(new Runnable() { // from class: X.0OcF
                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.lambda$getLiveStreamInfo$5();
                                }
                            });
                        }
                    } else {
                        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
                        if (audioDeviceModule != null) {
                            this.mLiveStreamReport.setADMMicVolumedB((int) audioDeviceModule.getMicVolumedB());
                        }
                    }
                } else {
                    liveStreamInfo = true;
                }
                if (liveStreamReport != null && liveStreamReport != this.mLiveStreamReport) {
                    liveStreamReport.clear();
                    liveStreamReport.updateFrom(this.mLiveStreamReport);
                }
            }
            return liveStreamInfo;
        }
        return false;
    }

    public LiveCoreImpl(LiveCore.Builder builder) throws JSONException {
        int i;
        boolean z;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        this.mEnableScreenAudioCaptureEchoCancellation = true;
        MatrixUtil.setEnableMatrixOpt(builder.getEnableMatrixOpt());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create livecore : disableNormalLog:");
        sb.append(builder.getSdkSetting().switchParams.LIZJ());
        sb.append("disableAudioLog:");
        sb.append(builder.getSdkSetting().switchParams.LIZIZ());
        sb.append(this);
        AVLog.ioi("LiveCoreImpl", StringBuilderCache.release(sb));
        LiveCoreApp.init();
        LiveCoreApp.setExceptionProcessor(this);
        DeprecatedLogReportHelper.setDisableLog(builder.getSdkSetting().switchParams.LIZJ());
        DeprecatedLogReportHelper.setDisableAudioLog(builder.getSdkSetting().switchParams.LIZIZ());
        VideoMixer.addGLEnvRef();
        ConcurrentLinkedQueue<String> concurrentLinkedQueue = callStatcks;
        synchronized (concurrentLinkedQueue) {
            String stackTraceString = Log.getStackTraceString(new Throwable());
            this.currentCallStack = stackTraceString;
            concurrentLinkedQueue.add(stackTraceString);
        }
        SafeHandlerThread safeHandlerThreadLockThread = SafeHandlerThreadPoolExecutor.lockThread("LiveCoreWorkThread");
        this.mWorkThread = safeHandlerThreadLockThread;
        ThreadMethodProxy.start(safeHandlerThreadLockThread);
        this.mWorkThreadHandler = this.mWorkThread.getHandler();
        SafeHandlerThread safeHandlerThreadLockThread2 = SafeHandlerThreadPoolExecutor.lockThread("LSLogUploadThread");
        this.mLogUploadThread = safeHandlerThreadLockThread2;
        ThreadMethodProxy.setPriority(safeHandlerThreadLockThread2, 1);
        ThreadMethodProxy.start(this.mLogUploadThread);
        this.mLogUploadThreadHandler = this.mLogUploadThread.getHandler();
        this.mVideoCaptureHandler = builder.getExternalCameraHandler();
        if (builder.getEnableExternalCamera() && this.mVideoCaptureHandler != null) {
            this.mVideoCaptureThreadSelfCreate = false;
        } else {
            this.mVideoCaptureThreadSelfCreate = true;
            if (builder.getEnableExternalCamera() && this.mVideoCaptureHandler == null) {
                AVLog.ioe("LiveCoreImpl", "enable external camera, but external camera thread is null, create it by LiveCore");
            }
            GLThread gLThreadLockGLThread = SafeHandlerThreadPoolExecutor.lockGLThread("LiveCoreVideoCaptureThread");
            this.mVideoCaptureThread = gLThreadLockGLThread;
            ThreadMethodProxy.start(gLThreadLockGLThread);
            this.mVideoCaptureHandler = this.mVideoCaptureThread.getHandler();
        }
        AudioDeviceModule.Builder builder2 = new AudioDeviceModule.Builder();
        builder2.setObserver(this);
        builder2.setContext(builder.getContext());
        builder2.setWorkThreadHandler(this.mWorkThreadHandler);
        builder2.setAdmType(builder.getAdmType());
        builder2.setAdmSubType(builder.getAdmSubType());
        builder2.setAdmABConfig(builder.getADMABConfig());
        if (builder.getVideoCaptureDevice() == 3) {
            i = 1;
        } else {
            i = 0;
        }
        builder2.setAudioSource(i);
        builder2.setEnableAudioPipeLine(builder.getPushBase().enableOptimizeAudioMicObserver);
        builder2.setEnableOptimizeAudioInputStream(builder.getPushBase().enableOptimizeAudioInputStream);
        builder2.setEnableGetPropertyANR(builder.getPushBase().enableGetPropertyANRFix);
        builder2.setEnableAudioConsumeAsync(builder.getPushBase().enableAudioConsumeAsync);
        builder2.setEnableLSBundleCrashFix(builder.getPushBase().enableADMLSBundleCrashFix);
        builder2.setEnableVendorAdvanceAudio(builder.getPushBase().enableVendorAdvanceAudio);
        builder2.setEnableMutexCallbackLog(builder.getPushBase().mutexCallbackLog);
        builder2.setEnableADMInitNotOpenMicFix(builder.getPushBase().enableADMInitNotOpenMicFix);
        builder2.setEnableDeviceEventReport(builder.getPushBase().enableADMDeviceEventReport);
        AudioDeviceModule audioDeviceModule = new AudioDeviceModule(builder2);
        this.mAudioDeviceModule = audioDeviceModule;
        builder.setAdmType(audioDeviceModule.getAdmType(), builder.getAdmServerCfg());
        this.mAudioDeviceModule.enableAecOnHeadSetMode(builder.isEnableAecOnHeadsetMode());
        this.mAudioDeviceModule.enableAecAutoSwitch(builder.isEnableAecAutoSwitch());
        this.mAudioDeviceModule.setAudioQuantizeGapPeriod(builder.getAudioQuantizeGapPeriod());
        this.mAudioDeviceModule.enableAuxReport(builder.isEnableAuxReport());
        this.mAudioDeviceModule.enableBuiltInAEC(!builder.isEnableAecAutoSwitch());
        this.mAudioDeviceModule.enableNew3ARmsStatistics(builder.enableNew3ARmsStatistics());
        this.mAudioDeviceModule.enableEchoMode(false);
        this.mAudioDeviceModule.getRenderMixer().setEnable(true);
        TEBundle tEBundle = new TEBundle();
        this.mAudioDeviceModule.getRenderMixer().getParameter(tEBundle);
        tEBundle.setBool("adm_render_mix_enable_read_mode", builder.isEnableADMRenderReadMode());
        this.mAudioDeviceModule.getRenderMixer().setParameter(tEBundle);
        tEBundle.release();
        this.mAudioDeviceModule.setupHeadsetListener();
        this.mAudioDeviceModule.setTimeSyncMode(builder.getPushBase().timestampSynMode);
        this.mAudioDeviceModule.enableEarMonitorRoute(builder.getPushBase().enableEarMonitorRoute);
        this.mAudioDeviceModule.setServerMixStopBaestream(builder.getPushBase().stopBaePushStreamWhenServerMix);
        this.mAudioDeviceModule.enableAudioSinkStartOpt(builder.getPushBase().audioRenderSinkStartOpt);
        TEBundle parameter = this.mAudioDeviceModule.getParameter();
        if (builder.getPushBase().samiDiagnosisInVpaas != null) {
            JSONObject jSONObject = builder.getPushBase().samiDiagnosisInVpaas;
            try {
                parameter.setString("SamiDiagnosisParameters", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "SamiDiagnosisParameters")));
                parameter.setString("SamiDiagnosisThresholds", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "SamiDiagnosisThresholds")));
                parameter.setString("SamiDiagnosisModelPath", JSONObjectProtectorUtils.getString(jSONObject, "SamiDiagnosisModelPath"));
                parameter.setBool("SamiEnableDiagnosis", JSONObjectProtectorUtils.getBoolean(jSONObject, "SamiEnableDiagnosis"));
                parameter.setString("SamiDiagnosisSwitch", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(JSONObjectProtectorUtils.getJSONObject(jSONObject, "SamiDiagnosisSwitch")));
                parameter.setLong("SamiDiagnosisSwitchSampleFreq", JSONObjectProtectorUtils.getLong(jSONObject, "SamiDiagnosisSwitchSampleFreq"));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "<i", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        parameter.setBool("delay_enable_aec", builder.getPushBase().mDelayEnableAec);
        parameter.setInt("audio_db_cal_switch", builder.getAudioCalDBSwitch());
        parameter.setInt("audio_sample", builder.getAudioCaptureSampleHZ());
        parameter.setInt("audio_channels", builder.getAudioCaptureChannel());
        parameter.setInt("adm_audio_cap_sample_voip_mode", builder.getAudioCaptureSampleHZOnVoIP());
        parameter.setInt("adm_audio_cap_channel_voip_mode", builder.getAudioCaptureChannelOnVoIP());
        if (builder.usingAecV2Algorithm()) {
            parameter.setInt("adm_enable_agc", builder.usingAudioAgcOnAecV2Mode() ? 1 : 0);
            parameter.setInt("adm_enable_ns", builder.usingAudioRNNoise());
            parameter.setBool("enable_aec_v2", true);
        } else {
            parameter.setDouble("adm_aec_volume_coeff", 2.0d);
        }
        parameter.setDouble("noise_suppress", builder.getNoiseSuppress());
        parameter.setBool("enable_auto_volume", builder.isEnableAutoVolume());
        parameter.setBool("enable_ns_work_thread", builder.getPushBase().enableNsInWorkThread);
        parameter.setBool("enableStereoProcess", builder.getPushBase().enableStereoProcess);
        if (builder.getAudioCaptureDevice() == 5) {
            parameter.setBool("adm_enable_audio_high_quality", builder.isEnableAudioHighQuality());
            parameter.setBool("adm_using_direct_echo", true);
            if (builder.getAudioQuantizeGapPeriod() > 0) {
                parameter.setInt("adm_audio_record_power_gap_ms", builder.getAudioQuantizeGapPeriod());
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("ADM: Using audio adm as captuer [");
        if (builder.getAudioCaptureDevice() == 5) {
            z = true;
        } else {
            z = false;
        }
        sb2.append(z);
        sb2.append("]");
        AVLog.iod("LiveCoreImpl", StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("ADM: Using audio echo at adm [");
        sb3.append(parameter.getBool("adm_using_direct_echo"));
        sb3.append("]");
        AVLog.iod("LiveCoreImpl", StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("ADM: Using audio high quality [");
        sb4.append(builder.isEnableAudioHighQuality());
        sb4.append("]");
        AVLog.iod("LiveCoreImpl", StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("ADM: Using audio AecV2 [");
        sb5.append(builder.usingAecV2Algorithm());
        sb5.append(" ns ");
        sb5.append(builder.usingAudioRNNoise());
        sb5.append("]");
        AVLog.iod("LiveCoreImpl", StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("ADM: audio capture config  ");
        sb6.append(builder.getAudioCaptureSampleHZOnVoIP());
        sb6.append("HZ@");
        sb6.append(builder.getAudioCaptureChannelOnVoIP());
        sb6.append("c on VoIP mode");
        AVLog.iod("LiveCoreImpl", StringBuilderCache.release(sb6));
        parameter.setInt("adm_audio_player_channel", builder.getAudioChannel());
        parameter.setInt("adm_audio_player_sample", builder.getAudioSampleHZ());
        parameter.setInt("audio_bit_width", builder.getAudioBitwidth());
        parameter.setInt("audio_aec_auto_switch", builder.isEnableAecAutoSwitch() ? 1 : 0);
        parameter.setBool("adm_enable_filter_optimized", builder.isEnableByteAudioFilterOptimize());
        JSONObject admServerCfg = builder.getAdmServerCfg();
        if (builder.getAdmType() == 1 && admServerCfg != null) {
            if (builder.getPushBase().settinsByteAudioConfigLevel) {
                parameter.setInt("byteaudio_engine_opt_set_config_level", 1);
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("ByteAudio: server config:");
            sb7.append(admServerCfg);
            AVLog.iod("LiveCoreImpl", StringBuilderCache.release(sb7));
        }
        if (admServerCfg != null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(admServerCfg);
        } else {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        parameter.setString("adm_server_cfg", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        parameter.setBool("adm_audio_player_force_media_mode", true);
        setupHardwareEarMonitor(parameter, builder);
        parameter.setBool("fix_single_chorus_two_voices", builder.getPushBase().enableSingleChorusTwoVoicesFix);
        if (builder.getPushBase().enableOptimizeAudioMicObserver) {
            parameter.setBool("enable_optimize_mic_observer", builder.getPushBase().enableOptimizeAudioMicObserver);
        }
        if (builder.getPushBase().enableAudioTimestampAscend) {
            parameter.setBool("enable_audio_timestamp_ascend", builder.getPushBase().enableAudioTimestampAscend);
        }
        parameter.setBool("enable_sami_men_leak_fix", builder.getPushBase().enableSamiMemLeakFix);
        this.mAudioDeviceModule.setParameter(parameter);
        parameter.release();
        IVideoEffectProcessor videoEffectProcessor = builder.getVideoEffectProcessor();
        if (videoEffectProcessor != null) {
            AVLog.ioi("LiveCoreImpl", "Using extern video effect handler.");
        }
        this.mLiveStream = builder.createLiveStream(this.mWorkThreadHandler, this.mVideoCaptureHandler, this.mAudioDeviceModule, videoEffectProcessor);
        createLogServer(builder);
        if (builder.getVideoCaptureDevice() != 3) {
            this.mLiveStream.getVideoFilterMgr().enable(!builder.isEffectDisabled());
        }
        this.mLiveStream.getVideoFilterMgr().setVideoAnalysisSitiCycle(builder.getVideoAnalysisSitiCycle());
        this.mLiveStream.getVideoFilterMgr().setVideoAnalysisSitiMaxFrameArea(builder.getVideoAnalysisSitiMaxFrameArea());
        LiveCoreRoiSwitch liveCoreRoiSwitch = new LiveCoreRoiSwitch((LiveStream) this.mLiveStream);
        this.mRoiSwitch = liveCoreRoiSwitch;
        ((LiveStream) this.mLiveStream).setRoiSwitch(liveCoreRoiSwitch);
        ((LiveStream) this.mLiveStream).setTextureFrameAvailableListener(this);
        if (!builder.getPushBase().enableOptimizeAudioMicObserver) {
            ((LiveStream) this.mLiveStream).setAudioFrameAvailableListener(this);
        }
        this.mLayerControl = new LayerControl(builder.getPushBase().layerCreateTrackOptimize);
        this.mAudioDeviceControl = new AudioDeviceControl(this.mAudioDeviceModule);
        ((LiveStream) this.mLiveStream).setStreamUniqueIdentifier(builder.getStreamId());
        enableMixer(true, true);
        enableMixer(false, true);
        postLiveCoreLog(true);
        this.mLiveStream.getVideoFilterMgr().setSEIPayloadListener(new IFilterManager.SEIPayloadListener() { // from class: X.0OcB
            @Override // com.ss.avframework.livestreamv2.filter.IFilterManager.SEIPayloadListener
            public final void onSEIPayload(ByteBuffer byteBuffer) {
                this.LIZ.lambda$new$0(byteBuffer);
            }
        });
        this.mEnableScreenAudioCaptureEchoCancellation = builder.getPushBase().enableScreenAudioEchoCancellation;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("create livecore done ");
        sb8.append(this);
        AVLog.ioi("LiveCoreImpl", StringBuilderCache.release(sb8));
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void adaptedVideoResolution(int i, int i2) {
        adaptedVideoResolution(i, i2, 0);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void catchMediaData(Bundle bundle, ILiveStream.CatchMediaDataCallback catchMediaDataCallback) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.catchMediaData(bundle, catchMediaDataCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void catchVideo(Bundle bundle, ILiveStream.CatchVideoCallback catchVideoCallback) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.catchVideo(bundle, catchVideoCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableMirror(boolean z, boolean z2) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.enableMirror(z, z2);
        }
    }

    public static /* synthetic */ void lambda$release$1(Object obj, boolean[] zArr) {
        synchronized (obj) {
            zArr[0] = false;
            obj.notifyAll();
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void catchMediaData(Bundle bundle, ILiveStream.CatchPicCallback catchPicCallback) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.catchMediaData(bundle, catchPicCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public MediaTrack createTrack(MediaSource mediaSource, String str) {
        LiveStream liveStream = (LiveStream) this.mLiveStream;
        if (liveStream != null) {
            return liveStream.createTrack(mediaSource, str);
        }
        return null;
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void enableMixer(boolean z, boolean z2) {
        DeprecatedLogReportHelper.onEnableMixer(z, z2);
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.enableMixer(z, z2);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setPreviewMirror(boolean z, boolean z2) {
        RenderView renderView = this.mRenderView;
        if (renderView != null) {
            renderView.setMirror(z, z2);
            return;
        }
        ILayerControlExt iLayerControlExt = this.mLayerControl;
        if (iLayerControlExt == null) {
            return;
        }
        iLayerControlExt.setMirror(z, z2);
    }

    @Override // X.InterfaceC627330OcK
    public void onJniException(Throwable th, String str) {
        String str2 = str;
        if (th != null) {
            if (TextUtils.isEmpty(str2)) {
                str2 = "Jni Exception";
            }
            AVLog.logKibanaEvent(7, "LiveCoreImpl", "jni_exception", false, str2, th);
            AVLog.ioe("LiveCoreImpl", str2, th);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setAudioMute(boolean z, Object obj) {
        PrivacyCertManager.getInstance().saveCert(1, obj, "LiveCoreImpl.setAudioMute");
        com_ss_avframework_livestreamv2_core_LiveCoreImpl_302184931_com_ss_avframework_livestreamv2_core_LiveCoreImpl_setAudioMute(this, z);
        PrivacyCertManager.getInstance().popCert(1);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void switchAudioCapture(int i, Object obj) throws JSONException {
        PrivacyCertManager.getInstance().saveCert(1, obj, "LiveCoreImpl.switchAudioCapture");
        switchAudioCapture(i);
        PrivacyCertManager.getInstance().popCert(1);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void switchVideoCapture(int i, Object obj) {
        PrivacyCertManager.getInstance().saveCert(0, obj, "LiveCoreImpl.switchVideoCapture");
        com_ss_avframework_livestreamv2_core_LiveCoreImpl_1033448228_com_ss_avframework_livestreamv2_core_LiveCoreImpl_switchVideoCapture(this, i);
        PrivacyCertManager.getInstance().popCert(0);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public void enableAudioDeviceInputMonitor(boolean z, int i) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("enable", z);
            jSONObject.put("time_durantion_in_ms", i);
            AVLog.onLiveCoreAPI("enableAudioDeviceInputMonitor", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "enaaudevinpmo", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AudioDeviceModule audioDeviceModule = this.mAudioDeviceModule;
        if (audioDeviceModule != null) {
            audioDeviceModule.enableAudioDeviceInputMonitor(z, i);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void registerAudioRecordingCallback(Executor executor, AudioManager.AudioRecordingCallback audioRecordingCallback) throws JSONException {
        Object obj;
        try {
            JSONObject jSONObject = new JSONObject();
            Object obj2 = "";
            if (executor == null) {
                obj = "";
            } else {
                obj = executor;
            }
            jSONObject.put("executor", obj);
            if (audioRecordingCallback != null) {
                obj2 = audioRecordingCallback;
            }
            jSONObject.put("cb", obj2);
            AVLog.onLiveCoreAPI("registerAudioRecordingCallback", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "regaurec17cal1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null && audioRecordingCallback != null) {
            iLiveStream.registerAudioRecordingCallback(executor, audioRecordingCallback);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setAudioMute(boolean z, String str) {
        DeprecatedLogReportHelper.onSetAudioMute(z, str);
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.setAudioMute(z);
            if (!DeprecatedLogReportHelper.disableLog()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setAudioMute(");
                sb.append(z);
                sb.append(") eventFrom:");
                sb.append(str);
                AVLog.logKibana(4, "LiveCoreImpl", StringBuilderCache.release(sb), new Throwable());
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplayArea(RectF rectF, RectF rectF2) {
        if (this.mLayerControl instanceof LayerControl) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setDisplayArea crop:");
            sb.append(rectF);
            sb.append(", display:");
            sb.append(rectF2);
            AVLog.iow("LiveCoreImpl", StringBuilderCache.release(sb));
            ((LayerControl) this.mLayerControl).setCropAndDisplayRect(rectF, rectF2);
        }
    }

    private void setupHardwareEarMonitor(TEBundle tEBundle, LiveCore.Builder builder) {
        tEBundle.setInt("adm_support_hardware_ear_monitor", builder.getPushBase().supportHardWareEarMonitor);
        if (builder.getPushBase().admHardwareAudioEffectTable != null) {
            tEBundle.setString("adm_hardware_audio_effect_table", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(builder.getPushBase().admHardwareAudioEffectTable));
        }
        try {
            JSONObject jSONObject = builder.getPushBase().admHardwareAudioEffectTable;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    int i = JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject, next), "effect");
                    int i2 = JSONObjectProtectorUtils.getInt(JSONObjectProtectorUtils.getJSONObject(jSONObject, next), "eq");
                    new StringBuilder();
                    tEBundle.setInt(O.C("adm_hardware_audio_effect_table_", next, "_effect"), i);
                    new StringBuilder();
                    tEBundle.setInt(O.C("adm_hardware_audio_effect_table_", next, "_eq"), i2);
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "set3harearmo", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public IPushFrameAfterCapture createPushFrameAfterCapture(int i, int i2) throws NoSuchMethodException, SecurityException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create controlPushFrameAfterCapture object, width: ");
        sb.append(i);
        sb.append(" height: ");
        sb.append(i2);
        AVLog.iod("LiveCoreImpl", StringBuilderCache.release(sb));
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ss.avframework.livestreamv2.core.LiveCorePushFrameAfterCapture");
            Class<?> cls = Integer.TYPE;
            Constructor constructor = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getConstructor(LiveCore.class, RenderView.class, cls, cls);
            constructor.setAccessible(true);
            return (IPushFrameAfterCapture) constructor.newInstance(this, this.mLayerControl.getRenderView(), Integer.valueOf(i), Integer.valueOf(i2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "cpusfraafcap", "java/lang/Exception", ProfileManager.VERSION);
            AVLog.logKibana(6, "LiveCoreImpl", "createPushFrameAfterCapture fail.", null);
            return null;
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void registerScreenAudioPlayBack(final AudioRecordThread.IAudioRecordThreadObserver iAudioRecordThreadObserver, final int i) throws JSONException {
        Object obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerScreenAudioPlayBack, flag: ");
        sb.append(i);
        AVLog.logKibana(4, "LiveCoreImpl", StringBuilderCache.release(sb), null);
        try {
            JSONObject jSONObject = new JSONObject();
            if (iAudioRecordThreadObserver == null) {
                obj = "";
            } else {
                obj = iAudioRecordThreadObserver;
            }
            jSONObject.put("observer", obj);
            jSONObject.put("flag", i);
            AVLog.onLiveCoreAPI("registerScreenAudioPlayBack", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "regscrauplbac", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.5
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                LiveCoreImpl liveCoreImpl = LiveCoreImpl.this;
                ILiveStream iLiveStream = liveCoreImpl.mLiveStream;
                if (iLiveStream != null) {
                    if (liveCoreImpl.mScreenAudioPlaybackObserver != null) {
                        iLiveStream.registerScreenAudioPlayBack(null, i);
                        LiveCoreImpl.this.mScreenAudioPlaybackObserver.release();
                        LiveCoreImpl.this.mScreenAudioPlaybackObserver = null;
                    }
                    if (i == 1) {
                        LiveCoreImpl liveCoreImpl2 = LiveCoreImpl.this;
                        liveCoreImpl2.mScreenAudioPlaybackObserver = new ScreenAudioPlaybackObserver(liveCoreImpl2.createInputAudioStream(), iAudioRecordThreadObserver, LiveCoreImpl.this.mAudioDeviceModule);
                        LiveCoreImpl liveCoreImpl3 = LiveCoreImpl.this;
                        liveCoreImpl3.mScreenAudioPlaybackObserver.enableAec(liveCoreImpl3.mEnableScreenAudioCaptureEchoCancellation);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("mEnableScreenAudioCaptureEchoCancellation, value: ");
                        sb2.append(LiveCoreImpl.this.mEnableScreenAudioCaptureEchoCancellation);
                        AVLog.logKibana(4, "LiveCoreImpl", StringBuilderCache.release(sb2), null);
                        LiveStream liveStream = (LiveStream) LiveCoreImpl.this.mLiveStream;
                        if (liveStream != null && liveStream.getLiveStreamBuilder() != null) {
                            LiveCoreImpl.this.mScreenAudioPlaybackObserver.setVolume(liveStream.getLiveStreamBuilder().getGameInnerVolume());
                        }
                    }
                    LiveCoreImpl liveCoreImpl4 = LiveCoreImpl.this;
                    liveCoreImpl4.mLiveStream.registerScreenAudioPlayBack(liveCoreImpl4.mScreenAudioPlaybackObserver, i);
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateSdkParams(final String str, ILiveStream.ISdkParamsUpdateCallback iSdkParamsUpdateCallback) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("sdkParamsNew", str);
            jSONObject.put("callback", iSdkParamsUpdateCallback);
            AVLog.onLiveCoreAPI("updateSdkParams", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.liv10", "usdp", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (str == null) {
            return;
        }
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.updateSdkParams(str, iSdkParamsUpdateCallback);
        }
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.12
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                AVLog.ioi("LiveCoreImpl", O.C("Calling updateSdkParams:", str));
                AudioDeviceModule audioDeviceModule = LiveCoreImpl.this.mAudioDeviceModule;
                if (audioDeviceModule != null && audioDeviceModule.getAdmType() == 1) {
                    try {
                        LiveCoreImpl.this.updateByteAudioConfig(JSONObjectProtectorUtils.getJSONObject(JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "PushBase"), "adm_server_cfg"));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.av.liv2.co.LiveCoreImpl$12", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    }
                }
            }
        });
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setDisplay(View view, long j) {
        long j2 = j;
        if (view == this.mDisplayView) {
            return;
        }
        this.mDisplayView = view;
        LiveCore.Builder builder = getBuilder();
        if (builder.getSdkSetting().switchParams.LJIILJJIL()) {
            j2 |= 256;
        }
        if (builder.getPushBase().enable_render_fixed_size) {
            j2 |= 512;
        }
        if (builder.getPushBase().enable_mixer_render_init_opt) {
            j2 |= 1024;
        }
        String uuid = MiscUtils.getUUID("cam");
        ILayerControlExt iLayerControlExt = this.mLayerControl;
        if (iLayerControlExt instanceof LayerControl) {
            ((LayerControl) iLayerControlExt).setDisplay(view, this.mWorkThreadHandler, uuid, j2);
            ((LayerControl) this.mLayerControl).setDirectRenderWhenOneLayerOnly(builder.getPushBase().disableMixWhenSingleLayerOnly);
            checkFixedSize();
            this.mLayerControl.setPreViewFps(builder.getPushBase().previewFps);
            setDisplayPlanarRender(this.mDisplayPlanarRender);
            RenderVideoSink renderView = this.mLayerControl.getRenderView();
            if (renderView != null) {
                this.mLocalRenderName = renderView.name();
                RenderFilter renderFilter = this.mRenderFilter;
                if (renderFilter != null) {
                    renderFilter.setRenderView(renderView);
                    renderFilter.setDropFirstFrames(builder.getPushBase().renderFilterDropFirstFrames);
                    renderFilter.setCrashFix(builder.getPushBase().renderFilterCrashFix);
                }
                renderView.setRenderInfoListener(new RenderVideoSink.RenderInfoListener() { // from class: X.0OcH
                    @Override // com.ss.avframework.opengl.RenderVideoSink.RenderInfoListener
                    public final void onInfo(int i, int i2, int i3) {
                        this.a.lambda$setDisplay$6(i, i2, i3);
                    }
                });
            }
        }
        if (this.mCameraStreamLayer == null) {
            configCameraLayer(uuid);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void adaptedVideoResolution(int i, int i2, int i3) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            iLiveStream.adaptedVideoResolution(i, i2, i3);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int addSeiField(String str, Object obj, int i) {
        return addSeiField(str, obj, i, true, true);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void addUserMetaData(final String str, final String str2, final int i) {
        this.mWorkThreadHandler.post(new Runnable() { // from class: com.ss.avframework.livestreamv2.core.LiveCoreImpl.9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ILiveStream iLiveStream = LiveCoreImpl.this.mLiveStream;
                if (iLiveStream != null) {
                    iLiveStream.addUserMetaData(str, str2, i);
                }
            }
        });
        LiveCore.ILiveForInteractListener iLiveForInteractListener = this.mInteractEngineListener;
        if (iLiveForInteractListener != null) {
            iLiveForInteractListener.onInfo(3, 0, i, str, str2);
        }
    }

    public void reportLiveCoreError(int i, int i2, Exception exc) {
        ILiveStream.ILiveStreamErrorListener iLiveStreamErrorListener = this.mErrorListener;
        if (iLiveStreamErrorListener != null) {
            try {
                iLiveStreamErrorListener.onError(i, i2, exc);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.co.liv10", "rlivcorer", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public void reportLiveCoreInfo(int i, int i2, int i3) {
        ILiveStream.ILiveStreamInfoListener iLiveStreamInfoListener = this.mInfoListener;
        if (iLiveStreamInfoListener != null) {
            try {
                iLiveStreamInfoListener.onInfo(i, i2, i3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.co.liv10", "rlivcori", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$setDisplay$6(int i, int i2, int i3) {
        if (i == 1) {
            reportLiveCoreInfo(301, i2, i3);
            AVLog.ioi("LiveCoreImpl", "MSG_EGL_SURFACE_DESTROYED  from livecore");
        } else if (i == 2) {
            reportLiveCoreInfo(302, i2, i3);
            AVLog.ioi("LiveCoreImpl", "MSG_EGL_SURFACE_WILL_BE_CREATED  from livecore");
        } else {
            if (i != 3) {
                return;
            }
            this.mLiveStreamLogService.onReportFirstRender();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public RenderVideoSink createRenderVideoSink(String str, int i, int i2) {
        ILayerControlExt iLayerControlExt = this.mLayerControl;
        if (iLayerControlExt != null) {
            Object objCreateLayerExt = iLayerControlExt.createLayerExt(str, VideoMixer.VideoMixerDescription.INVISIABLE(), i, i2, 2);
            if (objCreateLayerExt instanceof LayerControl.Layer) {
                return (RenderVideoSink) objCreateLayerExt;
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.avframework.engine.AudioDeviceModule.Observer
    public void onADMInfo(int i, int i2, long j) {
        if (i == 5) {
            LiveStream liveStream = (LiveStream) this.mLiveStream;
            if (liveStream != null) {
                liveStream.onCalculatePcmPowerEvent(i2);
                return;
            }
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 6) {
                                if (i != 7) {
                                    if (i != 10) {
                                        if (i == 11) {
                                            reportLiveCoreInfo(36, i2, (int) j);
                                            return;
                                        }
                                        return;
                                    } else {
                                        this.mSupportEarMonitor = true;
                                        reportLiveCoreInfo(31, i2, (int) j);
                                        return;
                                    }
                                }
                                reportLiveCoreInfo(26, i2, 0);
                                return;
                            }
                            reportLiveCoreInfo(25, i2, 0);
                            return;
                        }
                        reportLiveCoreInfo(24, i2, 0);
                        return;
                    }
                    reportLiveCoreInfo(23, i2, 0);
                    return;
                }
                reportLiveCoreInfo(22, i2, 0);
                return;
            }
            reportLiveCoreInfo(32, i2, (int) j);
            return;
        }
        reportLiveCoreInfo(33, i2, (int) j);
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public void setAudioMute(boolean z, Object obj, String str) {
        m1004x5484853c(this, z, obj);
        if (!DeprecatedLogReportHelper.disableLog()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setAudioMute(");
            sb.append(z);
            sb.append(") eventFrom:");
            sb.append(str);
            sb.append(" Object:");
            sb.append(obj.toString());
            AVLog.logKibana(4, "LiveCoreImpl", StringBuilderCache.release(sb), new Throwable());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02b7 A[Catch: ClassCastException -> 0x02ed, TryCatch #2 {ClassCastException -> 0x02ed, blocks: (B:106:0x028e, B:108:0x0294, B:110:0x0297, B:112:0x029d, B:113:0x029f, B:115:0x02a2, B:120:0x02bd, B:116:0x02b7, B:122:0x02d8), top: B:141:0x028c }] */
    /* JADX WARN: Removed duplicated region for block: B:22:0x005f A[Catch: ClassCastException -> 0x0337, TryCatch #1 {ClassCastException -> 0x0337, blocks: (B:14:0x003b, B:16:0x003e, B:18:0x0044, B:19:0x0046, B:21:0x0049, B:25:0x0064, B:130:0x0310, B:132:0x0319, B:22:0x005f, B:134:0x0322, B:127:0x0309), top: B:140:0x0037 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f1 A[Catch: ClassCastException -> 0x0187, TryCatch #0 {ClassCastException -> 0x0187, blocks: (B:43:0x00c7, B:45:0x00cd, B:47:0x00d1, B:49:0x00d7, B:50:0x00d9, B:52:0x00dc, B:57:0x00f7, B:66:0x0132, B:68:0x013e, B:53:0x00f1, B:70:0x0172), top: B:139:0x00c5 }] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ce A[Catch: ClassCastException -> 0x026e, TryCatch #3 {ClassCastException -> 0x026e, blocks: (B:76:0x01a5, B:78:0x01ab, B:80:0x01ae, B:82:0x01b4, B:83:0x01b6, B:85:0x01b9, B:90:0x01d4, B:86:0x01ce), top: B:142:0x01a3 }] */
    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onInteractEvent(int r21, int r22, java.lang.Object... r23) {
        /*
            Method dump skipped, instructions count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.avframework.livestreamv2.core.LiveCoreImpl.onInteractEvent(int, int, java.lang.Object[]):void");
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore, com.ss.avframework.livestreamv2.ILiveStream
    public int setAudioBitrateAndProfile(int i, int i2, boolean z, boolean z2) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream != null) {
            return iLiveStream.setAudioBitrateAndProfile(i, i2, z, z2);
        }
        return -1;
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore
    public RenderVideoSink createRenderVideoSink(String str, View view, Handler handler, boolean z) {
        if (!(view instanceof SurfaceView) && !(view instanceof TextureView)) {
            return null;
        }
        return RenderViewFactory.createRenderVideoSink(str, view, this.mWorkThreadHandler, null, 0L);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(ByteBuffer byteBuffer, int i, int i2, int i3, long j) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return 0;
        }
        return iLiveStream.pushVideoFrame(byteBuffer, i, i2, i3, j);
    }

    private void updateRtcNetStats(int i, int i2, int i3, float f, int i4) {
        BandwidthCoordinator bandwidthCoordinator;
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream instanceof LiveStream) {
            LiveStream liveStream = (LiveStream) iLiveStream;
            if (liveStream.getBandwidthCoordinator() != null && (bandwidthCoordinator = liveStream.getBandwidthCoordinator()) != null) {
                bandwidthCoordinator.updateRtcNetStats(i, i2, i3, f, i4);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int addSeiField(String str, Object obj, int i, boolean z, boolean z2) {
        return addSeiField(str, obj, i, z, z2, 0);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateRtcResolutionStats(int i, int i2, int i3, int i4, int i5) {
        BandwidthCoordinator bandwidthCoordinator;
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream instanceof LiveStream) {
            iLiveStream.updateRtcResolutionStats(i, i2, i3, i4, i5);
            LiveStream liveStream = (LiveStream) iLiveStream;
            if (liveStream.getBandwidthCoordinator() != null && (bandwidthCoordinator = liveStream.getBandwidthCoordinator()) != null) {
                bandwidthCoordinator.updateRtcResolutionStats(i, i2, i3, i4, i5);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.IAudioFrameAvailableListener
    public void onAudioFrameAvailable(Buffer buffer, int i, int i2, int i3, long j) {
        ArrayList arrayList;
        synchronized (this.mAudioFrameListenersFence) {
            arrayList = new ArrayList(this.mAudioFrameListeners);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((ILiveStream.IAudioFrameAvailableListener) it.next()).onAudioFrameAvailable(buffer, i, i2, i3, j);
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.LiveCore.ILiveCoreVideoFrameAvailableListener
    public void onI420FrameAvailable(ByteBuffer byteBuffer, int i, int i2, long j, Object... objArr) {
        ArrayList arrayList;
        synchronized (this.mTextureFrameListenersFence) {
            arrayList = new ArrayList(this.mTextureFrameListeners);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener = (ILiveStream.ITextureFrameAvailableListener) it.next();
            if (iTextureFrameAvailableListener instanceof LiveCore.ILiveCoreVideoFrameAvailableListener) {
                ((LiveCore.ILiveCoreVideoFrameAvailableListener) iTextureFrameAvailableListener).onI420FrameAvailable(byteBuffer, i, i2, j, objArr);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3, int i4, long j) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return 0;
        }
        return iLiveStream.pushAudioFrame(byteBuffer, i, i2, i3, i4, j);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public void updateLiveResolutionStats(int i, int i2, int i3, int i4, int i5, int i6) {
        BandwidthCoordinator bandwidthCoordinator;
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream instanceof LiveStream) {
            iLiveStream.updateLiveResolutionStats(i, i2, i3, i4, i5, i6);
            LiveStream liveStream = (LiveStream) iLiveStream;
            if (liveStream.getBandwidthCoordinator() != null && (bandwidthCoordinator = liveStream.getBandwidthCoordinator()) != null) {
                bandwidthCoordinator.updateLiveResolutionStats(i, i2, i3, i4, i5, i6);
            }
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int addSeiField(String str, Object obj, int i, boolean z, boolean z2, int i2) {
        ILiveStream iLiveStream;
        LiveCore.ILiveForInteractListener iLiveForInteractListener = this.mInteractEngineListener;
        if (iLiveForInteractListener != null && obj != null) {
            iLiveForInteractListener.onInfo(4, i2, 0, str, obj);
            if (obj instanceof ByteBuffer) {
                ByteBuffer byteBuffer = (ByteBuffer) obj;
                if (byteBuffer.position() != 0) {
                    byteBuffer.position(0);
                }
            }
        }
        if ((this.mIsOnlySendSeiToRTC && str != null && str.equals("ktv_sei")) || (iLiveStream = this.mLiveStream) == null) {
            return 0;
        }
        return iLiveStream.addSeiField(str, obj, i, z, z2, i2);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(ByteBuffer byteBuffer, ByteBuffer byteBuffer2, ByteBuffer byteBuffer3, int i, int i2, int i3, long j) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return 0;
        }
        return iLiveStream.pushVideoFrame(byteBuffer, byteBuffer2, byteBuffer3, i, i2, i3, j);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return 0;
        }
        return iLiveStream.pushVideoFrame(i, z, i2, i3, i4, fArr, j);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Bundle bundle) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return 0;
        }
        return iLiveStream.pushVideoFrame(i, z, i2, i3, i4, fArr, j, bundle);
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream.ITextureFrameAvailableListener
    public void onTextureFrameAvailable(EGLContext eGLContext, int i, boolean z, int i2, int i3, long j, float[] fArr, Object... objArr) {
        ArrayList arrayList;
        synchronized (this.mTextureFrameListenersFence) {
            arrayList = new ArrayList(this.mTextureFrameListeners);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener = (ILiveStream.ITextureFrameAvailableListener) it.next();
            if (iTextureFrameAvailableListener != null) {
                iTextureFrameAvailableListener.onTextureFrameAvailable(eGLContext, i, z, i2, i3, j, fArr, objArr);
            }
        }
        LiveStreamLogService liveStreamLogService = this.mLiveStreamLogService;
        LiveCore.Builder builder = getBuilder();
        if (builder != null && !builder.getRedundantCallbackOpt() && liveStreamLogService != null) {
            liveStreamLogService.addTextureFrameAvailable();
        }
        SurfaceCallbackManager surfaceCallbackManager = this.mSurfaceCallbackManager;
        if (surfaceCallbackManager != null) {
            surfaceCallbackManager.callbackFrame(i, z, fArr, i2, i3, j, objArr);
        }
    }

    @Override // com.ss.avframework.livestreamv2.ILiveStream
    public int pushVideoFrame(int i, boolean z, int i2, int i3, int i4, float[] fArr, long j, Bundle bundle, Map<String, Object> map) {
        ILiveStream iLiveStream = this.mLiveStream;
        if (iLiveStream == null) {
            return 0;
        }
        return iLiveStream.pushVideoFrame(i, z, i2, i3, i4, fArr, j, bundle, map);
    }
}
