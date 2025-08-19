package com.ss.texturerender.effect;

import android.hardware.HardwareBuffer;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.base.EGLExt;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.BuildConfig;
import java.util.regex.Matcher;

/* loaded from: classes47.dex */
public class HardwareBuffer2GLCopyFilter extends GLDefaultFilter {
    public boolean mDoCopy;
    public long mEGLImageHandle;
    public int mFrameBufferId;
    public HardwareBuffer mHardwareBuffer;
    public long mHardwareBufferEglPoolHandle;
    public boolean mHasYUVTargetExt;
    public int mInTexHeight;
    public Bundle mInTexRect;
    public int mInTexWidth;
    public EffectTexture mOutEffectTexture;
    public int mOutTexFormat;
    public int mOutTexId;
    public int mOutTexTarget;
    public float[] mSTMatrix;
    public int muImageHeightHandle;
    public int muImageWidthHandle;
    public int muSTMatrixHandle;
    public final String oesFragmentShader;
    public final String oesFragmentShaderYUV;
    public final String oesVertexShader;

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        GLES20.glUniformMatrix4fv(this.muSTMatrixHandle, 1, false, this.mSTMatrix, 0);
        GLES20.glUniform1i(this.muImageWidthHandle, this.mInTexWidth);
        GLES20.glUniform1i(this.muImageHeightHandle, this.mInTexHeight);
        return 0;
    }

    private boolean isYUVTargetExtEnabled() {
        boolean zContains = GLES20.glGetString(7939).contains("GL_EXT_YUV_target");
        if (GLES20.glGetString(7937).contains("Mali")) {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("(r(\\d+)p)").matcher(GLES20.glGetString(7938));
            if (matcher.find()) {
                String strReplace = matcher.group().replace("r", "").replace("p", "");
                if (Integer.parseInt(strReplace) < 21) {
                    int i = this.mTexType;
                    String str = this.LOG_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Mali driverVersion = ");
                    sb.append(strReplace);
                    TextureRenderLog.w(i, str, StringBuilderCache.release(sb));
                    return false;
                }
                return zContains;
            }
            return zContains;
        }
        return zContains;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, BuildConfig.BUILD_TYPE);
        if (this.mFrameBufferId != 0) {
            if (this.mHasYUVTargetExt) {
                long j = this.mEGLImageHandle;
                if (j != 0) {
                    EGLExt.destroyEGLImage(j);
                    this.mEGLImageHandle = 0L;
                }
                HardwareBuffer hardwareBuffer = this.mHardwareBuffer;
                if (hardwareBuffer != null) {
                    EGLExt.destroyHardwareBuffer(hardwareBuffer);
                    this.mHardwareBuffer = null;
                }
            }
            TexGLUtils.deleteFbo(this.mFrameBufferId);
            this.mFrameBufferId = 0;
        }
        int i = this.mOutTexId;
        if (i != 0) {
            TexGLUtils.deleteTexture(i);
            this.mOutTexId = 0;
        }
        long j2 = this.mHardwareBufferEglPoolHandle;
        if (j2 != 0) {
            EGLExt.destroyHardwareBufferEglPool(j2);
            this.mHardwareBufferEglPoolHandle = 0L;
        }
        return super.release();
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i != 11000) {
            if (i != 11001) {
                return super.getStringOption(i);
            }
            if (this.mHasYUVTargetExt) {
                return "#version 300 es\n#extension GL_EXT_YUV_target : require\nprecision highp float;\nin vec2 vTextureCoord;\nuniform int uImageWidth;\nuniform int uImageHeight;\nuniform __samplerExternal2DY2YEXT sTexture;\nlayout(yuv) out vec4 fragColor;\nvoid main() {\n  highp int x = int(vTextureCoord.x * float(uImageWidth));\n  highp int y = int(vTextureCoord.y * float(uImageHeight));\n  fragColor = texelFetch(sTexture, ivec2(x, y), 0);\n}\n";
            }
            return "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : enable\nprecision highp float;\nin vec2 vTextureCoord;\nuniform int uImageWidth;\nuniform int uImageHeight;\nuniform samplerExternalOES sTexture;\nout vec4 fragColor;\nvoid main() {\n  highp int x = int(vTextureCoord.x * float(uImageWidth));\n  highp int y = int(vTextureCoord.y * float(uImageHeight));\n  fragColor = texelFetch(sTexture, ivec2(x, y), 0);\n}\n";
        }
        return "#version 300 es\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
    }

    public HardwareBuffer2GLCopyFilter(int i) {
        super(i, 27);
        this.oesVertexShader = "#version 300 es\nuniform mat4 uSTMatrix;\nin vec4 aPosition;\nin vec4 aTextureCoord;\nout vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
        this.oesFragmentShader = "#version 300 es\n#extension GL_OES_EGL_image_external_essl3 : enable\nprecision highp float;\nin vec2 vTextureCoord;\nuniform int uImageWidth;\nuniform int uImageHeight;\nuniform samplerExternalOES sTexture;\nout vec4 fragColor;\nvoid main() {\n  highp int x = int(vTextureCoord.x * float(uImageWidth));\n  highp int y = int(vTextureCoord.y * float(uImageHeight));\n  fragColor = texelFetch(sTexture, ivec2(x, y), 0);\n}\n";
        this.oesFragmentShaderYUV = "#version 300 es\n#extension GL_EXT_YUV_target : require\nprecision highp float;\nin vec2 vTextureCoord;\nuniform int uImageWidth;\nuniform int uImageHeight;\nuniform __samplerExternal2DY2YEXT sTexture;\nlayout(yuv) out vec4 fragColor;\nvoid main() {\n  highp int x = int(vTextureCoord.x * float(uImageWidth));\n  highp int y = int(vTextureCoord.y * float(uImageHeight));\n  fragColor = texelFetch(sTexture, ivec2(x, y), 0);\n}\n";
        this.mInTexRect = new Bundle();
        this.mSTMatrix = new float[16];
        this.mDoCopy = false;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        if (!this.mDoCopy) {
            long jCreateHardwareBufferEglPool = EGLExt.createHardwareBufferEglPool(20);
            this.mHardwareBufferEglPoolHandle = jCreateHardwareBufferEglPool;
            if (jCreateHardwareBufferEglPool == 0) {
                logError(6, "create HardwareBufferEglPool failed");
                return -1;
            }
            this.mOutTexTarget = 36197;
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init success");
            return 0;
        }
        int iInit = super.init(null);
        if (iInit != 0) {
            logError(iInit, "init failed");
            return iInit;
        }
        this.muSTMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "uSTMatrix");
        this.muImageWidthHandle = GLES20.glGetUniformLocation(this.mProgram, "uImageWidth");
        this.muImageHeightHandle = GLES20.glGetUniformLocation(this.mProgram, "uImageHeight");
        this.mFrameBufferId = TexGLUtils.createFbo();
        long jCreateHardwareBufferEglPool2 = EGLExt.createHardwareBufferEglPool(20);
        this.mHardwareBufferEglPoolHandle = jCreateHardwareBufferEglPool2;
        if (jCreateHardwareBufferEglPool2 == 0) {
            logError(6, "create HardwareBufferEglPool failed");
            return -1;
        }
        this.mInTextureTarget = 36197;
        this.mTextureMagFilter = 9728;
        this.mTextureMinFilter = 9728;
        if (this.mHasYUVTargetExt) {
            this.mOutTexTarget = 36197;
            Matrix.setIdentityM(this.mSTMatrix, 0);
        } else {
            this.mOutTexTarget = 3553;
            Matrix.setIdentityM(this.mSTMatrix, 0);
            float[] fArr = this.mSTMatrix;
            fArr[5] = -1.0f;
            fArr[13] = 1.0f;
        }
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init success, hasYUVTargetExt = ");
        sb.append(this.mHasYUVTargetExt);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        return iInit;
    }

    private void logError(int i, String str) {
        int i2 = this.mTexType;
        String str2 = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        sb.append(i);
        TextureRenderLog.e(i2, str2, StringBuilderCache.release(sb));
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.notifyError(i, this.mEffectType, str);
        }
    }

    public EffectTexture process(HardwareBuffer hardwareBuffer, int[] iArr) {
        int i;
        int i2;
        int i3;
        int i4;
        if (hardwareBuffer != null && !hardwareBuffer.isClosed()) {
            int width = hardwareBuffer.getWidth();
            int height = hardwareBuffer.getHeight();
            if (iArr != null && iArr.length == 4) {
                i2 = iArr[0];
                i = iArr[1];
                i3 = iArr[2];
                i4 = iArr[3];
                this.mDoClip = true;
            } else {
                i = 0;
                i2 = 0;
                i3 = width;
                i4 = height;
            }
            if (!this.mDoCopy) {
                if (this.mOutTexId == 0) {
                    this.mOutTexId = TexGLUtils.genTexture(this.mOutTexTarget);
                }
                if (EGLExt.getTextureByHardwareBuffer(this.mHardwareBufferEglPoolHandle, hardwareBuffer, width, height, this.mOutTexTarget, this.mOutTexId) < 0) {
                    logError(7, "getTextureByHardwareBuffer failed");
                    VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                    if (videoSurfaceTexture != null) {
                        videoSurfaceTexture.getEventLogger().setHardwareBufferProcessError(TexGLUtils.checkGLError(this.mTexType, "HardwareBuffer process failed"));
                        return null;
                    }
                    return null;
                }
                float f = i2 * 1.0f;
                float f2 = width;
                this.mInTexRect.putFloat("x", f / f2);
                float f3 = height;
                this.mInTexRect.putFloat("y", (((height - i4) - i) * 1.0f) / f3);
                this.mInTexRect.putFloat("width", (i3 * 1.0f) / f2);
                this.mInTexRect.putFloat("height", (i4 * 1.0f) / f3);
                this.mDoClip = false;
                if (this.mInTexWidth != width || this.mInTexHeight != height || this.mOutTexWidth != i3 || this.mOutTexHeight != i4 || this.mOutTexFormat != hardwareBuffer.getFormat()) {
                    this.mInTexWidth = width;
                    this.mInTexHeight = height;
                    this.mOutTexWidth = i3;
                    this.mOutTexHeight = i4;
                    this.mOutTexFormat = hardwareBuffer.getFormat();
                    int i5 = this.mTexType;
                    String str = this.LOG_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("genTexture[");
                    sb.append(this.mOutTexId);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(this.mInTexWidth);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(this.mInTexHeight);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(this.mOutTexTarget);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(this.mOutTexFormat);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(this.mInTexRect);
                    sb.append("]");
                    TextureRenderLog.i(i5, str, StringBuilderCache.release(sb));
                    this.mOutEffectTexture = new EffectTexture(null, this.mOutTexId, this.mInTexWidth, this.mInTexHeight, this.mOutTexTarget, 0, this.mOutTexFormat, 0, this.mInTexRect);
                }
                return this.mOutEffectTexture;
            }
            int orCreateTextureByHardwareBuffer = EGLExt.getOrCreateTextureByHardwareBuffer(this.mHardwareBufferEglPoolHandle, hardwareBuffer, width, height, this.mInTextureTarget);
            if (orCreateTextureByHardwareBuffer <= 0) {
                logError(7, "getOrCreateTextureByHardwareBuffer failed");
                VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
                if (videoSurfaceTexture2 != null) {
                    videoSurfaceTexture2.getEventLogger().setHardwareBufferProcessError(TexGLUtils.checkGLError(this.mTexType, "HardwareBuffer process failed"));
                    return null;
                }
                return null;
            }
            if (this.mDoClip) {
                if (this.mOutTexTarget == 36197) {
                    float f4 = width;
                    this.mInTexRect.putFloat("x", (i2 * 1.0f) / f4);
                    float f5 = height;
                    this.mInTexRect.putFloat("y", (i * 1.0f) / f5);
                    this.mInTexRect.putFloat("width", (i3 * 1.0f) / f4);
                    this.mInTexRect.putFloat("height", (i4 * 1.0f) / f5);
                } else {
                    float f6 = width;
                    this.mInTexRect.putFloat("x", (i2 * 1.0f) / f6);
                    float f7 = height;
                    this.mInTexRect.putFloat("y", (((height - i4) - i) * 1.0f) / f7);
                    this.mInTexRect.putFloat("width", (i3 * 1.0f) / f6);
                    this.mInTexRect.putFloat("height", (i4 * 1.0f) / f7);
                }
            } else {
                this.mInTexRect = null;
            }
            this.mInTexWidth = width;
            this.mInTexHeight = height;
            EffectTexture effectTexture = new EffectTexture((EffectTextureManager) null, orCreateTextureByHardwareBuffer, width, height, this.mInTextureTarget, this.mInTexRect);
            if (this.mOutTexWidth != i3 || this.mOutTexHeight != i4) {
                if (this.mOutTexId > 0) {
                    int i6 = this.mTexType;
                    String str2 = this.LOG_TAG;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("deleteTexture[");
                    sb2.append(this.mOutTexId);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(this.mOutTexWidth);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(this.mOutTexHeight);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(this.mOutTexTarget);
                    sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb2.append(this.mOutTexFormat);
                    sb2.append("]");
                    TextureRenderLog.i(i6, str2, StringBuilderCache.release(sb2));
                    TexGLUtils.deleteTexture(this.mOutTexId);
                }
                this.mOutTexId = 0;
            }
            if (this.mOutTexId == 0) {
                int i7 = this.mOutTexTarget;
                if (i7 == 36197) {
                    HardwareBuffer hardwareBufferCreateHardwareBuffer = EGLExt.createHardwareBuffer(i3, i4, 35, 1, 768L);
                    this.mHardwareBuffer = hardwareBufferCreateHardwareBuffer;
                    if (hardwareBufferCreateHardwareBuffer == null) {
                        logError(7, "create HardwareBuffer failed");
                        return null;
                    }
                    long jCreateEGLImage = EGLExt.createEGLImage(hardwareBufferCreateHardwareBuffer);
                    this.mEGLImageHandle = jCreateEGLImage;
                    if (jCreateEGLImage == 0) {
                        logError(7, "create EGLImage failed");
                        return null;
                    }
                    int iGenTexture = TexGLUtils.genTexture(this.mOutTexTarget);
                    this.mOutTexId = iGenTexture;
                    GLES20.glBindTexture(this.mOutTexTarget, iGenTexture);
                    int iGlEGLImageTargetTexture2DOES = EGLExt.glEGLImageTargetTexture2DOES(this.mOutTexTarget, this.mEGLImageHandle);
                    if (iGlEGLImageTargetTexture2DOES != 0) {
                        logError(iGlEGLImageTargetTexture2DOES, "eglImageTargetTexture2DOES failed");
                        return null;
                    }
                    this.mOutTexFormat = 35;
                } else {
                    int iGenTexture2 = TexGLUtils.genTexture(i7);
                    this.mOutTexId = iGenTexture2;
                    GLES20.glBindTexture(this.mOutTexTarget, iGenTexture2);
                    GLES20.glTexImage2D(this.mOutTexTarget, 0, 6408, i3, i4, 0, 6408, 5121, null);
                }
                this.mOutTexWidth = i3;
                this.mOutTexHeight = i4;
                int i8 = this.mOutTexTarget;
                if (i8 == 36197) {
                    this.mOutEffectTexture = new EffectTexture(null, this.mOutTexId, i3, i4, i8, 0, this.mOutTexFormat, 0, null);
                } else {
                    this.mOutEffectTexture = new EffectTexture((EffectTextureManager) null, this.mOutTexId, i3, i4, i8, (Bundle) null);
                }
                int i9 = this.mTexType;
                String str3 = this.LOG_TAG;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("genTexture[");
                sb3.append(this.mOutTexId);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb3.append(this.mOutTexWidth);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb3.append(this.mOutTexHeight);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb3.append(this.mOutTexTarget);
                sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb3.append(this.mOutTexFormat);
                sb3.append("]");
                TextureRenderLog.i(i9, str3, StringBuilderCache.release(sb3));
            }
            GLES20.glBindFramebuffer(36160, this.mFrameBufferId);
            GLES20.glBindTexture(this.mOutTexTarget, this.mOutTexId);
            GLES20.glTexParameteri(this.mOutTexTarget, 10241, 9728);
            GLES20.glTexParameteri(this.mOutTexTarget, 10240, 9728);
            GLES20.glFramebufferTexture2D(36160, 36064, this.mOutTexTarget, this.mOutTexId, 0);
            int iGlCheckFramebufferStatus = GLES20.glCheckFramebufferStatus(36160);
            if (iGlCheckFramebufferStatus != 36053) {
                logError(iGlCheckFramebufferStatus, "glCheckFramebufferStatus failed");
                return null;
            }
            this.mViewPortX = 0;
            this.mViewPortY = 0;
            this.mViewPortWidth = this.mOutTexWidth;
            this.mViewPortHeight = this.mOutTexHeight;
            process(effectTexture, (FrameBuffer) null);
            GLES20.glBindTexture(this.mOutTexTarget, 0);
            GLES20.glFramebufferTexture2D(36160, 36064, this.mOutTexTarget, 0, 0);
            GLES20.glBindFramebuffer(36160, 0);
            int iGlGetError = GLES20.glGetError();
            if (iGlGetError != 0) {
                logError(iGlGetError, "process failed");
                return null;
            }
            return this.mOutEffectTexture;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("invalid HardwareBuffer = ");
        sb4.append(hardwareBuffer);
        logError(7, StringBuilderCache.release(sb4));
        return null;
    }
}
