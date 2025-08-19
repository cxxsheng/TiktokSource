package com.ss.texturerender;

import O.O;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.hardware.HardwareBuffer;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ScaleGestureDetector;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateOnFrameAvailableListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.texturerender.TextureRenderer;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.base.EGLRuntime;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.EffectTextureManager;
import com.ss.texturerender.effect.HardwareBuffer2GLCopyFilter;
import com.ss.texturerender.effect.PureColorDetector;
import com.ss.texturerender.math.ColorConversion;
import com.ss.texturerender.math.Quaternion;
import com.ss.texturerender.overlay.FrameTimeQueue;
import com.ss.texturerender.producer.IFrameProducer;
import com.ss.texturerender.producer.ImageReaderProducer;
import com.ss.texturerender.touch.TouchHelper;
import com.ss.texturerender.vsync.IVsyncCallback;
import com.ss.texturerender.vsync.IVsyncHelper;
import com.ss.texturerender.vsync.VsyncHelperFactory;
import com.ss.ttm.player.MediaPlayer;
import java.io.Serializable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.locks.ReentrantLock;
import t.TimonTransmit;

/* loaded from: classes47.dex */
public class VideoSurfaceTexture extends SurfaceTexture implements Serializable, TextureRenderer.OnTextureFocusLossListener, IVsyncCallback {
    public static final int ERROR_SR_EXE_FAIL = 2;
    public static final int ERROR_SR_INIT_FAIL = 1;
    public final String TAG;
    public double mAccumulatedPlayingTime;
    public Bundle mAesBoostParamsBundle;
    public int mBeginSRThreshold;
    public int mBitDepth;
    public Bundle mBrightnessBalanceBundle;
    public int mCheckGeomeCount;
    public EffectConfig mConfig;
    public Looper mCreateLooper;
    public int mCurrentEffectProcessDepth;
    public double mCurrentEffectStartTime;
    public int mDataSpace;
    public int mDoMirrorFirst;
    public int mDropCount;
    public EGLRuntime mEGLRuntime;
    public double mEffectChainAccumulatedTime;
    public float mEffectChainAverageTime;
    public int mEffectChainFrameCount;
    public double mEffectChainStartTime;
    public EffectTexture mEffectTexture;
    public EGLConfig mEglConfig;
    public EGLContext mEglContext;
    public EGLDisplay mEglDisplay;
    public volatile EGLSurface mEglSurface;
    public int mEnableExtraSurfaceRenderCallback;
    public int mEnableGlBlitToSceenForHardWareBuffer;
    public int mEnableGlBlitToScreen;
    public int mEnableNativeWindow;
    public int mEnableResetCropParamsInRender;
    public int mEnableUseEglDummySurface;
    public final TextureRenderEventLogger mEventLogger;
    public ConcurrentHashMap<Surface, Bundle> mExtraRenderCropParamsBundleMap;
    public HashMap<Surface, EGLSurface> mExtraSurfaceMap;
    public float mFPS;
    public boolean mFirstFrameRendered;
    public int mForbidReuseVideoSurfaceTexture;
    public VideoSurface.SaveFrameCallback mFrameCallback;
    public Bundle mFrameCallbackBundle;
    public int mFrameCallbackInRenderThread;
    public int mFrameCount;
    public int mFrameCountReceived;
    public List<FrameMetaData> mFrameMetaData;
    public IFrameProducer mFrameProducer;
    public boolean mFrameReady;
    public int mFreezeDirector;
    public int mGlBlitSkipGLFinish;
    public int mHDRType;
    public HardwareBuffer mHardwareBuffer;
    public final Object mHardwareBufferObject;
    public EffectTexture mHardwareBufferTexture;
    public HardwareBuffer2GLCopyFilter mHardwareBufferTextureFilter;
    public Quaternion mHeadPose;
    public int mHeadposeCallbackIntegral;
    public long mIdleTimeStamp;
    public boolean mIgnoreSRResCheck;
    public boolean mIsMakeCurrent;
    public volatile int mIsMirrorHorizontal;
    public volatile int mIsMirrorVertical;
    public boolean mIsPaused;
    public boolean mIsPreRender;
    public volatile boolean mIsRelease;
    public volatile int mLastComeFrameType;
    public double mLastFrameTime;
    public volatile int mLayoutMode;
    public volatile float mLayoutRatio;
    public ReentrantLock mLock;
    public Bundle mMainRenderCropParamsBundle;
    public NativeWindow mNativeWindow;
    public boolean mNeedCheckGeome;
    public int mNotKeepLastParams;
    public long mObjectId;
    public volatile VideoSurface mOffScreenSurface;
    public MyOnFrameAvailableListener mOnFrameAvailableListener;
    public int mOpenVQScore;
    public CopyOnWriteArrayList<Bundle> mParamList;
    public HashMap<Integer, Double> mPerEffectAccumulatedTime;
    public HashMap<Integer, Float> mPerEffectAverageTime;
    public HashMap<Integer, Integer> mPerEffectFrameCount;
    public PureColorDetector.Params mPureColorDetectorParams;
    public int mRGBBitsFromEGLConfig;
    public int[] mRect;
    public volatile boolean mReleaseOffScreenSurfaceFinish;
    public Handler mRenderHandler;
    public Bundle mRenderMsgBundle;
    public Surface mRenderSurface;
    public volatile int mRenderWhenSizeChange;
    public Bundle mRoiSRParamsBundle;
    public volatile int mRotationType;
    public float mSRProcessAverageCostTime;
    public Bundle mSRProcessParamter;
    public int mSRProcessScaleType;
    public volatile float mSRProcessSuccessRate;
    public Bundle mSaveFrameBundle;
    public int mSaveFrameCount;
    public int mSerial;
    public float mSharpenCostTime;
    public float mSharpenSuccessRate;
    public int mSkipFiliterCallGlClear;
    public int mSkipFilterCallGlFinish;
    public long mStartPlayTimeNanos;
    public int mState;
    public List<Integer> mStaticMetadata;
    public volatile int mSuperOpen;
    public Message mSyncMsg;
    public int mSyncSetVsync;
    public int mSyncUpdateSurface;
    public int mTexHeight;
    public int mTexType;
    public int mTexWidth;
    public ITexture mTextureId;
    public LinkedList<EffectTexture> mTextureQueue;
    public TextureRenderer mTextureRenderer;
    public long mTid;
    public TouchHelper mTouchHelper;
    public HashMap<Integer, Integer> mTrackingErrorCode;
    public HashMap<Integer, String> mTrackingErrorMsg;
    public Surface mUpdateSurface;
    public long mUpdateSurfaceTime;
    public HashMap<Integer, Integer> mUsingEffect;
    public boolean mUsingSRDirectDraw;
    public boolean mUsingSharpenDirectDraw;
    public Bundle mVQScoreBundle;
    public float mVQScoreProcessAverageCostTime;
    public float mVQScoreProcessSuccessRate;
    public volatile int mViewportHeight;
    public volatile int mViewportWidth;
    public IVsyncHelper mVsyncHelper;
    public static int[] resWdithTab = {480, 540, 544, 576, 576, 576};
    public static int[] resHeightTab = {864, 960, 960, 1024, 648, 1016};

    /* loaded from: classes46.dex */
    public interface TextureDrawCallback {
        void onTextureUpdate(int i, float f, float f2, float f3, float f4);

        void onTextureUpdate(int i, long j);

        void onTextureUpdate(int i, Surface surface, long j);
    }

    public interface TextureErrorCallback {
        void onTextureRenderError(int i, int i2, String str);
    }

    @Override // com.ss.texturerender.TextureRenderer.OnTextureFocusLossListener
    public void onFocusLoss() {
        this.mIsMakeCurrent = false;
    }

    public void preRender() {
        this.mIsPreRender = true;
    }

    public void releaseOther() {
    }

    /* loaded from: classes46.dex */
    public static class FrameMetaData {
        public Map<Integer, String> mFrameMetaData;
        public long mMasterClockDiff;
        public long mPts;
        public long mReleaseNanoTime;

        public long getReleaseNanoTime() {
            return this.mReleaseNanoTime;
        }

        public String getStringifiedTileInfo() {
            Map<Integer, String> map = this.mFrameMetaData;
            if (map == null) {
                return null;
            }
            return map.get(74);
        }

        public FrameMetaData(long j, long j2, long j3, Map<Integer, String> map) {
            this.mPts = j;
            this.mReleaseNanoTime = j2;
            this.mMasterClockDiff = j3;
            this.mFrameMetaData = map;
        }
    }

    public EffectConfig getEffectConfig() {
        return this.mConfig;
    }

    public int getEnableUseEglDummySurface() {
        return this.mEnableUseEglDummySurface;
    }

    public TextureRenderEventLogger getEventLogger() {
        return this.mEventLogger;
    }

    public HashMap<Surface, EGLSurface> getExtraRealSurfaces() {
        return this.mExtraSurfaceMap;
    }

    public Bundle getFrameCallbackBundle() {
        return this.mFrameCallbackBundle;
    }

    public int getFrameCountReceived() {
        return this.mFrameCountReceived;
    }

    public int getLastComeFrameType() {
        return this.mLastComeFrameType;
    }

    public long getOjbectId() {
        return this.mObjectId;
    }

    public CopyOnWriteArrayList<Bundle> getParamList() {
        return this.mParamList;
    }

    public PureColorDetector.Params getPureColorDetectorParams() {
        return this.mPureColorDetectorParams;
    }

    public Handler getRenderHandler() {
        return this.mRenderHandler;
    }

    public Surface getRenderSurface() {
        return this.mRenderSurface;
    }

    public int getSerial() {
        return this.mSerial;
    }

    public int getState() {
        return this.mState;
    }

    public long getSurfaceUpdateTime() {
        return this.mUpdateSurfaceTime;
    }

    public int getTexHeight() {
        return this.mTexHeight;
    }

    public ITexture getTexId() {
        return this.mTextureId;
    }

    public int getTexWidth() {
        return this.mTexWidth;
    }

    public TextureRenderer getTextureRender() {
        return this.mTextureRenderer;
    }

    public Surface getUpdateSurface() {
        return this.mUpdateSurface;
    }

    public int getUseSr() {
        return this.mSuperOpen;
    }

    public boolean isPreRender() {
        return this.mIsPreRender;
    }

    public boolean isRelease() {
        return this.mIsRelease;
    }

    public boolean isUpdateFrame() {
        return this.mFrameReady;
    }

    public int texType() {
        return this.mTexType;
    }

    public String toString() {
        return this.TAG;
    }

    public void lock() {
        this.mLock.lock();
    }

    public void resetFlag() {
        this.mUsingEffect.clear();
    }

    public void unlock() {
        this.mLock.unlock();
    }

    public static class MyOnFrameAvailableListener implements SurfaceTexture.OnFrameAvailableListener, IFrameAvailableListener {
        public final String TAG;
        public DelegateOnFrameAvailableListener _d_p;
        public boolean mIsEnable;
        public final WeakReference<VideoSurfaceTexture> mRef;

        public void disable() {
            this.mIsEnable = false;
        }

        @Override // com.ss.texturerender.IFrameAvailableListener
        public void onFrameAvailable() {
            onAvailable(2);
        }

        @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
        public void onFrameAvailable(SurfaceTexture surfaceTexture) {
            onAvailable(1);
        }

        public MyOnFrameAvailableListener(VideoSurfaceTexture videoSurfaceTexture) {
            this.mIsEnable = true;
            this.TAG = videoSurfaceTexture.TAG;
            this.mRef = new WeakReference<>(videoSurfaceTexture);
            this.mIsEnable = true;
        }

        public void onAvailable(int i) {
            VideoSurfaceTexture videoSurfaceTexture = this.mRef.get();
            if (videoSurfaceTexture == null) {
                return;
            }
            videoSurfaceTexture.onFrameAvailable(this.mIsEnable, i);
        }
    }

    public void effectChainBegin() {
        this.mEffectChainStartTime = SystemClock.elapsedRealtime();
        this.mCurrentEffectProcessDepth = 0;
    }

    @Override // android.graphics.SurfaceTexture
    public void finalize() throws Throwable {
        TextureRenderLog.i(this.mTexType, this.TAG, "finalize");
        releaseInternal();
        super.finalize();
    }

    public VideoSurfaceTexture getExtraVideoSurfaceTexture() {
        TextureRenderer textureRenderer = this.mTextureRenderer;
        if (textureRenderer != null) {
            return textureRenderer.getExtraVideoSurfaceTexture();
        }
        return null;
    }

    public int[] getRect() {
        if (this.mLastComeFrameType != 3 && this.mLastComeFrameType != 4) {
            return null;
        }
        return this.mRect;
    }

    public int getViewportHeight() {
        int consumerHeight = getConsumerHeight(this.mEglSurface);
        if (this.mViewportHeight != consumerHeight) {
            this.mViewportHeight = consumerHeight;
        }
        return this.mViewportHeight;
    }

    public int getViewportWidth() {
        int consumerWidth = getConsumerWidth(this.mEglSurface);
        if (this.mViewportWidth != consumerWidth) {
            this.mViewportWidth = consumerWidth;
        }
        return this.mViewportWidth;
    }

    public void handleUpdateVideoStateForStop() {
        this.mDropCount = 0;
        IVsyncHelper iVsyncHelper = this.mVsyncHelper;
        if (iVsyncHelper != null) {
            iVsyncHelper.removeObserver(this);
        }
        this.mFreezeDirector = 0;
    }

    public boolean isCurrentObject() {
        EGLRuntime eGLRuntime = this.mEGLRuntime;
        if (eGLRuntime != null && eGLRuntime.isCurrentObject(this.mObjectId)) {
            return true;
        }
        return false;
    }

    public boolean isMakeCurrent() {
        if (this.mIsMakeCurrent && this.mEglSurface != EGL14.EGL_NO_SURFACE) {
            return true;
        }
        return false;
    }

    @Override // android.graphics.SurfaceTexture
    public void release() {
        TextureRenderLog.i(this.mTexType, this.TAG, com.xiaomi.push.BuildConfig.BUILD_TYPE);
        releaseInternal();
        super.release();
    }

    public boolean couldForceRelease() {
        if (SystemClock.elapsedRealtime() - this.mIdleTimeStamp > 120000) {
            return true;
        }
        return false;
    }

    public IFrameProducer getFrameProducer() {
        if (this.mFrameProducer == null && Build.VERSION.SDK_INT >= 28) {
            ImageReaderProducer imageReaderProducer = new ImageReaderProducer(this.mTexType);
            this.mFrameProducer = imageReaderProducer;
            imageReaderProducer.setOnFrameAvailableListener(this.mOnFrameAvailableListener, this.mRenderHandler);
        }
        return this.mFrameProducer;
    }

    public Bundle getSaveFrameBundle() {
        Bundle bundleDeepCopy;
        synchronized (this.mSaveFrameBundle) {
            if (!this.mSaveFrameBundle.isEmpty()) {
                bundleDeepCopy = this.mSaveFrameBundle.deepCopy();
                this.mSaveFrameBundle = new Bundle();
            } else {
                bundleDeepCopy = null;
            }
        }
        return bundleDeepCopy;
    }

    @Override // com.ss.texturerender.vsync.IVsyncCallback
    public void notifyVsync() {
        boolean z = false;
        if (this.mLastComeFrameType != 0) {
            if (this.mSyncSetVsync == 1 && DeviceManager.isVRDevice()) {
                z = true;
            }
            sendRenderMsg(1, z);
            return;
        }
        sendRenderMsg(0, false);
    }

    public void playerRenderStart() {
        IVsyncHelper iVsyncHelper;
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null && manager.isAsyncRelaseSurfaceTexture() && this.mTexType == 0 && (iVsyncHelper = this.mVsyncHelper) != null) {
            iVsyncHelper.addObserver(this);
        }
    }

    @Override // android.graphics.SurfaceTexture
    public void updateTexImage() {
        if (this.mLastComeFrameType == 3 || this.mLastComeFrameType == 4) {
            return;
        }
        IFrameProducer iFrameProducer = this.mFrameProducer;
        if (iFrameProducer != null && this.mLastComeFrameType == 2) {
            iFrameProducer.updateImage();
        } else {
            super.updateTexImage();
        }
    }

    public void effectChainEnd() {
        double dElapsedRealtime = SystemClock.elapsedRealtime() - this.mEffectChainStartTime;
        if (this.mCurrentEffectStartTime == 0.0d) {
            return;
        }
        double d = this.mEffectChainAccumulatedTime + dElapsedRealtime;
        this.mEffectChainAccumulatedTime = d;
        int i = this.mEffectChainFrameCount + 1;
        this.mEffectChainFrameCount = i;
        if (i > 0) {
            this.mEffectChainAverageTime = (float) (d / i);
        }
    }

    public synchronized VideoSurface getOffScreenSurface() {
        if (this.mIsRelease) {
            return null;
        }
        if (this.mOffScreenSurface == null) {
            this.mOffScreenSurface = new VideoSurface(this);
        }
        this.mIdleTimeStamp = -9223372036854775807L;
        return this.mOffScreenSurface;
    }

    @Override // android.graphics.SurfaceTexture
    public long getTimestamp() {
        if (this.mLastComeFrameType == 3) {
            return System.nanoTime();
        }
        if (this.mLastComeFrameType == 4) {
            return System.nanoTime();
        }
        IFrameProducer iFrameProducer = this.mFrameProducer;
        if (iFrameProducer != null && this.mLastComeFrameType == 2) {
            return iFrameProducer.getTimestamp();
        }
        return super.getTimestamp();
    }

    public boolean makeCurrent() {
        int i = 0;
        if (!makeCurrent(this.mEglSurface)) {
            return false;
        }
        this.mIsMakeCurrent = true;
        EGLRuntime eGLRuntime = this.mEGLRuntime;
        if (eGLRuntime != null) {
            eGLRuntime.setDrawingObjectId(this.mObjectId);
            TextureRenderEventLogger textureRenderEventLogger = this.mEventLogger;
            if (this.mEGLRuntime.getGLMajorVersion() >= 3) {
                i = 1;
            }
            textureRenderEventLogger.setUseGL3(i);
            this.mEventLogger.setEGLContextBitDepth(this.mRGBBitsFromEGLConfig);
        }
        return true;
    }

    public synchronized void releaseAllExtraSurface_l() {
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(25);
            messageObtainMessage.arg1 = 3;
            Bundle bundle = new Bundle();
            bundle.putSerializable("texture", this);
            messageObtainMessage.setData(bundle);
            this.mRenderHandler.sendMessage(messageObtainMessage);
        }
    }

    public boolean render() {
        HashMap<Surface, EGLSurface> extraRealSurfaces = getExtraRealSurfaces();
        if (extraRealSurfaces.size() > 0) {
            makeCurrent();
        }
        if (!eglSwapBuffer(this.mEglSurface, true)) {
            return false;
        }
        notifyRenderFrame(this.mSerial);
        Iterator<Map.Entry<Surface, EGLSurface>> it = extraRealSurfaces.entrySet().iterator();
        while (it.hasNext()) {
            EGLSurface value = it.next().getValue();
            makeCurrent(value);
            eglSwapBuffer(value, false);
        }
        return true;
    }

    private void releaseHardwareBufferTexture() {
        final HardwareBuffer2GLCopyFilter hardwareBuffer2GLCopyFilter = this.mHardwareBufferTextureFilter;
        if (hardwareBuffer2GLCopyFilter != null) {
            try {
                Handler handler = this.mRenderHandler;
                if (handler != null) {
                    handler.post(new Runnable() { // from class: com.ss.texturerender.VideoSurfaceTexture.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            hardwareBuffer2GLCopyFilter.release();
                        }
                    });
                } else {
                    TextureRenderLog.e(this.mTexType, this.TAG, "releaseHardwareBufferTexture failed");
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "releaseHardwareBufferTexture", "java/lang/Exception", ProfileManager.VERSION);
                int i = this.mTexType;
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("releaseHardwareBufferTexture exp = ");
                sb.append(e);
                TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
            }
            this.mHardwareBufferTextureFilter = null;
        }
        this.mHardwareBufferTexture = null;
    }

    public Map<String, Object> getAllEvents() {
        this.mEventLogger.setSurfaceTextureDataSpace(this.mDataSpace);
        this.mEventLogger.setSurfaceTextureSize(this.mTexWidth, this.mTexHeight);
        this.mEventLogger.setHardwareBufferRect(getRect());
        this.mEventLogger.setSourceType(this.mLastComeFrameType);
        this.mEventLogger.setOnFrameReceived(this.mFrameCountReceived);
        this.mEventLogger.setSaveFrameCount(this.mSaveFrameCount);
        this.mEventLogger.setEffectConfigSetting(this.mConfig.getEffectConfigMap());
        this.mEventLogger.setEffectConfigUsing(this.mUsingEffect);
        return this.mEventLogger.getAllEvents(this.mTexType);
    }

    public boolean isAlive() {
        int i;
        int i2 = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("is alive = ");
        sb.append(this.mOffScreenSurface);
        sb.append(", eglsur = ");
        sb.append(this.mEglSurface);
        sb.append(", updateSurface = ");
        sb.append(this.mUpdateSurface);
        sb.append("mReleaseOffScreenFinish = ");
        sb.append(this.mReleaseOffScreenSurfaceFinish);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null && manager.isAsyncRelaseSurfaceTexture() && (i = this.mTexType) == 0) {
            TextureRenderLog.i(i, this.TAG, "new alive");
            if (this.mOffScreenSurface == null && this.mEglSurface == EGL14.EGL_NO_SURFACE && this.mUpdateSurface == null && this.mReleaseOffScreenSurfaceFinish) {
                return false;
            }
            return true;
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "old alive");
        if (this.mOffScreenSurface == null && this.mEglSurface == EGL14.EGL_NO_SURFACE) {
            return false;
        }
        return true;
    }

    public boolean needDrop() {
        int i;
        long j = this.mStartPlayTimeNanos;
        if (j > 0 && j > getTimestamp() && (i = this.mDropCount) < 5) {
            this.mDropCount = i + 1;
            int i2 = this.mTexType;
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("previous play period,drop count:");
            sb.append(this.mDropCount);
            TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
            return true;
        }
        if (this.mIsPaused) {
            TextureRenderLog.i(this.mTexType, this.TAG, "is paused");
            return true;
        }
        return false;
    }

    public void releaseAllExtraSurface() {
        Iterator<Map.Entry<Surface, EGLSurface>> it = this.mExtraSurfaceMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry<Surface, EGLSurface> next = it.next();
            if (next.getValue() != EGL14.EGL_NO_SURFACE && next.getValue() != null) {
                EGL14.eglDestroySurface(this.mEglDisplay, next.getValue());
                int i = this.mTexType;
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("releaseAllExtraSurface sf:");
                sb.append(this);
                sb.append(", eglSurface:");
                sb.append(next.getValue());
                TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
            }
            it.remove();
        }
    }

    public synchronized void releaseInternal() {
        if (!this.mIsRelease) {
            try {
                lock();
                TextureRenderLog.i(this.mTexType, this.TAG, "release internal");
                this.mIsRelease = true;
                this.mTextureId.decRef();
                this.mEffectTexture = null;
                IFrameProducer iFrameProducer = this.mFrameProducer;
                if (iFrameProducer != null) {
                    iFrameProducer.release();
                    this.mFrameProducer = null;
                }
                this.mRenderHandler = null;
                this.mCreateLooper = null;
                EffectTextureManager effectTextureManager = this.mTextureRenderer.getEffectTextureManager();
                while (this.mTextureQueue.size() > 0) {
                    EffectTexture effectTexturePoll = this.mTextureQueue.poll();
                    if (effectTextureManager != null) {
                        effectTextureManager.onTextureReturn(effectTexturePoll);
                    } else {
                        TexGLUtils.deleteTexture(effectTexturePoll.getTexID());
                    }
                    int i = this.mTexType;
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("return fbotex:");
                    sb.append(effectTexturePoll.getTexID());
                    TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                }
                TextureRenderLog.i(this.mTexType, this.TAG, "release internal done");
                unlock();
            } catch (Throwable th) {
                unlock();
                throw th;
            }
        }
    }

    public EffectTexture getEffectTexture() {
        if (this.mIsRelease) {
            return null;
        }
        if (this.mLastComeFrameType == 1) {
            EffectTexture effectTexture = this.mEffectTexture;
            if (effectTexture == null || this.mTexHeight != effectTexture.getHeight() || this.mTexWidth != this.mEffectTexture.getWidth()) {
                this.mEffectTexture = new EffectTexture((EffectTextureManager) null, this.mTextureId.lock(), this.mTexWidth, this.mTexHeight, 36197, (Bundle) null);
                this.mTextureId.unlock();
            }
            return this.mEffectTexture;
        }
        if (this.mLastComeFrameType == 2) {
            IFrameProducer iFrameProducer = this.mFrameProducer;
            if (iFrameProducer != null) {
                return iFrameProducer.getEffectTexture();
            }
        } else if (this.mLastComeFrameType == 3) {
            HardwareBuffer hardwareBuffer = this.mHardwareBuffer;
            if (hardwareBuffer != null && Build.VERSION.SDK_INT >= 29) {
                try {
                    return new EffectTexture((EffectTextureManager) null, hardwareBuffer, hardwareBuffer.getWidth(), this.mHardwareBuffer.getHeight(), this.mHardwareBuffer.getFormat(), 3);
                } catch (IllegalStateException e) {
                    CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "getEffectTexture", "java/lang/IllegalStateException", ProfileManager.VERSION);
                    int i = this.mTexType;
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("getEffectTexture exp = ");
                    sb.append(e);
                    TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
                }
            }
        } else if (this.mLastComeFrameType == 4) {
            return this.mHardwareBufferTexture;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:84:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void checkGeometry() {
        /*
            Method dump skipped, instructions count: 394
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoSurfaceTexture.checkGeometry():void");
    }

    public int setHeadPose(Quaternion quaternion) {
        this.mHeadPose = quaternion;
        return 1;
    }

    public float getFloatOption(int i) {
        return getFloatOption(i, -1);
    }

    public String getStringOption(int i) {
        return getStringOption(i, -1);
    }

    public void unRegisterTouchListener(ScaleGestureDetector.OnScaleGestureListener onScaleGestureListener) {
        TouchHelper touchHelper = this.mTouchHelper;
        if (touchHelper != null) {
            touchHelper.unregister(onScaleGestureListener);
        }
    }

    public Bundle getOption(int i) {
        if (i != 130) {
            if (i != 153) {
                return null;
            }
            return this.mVQScoreBundle;
        }
        return this.mRoiSRParamsBundle;
    }

    public boolean onTouchEvent(MotionEvent motionEvent) {
        TouchHelper touchHelper = this.mTouchHelper;
        if (touchHelper != null) {
            return touchHelper.onTouchEvent(motionEvent);
        }
        return false;
    }

    public void setFrameRenderChecker(RenderCheckDispatcher renderCheckDispatcher) {
        if (this.mOffScreenSurface != null) {
            this.mOffScreenSurface.setFrameRenderChecker(renderCheckDispatcher);
        }
    }

    public void unRegisterTouchListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        TouchHelper touchHelper = this.mTouchHelper;
        if (touchHelper != null) {
            touchHelper.unregister(simpleOnGestureListener);
        }
    }

    public void currentEffectProcessBegin(int i) {
        if (this.mCurrentEffectProcessDepth == 0) {
            this.mCurrentEffectStartTime = SystemClock.elapsedRealtime();
        }
        this.mCurrentEffectProcessDepth++;
    }

    public Bundle getBundleOption(int i) {
        if (i != 170) {
            if (i != 180) {
                if (i != 184) {
                    return null;
                }
                return this.mBrightnessBalanceBundle;
            }
            return this.mAesBoostParamsBundle;
        }
        return this.mSRProcessParamter;
    }

    public int getConsumerHeight(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEglDisplay, eGLSurface, 12374, iArr, 0);
        return iArr[0];
    }

    public int getConsumerWidth(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEglDisplay, eGLSurface, 12375, iArr, 0);
        return iArr[0];
    }

    public Object getOption(Bundle bundle) {
        TextureRenderer textureRenderer = this.mTextureRenderer;
        if (textureRenderer != null) {
            return textureRenderer.getOption(bundle);
        }
        return null;
    }

    public void ignoreSRResolutionCheck(boolean z) {
        this.mIgnoreSRResCheck = z;
        int i = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ignoreSRResolutionCheck:");
        sb.append(z);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
    }

    public void notifyExtraSurfaceRender(Surface surface) {
        try {
            if (this.mOffScreenSurface != null) {
                this.mOffScreenSurface.onTextureUpdate(this.mSerial, surface, getTimestamp());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "notifyExtraSurfaceRender", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void onHeadposeChanged(Quaternion quaternion) {
        VideoSurface offScreenSurface = getOffScreenSurface();
        if (offScreenSurface != null) {
            offScreenSurface.onHeadposeChanged(this.mSerial, (float) quaternion.getX0(), (float) quaternion.getX1(), (float) quaternion.getX2(), (float) quaternion.getX3());
        }
    }

    public void registerTouchListener(ScaleGestureDetector.OnScaleGestureListener onScaleGestureListener) {
        if (this.mTouchHelper == null) {
            this.mTouchHelper = new TouchHelper(TextureRenderManager.getManager().getContext());
        }
        this.mTouchHelper.register(onScaleGestureListener);
    }

    public void release(boolean z) {
        int i = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release glthread = ");
        sb.append(z);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        releaseOffScreenSurface(z);
        release();
    }

    public synchronized void updateVideoState(int i) {
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(26);
            messageObtainMessage.obj = this;
            messageObtainMessage.arg1 = i;
            this.mRenderHandler.sendMessage(messageObtainMessage);
        }
    }

    private void _tryUpdateEGLSurface(int i) {
        Handler handler = this.mRenderHandler;
        if (handler != null && this.mRenderMsgBundle != null) {
            try {
                Message messageObtainMessage = handler.obtainMessage(4);
                this.mRenderMsgBundle.putSerializable("texture", this);
                messageObtainMessage.setData(this.mRenderMsgBundle);
                messageObtainMessage.arg1 = i;
                this.mRenderHandler.sendMessage(messageObtainMessage);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "_tryUpdateEGLSurface", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // android.graphics.SurfaceTexture
    public void getTransformMatrix(float[] fArr) {
        if (this.mLastComeFrameType == 3) {
            Matrix.setIdentityM(fArr, 0);
            fArr[5] = -1.0f;
            fArr[13] = 1.0f;
        } else if (this.mLastComeFrameType == 4) {
            Matrix.setIdentityM(fArr, 0);
            fArr[5] = -1.0f;
            fArr[13] = 1.0f;
        } else {
            IFrameProducer iFrameProducer = this.mFrameProducer;
            if (iFrameProducer != null && this.mLastComeFrameType == 2) {
                iFrameProducer.getTransformMatrix(fArr);
            } else {
                super.getTransformMatrix(fArr);
            }
        }
    }

    public void registerTouchListener(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
        if (this.mTouchHelper == null) {
            this.mTouchHelper = new TouchHelper(TextureRenderManager.getManager().getContext());
        }
        this.mTouchHelper.register(simpleOnGestureListener);
    }

    public synchronized void setSuperResolutionMode(int i) {
        int i2 = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set sr = ");
        sb.append(i);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        this.mSuperOpen = i;
        setEffectOpen(5, i, null);
    }

    private void _trySetupHDR2SDRFilter(int i) {
        boolean z;
        EGLRuntime eGLRuntime;
        if (i == 2 || (i == 1 && (eGLRuntime = this.mEGLRuntime) != null && eGLRuntime.isSupportBt2020PQ() <= 0)) {
            z = true;
        } else {
            z = false;
        }
        Bundle bundle = new Bundle();
        bundle.putInt("effect_type", 4);
        if (z) {
            bundle.putInt("action", 21);
            bundle.putInt("hdr_type", i);
            bundle.putInt("use_effect", 1);
        } else {
            bundle.putInt("action", 19);
            bundle.putInt("int_value", 0);
        }
        int i2 = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryHDR2SDR,need:");
        sb.append(z);
        sb.append(",type:");
        sb.append(i);
        TextureRenderLog.d(i2, str, StringBuilderCache.release(sb));
        setEffect(bundle);
    }

    private boolean checkRecreateEGLSurface(int i) {
        if (i == 7 && this.mEglSurface != EGL14.EGL_NO_SURFACE) {
            int[] iArr = new int[1];
            boolean zEglQuerySurface = EGL14.eglQuerySurface(this.mEglDisplay, this.mEglSurface, 12445, iArr, 0);
            int i2 = this.mTexType;
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("colorspace:");
            sb.append(iArr[0]);
            sb.append(",mHDRType:");
            sb.append(this.mHDRType);
            sb.append(",ret:");
            sb.append(zEglQuerySurface);
            TextureRenderLog.d(i2, str, StringBuilderCache.release(sb));
            if (zEglQuerySurface) {
                int i3 = iArr[0];
                if (i3 == 13120) {
                    if (this.mHDRType != 1) {
                        return true;
                    }
                } else if (i3 != 13120 && this.mHDRType == 1) {
                    if (i3 != 13120) {
                        EGLRuntime eGLRuntime = this.mEGLRuntime;
                        if (eGLRuntime == null || eGLRuntime.isSupportBt2020PQ() <= 0) {
                            return false;
                        }
                        return true;
                    }
                    return true;
                }
            }
        }
        return false;
    }

    private void internalConstruct(Handler handler) {
        this.mObjectId = new Random().nextLong();
        this.mRenderHandler = handler;
        this.mLock = new ReentrantLock();
        this.mCreateLooper = Looper.myLooper();
        this.mRenderMsgBundle = new Bundle();
        this.mEglSurface = EGL14.EGL_NO_SURFACE;
        this.mSuperOpen = 0;
        MyOnFrameAvailableListener myOnFrameAvailableListener = new MyOnFrameAvailableListener(this);
        this.mOnFrameAvailableListener = myOnFrameAvailableListener;
        if (this.mFrameCallbackInRenderThread == 1) {
            TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this, myOnFrameAvailableListener, this.mRenderHandler);
        } else {
            TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this, myOnFrameAvailableListener);
        }
        IFrameProducer iFrameProducer = this.mFrameProducer;
        if (iFrameProducer != null) {
            iFrameProducer.setOnFrameAvailableListener(this.mOnFrameAvailableListener, this.mRenderHandler);
        }
        int i = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gen a texture :");
        sb.append(this.mObjectId);
        sb.append(", thread id ");
        sb.append(ThreadMethodProxy.currentThread().getId());
        sb.append(", looper = ");
        sb.append(looperToString(this.mCreateLooper));
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
    }

    private String looperToString(Looper looper) {
        if (looper == null) {
            return null;
        }
        Thread looperThread = ThreadMethodProxy.getLooperThread(looper);
        if (looperThread != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Looper (");
            sb.append(looperThread.getName());
            sb.append(", tid ");
            sb.append(looperThread.getId());
            sb.append(") {");
            sb.append(Integer.toHexString(System.identityHashCode(looper)));
            sb.append("}");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Looper {");
        sb2.append(Integer.toHexString(System.identityHashCode(looper)));
        sb2.append("}");
        return StringBuilderCache.release(sb2);
    }

    public void bindEGLEnv(EGLRuntime eGLRuntime) {
        if (eGLRuntime != null) {
            this.mEGLRuntime = eGLRuntime;
            this.mEglContext = eGLRuntime.eglContext;
            EGLDisplay eGLDisplay = eGLRuntime.eglDisplay;
            this.mEglDisplay = eGLDisplay;
            EGLConfig eGLConfig = eGLRuntime.eglConfig;
            this.mEglConfig = eGLConfig;
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            int[] iArr3 = new int[1];
            EGL14.eglGetConfigAttrib(eGLDisplay, eGLConfig, 12324, iArr, 0);
            EGL14.eglGetConfigAttrib(this.mEglDisplay, this.mEglConfig, 12323, iArr2, 0);
            EGL14.eglGetConfigAttrib(this.mEglDisplay, this.mEglConfig, 12322, iArr3, 0);
            this.mRGBBitsFromEGLConfig = iArr[0] + iArr2[0] + iArr3[0];
            int i = this.mTexType;
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bindEGLEnv rgbbits = ");
            sb.append(this.mRGBBitsFromEGLConfig);
            sb.append(" runtime = ");
            sb.append(eGLRuntime);
            TextureRenderLog.d(i, str, StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(this.TAG);
        sb2.append(" no egl env for texture bind");
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    public boolean canReuse(Looper looper) {
        boolean z = false;
        try {
            if (looper == this.mCreateLooper) {
                if (this.mForbidReuseVideoSurfaceTexture <= 0) {
                    z = true;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "canReuse", "java/lang/Exception", ProfileManager.VERSION);
        } catch (Throwable unused) {
        }
        int i = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canReuse ret = ");
        sb.append(z);
        sb.append(" looper =");
        sb.append(looperToString(looper));
        sb.append(", mlooper = ");
        sb.append(looperToString(this.mCreateLooper));
        sb.append(", mForbidReuseVideoSurfaceTexture = ");
        sb.append(this.mForbidReuseVideoSurfaceTexture);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        return z;
    }

    public int getIntOption(int i) {
        if (i != 121) {
            if (i != 130) {
                if (i != 137) {
                    if (i != 141) {
                        if (i != 144) {
                            if (i != 152) {
                                if (i != 171) {
                                    if (i != 176) {
                                        if (i != 146) {
                                            if (i != 147) {
                                                if (i != 178) {
                                                    if (i != 179) {
                                                        switch (i) {
                                                            case 181:
                                                                return this.mBeginSRThreshold;
                                                            case 182:
                                                                return this.mEnableGlBlitToSceenForHardWareBuffer;
                                                            case 183:
                                                                return this.mGlBlitSkipGLFinish;
                                                            default:
                                                                return getIntOption(i, -1);
                                                        }
                                                    }
                                                    return this.mSkipFiliterCallGlClear;
                                                }
                                                return this.mSkipFilterCallGlFinish;
                                            }
                                            return this.mSRProcessScaleType;
                                        }
                                        return this.mDoMirrorFirst;
                                    }
                                    return this.mEnableGlBlitToScreen;
                                }
                                return this.mEnableResetCropParamsInRender;
                            }
                            return this.mOpenVQScore;
                        }
                        return this.mNotKeepLastParams;
                    }
                    return this.mEnableExtraSurfaceRenderCallback;
                }
                return this.mFreezeDirector;
            }
            return this.mBitDepth;
        }
        return this.mFrameCount;
    }

    public ColorConversion getYUV2RGBMatrix(EffectTexture effectTexture) {
        int format;
        VideoSurface videoSurface;
        int format2;
        if (isRelease() || effectTexture == null || effectTexture.getTexTarget() != 36197 || this.mDataSpace < 0 || ((format = effectTexture.getFormat()) <= 0 ? (videoSurface = this.mOffScreenSurface) == null || (videoSurface.getIntOption(133) != 4 && (videoSurface == null || ((format2 = NativeWindow.getFormat(videoSurface)) != 35 && format2 != 39 && format2 != 40 && format2 != 16 && format2 != 17 && format2 != 20 && format2 != 842094169))) : format != 35 && format != 39 && format != 40 && format != 17 && format != 842094169)) {
            return null;
        }
        return ColorConversion.getFromDataspace(this.mDataSpace, this.mBitDepth);
    }

    public void initExtraSurface(Surface surface) {
        int i = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initExtraSurface begin sf:");
        sb.append(this);
        sb.append(", surface:");
        sb.append(surface);
        sb.append(", mExtraSurfaceMap size:");
        sb.append(this.mExtraSurfaceMap.size());
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        if (surface != null && !this.mExtraSurfaceMap.containsKey(surface)) {
            EGLSurface eGLSurfaceCreateEGLWindowSurface = createEGLWindowSurface(surface);
            this.mExtraSurfaceMap.put(surface, eGLSurfaceCreateEGLWindowSurface);
            int i2 = this.mTexType;
            String str2 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("initExtraSurface end sf:");
            sb2.append(this);
            sb2.append(", eglSurface:");
            sb2.append(eGLSurfaceCreateEGLWindowSurface);
            sb2.append(", mExtraSurfaceMap size:");
            sb2.append(this.mExtraSurfaceMap.size());
            TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb2));
        }
    }

    public boolean makeCurrent(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            TextureRenderLog.e(this.mTexType, this.TAG, "no surface for make current");
            return false;
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "make current again");
        GLES20.glFinish();
        if (!EGL14.eglMakeCurrent(this.mEglDisplay, eGLSurface, eGLSurface, this.mEglContext)) {
            int iEglGetError = EGL14.eglGetError();
            notifyError(iEglGetError, 0, "");
            int i = this.mTexType;
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("make current failed:");
            sb.append(eGLSurface);
            sb.append(" error = ");
            sb.append(GLUtils.getEGLErrorString(iEglGetError));
            TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
            return false;
        }
        int i2 = this.mTexType;
        String str2 = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("make current done = ");
        sb2.append(this.mOffScreenSurface);
        sb2.append(" eglSurface = ");
        sb2.append(eGLSurface);
        TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb2));
        return true;
    }

    public void notifyRenderFrame(int i) {
        if (i != this.mSerial) {
            return;
        }
        try {
            if (this.mOffScreenSurface != null) {
                this.mOffScreenSurface.onTextureUpdate(i, getTimestamp());
                if (this.mHeadPose != null) {
                    this.mOffScreenSurface.onTextureUpdate(i, (float) this.mHeadPose.getX0(), (float) this.mHeadPose.getX1(), (float) this.mHeadPose.getX2(), (float) this.mHeadPose.getX3());
                }
                if (!this.mFirstFrameRendered) {
                    TextureRenderLog.i(this.mTexType, this.TAG, "first frame rendered");
                    this.mFirstFrameRendered = true;
                    this.mEventLogger.setFirstFrameRendered(1);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "notifyRenderFrame", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void releaseExtraSurface(Surface surface) {
        int i = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseExtraSurface begin sf:");
        sb.append(this);
        sb.append(", surface:");
        sb.append(surface);
        sb.append(", mExtraSurfaceMap size:");
        sb.append(this.mExtraSurfaceMap.size());
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        EGLSurface eGLSurface = this.mExtraSurfaceMap.get(surface);
        if (eGLSurface != null) {
            if (eGLSurface != EGL14.EGL_NO_SURFACE) {
                EGL14.eglDestroySurface(this.mEglDisplay, eGLSurface);
            }
            this.mExtraSurfaceMap.remove(surface);
        }
        int i2 = this.mTexType;
        String str2 = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("releaseExtraSurface end sf:");
        sb2.append(this);
        sb2.append(", eglSurface:");
        sb2.append(eGLSurface);
        sb2.append(", mExtraSurfaceMap size:");
        sb2.append(this.mExtraSurfaceMap.size());
        TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb2));
    }

    public void resetSurface(Surface surface) {
        int i = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("resetSurface = ");
        sb.append(surface);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        if (surface == null) {
            return;
        }
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(44);
            messageObtainMessage.arg1 = 2;
            Bundle bundle = new Bundle();
            bundle.putSerializable("texture", this);
            bundle.putParcelable("surface", surface);
            messageObtainMessage.setData(bundle);
            AsyncStackHandler.sendMessageAtFrontOfQueue(this.mRenderHandler, messageObtainMessage);
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "resetSurface end");
    }

    public void currentEffectProcessEnd(int i) {
        int i2 = this.mCurrentEffectProcessDepth - 1;
        this.mCurrentEffectProcessDepth = i2;
        if (i2 != 0 || this.mCurrentEffectStartTime == 0.0d) {
            return;
        }
        double dElapsedRealtime = SystemClock.elapsedRealtime() - this.mCurrentEffectStartTime;
        HashMap<Integer, Double> map = this.mPerEffectAccumulatedTime;
        if (map != null && this.mPerEffectFrameCount != null && this.mPerEffectAverageTime != null) {
            if (!map.containsKey(Integer.valueOf(i))) {
                this.mPerEffectAccumulatedTime.put(Integer.valueOf(i), Double.valueOf(dElapsedRealtime));
                this.mPerEffectFrameCount.put(Integer.valueOf(i), 1);
                this.mPerEffectAverageTime.put(Integer.valueOf(i), Float.valueOf((float) dElapsedRealtime));
                return;
            }
            Double d = this.mPerEffectAccumulatedTime.get(Integer.valueOf(i));
            Integer num = this.mPerEffectFrameCount.get(Integer.valueOf(i));
            if (d == null || num == null) {
                return;
            }
            double dDoubleValue = d.doubleValue() + dElapsedRealtime;
            int iIntValue = num.intValue() + 1;
            this.mPerEffectAccumulatedTime.put(Integer.valueOf(i), Double.valueOf(dDoubleValue));
            this.mPerEffectFrameCount.put(Integer.valueOf(i), Integer.valueOf(iIntValue));
            if (iIntValue <= 0) {
                return;
            }
            this.mPerEffectAverageTime.put(Integer.valueOf(i), Float.valueOf((float) (dDoubleValue / iIntValue)));
        }
    }

    public boolean handleSurfaceChange(Message message) {
        boolean z;
        if (this.mEGLRuntime == null) {
            return false;
        }
        int i = message.arg1;
        this.mLock.lock();
        if (i == 7) {
            if (!checkRecreateEGLSurface(i)) {
                TextureRenderLog.d(this.mTexType, this.TAG, "don't recreateEGLSurface for HDR");
                ReentrantLock reentrantLock = this.mLock;
                if (reentrantLock != null) {
                    reentrantLock.unlock();
                }
                return false;
            }
        } else {
            Surface surface = this.mRenderSurface;
            Surface surface2 = this.mUpdateSurface;
            if (surface == surface2 && surface2 != null && surface2.toString().contains("SurfaceTexture")) {
                TextureRenderLog.i(this.mTexType, this.TAG, "surface change the same surface hashcode");
                ReentrantLock reentrantLock2 = this.mLock;
                if (reentrantLock2 != null) {
                    reentrantLock2.unlock();
                }
                return false;
            }
        }
        this.mRenderSurface = this.mUpdateSurface;
        this.mOnFrameAvailableListener.disable();
        MyOnFrameAvailableListener myOnFrameAvailableListener = new MyOnFrameAvailableListener(this);
        this.mOnFrameAvailableListener = myOnFrameAvailableListener;
        if (this.mFrameCallbackInRenderThread == 1) {
            TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this, myOnFrameAvailableListener, this.mRenderHandler);
        } else {
            TimonTransmit.android_graphics_SurfaceTexture_setOnFrameAvailableListener(this, myOnFrameAvailableListener);
        }
        IFrameProducer iFrameProducer = this.mFrameProducer;
        if (iFrameProducer != null) {
            iFrameProducer.setOnFrameAvailableListener(this.mOnFrameAvailableListener, this.mRenderHandler);
        }
        this.mLock.unlock();
        if (this.mEGLRuntime.getDrawingObjectId() != 0 && this.mEGLRuntime.isCurrentObject(this.mObjectId)) {
            z = true;
        } else {
            z = false;
        }
        boolean zCreateEGLWindowSurface = createEGLWindowSurface(z);
        if (!zCreateEGLWindowSurface) {
            return zCreateEGLWindowSurface;
        }
        this.mSerial++;
        int i2 = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update surface done serial = ");
        sb.append(this.mSerial);
        sb.append(", update time = ");
        sb.append(this.mUpdateSurfaceTime);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        if (this.mEglSurface == EGL14.EGL_NO_SURFACE) {
            return false;
        }
        return true;
    }

    public void handleUpdateVideoState(int i) {
        int i2 = this.mState;
        this.mState = i;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    handleUpdateVideoStateForStop();
                    this.mDropCount = 0;
                    int i3 = this.mTexType;
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TEXTURE_STATE_STOP startPlayTime = ");
                    sb.append(this.mStartPlayTimeNanos);
                    sb.append(" oldState = ");
                    sb.append(i2);
                    TextureRenderLog.i(i3, str, StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            int i4 = this.mTexType;
            String str2 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("TEXTURE_STATE_PAUSING startPlayTime = ");
            sb2.append(this.mStartPlayTimeNanos);
            sb2.append(" oldState = ");
            sb2.append(i2);
            TextureRenderLog.i(i4, str2, StringBuilderCache.release(sb2));
            return;
        }
        this.mLastFrameTime = SystemClock.elapsedRealtime();
        if (this.mStartPlayTimeNanos <= 0) {
            this.mStartPlayTimeNanos = System.nanoTime();
        }
        IVsyncHelper iVsyncHelper = this.mVsyncHelper;
        if (iVsyncHelper != null) {
            iVsyncHelper.addObserver(this);
        }
        if (i2 != 1 && i2 != 2) {
            this.mLastComeFrameType = 0;
        }
        int i5 = this.mTexType;
        String str3 = this.TAG;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("TEXTURE_STATE_PLAYING startPlayTime = ");
        sb3.append(this.mStartPlayTimeNanos);
        sb3.append(" oldState = ");
        sb3.append(i2);
        TextureRenderLog.i(i5, str3, StringBuilderCache.release(sb3));
    }

    public synchronized void updateSurface(Surface surface) {
        int updateSurfaceWaitTimeOut;
        TextureRenderLog.i(this.mTexType, this.TAG, "update Surface = " + surface + ", " + this.mUpdateSurface);
        if (surface == this.mUpdateSurface && surface != null && surface.toString().contains("SurfaceTexture")) {
            TextureRenderLog.i(this.mTexType, this.TAG, "prevent the same surface???");
            return;
        }
        this.mLock.lock();
        TextureRenderManager manager = TextureRenderManager.getManager();
        if (manager != null && manager.isAsyncRelaseSurfaceTexture() && this.mTexType == 0 && this.mUpdateSurface == null && surface == null) {
            this.mLock.unlock();
            return;
        }
        this.mUpdateSurface = surface;
        this.mLock.unlock();
        if (manager == null || this.mTexType != 0) {
            updateSurfaceWaitTimeOut = 100;
        } else {
            updateSurfaceWaitTimeOut = manager.getUpdateSurfaceWaitTimeOut();
        }
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(4);
            this.mRenderMsgBundle.putSerializable("texture", this);
            messageObtainMessage.setData(this.mRenderMsgBundle);
            if (this.mSyncUpdateSurface != 1) {
                AsyncStackHandler.sendMessageAtFrontOfQueue(this.mRenderHandler, messageObtainMessage);
            } else {
                Object obj = new Object();
                messageObtainMessage.obj = obj;
                synchronized (obj) {
                    AsyncStackHandler.sendMessageAtFrontOfQueue(this.mRenderHandler, messageObtainMessage);
                    try {
                        TextureRenderLog.i(this.mTexType, this.TAG, "update surface wait");
                        obj.wait(updateSurfaceWaitTimeOut);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "updateSurface", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "update Surface end");
    }

    public EGLSurface createEGLWindowSurface(Surface surface) {
        int[] iArr;
        boolean z;
        EGLRuntime eGLRuntime;
        EGLSurface eGLSurface = EGL14.EGL_NO_SURFACE;
        if (surface != null && surface.isValid()) {
            this.mEventLogger.setSurfaceValid(1);
            String strEglQueryString = EGL14.eglQueryString(this.mEglDisplay, 12373);
            if (this.mHDRType == 1 && (eGLRuntime = this.mEGLRuntime) != null && eGLRuntime.isSupportBt2020PQ() > 0) {
                iArr = new int[]{12445, 13120, 12344};
                z = true;
            } else {
                iArr = new int[]{12344};
                z = false;
            }
            try {
                int i = this.mTexType;
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create window surface from ");
                sb.append(surface);
                sb.append(",attr:");
                sb.append(Arrays.toString(iArr));
                TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                EGLSurface eGLSurfaceEglCreateWindowSurface = EGL14.eglCreateWindowSurface(this.mEglDisplay, this.mEglConfig, surface, iArr, 0);
                if (eGLSurfaceEglCreateWindowSurface == EGL14.EGL_NO_SURFACE) {
                    int iEglGetError = EGL14.eglGetError();
                    notifyError(iEglGetError, 0, "");
                    int i2 = this.mTexType;
                    String str2 = this.TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("create window surface failed:");
                    sb2.append(GLUtils.getEGLErrorString(iEglGetError));
                    TextureRenderLog.e(i2, str2, StringBuilderCache.release(sb2));
                    this.mEventLogger.setEGLSurfaceError(iEglGetError);
                    return eGLSurfaceEglCreateWindowSurface;
                }
                List<Integer> list = this.mStaticMetadata;
                if (list != null && list.size() >= 10 && z && !TextUtils.isEmpty(strEglQueryString) && strEglQueryString.contains("EGL_EXT_surface_SMPTE2086_metadata")) {
                    EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, 13121, this.mStaticMetadata.get(0).intValue());
                    EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, 13122, this.mStaticMetadata.get(1).intValue());
                    EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, 13123, this.mStaticMetadata.get(2).intValue());
                    EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, 13124, this.mStaticMetadata.get(3).intValue());
                    EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, 13125, this.mStaticMetadata.get(4).intValue());
                    EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, 13126, this.mStaticMetadata.get(5).intValue());
                    EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, 13127, this.mStaticMetadata.get(6).intValue());
                    EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, 13128, this.mStaticMetadata.get(7).intValue());
                    EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, 13129, this.mStaticMetadata.get(8).intValue());
                    EGL14.eglSurfaceAttrib(this.mEglDisplay, eGLSurfaceEglCreateWindowSurface, 13130, this.mStaticMetadata.get(9).intValue());
                }
                this.mEventLogger.setEGLSurfaceError(0);
                return eGLSurfaceEglCreateWindowSurface;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "createEGLWindowSurface", "java/lang/Exception", ProfileManager.VERSION);
                notifyError(5, 0, "");
                TextureRenderLog.e(this.mTexType, this.TAG, "createEGLWindowSurface exception failed");
                return EGL14.EGL_NO_SURFACE;
            }
        }
        return eGLSurface;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x00ef A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0156  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void releaseOffScreenSurface(boolean r9) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoSurfaceTexture.releaseOffScreenSurface(boolean):void");
    }

    public boolean createEGLWindowSurface(boolean z) {
        int viewportWidth;
        int viewportHeight;
        int i;
        int i2;
        EGLRuntime eGLRuntime = this.mEGLRuntime;
        if (eGLRuntime == null) {
            return false;
        }
        EGLSurface eGLSurface = eGLRuntime.eglDummySurface;
        if (this.mEglSurface != EGL14.EGL_NO_SURFACE) {
            int i3 = this.mTexType;
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("destory previous surface = ");
            sb.append(this.mEglSurface);
            TextureRenderLog.i(i3, str, StringBuilderCache.release(sb));
            if (z) {
                TextureRenderLog.i(this.mTexType, this.TAG, "make current to dummy surface");
                EGL14.eglMakeCurrent(this.mEglDisplay, eGLSurface, eGLSurface, this.mEglContext);
                this.mEGLRuntime.setDrawingObjectId(0L);
            }
            EGL14.eglDestroySurface(this.mEglDisplay, this.mEglSurface);
            this.mEglSurface = EGL14.EGL_NO_SURFACE;
            this.mIsMakeCurrent = false;
            NativeWindow nativeWindow = this.mNativeWindow;
            if (nativeWindow != null) {
                nativeWindow.releaseWindow();
                this.mNativeWindow = null;
            }
            int i4 = this.mTexType;
            String str2 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("destory previous surface done = ");
            sb2.append(this.mEglSurface);
            TextureRenderLog.i(i4, str2, StringBuilderCache.release(sb2));
        }
        if (this.mEnableUseEglDummySurface == 1 && z && eGLSurface != EGL14.EGL_NO_SURFACE && this.mRenderSurface == null) {
            this.mEglSurface = eGLSurface;
        } else {
            this.mEglSurface = createEGLWindowSurface(this.mRenderSurface);
        }
        int i5 = this.mTexType;
        String str3 = this.TAG;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("createEGLWindowSurface eglSurface = ");
        sb3.append(this.mEglSurface);
        TextureRenderLog.i(i5, str3, StringBuilderCache.release(sb3));
        if (this.mEglSurface == EGL14.EGL_NO_SURFACE) {
            return false;
        }
        try {
            makeCurrent();
            if (this.mRenderSurface != null) {
                viewportWidth = getViewportWidth();
                viewportHeight = getViewportHeight();
            } else {
                viewportWidth = 0;
                viewportHeight = 0;
            }
            if (this.mEnableNativeWindow > 0 && this.mRenderSurface != null) {
                NativeWindow nativeWindow2 = this.mNativeWindow;
                if (nativeWindow2 != null) {
                    nativeWindow2.releaseWindow();
                }
                this.mNativeWindow = new NativeWindow(this.mTexType, this.mRenderSurface);
                VideoSurface videoSurface = this.mOffScreenSurface;
                if (videoSurface != null) {
                    i2 = videoSurface.mSurfaceWidth;
                    i = videoSurface.mSurfaceHeight;
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (this.mFrameCountReceived <= 0 && i2 > 0 && i > 0) {
                    viewportHeight = i;
                    viewportWidth = i2;
                } else if (viewportWidth > 0 && viewportHeight > 0) {
                }
                this.mNativeWindow.setBuffersGeometry(viewportWidth, viewportHeight, 1);
                this.mEventLogger.setSurfaceHWC(1);
                this.mEventLogger.setSurfaceSize(viewportWidth, viewportHeight);
            } else {
                this.mEventLogger.setSurfaceHWC(0);
                this.mEventLogger.setSurfaceSize(getConsumerWidth(this.mEglSurface), getConsumerHeight(this.mEglSurface));
            }
            this.mUpdateSurfaceTime = System.nanoTime();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "createEGLWindowSurface", "java/lang/Exception", ProfileManager.VERSION);
            TextureRenderLog.e(this.mTexType, this.TAG, "makeCurrent exception failed");
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:113:0x0123 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013f A[Catch: all -> 0x0234, TryCatch #0 {, blocks: (B:6:0x0005, B:27:0x005b, B:29:0x0060, B:30:0x006a, B:32:0x0076, B:34:0x007a, B:35:0x007e, B:37:0x008a, B:39:0x008e, B:40:0x0092, B:41:0x009c, B:43:0x00a4, B:45:0x00aa, B:46:0x00ae, B:48:0x00b2, B:50:0x00cc, B:51:0x00d9, B:52:0x00e3, B:54:0x00ed, B:56:0x00f3, B:57:0x00f7, B:62:0x011f, B:64:0x0123, B:70:0x0156, B:72:0x0163, B:74:0x016d, B:76:0x018e, B:79:0x0196, B:86:0x01a6, B:88:0x01aa, B:89:0x01b1, B:91:0x01b5, B:93:0x01bd, B:94:0x01c8, B:96:0x01d7, B:98:0x01fb, B:100:0x0205, B:102:0x0209, B:103:0x0210, B:104:0x0215, B:67:0x013f, B:66:0x0133, B:58:0x0102, B:59:0x0106, B:60:0x0112), top: B:110:0x0005, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0156 A[Catch: all -> 0x0234, TryCatch #0 {, blocks: (B:6:0x0005, B:27:0x005b, B:29:0x0060, B:30:0x006a, B:32:0x0076, B:34:0x007a, B:35:0x007e, B:37:0x008a, B:39:0x008e, B:40:0x0092, B:41:0x009c, B:43:0x00a4, B:45:0x00aa, B:46:0x00ae, B:48:0x00b2, B:50:0x00cc, B:51:0x00d9, B:52:0x00e3, B:54:0x00ed, B:56:0x00f3, B:57:0x00f7, B:62:0x011f, B:64:0x0123, B:70:0x0156, B:72:0x0163, B:74:0x016d, B:76:0x018e, B:79:0x0196, B:86:0x01a6, B:88:0x01aa, B:89:0x01b1, B:91:0x01b5, B:93:0x01bd, B:94:0x01c8, B:96:0x01d7, B:98:0x01fb, B:100:0x0205, B:102:0x0209, B:103:0x0210, B:104:0x0215, B:67:0x013f, B:66:0x0133, B:58:0x0102, B:59:0x0106, B:60:0x0112), top: B:110:0x0005, inners: #1, #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void setEffect(android.os.Bundle r10) {
        /*
            Method dump skipped, instructions count: 578
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoSurfaceTexture.setEffect(android.os.Bundle):void");
    }

    public long getLongOption(int i, int i2) {
        if (i != 162) {
            return -1L;
        }
        return getTimestamp();
    }

    public Bundle getCropParamsBundle(boolean z, Surface surface) {
        if (!z) {
            return this.mMainRenderCropParamsBundle;
        }
        ConcurrentHashMap<Surface, Bundle> concurrentHashMap = this.mExtraRenderCropParamsBundleMap;
        if (concurrentHashMap != null && surface != null) {
            return concurrentHashMap.get(surface);
        }
        return null;
    }

    public String getStringOption(int i, int i2) {
        HashMap<Integer, String> map;
        String str;
        if (i != 127 || (map = this.mTrackingErrorMsg) == null || (str = map.get(Integer.valueOf(i2))) == null) {
            return "";
        }
        return str;
    }

    private String getBundleString(Bundle bundle, String str) {
        try {
            return bundle.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "getBundleString", "java/lang/Exception", ProfileManager.VERSION);
            int i = this.mTexType;
            String str2 = this.TAG;
            new StringBuilder();
            TextureRenderLog.e(i, str2, O.C(str, e.toString()));
            return "bundle modified";
        }
    }

    private void removeParamBundle(int i, int i2) {
        Iterator<Bundle> it = this.mParamList.iterator();
        while (it.hasNext()) {
            Bundle next = it.next();
            if (next.getInt("action") == i && next.getInt("effect_type") == i2) {
                this.mParamList.remove(next);
                return;
            }
        }
    }

    public void onFrameAvailable(boolean z, int i) {
        this.mLastComeFrameType = i;
        this.mFrameReady = true;
        this.mFrameCountReceived++;
        if (z) {
            IVsyncHelper iVsyncHelper = this.mVsyncHelper;
            if (iVsyncHelper == null || !iVsyncHelper.isWorking() || !this.mConfig.getEffectOpen(8)) {
                sendRenderMsg(1, false);
                return;
            }
            return;
        }
        sendRenderMsg(0, false);
    }

    public void sendSetOptionMsg(int i, int i2) {
        Handler handler = this.mRenderHandler;
        if (handler == null) {
            return;
        }
        try {
            Message messageObtainMessage = handler.obtainMessage(34);
            messageObtainMessage.obj = this;
            messageObtainMessage.arg1 = i;
            messageObtainMessage.arg2 = i2;
            if (i != 128 && i != 139 && i != 129) {
                messageObtainMessage.sendToTarget();
            } else {
                AsyncStackHandler.sendMessageAtFrontOfQueue(this.mRenderHandler, messageObtainMessage);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "sendSetOptionMsg", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public boolean supportProcessResolution(int i, int i2) {
        if (this.mIgnoreSRResCheck) {
            return true;
        }
        int i3 = 0;
        while (true) {
            int[] iArr = resWdithTab;
            if (i3 < iArr.length) {
                if (iArr[i3] == i && resHeightTab[i3] == i2) {
                    return true;
                }
                i3++;
            } else {
                int i4 = this.mTexType;
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sr not support resolution width:");
                sb.append(i);
                sb.append(",height:");
                sb.append(i2);
                TextureRenderLog.e(i4, str, StringBuilderCache.release(sb));
                return false;
            }
        }
    }

    public void updateTexDimension(int i, int i2) {
        int i3 = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("update tex dimension : ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        TextureRenderLog.i(i3, str, StringBuilderCache.release(sb));
        super.setDefaultBufferSize(i, i2);
        IFrameProducer iFrameProducer = this.mFrameProducer;
        if (iFrameProducer != null) {
            iFrameProducer.updateTexDimension(i, i2);
        }
        this.mTexWidth = i;
        this.mTexHeight = i2;
    }

    public boolean eglSwapBuffer(EGLSurface eGLSurface, boolean z) {
        int viewportHeight = getViewportHeight();
        int viewportWidth = getViewportWidth();
        if (!EGL14.eglSwapBuffers(this.mEglDisplay, eGLSurface)) {
            int iEglGetError = EGL14.eglGetError();
            if (iEglGetError == 12301 && z) {
                createEGLWindowSurface(true);
            }
            notifyError(iEglGetError, 0, "");
            int i = this.mTexType;
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("swap buffer failed:");
            sb.append(GLUtils.getEGLErrorString(iEglGetError));
            TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
            return false;
        }
        if (this.mRenderWhenSizeChange > 0 && this.mLayoutMode != 1 && (viewportWidth != getViewportWidth() || viewportHeight != getViewportHeight())) {
            TextureRenderLog.e(this.mTexType, this.TAG, "re render size change after eglSwapBuffer");
            sendRenderMsg(1, false);
        }
        return true;
    }

    public float getFloatOption(int i, int i2) {
        double d;
        Float f;
        if (i != 120) {
            if (i != 131) {
                if (i != 132) {
                    if (i != 154) {
                        if (i != 155) {
                            if (i != 172) {
                                if (i != 173) {
                                    switch (i) {
                                        case 122:
                                            d = this.mAccumulatedPlayingTime;
                                            break;
                                        case 123:
                                            d = this.mLastFrameTime;
                                            break;
                                        case 124:
                                            HashMap<Integer, Float> map = this.mPerEffectAverageTime;
                                            if (map == null || (f = map.get(Integer.valueOf(i2))) == null) {
                                                return 0.0f;
                                            }
                                            return f.floatValue();
                                        case 125:
                                            return this.mEffectChainAverageTime;
                                        default:
                                            return 0.0f;
                                    }
                                    return (float) d;
                                }
                                return this.mSharpenCostTime;
                            }
                            return this.mSharpenSuccessRate;
                        }
                        return this.mVQScoreProcessAverageCostTime;
                    }
                    return this.mVQScoreProcessSuccessRate;
                }
                return this.mSRProcessAverageCostTime;
            }
            return this.mSRProcessSuccessRate;
        }
        return this.mFPS;
    }

    public void onFrameAvailable(HardwareBuffer hardwareBuffer, int[] iArr) {
        synchronized (this.mHardwareBufferObject) {
            if (this.mState == 3) {
                TextureRenderLog.i(this.mTexType, this.TAG, "skip HardwareBufferAvailable");
                return;
            }
            this.mLastComeFrameType = 3;
            this.mHardwareBuffer = hardwareBuffer;
            if (iArr == null || iArr.length <= 0) {
                this.mRect = null;
            } else {
                int[] iArr2 = this.mRect;
                if (iArr2 == null || iArr2.length != iArr.length) {
                    this.mRect = new int[iArr.length];
                }
                System.arraycopy(iArr, 0, this.mRect, 0, iArr.length);
            }
            this.mFrameReady = true;
            int i = this.mFrameCountReceived + 1;
            this.mFrameCountReceived = i;
            if (i % 10 == 1) {
                int i2 = this.mTexType;
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleHardwareBufferAvailable count = ");
                sb.append(this.mFrameCountReceived);
                TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
            }
            TextureRenderer textureRenderer = this.mTextureRenderer;
            if (textureRenderer != null) {
                textureRenderer.handleHardwareBufferAvailable(this);
            } else {
                TextureRenderLog.e(this.mTexType, this.TAG, "handleHardwareBufferAvailable failed");
            }
        }
    }

    public synchronized void pause(boolean z, boolean z2) {
        if (z2 && !z) {
            if (this.mRenderHandler != null && (this.mIsPaused || this.mIsPreRender)) {
                TextureRenderLog.i(this.mTexType, this.TAG, "need active , post a resume msg");
                Message messageObtainMessage = this.mRenderHandler.obtainMessage(10);
                messageObtainMessage.obj = this;
                this.mIsPreRender = false;
                AsyncStackHandler.sendMessageAtFrontOfQueue(this.mRenderHandler, messageObtainMessage);
            }
            this.mIsPaused = z;
            int i = this.mTexType;
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("paused = ");
            sb.append(this.mIsPaused);
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        } else {
            this.mIsPaused = z;
            int i2 = this.mTexType;
            String str2 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("paused = ");
            sb2.append(this.mIsPaused);
            TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb2));
        }
    }

    public void sendRenderMsg(int i, boolean z) {
        Handler handler;
        int i2;
        if (this.mLastComeFrameType != 3 && this.mLastComeFrameType != 4 && (handler = this.mRenderHandler) != null) {
            try {
                Message messageObtainMessage = handler.obtainMessage(2);
                messageObtainMessage.obj = this;
                messageObtainMessage.arg1 = i;
                if (z) {
                    i2 = 1;
                } else {
                    i2 = 0;
                }
                messageObtainMessage.arg2 = i2;
                if (!this.mSaveFrameBundle.isEmpty()) {
                    synchronized (this.mSaveFrameBundle) {
                        messageObtainMessage.setData(this.mSaveFrameBundle);
                        this.mSaveFrameBundle = new Bundle();
                    }
                }
                sendMsg(messageObtainMessage, false, z, 100L);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "sendRenderMsg", "java/lang/Exception", ProfileManager.VERSION);
                TextureRenderLog.i(this.mTexType, this.TAG, e.toString());
            }
        }
    }

    public synchronized void setExtraSurface(Surface surface, int i) {
        int i2 = this.mTexType;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setExtraSurface = ");
        sb.append(surface);
        sb.append(", opera:");
        sb.append(i);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(25);
            messageObtainMessage.arg1 = i;
            Bundle bundle = new Bundle();
            bundle.putSerializable("texture", this);
            bundle.putParcelable("surface", surface);
            messageObtainMessage.setData(bundle);
            this.mRenderHandler.sendMessage(messageObtainMessage);
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "setExtraSurface end");
    }

    public void setOption(int i, Object obj) {
        if (i != 118) {
            if (i == 136) {
                this.mStaticMetadata = (List) obj;
                return;
            }
            return;
        }
        if (this.mRenderHandler == null) {
            return;
        }
        try {
            Object obj2 = new Object();
            ArrayList arrayList = new ArrayList();
            arrayList.add(obj2);
            arrayList.add(obj);
            Message messageObtainMessage = this.mRenderHandler.obtainMessage(41);
            messageObtainMessage.obj = arrayList;
            messageObtainMessage.arg1 = 118;
            synchronized (obj2) {
                AsyncStackHandler.sendMessageAtFrontOfQueue(this.mRenderHandler, messageObtainMessage);
                try {
                    obj2.wait(1000L);
                    TextureRenderLog.i(this.mTexType, this.TAG, "update background texture OK");
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "setOption", "java/lang/InterruptedException", ProfileManager.VERSION);
                    new StringBuilder();
                    throw new RuntimeException(O.C(this.TAG, " update background texture timeout"));
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.texturerender.VideoSurfaceTexture", "setOption", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public int updateHardwareBuffer(HardwareBuffer hardwareBuffer, int[] iArr) {
        synchronized (this.mHardwareBufferObject) {
            if (this.mState == 3) {
                TextureRenderLog.i(this.mTexType, this.TAG, "skip updateHardwareBuffer");
                return -1;
            }
            this.mLastComeFrameType = 3;
            this.mHardwareBuffer = hardwareBuffer;
            if (iArr != null && iArr.length > 0) {
                int[] iArr2 = this.mRect;
                if (iArr2 == null || iArr2.length != iArr.length) {
                    this.mRect = new int[iArr.length];
                }
                System.arraycopy(iArr, 0, this.mRect, 0, iArr.length);
            } else {
                this.mRect = null;
            }
            this.mFrameReady = true;
            int i = this.mFrameCountReceived + 1;
            this.mFrameCountReceived = i;
            if (i % 10 == 1) {
                int i2 = this.mTexType;
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateHardwareBuffer count = ");
                sb.append(this.mFrameCountReceived);
                TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
            }
            return 0;
        }
    }

    public LinkedList<FrameMetaData> getFrameMetaData(long j, long j2) {
        LinkedList<FrameMetaData> linkedList = new LinkedList<>();
        if (this.mFrameMetaData != null) {
            int i = 0;
            for (int i2 = 0; i2 < this.mFrameMetaData.size(); i2++) {
                if (Math.abs(this.mFrameMetaData.get(i2).getReleaseNanoTime() - j) <= j2) {
                    linkedList.addLast(this.mFrameMetaData.get(i2));
                }
            }
            if (this.mFrameMetaData.size() > 10) {
                while (i < this.mFrameMetaData.size()) {
                    if (Math.abs(this.mFrameMetaData.get(i).getReleaseNanoTime() - j) > j2) {
                        int i3 = this.mTexType;
                        String str = this.TAG;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("FrameMetaData size large than 10, remove: ");
                        sb.append(i);
                        TextureRenderLog.i(i3, str, StringBuilderCache.release(sb));
                        this.mFrameMetaData.remove(i);
                    } else {
                        i++;
                    }
                }
            }
            if (linkedList.isEmpty()) {
                int i4 = this.mTexType;
                String str2 = this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getFrameMetaData failed for cached metadate out of sync releaseNanoTime ");
                sb2.append(j);
                TextureRenderLog.i(i4, str2, StringBuilderCache.release(sb2));
            }
            return linkedList;
        }
        return null;
    }

    public int getIntOption(int i, int i2) {
        Integer num;
        if (i != 6) {
            if (i != 8) {
                if (i != 10) {
                    if (i != 23) {
                        if (i != 37) {
                            if (i != 126) {
                                if (i != 135) {
                                    if (i != 137) {
                                        if (i == 163) {
                                            return this.mConfig.getEffectOpen(21) ? 1 : 0;
                                        }
                                        if (i != 15) {
                                            if (i == 16) {
                                                return this.mConfig.getEffectOpen(1) ? 1 : 0;
                                            }
                                            if (i != 18) {
                                                if (i != 19) {
                                                    if (i == 39) {
                                                        return this.mUsingSRDirectDraw ? 1 : 0;
                                                    }
                                                    if (i == 40) {
                                                        return this.mUsingSharpenDirectDraw ? 1 : 0;
                                                    }
                                                    if (i != 185) {
                                                        if (i != 186) {
                                                            return -1;
                                                        }
                                                        return this.mViewportHeight;
                                                    }
                                                    return this.mViewportWidth;
                                                }
                                            } else {
                                                TextureRenderer textureRenderer = this.mTextureRenderer;
                                                if (textureRenderer == null || !textureRenderer.getEffectConfig().isOpenSharpen()) {
                                                    return 0;
                                                }
                                                return 1;
                                            }
                                        } else {
                                            i2 = 1;
                                        }
                                    } else {
                                        return this.mFreezeDirector;
                                    }
                                } else {
                                    return this.mHeadposeCallbackIntegral;
                                }
                            } else {
                                HashMap<Integer, Integer> map = this.mTrackingErrorCode;
                                if (map == null || (num = map.get(Integer.valueOf(i2))) == null) {
                                    return -1;
                                }
                                return num.intValue();
                            }
                        } else {
                            EGLRuntime eGLRuntime = this.mEGLRuntime;
                            if (eGLRuntime == null || eGLRuntime.getGLMajorVersion() < 3) {
                                return 0;
                            }
                            return 1;
                        }
                    } else {
                        TextureRenderer textureRenderer2 = this.mTextureRenderer;
                        if (textureRenderer2 == null || !textureRenderer2.getEffectConfig().getEffectOpen(i2)) {
                            return 0;
                        }
                        return 1;
                    }
                } else {
                    TextureRenderer textureRenderer3 = this.mTextureRenderer;
                    if (textureRenderer3 == null || !textureRenderer3.getEffectConfig().isOpenSR()) {
                        return 0;
                    }
                    return 1;
                }
            } else {
                return this.mHDRType;
            }
        } else {
            i2 = 5;
        }
        Integer num2 = this.mUsingEffect.get(Integer.valueOf(i2));
        if (num2 == null) {
            return 0;
        }
        return num2.intValue();
    }

    public Bitmap saveFrame(Bundle bundle, VideoSurface.SaveFrameCallback saveFrameCallback) {
        Handler handler = this.mRenderHandler;
        if (handler == null) {
            return null;
        }
        if (saveFrameCallback != null) {
            synchronized (this.mSaveFrameBundle) {
                if (!this.mSaveFrameBundle.isEmpty()) {
                    this.mSaveFrameBundle.clear();
                }
                this.mSaveFrameBundle.putAll(bundle);
                this.mSaveFrameBundle.putSerializable("callback", saveFrameCallback);
            }
            if (this.mState != 1) {
                sendRenderMsg(1, false);
                this.mSaveFrameCount++;
            }
            return null;
        }
        Message messageObtainMessage = handler.obtainMessage(14);
        this.mRenderMsgBundle.putSerializable("texture", this);
        messageObtainMessage.setData(this.mRenderMsgBundle);
        Message message = new Message();
        messageObtainMessage.obj = message;
        try {
            synchronized (message) {
                AsyncStackHandler.sendMessageAtFrontOfQueue(this.mRenderHandler, messageObtainMessage);
                message.wait(500L);
                this.mSaveFrameCount++;
            }
            if (message.obj == null && QmiHandler.hasMessages2(this.mRenderHandler, 14)) {
                TextureRenderLog.i(this.mTexType, this.TAG, "render thread is busy");
            }
            TextureRenderLog.i(this.mTexType, this.TAG, "save frame done = " + message.obj);
            return (Bitmap) message.obj;
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "safra", "java/lang/InterruptedException", ProfileManager.VERSION);
            return null;
        }
    }

    public synchronized void setOption(int i, float f) {
        if (i != 4) {
            if (i != 27) {
                if (i != 120) {
                    if (i != 122) {
                        if (i != 123) {
                            if (i != 131) {
                                if (i != 132) {
                                    if (i != 154) {
                                        if (i != 155) {
                                            if (i != 172) {
                                                if (i != 173) {
                                                    Handler handler = this.mRenderHandler;
                                                    if (handler == null) {
                                                        return;
                                                    }
                                                    try {
                                                        Message messageObtainMessage = handler.obtainMessage(35);
                                                        messageObtainMessage.obj = this;
                                                        messageObtainMessage.arg1 = i;
                                                        Bundle bundle = new Bundle();
                                                        bundle.putFloat("float_value", f);
                                                        messageObtainMessage.setData(bundle);
                                                        messageObtainMessage.sendToTarget();
                                                    } catch (Exception e) {
                                                        CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "setOption", "java/lang/Exception", ProfileManager.VERSION);
                                                    }
                                                } else {
                                                    this.mSharpenCostTime = f;
                                                }
                                            } else {
                                                this.mSharpenSuccessRate = f;
                                            }
                                        } else {
                                            this.mVQScoreProcessAverageCostTime = f;
                                        }
                                    } else {
                                        this.mVQScoreProcessSuccessRate = f;
                                    }
                                } else {
                                    this.mSRProcessAverageCostTime = f;
                                }
                            } else {
                                this.mSRProcessSuccessRate = f;
                            }
                        } else {
                            this.mLastFrameTime = f;
                        }
                    } else {
                        this.mAccumulatedPlayingTime = f;
                    }
                } else {
                    this.mFPS = f;
                }
            } else {
                this.mLayoutRatio = f;
            }
            return;
        }
        TextureRenderLog.i(this.mTexType, this.TAG, "set TEXTURE_OPTION_SET_OVERLAY_RATIO ratio:" + f);
        try {
            Message messageObtainMessage2 = this.mRenderHandler.obtainMessage(27);
            messageObtainMessage2.obj = this;
            Bundle bundle2 = new Bundle();
            bundle2.putFloat("overlay_ratio", f);
            messageObtainMessage2.setData(bundle2);
            messageObtainMessage2.sendToTarget();
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.texturerender.VideoSurfaceTexture", "setOption", "java/lang/Exception", ProfileManager.VERSION);
        }
        return;
    }

    public int updateHardwareBufferTexture(HardwareBuffer hardwareBuffer, int[] iArr) {
        synchronized (this.mHardwareBufferObject) {
            if (this.mState == 3) {
                TextureRenderLog.i(this.mTexType, this.TAG, "skip updateHardwareBufferTexture");
                return -1;
            }
            this.mLastComeFrameType = 4;
            if (this.mHardwareBufferTextureFilter == null) {
                HardwareBuffer2GLCopyFilter hardwareBuffer2GLCopyFilter = new HardwareBuffer2GLCopyFilter(this.mTexType);
                if (hardwareBuffer2GLCopyFilter.init(null) != 0) {
                    TextureRenderLog.e(this.mTexType, this.TAG, "updateHardwareBufferTexture but no filter");
                    hardwareBuffer2GLCopyFilter.release();
                    return -1;
                }
                this.mHardwareBufferTextureFilter = hardwareBuffer2GLCopyFilter;
            }
            this.mHardwareBufferTextureFilter.setSurfaceTexture(this);
            EffectTexture effectTextureProcess = this.mHardwareBufferTextureFilter.process(hardwareBuffer, iArr);
            this.mHardwareBufferTexture = effectTextureProcess;
            if (effectTextureProcess == null) {
                TextureRenderLog.e(this.mTexType, this.TAG, "updateHardwareBufferTexture failed");
                return -1;
            }
            if (effectTextureProcess.getRect() != null && iArr != null && iArr.length > 0) {
                int[] iArr2 = this.mRect;
                if (iArr2 == null || iArr2.length != iArr.length) {
                    this.mRect = new int[iArr.length];
                }
                System.arraycopy(iArr, 0, this.mRect, 0, iArr.length);
            } else {
                this.mRect = null;
            }
            this.mFrameReady = true;
            int i = this.mFrameCountReceived + 1;
            this.mFrameCountReceived = i;
            if (i % 10 == 1) {
                int i2 = this.mTexType;
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateHardwareBufferTexture count = ");
                sb.append(this.mFrameCountReceived);
                TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
            }
            return 0;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public synchronized void setOption(int i, int i2) {
        boolean z;
        boolean z2;
        if (i != 2) {
            if (i != 3) {
                if (i != 5) {
                    if (i != 6) {
                        if (i != 8) {
                            if (i != 9) {
                                if (i != 15) {
                                    if (i != 16) {
                                        if (i != 25) {
                                            if (i != 26) {
                                                if (i != 39) {
                                                    if (i != 40) {
                                                        if (i != 106) {
                                                            if (i != 107) {
                                                                if (i != 116) {
                                                                    if (i != 117) {
                                                                        switch (i) {
                                                                            case 29:
                                                                                this.mRotationType = i2;
                                                                                break;
                                                                            case 30:
                                                                                this.mIsMirrorHorizontal = i2;
                                                                                break;
                                                                            case 31:
                                                                                this.mIsMirrorVertical = i2;
                                                                                break;
                                                                            default:
                                                                                switch (i) {
                                                                                    case 110:
                                                                                        this.mSyncSetVsync = i2;
                                                                                        break;
                                                                                    case com.xiaomi.camera.sdk.BuildConfig.VERSION_CODE /* 121 */:
                                                                                        this.mFrameCount = i2;
                                                                                        break;
                                                                                    case 130:
                                                                                        this.mBitDepth = i2;
                                                                                        break;
                                                                                    case 135:
                                                                                        this.mHeadposeCallbackIntegral = i2;
                                                                                        break;
                                                                                    case 137:
                                                                                        this.mFreezeDirector = i2;
                                                                                        break;
                                                                                    case 141:
                                                                                        this.mEnableExtraSurfaceRenderCallback = i2;
                                                                                        break;
                                                                                    case 144:
                                                                                        this.mNotKeepLastParams = i2;
                                                                                        break;
                                                                                    case 145:
                                                                                        TextureRenderLog.i(this.mTexType, this.TAG, " set TEXTURE_OPTION_INT_RESET_ROTATION_MIRROR_PARAMS: " + i2);
                                                                                        Handler handler = this.mRenderHandler;
                                                                                        if (handler != null && i2 == 1) {
                                                                                            try {
                                                                                                Message messageObtainMessage = handler.obtainMessage(42);
                                                                                                messageObtainMessage.obj = this;
                                                                                                this.mRenderHandler.sendMessage(messageObtainMessage);
                                                                                            } catch (Exception e) {
                                                                                                CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "setOption", "java/lang/Exception", ProfileManager.VERSION);
                                                                                            }
                                                                                            this.mRotationType = 0;
                                                                                            this.mIsMirrorHorizontal = 0;
                                                                                            this.mIsMirrorVertical = 0;
                                                                                            this.mLayoutMode = 1;
                                                                                            this.mFrameCallbackBundle = null;
                                                                                            break;
                                                                                        }
                                                                                        break;
                                                                                    case 146:
                                                                                        this.mDoMirrorFirst = i2;
                                                                                        break;
                                                                                    case MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO /* 147 */:
                                                                                        this.mSRProcessScaleType = i2;
                                                                                        TextureRenderLog.i(this.mTexType, this.TAG, "set process scale type " + this.mSRProcessScaleType);
                                                                                        break;
                                                                                    case 149:
                                                                                        this.mFrameCallbackInRenderThread = i2;
                                                                                        return;
                                                                                    case 150:
                                                                                        this.mEnableNativeWindow = i2;
                                                                                        return;
                                                                                    case 151:
                                                                                        if (this.mRenderHandler != null && i2 == -1) {
                                                                                            try {
                                                                                                Bundle bundle = new Bundle();
                                                                                                bundle.putInt("action", 151);
                                                                                                Message messageObtainMessage2 = this.mRenderHandler.obtainMessage(36);
                                                                                                messageObtainMessage2.obj = this;
                                                                                                messageObtainMessage2.setData(bundle);
                                                                                                this.mRenderHandler.sendMessage(messageObtainMessage2);
                                                                                            } catch (Exception e2) {
                                                                                                CatcherTrace.reportThrowable(e2, "c.s.texturerender.VideoSurfaceTexture", "setOption", "java/lang/Exception", ProfileManager.VERSION);
                                                                                            }
                                                                                        }
                                                                                        return;
                                                                                    case 152:
                                                                                        this.mOpenVQScore = i2;
                                                                                        return;
                                                                                    case 169:
                                                                                        TextureRenderLog.d(this.mTexType, this.TAG, "TEXTURE_OPTION_INT_DATASPACE:" + i2);
                                                                                        this.mDataSpace = i2;
                                                                                        return;
                                                                                    case 171:
                                                                                        TextureRenderLog.d(this.mTexType, this.TAG, "TEXTURE_OPTION_INT_RESET_CROP_PARAMS:" + i2);
                                                                                        this.mEnableResetCropParamsInRender = i2;
                                                                                        return;
                                                                                    case 176:
                                                                                        TextureRenderLog.d(this.mTexType, this.TAG, "TEXTURE_OPTION_INT_ENABLE_GLBLIT:" + i2);
                                                                                        this.mEnableGlBlitToScreen = i2;
                                                                                        return;
                                                                                    case 178:
                                                                                        TextureRenderLog.d(this.mTexType, this.TAG, "TEXTURE_OPTION_INT_SKIP_CALL_GLFINISH:" + i2);
                                                                                        this.mSkipFilterCallGlFinish = i2;
                                                                                        return;
                                                                                    case 179:
                                                                                        TextureRenderLog.d(this.mTexType, this.TAG, "TEXTURE_OPTION_INT_SKIP_CALL_GLCLEAR:" + i2);
                                                                                        this.mSkipFiliterCallGlClear = i2;
                                                                                        return;
                                                                                    case 181:
                                                                                        TextureRenderLog.d(this.mTexType, this.TAG, "TEXTURE_OPTION_INT_BEGINE_SR_THRESHOLD:" + i2);
                                                                                        this.mBeginSRThreshold = i2;
                                                                                        return;
                                                                                    case 182:
                                                                                        TextureRenderLog.d(this.mTexType, this.TAG, "TEXTURE_OPTION_INT_ENABLE_GLBLIT_SCREEN_HARDWAREBUFFER:" + i2);
                                                                                        this.mEnableGlBlitToSceenForHardWareBuffer = i2;
                                                                                        return;
                                                                                    case 183:
                                                                                        TextureRenderLog.d(this.mTexType, this.TAG, "TEXTURE_OPTION_INT_GL_BLIIT_SKIP_CALL_GLFINISH:" + i2);
                                                                                        this.mGlBlitSkipGLFinish = i2;
                                                                                        return;
                                                                                    case CameraPositionSearchWaitTime.DEFAULT /* 200 */:
                                                                                        this.mRenderWhenSizeChange = i2;
                                                                                        return;
                                                                                }
                                                                        }
                                                                    } else {
                                                                        TextureRenderLog.i(this.mTexType, this.TAG, "set TEXTURE_OPTION_INT_FORBID_REUSE_TEXTURE: " + i2);
                                                                        lock();
                                                                        ITexture iTexture = this.mTextureId;
                                                                        if (iTexture != null) {
                                                                            ((Texture) iTexture).setForbidTextureReuse(i2);
                                                                        }
                                                                        unlock();
                                                                    }
                                                                } else {
                                                                    this.mForbidReuseVideoSurfaceTexture = i2;
                                                                }
                                                            } else {
                                                                IVsyncHelper iVsyncHelper = this.mVsyncHelper;
                                                                if (iVsyncHelper != null) {
                                                                    iVsyncHelper.update();
                                                                } else {
                                                                    TextureRenderLog.d(this.mTexType, this.TAG, "vsyncHelper is null");
                                                                }
                                                            }
                                                        } else {
                                                            IVsyncHelper iVsyncHelper2 = this.mVsyncHelper;
                                                            if (iVsyncHelper2 != null) {
                                                                if (i2 != 1) {
                                                                    iVsyncHelper2.addObserver(this);
                                                                } else {
                                                                    iVsyncHelper2.removeObserver(this);
                                                                }
                                                            }
                                                        }
                                                        sendSetOptionMsg(i, i2);
                                                    } else {
                                                        if (i2 == 1) {
                                                            z2 = true;
                                                        } else {
                                                            z2 = false;
                                                        }
                                                        this.mUsingSharpenDirectDraw = z2;
                                                    }
                                                } else {
                                                    if (i2 == 1) {
                                                        z = true;
                                                    } else {
                                                        z = false;
                                                    }
                                                    this.mUsingSRDirectDraw = z;
                                                }
                                            } else {
                                                this.mLayoutMode = i2;
                                            }
                                        } else {
                                            for (int i3 = 0; i3 < i2; i3++) {
                                                sendRenderMsg(1, false);
                                            }
                                        }
                                    } else {
                                        setEffectOpen(1, i2, null);
                                    }
                                } else {
                                    this.mUsingEffect.put(1, Integer.valueOf(i2));
                                }
                            } else {
                                this.mSyncUpdateSurface = i2;
                            }
                        } else {
                            this.mHDRType = i2;
                            _tryUpdateEGLSurface(7);
                            _trySetupHDR2SDRFilter(i2);
                        }
                    } else {
                        this.mUsingEffect.put(5, Integer.valueOf(i2));
                    }
                } else {
                    this.mTexType = i2;
                    this.mConfig.setTexType(i2);
                }
            } else {
                TextureRenderLog.i(this.mTexType, this.TAG, "set TEXTURE_OPTION_SET_OVERLAY_SYNC");
                Handler handler2 = this.mRenderHandler;
                if (handler2 != null) {
                    Message messageObtainMessage3 = handler2.obtainMessage(31);
                    messageObtainMessage3.obj = this;
                    messageObtainMessage3.arg1 = i2;
                    messageObtainMessage3.sendToTarget();
                }
            }
        }
        if (i2 != 1) {
            return;
        }
        Handler handler3 = this.mRenderHandler;
        if (handler3 == null) {
            return;
        }
        try {
            Message messageObtainMessage4 = handler3.obtainMessage(33);
            messageObtainMessage4.obj = this;
            AsyncStackHandler.sendMessageAtFrontOfQueue(this.mRenderHandler, messageObtainMessage4);
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.texturerender.VideoSurfaceTexture", "setOption", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setOption(int i, int i2, String str) {
        HashMap<Integer, String> map;
        if (i == 127 && (map = this.mTrackingErrorMsg) != null) {
            map.put(Integer.valueOf(i2), str);
        }
    }

    public void setOption(int i, int i2, int i3) {
        HashMap<Integer, Integer> map;
        if (i != 19) {
            if (i == 126 && (map = this.mTrackingErrorCode) != null) {
                map.put(Integer.valueOf(i2), Integer.valueOf(i3));
                return;
            }
            return;
        }
        if (i2 < 0) {
            return;
        }
        this.mUsingEffect.put(Integer.valueOf(i2), Integer.valueOf(i3));
    }

    public void notifyError(int i, int i2, String str) {
        Integer num;
        try {
            HashMap<Integer, Integer> map = this.mTrackingErrorCode;
            if (map != null && this.mTrackingErrorMsg != null && ((num = map.get(Integer.valueOf(i2))) == null || num.intValue() == 0)) {
                this.mTrackingErrorCode.put(Integer.valueOf(i2), Integer.valueOf(i));
                this.mTrackingErrorMsg.put(Integer.valueOf(i2), str);
            }
            this.mOffScreenSurface.onTextureRenderError(i, i2, str);
            if (i2 == 0) {
                this.mEventLogger.setErrorCode(i);
            } else {
                this.mEventLogger.setEffectProcessError(i2, i);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "noer", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void notifyInitError(int i, int i2, String str) {
        Integer num;
        try {
            HashMap<Integer, Integer> map = this.mTrackingErrorCode;
            if (map != null && this.mTrackingErrorMsg != null && ((num = map.get(Integer.valueOf(i2))) == null || num.intValue() == 0)) {
                this.mTrackingErrorCode.put(Integer.valueOf(i2), Integer.valueOf(i));
                this.mTrackingErrorMsg.put(Integer.valueOf(i2), str);
            }
            this.mOffScreenSurface.onTextureRenderError(i, i2, str);
            this.mEventLogger.setEffectInitError(i2, i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "notifyInitError", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void setEffectOpen(int i, int i2, Bundle bundle) {
        this.mConfig.setEffectOpen(i, i2);
        if (i == 8 || i == 12) {
            if (i2 == 1) {
                if (this.mVsyncHelper == null) {
                    this.mVsyncHelper = VsyncHelperFactory.createVsyncHelper(TextureRenderManager.getManager().getContext(), this.mTexType, bundle);
                }
                TextureRenderManager manager = TextureRenderManager.getManager();
                if (manager != null && manager.isAsyncRelaseSurfaceTexture() && this.mTexType == 0) {
                    this.mVsyncHelper.removeObserver(this);
                } else {
                    this.mVsyncHelper.addObserver(this);
                }
                this.mVsyncHelper.setEnable(true);
                return;
            }
            IVsyncHelper iVsyncHelper = this.mVsyncHelper;
            if (iVsyncHelper == null) {
                return;
            }
            iVsyncHelper.removeObserver(this);
        }
    }

    public void frameMetaCallback(long j, long j2, Map<Integer, String> map) {
        String str;
        Message message;
        int i;
        int i2 = this.mTexType;
        String str2 = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("frameMetaCallback this:");
        sb.append(this);
        sb.append(" pts:");
        sb.append(j);
        sb.append(" mRenderHandler:");
        sb.append(this.mRenderHandler);
        TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb));
        if (this.mRenderHandler == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (getIntOption(19, 18) == 1) {
            int i3 = this.mTexType;
            String str3 = this.TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("frameMetaCallback tile info: ");
            sb2.append(map.get(74));
            TextureRenderLog.i(i3, str3, StringBuilderCache.release(sb2));
            this.mFrameMetaData.add(new FrameMetaData(j, j2, jElapsedRealtime, map));
        }
        if ((this.mTexType & 4) == 0) {
            return;
        }
        if (this.mOffScreenSurface == null) {
            int i4 = this.mTexType;
            String str4 = this.TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mOffScreenSurface null,return this:");
            sb3.append(this);
            TextureRenderLog.i(i4, str4, StringBuilderCache.release(sb3));
            return;
        }
        try {
            Message messageObtainMessage = this.mRenderHandler.obtainMessage(32);
            Bundle bundle = new Bundle();
            bundle.putSerializable("update_frame_time", new FrameTimeQueue.FrameTime(j, j2));
            String str5 = null;
            if (map != null) {
                str = map.get(46);
            } else {
                str = null;
            }
            bundle.putString("master_clock", str);
            if (map != null) {
                str5 = map.get(74);
            }
            bundle.putString("tile_info", str5);
            bundle.putLong("master_clock_diff", jElapsedRealtime);
            bundle.putSerializable("texture", this);
            messageObtainMessage.setData(bundle);
            Message message2 = this.mSyncMsg;
            messageObtainMessage.obj = message2;
            synchronized (message2) {
                messageObtainMessage.sendToTarget();
                try {
                    this.mSyncMsg.wait();
                    message = this.mSyncMsg;
                    i = message.arg1;
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "frameMetaCallback", "java/lang/InterruptedException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (i != Integer.MIN_VALUE && i != j) {
                    message.wait();
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.texturerender.VideoSurfaceTexture", "frameMetaCallback", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public VideoSurfaceTexture(ITexture iTexture, Handler handler, TextureRenderer textureRenderer) {
        super(iTexture.lock());
        this.mIsRelease = false;
        this.mIsPaused = false;
        this.mIsMakeCurrent = false;
        this.mEglSurface = EGL14.EGL_NO_SURFACE;
        this.mViewportWidth = 0;
        this.mViewportHeight = 0;
        this.mRenderSurface = null;
        this.mUpdateSurface = null;
        this.mOffScreenSurface = null;
        this.mReleaseOffScreenSurfaceFinish = false;
        this.mSerial = 0;
        this.mIsPreRender = false;
        this.mIgnoreSRResCheck = false;
        this.mStartPlayTimeNanos = -1L;
        this.mDropCount = 0;
        this.mSyncMsg = new Message();
        this.mTexType = -1;
        this.mSyncUpdateSurface = 0;
        this.mConfig = new EffectConfig(-1);
        this.mTextureQueue = new LinkedList<>();
        this.mUsingEffect = new HashMap<>();
        this.mSaveFrameCount = 0;
        this.mSaveFrameBundle = new Bundle();
        this.mState = 3;
        this.mFrameMetaData = new ArrayList();
        this.mFrameReady = false;
        this.mFrameCount = 0;
        this.mAccumulatedPlayingTime = 0.0d;
        this.mLastFrameTime = 0.0d;
        this.mFPS = 0.0f;
        this.mCurrentEffectStartTime = 0.0d;
        this.mCurrentEffectProcessDepth = 0;
        this.mPerEffectFrameCount = new HashMap<>();
        this.mPerEffectAccumulatedTime = new HashMap<>();
        this.mPerEffectAverageTime = new HashMap<>();
        this.mEffectChainStartTime = 0.0d;
        this.mEffectChainAccumulatedTime = 0.0d;
        this.mEffectChainFrameCount = 0;
        this.mEffectChainAverageTime = 0.0f;
        this.mTrackingErrorCode = new HashMap<>();
        this.mTrackingErrorMsg = new HashMap<>();
        this.mSRProcessSuccessRate = Float.MIN_VALUE;
        this.mSRProcessAverageCostTime = Float.MIN_VALUE;
        this.mSharpenCostTime = Float.MIN_VALUE;
        this.mSharpenSuccessRate = Float.MIN_VALUE;
        this.mStaticMetadata = null;
        this.mFreezeDirector = 0;
        this.mEnableExtraSurfaceRenderCallback = 0;
        this.mFrameCallback = null;
        this.mFrameCallbackBundle = null;
        this.mEnableUseEglDummySurface = 0;
        this.mNotKeepLastParams = 0;
        this.mDoMirrorFirst = 0;
        this.mNativeWindow = null;
        this.mEnableNativeWindow = 0;
        this.mSRProcessScaleType = -1;
        this.mLayoutMode = 1;
        this.mLayoutRatio = 0.5f;
        this.mRotationType = 0;
        this.mIsMirrorHorizontal = 0;
        this.mIsMirrorVertical = 0;
        this.mRenderWhenSizeChange = 0;
        this.mExtraRenderCropParamsBundleMap = null;
        this.mMainRenderCropParamsBundle = null;
        this.mSyncSetVsync = 0;
        this.mForbidReuseVideoSurfaceTexture = 0;
        this.mHDRType = 0;
        this.mBitDepth = 8;
        this.mRoiSRParamsBundle = null;
        this.mHeadposeCallbackIntegral = 1;
        this.mFrameCallbackInRenderThread = 0;
        this.mVQScoreProcessSuccessRate = -1.0f;
        this.mVQScoreProcessAverageCostTime = -1.0f;
        this.mOpenVQScore = 0;
        this.mVQScoreBundle = null;
        this.mEffectTexture = null;
        this.mFrameProducer = null;
        this.mHardwareBufferObject = new Object();
        this.mHardwareBuffer = null;
        this.mHardwareBufferTexture = null;
        this.mHardwareBufferTextureFilter = null;
        this.mRect = null;
        this.mLastComeFrameType = 0;
        this.mDataSpace = -1;
        this.mSRProcessParamter = null;
        this.mEnableResetCropParamsInRender = 0;
        this.mCheckGeomeCount = 0;
        this.mNeedCheckGeome = false;
        this.mEnableGlBlitToScreen = 0;
        this.mFrameCountReceived = 0;
        this.mFirstFrameRendered = false;
        this.mUsingSRDirectDraw = false;
        this.mUsingSharpenDirectDraw = false;
        this.mSkipFilterCallGlFinish = 0;
        this.mSkipFiliterCallGlClear = 0;
        this.mAesBoostParamsBundle = null;
        this.mBeginSRThreshold = 0;
        this.mEnableGlBlitToSceenForHardWareBuffer = 0;
        this.mGlBlitSkipGLFinish = 0;
        this.mBrightnessBalanceBundle = null;
        String logTag = TextureRenderLog.getLogTag(this);
        this.TAG = logTag;
        this.mEventLogger = new TextureRenderEventLogger(logTag);
        iTexture.addRef();
        this.mTextureId = iTexture;
        iTexture.unlock();
        internalConstruct(handler);
        this.mExtraSurfaceMap = new HashMap<>();
        this.mTextureRenderer = textureRenderer;
    }

    public int sendMsg(Message message, boolean z, boolean z2, long j) {
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            try {
                if (!z2) {
                    if (z) {
                        AsyncStackHandler.sendMessageAtFrontOfQueue(handler, message);
                        return 0;
                    }
                    handler.sendMessage(message);
                    return 0;
                }
                synchronized (this) {
                    if (z) {
                        AsyncStackHandler.sendMessageAtFrontOfQueue(this.mRenderHandler, message);
                    } else {
                        this.mRenderHandler.sendMessage(message);
                    }
                    TextureRenderLog.i(this.mTexType, this.TAG, "sendMsg, msg:" + message);
                    wait(j);
                }
                return 0;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoSurfaceTexture", "senms", "java/lang/Exception", ProfileManager.VERSION);
                return -1;
            }
        }
        return -1;
    }

    public VideoSurfaceTexture(ITexture iTexture, boolean z, Handler handler, TextureRenderer textureRenderer) {
        super(iTexture.lock(), z);
        this.mIsRelease = false;
        this.mIsPaused = false;
        this.mIsMakeCurrent = false;
        this.mEglSurface = EGL14.EGL_NO_SURFACE;
        this.mViewportWidth = 0;
        this.mViewportHeight = 0;
        this.mRenderSurface = null;
        this.mUpdateSurface = null;
        this.mOffScreenSurface = null;
        this.mReleaseOffScreenSurfaceFinish = false;
        this.mSerial = 0;
        this.mIsPreRender = false;
        this.mIgnoreSRResCheck = false;
        this.mStartPlayTimeNanos = -1L;
        this.mDropCount = 0;
        this.mSyncMsg = new Message();
        this.mTexType = -1;
        this.mSyncUpdateSurface = 0;
        this.mConfig = new EffectConfig(-1);
        this.mTextureQueue = new LinkedList<>();
        this.mUsingEffect = new HashMap<>();
        this.mSaveFrameCount = 0;
        this.mSaveFrameBundle = new Bundle();
        this.mState = 3;
        this.mFrameMetaData = new ArrayList();
        this.mFrameReady = false;
        this.mFrameCount = 0;
        this.mAccumulatedPlayingTime = 0.0d;
        this.mLastFrameTime = 0.0d;
        this.mFPS = 0.0f;
        this.mCurrentEffectStartTime = 0.0d;
        this.mCurrentEffectProcessDepth = 0;
        this.mPerEffectFrameCount = new HashMap<>();
        this.mPerEffectAccumulatedTime = new HashMap<>();
        this.mPerEffectAverageTime = new HashMap<>();
        this.mEffectChainStartTime = 0.0d;
        this.mEffectChainAccumulatedTime = 0.0d;
        this.mEffectChainFrameCount = 0;
        this.mEffectChainAverageTime = 0.0f;
        this.mTrackingErrorCode = new HashMap<>();
        this.mTrackingErrorMsg = new HashMap<>();
        this.mSRProcessSuccessRate = Float.MIN_VALUE;
        this.mSRProcessAverageCostTime = Float.MIN_VALUE;
        this.mSharpenCostTime = Float.MIN_VALUE;
        this.mSharpenSuccessRate = Float.MIN_VALUE;
        this.mStaticMetadata = null;
        this.mFreezeDirector = 0;
        this.mEnableExtraSurfaceRenderCallback = 0;
        this.mFrameCallback = null;
        this.mFrameCallbackBundle = null;
        this.mEnableUseEglDummySurface = 0;
        this.mNotKeepLastParams = 0;
        this.mDoMirrorFirst = 0;
        this.mNativeWindow = null;
        this.mEnableNativeWindow = 0;
        this.mSRProcessScaleType = -1;
        this.mLayoutMode = 1;
        this.mLayoutRatio = 0.5f;
        this.mRotationType = 0;
        this.mIsMirrorHorizontal = 0;
        this.mIsMirrorVertical = 0;
        this.mRenderWhenSizeChange = 0;
        this.mExtraRenderCropParamsBundleMap = null;
        this.mMainRenderCropParamsBundle = null;
        this.mSyncSetVsync = 0;
        this.mForbidReuseVideoSurfaceTexture = 0;
        this.mHDRType = 0;
        this.mBitDepth = 8;
        this.mRoiSRParamsBundle = null;
        this.mHeadposeCallbackIntegral = 1;
        this.mFrameCallbackInRenderThread = 0;
        this.mVQScoreProcessSuccessRate = -1.0f;
        this.mVQScoreProcessAverageCostTime = -1.0f;
        this.mOpenVQScore = 0;
        this.mVQScoreBundle = null;
        this.mEffectTexture = null;
        this.mFrameProducer = null;
        this.mHardwareBufferObject = new Object();
        this.mHardwareBuffer = null;
        this.mHardwareBufferTexture = null;
        this.mHardwareBufferTextureFilter = null;
        this.mRect = null;
        this.mLastComeFrameType = 0;
        this.mDataSpace = -1;
        this.mSRProcessParamter = null;
        this.mEnableResetCropParamsInRender = 0;
        this.mCheckGeomeCount = 0;
        this.mNeedCheckGeome = false;
        this.mEnableGlBlitToScreen = 0;
        this.mFrameCountReceived = 0;
        this.mFirstFrameRendered = false;
        this.mUsingSRDirectDraw = false;
        this.mUsingSharpenDirectDraw = false;
        this.mSkipFilterCallGlFinish = 0;
        this.mSkipFiliterCallGlClear = 0;
        this.mAesBoostParamsBundle = null;
        this.mBeginSRThreshold = 0;
        this.mEnableGlBlitToSceenForHardWareBuffer = 0;
        this.mGlBlitSkipGLFinish = 0;
        this.mBrightnessBalanceBundle = null;
        String logTag = TextureRenderLog.getLogTag(this);
        this.TAG = logTag;
        this.mEventLogger = new TextureRenderEventLogger(logTag);
        iTexture.addRef();
        this.mTextureId = iTexture;
        iTexture.unlock();
        internalConstruct(handler);
        this.mExtraSurfaceMap = new HashMap<>();
        this.mTextureRenderer = textureRenderer;
    }

    public synchronized void setSuperResolutionConfig(int i, String str, String str2, String str3, int i2, int i3, String str4) {
        Handler handler = this.mRenderHandler;
        if (handler != null) {
            Message messageObtainMessage = handler.obtainMessage(12);
            messageObtainMessage.obj = this;
            Bundle bundle = new Bundle();
            bundle.putInt("effect_type", 5);
            bundle.putInt("action", 21);
            bundle.putInt("srAlgType", i);
            bundle.putInt("srMaxSizeWidth", i2);
            bundle.putInt("srMaxSizeHeight", i3);
            bundle.putString("kernelBinPath", str);
            bundle.putString("oclModleName", str2);
            bundle.putString("dspModleName", str3);
            bundle.putString("moduleName", str4);
            messageObtainMessage.setData(bundle);
            AsyncStackHandler.sendMessageAtFrontOfQueue(this.mRenderHandler, messageObtainMessage);
        }
    }
}
