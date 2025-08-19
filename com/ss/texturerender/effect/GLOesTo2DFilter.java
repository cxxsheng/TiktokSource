package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.ShaderHelper;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;

/* loaded from: classes47.dex */
public class GLOesTo2DFilter extends GLDefaultFilter {
    public int mGLMajorVersion;
    public int mGLMinorVersion;
    public int mInTexHeight;
    public int mInTexWidth;
    public int mProgram300;
    public int[] mProgram300Handles;
    public int[] mProgramHandles;
    public float[] mSTMatrix;
    public boolean mUseProgram300;
    public int muSTMatrixHandle;
    public final String oesFragmentShader;
    public final String oesFragmentShader300;
    public final String oesVertexShader;
    public final String oesVertexShader300;

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameAfter() {
        int[] iArr;
        if (this.mUseProgram300 && (iArr = this.mProgramHandles) != null) {
            this.mProgram = iArr[0];
            this.muSTMatrixHandle = iArr[1];
            this.maPositionHandle = iArr[2];
            this.maTextureHandle = iArr[3];
            this.mInputTextureHandle = iArr[4];
        }
        this.mUseProgram300 = false;
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        int[] iArr;
        this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
        GLES20.glUniformMatrix4fv(this.muSTMatrixHandle, 1, false, this.mSTMatrix, 0);
        if (this.mUseProgram300 && (iArr = this.mProgram300Handles) != null) {
            GLES20.glUniform1i(iArr[5], this.mInTexWidth);
            GLES20.glUniform1i(this.mProgram300Handles[6], this.mInTexHeight);
        }
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        if (this.mProgram300 > 0) {
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete program300, filter:");
            sb.append(this.mEffectType);
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
            GLES20.glDeleteProgram(this.mProgram300);
        }
        this.mProgram300 = 0;
        return super.release();
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i != 11000) {
            if (i != 11001) {
                return super.getStringOption(i);
            }
            return "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        }
        return "uniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    public GLOesTo2DFilter(int i) {
        super(i, 3);
        this.oesVertexShader = "uniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
        this.oesFragmentShader = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        this.oesVertexShader300 = "#version 300 es\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
        this.oesFragmentShader300 = "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : enable\nprecision highp float;\nin vec2 vTextureCoord;\nuniform int uImageWidth;\nuniform int uImageHeight;\nuniform samplerExternalOES sTexture;\nout vec4 fragColor;\nvoid main() {\n  highp int x = int(vTextureCoord.x * float(uImageWidth));\n  highp int y = int(vTextureCoord.y * float(uImageHeight));\n  fragColor = texelFetch(sTexture, ivec2(x, y), 0);\n}\n";
        this.mGLMajorVersion = 2;
        this.mSTMatrix = new float[16];
        this.mInTexWidth = -1;
        this.mInTexHeight = -1;
        this.mInTextureTarget = 36197;
        this.mOrder = 100;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new GLOesTo2DFilter");
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onPrepareDrawFrame(EffectTexture effectTexture) {
        int[] iArr = this.mProgramHandles;
        if (iArr == null) {
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("check program failed, filter:");
            sb.append(this.mEffectType);
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
            return -1;
        }
        this.mUseProgram300 = false;
        if (this.mDoClip && effectTexture.getRect() != null) {
            if (this.mProgram300 != 0 && (iArr = this.mProgram300Handles) != null) {
                this.mUseProgram300 = true;
                VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                if (videoSurfaceTexture != null) {
                    videoSurfaceTexture.getEventLogger().setUseTexelFetch(1);
                }
            } else {
                int i2 = this.mTexType;
                String str2 = this.LOG_TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("switch program300 failed, filter:");
                sb2.append(this.mEffectType);
                TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb2));
                this.mGLError = -1;
                return -1;
            }
        }
        this.mProgram = iArr[0];
        this.muSTMatrixHandle = iArr[1];
        this.maPositionHandle = iArr[2];
        this.maTextureHandle = iArr[3];
        this.mInputTextureHandle = iArr[4];
        this.mInTexWidth = effectTexture.getWidth();
        this.mInTexHeight = effectTexture.getHeight();
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        if (bundle != null) {
            this.mGLMajorVersion = bundle.getInt("gl_major_version", 2);
            this.mGLMinorVersion = bundle.getInt("gl_minor_version", 0);
        }
        if (super.init(bundle) != 0) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.notifyInitError(10, this.mEffectType, "super.init(bundle) != TR_OK");
            }
            return -1;
        }
        int iGlGetUniformLocation = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        this.muSTMatrixHandle = iGlGetUniformLocation;
        this.mProgramHandles = new int[]{this.mProgram, iGlGetUniformLocation, this.maPositionHandle, this.maTextureHandle, this.mInputTextureHandle};
        if (this.mGLMajorVersion >= 3) {
            int iCompileShader = ShaderHelper.compileShader(35633, "#version 300 es\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n");
            int iCompileShader2 = ShaderHelper.compileShader(35632, "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : enable\nprecision highp float;\nin vec2 vTextureCoord;\nuniform int uImageWidth;\nuniform int uImageHeight;\nuniform samplerExternalOES sTexture;\nout vec4 fragColor;\nvoid main() {\n  highp int x = int(vTextureCoord.x * float(uImageWidth));\n  highp int y = int(vTextureCoord.y * float(uImageHeight));\n  fragColor = texelFetch(sTexture, ivec2(x, y), 0);\n}\n");
            if (iCompileShader != 0 && iCompileShader2 != 0) {
                int iCreateAndLinkProgram = ShaderHelper.createAndLinkProgram(iCompileShader, iCompileShader2, null);
                this.mProgram300 = iCreateAndLinkProgram;
                if (iCreateAndLinkProgram == 0) {
                    int i = this.mTexType;
                    String str = this.LOG_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("create program300 error, filter:");
                    sb.append(this.mEffectType);
                    TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                    this.mGLError = -1;
                    VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
                    if (videoSurfaceTexture2 != null) {
                        videoSurfaceTexture2.notifyInitError(9, this.mEffectType, "create program300 error");
                    }
                    return -1;
                }
                this.mProgram300Handles = new int[]{this.mProgram300, GLES20.glGetUniformLocation(iCreateAndLinkProgram, "uSTMatrix"), GLES20.glGetAttribLocation(this.mProgram300, "aPosition"), GLES20.glGetAttribLocation(this.mProgram300, "aTextureCoord"), GLES20.glGetUniformLocation(this.mProgram300, "sTexture"), GLES20.glGetUniformLocation(this.mProgram300, "uImageWidth"), GLES20.glGetUniformLocation(this.mProgram300, "uImageHeight")};
                int i2 = this.mTexType;
                String str2 = this.LOG_TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("create program300  success, filter:");
                sb2.append(this.mEffectType);
                TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb2));
            } else {
                this.mGLError = -1;
                VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
                if (videoSurfaceTexture3 != null) {
                    videoSurfaceTexture3.notifyInitError(8, this.mEffectType, "compile shader300 error");
                }
                return -1;
            }
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init");
        setOption(bundle);
        return 0;
    }
}
