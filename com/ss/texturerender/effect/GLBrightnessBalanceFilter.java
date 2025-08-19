package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.ShaderHelper;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import com.xiaomi.push.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes47.dex */
public class GLBrightnessBalanceFilter extends GLDefaultFilter {
    public final int STATUS_ERROR;
    public final int STATUS_INITIALIZED;
    public final int STATUS_RELEASED;
    public final int STATUS_RUNNING;
    public final String fragmentShader;
    public float mAlpha;
    public RenderObject mCurrentRenderObject;
    public WeakReference<VideoSurfaceTexture> mLastSurfaceTextureRef;
    public SparseArray<RenderObject> mRenderObjects;
    public float[] mSTMatrix;
    public final AtomicInteger mStatus;
    public final String oesFragmentShader;
    public final String oesVertexShader;

    public static class RenderObject {
        public int aPositionHandle;
        public int aTextureCoordHandle;
        public int program;
        public int sTextureHandle;
        public int uAlphaHandle;
        public int uSTMatrixHandle;

        public RenderObject() {
        }
    }

    private void releaseOesRenderObject() {
        RenderObject renderObject = this.mRenderObjects.get(36197);
        if (renderObject != null) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "release oes render object");
            GLES20.glDeleteProgram(renderObject.program);
        }
        this.mRenderObjects.remove(36197);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        if (this.mInTextureTarget == 36197) {
            this.mSurfaceTexture.getTransformMatrix(this.mSTMatrix);
            GLES20.glUniformMatrix4fv(this.mCurrentRenderObject.uSTMatrixHandle, 1, false, this.mSTMatrix, 0);
        }
        GLES20.glUniform1f(this.mCurrentRenderObject.uAlphaHandle, this.mAlpha);
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        if (!this.mStatus.compareAndSet(1, 0) && !this.mStatus.compareAndSet(2, 0) && !this.mStatus.compareAndSet(-1, 0)) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "released");
            return super.release();
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, BuildConfig.BUILD_TYPE);
        releaseOesRenderObject();
        AbsEffect absEffectRelease = super.release();
        this.mRenderObjects.clear();
        return absEffectRelease;
    }

    private int initOesRenderObject() {
        int iCompileShader = ShaderHelper.compileShader(35633, "uniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n");
        int iCompileShader2 = ShaderHelper.compileShader(35632, "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform float uAlpha;\nvoid main() {\n  vec4 color = texture2D(sTexture, vTextureCoord);\n  vec3 rgb_linear = pow(color.rgb, vec3(2.2));\n  vec3 rga_bright = rgb_linear * uAlpha;\n  vec3 srgb = clamp(pow(rga_bright, vec3(1.0 / 2.2)), 0.0, 1.0);\n  gl_FragColor = vec4(srgb, color.a);\n}\n");
        if (iCompileShader != 0 && iCompileShader2 != 0) {
            int iCreateAndLinkProgram = ShaderHelper.createAndLinkProgram(iCompileShader, iCompileShader2, null);
            if (iCreateAndLinkProgram == 0) {
                setInitErrorCode(9, "link oes shader failed");
                return -1;
            }
            RenderObject renderObject = new RenderObject();
            renderObject.program = iCreateAndLinkProgram;
            renderObject.uSTMatrixHandle = GLES20.glGetUniformLocation(iCreateAndLinkProgram, "uSTMatrix");
            renderObject.aPositionHandle = GLES20.glGetAttribLocation(iCreateAndLinkProgram, "aPosition");
            renderObject.aTextureCoordHandle = GLES20.glGetAttribLocation(iCreateAndLinkProgram, "aTextureCoord");
            renderObject.sTextureHandle = GLES20.glGetUniformLocation(iCreateAndLinkProgram, "sTexture");
            renderObject.uAlphaHandle = GLES20.glGetUniformLocation(iCreateAndLinkProgram, "uAlpha");
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init oes render object success");
            this.mRenderObjects.put(36197, renderObject);
            return 0;
        }
        setInitErrorCode(8, "compile oes shader failed");
        return -1;
    }

    private void setUseEffect(int i) {
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.setOption(19, this.mEffectType, i);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i != 11001) {
            return super.getStringOption(i);
        }
        return "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float uAlpha;\nvoid main() {\n  vec4 color = texture2D(sTexture, vTextureCoord);\n  vec3 rgb_linear = pow(color.rgb, vec3(2.2));\n  vec3 rga_bright = rgb_linear * uAlpha;\n  vec3 srgb = clamp(pow(rga_bright, vec3(1.0 / 2.2)), 0.0, 1.0);\n  gl_FragColor = vec4(srgb, color.a);\n}\n";
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onPrepareDrawFrame(EffectTexture effectTexture) {
        RenderObject renderObject = this.mCurrentRenderObject;
        this.mProgram = renderObject.program;
        this.maPositionHandle = renderObject.aPositionHandle;
        this.maTextureHandle = renderObject.aTextureCoordHandle;
        this.mInputTextureHandle = renderObject.sTextureHandle;
        return 0;
    }

    public GLBrightnessBalanceFilter(int i) {
        super(i, 30);
        this.fragmentShader = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float uAlpha;\nvoid main() {\n  vec4 color = texture2D(sTexture, vTextureCoord);\n  vec3 rgb_linear = pow(color.rgb, vec3(2.2));\n  vec3 rga_bright = rgb_linear * uAlpha;\n  vec3 srgb = clamp(pow(rga_bright, vec3(1.0 / 2.2)), 0.0, 1.0);\n  gl_FragColor = vec4(srgb, color.a);\n}\n";
        this.oesVertexShader = "uniform mat4 uSTMatrix;\nattribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position = aPosition;\n  vTextureCoord = (uSTMatrix * aTextureCoord).xy;\n}\n";
        this.oesFragmentShader = "#extension GL_OES_EGL_image_external : require\nprecision mediump float;\nvarying vec2 vTextureCoord;\nuniform samplerExternalOES sTexture;\nuniform float uAlpha;\nvoid main() {\n  vec4 color = texture2D(sTexture, vTextureCoord);\n  vec3 rgb_linear = pow(color.rgb, vec3(2.2));\n  vec3 rga_bright = rgb_linear * uAlpha;\n  vec3 srgb = clamp(pow(rga_bright, vec3(1.0 / 2.2)), 0.0, 1.0);\n  gl_FragColor = vec4(srgb, color.a);\n}\n";
        this.mRenderObjects = new SparseArray<>();
        this.mAlpha = 1.0f;
        this.mSTMatrix = new float[16];
        this.STATUS_ERROR = -1;
        this.STATUS_RELEASED = 0;
        this.STATUS_INITIALIZED = 1;
        this.STATUS_RUNNING = 2;
        this.mStatus = new AtomicInteger(0);
        this.mLastSurfaceTextureRef = new WeakReference<>(null);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        if (!this.mStatus.compareAndSet(0, 1)) {
            if (this.mStatus.get() != -1) {
                return 0;
            }
            release();
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "reInit");
            this.mStatus.set(1);
        }
        int iInit = super.init(bundle);
        if (iInit != 0) {
            this.mStatus.set(-1);
            return iInit;
        }
        RenderObject renderObject = new RenderObject();
        int i = this.mProgram;
        renderObject.program = i;
        renderObject.aPositionHandle = this.maPositionHandle;
        renderObject.aTextureCoordHandle = this.maTextureHandle;
        renderObject.sTextureHandle = this.mInputTextureHandle;
        renderObject.uAlphaHandle = GLES20.glGetUniformLocation(i, "uAlpha");
        this.mRenderObjects.put(3553, renderObject);
        if (initOesRenderObject() != 0) {
            this.mStatus.set(-1);
            return -1;
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init success");
        return 0;
    }

    private void setErrorCode(int i, String str) {
        if (i != 0) {
            int i2 = this.mTexType;
            String str2 = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error = ");
            sb.append(i);
            sb.append(" detail = ");
            sb.append(str);
            TextureRenderLog.e(i2, str2, StringBuilderCache.release(sb));
        }
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            if (i != 0) {
                videoSurfaceTexture.notifyError(i, this.mEffectType, str);
            } else {
                videoSurfaceTexture.setOption(126, this.mEffectType, 0);
            }
        }
    }

    private void setInitErrorCode(int i, String str) {
        if (i != 0) {
            int i2 = this.mTexType;
            String str2 = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error = ");
            sb.append(i);
            sb.append(" detail = ");
            sb.append(str);
            TextureRenderLog.e(i2, str2, StringBuilderCache.release(sb));
        }
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null) {
            videoSurfaceTexture.notifyInitError(i, this.mEffectType, str);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        if (this.mSurfaceTexture == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "invalid surface texture");
            return effectTexture;
        }
        if (this.mStatus.get() != 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mSurfaceTexture);
            sb.append(" invalid status");
            setErrorCode(6, StringBuilderCache.release(sb));
            setUseEffect(0);
            return effectTexture;
        }
        int texTarget = effectTexture.getTexTarget();
        this.mInTextureTarget = texTarget;
        RenderObject renderObject = this.mRenderObjects.get(texTarget);
        this.mCurrentRenderObject = renderObject;
        if (renderObject == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.mSurfaceTexture);
            sb2.append(" no render object");
            setErrorCode(13, StringBuilderCache.release(sb2));
            setUseEffect(0);
            return effectTexture;
        }
        VideoSurfaceTexture videoSurfaceTexture = this.mLastSurfaceTextureRef.get();
        if (videoSurfaceTexture == null || videoSurfaceTexture != this.mSurfaceTexture) {
            this.mLastSurfaceTextureRef = new WeakReference<>(this.mSurfaceTexture);
            Bundle bundleOption = this.mSurfaceTexture.getBundleOption(184);
            if (bundleOption == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(this.mSurfaceTexture);
                sb3.append(" no params found");
                setErrorCode(11, StringBuilderCache.release(sb3));
                setUseEffect(0);
                return effectTexture;
            }
            this.mAlpha = bundleOption.getFloat("alpha", 1.0f);
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.mSurfaceTexture);
            sb4.append(" use alpha = ");
            sb4.append(this.mAlpha);
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb4));
        }
        EffectTexture effectTextureProcess = super.process(effectTexture, frameBuffer);
        if (this.mGLError != 0) {
            setUseEffect(0);
        } else {
            setErrorCode(0, "");
            setUseEffect(1);
            if (this.mSurfaceTexture.getFrameCountReceived() % 100 == 0) {
                int i2 = this.mTexType;
                String str2 = this.LOG_TAG;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(this.mSurfaceTexture);
                sb5.append(" process success texTarget = ");
                sb5.append(this.mInTextureTarget);
                sb5.append(", alpha = ");
                sb5.append(this.mAlpha);
                sb5.append(" ");
                TextureRenderLog.i(i2, str2, StringBuilderCache.release(sb5));
                return effectTextureProcess;
            }
        }
        return effectTextureProcess;
    }
}
