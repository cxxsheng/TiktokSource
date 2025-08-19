package com.ss.texturerender.effect;

import android.opengl.EGL14;
import android.opengl.EGLConfig;
import android.opengl.EGLContext;
import android.opengl.GLES20;
import android.os.Bundle;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.texturerender.SharpenBaseWrapper;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.base.EGLRuntime;
import com.ss.texturerender.math.ColorConversion;
import java.lang.ref.WeakReference;

/* loaded from: classes47.dex */
public class AdaptiveSharpenEffect extends AbsEffect {
    public static int useShareEglContextAsyncInitSharpenStatusInitFail = -3;
    public static int useShareEglContextAsyncInitSharpenStatusInitSuccess = 0;
    public static int useShareEglContextAsyncInitSharpenStatusIniting = -2;
    public static int useShareEglContextAsyncInitSharpenStatusUnknow = -1;
    public EGLRuntime eglRuntime;
    public boolean mAdaptive;
    public int mAlgType;
    public float mAmount;
    public float[] mCm;
    public float[] mCo;
    public int mDiffImgSmoothEnable;
    public boolean mDynamicAdjustSharpenParam;
    public float mEdgeWeightGamma;
    public boolean mEnableBMF;
    public boolean mEnableDirectDraw;
    public float mG0;
    public boolean mInitSharpenError;
    public boolean mIsUseBmfComponent;
    public float mLayoutAspectRatio;
    public int mLayoutMode;
    public float mLcWtThr;
    public int mMaxHeight;
    public int mMaxWidth;
    public boolean mNeedDirectDraw;
    public float mOverRatio;
    public float mOvrt;
    public int mPowerLevel;
    public float mProcessAverageCostTime;
    public int mProcessSuccess;
    public float mProcessSuccessFrame;
    public float mProcessSumCostTime;
    public float mProcessSumFrame;
    public int mReleaseMaxTryCount;
    public float[] mSTMatrix;
    public int mSceneMode;
    public volatile EGLConfig mSharedEglConfig;
    public volatile EGLContext mSharedEglContext;
    public float mThr;
    public boolean mUseShareEglContextAsyncInit;
    public volatile int mUseShareEglContextAsyncInitStatus;
    public SharpenBaseWrapper mWrapper;
    public float mWt;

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
        if (this.mUseShareEglContextAsyncInit && this.mUseShareEglContextAsyncInitStatus == useShareEglContextAsyncInitSharpenStatusIniting) {
            int i = 0;
            while (true) {
                if (i >= this.mReleaseMaxTryCount) {
                    break;
                }
                if (this.mUseShareEglContextAsyncInitStatus != useShareEglContextAsyncInitSharpenStatusIniting) {
                    if (this.mWrapper != null) {
                        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release video sharpen");
                        this.mWrapper.ReleaseAdaptiveSharpen();
                        this.mWrapper = null;
                    }
                } else {
                    try {
                        Thread.sleep(1L);
                    } catch (InterruptedException e) {
                        CatcherTrace.reportThrowable(e, "c.s.texturerender.ef.AdaptiveSharpenEffect", "rel", "java/lang/InterruptedException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        TextureRenderLog.d(this.mTexType, this.LOG_TAG, "fatal bmf sharpen release");
                    }
                    i++;
                }
            }
        } else {
            SharpenBaseWrapper sharpenBaseWrapper = this.mWrapper;
            if (sharpenBaseWrapper != null) {
                sharpenBaseWrapper.ReleaseAdaptiveSharpen();
                this.mWrapper = null;
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "sharpen released");
            }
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

    @Override // com.ss.texturerender.effect.AbsEffect
    public int getIntOption(int i) {
        if (i == 11004) {
            return this.mNeedDirectDraw ? 1 : 0;
        }
        switch (i) {
            case 10001:
                return this.mMaxWidth;
            case BuildConfig.VERSION_CODE /* 10002 */:
                return this.mMaxHeight;
            case 10003:
                return this.mPowerLevel;
            case 10004:
                return this.mInTextureTarget;
            default:
                return super.getIntOption(i);
        }
    }

    public AdaptiveSharpenEffect(int i) {
        super(i, 1);
        this.mMaxWidth = 1920;
        this.mMaxHeight = 1080;
        this.mAmount = -1.0f;
        this.mOverRatio = -1.0f;
        this.mEdgeWeightGamma = -1.0f;
        this.mDiffImgSmoothEnable = -1;
        this.mProcessSuccess = Integer.MIN_VALUE;
        this.mCm = new float[0];
        this.mCo = new float[0];
        this.mSharedEglContext = EGL14.EGL_NO_CONTEXT;
        this.mUseShareEglContextAsyncInitStatus = useShareEglContextAsyncInitSharpenStatusUnknow;
        this.mReleaseMaxTryCount = 10;
        this.mLayoutMode = 1;
        this.mLayoutAspectRatio = 0.5f;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new AdaptiveSharpenEffect");
        this.mOrder = 10;
        this.mIsSupportOes = 1;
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
    public void setOption(Bundle bundle) {
        if (bundle != null && bundle.getInt("action", -1) == 38) {
            this.mWt = bundle.getFloat("weight_threshold");
            this.mThr = bundle.getFloat("global_threshold");
            this.mOvrt = bundle.getFloat("overflow_ratio");
            boolean z = true;
            if (bundle.getInt("enable_adaptive") != 1) {
                z = false;
            }
            this.mAdaptive = z;
            this.mG0 = bundle.getFloat("initial_weight");
            this.mLcWtThr = bundle.getFloat("low_weight_threshold");
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(final Bundle bundle) {
        boolean z;
        boolean z2;
        super.init(bundle);
        if (this.mUseShareEglContextAsyncInit && this.mUseShareEglContextAsyncInitStatus != useShareEglContextAsyncInitSharpenStatusIniting) {
            boolean z3 = true;
            if (bundle.getInt("enable_bmf") == 1) {
                z = true;
            } else {
                z = false;
            }
            int i = bundle.getInt("texture_type");
            int i2 = bundle.getInt("alg_type", 0);
            if (bundle.getInt("use_bmf_component") != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (bundle.getInt("sharp_parma_dyna_adjust") != 1) {
                z3 = false;
            }
            this.mDynamicAdjustSharpenParam = z3;
            if (this.mWrapper == null || this.mPowerLevel != bundle.getInt("power_level") || this.mInTextureTarget != i || this.mEnableBMF != z || i2 != this.mAlgType || this.mIsUseBmfComponent != z2) {
                this.mUseShareEglContextAsyncInitStatus = useShareEglContextAsyncInitSharpenStatusIniting;
                if (this.eglRuntime == null) {
                    this.eglRuntime = new EGLRuntime(this.mTexType, null, this.mSharedEglContext, this.mSharedEglConfig);
                }
                final WeakReference weakReference = new WeakReference(this);
                ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: com.ss.texturerender.effect.AdaptiveSharpenEffect.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        AdaptiveSharpenEffect adaptiveSharpenEffect = (AdaptiveSharpenEffect) weakReference.get();
                        if (adaptiveSharpenEffect == null) {
                            return;
                        }
                        int iInitEGL = adaptiveSharpenEffect.eglRuntime.initEGL();
                        if (iInitEGL == 0) {
                            iInitEGL = adaptiveSharpenEffect._init(bundle);
                        }
                        EGLRuntime eGLRuntime = adaptiveSharpenEffect.eglRuntime;
                        if (eGLRuntime != null) {
                            eGLRuntime.deinitEGL();
                            adaptiveSharpenEffect.eglRuntime = null;
                        }
                        if (iInitEGL == 0) {
                            adaptiveSharpenEffect.mUseShareEglContextAsyncInitStatus = AdaptiveSharpenEffect.useShareEglContextAsyncInitSharpenStatusInitSuccess;
                            return;
                        }
                        adaptiveSharpenEffect.mUseShareEglContextAsyncInitStatus = AdaptiveSharpenEffect.useShareEglContextAsyncInitSharpenStatusInitFail;
                        SharpenBaseWrapper sharpenBaseWrapper = adaptiveSharpenEffect.mWrapper;
                        if (sharpenBaseWrapper == null) {
                            return;
                        }
                        sharpenBaseWrapper.ReleaseAdaptiveSharpen();
                        adaptiveSharpenEffect.mWrapper = null;
                    }
                }));
            }
        } else if (!this.mUseShareEglContextAsyncInit) {
            return _init(bundle);
        }
        return 0;
    }

    public int _init(Bundle bundle) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int iInitAdaptiveSharpen;
        boolean z5;
        if (bundle.getInt("enable_bmf") == 1) {
            z = true;
        } else {
            z = false;
        }
        int i = bundle.getInt("texture_type");
        int i2 = bundle.getInt("alg_type", 0);
        if (bundle.getInt("use_bmf_component") != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f = bundle.getFloat("weight_threshold");
        float f2 = bundle.getFloat("global_threshold");
        float f3 = bundle.getFloat("overflow_ratio");
        if (bundle.getInt("enable_adaptive") == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        float f4 = bundle.getFloat("initial_weight");
        float f5 = bundle.getFloat("low_weight_threshold");
        this.mEnableDirectDraw = bundle.getBoolean("enable_direct_draw");
        if (bundle.getInt("sharp_parma_dyna_adjust") == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.mDynamicAdjustSharpenParam = z4;
        if ((this.mPowerLevel != bundle.getInt("power_level") || this.mInTextureTarget != i || this.mEnableBMF != z || i2 != this.mAlgType || this.mIsUseBmfComponent != z2) && this.mWrapper != null) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release prev sharpen instance");
            this.mWrapper.ReleaseAdaptiveSharpen();
            this.mWrapper = null;
        }
        this.mEnableBMF = z;
        this.mAlgType = i2;
        this.mIsUseBmfComponent = z2;
        this.mWt = f;
        this.mThr = f2;
        this.mOvrt = f3;
        this.mAdaptive = z3;
        this.mG0 = f4;
        this.mLcWtThr = f5;
        this.mProcessSumCostTime = 0.0f;
        this.mProcessAverageCostTime = 0.0f;
        this.mProcessSumFrame = 0.0f;
        this.mProcessSuccessFrame = 0.0f;
        if (this.mWrapper == null) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (!this.mEnableBMF) {
                this.mInTextureTarget = i;
                if (i == 36197 && this.mSTMatrix == null) {
                    this.mSTMatrix = new float[16];
                }
                this.mMaxWidth = bundle.getInt("max_width");
                this.mMaxHeight = bundle.getInt("max_height");
                this.mPowerLevel = bundle.getInt("power_level");
                AdaptiveSharpenWrapper adaptiveSharpenWrapper = new AdaptiveSharpenWrapper(this.mTexType);
                this.mWrapper = adaptiveSharpenWrapper;
                if (this.mInTextureTarget == 36197) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (adaptiveSharpenWrapper.InitAdaptiveSharpen(z5, this.mMaxWidth, this.mMaxHeight, this.mPowerLevel)) {
                    iInitAdaptiveSharpen = 0;
                } else {
                    iInitAdaptiveSharpen = -1;
                }
            } else {
                this.mInTextureTarget = i;
                int i3 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init sharpen mInTextureTarget: ");
                sb.append(this.mInTextureTarget);
                TextureRenderLog.i(i3, str, StringBuilderCache.release(sb));
                if (this.mInTextureTarget == 36197 && this.mSTMatrix == null) {
                    this.mSTMatrix = new float[16];
                }
                this.mMaxWidth = bundle.getInt("max_width");
                this.mMaxHeight = bundle.getInt("max_height");
                int i4 = bundle.getInt("alg_type");
                int i5 = bundle.getInt("pool_size");
                String string = bundle.getString("program_cache_dir", "");
                if (this.mIsUseBmfComponent) {
                    this.mWrapper = new BMFAdaptiveSharpenDirectInvokeWrapper(this.mTexType);
                } else {
                    this.mWrapper = new BMFAdaptiveSharpenWrapper(this.mTexType);
                }
                iInitAdaptiveSharpen = this.mWrapper.InitAdaptiveSharpen(i4, this.mMaxWidth, this.mMaxHeight, i5, string, f, f2, f3, z3, f4, f5);
                int i6 = this.mTexType;
                String str2 = this.LOG_TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init sharpen, algType: ");
                sb2.append(i4);
                TextureRenderLog.i(i6, str2, StringBuilderCache.release(sb2));
            }
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init sharpen, ret:" + iInitAdaptiveSharpen + ",cost:" + (SystemClock.elapsedRealtime() - jElapsedRealtime));
            if (iInitAdaptiveSharpen != 0) {
                this.mInitSharpenError = true;
                this.mWrapper.ReleaseAdaptiveSharpen();
                this.mWrapper = null;
                VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                if (videoSurfaceTexture != null) {
                    videoSurfaceTexture.notifyInitError(3, this.mEffectType, "init sharpen fail, release");
                }
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init sharpen fail, release");
            }
            return iInitAdaptiveSharpen;
        }
        return 0;
    }

    public EffectTexture directDraw(EffectTexture effectTexture) {
        int i;
        int iAdaptiveSharpenDirectDraw;
        boolean z;
        float[] fArr;
        float[] fArr2;
        int i2;
        float[] fArr3;
        float[] fArr4;
        this.mNeedDirectDraw = false;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mSurfaceTexture.currentEffectProcessBegin(this.mEffectType);
        int width = effectTexture.getWidth();
        int height = effectTexture.getHeight();
        int[] iArrUpdateViewPort = updateViewPort(effectTexture);
        if (this.mInTextureTarget == 36197) {
            this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
            ColorConversion yUV2RGBMatrix = this.mSurfaceTexture.getYUV2RGBMatrix(effectTexture);
            if (yUV2RGBMatrix != null) {
                z = true;
            } else {
                z = false;
            }
            if (this.mIsUseBmfComponent && this.mDynamicAdjustSharpenParam && ((i2 = this.mAlgType) == 3 || i2 == 4)) {
                SharpenBaseWrapper sharpenBaseWrapper = this.mWrapper;
                int texID = effectTexture.getTexID();
                if (z) {
                    fArr3 = yUV2RGBMatrix.matrix;
                } else {
                    fArr3 = this.mCm;
                }
                if (z) {
                    fArr4 = yUV2RGBMatrix.offset;
                } else {
                    fArr4 = this.mCo;
                }
                iAdaptiveSharpenDirectDraw = sharpenBaseWrapper.AdaptiveSharpenOesDirectDraw(texID, width, height, fArr3, fArr4, this.mSTMatrix, z, this.mWt, this.mThr, this.mOvrt, this.mAdaptive, this.mG0, this.mLcWtThr, iArrUpdateViewPort);
            } else {
                SharpenBaseWrapper sharpenBaseWrapper2 = this.mWrapper;
                int texID2 = effectTexture.getTexID();
                if (z) {
                    fArr = yUV2RGBMatrix.matrix;
                } else {
                    fArr = this.mCm;
                }
                if (z) {
                    fArr2 = yUV2RGBMatrix.offset;
                } else {
                    fArr2 = this.mCo;
                }
                iAdaptiveSharpenDirectDraw = sharpenBaseWrapper2.AdaptiveSharpenOesDirectDraw(texID2, width, height, fArr, fArr2, this.mSTMatrix, z, iArrUpdateViewPort);
            }
            i = 4;
        } else {
            if (this.mIsUseBmfComponent && this.mDynamicAdjustSharpenParam) {
                int i3 = this.mAlgType;
                i = 4;
                if (i3 == 3 || i3 == 4) {
                    iAdaptiveSharpenDirectDraw = this.mWrapper.AdaptiveSharpenDirectDraw(effectTexture.getTexID(), width, height, this.mWt, this.mThr, this.mOvrt, this.mAdaptive, this.mG0, this.mLcWtThr, iArrUpdateViewPort);
                }
            } else {
                i = 4;
            }
            iAdaptiveSharpenDirectDraw = this.mWrapper.AdaptiveSharpenDirectDraw(effectTexture.getTexID(), width, height, iArrUpdateViewPort);
        }
        this.mProcessSumFrame += 1.0f;
        this.mProcessSumCostTime += SystemClock.elapsedRealtime() - jElapsedRealtime;
        if (iAdaptiveSharpenDirectDraw != 0) {
            if (this.mProcessSuccess != -1) {
                int i4 = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sharpen direct draw failed, ret:");
                sb.append(iAdaptiveSharpenDirectDraw);
                sb.append(",width:");
                sb.append(width);
                sb.append(",height:");
                sb.append(height);
                sb.append(",texTarget:");
                sb.append(this.mInTextureTarget);
                TextureRenderLog.e(i4, str, StringBuilderCache.release(sb));
                this.mProcessSuccess = -1;
            }
            this.mSurfaceTexture.notifyError(i, this.mEffectType, "");
            this.mSurfaceTexture.setOption(40, 0);
            return effectTexture;
        }
        if (this.mProcessSuccess != 0) {
            int i5 = this.mTexType;
            String str2 = this.LOG_TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sharpen direct draw successful, width:");
            sb2.append(width);
            sb2.append(", height:");
            sb2.append(height);
            sb2.append(", texTarget:");
            sb2.append(this.mInTextureTarget);
            TextureRenderLog.d(i5, str2, StringBuilderCache.release(sb2));
            this.mProcessSuccess = 0;
        }
        this.mSurfaceTexture.setOption(15, 1);
        this.mSurfaceTexture.setOption(40, 1);
        effectTexture.giveBack();
        this.mSurfaceTexture.currentEffectProcessEnd(this.mEffectType);
        float f = this.mProcessSuccessFrame + 1.0f;
        this.mProcessSuccessFrame = f;
        this.mProcessAverageCostTime = this.mProcessSumCostTime / f;
        this.mSurfaceTexture.setOption(172, f / this.mProcessSumFrame);
        this.mSurfaceTexture.setOption(173, this.mProcessAverageCostTime);
        return null;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float f) {
        if (i != 27) {
            switch (i) {
                case 11:
                    this.mAmount = f;
                    break;
                case 12:
                    this.mOverRatio = f;
                    break;
                case 13:
                    this.mEdgeWeightGamma = f;
                    break;
                default:
                    super.setOption(i, f);
                    break;
            }
        } else {
            this.mLayoutAspectRatio = f;
        }
        int i2 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOption float, key:");
        sb.append(i);
        sb.append(",value:");
        sb.append(f);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
    }

    public boolean supportProcessResolution(int i, int i2) {
        if (this.mMaxWidth > 0 && this.mMaxHeight > 0) {
            int iMax = Math.max(i, i2);
            int iMin = Math.min(i, i2);
            int iMax2 = Math.max(this.mMaxWidth, this.mMaxHeight);
            int iMin2 = Math.min(this.mMaxWidth, this.mMaxHeight);
            if (iMax > iMax2 || iMin > iMin2) {
                TextureRenderLog.e(this.mTexType, this.LOG_TAG, "width/height out of range");
                return false;
            }
            return true;
        }
        return true;
    }

    public AdaptiveSharpenEffect(int i, boolean z) {
        super(i, 1);
        this.mMaxWidth = 1920;
        this.mMaxHeight = 1080;
        this.mAmount = -1.0f;
        this.mOverRatio = -1.0f;
        this.mEdgeWeightGamma = -1.0f;
        this.mDiffImgSmoothEnable = -1;
        this.mProcessSuccess = Integer.MIN_VALUE;
        this.mCm = new float[0];
        this.mCo = new float[0];
        this.mSharedEglContext = EGL14.EGL_NO_CONTEXT;
        this.mUseShareEglContextAsyncInitStatus = useShareEglContextAsyncInitSharpenStatusUnknow;
        this.mReleaseMaxTryCount = 10;
        this.mLayoutMode = 1;
        this.mLayoutAspectRatio = 0.5f;
        int i2 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("new AdaptiveSharpenEffect asyncInit:");
        sb.append(z);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        this.mOrder = 10;
        this.mIsSupportOes = 1;
        this.mUseShareEglContextAsyncInit = false;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, int i2) {
        if (i != 14) {
            if (i != 17) {
                if (i != 26) {
                    super.setOption(i, i2);
                    return;
                } else {
                    if (this.mLayoutMode == i2) {
                        return;
                    }
                    this.mLayoutMode = i2;
                    return;
                }
            }
            this.mSceneMode = i2;
            int i3 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set SceneMode:");
            sb.append(i2);
            TextureRenderLog.i(i3, str, StringBuilderCache.release(sb));
            return;
        }
        this.mDiffImgSmoothEnable = i2;
        int i4 = this.mTexType;
        String str2 = this.LOG_TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("set DiffImgSmoothEnable:");
        sb2.append(i2);
        TextureRenderLog.i(i4, str2, StringBuilderCache.release(sb2));
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        VideoSurfaceTexture videoSurfaceTexture;
        int i;
        int i2;
        int iAdaptiveSharpenProcess;
        float[] fArr;
        float[] fArr2;
        float[] fArr3;
        float[] fArr4;
        if ((this.mUseShareEglContextAsyncInit && this.mUseShareEglContextAsyncInitStatus != useShareEglContextAsyncInitSharpenStatusInitSuccess) || (videoSurfaceTexture = this.mSurfaceTexture) == null) {
            return effectTexture;
        }
        if (this.mWrapper == null) {
            if (this.mInitSharpenError) {
                videoSurfaceTexture.notifyError(4, this.mEffectType, "");
                this.mInitSharpenError = false;
            }
            TextureRenderLog.d(this.mTexType, this.LOG_TAG, "sharpen empty");
            this.mSurfaceTexture.setOption(15, 0);
            return effectTexture;
        }
        int width = effectTexture.getWidth();
        int height = effectTexture.getHeight();
        if (!supportProcessResolution(width, height)) {
            return effectTexture;
        }
        boolean z = true;
        if (this.mEnableDirectDraw && checkSupportDirectDraw()) {
            this.mNeedDirectDraw = true;
            return effectTexture;
        }
        this.mSurfaceTexture.setOption(40, 0);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.mSurfaceTexture.currentEffectProcessBegin(this.mEffectType);
        if (this.mSurfaceTexture.getIntOption(16, -1) == 1) {
            if (!this.mEnableBMF) {
                if (this.mInTextureTarget == 36197) {
                    this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
                    iAdaptiveSharpenProcess = this.mWrapper.AdaptiveSharpenOesProcess(effectTexture.getTexID(), width, height, this.mSTMatrix, true, this.mSceneMode, this.mAmount, this.mOverRatio, this.mEdgeWeightGamma, this.mDiffImgSmoothEnable);
                } else {
                    iAdaptiveSharpenProcess = this.mWrapper.AdaptiveSharpenProcess(effectTexture.getTexID(), width, height, true, this.mSceneMode, this.mAmount, this.mOverRatio, this.mEdgeWeightGamma, this.mDiffImgSmoothEnable);
                }
            } else if (this.mInTextureTarget == 36197) {
                this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
                ColorConversion yUV2RGBMatrix = this.mSurfaceTexture.getYUV2RGBMatrix(effectTexture);
                if (yUV2RGBMatrix == null) {
                    z = false;
                }
                if (this.mIsUseBmfComponent && this.mDynamicAdjustSharpenParam && this.mAlgType >= 3) {
                    SharpenBaseWrapper sharpenBaseWrapper = this.mWrapper;
                    int texID = effectTexture.getTexID();
                    if (z) {
                        fArr3 = yUV2RGBMatrix.matrix;
                    } else {
                        fArr3 = this.mCm;
                    }
                    if (z) {
                        fArr4 = yUV2RGBMatrix.offset;
                    } else {
                        fArr4 = this.mCo;
                    }
                    iAdaptiveSharpenProcess = sharpenBaseWrapper.AdaptiveSharpenOesProcess(texID, width, height, fArr3, fArr4, this.mSTMatrix, z, this.mWt, this.mThr, this.mOvrt, this.mAdaptive, this.mG0, this.mLcWtThr);
                } else {
                    SharpenBaseWrapper sharpenBaseWrapper2 = this.mWrapper;
                    int texID2 = effectTexture.getTexID();
                    if (z) {
                        fArr = yUV2RGBMatrix.matrix;
                    } else {
                        fArr = this.mCm;
                    }
                    if (z) {
                        fArr2 = yUV2RGBMatrix.offset;
                    } else {
                        fArr2 = this.mCo;
                    }
                    iAdaptiveSharpenProcess = sharpenBaseWrapper2.AdaptiveSharpenOesProcess(texID2, width, height, fArr, fArr2, this.mSTMatrix, z);
                }
            } else if (this.mIsUseBmfComponent && this.mDynamicAdjustSharpenParam && this.mAlgType >= 3) {
                iAdaptiveSharpenProcess = this.mWrapper.AdaptiveSharpenProcess(effectTexture.getTexID(), width, height, this.mWt, this.mThr, this.mOvrt, this.mAdaptive, this.mG0, this.mLcWtThr);
            } else {
                iAdaptiveSharpenProcess = this.mWrapper.AdaptiveSharpenProcess(effectTexture.getTexID(), width, height);
            }
            if (iAdaptiveSharpenProcess != 0) {
                if (this.mProcessSuccess != -1) {
                    int i3 = this.mTexType;
                    String str = this.LOG_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("process error,ret:");
                    sb.append(iAdaptiveSharpenProcess);
                    sb.append(",width:");
                    sb.append(width);
                    sb.append(",height:");
                    sb.append(height);
                    sb.append(",texTarget:");
                    sb.append(this.mInTextureTarget);
                    TextureRenderLog.e(i3, str, StringBuilderCache.release(sb));
                    this.mProcessSuccess = -1;
                }
                VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
                if (videoSurfaceTexture2 != null) {
                    videoSurfaceTexture2.notifyError(4, this.mEffectType, "");
                }
                i = 172;
                i2 = 173;
            } else {
                int iGetAdaptiveSharpenOutput = this.mWrapper.GetAdaptiveSharpenOutput();
                if (this.mProcessSuccess != 0) {
                    int i4 = this.mTexType;
                    String str2 = this.LOG_TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("process success,texid:");
                    sb2.append(iGetAdaptiveSharpenOutput);
                    sb2.append(",width:");
                    sb2.append(width);
                    sb2.append(",height:");
                    sb2.append(height);
                    sb2.append(",texTarget:");
                    sb2.append(this.mInTextureTarget);
                    TextureRenderLog.d(i4, str2, StringBuilderCache.release(sb2));
                    this.mProcessSuccess = 0;
                }
                this.mSurfaceTexture.setOption(15, 1);
                effectTexture.giveBack();
                this.mSurfaceTexture.currentEffectProcessEnd(this.mEffectType);
                float fElapsedRealtime = this.mProcessSumCostTime + (SystemClock.elapsedRealtime() - jElapsedRealtime);
                this.mProcessSumCostTime = fElapsedRealtime;
                float f = this.mProcessSuccessFrame + 1.0f;
                this.mProcessSuccessFrame = f;
                float f2 = this.mProcessSumFrame + 1.0f;
                this.mProcessSumFrame = f2;
                this.mProcessAverageCostTime = fElapsedRealtime / f;
                this.mSurfaceTexture.setOption(172, f / f2);
                this.mSurfaceTexture.setOption(173, this.mProcessAverageCostTime);
                return new EffectTexture((EffectTextureManager) null, iGetAdaptiveSharpenOutput, width, height, 3553, effectTexture.getRect());
            }
        } else {
            i = 172;
            i2 = 173;
        }
        float fElapsedRealtime2 = this.mProcessSumCostTime + (SystemClock.elapsedRealtime() - jElapsedRealtime);
        this.mProcessSumCostTime = fElapsedRealtime2;
        float f3 = this.mProcessSumFrame + 1.0f;
        this.mProcessSumFrame = f3;
        float f4 = this.mProcessSuccessFrame;
        float f5 = 0.0f;
        if (f4 != 0.0f) {
            f5 = fElapsedRealtime2 / f4;
        }
        this.mProcessAverageCostTime = f5;
        this.mSurfaceTexture.setOption(i, f4 / f3);
        this.mSurfaceTexture.setOption(i2, this.mProcessAverageCostTime);
        this.mSurfaceTexture.setOption(15, 0);
        this.mSurfaceTexture.currentEffectProcessEnd(this.mEffectType);
        return effectTexture;
    }
}
