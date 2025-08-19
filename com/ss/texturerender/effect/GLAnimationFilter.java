package com.ss.texturerender.effect;

import android.graphics.Bitmap;
import android.opengl.GLES20;
import android.opengl.GLUtils;
import android.opengl.Matrix;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurface;
import com.xiaomi.push.BuildConfig;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;

/* loaded from: classes47.dex */
public class GLAnimationFilter extends GLDefaultFilter {
    public float mAlphaChangeDelta;
    public int mAlphaChangeTimes;
    public int mAlphaUniformHandle;
    public float mCurrentAlpha;
    public float mCurrentRotationAngle;
    public EffectTexture mEffectTexture;
    public final String mFragmentShaderSourceCode;
    public boolean mIsInitProjectViewMatrix;
    public boolean mIsPlatePositionChanged;
    public boolean mIsStopAnimation;
    public float[] mLocalTextureVerticesData;
    public final float[] mModelMatrix;
    public float[] mProjectionViewMatrix;
    public float mRoatePlateBitmapScaleRatio;
    public float mRoatePlateXPosScaleRatio;
    public float mRoatePlateYPosScaleRatio;
    public Bitmap mRotateAnimationBitmap;
    public VideoSurface.NotifyUIAnimationState mRotatePlateAnimationStateCallback;
    public float mRotatePlateTargetAlpha;
    public int mRotationSpeed;
    public final String mVertexShaderSourceCode;
    public int mvpMatrixHandle;

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameAfter() {
        GLES20.glDisable(3042);
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, BuildConfig.BUILD_TYPE);
        super.release();
        EffectTexture effectTexture = this.mEffectTexture;
        if (effectTexture != null) {
            TexGLUtils.deleteTexture(effectTexture.getTexID());
            this.mEffectTexture = null;
        }
        this.mRotateAnimationBitmap = null;
        this.mRoatePlateBitmapScaleRatio = -1.0f;
        this.mRoatePlateXPosScaleRatio = -1.0f;
        this.mRoatePlateYPosScaleRatio = -1.0f;
        this.mRotatePlateAnimationStateCallback = null;
        this.mIsInitProjectViewMatrix = false;
        this.mIsStopAnimation = true;
        return super.release();
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int onDrawFrameBefore() {
        GLES20.glEnable(3042);
        GLES20.glBlendFunc(770, 771);
        Matrix.setIdentityM(this.mModelMatrix, 0);
        Matrix.translateM(this.mModelMatrix, 0, this.mRoatePlateXPosScaleRatio, -this.mRoatePlateYPosScaleRatio, 0.0f);
        float f = ((this.mCurrentRotationAngle - (this.mRotationSpeed * 0.75f)) + 360.0f) % 360.0f;
        this.mCurrentRotationAngle = f;
        Matrix.rotateM(this.mModelMatrix, 0, f, 0.0f, 0.0f, 1.0f);
        float[] fArr = this.mModelMatrix;
        float f2 = this.mRoatePlateBitmapScaleRatio;
        Matrix.scaleM(fArr, 0, f2, f2, f2);
        float[] fArr2 = new float[16];
        Matrix.setIdentityM(fArr2, 0);
        Matrix.multiplyMM(fArr2, 0, this.mProjectionViewMatrix, 0, this.mModelMatrix, 0);
        GLES20.glUniformMatrix4fv(this.mvpMatrixHandle, 1, false, fArr2, 0);
        int i = this.mAlphaChangeTimes;
        if (i >= 0) {
            if (i > 0) {
                float f3 = this.mCurrentAlpha + this.mAlphaChangeDelta;
                this.mCurrentAlpha = f3;
                if (f3 > 1.0f) {
                    this.mCurrentAlpha = 1.0f;
                }
                if (this.mCurrentAlpha < 0.0f) {
                    this.mCurrentAlpha = 0.0f;
                }
            } else {
                this.mCurrentAlpha = this.mRotatePlateTargetAlpha;
            }
            this.mAlphaChangeTimes = i - 1;
        }
        int i2 = this.mAlphaUniformHandle;
        if (i2 != 0) {
            GLES20.glUniform1f(i2, this.mCurrentAlpha);
        }
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle != null) {
            updateParametersFromBundle(bundle);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i != 11000) {
            if (i != 11001) {
                return super.getStringOption(i);
            }
            return "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float uAlpha;\nvoid main() {\n    vec4 texColor = texture2D(sTexture, vTextureCoord);\n    gl_FragColor = vec4(texColor.rgb, texColor.a * uAlpha);\n}\n";
        }
        return "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nuniform mat4 uMVPMatrix;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}\n";
    }

    public GLAnimationFilter(int i) {
        super(i, 29);
        this.mVertexShaderSourceCode = "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nuniform mat4 uMVPMatrix;\nvoid main() {\n  gl_Position = uMVPMatrix * aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}\n";
        this.mFragmentShaderSourceCode = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float uAlpha;\nvoid main() {\n    vec4 texColor = texture2D(sTexture, vTextureCoord);\n    gl_FragColor = vec4(texColor.rgb, texColor.a * uAlpha);\n}\n";
        this.mModelMatrix = new float[16];
        this.mProjectionViewMatrix = new float[16];
        this.mRoatePlateBitmapScaleRatio = -1.0f;
        this.mRoatePlateXPosScaleRatio = -1.0f;
        this.mRoatePlateYPosScaleRatio = -1.0f;
        this.mRotatePlateTargetAlpha = 1.0f;
        this.mRotationSpeed = 1;
        this.mCurrentAlpha = 1.0f;
        this.mAlphaChangeTimes = -1;
        this.mLocalTextureVerticesData = new float[]{0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f};
        this.mIsStopAnimation = true;
        this.mOrder = 9;
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new GLAnimationFilter");
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        int iInit = super.init(bundle);
        if (iInit != 0) {
            return iInit;
        }
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(this.mLocalTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTextureVertices = floatBufferAsFloatBuffer;
        floatBufferAsFloatBuffer.put(this.mLocalTextureVerticesData);
        floatBufferAsFloatBuffer.position(0);
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init, bundle = ");
        sb.append(bundle);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        updateParametersFromBundle(bundle);
        if (this.mvpMatrixHandle == 0) {
            this.mvpMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "uMVPMatrix");
        }
        if (this.mAlphaUniformHandle == 0) {
            this.mAlphaUniformHandle = GLES20.glGetUniformLocation(this.mProgram, "uAlpha");
        }
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "init success");
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void updateParametersFromBundle(android.os.Bundle r8) {
        /*
            Method dump skipped, instructions count: 257
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.GLAnimationFilter.updateParametersFromBundle(android.os.Bundle):void");
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int updateRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        float f;
        float f2;
        if (!this.mIsInitProjectViewMatrix) {
            float[] fArr = new float[16];
            Matrix.setIdentityM(fArr, 0);
            Matrix.setLookAtM(fArr, 0, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f);
            float[] fArr2 = new float[16];
            int i = this.mViewPortWidth;
            int i2 = this.mViewPortHeight;
            if (i > i2) {
                f = i;
                f2 = i2;
            } else {
                f = i2;
                f2 = i;
            }
            float f3 = f / f2;
            if (i > i2) {
                Matrix.orthoM(fArr2, 0, -f3, f3, -1.0f, 1.0f, 0.0f, 10.0f);
            } else {
                Matrix.orthoM(fArr2, 0, -1.0f, 1.0f, -f3, f3, 0.0f, 10.0f);
            }
            Matrix.setIdentityM(this.mProjectionViewMatrix, 0);
            Matrix.multiplyMM(this.mProjectionViewMatrix, 0, fArr2, 0, fArr, 0);
            this.mIsInitProjectViewMatrix = true;
        }
        return 0;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        Bitmap bitmap;
        if (effectTexture != null && frameBuffer != null && !this.mIsStopAnimation) {
            this.mViewPortWidth = effectTexture.getWidth();
            this.mViewPortHeight = effectTexture.getHeight();
            if (this.mRotateAnimationBitmap != null) {
                EffectTexture effectTexture2 = this.mEffectTexture;
                if (effectTexture2 != null) {
                    TexGLUtils.deleteTexture(effectTexture2.getTexID());
                    this.mEffectTexture = null;
                }
                int i = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("process, use new bitmap, mRotatePlateAnimationBitmap = ");
                sb.append(this.mRotateAnimationBitmap);
                sb.append(", viewportWidth = ");
                sb.append(effectTexture.getWidth());
                sb.append(", viewportHeight = ");
                sb.append(effectTexture.getHeight());
                sb.append(", bitmap width = ");
                sb.append(this.mRotateAnimationBitmap.getWidth());
                sb.append(", bitmap height = ");
                sb.append(this.mRotateAnimationBitmap.getHeight());
                TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                bitmap = this.mRotateAnimationBitmap;
                this.mRotateAnimationBitmap = null;
                if (this.mRotatePlateAnimationStateCallback != null) {
                    TextureRenderLog.i(this.mTexType, this.LOG_TAG, "process, notify that we are starting drawing animation");
                    this.mRotatePlateAnimationStateCallback.onAnimationState(1);
                }
                this.mIsPlatePositionChanged = false;
                this.mIsInitProjectViewMatrix = false;
            } else {
                if (this.mIsPlatePositionChanged) {
                    VideoSurface.NotifyUIAnimationState notifyUIAnimationState = this.mRotatePlateAnimationStateCallback;
                    if (notifyUIAnimationState != null) {
                        notifyUIAnimationState.onAnimationState(2);
                    }
                    this.mIsPlatePositionChanged = false;
                }
                bitmap = null;
            }
            if (this.mEffectTexture == null && bitmap != null) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "process, create new effect texture");
                int iGenTexture = TexGLUtils.genTexture(3553);
                GLES20.glBindTexture(3553, iGenTexture);
                GLES20.glTexParameteri(3553, 10241, 9728);
                GLES20.glTexParameteri(3553, 10240, 9728);
                GLUtils.texImage2D(3553, 0, bitmap, 0);
                GLES20.glBindTexture(3553, 0);
                this.mEffectTexture = new EffectTexture((EffectTextureManager) null, iGenTexture, bitmap.getWidth(), bitmap.getHeight(), 3553, (Bundle) null);
                this.mCurrentRotationAngle = 0.0f;
            }
            if (this.mEffectTexture != null) {
                frameBuffer.bindTexture2D(effectTexture.getTexID());
                this.mNeedClear = false;
                super.process(this.mEffectTexture, null);
                frameBuffer.unbindTexture2D();
            }
        }
        return effectTexture;
    }
}
