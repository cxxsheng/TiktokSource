package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.effect.EffectTexture;

/* loaded from: classes47.dex */
public class GLSelectiveGaussianBlurFilterOptMerge extends GLDefaultFilter {
    public float mEdgeSize;
    public int mEdgeSizeLoc;
    public boolean mEnableOptVer2;
    public int mGaussBlurTexLoc;
    public EffectTexture mGaussianBlurTex;
    public int mHeightFit;
    public int mHeightFitLoc;
    public int mHeightFitLocV;
    public float[] mLayoutCoord;
    public int mLayoutCoordLoc;
    public int mMiddleLoc;
    public float mOffsetPixelInGauBlurTex;
    public int mOffsetPixelLoc;
    public int mSurfaceHeight;
    public int mSurfaceWidth;
    public final String selectiveGaussianBlurMergeShader;
    public final String selectiveGaussianBlurVertexMergeShader;

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameAfter() {
        GLES20.glBindTexture(this.mInTextureTarget, 0);
        return super.onDrawFrameAfter();
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        float height;
        int i = this.mHeightFitLoc;
        if (i >= 0) {
            GLES20.glUniform1i(i, this.mHeightFit);
        }
        if (this.mGaussBlurTexLoc >= 0) {
            GLES20.glActiveTexture(33985);
            GLES20.glBindTexture(this.mInTextureTarget, this.mGaussianBlurTex.getTexID());
            GLES20.glUniform1i(this.mGaussBlurTexLoc, 1);
        }
        int i2 = this.mLayoutCoordLoc;
        if (i2 >= 0) {
            float[] fArr = this.mLayoutCoord;
            GLES20.glUniform4f(i2, fArr[0], fArr[1], fArr[2], fArr[3]);
        }
        int i3 = this.mEdgeSizeLoc;
        if (i3 >= 0) {
            GLES20.glUniform1f(i3, this.mEdgeSize / this.mSurfaceHeight);
        }
        float f = 0.0f;
        if (this.mOffsetPixelLoc >= 0) {
            EffectTexture effectTexture = this.mGaussianBlurTex;
            if (effectTexture != null && this.mHeightFit == 1 && effectTexture.getHeight() != 0) {
                height = (1.0f / this.mGaussianBlurTex.getHeight()) * this.mOffsetPixelInGauBlurTex;
            } else {
                height = 0.0f;
            }
            GLES20.glUniform1f(this.mOffsetPixelLoc, height);
        }
        GLES20.glUniform1i(this.mHeightFitLocV, this.mHeightFit);
        if (this.mEnableOptVer2) {
            f = 0.5f;
        } else {
            float[] fArr2 = this.mLayoutCoord;
            float f2 = fArr2[3];
            if (1.0f - f2 > 0.0f) {
                f = fArr2[1] / (1.0f - f2);
            }
        }
        GLES20.glUniform1f(this.mMiddleLoc, f);
        return super.onDrawFrameBefore();
    }

    public void setGaussianBlurTexture(EffectTexture effectTexture) {
        this.mGaussianBlurTex = effectTexture;
    }

    public void setLayoutCoord(float[] fArr) {
        this.mLayoutCoord = fArr;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i != 11000) {
            if (i != 11001) {
                return super.getStringOption(i);
            }
            return "precision mediump float;     \nvarying vec2 vTextureCoord;     \nuniform sampler2D sTexture;     \nuniform sampler2D sTextureGauBlur;    \nuniform float edgeSize; //gaublur gradient length     \nuniform int heightFit;     \nvarying vec2 mapTex1Coord;\nvarying vec4 mapTex2Coord;\nvarying vec4 boxlbrt;\nfloat gaussPersent(float v, float middleValude, float edge) { \n    return smoothstep(0.0, edge, abs(v - middleValude)); \n} \n// return 1 if v inside the box, return 0 otherwise     \nfloat insideBox(vec2 v, vec2 bottomLeft, vec2 topRight) {     \n    vec2 s = step(bottomLeft, v) - (vec2(1.0,1.0) - step(v, topRight)); \n    return s.x * s.y;           \n}    \nvoid main() {  \n \tif (heightFit == 1)\n    {   \n        if (insideBox(vTextureCoord, vec2(boxlbrt.xy), vec2(boxlbrt.zw)) > 0.5) {   \n            gl_FragColor = texture2D(sTexture, mapTex1Coord); \n            return;\n        } else {   \n             if (mapTex1Coord.y < 0.0) {   \n                vec4 gauColor = texture2D(sTextureGauBlur, vec2(mapTex2Coord.x, mapTex2Coord.y)); \n                vec4 originalColor = texture2D(sTexture, mapTex1Coord); \n                float gauPersent = gaussPersent(mapTex1Coord.y,0.0,edgeSize); \n                gl_FragColor = gauPersent * gauColor + (1.0 - gauPersent) * originalColor; \n                return;   \n            } else if (mapTex1Coord.y >= 1.0) {   \n                vec4 gauColor = texture2D(sTextureGauBlur, vec2(mapTex2Coord.z, mapTex2Coord.w));  \n                vec4 originalColor = texture2D(sTexture, mapTex1Coord); \n                float gauPersent = gaussPersent(mapTex1Coord.y,1.0,edgeSize); \n                gl_FragColor = gauPersent * gauColor + (1.0 - gauPersent) * originalColor; \n                return;   \n            }              \n        }   \n    } else {\n    \t gl_FragColor = texture2D(sTexture, vTextureCoord);             \n    }        \n}\n";
        }
        return "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec2 mapTex1Coord;\nvarying vec4 mapTex2Coord;\nuniform vec4 layoutCoord;//x,y,w,h\nuniform int heightFitV;//SurfaceRatio > TexRatio\nuniform float middle;\nuniform float offsetPixel; \nvarying float middleF;\nvarying vec4 boxlbrt;\n\nvoid main() {\n\tgl_Position =  aPosition;\n\tvTextureCoord = aTextureCoord.xy;\n\tmapTex1Coord = vec2((vTextureCoord.x - layoutCoord.x) / layoutCoord.z, (vTextureCoord.y - layoutCoord.y) / layoutCoord.w);\n\tvec4 gauTexCoord = vec4(aTextureCoord.xy,aTextureCoord.xy);\n\tif (heightFitV == 1) {\n\t\tgauTexCoord.y = vTextureCoord.y / layoutCoord.y * middle - offsetPixel;\n\t\tgauTexCoord.w = (vTextureCoord.y - layoutCoord.y - layoutCoord.w) / (1.0 - layoutCoord.y - layoutCoord.w) * (1.0 - middle) + middle + offsetPixel;\n\t}\n\tboxlbrt = vec4(layoutCoord.x, layoutCoord.y,layoutCoord.x + layoutCoord.z, layoutCoord.y + layoutCoord.w);\n\tmapTex2Coord = gauTexCoord;\n}";
    }

    public GLSelectiveGaussianBlurFilterOptMerge(int i) {
        super(i, 15);
        this.selectiveGaussianBlurVertexMergeShader = "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec2 mapTex1Coord;\nvarying vec4 mapTex2Coord;\nuniform vec4 layoutCoord;//x,y,w,h\nuniform int heightFitV;//SurfaceRatio > TexRatio\nuniform float middle;\nuniform float offsetPixel; \nvarying float middleF;\nvarying vec4 boxlbrt;\n\nvoid main() {\n\tgl_Position =  aPosition;\n\tvTextureCoord = aTextureCoord.xy;\n\tmapTex1Coord = vec2((vTextureCoord.x - layoutCoord.x) / layoutCoord.z, (vTextureCoord.y - layoutCoord.y) / layoutCoord.w);\n\tvec4 gauTexCoord = vec4(aTextureCoord.xy,aTextureCoord.xy);\n\tif (heightFitV == 1) {\n\t\tgauTexCoord.y = vTextureCoord.y / layoutCoord.y * middle - offsetPixel;\n\t\tgauTexCoord.w = (vTextureCoord.y - layoutCoord.y - layoutCoord.w) / (1.0 - layoutCoord.y - layoutCoord.w) * (1.0 - middle) + middle + offsetPixel;\n\t}\n\tboxlbrt = vec4(layoutCoord.x, layoutCoord.y,layoutCoord.x + layoutCoord.z, layoutCoord.y + layoutCoord.w);\n\tmapTex2Coord = gauTexCoord;\n}";
        this.selectiveGaussianBlurMergeShader = "precision mediump float;     \nvarying vec2 vTextureCoord;     \nuniform sampler2D sTexture;     \nuniform sampler2D sTextureGauBlur;    \nuniform float edgeSize; //gaublur gradient length     \nuniform int heightFit;     \nvarying vec2 mapTex1Coord;\nvarying vec4 mapTex2Coord;\nvarying vec4 boxlbrt;\nfloat gaussPersent(float v, float middleValude, float edge) { \n    return smoothstep(0.0, edge, abs(v - middleValude)); \n} \n// return 1 if v inside the box, return 0 otherwise     \nfloat insideBox(vec2 v, vec2 bottomLeft, vec2 topRight) {     \n    vec2 s = step(bottomLeft, v) - (vec2(1.0,1.0) - step(v, topRight)); \n    return s.x * s.y;           \n}    \nvoid main() {  \n \tif (heightFit == 1)\n    {   \n        if (insideBox(vTextureCoord, vec2(boxlbrt.xy), vec2(boxlbrt.zw)) > 0.5) {   \n            gl_FragColor = texture2D(sTexture, mapTex1Coord); \n            return;\n        } else {   \n             if (mapTex1Coord.y < 0.0) {   \n                vec4 gauColor = texture2D(sTextureGauBlur, vec2(mapTex2Coord.x, mapTex2Coord.y)); \n                vec4 originalColor = texture2D(sTexture, mapTex1Coord); \n                float gauPersent = gaussPersent(mapTex1Coord.y,0.0,edgeSize); \n                gl_FragColor = gauPersent * gauColor + (1.0 - gauPersent) * originalColor; \n                return;   \n            } else if (mapTex1Coord.y >= 1.0) {   \n                vec4 gauColor = texture2D(sTextureGauBlur, vec2(mapTex2Coord.z, mapTex2Coord.w));  \n                vec4 originalColor = texture2D(sTexture, mapTex1Coord); \n                float gauPersent = gaussPersent(mapTex1Coord.y,1.0,edgeSize); \n                gl_FragColor = gauPersent * gauColor + (1.0 - gauPersent) * originalColor; \n                return;   \n            }              \n        }   \n    } else {\n    \t gl_FragColor = texture2D(sTexture, vTextureCoord);             \n    }        \n}\n";
        this.mEdgeSize = 20.0f;
        this.mLayoutCoordLoc = -1;
        this.mEdgeSizeLoc = -1;
        this.mHeightFitLoc = -1;
        this.mGaussBlurTexLoc = -1;
        this.mOffsetPixelLoc = -1;
        this.mSurfaceHeight = -1;
        this.mSurfaceWidth = -1;
        this.mHeightFitLocV = -1;
        this.mMiddleLoc = -1;
        this.mOrder = 6;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new GLGaussianBlurFilterMerge");
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        this.mInTextureTarget = 3553;
        this.mEnableOptVer2 = bundle.getBoolean("dy_gauss_opt_ver2", false);
        this.mEdgeSize = bundle.getFloat("edge_size", 0.01f);
        if (this.mEnableOptVer2) {
            this.mOffsetPixelInGauBlurTex = bundle.getFloat("offset_pixel", 0.0f);
        } else {
            this.mOffsetPixelInGauBlurTex = bundle.getFloat("offset_pixel", 1.0f);
        }
        if (this.mLayoutCoord == null) {
            this.mLayoutCoord = new float[4];
        }
        int iInit = super.init(bundle);
        if (iInit == 0) {
            this.mLayoutCoordLoc = GLES20.glGetUniformLocation(this.mProgram, "layoutCoord");
            this.mEdgeSizeLoc = GLES20.glGetUniformLocation(this.mProgram, "edgeSize");
            this.mHeightFitLoc = GLES20.glGetUniformLocation(this.mProgram, "heightFit");
            this.mGaussBlurTexLoc = GLES20.glGetUniformLocation(this.mProgram, "sTextureGauBlur");
            this.mOffsetPixelLoc = GLES20.glGetUniformLocation(this.mProgram, "offsetPixel");
            this.mHeightFitLocV = GLES20.glGetUniformLocation(this.mProgram, "heightFitV");
            this.mMiddleLoc = GLES20.glGetUniformLocation(this.mProgram, "middle");
        }
        GLES20.glUseProgram(this.mProgram);
        return iInit;
    }

    public void updateSurfaceViewPortSize(int i, int i2) {
        this.mSurfaceWidth = i;
        this.mSurfaceHeight = i2;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        if (this.mEnableOptVer2) {
            EffectTexture.TextureWrapType textureWrapType = EffectTexture.TextureWrapType.WRAP_MIRRORED_REPEAT;
            effectTexture.switchWrapType(textureWrapType, textureWrapType);
        }
        return super.process(effectTexture, frameBuffer);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int updateRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int i = this.mSurfaceWidth;
        this.mViewPortWidth = i;
        int i2 = this.mSurfaceHeight;
        this.mViewPortHeight = i2;
        this.mViewPortY = 0;
        this.mViewPortX = 0;
        this.mOutTexHeight = i2;
        this.mOutTexWidth = i;
        return 0;
    }
}
