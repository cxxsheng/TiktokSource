package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes47.dex */
public class GLAutoStereoScopyFilter extends GLDefaultFilter {
    public final String fragmentShader;
    public float[] mAlphaTextureVerticesData;
    public int mOffsetsHandle;
    public float[] mSTMatrix;
    public int mSTMatrixHandle;
    public int mVideoNums;
    public final String oesFragmentShader;
    public final String oesVertexShader;
    public final String vertexShader;

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        return effectTexture;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public void initParam() {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(this.mAlphaTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTextureVertices = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(this.mAlphaTextureVerticesData);
        floatBufferAsFloatBuffer.position(0);
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(GLDefaultFilter.mTriangleVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTriangleVertices = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(GLDefaultFilter.mTriangleVerticesData);
        floatBufferAsFloatBuffer2.position(0);
    }

    public GLAutoStereoScopyFilter(int i) {
        super(i, 22);
        this.vertexShader = "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}";
        this.oesVertexShader = "#version 300 es\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}";
        this.fragmentShader = "#version 300 es\nprecision mediump float;\nin vec2 vTextureCoord;\nuniform sampler2D sTexture;\nlayout(location = 0) out vec4 outColor0;\nlayout(location = 1) out vec4 outColor1;\nuniform ivec2 offsets;\nvoid main() {\n    ivec2 texSize = textureSize(sTexture, 0);\n    ivec2 leftTexCoord = ivec2(int(vTextureCoord.x * float(texSize.x)), int(vTextureCoord.y * float(texSize.y)));\n    vec4 oriColor = texelFetch(sTexture, leftTexCoord, 0);\n    vec4 alphaColor = texelFetch(sTexture, leftTexCoord + ivec2(offsets.x, 0), 0);\n    outColor0 = vec4(oriColor.rgb, alphaColor.r);\n    outColor1 = texelFetch(sTexture, leftTexCoord + ivec2(offsets.y, 0), 0);\n}";
        this.oesFragmentShader = "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : require\nprecision mediump float;\nin vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nlayout(location = 0) out vec4 outColor0;\nlayout(location = 1) out vec4 outColor1;\nuniform ivec2 offsets;\nvoid main() {\n    ivec2 texSize = textureSize(sTexture, 0);\n    ivec2 leftTexCoord = ivec2(int(vTextureCoord.x * float(texSize.x)), int(vTextureCoord.y * float(texSize.y)));\n    vec4 oriColor = texelFetch(sTexture, leftTexCoord, 0);\n    vec4 alphaColor = texelFetch(sTexture, leftTexCoord + ivec2(offsets.x,0), 0);\n    outColor0 = vec4(oriColor.rgb, alphaColor.r);\n    outColor1 = texelFetch(sTexture, leftTexCoord + ivec2(offsets.y, 0), 0);\n}";
        this.mSTMatrix = new float[16];
        this.mVideoNums = 3;
        this.mOrder = 100;
        this.mIsSupportOes = 1;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new GLAutoStereoScopyFilter");
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i != 11000) {
            if (i != 11001) {
                return super.getStringOption(i);
            }
            if (this.mInTextureTarget == 36197) {
                return "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : require\nprecision mediump float;\nin vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nlayout(location = 0) out vec4 outColor0;\nlayout(location = 1) out vec4 outColor1;\nuniform ivec2 offsets;\nvoid main() {\n    ivec2 texSize = textureSize(sTexture, 0);\n    ivec2 leftTexCoord = ivec2(int(vTextureCoord.x * float(texSize.x)), int(vTextureCoord.y * float(texSize.y)));\n    vec4 oriColor = texelFetch(sTexture, leftTexCoord, 0);\n    vec4 alphaColor = texelFetch(sTexture, leftTexCoord + ivec2(offsets.x,0), 0);\n    outColor0 = vec4(oriColor.rgb, alphaColor.r);\n    outColor1 = texelFetch(sTexture, leftTexCoord + ivec2(offsets.y, 0), 0);\n}";
            }
            return "#version 300 es\nprecision mediump float;\nin vec2 vTextureCoord;\nuniform sampler2D sTexture;\nlayout(location = 0) out vec4 outColor0;\nlayout(location = 1) out vec4 outColor1;\nuniform ivec2 offsets;\nvoid main() {\n    ivec2 texSize = textureSize(sTexture, 0);\n    ivec2 leftTexCoord = ivec2(int(vTextureCoord.x * float(texSize.x)), int(vTextureCoord.y * float(texSize.y)));\n    vec4 oriColor = texelFetch(sTexture, leftTexCoord, 0);\n    vec4 alphaColor = texelFetch(sTexture, leftTexCoord + ivec2(offsets.x, 0), 0);\n    outColor0 = vec4(oriColor.rgb, alphaColor.r);\n    outColor1 = texelFetch(sTexture, leftTexCoord + ivec2(offsets.y, 0), 0);\n}";
        }
        if (this.mInTextureTarget == 36197) {
            return "#version 300 es\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}";
        }
        return "#version 300 es\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}";
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        int i = bundle.getInt("texture_type");
        if (i == this.mInTextureTarget && this.mProgram > 0) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "inited");
            return 0;
        }
        int i2 = this.mProgram;
        if (i2 > 0) {
            GLES20.glDeleteProgram(i2);
            this.mProgram = 0;
        }
        this.mInTextureTarget = i;
        int i3 = bundle.getInt("v_nums", 3);
        this.mVideoNums = i3;
        this.mAlphaTextureVerticesData = new float[]{0.0f, 0.0f, 1.0f / i3, 0.0f, 0.0f, 1.0f, 1.0f / i3, 1.0f};
        int iInit = super.init(bundle);
        if (this.mInTextureTarget == 36197) {
            this.mSTMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        }
        this.mOffsetsHandle = GLES20.glGetUniformLocation(this.mProgram, "offsets");
        int i4 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init texTarget:");
        sb.append(this.mInTextureTarget);
        TextureRenderLog.i(i4, str, StringBuilderCache.release(sb));
        return iInit;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int updateRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        this.mOutTexWidth = effectTexture.getWidth() / this.mVideoNums;
        int height = effectTexture.getHeight();
        this.mOutTexHeight = height;
        this.mViewPortWidth = this.mOutTexWidth;
        this.mViewPortHeight = height;
        this.mViewPortY = 0;
        this.mViewPortX = 0;
        return 0;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture[] processWithMRT(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        EffectTexture effectTextureGenTexture;
        EffectTexture effectTextureGenTexture2;
        int i;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(126, this.mEffectType) == -1) {
            this.mSurfaceTexture.setOption(126, this.mEffectType, 0);
        }
        if (effectTexture.getTexTarget() != this.mInTextureTarget) {
            int i2 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error, texture miss match, accept:");
            sb.append(this.mInTextureTarget);
            sb.append(",in:");
            sb.append(effectTexture.getTexTarget());
            TextureRenderLog.e(i2, str, StringBuilderCache.release(sb));
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                int i3 = this.mEffectType;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error, texture miss match, accept:");
                sb2.append(this.mInTextureTarget);
                sb2.append(",in:");
                sb2.append(effectTexture.getTexTarget());
                videoSurfaceTexture2.notifyError(12, i3, StringBuilderCache.release(sb2));
            }
            return null;
        }
        if (this.mProgram == 0) {
            int i4 = this.mTexType;
            String str2 = this.LOG_TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("program error,don't process,filter:");
            sb3.append(this.mEffectType);
            TextureRenderLog.e(i4, str2, StringBuilderCache.release(sb3));
            VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
            if (videoSurfaceTexture3 != null) {
                int i5 = this.mEffectType;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("program error,don't process,filter:");
                sb4.append(this.mEffectType);
                videoSurfaceTexture3.notifyError(13, i5, StringBuilderCache.release(sb4));
            }
            return null;
        }
        int i6 = this.mTexType;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("filter process start,type:");
        sb5.append(this.mEffectType);
        int iCheckGLError = TexGLUtils.checkGLError(i6, StringBuilderCache.release(sb5));
        if (iCheckGLError != 0) {
            this.mGLError = -1;
            VideoSurfaceTexture videoSurfaceTexture4 = this.mSurfaceTexture;
            if (videoSurfaceTexture4 != null) {
                videoSurfaceTexture4.notifyError(iCheckGLError, this.mEffectType, "");
            }
            return null;
        }
        VideoSurfaceTexture videoSurfaceTexture5 = this.mSurfaceTexture;
        if (videoSurfaceTexture5 != null) {
            videoSurfaceTexture5.currentEffectProcessBegin(this.mEffectType);
        }
        updateRenderParam(effectTexture, frameBuffer);
        if (frameBuffer != null) {
            if (this.mOutTexWidth == 0 || this.mOutTexHeight == 0) {
                int i7 = this.mTexType;
                String str3 = this.LOG_TAG;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("error width or height, w:");
                sb6.append(this.mOutTexWidth);
                sb6.append(" h:");
                sb6.append(this.mOutTexHeight);
                TextureRenderLog.e(i7, str3, StringBuilderCache.release(sb6));
                VideoSurfaceTexture videoSurfaceTexture6 = this.mSurfaceTexture;
                if (videoSurfaceTexture6 != null) {
                    int i8 = this.mEffectType;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("error width or height, w:");
                    sb7.append(this.mOutTexWidth);
                    sb7.append(" h:");
                    sb7.append(this.mOutTexHeight);
                    videoSurfaceTexture6.notifyError(14, i8, StringBuilderCache.release(sb7));
                }
            }
            this.mOutTexRect = effectTexture.getRect();
            effectTextureGenTexture = genTexture();
            effectTextureGenTexture2 = genTexture();
            if (effectTextureGenTexture == null || effectTextureGenTexture2 == null) {
                return null;
            }
            frameBuffer.bindTexture2Ds(new int[]{effectTextureGenTexture.getTexID(), effectTextureGenTexture2.getTexID()}, FrameBuffer.GL_COLOR_ATTACHMENTS);
        } else {
            effectTextureGenTexture = null;
            effectTextureGenTexture2 = null;
        }
        GLES20.glUseProgram(this.mProgram);
        if (this.mNeedClear) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glViewport(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
        this.mTriangleVertices.position(this.TRIANGLE_VERTICES_DATA_POS_OFFSET);
        GLES20.glVertexAttribPointer(this.maPositionHandle, 3, 5126, false, this.TRIANGLE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTriangleVertices);
        GLES20.glEnableVertexAttribArray(this.maPositionHandle);
        this.mTextureVertices.position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
        GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, this.TEXTURE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTextureVertices);
        GLES20.glEnableVertexAttribArray(this.maTextureHandle);
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.mInTextureTarget, effectTexture.getTexID());
        GLES20.glUniform1i(this.mInputTextureHandle, 0);
        if (this.mInTextureTarget == 36197) {
            this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
            GLES20.glUniformMatrix4fv(this.mSTMatrixHandle, 1, false, this.mSTMatrix, 0);
        }
        int i9 = this.mOffsetsHandle;
        int i10 = this.mOutTexWidth;
        if (this.mVideoNums == 2) {
            i = 0;
        } else {
            i = i10 * 2;
        }
        GLES20.glUniform2i(i9, i10, i);
        int i11 = this.mTexType;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("filter glDrawArrays before,type:");
        sb8.append(this.mEffectType);
        int iCheckGLError2 = TexGLUtils.checkGLError(i11, StringBuilderCache.release(sb8));
        if (iCheckGLError2 == 0) {
            GLES20.glDrawArrays(5, 0, 4);
            this.mGLError = 0;
        } else {
            this.mGLError = -1;
            VideoSurfaceTexture videoSurfaceTexture7 = this.mSurfaceTexture;
            if (videoSurfaceTexture7 != null) {
                int i12 = this.mEffectType;
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("filter glDrawArrays before,type:");
                sb9.append(this.mEffectType);
                videoSurfaceTexture7.notifyError(iCheckGLError2, i12, StringBuilderCache.release(sb9));
            }
        }
        GLES20.glBindTexture(this.mInTextureTarget, 0);
        GLES20.glDisableVertexAttribArray(this.maPositionHandle);
        GLES20.glDisableVertexAttribArray(this.maTextureHandle);
        if (this.mIsCallGLfinish == 1) {
            GLES20.glFinish();
        }
        if (frameBuffer != null) {
            frameBuffer.unbindTexture2Ds(FrameBuffer.GL_COLOR_ATTACHMENTS);
        }
        VideoSurfaceTexture videoSurfaceTexture8 = this.mSurfaceTexture;
        if (videoSurfaceTexture8 != null) {
            videoSurfaceTexture8.currentEffectProcessEnd(this.mEffectType);
        }
        int i13 = this.mTexType;
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("filter glDrawArrays after,type:");
        sb10.append(this.mEffectType);
        int iCheckGLError3 = TexGLUtils.checkGLError(i13, StringBuilderCache.release(sb10));
        if (this.mGLError == 0 && iCheckGLError3 == 0) {
            VideoSurfaceTexture videoSurfaceTexture9 = this.mSurfaceTexture;
            if (videoSurfaceTexture9 != null) {
                videoSurfaceTexture9.setOption(19, this.mEffectType, 1);
            }
            effectTexture.giveBack();
            return new EffectTexture[]{effectTextureGenTexture2, effectTextureGenTexture};
        }
        VideoSurfaceTexture videoSurfaceTexture10 = this.mSurfaceTexture;
        if (videoSurfaceTexture10 != null) {
            int i14 = this.mEffectType;
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("filter glDrawArrays after,type:");
            sb11.append(this.mEffectType);
            videoSurfaceTexture10.notifyError(iCheckGLError3, i14, StringBuilderCache.release(sb11));
        }
        if (effectTextureGenTexture2 != null) {
            effectTextureGenTexture2.giveBack();
        }
        if (effectTextureGenTexture != null) {
            effectTextureGenTexture.giveBack();
        }
        this.mGLError = -1;
        return null;
    }
}
