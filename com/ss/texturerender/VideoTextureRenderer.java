package com.ss.texturerender;

import O.O;
import android.graphics.SurfaceTexture;
import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.EGLSurface;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.base.EGLRuntime;
import com.ss.texturerender.effect.AbsEffect;
import com.ss.texturerender.effect.AdaptiveSharpenEffect;
import com.ss.texturerender.effect.BMFVQScoreWrapper;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.texturerender.effect.EffectFactory;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.EffectTextureManager;
import com.ss.texturerender.effect.EmptyEffect;
import com.ss.texturerender.effect.FrameBuffer;
import com.ss.texturerender.effect.GLBlitFilter;
import com.ss.texturerender.effect.GLBlitOESFliter;
import com.ss.texturerender.effect.GLBrightnessBalanceFilter;
import com.ss.texturerender.effect.GLDefaultFilter;
import com.ss.texturerender.effect.GLLut3DFilter;
import com.ss.texturerender.effect.GLOesTo2DFilter;
import com.ss.texturerender.effect.PureColorDetector;
import com.ss.texturerender.effect.VideoOCLSREffect;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes47.dex */
public class VideoTextureRenderer extends TextureRenderer {
    public static VideoTextureRenderer mRenderInstance;
    public AbsEffect mAesBoostFilter;
    public AbsEffect mAnimationFilter;
    public AbsEffect mBMFDrawer;
    public GLBlitFilter mBlitFilter;
    public GLBlitOESFliter mBlitOESFliter;
    public GLBrightnessBalanceFilter mBrightnessBalanceFilter;
    public GLDefaultFilter mCurrentDrawer;
    public Queue<Integer> mErrorList;
    public int mFinalTexId;
    public FrameBuffer mFrameBuffer;
    public ByteBuffer mFrameCallbackBufffer;
    public AbsEffect mHardwareBuffer2GLFilter;
    public AbsEffect mHardwareBufferEGLPoolFilter;
    public GLLut3DFilter mLut3DFilter;
    public AbsEffect mMultiRenderTargetFilter;
    public int mOutTexHeight;
    public int mOutTexWidth;
    public PureColorDetector mPureColorDetector;
    public ByteBuffer mSaveFrameBuffer;
    public GLDefaultFilter mTex2dDrawer;
    public GLOesTo2DFilter mTexOesDrawer;
    public VideoSurfaceTexture mTileVideoSurfaceTexture;
    public AbsEffect mTopEffect;
    public BMFVQScoreWrapper mVqscoreWrapper;

    @Override // com.ss.texturerender.TextureRenderer
    public void onInternalStateChanged(int i) {
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void updateDisplaySize(int i, int i2) {
    }

    @Override // com.ss.texturerender.TextureRenderer
    public VideoSurfaceTexture getExtraVideoSurfaceTexture() {
        return this.mTileVideoSurfaceTexture;
    }

    public static synchronized VideoTextureRenderer getRenderer() {
        return getRenderer(null, null);
    }

    private void resetCropParams() {
        GLOesTo2DFilter gLOesTo2DFilter = this.mTexOesDrawer;
        if (gLOesTo2DFilter != null) {
            gLOesTo2DFilter.resetCropParams();
        }
        GLDefaultFilter gLDefaultFilter = this.mTex2dDrawer;
        if (gLDefaultFilter != null) {
            gLDefaultFilter.resetCropParams();
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public synchronized void release() {
        super.release();
        mRenderInstance = null;
    }

    private void initFbo() {
        if (this.mFrameBuffer == null) {
            this.mFrameBuffer = new FrameBuffer();
        }
        if (this.mEffectTextureManager == null) {
            this.mEffectTextureManager = new EffectTextureManager(this.mTexType);
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void initGLComponents() {
        if (this.mState == -1) {
            return;
        }
        setupGraphics();
        if (this.mEffectConfig.isOpenSR()) {
            setup2DGraphics();
        }
    }

    private void initTileVideoSurfaceTexture() {
        ITexture texture = getTexture();
        if (texture != null) {
            VideoSurfaceTexture videoSurfaceTexture = new VideoSurfaceTexture(texture, this.mHandler, this);
            videoSurfaceTexture.setEffectOpen(18, 1, null);
            videoSurfaceTexture.setOption(5, this.mTexType);
            videoSurfaceTexture.bindEGLEnv(this.mEGLRuntime);
            texture.decRef();
            this.mTileVideoSurfaceTexture = videoSurfaceTexture;
            return;
        }
        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "tile surface texture init failed");
    }

    private void resetRotationMirrorParams() {
        GLOesTo2DFilter gLOesTo2DFilter = this.mTexOesDrawer;
        if (gLOesTo2DFilter != null) {
            gLOesTo2DFilter.setOption(30, 0);
            this.mTexOesDrawer.setOption(31, 0);
            this.mTexOesDrawer.setOption(29, 0);
            this.mTexOesDrawer.setOption(26, 1);
        }
        GLDefaultFilter gLDefaultFilter = this.mTex2dDrawer;
        if (gLDefaultFilter != null) {
            gLDefaultFilter.setOption(30, 0);
            this.mTex2dDrawer.setOption(31, 0);
            this.mTex2dDrawer.setOption(29, 0);
            this.mTex2dDrawer.setOption(26, 1);
        }
    }

    private void setup2DGraphics() {
        try {
            GLDefaultFilter gLDefaultFilter = this.mTex2dDrawer;
            if (gLDefaultFilter != null) {
                gLDefaultFilter.release();
            }
            GLDefaultFilter gLDefaultFilter2 = (GLDefaultFilter) EffectFactory.createEffect(this.mTexType, 7);
            this.mTex2dDrawer = gLDefaultFilter2;
            if (gLDefaultFilter2 == null) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "create effect failed");
                return;
            }
            gLDefaultFilter2.init(null);
            this.mTex2dDrawer.setParentRender(this);
            GLBlitFilter gLBlitFilter = this.mBlitFilter;
            if (gLBlitFilter != null) {
                gLBlitFilter.release();
            }
            GLBlitFilter gLBlitFilter2 = (GLBlitFilter) EffectFactory.createEffect(this.mTexType, 25);
            this.mBlitFilter = gLBlitFilter2;
            if (gLBlitFilter2 == null) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "create effectblit failed");
            } else {
                gLBlitFilter2.init(null);
                this.mBlitFilter.setParentRender(this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoTextureRenderer", "setup2DGraphics", "java/lang/Exception", ProfileManager.VERSION);
            notifyEGLError(0, e.toString());
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void deinitEffectComponents() {
        this.mBMFDrawer = null;
        for (AbsEffect absEffectRelease = this.mTopEffect.release(); absEffectRelease != null; absEffectRelease = absEffectRelease.release()) {
            this.mEffectConfig.setEffectOpen(absEffectRelease.getIntOption(10005), 0);
        }
        EffectConfig effectConfig = this.mEffectConfig;
        if (effectConfig != null && this.mVqscoreWrapper != null) {
            effectConfig.setEffectOpen(16, 0);
            this.mVqscoreWrapper.release();
        }
        AbsEffect absEffect = this.mMultiRenderTargetFilter;
        if (absEffect != null) {
            absEffect.release();
            this.mMultiRenderTargetFilter = null;
        }
        AbsEffect absEffect2 = this.mAesBoostFilter;
        if (absEffect2 != null) {
            absEffect2.release();
            this.mAesBoostFilter = null;
        }
        GLLut3DFilter gLLut3DFilter = this.mLut3DFilter;
        if (gLLut3DFilter != null) {
            gLLut3DFilter.release();
            this.mLut3DFilter = null;
        }
        AbsEffect absEffect3 = this.mAnimationFilter;
        if (absEffect3 != null) {
            absEffect3.release();
            this.mAnimationFilter = null;
        }
        GLBrightnessBalanceFilter gLBrightnessBalanceFilter = this.mBrightnessBalanceFilter;
        if (gLBrightnessBalanceFilter != null) {
            gLBrightnessBalanceFilter.release();
            this.mBrightnessBalanceFilter = null;
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void deinitGLComponents() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "delete program");
        this.mCurrentDrawer = null;
        PureColorDetector pureColorDetector = this.mPureColorDetector;
        if (pureColorDetector != null) {
            pureColorDetector.release();
            this.mPureColorDetector = null;
        }
        GLOesTo2DFilter gLOesTo2DFilter = this.mTexOesDrawer;
        if (gLOesTo2DFilter != null) {
            gLOesTo2DFilter.release();
            this.mTexOesDrawer = null;
        }
        GLDefaultFilter gLDefaultFilter = this.mTex2dDrawer;
        if (gLDefaultFilter != null) {
            gLDefaultFilter.release();
            this.mTex2dDrawer = null;
        }
        GLBlitFilter gLBlitFilter = this.mBlitFilter;
        if (gLBlitFilter != null) {
            gLBlitFilter.release();
            this.mBlitFilter = null;
        }
        GLBlitOESFliter gLBlitOESFliter = this.mBlitOESFliter;
        if (gLBlitOESFliter != null) {
            gLBlitOESFliter.release();
            this.mBlitOESFliter = null;
        }
        FrameBuffer frameBuffer = this.mFrameBuffer;
        if (frameBuffer != null) {
            frameBuffer.release();
            this.mFrameBuffer = null;
        }
        EffectTextureManager effectTextureManager = this.mEffectTextureManager;
        if (effectTextureManager != null) {
            effectTextureManager.release();
            this.mEffectTextureManager = null;
        }
        AbsEffect absEffect = this.mHardwareBuffer2GLFilter;
        if (absEffect != null) {
            absEffect.release();
            this.mHardwareBuffer2GLFilter = null;
        }
        AbsEffect absEffect2 = this.mHardwareBufferEGLPoolFilter;
        if (absEffect2 != null) {
            absEffect2.release();
            this.mHardwareBufferEGLPoolFilter = null;
        }
    }

    private void setupGraphics() {
        Bundle bundle;
        try {
            GLOesTo2DFilter gLOesTo2DFilter = this.mTexOesDrawer;
            if (gLOesTo2DFilter != null) {
                gLOesTo2DFilter.release();
            }
            GLOesTo2DFilter gLOesTo2DFilter2 = (GLOesTo2DFilter) EffectFactory.createEffect(this.mTexType, 3);
            this.mTexOesDrawer = gLOesTo2DFilter2;
            if (gLOesTo2DFilter2 == null) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "create effect failed");
                return;
            }
            if (this.mTexType != 1 && this.mEGLRuntime != null) {
                bundle = new Bundle();
                bundle.putInt("gl_major_version", this.mEGLRuntime.getGLMajorVersion());
                bundle.putInt("gl_minor_version", this.mEGLRuntime.getGLMinorVersion());
            } else {
                bundle = null;
            }
            this.mTexOesDrawer.init(bundle);
            this.mTexOesDrawer.setParentRender(this);
            GLBlitOESFliter gLBlitOESFliter = this.mBlitOESFliter;
            if (gLBlitOESFliter != null) {
                gLBlitOESFliter.release();
            }
            GLBlitOESFliter gLBlitOESFliter2 = (GLBlitOESFliter) EffectFactory.createEffect(this.mTexType, 26);
            this.mBlitOESFliter = gLBlitOESFliter2;
            if (gLBlitOESFliter2 == null) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "create effectoesblitTo2d failed");
            } else {
                gLBlitOESFliter2.init(bundle);
                this.mBlitOESFliter.setParentRender(this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoTextureRenderer", "setupGraphics", "java/lang/Exception", ProfileManager.VERSION);
            notifyEGLError(0, e.toString());
        }
    }

    private int getConsumerHeight(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEGLRuntime.eglDisplay, eGLSurface, 12374, iArr, 0);
        return iArr[0];
    }

    private int getConsumerWidth(EGLSurface eGLSurface) {
        if (eGLSurface == EGL14.EGL_NO_SURFACE) {
            return -1;
        }
        int[] iArr = new int[1];
        EGL14.eglQuerySurface(this.mEGLRuntime.eglDisplay, eGLSurface, 12375, iArr, 0);
        return iArr[0];
    }

    private boolean updateTexImage(VideoSurfaceTexture videoSurfaceTexture) {
        try {
            try {
                videoSurfaceTexture.lock();
                if (videoSurfaceTexture.isRelease()) {
                    TextureRenderLog.d(this.mTexType, this.LOG_TAG, "surface texture is released not draw");
                }
                videoSurfaceTexture.updateTexImage();
                videoSurfaceTexture.unlock();
                if (videoSurfaceTexture.needDrop()) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoTextureRenderer", "utex2im", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                videoSurfaceTexture.unlock();
                return false;
            }
        } catch (Throwable th) {
            videoSurfaceTexture.unlock();
            throw th;
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public Object getOption(Bundle bundle) {
        GLDefaultFilter gLDefaultFilter;
        AbsEffect effect = getEffect(bundle.getInt("effect_type"));
        if (effect != null) {
            return effect.getOption(bundle);
        }
        if (bundle.getInt("action") != 174 || (gLDefaultFilter = this.mCurrentDrawer) == null) {
            return null;
        }
        return gLDefaultFilter.getStringOption(11003);
    }

    private boolean checkUseOesFormat(AbsEffect absEffect) {
        if (absEffect == null) {
            return false;
        }
        AbsEffect nextEffect = this.mMultiRenderTargetFilter;
        if (nextEffect == null) {
            nextEffect = this.mTopEffect.getNextEffect();
        }
        if (nextEffect != null && nextEffect != absEffect) {
            if (absEffect.getIntOption(10011) >= nextEffect.getIntOption(10011)) {
                if (nextEffect.getIntOption(10004) == 36197) {
                    int intOption = nextEffect.getIntOption(10005);
                    if (reInitIfNeed(intOption, 3553) != 0) {
                        if (intOption == 5) {
                            this.mErrorList.offer(1);
                        } else if (intOption == 1) {
                            this.mErrorList.offer(3);
                        } else {
                            this.mErrorList.offer(6);
                        }
                    }
                }
                if (absEffect.getIntOption(10014) != 1) {
                }
            }
        } else if (absEffect.getIntOption(10014) != 1 && !this.mEffectConfig.getEffectOpen(11)) {
            return true;
        }
        return false;
    }

    private AbsEffect getEffect(int i) {
        AbsEffect absEffect = this.mMultiRenderTargetFilter;
        if (absEffect != null && i == absEffect.getIntOption(10005)) {
            return this.mMultiRenderTargetFilter;
        }
        AbsEffect absEffect2 = this.mAesBoostFilter;
        if (absEffect2 != null && i == absEffect2.getIntOption(10005)) {
            return this.mAesBoostFilter;
        }
        AbsEffect absEffect3 = this.mAnimationFilter;
        if (absEffect3 != null && i == absEffect3.getIntOption(10005)) {
            return this.mAnimationFilter;
        }
        GLBrightnessBalanceFilter gLBrightnessBalanceFilter = this.mBrightnessBalanceFilter;
        if (gLBrightnessBalanceFilter != null && i == gLBrightnessBalanceFilter.getIntOption(10005)) {
            return this.mBrightnessBalanceFilter;
        }
        for (AbsEffect nextEffect = this.mTopEffect.getNextEffect(); nextEffect != null; nextEffect = nextEffect.getNextEffect()) {
            if (nextEffect.getIntOption(10005) == i) {
                return nextEffect;
            }
        }
        return null;
    }

    private boolean hasEffectOpen(VideoSurfaceTexture videoSurfaceTexture) {
        ConcurrentHashMap<Integer, Integer> effectConfigMap = this.mEffectConfig.getEffectConfigMap();
        EffectConfig effectConfig = videoSurfaceTexture.getEffectConfig();
        for (Map.Entry<Integer, Integer> entry : effectConfigMap.entrySet()) {
            if (entry.getKey().intValue() != 11 && entry.getValue().intValue() == 1 && effectConfig.getEffectOpen(entry.getKey().intValue())) {
                return true;
            }
        }
        return false;
    }

    private boolean surfaceTextureUpdateImage(VideoSurfaceTexture videoSurfaceTexture) {
        try {
            if (videoSurfaceTexture == null) {
                TextureRenderLog.d(this.mTexType, this.LOG_TAG, "surface texture is null not draw");
                return false;
            }
            videoSurfaceTexture.lock();
            if (videoSurfaceTexture.isRelease()) {
                TextureRenderLog.d(this.mTexType, this.LOG_TAG, "surface texture is released not draw");
                return false;
            }
            videoSurfaceTexture.updateTexImage();
            videoSurfaceTexture.mFrameReady = false;
            videoSurfaceTexture.unlock();
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoTextureRenderer", "surfaceTextureUpdateImage", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, O.C("surface texture no draw", e.toString()));
            return false;
        } finally {
            videoSurfaceTexture.unlock();
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleSetSurface(Message message) {
        Bundle data = message.getData();
        if (data != null) {
            VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) data.getSerializable("texture");
            if (videoSurfaceTexture != null) {
                if (videoSurfaceTexture.handleSurfaceChange(message)) {
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "texture switch surface & playing");
                }
                Object obj = message.obj;
                if (obj != null) {
                    synchronized (obj) {
                        obj.notify();
                    }
                }
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "set surface done");
                return;
            }
            throw new RuntimeException("update surface but missing texture");
        }
        throw new RuntimeException("update surface but missing bundle?");
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleFrameAvailable(Message message) throws NoSuchMethodException, SecurityException {
        if (message == null) {
            return;
        }
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) message.obj;
        if (videoSurfaceTexture == this.mTileVideoSurfaceTexture) {
            updateTexImage(videoSurfaceTexture);
            return;
        }
        if (videoSurfaceTexture != null && this.mEGLRuntime != null) {
            videoSurfaceTexture.checkGeometry();
        }
        this.mCheckDispatcher.onSurfaceTextureCallbackCalled(videoSurfaceTexture);
        this.mCheckDispatcher.onFrameCome(videoSurfaceTexture);
        boolean zDraw = draw(videoSurfaceTexture, message.arg1);
        frameBufferCallback(message);
        if (zDraw) {
            saveImage(message);
            zDraw = videoSurfaceTexture.render();
        }
        float fElapsedRealtime = SystemClock.elapsedRealtime();
        float floatOption = videoSurfaceTexture.getFloatOption(123);
        int intOption = videoSurfaceTexture.getIntOption(com.xiaomi.camera.sdk.BuildConfig.VERSION_CODE);
        float floatOption2 = videoSurfaceTexture.getFloatOption(122);
        if (zDraw) {
            intOption++;
        }
        if (intOption > 1) {
            floatOption2 += fElapsedRealtime - floatOption;
        }
        videoSurfaceTexture.setOption(com.xiaomi.camera.sdk.BuildConfig.VERSION_CODE, intOption);
        videoSurfaceTexture.setOption(122, floatOption2);
        videoSurfaceTexture.setOption(123, fElapsedRealtime);
        if (floatOption2 > 0.0f && intOption > 0) {
            videoSurfaceTexture.setOption(120, ((intOption - 1) * 1000.0f) / floatOption2);
        }
        if (zDraw) {
            this.mCheckDispatcher.onDrawSucceed(videoSurfaceTexture);
        }
        if (message.arg2 == 1) {
            synchronized (videoSurfaceTexture) {
                videoSurfaceTexture.notify();
            }
        }
    }

    private void frameBufferCallback(Message message) {
        ByteBuffer byteBufferAllocateDirect;
        int i;
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) message.obj;
        Bundle frameCallbackBundle = videoSurfaceTexture.getFrameCallbackBundle();
        if (frameCallbackBundle != null) {
            VideoSurface.FrameRenderCallback frameRenderCallback = (VideoSurface.FrameRenderCallback) frameCallbackBundle.getSerializable("callback");
            int i2 = this.mOutTexWidth;
            int i3 = this.mOutTexHeight;
            int i4 = frameCallbackBundle.getInt("buffer_type");
            try {
                if (i4 == 2) {
                    int i5 = i2 * i3 * 4;
                    if (frameCallbackBundle.getBoolean("reuse_buffer")) {
                        ByteBuffer byteBuffer = this.mFrameCallbackBufffer;
                        if (byteBuffer == null || byteBuffer.capacity() < i5) {
                            this.mFrameCallbackBufffer = ByteBuffer.allocateDirect(i5);
                        }
                        byteBufferAllocateDirect = this.mFrameCallbackBufffer;
                    } else {
                        byteBufferAllocateDirect = ByteBuffer.allocateDirect(i5);
                    }
                    byteBufferAllocateDirect.rewind();
                    byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                    GLES20.glFinish();
                    FrameBuffer frameBuffer = this.mFrameBuffer;
                    if (frameBuffer != null && (i = this.mFinalTexId) != -1) {
                        frameBuffer.bindTexture2D(i);
                    }
                    GLES20.glReadPixels(0, 0, i2, i3, 6408, 5121, byteBufferAllocateDirect);
                    FrameBuffer frameBuffer2 = this.mFrameBuffer;
                    if (frameBuffer2 != null) {
                        frameBuffer2.unbindTexture2D();
                    }
                    int iCheckGLError = TexGLUtils.checkGLError(this.mTexType, "handleFrameCallback");
                    if (iCheckGLError != 0) {
                        videoSurfaceTexture.notifyError(iCheckGLError, 0, "handleFrameCallback");
                    }
                    byteBufferAllocateDirect.rewind();
                    int i6 = i2 * 4;
                    byte[] bArr = new byte[i6];
                    for (int i7 = 0; i7 < i3 / 2; i7++) {
                        byteBufferAllocateDirect.get(bArr);
                        System.arraycopy(byteBufferAllocateDirect.array(), byteBufferAllocateDirect.limit() - byteBufferAllocateDirect.position(), byteBufferAllocateDirect.array(), byteBufferAllocateDirect.position() - i6, i6);
                        System.arraycopy(bArr, 0, byteBufferAllocateDirect.array(), byteBufferAllocateDirect.limit() - byteBufferAllocateDirect.position(), i6);
                    }
                    byteBufferAllocateDirect.rewind();
                    frameRenderCallback.onBytebufferCallbck(2, byteBufferAllocateDirect, i2, i3, System.currentTimeMillis());
                    return;
                }
                if (i4 == 1) {
                    frameRenderCallback.onTextureCallback(6408, 2, this.mFinalTexId, this.mEGLRuntime.eglContext, i2, i3, System.currentTimeMillis());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoTextureRenderer", "frameBufferCallback", "java/lang/Exception", ProfileManager.VERSION);
                int i8 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("frame callback failed ");
                sb.append(e.getMessage());
                TextureRenderLog.e(i8, str, StringBuilderCache.release(sb));
                if (i4 == 2) {
                    frameRenderCallback.onBytebufferCallbck(-1, null, -1, -1, System.currentTimeMillis());
                } else {
                    frameRenderCallback.onTextureCallback(-1, -1, -1, null, -1, -1, System.currentTimeMillis());
                }
            }
        }
    }

    private void saveImage(Message message) {
        int iRound;
        int iRound2;
        int iRound3;
        int iRound4;
        ByteBuffer byteBufferAllocateDirect;
        GLDefaultFilter gLDefaultFilter;
        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) message.obj;
        Bundle data = message.getData();
        VideoSurface.SaveFrameCallback saveFrameCallback = (VideoSurface.SaveFrameCallback) data.getSerializable("callback");
        if (saveFrameCallback != null) {
            try {
                int viewportWidth = videoSurfaceTexture.getViewportWidth();
                int viewportHeight = videoSurfaceTexture.getViewportHeight();
                if (data.getBoolean("origin_video", false) && (gLDefaultFilter = this.mCurrentDrawer) != null) {
                    iRound = gLDefaultFilter.getIntOption(20003);
                    iRound2 = this.mCurrentDrawer.getIntOption(20004);
                    iRound3 = this.mCurrentDrawer.getIntOption(20001);
                    iRound4 = this.mCurrentDrawer.getIntOption(20002);
                } else {
                    iRound = 0;
                    iRound2 = 0;
                    iRound3 = viewportWidth;
                    iRound4 = viewportHeight;
                }
                float f = data.getFloat("width", -1.0f);
                if (f > 0.0f) {
                    float f2 = viewportWidth;
                    iRound3 = Math.round(f * f2);
                    float f3 = viewportHeight;
                    iRound4 = Math.round(data.getFloat("height") * f3);
                    iRound = Math.round(data.getFloat("x") * f2);
                    iRound2 = Math.round(data.getFloat("y") * f3);
                }
                int i = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("async saveframe = ");
                sb.append(iRound3);
                sb.append(", ");
                sb.append(iRound4);
                sb.append(" viewW:");
                sb.append(viewportWidth);
                sb.append(" viewH:");
                sb.append(viewportHeight);
                TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                int i2 = iRound3 * iRound4 * 4;
                if (data.getBoolean("reuse_buffer")) {
                    ByteBuffer byteBuffer = this.mSaveFrameBuffer;
                    if (byteBuffer == null || byteBuffer.capacity() < i2) {
                        this.mSaveFrameBuffer = ByteBuffer.allocateDirect(i2);
                    }
                    byteBufferAllocateDirect = this.mSaveFrameBuffer;
                } else {
                    byteBufferAllocateDirect = ByteBuffer.allocateDirect(i2);
                }
                byteBufferAllocateDirect.rewind();
                byteBufferAllocateDirect.order(ByteOrder.LITTLE_ENDIAN);
                GLES20.glFinish();
                GLES20.glReadPixels(iRound, iRound2, iRound3, iRound4, 6408, 5121, byteBufferAllocateDirect);
                int iCheckGLError = TexGLUtils.checkGLError(this.mTexType, "handleSaveFrame");
                if (iCheckGLError != 0) {
                    videoSurfaceTexture.notifyError(iCheckGLError, 0, "handleSaveFrame");
                }
                byteBufferAllocateDirect.rewind();
                int i3 = iRound3 * 4;
                byte[] bArr = new byte[i3];
                for (int i4 = 0; i4 < iRound4 / 2; i4++) {
                    byteBufferAllocateDirect.get(bArr);
                    System.arraycopy(byteBufferAllocateDirect.array(), byteBufferAllocateDirect.limit() - byteBufferAllocateDirect.position(), byteBufferAllocateDirect.array(), byteBufferAllocateDirect.position() - i3, i3);
                    System.arraycopy(bArr, 0, byteBufferAllocateDirect.array(), byteBufferAllocateDirect.limit() - byteBufferAllocateDirect.position(), i3);
                }
                byteBufferAllocateDirect.rewind();
                saveFrameCallback.onFrame(byteBufferAllocateDirect, iRound3, iRound4);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoTextureRenderer", "saveImage", "java/lang/Exception", ProfileManager.VERSION);
                int i5 = this.mTexType;
                String str2 = this.LOG_TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("save frame failed ");
                sb2.append(e.getMessage());
                TextureRenderLog.e(i5, str2, StringBuilderCache.release(sb2));
                saveFrameCallback.onFrame(null, 0, 0);
            }
        }
    }

    @Override // com.ss.texturerender.TextureRenderer
    public void handleGLThreadMessage(Message message) throws NoSuchMethodException, SecurityException {
        Surface surface;
        int i = message.what;
        if (i != 12) {
            if (i != 25) {
                if (i != 26) {
                    switch (i) {
                        case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                            _setValueToElement(message.arg1, message.arg2);
                            break;
                        case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                            Bundle data = message.getData();
                            if (data != null) {
                                _setValueToElement(message.arg1, data.getFloat("float_value"));
                                break;
                            }
                            break;
                        case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                            break;
                        default:
                            switch (i) {
                                case 40:
                                    resetCropParams();
                                    break;
                                case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                                    this.mTopEffect.setOption(message.arg1, message.obj);
                                    break;
                                case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                                    resetRotationMirrorParams();
                                    break;
                                case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                                    SurfaceTexture surfaceTexture = (SurfaceTexture) message.obj;
                                    EGLRuntime eGLRuntime = this.mEGLRuntime;
                                    if (eGLRuntime != null && eGLRuntime.eglContext != EGL14.EGL_NO_CONTEXT && eGLRuntime.eglDisplay != EGL14.EGL_NO_DISPLAY && surfaceTexture != null) {
                                        try {
                                            try {
                                                surfaceTexture.releaseTexImage();
                                                break;
                                            } catch (Exception e) {
                                                CatcherTrace.reportThrowable(e, "c.s.texturerender.VideoTextureRenderer", "handleGLThreadMessage", "java/lang/Exception", ProfileManager.VERSION);
                                                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "releseTexImage" + e.toString());
                                                return;
                                            }
                                        } catch (Throwable unused) {
                                            return;
                                        }
                                    }
                                    break;
                                case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                                    Bundle data2 = message.getData();
                                    if (data2 != null && (surface = (Surface) data2.getParcelable("surface")) != null) {
                                        VideoSurfaceTexture videoSurfaceTexture = (VideoSurfaceTexture) data2.getSerializable("texture");
                                        videoSurfaceTexture.releaseExtraSurface(surface);
                                        videoSurfaceTexture.updateSurface(surface);
                                        break;
                                    }
                                    break;
                            }
                    }
                    return;
                }
                VideoSurfaceTexture videoSurfaceTexture2 = (VideoSurfaceTexture) message.obj;
                if (videoSurfaceTexture2 != null) {
                    videoSurfaceTexture2.handleUpdateVideoState(message.arg1);
                }
                this.mTopEffect.setOption(1, message.arg1);
                return;
            }
            Bundle data3 = message.getData();
            Surface surface2 = (Surface) data3.getParcelable("surface");
            VideoSurfaceTexture videoSurfaceTexture3 = (VideoSurfaceTexture) data3.getSerializable("texture");
            int i2 = message.arg1;
            if (i2 == 1) {
                videoSurfaceTexture3.initExtraSurface(surface2);
                return;
            } else if (i2 == 2) {
                videoSurfaceTexture3.releaseExtraSurface(surface2);
                return;
            } else {
                if (i2 != 3) {
                    return;
                }
                videoSurfaceTexture3.releaseAllExtraSurface();
                return;
            }
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "setEffect bundle:" + message.getData() + " surfacetexture:" + message.obj);
        setEffect(message.getData(), (VideoSurfaceTexture) message.obj);
    }

    private void _setValueToElement(int i, int i2) {
        this.mTopEffect.setOption(i, i2);
    }

    private void _setValueToElement(int i, float f) {
        int i2 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("_setValueToElement key:");
        sb.append(i);
        sb.append(", value:");
        sb.append(f);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        this.mTopEffect.setOption(i, f);
    }

    public static synchronized VideoTextureRenderer getRenderer(EGLContext eGLContext, EGLConfig eGLConfig) {
        if (mRenderInstance == null) {
            mRenderInstance = new VideoTextureRenderer(new EffectConfig(0), 0, eGLContext, eGLConfig);
        }
        VideoTextureRenderer videoTextureRenderer = mRenderInstance;
        if (videoTextureRenderer != null && videoTextureRenderer.mState == -1) {
            return null;
        }
        return mRenderInstance;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    private boolean checkDirectRenderToScreen(AbsEffect absEffect, VideoSurfaceTexture videoSurfaceTexture) {
        boolean z;
        ?? r2 = 0;
        if (absEffect == 0) {
            return false;
        }
        HashMap<Surface, EGLSurface> extraRealSurfaces = videoSurfaceTexture.getExtraRealSurfaces();
        if (extraRealSurfaces != null && !extraRealSurfaces.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (videoSurfaceTexture.mRotationType != 0 || videoSurfaceTexture.mIsMirrorHorizontal != 0 || videoSurfaceTexture.mIsMirrorVertical != 0 || videoSurfaceTexture.getCropParamsBundle(false, null) != null) {
            z = false;
        }
        if (absEffect.getNextEffect() != null) {
            z = false;
        }
        if (this.mAnimationFilter == null || videoSurfaceTexture.getEffectConfig() == null || !videoSurfaceTexture.getEffectConfig().getEffectOpen(29)) {
            r2 = z;
        }
        absEffect.setOption(10015, (int) r2);
        return r2;
    }

    private int reInitIfNeed(int i, int i2) {
        AbsEffect effect = getEffect(i);
        if (effect != null && effect.getIntOption(10004) != i2) {
            Bundle initBundle = effect.getInitBundle();
            if (initBundle != null) {
                initBundle.putInt("texture_type", i2);
                initBundle.putInt("reinit_effect_for_textarget_change", 1);
            }
            int iInit = effect.init(initBundle);
            int i3 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reInit, effectType:");
            sb.append(i);
            sb.append(",texTarget:");
            sb.append(TexGLUtils.texTargetToString(i2));
            TextureRenderLog.i(i3, str, StringBuilderCache.release(sb));
            if (iInit != 0) {
                effect.release();
                return iInit;
            }
            return 0;
        }
        return 0;
    }

    private void setEffect(Bundle bundle, VideoSurfaceTexture videoSurfaceTexture) throws NoSuchMethodException, SecurityException {
        if (bundle == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "set effect but missing bundle?");
            return;
        }
        int i = bundle.getInt("action");
        if (i != 21) {
            if (i != 32) {
                if (i != 151) {
                    if (i != 177) {
                        AbsEffect effect = getEffect(bundle.getInt("effect_type"));
                        if (effect != null) {
                            effect.setOption(bundle);
                            return;
                        }
                        return;
                    }
                    if (this.mPureColorDetector == null) {
                        this.mPureColorDetector = new PureColorDetector(this.mTexType);
                    }
                    this.mPureColorDetector.setParentRender(this);
                    this.mPureColorDetector.init(bundle);
                    return;
                }
                BMFVQScoreWrapper bMFVQScoreWrapper = this.mVqscoreWrapper;
                if (bMFVQScoreWrapper == null) {
                    return;
                }
                bMFVQScoreWrapper.init(bundle);
                return;
            }
            releaseEffect(bundle, videoSurfaceTexture);
            return;
        }
        initEffect(bundle, videoSurfaceTexture);
    }

    private boolean switchContextToMainSurface(VideoSurfaceTexture videoSurfaceTexture, Boolean bool) {
        if (!videoSurfaceTexture.isCurrentObject()) {
            if (videoSurfaceTexture.isMakeCurrent()) {
                int i = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not active texture but already make current : ");
                sb.append(videoSurfaceTexture);
                TextureRenderLog.d(i, str, StringBuilderCache.release(sb));
                videoSurfaceTexture.makeCurrent();
                TextureRenderLog.d(this.mTexType, this.LOG_TAG, "texture switch surface & playing ");
                return true;
            }
            int i2 = this.mTexType;
            String str2 = this.LOG_TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("tex: ");
            sb2.append(videoSurfaceTexture);
            sb2.append(" not current object id ");
            sb2.append(videoSurfaceTexture.getOjbectId());
            TextureRenderLog.e(i2, str2, StringBuilderCache.release(sb2));
            videoSurfaceTexture.effectChainEnd();
            return false;
        }
        if (!bool.booleanValue()) {
            return true;
        }
        videoSurfaceTexture.makeCurrent();
        return true;
    }

    public VideoTextureRenderer(EffectConfig effectConfig, int i) {
        super(effectConfig, i);
        this.mErrorList = new LinkedList();
        this.mSaveFrameBuffer = null;
        this.mFrameCallbackBufffer = null;
        this.mOutTexWidth = -1;
        this.mOutTexHeight = -1;
        this.mFinalTexId = -1;
        this.mTileVideoSurfaceTexture = null;
        this.mVqscoreWrapper = null;
        this.mTopEffect = new EmptyEffect(i);
    }

    private void releaseEffect(Bundle bundle, VideoSurfaceTexture videoSurfaceTexture) {
        if (bundle == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "releaseEffect bundle null");
            return;
        }
        int i = bundle.getInt("effect_type");
        if (i == 31) {
            if (videoSurfaceTexture != null) {
                for (AbsEffect nextEffect = this.mTopEffect.getNextEffect(); nextEffect != null; nextEffect = nextEffect.getNextEffect()) {
                    videoSurfaceTexture.setOption(19, nextEffect.getIntOption(10005), 0);
                }
            }
            deinitEffectComponents();
        } else {
            if (i == 28) {
                AbsEffect absEffect = this.mAesBoostFilter;
                if (absEffect != null) {
                    absEffect.release();
                    this.mAesBoostFilter = null;
                }
                GLLut3DFilter gLLut3DFilter = this.mLut3DFilter;
                if (gLLut3DFilter != null) {
                    gLLut3DFilter.release();
                    this.mLut3DFilter = null;
                }
            } else if (i == 29) {
                AbsEffect absEffect2 = this.mAnimationFilter;
                if (absEffect2 != null) {
                    absEffect2.release();
                    this.mAnimationFilter = null;
                }
            } else if (i == 30) {
                GLBrightnessBalanceFilter gLBrightnessBalanceFilter = this.mBrightnessBalanceFilter;
                if (gLBrightnessBalanceFilter != null) {
                    gLBrightnessBalanceFilter.release();
                    this.mBrightnessBalanceFilter = null;
                }
            } else {
                AbsEffect effect = getEffect(i);
                if (effect != null) {
                    effect.release();
                }
            }
            this.mEffectConfig.setEffectOpen(i, 0);
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.setOption(19, i, 0);
            }
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "releaseEffect type:" + i + " chain:" + this.mTopEffect);
    }

    private EffectTexture processEffectTexture(VideoSurfaceTexture videoSurfaceTexture, EffectTexture effectTexture) {
        videoSurfaceTexture.effectChainBegin();
        EffectConfig effectConfig = videoSurfaceTexture.getEffectConfig();
        EffectTexture effectTextureProcess = effectTexture;
        for (AbsEffect nextEffect = this.mTopEffect.getNextEffect(); nextEffect != null && effectTextureProcess != null; nextEffect = nextEffect.getNextEffect()) {
            int intOption = nextEffect.getIntOption(10005);
            if (effectConfig.getEffectOpen(intOption)) {
                if (effectTextureProcess.getTexTarget() == 36197 && nextEffect.getIntOption(10004) == 3553 && !effectConfig.getEffectOpen(18)) {
                    if (this.mTexType == 1) {
                        this.mTexOesDrawer.resetCropParams();
                    }
                    this.mTexOesDrawer.setSurfaceTexture(videoSurfaceTexture);
                    if (DeviceManager.isVRDevice()) {
                        EffectTexture.FilterType filterType = EffectTexture.FilterType.NEAREST;
                        effectTexture.switchFilterType(filterType, filterType);
                    }
                    if (this.mFrameBuffer == null) {
                        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init fbo before oesTo2d process");
                        initFbo();
                    }
                    if (effectTextureProcess.getRect() != null) {
                        this.mTexOesDrawer.setOption(10017, 1);
                    }
                    effectTextureProcess = this.mTexOesDrawer.process(effectTextureProcess, this.mFrameBuffer);
                    this.mTexOesDrawer.setOption(10017, 0);
                    if (DeviceManager.isVRDevice()) {
                        EffectTexture.FilterType filterType2 = EffectTexture.FilterType.LINEAR;
                        effectTexture.switchFilterType(filterType2, filterType2);
                    }
                }
                if (videoSurfaceTexture.getLastComeFrameType() == 4 && effectTextureProcess.getTexTarget() == 3553 && nextEffect.getIntOption(10004) == 36197 && reInitIfNeed(intOption, 3553) != 0) {
                    if (intOption == 5) {
                        this.mErrorList.offer(1);
                    } else if (intOption == 1) {
                        this.mErrorList.offer(3);
                    } else {
                        this.mErrorList.offer(6);
                    }
                }
                nextEffect.setSurfaceTexture(videoSurfaceTexture);
                if (effectTextureProcess.getRect() != null) {
                    if (nextEffect.getIntOption(10016) == 1) {
                        nextEffect.setOption(10017, 1);
                    } else {
                        if (effectTextureProcess.getTexTarget() != 36197) {
                            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "unable to process clip before effect process");
                            return effectTextureProcess;
                        }
                        if (this.mFrameBuffer == null) {
                            int i = this.mTexType;
                            String str = this.LOG_TAG;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("init fbo before clip process, filter:");
                            sb.append(intOption);
                            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                            initFbo();
                        }
                        this.mTexOesDrawer.setSurfaceTexture(videoSurfaceTexture);
                        this.mTexOesDrawer.setOption(10017, 1);
                        effectTextureProcess = this.mTexOesDrawer.process(effectTextureProcess, this.mFrameBuffer);
                        this.mTexOesDrawer.setOption(10017, 0);
                        if (nextEffect.getIntOption(10004) == 36197 && reInitIfNeed(intOption, 3553) != 0) {
                            if (intOption == 5) {
                                this.mErrorList.offer(1);
                            } else if (intOption == 1) {
                                this.mErrorList.offer(3);
                            } else {
                                this.mErrorList.offer(6);
                            }
                        }
                    }
                } else {
                    nextEffect.setOption(10017, 0);
                }
                if (nextEffect.getIntOption(10005) == 18) {
                    nextEffect.setOption(10006, videoSurfaceTexture.getViewportWidth());
                    nextEffect.setOption(10007, videoSurfaceTexture.getViewportHeight());
                }
                if (videoSurfaceTexture.getExtraVideoSurfaceTexture() != null) {
                    VideoSurfaceTexture extraVideoSurfaceTexture = videoSurfaceTexture.getExtraVideoSurfaceTexture();
                    effectTextureProcess.setExtraEffectTexture(new EffectTexture[]{new EffectTexture((EffectTextureManager) null, extraVideoSurfaceTexture.getTexId().lock(), extraVideoSurfaceTexture.getTexWidth(), extraVideoSurfaceTexture.getTexHeight(), 36197, (Bundle) null)});
                    extraVideoSurfaceTexture.getTexId().unlock();
                }
                if (!DeviceManager.isVRDevice() && checkDirectRenderToScreen(nextEffect, videoSurfaceTexture)) {
                    switchContextToMainSurface(videoSurfaceTexture, Boolean.FALSE);
                }
                effectTextureProcess = nextEffect.process(effectTextureProcess, this.mFrameBuffer);
            } else {
                videoSurfaceTexture.setOption(19, intOption, 0);
            }
        }
        videoSurfaceTexture.effectChainEnd();
        return effectTextureProcess;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01d2 A[PHI: r3
      0x01d2: PHI (r3v4 com.ss.texturerender.effect.EffectTexture) = 
      (r3v3 com.ss.texturerender.effect.EffectTexture)
      (r3v3 com.ss.texturerender.effect.EffectTexture)
      (r3v13 com.ss.texturerender.effect.EffectTexture)
     binds: [B:62:0x015c, B:64:0x0168, B:71:0x018f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean draw(com.ss.texturerender.VideoSurfaceTexture r21, int r22) throws java.lang.NoSuchMethodException, java.lang.SecurityException {
        /*
            Method dump skipped, instructions count: 803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoTextureRenderer.draw(com.ss.texturerender.VideoSurfaceTexture, int):boolean");
    }

    private int initEffect(Bundle bundle, VideoSurfaceTexture videoSurfaceTexture) throws NoSuchMethodException, SecurityException {
        AbsEffect effect;
        int iInit;
        int gLMajorVersion;
        int i = bundle.getInt("effect_type");
        int i2 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initeffect:");
        sb.append(i);
        TextureRenderLog.d(i2, str, StringBuilderCache.release(sb));
        int i3 = 36197;
        int i4 = 3;
        if (i != 1 && i != 5) {
            if (i != 11) {
                if (i != 16) {
                    switch (i) {
                        case 28:
                            EGLRuntime eGLRuntime = this.mEGLRuntime;
                            if (eGLRuntime != null) {
                                gLMajorVersion = eGLRuntime.getGLMajorVersion();
                                if (gLMajorVersion >= 3) {
                                    if (videoSurfaceTexture == null) {
                                        int i5 = this.mTexType;
                                        String str2 = this.LOG_TAG;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("invalid surface texture ");
                                        sb2.append(i);
                                        TextureRenderLog.e(i5, str2, StringBuilderCache.release(sb2));
                                        break;
                                    } else {
                                        effect = this.mAesBoostFilter;
                                        if (effect == null) {
                                            effect = EffectFactory.createEffect(this.mTexType, i);
                                            if (effect == null) {
                                                int i6 = this.mTexType;
                                                String str3 = this.LOG_TAG;
                                                StringBuilder sb3 = StringBuilderCache.get();
                                                sb3.append("create effect failed ");
                                                sb3.append(i);
                                                TextureRenderLog.e(i6, str3, StringBuilderCache.release(sb3));
                                                break;
                                            } else {
                                                this.mAesBoostFilter = effect;
                                            }
                                        }
                                        effect.setSurfaceTexture(videoSurfaceTexture);
                                        effect.setParentRender(this);
                                        if (effect.init(bundle) != 0) {
                                            int i7 = this.mTexType;
                                            String str4 = this.LOG_TAG;
                                            StringBuilder sb4 = StringBuilderCache.get();
                                            sb4.append("init effect failed ");
                                            sb4.append(i);
                                            TextureRenderLog.e(i7, str4, StringBuilderCache.release(sb4));
                                            effect.release();
                                            this.mAesBoostFilter = null;
                                            break;
                                        }
                                        iInit = 0;
                                        break;
                                    }
                                }
                            } else {
                                gLMajorVersion = 2;
                            }
                            int i8 = this.mTexType;
                            String str5 = this.LOG_TAG;
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("unsupported ");
                            sb5.append(i);
                            sb5.append(" gl version = ");
                            sb5.append(gLMajorVersion);
                            TextureRenderLog.e(i8, str5, StringBuilderCache.release(sb5));
                            break;
                        case 29:
                            effect = this.mAnimationFilter;
                            if (effect == null) {
                                effect = EffectFactory.createEffect(this.mTexType, i);
                                if (effect == null) {
                                    int i9 = this.mTexType;
                                    String str6 = this.LOG_TAG;
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("create effect failed ");
                                    sb6.append(i);
                                    TextureRenderLog.e(i9, str6, StringBuilderCache.release(sb6));
                                    break;
                                } else {
                                    this.mAnimationFilter = effect;
                                    effect.setSurfaceTexture(videoSurfaceTexture);
                                    effect.setParentRender(this);
                                    if (effect.init(bundle) != 0) {
                                        int i10 = this.mTexType;
                                        String str7 = this.LOG_TAG;
                                        StringBuilder sb7 = StringBuilderCache.get();
                                        sb7.append("init effect failed ");
                                        sb7.append(i);
                                        TextureRenderLog.e(i10, str7, StringBuilderCache.release(sb7));
                                        effect.release();
                                        this.mBrightnessBalanceFilter = null;
                                        break;
                                    }
                                }
                            } else {
                                effect.setSurfaceTexture(videoSurfaceTexture);
                                effect.setParentRender(this);
                                effect.setOption(bundle);
                            }
                            iInit = 0;
                            break;
                        case 30:
                            effect = this.mBrightnessBalanceFilter;
                            if (effect == null) {
                                effect = EffectFactory.createEffect(this.mTexType, i);
                                if (effect == null) {
                                    int i11 = this.mTexType;
                                    String str8 = this.LOG_TAG;
                                    StringBuilder sb8 = StringBuilderCache.get();
                                    sb8.append("create effect failed ");
                                    sb8.append(i);
                                    TextureRenderLog.e(i11, str8, StringBuilderCache.release(sb8));
                                    break;
                                } else {
                                    this.mBrightnessBalanceFilter = (GLBrightnessBalanceFilter) effect;
                                }
                            }
                            effect.setSurfaceTexture(videoSurfaceTexture);
                            effect.setParentRender(this);
                            if (effect.init(bundle) != 0) {
                                int i12 = this.mTexType;
                                String str9 = this.LOG_TAG;
                                StringBuilder sb9 = StringBuilderCache.get();
                                sb9.append("init effect failed ");
                                sb9.append(i);
                                TextureRenderLog.e(i12, str9, StringBuilderCache.release(sb9));
                                effect.release();
                                this.mBrightnessBalanceFilter = null;
                                break;
                            }
                            iInit = 0;
                            break;
                        default:
                            effect = getEffect(i);
                            if (effect == null) {
                                effect = EffectFactory.createEffect(this.mTexType, i);
                            }
                            if (effect == null) {
                                int i13 = this.mTexType;
                                String str10 = this.LOG_TAG;
                                StringBuilder sb10 = StringBuilderCache.get();
                                sb10.append("create effect fail");
                                sb10.append(i);
                                TextureRenderLog.d(i13, str10, StringBuilderCache.release(sb10));
                                break;
                            } else {
                                effect.setSurfaceTexture(videoSurfaceTexture);
                                effect.setParentRender(this);
                                if (!checkUseOesFormat(effect)) {
                                    i3 = 3553;
                                }
                                bundle.putInt("texture_type", i3);
                                iInit = effect.init(bundle);
                                if (i == 22) {
                                    this.mMultiRenderTargetFilter = effect;
                                    break;
                                }
                            }
                            break;
                    }
                    return -1;
                }
                if (this.mVqscoreWrapper == null) {
                    BMFVQScoreWrapper bMFVQScoreWrapper = (BMFVQScoreWrapper) EffectFactory.createEffect(this.mTexType, i);
                    this.mVqscoreWrapper = bMFVQScoreWrapper;
                    if (bMFVQScoreWrapper != null) {
                        bMFVQScoreWrapper.setSurfaceTexture(videoSurfaceTexture);
                        this.mVqscoreWrapper.setParentRender(this);
                        this.mVqscoreWrapper.downloadModel(bundle);
                    }
                }
                return 0;
            }
            if (this.mTex2dDrawer == null) {
                return -1;
            }
            this.mTexOesDrawer.setOption(bundle);
            initFbo();
            checkUseOesFormat(this.mTexOesDrawer);
            this.mEffectConfig.setEffectOpen(i, 1);
            if (videoSurfaceTexture != null && bundle.containsKey("use_effect")) {
                videoSurfaceTexture.setEffectOpen(i, bundle.getInt("use_effect"), bundle);
            }
            return 0;
        }
        this.mBMFDrawer = null;
        effect = getEffect(i);
        if (effect == null && (effect = EffectFactory.createEffect(this.mTexType, i)) == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "create effect failed");
            return -1;
        }
        if (checkUseOesFormat(effect) && !DeviceManager.isVRDevice()) {
            bundle.putInt("texture_type", 36197);
        } else {
            initFbo();
            bundle.putInt("texture_type", 3553);
        }
        effect.setSurfaceTexture(videoSurfaceTexture);
        effect.setShareEGLShareConfig(this.mEGLRuntime.eglConfig);
        effect.setEGLShareContext(this.mEGLRuntime.eglContext);
        iInit = effect.init(bundle);
        if (iInit < 0) {
            effect.release();
            Queue<Integer> queue = this.mErrorList;
            if (i == 5) {
                i4 = 1;
            }
            queue.offer(Integer.valueOf(i4));
            int i14 = this.mTexType;
            String str11 = this.LOG_TAG;
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("initEffect chain:");
            sb11.append(this.mTopEffect.toString());
            TextureRenderLog.i(i14, str11, StringBuilderCache.release(sb11));
            return iInit;
        }
        if (bundle.getBoolean("enable_direct_draw")) {
            int i15 = this.mTexType;
            String str12 = this.LOG_TAG;
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("setup bmf drawer, effect type: ");
            sb12.append(i);
            TextureRenderLog.i(i15, str12, StringBuilderCache.release(sb12));
            this.mBMFDrawer = effect;
        }
        int i16 = this.mTexType;
        String str13 = this.LOG_TAG;
        StringBuilder sb13 = StringBuilderCache.get();
        sb13.append("initeffect successful:");
        sb13.append(i);
        TextureRenderLog.i(i16, str13, StringBuilderCache.release(sb13));
        this.mEffectConfig.setEffectOpen(i, 1);
        if (this.mTex2dDrawer == null) {
            setup2DGraphics();
        }
        if (bundle.containsKey("effect_order")) {
            effect.setOption(10011, bundle.getInt("effect_order"));
        }
        if (getEffect(i) == null) {
            this.mTopEffect.insertEffect(effect);
        }
        if (i != 1 && i != 5) {
            initFbo();
        }
        if (videoSurfaceTexture != null && bundle.containsKey("use_effect")) {
            videoSurfaceTexture.setEffectOpen(i, bundle.getInt("use_effect"), bundle);
        }
        int i142 = this.mTexType;
        String str112 = this.LOG_TAG;
        StringBuilder sb112 = StringBuilderCache.get();
        sb112.append("initEffect chain:");
        sb112.append(this.mTopEffect.toString());
        TextureRenderLog.i(i142, str112, StringBuilderCache.release(sb112));
        return iInit;
    }

    public VideoTextureRenderer(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig) {
        super(effectConfig, i, eGLContext, eGLConfig, false);
        this.mErrorList = new LinkedList();
        this.mSaveFrameBuffer = null;
        this.mFrameCallbackBufffer = null;
        this.mOutTexWidth = -1;
        this.mOutTexHeight = -1;
        this.mFinalTexId = -1;
        this.mTileVideoSurfaceTexture = null;
        this.mVqscoreWrapper = null;
        if (effectConfig.isOpenTile()) {
            initTileVideoSurfaceTexture();
        }
        this.mTopEffect = new EmptyEffect(i);
    }

    public VideoTextureRenderer(EffectConfig effectConfig, int i, EGLContext eGLContext, EGLConfig eGLConfig, boolean z) {
        super(effectConfig, i, eGLContext, eGLConfig, z);
        this.mErrorList = new LinkedList();
        this.mSaveFrameBuffer = null;
        this.mFrameCallbackBufffer = null;
        this.mOutTexWidth = -1;
        this.mOutTexHeight = -1;
        this.mFinalTexId = -1;
        this.mTileVideoSurfaceTexture = null;
        this.mVqscoreWrapper = null;
        if (effectConfig.isOpenTile()) {
            initTileVideoSurfaceTexture();
        }
        this.mTopEffect = new EmptyEffect(i);
    }

    private EffectTexture drawWidthBmf(EffectTexture effectTexture, VideoSurfaceTexture videoSurfaceTexture, int i, int i2, boolean z, Surface surface) {
        this.mBMFDrawer.setSurfaceTexture(videoSurfaceTexture);
        this.mBMFDrawer.setOption(26, videoSurfaceTexture.mLayoutMode);
        this.mBMFDrawer.setOption(27, videoSurfaceTexture.mLayoutRatio);
        int iEffectType = this.mBMFDrawer.effectType();
        if (iEffectType == 5) {
            return ((VideoOCLSREffect) this.mBMFDrawer).directDraw(effectTexture);
        }
        if (iEffectType == 1) {
            return ((AdaptiveSharpenEffect) this.mBMFDrawer).directDraw(effectTexture);
        }
        int i3 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DirectDraw invalid effect type: ");
        sb.append(iEffectType);
        TextureRenderLog.e(i3, str, StringBuilderCache.release(sb));
        return effectTexture;
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0210  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int drawToSurface(com.ss.texturerender.effect.EffectTexture r23, com.ss.texturerender.VideoSurfaceTexture r24, int r25, int r26, boolean r27, android.view.Surface r28) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.VideoTextureRenderer.drawToSurface(com.ss.texturerender.effect.EffectTexture, com.ss.texturerender.VideoSurfaceTexture, int, int, boolean, android.view.Surface):int");
    }
}
