package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;

/* loaded from: classes47.dex */
public class GLSelectiveGaussianBlurFilterOpt extends GLGaussianBlurFilter {
    public final String fragmentShaderEmptyFunc;
    public final String fragmentShaderGaussianFunc;
    public final String fragmentShaderMainFunc;
    public final String fragmentShaderParam;
    public float mDisplayHeight;
    public float mDisplayWidth;
    public float mDisplayX;
    public float mDisplayY;
    public boolean mEnableOptVer2;
    public boolean mEnableSecondPass;
    public EffectTexture mFirstGauBlurTexture;
    public int mGauBlurLongTexLength;
    public int mGaussianBlurTexHeight;
    public int mGaussianBlurTexWidth;
    public int mHeightFit;
    public int mHeightFitLoc;
    public int mHeightFitLocV;
    public int mInTexHeight;
    public int mInTexWidth;
    public float[] mLayoutCoord;
    public int mLayoutCoordLoc;
    public int mMiddleLoc;
    public int mProcessStageLoc;
    public int mProcessStageLocV;
    public EffectTexture mSecondGauBlurTexture;
    public int mSurfaceHeight;
    public int mSurfaceWidth;
    public final String vertexShaderParam;

    public EffectTexture getSecondGauBlurTexture() {
        return this.mSecondGauBlurTexture;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        EffectTexture effectTexture = this.mFirstGauBlurTexture;
        if (effectTexture != null) {
            _releaseEffectTex(effectTexture);
            this.mFirstGauBlurTexture = null;
        }
        EffectTexture effectTexture2 = this.mSecondGauBlurTexture;
        if (effectTexture2 != null) {
            _releaseEffectTex(effectTexture2);
            this.mSecondGauBlurTexture = null;
        }
        return super.release();
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public EffectTexture genTexture() {
        if (this.mGaussianBlurTexWidth == 0 || this.mGaussianBlurTexHeight == 0) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "gaussianBlur size invaild");
        }
        int i = this.mProcessStage;
        if (i == 0) {
            EffectTexture effectTexture = this.mFirstGauBlurTexture;
            if (effectTexture == null || effectTexture.getWidth() != this.mGaussianBlurTexWidth || this.mFirstGauBlurTexture.getHeight() != this.mGaussianBlurTexHeight) {
                EffectTexture effectTexture2 = this.mFirstGauBlurTexture;
                if (effectTexture2 != null) {
                    _releaseEffectTex(effectTexture2);
                    this.mFirstGauBlurTexture = null;
                }
                VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                if (videoSurfaceTexture != null) {
                    this.mFirstGauBlurTexture = _genTexture(this.mGaussianBlurTexWidth, this.mGaussianBlurTexHeight, videoSurfaceTexture.getIntOption(130), this.mOutTexRect);
                } else {
                    this.mFirstGauBlurTexture = _genTexture(this.mGaussianBlurTexWidth, this.mGaussianBlurTexHeight, this.mOutTexRect);
                }
            }
            return this.mFirstGauBlurTexture;
        }
        if (i != 1) {
            return null;
        }
        EffectTexture effectTexture3 = this.mSecondGauBlurTexture;
        if (effectTexture3 == null || effectTexture3.getWidth() != this.mGaussianBlurTexWidth || this.mSecondGauBlurTexture.getHeight() != this.mGaussianBlurTexHeight) {
            EffectTexture effectTexture4 = this.mSecondGauBlurTexture;
            if (effectTexture4 != null) {
                _releaseEffectTex(effectTexture4);
                this.mSecondGauBlurTexture = null;
            }
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                this.mSecondGauBlurTexture = _genTexture(this.mGaussianBlurTexWidth, this.mGaussianBlurTexHeight, videoSurfaceTexture2.getIntOption(130), this.mOutTexRect);
            } else {
                this.mSecondGauBlurTexture = _genTexture(this.mGaussianBlurTexWidth, this.mGaussianBlurTexHeight, this.mOutTexRect);
            }
        }
        return this.mSecondGauBlurTexture;
    }

    @Override // com.ss.texturerender.effect.GLGaussianBlurFilter, com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        float f = 0.0f;
        if (this.mProcessStage == 0) {
            float f2 = this.mDisplayX;
            if (f2 < 0.0f) {
                updateLayoutCoord((this.mSurfaceHeight * 1.0f) / this.mSurfaceWidth, (this.mInTexHeight * 1.0f) / this.mInTexWidth, 0, this.mLayoutAspectRatio, this.mLayoutCoord);
            } else {
                float[] fArr = this.mLayoutCoord;
                fArr[0] = f2;
                fArr[1] = this.mDisplayY;
                fArr[2] = this.mDisplayWidth;
                fArr[3] = this.mDisplayHeight;
            }
        }
        int i = this.mLayoutCoordLoc;
        float[] fArr2 = this.mLayoutCoord;
        GLES20.glUniform4f(i, fArr2[0], fArr2[1], fArr2[2], fArr2[3]);
        int i2 = this.mProcessStageLoc;
        if (i2 >= 0) {
            GLES20.glUniform1i(i2, this.mProcessStage);
            GLES20.glUniform1i(this.mProcessStageLocV, this.mProcessStage);
        }
        GLES20.glUniform1i(this.mHeightFitLoc, this.mHeightFit);
        GLES20.glUniform1i(this.mHeightFitLocV, this.mHeightFit);
        if (this.mEnableOptVer2) {
            f = 0.5f;
        } else {
            float[] fArr3 = this.mLayoutCoord;
            float f3 = fArr3[3];
            if (1.0f - f3 > 0.0f) {
                f = fArr3[1] / (1.0f - f3);
            }
        }
        GLES20.glUniform1f(this.mMiddleLoc, f);
        int i3 = this.mTexType;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("filter glDrawArrays before,type:");
        sb.append(this.mEffectType);
        TexGLUtils.checkGLError(i3, StringBuilderCache.release(sb));
        return super.onDrawFrameBefore();
    }

    private void _releaseEffectTex(EffectTexture effectTexture) {
        if (effectTexture != null) {
            TexGLUtils.deleteTexture(effectTexture.getTexID());
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onTextureReturn delTex:");
            sb.append(effectTexture);
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        }
    }

    public GLSelectiveGaussianBlurFilterOpt(int i) {
        super(i);
        this.vertexShaderParam = "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec4 vTextureCoordGau;\nuniform vec4 layoutCoord;//x,y,w,h\nuniform int processStageV;//0:stage1;1:stage2\nuniform int heightFitV;//SurfaceRatio > TexRatio\nuniform float middle;\nvarying float middleF;\nvoid main() {\n \tgl_Position =  aPosition;\n\tvTextureCoord = aTextureCoord.xy;\n\tvec4 realCoord = vec4(aTextureCoord.xy,aTextureCoord.xy);\n\tif (processStageV == 0) {\n\t\tif (heightFitV == 1) {\n\t\t\tfloat ycoordb = -(((vTextureCoord.y / middle * layoutCoord.y) - layoutCoord.y) / layoutCoord.w);\n\t\t\tfloat ycoordt =  2.0 - ((((vTextureCoord.y - middle) / (1.0 - middle) * (1.0 - layoutCoord.y - layoutCoord.w) + (layoutCoord.y + layoutCoord.w)) -layoutCoord.y) / layoutCoord.w);\n\t\t\trealCoord.y = ycoordb;\n\t\t\trealCoord.w = ycoordt;\n\t\t}\n\t}\n\tmiddleF = middle;\n\tvTextureCoordGau = realCoord;\n}\n";
        this.fragmentShaderParam = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float gaussianAlpha;\nuniform int processStage;//0:stage1;1:stage2\nuniform int heightFit;//SurfaceRatio > TexRatio\nvarying vec4 vTextureCoordGau;\nvarying float middleF;";
        this.fragmentShaderMainFunc = " void main() {\n     vec2 resetCoord = vec2(vTextureCoord.x, vTextureCoord.y);\n    if (processStage == 0)\n    {\n        if (heightFit == 1) {\n            if (vTextureCoord.y <= middleF) {\n                resetCoord = vec2(vTextureCoordGau.x, vTextureCoordGau.y);\n            } else {\n                resetCoord = vec2(vTextureCoordGau.z, vTextureCoordGau.w);\n            }\n        } else {\n            resetCoord = vec2(vTextureCoord.x, vTextureCoord.y);\n        }\n    }\n    vec4 oriColor = texture2D(sTexture, resetCoord);\n    gl_FragColor = gaussianBlurKernel(oriColor, resetCoord);\n }";
        this.fragmentShaderGaussianFunc = "uniform float gaussianWeights[44];\nuniform int radius;\nuniform vec2 texelOffset;\nvec4 gaussianBlurKernel(vec4 oriColor, vec2 texCoord) {\n    int curRadius = radius;\n    vec4 sum = oriColor * gaussianWeights[0];\n    for (int i = 1; i <= curRadius; i++) {\n        vec2 stepOffset = vec2(texelOffset.x * float(i), texelOffset.y * float(i));\n        sum += texture2D(sTexture, texCoord + stepOffset) * gaussianWeights[i];\n        sum += texture2D(sTexture, texCoord - stepOffset) * gaussianWeights[i];\n    }\n    return sum;\n}\n";
        this.fragmentShaderEmptyFunc = "vec4 gaussianBlurKernel(vec4 oriColor, vec2 texCoord) {\n    return oriColor;\n}\n";
        this.mDisplayX = -1.0f;
        this.mLayoutCoordLoc = -1;
        this.mProcessStageLoc = -1;
        this.mProcessStageLocV = -1;
        this.mInTexHeight = -1;
        this.mInTexWidth = -1;
        this.mSurfaceHeight = -1;
        this.mSurfaceWidth = -1;
        this.mGauBlurLongTexLength = 320;
        this.mHeightFitLoc = -1;
        this.mHeightFitLocV = -1;
        this.mMiddleLoc = -1;
        this.mEffectType = 15;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new GLSelectiveGaussianBlurFilter");
    }

    @Override // com.ss.texturerender.effect.GLGaussianBlurFilter, com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i != 11000) {
            if (i != 11001) {
                return super.getStringOption(i);
            }
            if (this.mSigma == 1.0f) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float gaussianAlpha;\nuniform int processStage;//0:stage1;1:stage2\nuniform int heightFit;//SurfaceRatio > TexRatio\nvarying vec4 vTextureCoordGau;\nvarying float middleF;");
                sb.append("vec4 gaussianBlurKernel(vec4 oriColor, vec2 texCoord) {\n    return oriColor;\n}\n");
                sb.append(" void main() {\n     vec2 resetCoord = vec2(vTextureCoord.x, vTextureCoord.y);\n    if (processStage == 0)\n    {\n        if (heightFit == 1) {\n            if (vTextureCoord.y <= middleF) {\n                resetCoord = vec2(vTextureCoordGau.x, vTextureCoordGau.y);\n            } else {\n                resetCoord = vec2(vTextureCoordGau.z, vTextureCoordGau.w);\n            }\n        } else {\n            resetCoord = vec2(vTextureCoord.x, vTextureCoord.y);\n        }\n    }\n    vec4 oriColor = texture2D(sTexture, resetCoord);\n    gl_FragColor = gaussianBlurKernel(oriColor, resetCoord);\n }");
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float gaussianAlpha;\nuniform int processStage;//0:stage1;1:stage2\nuniform int heightFit;//SurfaceRatio > TexRatio\nvarying vec4 vTextureCoordGau;\nvarying float middleF;");
            sb2.append("uniform float gaussianWeights[44];\nuniform int radius;\nuniform vec2 texelOffset;\nvec4 gaussianBlurKernel(vec4 oriColor, vec2 texCoord) {\n    int curRadius = radius;\n    vec4 sum = oriColor * gaussianWeights[0];\n    for (int i = 1; i <= curRadius; i++) {\n        vec2 stepOffset = vec2(texelOffset.x * float(i), texelOffset.y * float(i));\n        sum += texture2D(sTexture, texCoord + stepOffset) * gaussianWeights[i];\n        sum += texture2D(sTexture, texCoord - stepOffset) * gaussianWeights[i];\n    }\n    return sum;\n}\n");
            sb2.append(" void main() {\n     vec2 resetCoord = vec2(vTextureCoord.x, vTextureCoord.y);\n    if (processStage == 0)\n    {\n        if (heightFit == 1) {\n            if (vTextureCoord.y <= middleF) {\n                resetCoord = vec2(vTextureCoordGau.x, vTextureCoordGau.y);\n            } else {\n                resetCoord = vec2(vTextureCoordGau.z, vTextureCoordGau.w);\n            }\n        } else {\n            resetCoord = vec2(vTextureCoord.x, vTextureCoord.y);\n        }\n    }\n    vec4 oriColor = texture2D(sTexture, resetCoord);\n    gl_FragColor = gaussianBlurKernel(oriColor, resetCoord);\n }");
            return StringBuilderCache.release(sb2);
        }
        return "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec4 vTextureCoordGau;\nuniform vec4 layoutCoord;//x,y,w,h\nuniform int processStageV;//0:stage1;1:stage2\nuniform int heightFitV;//SurfaceRatio > TexRatio\nuniform float middle;\nvarying float middleF;\nvoid main() {\n \tgl_Position =  aPosition;\n\tvTextureCoord = aTextureCoord.xy;\n\tvec4 realCoord = vec4(aTextureCoord.xy,aTextureCoord.xy);\n\tif (processStageV == 0) {\n\t\tif (heightFitV == 1) {\n\t\t\tfloat ycoordb = -(((vTextureCoord.y / middle * layoutCoord.y) - layoutCoord.y) / layoutCoord.w);\n\t\t\tfloat ycoordt =  2.0 - ((((vTextureCoord.y - middle) / (1.0 - middle) * (1.0 - layoutCoord.y - layoutCoord.w) + (layoutCoord.y + layoutCoord.w)) -layoutCoord.y) / layoutCoord.w);\n\t\t\trealCoord.y = ycoordb;\n\t\t\trealCoord.w = ycoordt;\n\t\t}\n\t}\n\tmiddleF = middle;\n\tvTextureCoordGau = realCoord;\n}\n";
    }

    @Override // com.ss.texturerender.effect.GLGaussianBlurFilter, com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        this.mInTextureTarget = 3553;
        this.mSigma = bundle.getFloat("strength", -1.0f);
        this.mEnableOptVer2 = bundle.getBoolean("dy_gauss_opt_ver2", false);
        if (this.mLayoutCoord == null) {
            this.mLayoutCoord = new float[4];
        }
        if (bundle.containsKey("x")) {
            this.mDisplayX = bundle.getFloat("x", 0.0f);
            this.mDisplayY = bundle.getFloat("y", 0.0f);
            this.mDisplayWidth = bundle.getFloat("width", 1.0f);
            this.mDisplayHeight = bundle.getFloat("height", 1.0f);
        } else {
            this.mLayoutAspectRatio = bundle.getFloat("aspect_ratio", 0.5f);
        }
        this.mGauBlurLongTexLength = bundle.getInt("s_gau_blur_tex_len", 320);
        int iInit = super.init(bundle);
        if (iInit == 0) {
            this.mLayoutCoordLoc = GLES20.glGetUniformLocation(this.mProgram, "layoutCoord");
            this.mProcessStageLoc = GLES20.glGetUniformLocation(this.mProgram, "processStage");
            this.mHeightFitLoc = GLES20.glGetUniformLocation(this.mProgram, "heightFit");
            this.mProcessStageLocV = GLES20.glGetUniformLocation(this.mProgram, "processStageV");
            this.mHeightFitLocV = GLES20.glGetUniformLocation(this.mProgram, "heightFitV");
            this.mMiddleLoc = GLES20.glGetUniformLocation(this.mProgram, "middle");
        }
        GLES20.glUseProgram(this.mProgram);
        return iInit;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int updateRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        if (this.mProcessStage == 0) {
            cacluGauBlurTexSize((this.mSurfaceHeight * 1.0f) / this.mSurfaceWidth, (this.mInTexHeight * 1.0f) / this.mInTexWidth, 0);
        }
        int i = this.mGaussianBlurTexWidth;
        this.mViewPortWidth = i;
        int i2 = this.mGaussianBlurTexHeight;
        this.mViewPortHeight = i2;
        this.mViewPortX = 0;
        this.mViewPortY = 0;
        this.mOutTexWidth = i;
        this.mOutTexHeight = i2;
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLGaussianBlurFilter, com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        this.mInTexWidth = effectTexture.getWidth();
        this.mInTexHeight = effectTexture.getHeight();
        this.mSurfaceWidth = this.mSurfaceTexture.getViewportWidth();
        int viewportHeight = this.mSurfaceTexture.getViewportHeight();
        this.mSurfaceHeight = viewportHeight;
        if ((viewportHeight * 1.0f) / this.mSurfaceWidth >= (this.mInTexHeight * 1.0f) / this.mInTexWidth) {
            this.mHeightFit = 1;
        } else {
            this.mHeightFit = 0;
        }
        return processWithTwoPass(effectTexture, frameBuffer, false, false, false, true);
    }

    private EffectTexture _genTexture(int i, int i2, Bundle bundle) {
        return _genTexture(i, i2, 6408, 6408, 5121, bundle);
    }

    private void cacluGauBlurTexSize(float f, float f2, int i) {
        if (i == 0 && f >= f2) {
            float f3 = this.mSurfaceHeight;
            int i2 = this.mSurfaceWidth;
            float f4 = f3 - (i2 * f2);
            if (f4 > i2) {
                int i3 = this.mGauBlurLongTexLength;
                this.mGaussianBlurTexHeight = i3;
                this.mGaussianBlurTexWidth = (int) (i3 * (i2 / f4));
            } else {
                int i4 = this.mGauBlurLongTexLength;
                this.mGaussianBlurTexWidth = i4;
                this.mGaussianBlurTexHeight = (int) (i4 * (f4 / i2));
            }
        }
    }

    private EffectTexture _genTexture(int i, int i2, int i3, Bundle bundle) {
        if (i3 >= 10) {
            return _genTexture(i, i2, 32857, 6408, 33640, bundle);
        }
        return _genTexture(i, i2, bundle);
    }

    private void updateLayoutCoord(float f, float f2, int i, float f3, float[] fArr) {
        if (i == 0) {
            if (f >= f2) {
                float f4 = f2 / f;
                fArr[0] = 0.0f;
                fArr[1] = (1.0f - f4) * f3;
                fArr[2] = 1.0f;
                fArr[3] = f4;
                return;
            }
            float f5 = f / f2;
            fArr[0] = (1.0f - f5) * f3;
            fArr[1] = 0.0f;
            fArr[2] = f5;
            fArr[3] = 1.0f;
        }
    }

    private EffectTexture _genTexture(int i, int i2, int i3, int i4, int i5, Bundle bundle) {
        int iGenTexture = TexGLUtils.genTexture(3553);
        GLES20.glBindTexture(3553, iGenTexture);
        GLES20.glTexImage2D(3553, 0, i3, i, i2, 0, i4, i5, null);
        EffectTexture effectTexture = new EffectTexture(null, iGenTexture, i, i2, 3553, i3, i4, i5, bundle);
        int i6 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("genTexture:");
        sb.append(effectTexture.toString());
        TextureRenderLog.i(i6, str, StringBuilderCache.release(sb));
        return effectTexture;
    }
}
