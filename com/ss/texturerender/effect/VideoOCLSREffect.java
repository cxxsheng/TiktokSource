package com.ss.texturerender.effect;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.texturerender.DeviceManager;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoOCLSRBaseWrapper;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.base.EGLRuntime;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.ref.WeakReference;

/* loaded from: classes47.dex */
public class VideoOCLSREffect extends AbsEffect {
    public static int useShareEglContextAsyncInitSRStatusInitFail = -3;
    public static int useShareEglContextAsyncInitSRStatusInitSuccess = 0;
    public static int useShareEglContextAsyncInitSRStatusIniting = -2;
    public static int useShareEglContextAsyncInitSRStatusUnknow = -1;
    public EGLRuntime eglRuntime;
    public boolean mAsyncInit;
    public int mBackend;
    public int mDisableReInit;
    public boolean mEnableBmf;
    public boolean mEnableDirectDraw;
    public boolean mIsMaliSync;
    public float mLayoutAspectRatio;
    public int mLayoutMode;
    public String mLibPath;
    public int mMaxHeight;
    public int mMaxWidth;
    public boolean mNeedDirectDraw;
    public VideoOCLSRBaseWrapper mOclSr;
    public int mPoolSize;
    public float mProcessAverageCostTime;
    public int mProcessSuccess;
    public float mProcessSuccessFrame;
    public float mProcessSumCostTime;
    public float mProcessSumFrame;
    public int mReleaseMaxTryCount;
    public float[] mSTMatrix;
    public int mScaleType;
    public volatile EGLConfig mSharedEglConfig;
    public volatile EGLContext mSharedEglContext;
    public Bundle mSrProParamter;
    public int mSuperAlgType;
    public boolean mUseShareEglContextAsyncInitSR;
    public volatile int mUseShareEglContextAsyncInitSRStatus;
    public boolean useGLSr;

    private float getScaleValue() {
        int i = this.mScaleType;
        if (i == 0) {
            return 2.0f;
        }
        if (i != 1) {
            if (i == 2) {
                return 2.0f;
            }
            if (i != 4) {
                if (i != 8) {
                    if (i != 16) {
                        if (i != 32) {
                            return 1.0f;
                        }
                        return 1.4f;
                    }
                    return 1.3f;
                }
                return 1.2f;
            }
            return 1.1f;
        }
        return 1.5f;
    }

    private boolean checkSupportDirectDraw() {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null && (videoSurfaceTexture.mRotationType != 0 || this.mSurfaceTexture.getIntOption(146) == 1 || !this.mSurfaceTexture.getExtraRealSurfaces().isEmpty() || this.mSurfaceTexture.getCropParamsBundle(false, null) != null || this.mSurfaceTexture.mLayoutMode == 2 || this.mSurfaceTexture.getIntOption(152) == 1)) {
            return false;
        }
        for (AbsEffect nextEffect = getNextEffect(); nextEffect != null; nextEffect = nextEffect.getNextEffect()) {
            if (this.mSurfaceTexture.getEffectConfig().getEffectOpen(nextEffect.effectType())) {
                return false;
            }
        }
        return true;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() throws InterruptedException {
        if (this.mUseShareEglContextAsyncInitSR && this.mUseShareEglContextAsyncInitSRStatus == useShareEglContextAsyncInitSRStatusIniting) {
            int i = 0;
            while (true) {
                if (i >= this.mReleaseMaxTryCount) {
                    break;
                }
                if (this.mUseShareEglContextAsyncInitSRStatus != useShareEglContextAsyncInitSRStatusIniting) {
                    if (this.mOclSr != null) {
                        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release video sr");
                        this.mOclSr.ReleaseVideoOclSr();
                        this.mOclSr = null;
                    }
                } else {
                    try {
                        Thread.sleep(1L);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.texturerender.ef.VideoOCLSREffect", "rel", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "fatal bmf sr release");
                    }
                    i++;
                }
            }
        } else if (this.mOclSr != null) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release video sr");
            this.mOclSr.ReleaseVideoOclSr();
            this.mOclSr = null;
        }
        return super.release();
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setEGLShareContext(EGLContext eGLContext) {
        this.mSharedEglContext = eGLContext;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setShareEGLShareConfig(EGLConfig eGLConfig) {
        this.mSharedEglConfig = eGLConfig;
    }

    public VideoOCLSREffect(int i) {
        this(i, false);
    }

    private EffectTexture originTex(EffectTexture effectTexture) {
        this.mSurfaceTexture.setOption(6, 0);
        return effectTexture;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int getIntOption(int i) {
        if (i != 11004) {
            return super.getIntOption(i);
        }
        return this.mNeedDirectDraw ? 1 : 0;
    }

    private int[] updateViewPort(EffectTexture effectTexture) {
        int viewportWidth = this.mSurfaceTexture.getViewportWidth();
        int viewportHeight = this.mSurfaceTexture.getViewportHeight();
        int width = effectTexture.getWidth();
        int height = effectTexture.getHeight();
        int[] iArr = new int[4];
        int i = this.mLayoutMode;
        if (i == 0) {
            float f = width / height;
            float f2 = viewportWidth;
            float f3 = viewportHeight;
            if (f2 / f3 > f) {
                int i2 = (int) (f3 * f);
                int i3 = (int) ((viewportWidth - i2) * this.mLayoutAspectRatio);
                GLES20.glViewport(i3, 0, i2, viewportHeight);
                iArr[0] = i3;
                iArr[2] = i2;
                iArr[3] = viewportHeight;
                return iArr;
            }
            int i4 = (int) (f2 / f);
            int i5 = (int) ((viewportHeight - i4) * this.mLayoutAspectRatio);
            GLES20.glViewport(0, i5, viewportWidth, i4);
            iArr[1] = i5;
            iArr[2] = viewportWidth;
            iArr[3] = i4;
            return iArr;
        }
        if (i == 1) {
            GLES20.glViewport(0, 0, viewportWidth, viewportHeight);
            iArr[2] = viewportWidth;
            iArr[3] = viewportHeight;
            return iArr;
        }
        GLES20.glViewport(0, 0, viewportWidth, viewportHeight);
        iArr[2] = viewportWidth;
        iArr[3] = viewportHeight;
        return iArr;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public Object getOption(Bundle bundle) {
        int i = bundle.getInt("action");
        if (i != 175) {
            if (i != 178) {
                return null;
            }
            return Integer.valueOf(this.mSuperAlgType);
        }
        int i2 = this.mScaleType;
        if (i2 == 0) {
            return Float.valueOf(2.0f);
        }
        if (i2 == 1) {
            return Float.valueOf(1.5f);
        }
        if (i2 == 2) {
            return Float.valueOf(2.0f);
        }
        if (i2 == 4) {
            return Float.valueOf(1.1f);
        }
        if (i2 == 8) {
            return Float.valueOf(1.2f);
        }
        if (i2 == 16) {
            return Float.valueOf(1.3f);
        }
        if (i2 == 32) {
            return Float.valueOf(1.4f);
        }
        return Float.valueOf(1.0f);
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(final Bundle bundle) {
        boolean z;
        boolean z2;
        super.init(bundle);
        int i = bundle.getInt("srAlgType");
        if (i == 21 || i == 23 || i == 26) {
            this.mUseShareEglContextAsyncInitSR = false;
        }
        if (this.mUseShareEglContextAsyncInitSR && this.mUseShareEglContextAsyncInitSRStatus != useShareEglContextAsyncInitSRStatusIniting) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            boolean z3 = true;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.getEventLogger().setSRAsyncInitWithSharedContext(1);
            }
            int i2 = bundle.getInt("srAlgType");
            int i3 = bundle.getInt("texture_type");
            boolean z4 = bundle.getBoolean("srIsMaliSync", true);
            if (bundle.getInt("enable_bmf") != 0) {
                z = true;
            } else {
                z = false;
            }
            int i4 = bundle.getInt("sr_backend");
            int i5 = bundle.getInt("scale_type");
            int i6 = bundle.getInt("pool_size");
            if (bundle.getInt("use_bmf_component") != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if ((i2 != 18 && i2 != 21 && i2 != 23 && i2 != 26) || !z2) {
                z3 = false;
            }
            if (this.mOclSr == null || this.mSuperAlgType != i2 || this.mInTextureTarget != i3 || this.mIsMaliSync != z4 || z != this.mEnableBmf || this.mBackend != i4 || this.mScaleType != i5 || this.mPoolSize != i6 || this.mAsyncInit != z3) {
                this.mUseShareEglContextAsyncInitSRStatus = useShareEglContextAsyncInitSRStatusIniting;
                if (this.eglRuntime == null) {
                    this.eglRuntime = new EGLRuntime(this.mTexType, null, this.mSharedEglContext, this.mSharedEglConfig);
                }
                final WeakReference weakReference = new WeakReference(this);
                ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.ss.texturerender.effect.VideoOCLSREffect.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        VideoOCLSREffect videoOCLSREffect = (VideoOCLSREffect) weakReference.get();
                        if (videoOCLSREffect == null) {
                            return;
                        }
                        int iInitEGL = videoOCLSREffect.eglRuntime.initEGL();
                        if (iInitEGL == 0) {
                            iInitEGL = videoOCLSREffect._init(bundle);
                        }
                        EGLRuntime eGLRuntime = videoOCLSREffect.eglRuntime;
                        if (eGLRuntime != null) {
                            eGLRuntime.deinitEGL();
                            videoOCLSREffect.eglRuntime = null;
                        }
                        if (iInitEGL == 0) {
                            videoOCLSREffect.mUseShareEglContextAsyncInitSRStatus = VideoOCLSREffect.useShareEglContextAsyncInitSRStatusInitSuccess;
                            return;
                        }
                        VideoOCLSRBaseWrapper videoOCLSRBaseWrapper = videoOCLSREffect.mOclSr;
                        if (videoOCLSRBaseWrapper != null) {
                            videoOCLSRBaseWrapper.ReleaseVideoOclSr();
                            videoOCLSREffect.mOclSr = null;
                        }
                        videoOCLSREffect.mUseShareEglContextAsyncInitSRStatus = VideoOCLSREffect.useShareEglContextAsyncInitSRStatusInitFail;
                    }
                }));
            }
        } else if (!this.mUseShareEglContextAsyncInitSR) {
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                videoSurfaceTexture2.getEventLogger().setSRAsyncInitWithSharedContext(0);
            }
            return _init(bundle);
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x01e4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.texturerender.effect.EffectTexture directDraw(com.ss.texturerender.effect.EffectTexture r44) {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.VideoOCLSREffect.directDraw(com.ss.texturerender.effect.EffectTexture):com.ss.texturerender.effect.EffectTexture");
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x03cf  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x040c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int _init(android.os.Bundle r44) {
        /*
            Method dump skipped, instructions count: 1338
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.VideoOCLSREffect._init(android.os.Bundle):int");
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, int i2) {
        if (i != 26) {
            super.setOption(i, i2);
        } else {
            if (this.mLayoutMode == i2) {
                return;
            }
            this.mLayoutMode = i2;
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float f) {
        if (i != 27) {
            super.setOption(i, f);
        } else {
            this.mLayoutAspectRatio = f;
        }
    }

    public VideoOCLSREffect(int i, boolean z) {
        super(i, 5);
        this.mSuperAlgType = -1;
        this.mIsMaliSync = true;
        this.mSTMatrix = new float[16];
        this.mProcessSuccess = Integer.MIN_VALUE;
        this.mLibPath = "";
        this.mSharedEglContext = EGL14.EGL_NO_CONTEXT;
        this.mUseShareEglContextAsyncInitSRStatus = useShareEglContextAsyncInitSRStatusUnknow;
        this.mReleaseMaxTryCount = 10;
        this.mLayoutMode = 1;
        this.mLayoutAspectRatio = 0.5f;
        int i2 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new VideoOCLSREffect asyncInit:");
        sb.append(z);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        if (DeviceManager.isVRDevice()) {
            this.useGLSr = true;
        }
        this.mOrder = 5;
        this.mIsSupportOes = 1;
        this.mUseShareEglContextAsyncInitSR = z;
    }

    public boolean supportProcessResolution(int i, int i2) {
        int[] rect;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return false;
        }
        if (this.mDoClip && (rect = videoSurfaceTexture.getRect()) != null && rect.length == 4) {
            i = rect[2];
            i2 = rect[3];
        }
        if (this.mMaxWidth > 0 && this.mMaxHeight > 0) {
            int iMax = Math.max(i, i2);
            int iMin = Math.min(i, i2);
            int iMax2 = Math.max(this.mMaxWidth, this.mMaxHeight);
            int iMin2 = Math.min(this.mMaxWidth, this.mMaxHeight);
            if (iMax > iMax2 || iMin > iMin2) {
                int i3 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("width:");
                sb.append(i);
                sb.append(" height:");
                sb.append(i2);
                sb.append(" out of range:[");
                sb.append(this.mMaxWidth);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(this.mMaxHeight);
                sb.append("]");
                TextureRenderLog.e(i3, str, StringBuilderCache.release(sb));
                return false;
            }
        }
        return this.mSurfaceTexture.supportProcessResolution(i, i2);
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0301  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0155  */
    @Override // com.ss.texturerender.effect.AbsEffect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.texturerender.effect.EffectTexture process(com.ss.texturerender.effect.EffectTexture r55, com.ss.texturerender.effect.FrameBuffer r56) {
        /*
            Method dump skipped, instructions count: 1067
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.VideoOCLSREffect.process(com.ss.texturerender.effect.EffectTexture, com.ss.texturerender.effect.FrameBuffer):com.ss.texturerender.effect.EffectTexture");
    }
}
