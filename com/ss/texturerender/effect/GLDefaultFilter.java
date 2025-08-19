package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.ShaderHelper;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderer;
import com.ss.texturerender.VideoSurfaceTexture;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* loaded from: classes47.dex */
public class GLDefaultFilter extends AbsEffect {
    public int FLOAT_SIZE_BYTES;
    public int TEXTURE_VERTICES_DATA_STRIDE_BYTES;
    public int TRIANGLE_VERTICES_DATA_POS_OFFSET;
    public int TRIANGLE_VERTICES_DATA_STRIDE_BYTES;
    public int TRIANGLE_VERTICES_DATA_UV_OFFSET;
    public final String fragmentDefaultShader;
    public boolean isMirrorHorizontal;
    public boolean isMirrorVertical;
    public float mCropHeightNormalize;
    public float[] mCropTextureCoord;
    public float mCropWidthNormalize;
    public float mCropXNormalize;
    public float mCropYNormalize;
    public int mGLError;
    public ShortBuffer mIndexBuffers;
    public int mInputTextureHandle;
    public int mIsCallGLfinish;
    public float[] mLastCropParamNormalize;
    public float mLayoutAspectRatio;
    public int mLayoutMode;
    public boolean mNeedClear;
    public int mOutTexHeight;
    public Bundle mOutTexRect;
    public int mOutTexWidth;
    public int mProgram;
    public int mRotation;
    public int mTextureMagFilter;
    public int mTextureMinFilter;
    public FloatBuffer mTextureVertices;
    public FloatBuffer mTriangleVertices;
    public boolean mUseVBO;
    public int mViewPortHeight;
    public int mViewPortWidth;
    public int mViewPortX;
    public int mViewPortY;
    public int maPositionHandle;
    public int maTextureHandle;
    public int positionTextureVbo;
    public final String vertexDefaultShader;
    public static float[] mTriangleVerticesData = {-1.0f, -1.0f, 0.0f, 1.0f, -1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.0f};
    public static float[] mTextureVerticesData = {0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
    public static float[] mPostionTextureVerticesData = {-1.0f, -1.0f, 0.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f, 1.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f};

    public int onDrawFrameAfter() {
        return 0;
    }

    public int onDrawFrameBefore() {
        return 0;
    }

    public int onPrepareDrawFrame(EffectTexture effectTexture) {
        return 0;
    }

    public int updateRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        return -1;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        int i = this.mProgram;
        if (i > 0) {
            GLES20.glDeleteProgram(i);
        }
        return super.release();
    }

    public void resetRotationMirrorParams() {
        FloatBuffer floatBuffer = this.mTextureVertices;
        if (floatBuffer != null) {
            floatBuffer.position(0);
            FloatBuffer floatBuffer2 = this.mTextureVertices;
            floatBuffer2.put(mTextureVerticesData);
            floatBuffer2.position(0);
        }
    }

    private void reTransformIfNeeded() {
        int i;
        int i2;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(146) == 0 && (i2 = this.mRotation) != 0) {
            rotate(this.mTextureVertices, i2);
        }
        if (this.isMirrorHorizontal) {
            mirror(30, this.mTextureVertices);
        }
        if (this.isMirrorVertical) {
            mirror(31, this.mTextureVertices);
        }
        VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
        if (videoSurfaceTexture2 != null && videoSurfaceTexture2.getIntOption(146) == 1 && (i = this.mRotation) != 0) {
            rotate(this.mTextureVertices, i);
        }
    }

    public EffectTexture genTexture() {
        TextureRenderer textureRenderer = this.mParentRender;
        if (textureRenderer != null && textureRenderer.getEffectTextureManager() != null) {
            if (this.mSurfaceTexture != null) {
                return this.mParentRender.getEffectTextureManager().genTexture(this.mOutTexWidth, this.mOutTexHeight, this.mSurfaceTexture.getIntOption(130), this.mOutTexRect);
            }
            return this.mParentRender.getEffectTextureManager().genTexture(this.mOutTexWidth, this.mOutTexHeight, this.mOutTexRect);
        }
        return null;
    }

    public void resetCropParams() {
        Bundle bundle = new Bundle();
        bundle.putInt("action", 21);
        bundle.putInt("effect_type", 11);
        bundle.putFloat("width", 1.0f);
        bundle.putFloat("height", 1.0f);
        bundle.putFloat("x", 0.0f);
        bundle.putFloat("y", 0.0f);
        setOption(bundle);
    }

    public void resetClipParams() {
        float f = this.mCropXNormalize;
        float[] fArr = this.mLastCropParamNormalize;
        float f2 = fArr[0];
        if (f != f2 || this.mCropYNormalize != fArr[1] || this.mCropWidthNormalize != fArr[2] || this.mCropHeightNormalize != fArr[3]) {
            this.mCropXNormalize = f2;
            float f3 = fArr[1];
            this.mCropYNormalize = f3;
            float f4 = fArr[2];
            this.mCropWidthNormalize = f4;
            float f5 = fArr[3];
            this.mCropHeightNormalize = f5;
            if (this.mCropTextureCoord == null) {
                this.mCropTextureCoord = new float[8];
            }
            float[] fArr2 = this.mCropTextureCoord;
            fArr2[4] = f2;
            fArr2[0] = f2;
            fArr2[3] = f3;
            fArr2[1] = f3;
            float f6 = f2 + f4;
            fArr2[6] = f6;
            fArr2[2] = f6;
            float f7 = f3 + f5;
            fArr2[7] = f7;
            fArr2[5] = f7;
        }
    }

    public void initParam() {
        if (this.mUseVBO) {
            int[] iArr = new int[1];
            GLES20.glGenBuffers(1, iArr, 0);
            this.positionTextureVbo = iArr[0];
            FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(mPostionTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
            floatBufferAsFloatBuffer.put(mPostionTextureVerticesData);
            floatBufferAsFloatBuffer.position(0);
            GLES20.glBindBuffer(34962, this.positionTextureVbo);
            GLES20.glBufferData(34962, floatBufferAsFloatBuffer.capacity() * 4, floatBufferAsFloatBuffer, 35044);
            GLES20.glBindBuffer(34962, 0);
            return;
        }
        FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(mTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTextureVertices = floatBufferAsFloatBuffer2;
        floatBufferAsFloatBuffer2.put(mTextureVerticesData);
        floatBufferAsFloatBuffer2.position(0);
        FloatBuffer floatBufferAsFloatBuffer3 = ByteBuffer.allocateDirect(mTriangleVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTriangleVertices = floatBufferAsFloatBuffer3;
        floatBufferAsFloatBuffer3.put(mTriangleVerticesData);
        floatBufferAsFloatBuffer3.position(0);
    }

    public GLDefaultFilter(int i) {
        this(i, 7);
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int getIntOption(int i) {
        switch (i) {
            case 20001:
                return this.mViewPortWidth;
            case 20002:
                return this.mViewPortHeight;
            case 20003:
                return this.mViewPortX;
            case 20004:
                return this.mViewPortY;
            case 20005:
                return this.mGLError;
            default:
                return super.getIntOption(i);
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i != 11000) {
            if (i != 11001) {
                if (i != 11003) {
                    return super.getStringOption(i);
                }
                float[] fArr = this.mCropTextureCoord;
                if (fArr == null) {
                    return "";
                }
                return Arrays.toString(fArr);
            }
            return "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        }
        return "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position =  aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}\n";
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        boolean z;
        boolean z2;
        if (bundle == null) {
            z = false;
        } else {
            z = bundle.getBoolean("effect_use_vbo", false);
        }
        if (!EffectConfig.sTRUseVBO && !z) {
            z2 = false;
        } else {
            z2 = true;
        }
        this.mUseVBO = z2;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(126, this.mEffectType) == -1) {
            this.mSurfaceTexture.setOption(126, this.mEffectType, 0);
        }
        int iCompileShader = ShaderHelper.compileShader(35633, getStringOption(11000));
        int iCompileShader2 = ShaderHelper.compileShader(35632, getStringOption(11001));
        if (iCompileShader != 0 && iCompileShader2 != 0) {
            int iCreateAndLinkProgram = ShaderHelper.createAndLinkProgram(iCompileShader, iCompileShader2, null);
            this.mProgram = iCreateAndLinkProgram;
            if (iCreateAndLinkProgram == 0) {
                int i = this.mTexType;
                String str = this.LOG_TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("create program error,filter:");
                sb.append(this.mEffectType);
                TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
                this.mGLError = -1;
                VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
                if (videoSurfaceTexture2 != null) {
                    videoSurfaceTexture2.notifyInitError(9, this.mEffectType, "create program error");
                }
                return -1;
            }
            this.mInputTextureHandle = GLES20.glGetUniformLocation(iCreateAndLinkProgram, "sTexture");
            this.maPositionHandle = GLES20.glGetAttribLocation(this.mProgram, "aPosition");
            this.maTextureHandle = GLES20.glGetAttribLocation(this.mProgram, "aTextureCoord");
            initParam();
            this.mGLError = 0;
            return 0;
        }
        this.mGLError = -1;
        VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
        if (videoSurfaceTexture3 != null) {
            videoSurfaceTexture3.notifyInitError(8, this.mEffectType, "compile shader error");
        }
        return -1;
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        int i = bundle.getInt("action", -1);
        if (bundle.getInt("effect_type", -1) == 11) {
            if (i == 21 || i == 28 || i == 35) {
                float f = bundle.getFloat("width", 1.0f);
                float f2 = bundle.getFloat("height", 1.0f);
                float f3 = 0.0f;
                float f4 = bundle.getFloat("x", 0.0f);
                float f5 = bundle.getFloat("y", 0.0f);
                if (f4 <= 1.0f && f4 >= 0.0f && f5 <= 1.0f && f5 >= 0.0f && f > 0.0f && f2 > 0.0f) {
                    if (f5 == this.mCropYNormalize && f4 == this.mCropXNormalize && f == this.mCropWidthNormalize && f2 == this.mCropHeightNormalize) {
                        return;
                    }
                    this.mCropWidthNormalize = f;
                    this.mCropHeightNormalize = f2;
                    this.mCropXNormalize = f4;
                    this.mCropYNormalize = f5;
                    if (f4 < 0.0f) {
                        f4 = 0.0f;
                    }
                    this.mCropXNormalize = f4;
                    if (f5 >= 0.0f) {
                        f3 = f5;
                    }
                    this.mCropYNormalize = f3;
                    if (f4 + f > 1.0f) {
                        f = 1.0f - f4;
                    }
                    this.mCropWidthNormalize = f;
                    if (f3 + f2 > 1.0f) {
                        f2 = 1.0f - f3;
                    }
                    this.mCropHeightNormalize = f2;
                    this.mCropTextureCoord = new float[]{f4, f3, f4 + f, f3, f4, f3 + f2, f4 + f, f3 + f2};
                    int i2 = this.mTexType;
                    String str = this.LOG_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("param set success, bundle:");
                    sb.append(bundle);
                    TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
                }
            }
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        return process(effectTexture, frameBuffer, Boolean.TRUE);
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float f) {
        if (i == 27) {
            this.mLayoutAspectRatio = f;
        }
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float[] fArr) {
        if (i != 13000) {
            super.setOption(i, fArr);
        } else {
            if (fArr == null) {
                return;
            }
            this.mTextureVertices.position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
            this.mTextureVertices.put(fArr);
        }
    }

    public GLDefaultFilter(int i, int i2) {
        super(i, i2);
        this.vertexDefaultShader = "attribute vec4 aPosition;\nattribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvoid main() {\n  gl_Position =  aPosition;\n  vTextureCoord = aTextureCoord.xy;\n}\n";
        this.fragmentDefaultShader = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nvoid main() {\n  gl_FragColor = texture2D(sTexture, vTextureCoord);\n}\n";
        this.TRIANGLE_VERTICES_DATA_STRIDE_BYTES = 12;
        this.TEXTURE_VERTICES_DATA_STRIDE_BYTES = 8;
        this.FLOAT_SIZE_BYTES = 4;
        this.mViewPortWidth = -1;
        this.mViewPortHeight = -1;
        this.mNeedClear = true;
        this.mLayoutMode = 1;
        this.mLayoutAspectRatio = 0.5f;
        this.mCropWidthNormalize = 1.0f;
        this.mCropHeightNormalize = 1.0f;
        this.mLastCropParamNormalize = new float[]{0.0f, 0.0f, 1.0f, 1.0f};
        this.mTextureMinFilter = 9729;
        this.mTextureMagFilter = 9729;
        this.mIsCallGLfinish = 1;
        this.positionTextureVbo = -1;
        this.mInTextureTarget = 3553;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void clip(android.os.Bundle r13, com.ss.texturerender.effect.FrameBuffer r14) {
        /*
            r12 = this;
            float[] r1 = r12.mLastCropParamNormalize
            float r0 = r12.mCropXNormalize
            r11 = 0
            r1[r11] = r0
            float r0 = r12.mCropYNormalize
            r10 = 1
            r1[r10] = r0
            float r0 = r12.mCropWidthNormalize
            r9 = 2
            r1[r9] = r0
            float r0 = r12.mCropHeightNormalize
            r8 = 3
            r1[r8] = r0
            if (r13 == 0) goto L8b
            java.lang.String r0 = "x"
            r7 = 0
            float r5 = r13.getFloat(r0, r7)
            java.lang.String r0 = "y"
            float r4 = r13.getFloat(r0, r7)
            java.lang.String r0 = "width"
            r6 = 1065353216(0x3f800000, float:1.0)
            float r3 = r13.getFloat(r0, r6)
            java.lang.String r0 = "height"
            float r2 = r13.getFloat(r0, r6)
            if (r14 != 0) goto L8c
            float r1 = r12.mCropXNormalize
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 != 0) goto L4d
            float r0 = r12.mCropYNormalize
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 != 0) goto L4d
            float r0 = r12.mCropWidthNormalize
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 != 0) goto L4d
            float r0 = r12.mCropHeightNormalize
            int r0 = (r0 > r6 ? 1 : (r0 == r6 ? 0 : -1))
            if (r0 == 0) goto L8c
        L4d:
            float r1 = r1 * r3
            float r5 = r5 + r1
            r12.mCropXNormalize = r5
            float r0 = r12.mCropYNormalize
            float r0 = r0 * r2
            float r4 = r4 + r0
            r12.mCropYNormalize = r4
            float r0 = r12.mCropWidthNormalize
            float r0 = r0 * r3
            r12.mCropWidthNormalize = r0
            float r0 = r12.mCropHeightNormalize
            float r0 = r0 * r2
            r12.mCropHeightNormalize = r0
        L61:
            float[] r0 = r12.mCropTextureCoord
            if (r0 != 0) goto L6b
            r0 = 8
            float[] r0 = new float[r0]
            r12.mCropTextureCoord = r0
        L6b:
            float[] r3 = r12.mCropTextureCoord
            float r2 = r12.mCropXNormalize
            r0 = 4
            r3[r0] = r2
            r3[r11] = r2
            float r1 = r12.mCropYNormalize
            r3[r8] = r1
            r3[r10] = r1
            float r0 = r12.mCropWidthNormalize
            float r2 = r2 + r0
            r0 = 6
            r3[r0] = r2
            r3[r9] = r2
            float r0 = r12.mCropHeightNormalize
            float r1 = r1 + r0
            r0 = 7
            r3[r0] = r1
            r0 = 5
            r3[r0] = r1
        L8b:
            return
        L8c:
            r12.mCropXNormalize = r5
            r12.mCropYNormalize = r4
            r12.mCropWidthNormalize = r3
            r12.mCropHeightNormalize = r2
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.GLDefaultFilter.clip(android.os.Bundle, com.ss.texturerender.effect.FrameBuffer):void");
    }

    private void mirror(int i, FloatBuffer floatBuffer) {
        if (this.mTextureVertices == null) {
            return;
        }
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(mTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        if (floatBuffer != null) {
            floatBuffer.rewind();
            floatBufferAsFloatBuffer.put(floatBuffer);
            floatBuffer.rewind();
            floatBufferAsFloatBuffer.flip();
        } else {
            floatBufferAsFloatBuffer.put(mTextureVerticesData);
        }
        if (i == 30) {
            this.mTextureVertices.put(0, floatBufferAsFloatBuffer.get(2));
            this.mTextureVertices.put(1, floatBufferAsFloatBuffer.get(3));
            this.mTextureVertices.put(2, floatBufferAsFloatBuffer.get(0));
            this.mTextureVertices.put(3, floatBufferAsFloatBuffer.get(1));
            this.mTextureVertices.put(4, floatBufferAsFloatBuffer.get(6));
            this.mTextureVertices.put(5, floatBufferAsFloatBuffer.get(7));
            this.mTextureVertices.put(6, floatBufferAsFloatBuffer.get(4));
            this.mTextureVertices.put(7, floatBufferAsFloatBuffer.get(5));
        } else if (i == 31) {
            this.mTextureVertices.put(0, floatBufferAsFloatBuffer.get(4));
            this.mTextureVertices.put(1, floatBufferAsFloatBuffer.get(5));
            this.mTextureVertices.put(2, floatBufferAsFloatBuffer.get(6));
            this.mTextureVertices.put(3, floatBufferAsFloatBuffer.get(7));
            this.mTextureVertices.put(4, floatBufferAsFloatBuffer.get(0));
            this.mTextureVertices.put(5, floatBufferAsFloatBuffer.get(1));
            this.mTextureVertices.put(6, floatBufferAsFloatBuffer.get(2));
            this.mTextureVertices.put(7, floatBufferAsFloatBuffer.get(3));
        } else {
            FloatBuffer floatBuffer2 = this.mTextureVertices;
            floatBuffer2.put(floatBufferAsFloatBuffer);
            floatBuffer2.position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
        }
        floatBufferAsFloatBuffer.clear();
    }

    private void rotate(FloatBuffer floatBuffer, int i) {
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(mTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        if (floatBuffer != null) {
            floatBuffer.rewind();
            floatBufferAsFloatBuffer.put(floatBuffer);
            floatBuffer.rewind();
            floatBufferAsFloatBuffer.flip();
        } else {
            floatBufferAsFloatBuffer.put(mTextureVerticesData);
        }
        if (i < 0) {
            i += 360;
        }
        if (i == 90) {
            this.mTextureVertices.put(0, floatBufferAsFloatBuffer.get(2));
            this.mTextureVertices.put(1, floatBufferAsFloatBuffer.get(3));
            this.mTextureVertices.put(2, floatBufferAsFloatBuffer.get(6));
            this.mTextureVertices.put(3, floatBufferAsFloatBuffer.get(7));
            this.mTextureVertices.put(4, floatBufferAsFloatBuffer.get(0));
            this.mTextureVertices.put(5, floatBufferAsFloatBuffer.get(1));
            this.mTextureVertices.put(6, floatBufferAsFloatBuffer.get(4));
            this.mTextureVertices.put(7, floatBufferAsFloatBuffer.get(5));
        } else if (i == 180) {
            this.mTextureVertices.put(0, floatBufferAsFloatBuffer.get(6));
            this.mTextureVertices.put(1, floatBufferAsFloatBuffer.get(7));
            this.mTextureVertices.put(2, floatBufferAsFloatBuffer.get(4));
            this.mTextureVertices.put(3, floatBufferAsFloatBuffer.get(5));
            this.mTextureVertices.put(4, floatBufferAsFloatBuffer.get(2));
            this.mTextureVertices.put(5, floatBufferAsFloatBuffer.get(3));
            this.mTextureVertices.put(6, floatBufferAsFloatBuffer.get(0));
            this.mTextureVertices.put(7, floatBufferAsFloatBuffer.get(1));
        } else if (i == 270) {
            this.mTextureVertices.put(0, floatBufferAsFloatBuffer.get(4));
            this.mTextureVertices.put(1, floatBufferAsFloatBuffer.get(5));
            this.mTextureVertices.put(2, floatBufferAsFloatBuffer.get(0));
            this.mTextureVertices.put(3, floatBufferAsFloatBuffer.get(1));
            this.mTextureVertices.put(4, floatBufferAsFloatBuffer.get(6));
            this.mTextureVertices.put(5, floatBufferAsFloatBuffer.get(7));
            this.mTextureVertices.put(6, floatBufferAsFloatBuffer.get(2));
            this.mTextureVertices.put(7, floatBufferAsFloatBuffer.get(3));
        } else {
            FloatBuffer floatBuffer2 = this.mTextureVertices;
            floatBuffer2.put(floatBufferAsFloatBuffer);
            floatBuffer2.position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
        }
        floatBufferAsFloatBuffer.clear();
    }

    @Override // com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, int i2) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5 = false;
        if (i != 26) {
            if (i != 20006) {
                if (i != 158) {
                    if (i != 159) {
                        switch (i) {
                            case 29:
                                VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
                                if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(144) == 1) {
                                    if (this.mRotation != i2 || i2 != 0) {
                                        this.mRotation = i2;
                                        if (i2 != 0) {
                                            if (!this.isMirrorVertical && !this.isMirrorHorizontal) {
                                                rotate(null, i2);
                                                break;
                                            } else {
                                                rotate(this.mTextureVertices, i2);
                                                break;
                                            }
                                        } else {
                                            resetRotationMirrorParams();
                                            break;
                                        }
                                    }
                                } else {
                                    int i3 = this.mRotation;
                                    if (i3 != i2) {
                                        rotate(this.mTextureVertices, i2 - i3);
                                        this.mRotation = i2;
                                        break;
                                    }
                                }
                                break;
                            case 30:
                                VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
                                if (videoSurfaceTexture2 != null && videoSurfaceTexture2.getIntOption(144) == 1) {
                                    boolean z6 = this.isMirrorHorizontal;
                                    if (i2 > 0) {
                                        z4 = true;
                                    } else {
                                        z4 = false;
                                    }
                                    if (z6 != z4 || z6) {
                                        if (i2 > 0) {
                                            z5 = true;
                                        }
                                        this.isMirrorHorizontal = z5;
                                        if (z5) {
                                            mirror(30, null);
                                            break;
                                        } else {
                                            resetRotationMirrorParams();
                                            break;
                                        }
                                    }
                                } else {
                                    boolean z7 = this.isMirrorHorizontal;
                                    if (i2 > 0) {
                                        z3 = true;
                                    } else {
                                        z3 = false;
                                    }
                                    if (z7 != z3) {
                                        if (i2 > 0) {
                                            z5 = true;
                                        }
                                        this.isMirrorHorizontal = z5;
                                        mirror(30, this.mTextureVertices);
                                        break;
                                    }
                                }
                                break;
                            case 31:
                                VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
                                if (videoSurfaceTexture3 != null && videoSurfaceTexture3.getIntOption(144) == 1) {
                                    boolean z8 = this.isMirrorVertical;
                                    if (i2 > 0) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    if (z8 != z2 || z8) {
                                        if (i2 > 0) {
                                            z5 = true;
                                        }
                                        this.isMirrorVertical = z5;
                                        if (z5) {
                                            mirror(31, null);
                                            break;
                                        } else {
                                            resetRotationMirrorParams();
                                            break;
                                        }
                                    }
                                } else {
                                    boolean z9 = this.isMirrorVertical;
                                    if (i2 > 0) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    if (z9 != z) {
                                        if (i2 > 0) {
                                            z5 = true;
                                        }
                                        this.isMirrorVertical = z5;
                                        mirror(31, this.mTextureVertices);
                                        break;
                                    }
                                }
                                break;
                            default:
                                switch (i) {
                                    case 10006:
                                        this.mViewPortWidth = i2;
                                        break;
                                    case 10007:
                                        this.mViewPortHeight = i2;
                                        break;
                                    case 10008:
                                        this.mViewPortX = i2;
                                        break;
                                    case 10009:
                                        this.mViewPortY = i2;
                                        break;
                                    case 10010:
                                        if (i2 == 1) {
                                            z5 = true;
                                        }
                                        this.mNeedClear = z5;
                                        break;
                                    default:
                                        super.setOption(i, i2);
                                        break;
                                }
                        }
                        return;
                    }
                    this.mTextureMagFilter = i2;
                    return;
                }
                this.mTextureMinFilter = i2;
                return;
            }
            this.mIsCallGLfinish = i2;
            return;
        }
        if (this.mLayoutMode == i2) {
            return;
        }
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(mTextureVerticesData.length * this.FLOAT_SIZE_BYTES).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTextureVertices = floatBufferAsFloatBuffer;
        if (floatBufferAsFloatBuffer != null) {
            floatBufferAsFloatBuffer.put(mTextureVerticesData);
            floatBufferAsFloatBuffer.position(0);
        }
        this.mLayoutMode = i2;
        reTransformIfNeeded();
    }

    public int updateDefaultRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int iRound = Math.round(effectTexture.getWidth() * this.mCropWidthNormalize);
        int iRound2 = Math.round(effectTexture.getHeight() * this.mCropHeightNormalize);
        if (frameBuffer != null) {
            this.mOutTexWidth = iRound;
            this.mOutTexHeight = iRound2;
            this.mViewPortWidth = iRound;
            this.mViewPortHeight = iRound2;
            this.mViewPortY = 0;
            this.mViewPortX = 0;
            setOption(13000, this.mCropTextureCoord);
        } else {
            int i = this.mViewPortWidth;
            int i2 = this.mViewPortHeight;
            float f = iRound2;
            float f2 = iRound;
            float f3 = (f * 1.0f) / f2;
            float f4 = i2 * 1.0f;
            float f5 = i;
            float f6 = f4 / f5;
            int i3 = this.mLayoutMode;
            if (i3 == 0) {
                if (f6 > f3) {
                    int i4 = this.mRotation;
                    if (i4 != 90 && i4 != 270) {
                        this.mViewPortWidth = i;
                        this.mViewPortHeight = (int) (f5 * 1.0f * f3);
                        this.mViewPortX = 0;
                        this.mViewPortY = (int) ((i2 - r0) * this.mLayoutAspectRatio);
                    } else {
                        int iMin = Math.min((int) (f4 * f3), i);
                        this.mViewPortWidth = iMin;
                        this.mViewPortHeight = (int) ((iMin * 1.0f) / f3);
                        float f7 = i - iMin;
                        float f8 = this.mLayoutAspectRatio;
                        this.mViewPortX = (int) (f7 * f8);
                        this.mViewPortY = (int) ((i2 - r3) * f8);
                    }
                } else {
                    int i5 = this.mRotation;
                    if (i5 != 90 && i5 != 270) {
                        this.mViewPortWidth = (int) (f4 / f3);
                        this.mViewPortHeight = i2;
                        this.mViewPortX = (int) ((i - r0) * this.mLayoutAspectRatio);
                        this.mViewPortY = 0;
                    } else {
                        int iMin2 = Math.min((int) ((f5 * 1.0f) / f3), i2);
                        this.mViewPortHeight = iMin2;
                        this.mViewPortWidth = (int) (iMin2 * 1.0f * f3);
                        float f9 = this.mLayoutAspectRatio;
                        this.mViewPortX = (int) ((i - r0) * f9);
                        this.mViewPortY = (int) ((i2 - iMin2) * f9);
                    }
                }
                setOption(13000, this.mCropTextureCoord);
                if (this.mCropTextureCoord != null) {
                    reTransformIfNeeded();
                    return 0;
                }
            } else {
                if (i3 == 2) {
                    this.mViewPortWidth = i;
                    this.mViewPortHeight = i2;
                    this.mViewPortY = 0;
                    this.mViewPortX = 0;
                    int i6 = this.mRotation;
                    if (i6 != 90 && i6 != 270) {
                        if (f6 > f3) {
                            float f10 = 1.0f - (f3 / f6);
                            this.mTextureVertices.put(0, this.mCropXNormalize + (this.mCropWidthNormalize * f10 * this.mLayoutAspectRatio));
                            this.mTextureVertices.put(1, this.mCropYNormalize);
                            this.mTextureVertices.put(2, this.mCropXNormalize + (this.mCropWidthNormalize * (1.0f - (f10 * (1.0f - this.mLayoutAspectRatio)))));
                            this.mTextureVertices.put(5, this.mCropYNormalize + this.mCropHeightNormalize);
                        } else {
                            float f11 = 1.0f - (f6 / f3);
                            this.mTextureVertices.put(0, this.mCropXNormalize);
                            this.mTextureVertices.put(1, this.mCropYNormalize + (this.mCropHeightNormalize * f11 * this.mLayoutAspectRatio));
                            this.mTextureVertices.put(2, this.mCropXNormalize + this.mCropWidthNormalize);
                            this.mTextureVertices.put(5, this.mCropYNormalize + (this.mCropHeightNormalize * (1.0f - (f11 * (1.0f - this.mLayoutAspectRatio)))));
                        }
                    } else {
                        float f12 = (f2 * 1.0f) / f;
                        if (f6 > f12) {
                            float f13 = 1.0f - (f12 / f6);
                            this.mTextureVertices.put(0, this.mCropXNormalize);
                            this.mTextureVertices.put(1, this.mCropYNormalize + (this.mCropHeightNormalize * f13 * this.mLayoutAspectRatio));
                            this.mTextureVertices.put(2, this.mCropXNormalize + this.mCropWidthNormalize);
                            this.mTextureVertices.put(5, this.mCropYNormalize + (this.mCropHeightNormalize * (1.0f - (f13 * (1.0f - this.mLayoutAspectRatio)))));
                        } else {
                            float f14 = 1.0f - (f6 / f12);
                            this.mTextureVertices.put(0, this.mCropXNormalize + (this.mCropWidthNormalize * f14 * this.mLayoutAspectRatio));
                            this.mTextureVertices.put(1, this.mCropYNormalize);
                            this.mTextureVertices.put(2, this.mCropXNormalize + (this.mCropWidthNormalize * (1.0f - (f14 * this.mLayoutAspectRatio))));
                            this.mTextureVertices.put(5, this.mCropYNormalize + this.mCropHeightNormalize);
                        }
                    }
                    FloatBuffer floatBuffer = this.mTextureVertices;
                    floatBuffer.put(3, floatBuffer.get(1));
                    FloatBuffer floatBuffer2 = this.mTextureVertices;
                    floatBuffer2.put(4, floatBuffer2.get(0));
                    FloatBuffer floatBuffer3 = this.mTextureVertices;
                    floatBuffer3.put(6, floatBuffer3.get(2));
                    FloatBuffer floatBuffer4 = this.mTextureVertices;
                    floatBuffer4.put(7, floatBuffer4.get(5));
                    reTransformIfNeeded();
                    return 0;
                }
                this.mViewPortWidth = i;
                this.mViewPortHeight = i2;
                this.mViewPortY = 0;
                this.mViewPortX = 0;
                setOption(13000, this.mCropTextureCoord);
                if (this.mCropTextureCoord != null) {
                    reTransformIfNeeded();
                    return 0;
                }
            }
        }
        return 0;
    }

    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer, Boolean bool) {
        EffectTexture effectTextureGenTexture;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null && videoSurfaceTexture.getIntOption(126, this.mEffectType) == -1) {
            this.mSurfaceTexture.setOption(126, this.mEffectType, 0);
        }
        if (effectTexture.getTexTarget() != this.mInTextureTarget) {
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error, texture miss match, accept:");
            sb.append(this.mInTextureTarget);
            sb.append(",in:");
            sb.append(effectTexture.getTexTarget());
            TextureRenderLog.e(i, str, StringBuilderCache.release(sb));
            VideoSurfaceTexture videoSurfaceTexture2 = this.mSurfaceTexture;
            if (videoSurfaceTexture2 != null) {
                int i2 = this.mEffectType;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("error, texture miss match, accept:");
                sb2.append(this.mInTextureTarget);
                sb2.append(",in:");
                sb2.append(effectTexture.getTexTarget());
                videoSurfaceTexture2.notifyError(12, i2, StringBuilderCache.release(sb2));
            }
            return effectTexture;
        }
        if (onPrepareDrawFrame(effectTexture) != 0) {
            return effectTexture;
        }
        if (this.mProgram == 0) {
            int i3 = this.mTexType;
            String str2 = this.LOG_TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("program error,don't process,filter:");
            sb3.append(this.mEffectType);
            TextureRenderLog.e(i3, str2, StringBuilderCache.release(sb3));
            VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
            if (videoSurfaceTexture3 != null) {
                int i4 = this.mEffectType;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("program error,don't process,filter:");
                sb4.append(this.mEffectType);
                videoSurfaceTexture3.notifyError(13, i4, StringBuilderCache.release(sb4));
            }
            return effectTexture;
        }
        int i5 = this.mTexType;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("filter process start,type:");
        sb5.append(this.mEffectType);
        int iCheckGLError = TexGLUtils.checkGLError(i5, StringBuilderCache.release(sb5));
        if (iCheckGLError != 0) {
            this.mGLError = -1;
            VideoSurfaceTexture videoSurfaceTexture4 = this.mSurfaceTexture;
            if (videoSurfaceTexture4 != null) {
                videoSurfaceTexture4.notifyError(iCheckGLError, this.mEffectType, "");
            }
            return effectTexture;
        }
        VideoSurfaceTexture videoSurfaceTexture5 = this.mSurfaceTexture;
        if (videoSurfaceTexture5 != null) {
            videoSurfaceTexture5.currentEffectProcessBegin(this.mEffectType);
        }
        if (this.mDoClip) {
            clip(effectTexture.getRect(), frameBuffer);
        }
        if (updateRenderParam(effectTexture, frameBuffer) == -1) {
            updateDefaultRenderParam(effectTexture, frameBuffer);
        }
        if (frameBuffer != null) {
            if (this.mOutTexWidth == 0 || this.mOutTexHeight == 0) {
                int i6 = this.mTexType;
                String str3 = this.LOG_TAG;
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("error width or height, w:");
                sb6.append(this.mOutTexWidth);
                sb6.append(" h:");
                sb6.append(this.mOutTexHeight);
                TextureRenderLog.e(i6, str3, StringBuilderCache.release(sb6));
                VideoSurfaceTexture videoSurfaceTexture6 = this.mSurfaceTexture;
                if (videoSurfaceTexture6 != null) {
                    int i7 = this.mEffectType;
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append("error width or height, w:");
                    sb7.append(this.mOutTexWidth);
                    sb7.append(" h:");
                    sb7.append(this.mOutTexHeight);
                    videoSurfaceTexture6.notifyError(14, i7, StringBuilderCache.release(sb7));
                }
            }
            if (!this.mDoClip) {
                this.mOutTexRect = effectTexture.getRect();
            }
            effectTextureGenTexture = genTexture();
            if (effectTextureGenTexture == null) {
                if (this.mDoClip) {
                    resetClipParams();
                }
                return effectTexture;
            }
            frameBuffer.bindTexture2D(effectTextureGenTexture.getTexID());
        } else {
            effectTextureGenTexture = null;
        }
        GLES20.glUseProgram(this.mProgram);
        Boolean boolValueOf = Boolean.valueOf(this.mNeedClear);
        VideoSurfaceTexture videoSurfaceTexture7 = this.mSurfaceTexture;
        if (videoSurfaceTexture7 != null && videoSurfaceTexture7.getIntOption(179) != 0) {
            boolValueOf = Boolean.FALSE;
        }
        if (this.mNeedClear && boolValueOf.booleanValue()) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glViewport(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
        if (this.mUseVBO) {
            GLES20.glBindBuffer(34962, this.positionTextureVbo);
            GLES20.glVertexAttribPointer(this.maPositionHandle, 3, 5126, false, 20, 0);
            GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, 20, 12);
            GLES20.glEnableVertexAttribArray(this.maPositionHandle);
            GLES20.glEnableVertexAttribArray(this.maTextureHandle);
            GLES20.glBindBuffer(34962, 0);
        } else {
            this.mTriangleVertices.position(this.TRIANGLE_VERTICES_DATA_POS_OFFSET);
            GLES20.glVertexAttribPointer(this.maPositionHandle, 3, 5126, false, this.TRIANGLE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTriangleVertices);
            GLES20.glEnableVertexAttribArray(this.maPositionHandle);
            this.mTextureVertices.position(this.TRIANGLE_VERTICES_DATA_UV_OFFSET);
            GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, this.TEXTURE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTextureVertices);
            GLES20.glEnableVertexAttribArray(this.maTextureHandle);
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.mInTextureTarget, effectTexture.getTexID());
        GLES20.glTexParameteri(this.mInTextureTarget, 10241, this.mTextureMinFilter);
        GLES20.glTexParameteri(this.mInTextureTarget, 10240, this.mTextureMagFilter);
        GLES20.glUniform1i(this.mInputTextureHandle, 0);
        onDrawFrameBefore();
        int i8 = this.mTexType;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("filter glDrawArrays before,type:");
        sb8.append(this.mEffectType);
        int iCheckGLError2 = TexGLUtils.checkGLError(i8, StringBuilderCache.release(sb8));
        if (iCheckGLError2 == 0) {
            GLES20.glDrawArrays(5, 0, 4);
            this.mGLError = 0;
        } else {
            this.mGLError = -1;
            VideoSurfaceTexture videoSurfaceTexture8 = this.mSurfaceTexture;
            if (videoSurfaceTexture8 != null) {
                int i9 = this.mEffectType;
                StringBuilder sb9 = StringBuilderCache.get();
                sb9.append("filter glDrawArrays before,type:");
                sb9.append(this.mEffectType);
                videoSurfaceTexture8.notifyError(iCheckGLError2, i9, StringBuilderCache.release(sb9));
            }
        }
        onDrawFrameAfter();
        GLES20.glBindTexture(this.mInTextureTarget, 0);
        GLES20.glDisableVertexAttribArray(this.maPositionHandle);
        GLES20.glDisableVertexAttribArray(this.maTextureHandle);
        int i10 = this.mIsCallGLfinish;
        VideoSurfaceTexture videoSurfaceTexture9 = this.mSurfaceTexture;
        if (videoSurfaceTexture9 != null && videoSurfaceTexture9.getIntOption(178) != 0) {
            i10 = 0;
        }
        VideoSurfaceTexture videoSurfaceTexture10 = this.mSurfaceTexture;
        if (videoSurfaceTexture10 != null && videoSurfaceTexture10.getLastComeFrameType() == 3) {
            i10 = 1;
        }
        if (this.mIsCallGLfinish == 1 && i10 == 1) {
            GLES20.glFinish();
        }
        if (frameBuffer != null) {
            frameBuffer.unbindTexture2D();
        }
        if (this.mDoClip) {
            resetClipParams();
        }
        VideoSurfaceTexture videoSurfaceTexture11 = this.mSurfaceTexture;
        if (videoSurfaceTexture11 != null) {
            videoSurfaceTexture11.currentEffectProcessEnd(this.mEffectType);
        }
        int i11 = this.mTexType;
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("filter glDrawArrays after,type:");
        sb10.append(this.mEffectType);
        int iCheckGLError3 = TexGLUtils.checkGLError(i11, StringBuilderCache.release(sb10));
        if (this.mGLError == 0 && iCheckGLError3 == 0) {
            VideoSurfaceTexture videoSurfaceTexture12 = this.mSurfaceTexture;
            if (videoSurfaceTexture12 != null) {
                videoSurfaceTexture12.setOption(19, this.mEffectType, 1);
                if (this.mTrackEvent) {
                    this.mSurfaceTexture.getEventLogger().setViewPort(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
                    this.mSurfaceTexture.getEventLogger().setTexCoords(this.mTextureVertices);
                    this.mSurfaceTexture.getEventLogger().setTexSize(effectTexture.getWidth(), effectTexture.getHeight());
                    this.mSurfaceTexture.getEventLogger().setLayoutMode(this.mLayoutMode);
                    this.mSurfaceTexture.getEventLogger().setRotation(this.mRotation);
                    if (this.isMirrorVertical) {
                        this.mSurfaceTexture.getEventLogger().setMirror(1);
                    } else {
                        this.mSurfaceTexture.getEventLogger().setMirror(0);
                    }
                    this.mSurfaceTexture.getEventLogger().setCropParams(this.mCropXNormalize, this.mCropYNormalize, this.mCropWidthNormalize, this.mCropHeightNormalize);
                }
            }
            if (bool.booleanValue()) {
                effectTexture.giveBack();
            }
            return effectTextureGenTexture;
        }
        VideoSurfaceTexture videoSurfaceTexture13 = this.mSurfaceTexture;
        if (videoSurfaceTexture13 != null) {
            int i12 = this.mEffectType;
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("filter glDrawArrays after,type:");
            sb11.append(this.mEffectType);
            videoSurfaceTexture13.notifyError(iCheckGLError3, i12, StringBuilderCache.release(sb11));
        }
        if (effectTextureGenTexture != null) {
            effectTextureGenTexture.giveBack();
        }
        this.mGLError = -1;
        return effectTexture;
    }
}
