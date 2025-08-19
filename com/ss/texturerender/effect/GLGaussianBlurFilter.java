package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;

/* loaded from: classes47.dex */
public class GLGaussianBlurFilter extends GLDefaultFilter {
    public int mBlurRadius;
    public int mBlurRadiusLoc;
    public float mGaussianAlpha;
    public int mGaussianAlphaLoc;
    public float[] mGaussianWeights;
    public int mGaussianWeightsLoc;
    public boolean mIsGaussianWeightsSet;
    public int mProcessStage;
    public float mScaleRatio;
    public float mSigma;
    public int mTexH;
    public int mTexW;
    public float mTexelHeightOffset;
    public int mTexelOffsetLoc;
    public float mTexelWidthOffset;
    public final String vertexDefaultShader;

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameAfter() {
        if (this.mGaussianAlpha < 1.0f) {
            GLES20.glDisable(3042);
            return 0;
        }
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        if (!this.mIsGaussianWeightsSet) {
            int i = this.mGaussianWeightsLoc;
            if (i >= 0) {
                GLES20.glUniform1fv(i, this.mBlurRadius + 1, this.mGaussianWeights, 0);
            }
            int i2 = this.mBlurRadiusLoc;
            if (i2 >= 0) {
                GLES20.glUniform1i(i2, this.mBlurRadius);
            }
            this.mIsGaussianWeightsSet = true;
        }
        int i3 = this.mBlurRadiusLoc;
        if (i3 >= 0) {
            GLES20.glUniform1i(i3, this.mBlurRadius);
        }
        int i4 = this.mTexelOffsetLoc;
        if (i4 >= 0) {
            GLES20.glUniform2f(i4, this.mTexelWidthOffset, this.mTexelHeightOffset);
        }
        float f = this.mGaussianAlpha;
        if (f < 1.0f) {
            int i5 = this.mGaussianAlphaLoc;
            if (i5 >= 0) {
                GLES20.glUniform1f(i5, f);
            }
            GLES20.glEnable(3042);
            GLES20.glBlendFunc(770, 771);
        }
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i != 11001) {
            return super.getStringOption(i);
        }
        return "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float gaussianWeights[44];\nuniform int radius;\nuniform vec2 texelOffset;\nuniform float gaussianAlpha;\nvoid main() {\n    vec4 sum = texture2D(sTexture, vTextureCoord) * gaussianWeights[0];\n    for (int i = 1; i <= radius; i++) {\n        vec2 stepOffset = vec2(texelOffset.x * float(i), texelOffset.y * float(i));\n        sum += texture2D(sTexture, vTextureCoord + stepOffset) * gaussianWeights[i];\n        sum += texture2D(sTexture, vTextureCoord - stepOffset) * gaussianWeights[i];\n    }\n    gl_FragColor = vec4(sum.rgb, gaussianAlpha);\n}\n";
    }

    public GLGaussianBlurFilter(int i) {
        super(i, 10);
        this.vertexDefaultShader = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float gaussianWeights[44];\nuniform int radius;\nuniform vec2 texelOffset;\nuniform float gaussianAlpha;\nvoid main() {\n    vec4 sum = texture2D(sTexture, vTextureCoord) * gaussianWeights[0];\n    for (int i = 1; i <= radius; i++) {\n        vec2 stepOffset = vec2(texelOffset.x * float(i), texelOffset.y * float(i));\n        sum += texture2D(sTexture, vTextureCoord + stepOffset) * gaussianWeights[i];\n        sum += texture2D(sTexture, vTextureCoord - stepOffset) * gaussianWeights[i];\n    }\n    gl_FragColor = vec4(sum.rgb, gaussianAlpha);\n}\n";
        this.mSigma = 2.0f;
        this.mGaussianWeightsLoc = -1;
        this.mTexelOffsetLoc = -1;
        this.mBlurRadiusLoc = -1;
        this.mGaussianAlphaLoc = -1;
        this.mGaussianAlpha = 1.0f;
        this.mProcessStage = -1;
        this.mOrder = 6;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new GLGaussianBlurFilter");
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        if (super.init(bundle) != 0) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.notifyInitError(10, this.mEffectType, "super.init(bundle) != TR_OK");
                return -1;
            }
            return -1;
        }
        this.mGaussianWeightsLoc = GLES20.glGetUniformLocation(this.mProgram, "gaussianWeights");
        this.mTexelOffsetLoc = GLES20.glGetUniformLocation(this.mProgram, "texelOffset");
        this.mBlurRadiusLoc = GLES20.glGetUniformLocation(this.mProgram, "radius");
        this.mGaussianAlphaLoc = GLES20.glGetUniformLocation(this.mProgram, "gaussianAlpha");
        float f = bundle.getFloat("strength", -1.0f);
        if (f > 1.0f) {
            updateGaussianWeights(f);
        } else {
            updateGaussianWeights(2.0f);
        }
        this.mGaussianAlpha = bundle.getFloat("alpha", 1.0f);
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "GLGaussianBlurFilter init");
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle != null && this.mEffectType == bundle.getInt("effect_type")) {
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setOption:");
            sb.append(bundle);
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
            if (bundle.getInt("action") == 20) {
                float f = bundle.getFloat("float_value", -1.0f);
                if (f != this.mSigma && f > 0.0f) {
                    updateGaussianWeights(f);
                    int i2 = this.mTexType;
                    String str2 = this.LOG_TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("set strength:");
                    sb2.append(this.mSigma);
                    TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb2));
                }
            }
        }
    }

    private void updateGaussianWeights(float f) {
        float fMax = Math.max(Math.min(f, 26.0f), 1.0f);
        this.mSigma = fMax;
        this.mBlurRadius = (int) Math.floor(Math.sqrt(Math.pow(fMax, 2.0d) * (-2.0d) * Math.log(0.00390625f * Math.sqrt(Math.pow(this.mSigma, 2.0d) * 6.283185307179586d))));
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateGaussianWeights sigma:");
        sb.append(this.mSigma);
        sb.append(",mBlurRadius:");
        sb.append(this.mBlurRadius);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        this.mGaussianWeights = new float[this.mBlurRadius + 1];
        for (int i2 = 0; i2 <= this.mBlurRadius; i2++) {
            this.mGaussianWeights[i2] = (float) getGaussianWeight(this.mSigma, i2);
        }
        float f2 = this.mGaussianWeights[0];
        for (int i3 = 1; i3 <= this.mBlurRadius; i3++) {
            f2 += this.mGaussianWeights[i3] * 2.0f;
        }
        for (int i4 = 0; i4 <= this.mBlurRadius; i4++) {
            float[] fArr = this.mGaussianWeights;
            fArr[i4] = fArr[i4] / f2;
        }
        this.mIsGaussianWeightsSet = false;
    }

    private double getGaussianWeight(float f, int i) {
        double d = f;
        return (1.0d / Math.sqrt(Math.pow(d, 2.0d) * 6.283185307179586d)) * Math.exp((-Math.pow(i, 2.0d)) / (Math.pow(d, 2.0d) * 2.0d));
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        if (this.mSigma == 1.0f) {
            return effectTexture;
        }
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.currentEffectProcessBegin(this.mEffectType);
        }
        EffectTexture effectTextureProcessWithTwoPass = processWithTwoPass(effectTexture, frameBuffer, true, false, true, false);
        VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
        if (videoSurfaceTexture2 != null) {
            videoSurfaceTexture2.currentEffectProcessEnd(this.mEffectType);
        }
        return effectTextureProcessWithTwoPass;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float f) {
        if (i == 20 && f != this.mSigma) {
            updateGaussianWeights(f);
            int i2 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set strength:");
            sb.append(this.mSigma);
            TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        }
    }

    public EffectTexture processWithTwoPass(EffectTexture effectTexture, FrameBuffer frameBuffer, boolean z, boolean z2, boolean z3, boolean z4) {
        if (this.mTexH != effectTexture.getHeight() || this.mTexW != effectTexture.getWidth()) {
            this.mTexW = effectTexture.getWidth();
            this.mTexH = effectTexture.getHeight();
            float fSqrt = (float) Math.sqrt(((this.mTexW * 1.0f) * r3) / 172800.0f);
            this.mScaleRatio = fSqrt;
            this.mScaleRatio = Math.max(fSqrt, 1.0f);
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tex w:");
            sb.append(this.mTexW);
            sb.append(",h:");
            sb.append(this.mTexH);
            sb.append(",ratio:");
            sb.append(this.mScaleRatio);
            TextureRenderLog.d(i, str, StringBuilderCache.release(sb));
        }
        int i2 = this.mProcessStage;
        if (i2 != -1 && i2 != 0) {
            if (z4) {
                this.mTexelWidthOffset = (1.0f / effectTexture.getWidth()) * this.mScaleRatio;
                this.mTexelHeightOffset = 0.0f;
            } else {
                this.mTexelWidthOffset = 0.0f;
                this.mTexelHeightOffset = (1.0f / effectTexture.getHeight()) * this.mScaleRatio;
            }
        } else if (z4) {
            this.mTexelWidthOffset = 0.0f;
            this.mTexelHeightOffset = (1.0f / effectTexture.getHeight()) * this.mScaleRatio;
        } else {
            this.mTexelWidthOffset = (1.0f / effectTexture.getWidth()) * this.mScaleRatio;
            this.mTexelHeightOffset = 0.0f;
        }
        EffectTexture effectTextureProcess = super.process(effectTexture, frameBuffer, Boolean.valueOf(z3));
        if (z) {
            this.mTexelWidthOffset = 0.0f;
            this.mTexelHeightOffset = (1.0f / effectTexture.getHeight()) * this.mScaleRatio;
            if (z2) {
                super.process(effectTextureProcess, null, Boolean.valueOf(z3));
                return null;
            }
            return super.process(effectTextureProcess, frameBuffer, Boolean.valueOf(z3));
        }
        return effectTextureProcess;
    }
}
