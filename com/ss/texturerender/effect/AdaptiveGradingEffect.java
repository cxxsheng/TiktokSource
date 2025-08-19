package com.ss.texturerender.effect;

import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.texturerender.AdaptiveGradingWrapper;
import com.ss.texturerender.TextureRenderLog;
import com.xiaomi.push.BuildConfig;

/* loaded from: classes47.dex */
public class AdaptiveGradingEffect extends AbsEffect {
    public AdaptiveGradingWrapper mAdaptiveGradingWrappers;
    public float mDstBrightness;
    public float mDstContrast;
    public float mDstSaturation;
    public long mGopTimeMs;
    public boolean mIsNewFrame;
    public int mMaxHeight;
    public int mMaxWidth;
    public float mSrcBrightness;
    public float mSrcContrast;
    public float mSrcSaturation;
    public float[] mStMatrix;
    public long mStartPlayTime;

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        this.mAdaptiveGradingWrappers.free();
        this.mAdaptiveGradingWrappers = null;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, BuildConfig.BUILD_TYPE);
        return super.release();
    }

    public AdaptiveGradingEffect(int i) {
        super(i, 14);
        this.mGopTimeMs = 2000L;
        this.mOrder = 6;
        this.mAdaptiveGradingWrappers = new AdaptiveGradingWrapper(i);
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        String string;
        int iInit = super.init(bundle);
        if (iInit < 0) {
            return iInit;
        }
        float[] floatArray = new float[2];
        float[] floatArray2 = new float[2];
        float[] floatArray3 = new float[2];
        if (bundle != null) {
            this.mMaxWidth = bundle.getInt("max_width");
            this.mMaxHeight = bundle.getInt("max_height");
            string = bundle.getString("cache_file");
            this.mGopTimeMs = bundle.getLong("gop_time_ms");
            floatArray = bundle.getFloatArray("brightness_threshold");
            floatArray2 = bundle.getFloatArray("contrast_threshold");
            floatArray3 = bundle.getFloatArray("saturation_threshold");
        } else {
            string = "";
        }
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdaptiveGrading width=");
        sb.append(this.mMaxWidth);
        sb.append("::height=");
        sb.append(this.mMaxHeight);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        if (this.mAdaptiveGradingWrappers.init(this.mMaxWidth, this.mMaxHeight, string, floatArray, floatArray2, floatArray3)) {
            return 0;
        }
        return -1;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        super.setOption(bundle);
        if (bundle == null) {
            return;
        }
        try {
            this.mDstBrightness = getBundleValue(bundle, "dst_brightness", this.mDstBrightness);
            this.mDstContrast = getBundleValue(bundle, "dst_contrast", this.mDstContrast);
            this.mDstSaturation = getBundleValue(bundle, "dst_saturation", this.mDstSaturation);
            this.mSrcSaturation = getBundleValue(bundle, "src_saturation", this.mSrcSaturation);
            this.mSrcContrast = getBundleValue(bundle, "src_contrast", this.mSrcContrast);
            this.mSrcBrightness = getBundleValue(bundle, "src_brightness", this.mSrcBrightness);
            boolean z = bundle.getBoolean("is_new_frame");
            this.mIsNewFrame = z;
            if (z) {
                this.mStartPlayTime = 0L;
                this.mSrcBrightness = 0.0f;
                this.mSrcContrast = 0.0f;
                this.mSrcSaturation = 0.0f;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.texturerender.ef.AdaptiveGradingEffect", "setOption", "java/lang/Exception", ProfileManager.VERSION);
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("AdaptiveGrading ex=");
            sb.append(e);
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        EffectTexture effectTexture2;
        int texTarget;
        if (this.mSurfaceTexture != null && this.mAdaptiveGradingWrappers != null && effectTexture != null) {
            float f = this.mSrcBrightness;
            if (f == -1.0f && this.mSrcContrast == -1.0f && this.mSrcSaturation == -1.0f) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "process no need");
                return effectTexture;
            }
            if (f == 0.0f && this.mSrcContrast == 0.0f && this.mSrcSaturation == 0.0f) {
                if (System.currentTimeMillis() - this.mStartPlayTime > this.mGopTimeMs) {
                    this.mSrcBrightness = -2.0f;
                    this.mSrcContrast = -2.0f;
                    this.mSrcSaturation = -2.0f;
                } else {
                    return effectTexture;
                }
            }
            if (effectTexture.getTexTarget() == 36197) {
                if (this.mStMatrix == null) {
                    this.mStMatrix = new float[16];
                }
                this.mSurfaceTexture.getTransformMatrix(this.mStMatrix);
                int iProcessOES = this.mAdaptiveGradingWrappers.processOES(effectTexture.getTexID(), effectTexture.getWidth(), effectTexture.getHeight(), this.mStMatrix, this.mSrcBrightness, this.mDstBrightness, this.mSrcContrast, this.mDstContrast, this.mSrcSaturation, this.mDstSaturation, this.mIsNewFrame);
                if (iProcessOES == effectTexture.getTexID()) {
                    texTarget = effectTexture.getTexTarget();
                } else {
                    texTarget = 3553;
                }
                effectTexture2 = new EffectTexture((EffectTextureManager) null, iProcessOES, effectTexture.getWidth(), effectTexture.getHeight(), texTarget, effectTexture.getRect());
            } else {
                effectTexture2 = new EffectTexture((EffectTextureManager) null, this.mAdaptiveGradingWrappers.process(effectTexture.getTexID(), effectTexture.getWidth(), effectTexture.getHeight(), this.mSrcBrightness, this.mDstBrightness, this.mSrcContrast, this.mDstContrast, this.mSrcSaturation, this.mDstSaturation, this.mIsNewFrame), effectTexture.getWidth(), effectTexture.getHeight(), 3553, effectTexture.getRect());
                effectTexture.giveBack();
            }
            if (this.mIsNewFrame) {
                this.mStartPlayTime = System.currentTimeMillis();
                this.mIsNewFrame = false;
            }
            return effectTexture2;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "process mAdaptiveGradingWrappers null");
        return effectTexture;
    }

    private float getBundleValue(Bundle bundle, String str, float f) {
        float f2 = bundle.getFloat(str);
        if (f2 == 0.0f) {
            return f;
        }
        return f2;
    }
}
