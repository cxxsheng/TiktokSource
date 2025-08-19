package com.ss.texturerender.effect;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import com.xiaomi.push.BuildConfig;

/* loaded from: classes47.dex */
public class GLSelectiveGaussianBlurFilter3 extends AbsEffect {
    public GLSelectiveGaussianBlurFilter m2DFilter;
    public GLSelectiveGaussianBlurFilterOpt m2DFilterOpt;
    public int mCount;
    public boolean mDisableOpt;
    public GLSelectiveGaussianBlurFilterOptMerge mGLSelectiveGaussianBlurFilterOptMerge;
    public int mGauBlurControlNum;
    public boolean mGauBlurHaveSucessful;
    public VideoSurfaceTexture mLastSurfaceTexture;
    public GLSelectiveGaussianBlurFilter mOesFilter;
    public int mProcessStage;
    public int mRenderPasses;
    public int mRepeatType;
    public float mSigma;
    public int mSurfaceHeight;
    public int mSurfaceWidth;

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        GLSelectiveGaussianBlurFilter gLSelectiveGaussianBlurFilter = this.mOesFilter;
        if (gLSelectiveGaussianBlurFilter != null) {
            gLSelectiveGaussianBlurFilter.release();
            this.mOesFilter = null;
        }
        GLSelectiveGaussianBlurFilter gLSelectiveGaussianBlurFilter2 = this.m2DFilter;
        if (gLSelectiveGaussianBlurFilter2 != null) {
            gLSelectiveGaussianBlurFilter2.release();
            this.m2DFilter = null;
        }
        GLSelectiveGaussianBlurFilterOpt gLSelectiveGaussianBlurFilterOpt = this.m2DFilterOpt;
        if (gLSelectiveGaussianBlurFilterOpt != null) {
            gLSelectiveGaussianBlurFilterOpt.release();
            this.m2DFilterOpt = null;
        }
        GLSelectiveGaussianBlurFilterOptMerge gLSelectiveGaussianBlurFilterOptMerge = this.mGLSelectiveGaussianBlurFilterOptMerge;
        if (gLSelectiveGaussianBlurFilterOptMerge != null) {
            gLSelectiveGaussianBlurFilterOptMerge.release();
            this.mGLSelectiveGaussianBlurFilterOptMerge = null;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, BuildConfig.BUILD_TYPE);
        return super.release();
    }

    public GLSelectiveGaussianBlurFilter3(int i) {
        super(i, 15);
        this.mRenderPasses = 2;
        this.mRepeatType = 2;
        this.mSigma = 2.0f;
        this.mSurfaceHeight = -1;
        this.mSurfaceWidth = -1;
        this.mEffectType = 15;
        this.mOrder = 4;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new");
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        int i;
        if (this.m2DFilterOpt != null && this.mGLSelectiveGaussianBlurFilterOptMerge != null) {
            this.mCount = 0;
            return 0;
        }
        super.init(bundle);
        this.mSigma = bundle.getFloat("strength", -1.0f);
        int i2 = bundle.getInt("repeat_type", 2);
        this.mRepeatType = i2;
        if (this.mSigma > 1.0f && i2 != 3) {
            i = 2;
        } else {
            i = 1;
        }
        this.mRenderPasses = i;
        boolean z = bundle.getBoolean("s_d_gau_opt", false);
        this.mDisableOpt = z;
        int i3 = 3553;
        if (z) {
            this.mIsSupportOes = 1;
            int i4 = bundle.getInt("texture_type");
            GLSelectiveGaussianBlurFilter gLSelectiveGaussianBlurFilter = this.mOesFilter;
            if (gLSelectiveGaussianBlurFilter != null) {
                gLSelectiveGaussianBlurFilter.release();
                this.mOesFilter = null;
            }
            if (i4 == 36197) {
                this.mOesFilter = new GLSelectiveGaussianBlurFilter(this.mTexType);
                bundle.putInt("texture_type", 36197);
                this.mOesFilter.init(bundle);
                this.mOesFilter.setParentRender(this.mParentRender);
                GLSelectiveGaussianBlurFilter gLSelectiveGaussianBlurFilter2 = this.mOesFilter;
                gLSelectiveGaussianBlurFilter2.mEnableSecondPass = false;
                gLSelectiveGaussianBlurFilter2.setOption(20006, 0);
            }
            GLSelectiveGaussianBlurFilter gLSelectiveGaussianBlurFilter3 = this.m2DFilter;
            if (gLSelectiveGaussianBlurFilter3 != null) {
                gLSelectiveGaussianBlurFilter3.release();
            }
            this.m2DFilter = new GLSelectiveGaussianBlurFilter(this.mTexType);
            bundle.putInt("texture_type", 3553);
            this.m2DFilter.init(bundle);
            GLSelectiveGaussianBlurFilter gLSelectiveGaussianBlurFilter4 = this.m2DFilter;
            gLSelectiveGaussianBlurFilter4.mEnableSecondPass = false;
            gLSelectiveGaussianBlurFilter4.setParentRender(this.mParentRender);
            this.m2DFilter.setOption(20006, 0);
            i3 = i4;
        } else {
            GLSelectiveGaussianBlurFilterOpt gLSelectiveGaussianBlurFilterOpt = this.m2DFilterOpt;
            if (gLSelectiveGaussianBlurFilterOpt != null) {
                gLSelectiveGaussianBlurFilterOpt.release();
            }
            this.m2DFilterOpt = new GLSelectiveGaussianBlurFilterOpt(this.mTexType);
            bundle.putInt("texture_type", 3553);
            this.m2DFilterOpt.init(bundle);
            GLSelectiveGaussianBlurFilterOpt gLSelectiveGaussianBlurFilterOpt2 = this.m2DFilterOpt;
            gLSelectiveGaussianBlurFilterOpt2.mEnableSecondPass = false;
            gLSelectiveGaussianBlurFilterOpt2.setParentRender(this.mParentRender);
            this.m2DFilterOpt.setOption(20006, 0);
            GLSelectiveGaussianBlurFilterOptMerge gLSelectiveGaussianBlurFilterOptMerge = this.mGLSelectiveGaussianBlurFilterOptMerge;
            if (gLSelectiveGaussianBlurFilterOptMerge != null) {
                gLSelectiveGaussianBlurFilterOptMerge.release();
                this.mGLSelectiveGaussianBlurFilterOptMerge = null;
            }
            GLSelectiveGaussianBlurFilterOptMerge gLSelectiveGaussianBlurFilterOptMerge2 = new GLSelectiveGaussianBlurFilterOptMerge(this.mTexType);
            this.mGLSelectiveGaussianBlurFilterOptMerge = gLSelectiveGaussianBlurFilterOptMerge2;
            gLSelectiveGaussianBlurFilterOptMerge2.setParentRender(this.mParentRender);
            this.mGLSelectiveGaussianBlurFilterOptMerge.init(bundle);
            this.mGauBlurHaveSucessful = false;
            this.mGauBlurControlNum = bundle.getInt("s_gau_blur_conr_num", 2);
            this.mCount = 0;
        }
        this.mInTextureTarget = i3;
        int i5 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init,texFormat:");
        sb.append(this.mInTextureTarget);
        TextureRenderLog.i(i5, str, StringBuilderCache.release(sb));
        return 0;
    }

    private FrameBuffer getFrameBuffer(int i, FrameBuffer frameBuffer) {
        if (this.mDisableOpt && i >= this.mRenderPasses - 1 && this.mRenderToScreen) {
            return null;
        }
        return frameBuffer;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0085 A[LOOP:0: B:28:0x0085->B:86:0x0085, LOOP_START, PHI: r2 r5
      0x0085: PHI (r2v15 com.ss.texturerender.effect.EffectTexture) = (r2v14 com.ss.texturerender.effect.EffectTexture), (r2v17 com.ss.texturerender.effect.EffectTexture) binds: [B:27:0x0083, B:86:0x0085] A[DONT_GENERATE, DONT_INLINE]
      0x0085: PHI (r5v6 float[]) = (r5v5 float[]), (r5v7 float[]) binds: [B:27:0x0083, B:86:0x0085] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.texturerender.effect.AbsEffect
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.ss.texturerender.effect.EffectTexture process(com.ss.texturerender.effect.EffectTexture r9, com.ss.texturerender.effect.FrameBuffer r10) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.GLSelectiveGaussianBlurFilter3.process(com.ss.texturerender.effect.EffectTexture, com.ss.texturerender.effect.FrameBuffer):com.ss.texturerender.effect.EffectTexture");
    }
}
