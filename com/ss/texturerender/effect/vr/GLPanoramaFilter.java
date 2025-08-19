package com.ss.texturerender.effect.vr;

import android.content.Context;
import android.opengl.GLES20;
import android.opengl.Matrix;
import android.os.Build;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.OrientationEventListener;
import android.view.WindowManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.texturerender.DeviceManager;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.VideoSurfaceTexture;
import com.ss.texturerender.effect.AbsEffect;
import com.ss.texturerender.effect.EffectTexture;
import com.ss.texturerender.effect.FrameBuffer;
import com.ss.texturerender.effect.GLDefaultFilter;
import com.ss.texturerender.effect.vr.director.IDirector;
import com.ss.texturerender.effect.vr.director.IDirectorEventListener;
import com.ss.texturerender.effect.vr.director.TouchDirector;
import com.ss.texturerender.effect.vr.director.picodirector.PicoDirector;
import com.ss.texturerender.effect.vr.director.sensordirector.SensorDirector;
import com.ss.texturerender.effect.vr.distortion.BrownDistortion;
import com.ss.texturerender.math.Quaternion;
import java.lang.reflect.Array;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.FloatBuffer;
import java.nio.ShortBuffer;
import java.util.Arrays;

/* loaded from: classes47.dex */
public class GLPanoramaFilter extends GLDefaultFilter implements IDirectorEventListener {
    public static int LEFT;
    public float DEFAULT_OUT_TEXTURE_SCALE;
    public float DEFAULT_PERSPEC_VIEW;
    public final String eac180FragShader;
    public final String eacFragShader;
    public int mBackTextureSize;
    public float mCMPFaceInnerPadding;
    public float[] mCubeRotatesPerFace;
    public float[] mCubeTexOffsetPerFace;
    public int mDesireViewSize;
    public boolean mDidGetInitialModelMatrix;
    public int mDirectMode;
    public Display mDisplay;
    public BrownDistortion mDistortion;
    public float[] mDistortionCoeffs;
    public short[][] mDistortionIndex;
    public ShortBuffer[] mDistortionIndexBuffer;
    public float[][] mDistortionPos;
    public float[][] mDistortionTex;
    public FloatBuffer[] mDistortionTextureBuffer;
    public FloatBuffer[] mDistortionTriangleBuffer;
    public int mEBO;
    public boolean mEnableTouchScaler;
    public float mExpandCoef;
    public int mExpandCoefHandle;
    public float[] mFov;
    public float[][] mFovTan;
    public int mFreezeDirector;
    public float[] mFreezeModelMatrix;
    public float mHalfEyeDistance;
    public int mHeadposeCallbackCounter;
    public float[] mIdentityMat;
    public float[] mInitialModelMatrixInvert;
    public boolean mIsProcessed;
    public Quaternion mLastCallbackHeadpose;
    public float mLensToScreenDistance;
    public int mMVPMatrixHandle;
    public float[] mModelMatrix;
    public int mOffsetPitch;
    public int mOffsetYaw;
    public OrientationEventHandler mOrientationEventHandler;
    public float mOutTextureScale;
    public int mPanoMode;
    public float mPerspecView;
    public float mPerspecViewRatio;
    public float[] mProjectionMatrix;
    public float[] mRotateMatrix;
    public int mScreenH;
    public int mScreenW;
    public IDirector mSensorDirector;
    public boolean mSensorDirectorEnabled;
    public int mSpaceOrientationPitch;
    public int mTexVBO;
    public FloatBuffer mTextureVerticesRight;
    public TouchDirector mTouchDirector;
    public TouchScaler mTouchScaler;
    public float mTrayToLensDis;
    public boolean mUseInitialHeadPoseAsFront;
    public int mVRModel;
    public int mVerVBO;
    public int mVideoProjectModel;
    public int mVideoStyle;
    public float[] mViewMatrix;
    public int mViewSize;
    public float mZOffset;
    public int mZOffsetHandle;
    public final String offsetCubicFragShader;
    public final String vertexDefaultShader;
    public static float[] SIDE_BY_SIDE_TEXSCALE_LEFT = {0.5f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    public static float[] SIDE_BY_SIDE_TEXSCALE_RIGHT = {0.5f, 0.0f, 0.5f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    public static float[] TOP_BOTTOM_TEXSCALE_LEFT = {1.0f, 0.0f, 0.0f, 0.0f, 0.5f, 0.0f, 0.0f, 0.0f, 0.0f};
    public static float[] TOP_BOTTOM_TEXSCALE_RIGHT = {1.0f, 0.0f, 0.0f, 0.0f, 0.5f, 0.5f, 0.0f, 0.0f, 0.0f};
    public static float[] TEXSCALE_2D = {1.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f};
    public static float mRadius = 1.0f;
    public static float METERS_PER_INCH = 0.0254f;
    public static int RIGHT = 1;
    public static float ZNEAR = 0.1f;
    public static float ZFAR = 100.0f;
    public static int RESOLUTION = 40;

    public float getExpandCoef() {
        return this.mExpandCoef;
    }

    public void registTouchDirector() {
        TouchDirector touchDirector;
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture != null && (touchDirector = this.mTouchDirector) != null) {
            if (this.mFreezeDirector == 2) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "freezing touch,don't regist");
            } else {
                videoSurfaceTexture.registerTouchListener(touchDirector);
            }
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        IDirector iDirector = this.mSensorDirector;
        if (iDirector != null) {
            iDirector.stop();
            this.mSensorDirector = null;
        }
        OrientationEventHandler orientationEventHandler = this.mOrientationEventHandler;
        if (orientationEventHandler != null) {
            orientationEventHandler.disable();
            this.mOrientationEventHandler = null;
        }
        this.mIsProcessed = false;
        return super.release();
    }

    public void startSensorDirector() {
        IDirector iDirector = this.mSensorDirector;
        if (iDirector != null) {
            if (this.mFreezeDirector == 0) {
                iDirector.start();
            } else {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "freezing,don't start");
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int getShaderType() {
        /*
            r5 = this;
            int r1 = r5.mViewSize
            r0 = 90
            r4 = 1
            if (r1 == r0) goto L14
            r0 = 180(0xb4, float:2.52E-43)
            if (r1 != r0) goto L2c
            int r0 = r5.mVRModel
            if (r0 != r4) goto L2c
            int r0 = r5.mVideoProjectModel
            r4 = 2
            if (r0 != r4) goto L2c
        L14:
            int r3 = r5.mTexType
            java.lang.String r2 = r5.LOG_TAG
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "pano_eac:"
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.texturerender.TextureRenderLog.i(r3, r2, r0)
            return r4
        L2c:
            r4 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.texturerender.effect.vr.GLPanoramaFilter.getShaderType():int");
    }

    public void handleDirectModeChange() {
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleDirectModeChange mDirectMode:");
        sb.append(this.mDirectMode);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        int i2 = this.mDirectMode;
        if (i2 == 1) {
            startSensorDirector();
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.unRegisterTouchListener(this.mTouchDirector);
                return;
            }
            return;
        }
        if (i2 == 2) {
            IDirector iDirector = this.mSensorDirector;
            if (iDirector != null) {
                iDirector.stop();
            }
            registTouchDirector();
            return;
        }
        startSensorDirector();
        registTouchDirector();
    }

    public void handleTouchScalerChange() {
        if (this.mSurfaceTexture == null) {
            TextureRenderLog.i(this.mTexType, this.LOG_TAG, "Error: handleTouchScalerChange mSurfaceTexture is null");
            return;
        }
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleTouchScalerChange mEnableTouchScaler:");
        sb.append(this.mEnableTouchScaler);
        TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
        if (this.mEnableTouchScaler) {
            this.mTouchScaler.start();
            this.mSurfaceTexture.registerTouchListener(this.mTouchScaler);
        } else {
            this.mSurfaceTexture.unRegisterTouchListener(this.mTouchScaler);
            this.mTouchScaler.stop();
        }
    }

    private void initGLData() {
        if (this.mEBO <= 0) {
            int[] iArr = new int[1];
            GLES20.glGenBuffers(1, iArr, 0);
            int i = iArr[0];
            if (i == 0) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "glGenBuffers bufferID: 0");
                return;
            }
            this.mEBO = i;
        }
        if (this.mIndexBuffers == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "mIndexBuffers is null");
            return;
        }
        GLES20.glBindBuffer(34963, this.mEBO);
        this.mIndexBuffers.position(0);
        GLES20.glBufferData(34963, this.mIndexBuffers.capacity() * 2, this.mIndexBuffers, 35044);
        GLES20.glBindBuffer(34963, 0);
        if (this.mVerVBO <= 0) {
            int[] iArr2 = new int[1];
            GLES20.glGenBuffers(1, iArr2, 0);
            int i2 = iArr2[0];
            if (i2 == 0) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "glGenBuffers bufferID: 0");
                return;
            }
            this.mVerVBO = i2;
        }
        if (this.mTriangleVertices == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "mTriangleVertices is null");
            return;
        }
        GLES20.glBindBuffer(34962, this.mVerVBO);
        this.mTriangleVertices.position(0);
        GLES20.glBufferData(34962, this.mTriangleVertices.capacity() * 4, this.mTriangleVertices, 35044);
        GLES20.glBindBuffer(34962, 0);
        if (this.mTexVBO <= 0) {
            int[] iArr3 = new int[1];
            GLES20.glGenBuffers(1, iArr3, 0);
            int i3 = iArr3[0];
            if (i3 == 0) {
                TextureRenderLog.i(this.mTexType, this.LOG_TAG, "glGenBuffers bufferID: 0");
                return;
            }
            this.mTexVBO = i3;
        }
        if (this.mTextureVertices == null) {
            TextureRenderLog.e(this.mTexType, this.LOG_TAG, "mTextureVertices is null");
            return;
        }
        GLES20.glBindBuffer(34962, this.mTexVBO);
        this.mTextureVertices.position(0);
        GLES20.glBufferData(34962, this.mTextureVertices.capacity() * 4, this.mTextureVertices, 35044);
        GLES20.glBindBuffer(34962, 0);
    }

    public void construct() {
        this.mOrder = 90;
        this.mEnableTouchScaler = true;
        this.mTouchScaler = new TouchScaler(this.mTexType);
        this.mDistortion = new BrownDistortion(this.mDistortionCoeffs, this.mTexType);
        int i = RESOLUTION;
        Class cls = Float.TYPE;
        this.mDistortionTex = (float[][]) Array.newInstance((Class<?>) cls, 2, i * i * 2);
        int i2 = RESOLUTION;
        this.mDistortionPos = (float[][]) Array.newInstance((Class<?>) cls, 2, i2 * i2 * 2);
        int i3 = RESOLUTION;
        this.mDistortionIndex = (short[][]) Array.newInstance((Class<?>) Short.TYPE, 2, ((i3 - 1) * 2 * i3) + (i3 - 2));
        this.mDistortionTriangleBuffer = new FloatBuffer[2];
        this.mDistortionTextureBuffer = new FloatBuffer[2];
        this.mDistortionIndexBuffer = new ShortBuffer[2];
        this.mFovTan = (float[][]) Array.newInstance((Class<?>) cls, 2, 4);
        float[] fArr = new float[16];
        this.mIdentityMat = fArr;
        Matrix.setIdentityM(fArr, 0);
        TextureRenderLog.i(this.mTexType, this.LOG_TAG, "new GLPanoramaFilter");
    }

    public class OrientationEventHandler extends OrientationEventListener {
        @Override // android.view.OrientationEventListener
        public void onOrientationChanged(int i) {
            boolean z;
            GLPanoramaFilter gLPanoramaFilter = GLPanoramaFilter.this;
            TouchDirector touchDirector = gLPanoramaFilter.mTouchDirector;
            if (touchDirector != null) {
                if (gLPanoramaFilter.mDirectMode != 2 && gLPanoramaFilter.mSensorDirectorEnabled) {
                    z = true;
                } else {
                    z = false;
                }
                touchDirector.updateDeviceOrientation(i, z);
            }
        }

        public OrientationEventHandler(Context context) {
            super(context);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int getIntOption(int i) {
        if (i == 10004) {
            if (DeviceManager.isVRDevice()) {
                return 36197;
            }
        } else if (i == 10012) {
            return this.mPanoMode;
        }
        return super.getIntOption(i);
    }

    public void draw(ShortBuffer shortBuffer) {
        float[] fArr = new float[16];
        Matrix.multiplyMM(fArr, 0, this.mViewMatrix, 0, this.mModelMatrix, 0);
        Matrix.multiplyMM(fArr, 0, this.mProjectionMatrix, 0, fArr, 0);
        GLES20.glUniformMatrix4fv(this.mMVPMatrixHandle, 1, false, fArr, 0);
        shortBuffer.position(0);
        GLES20.glBindBuffer(34963, this.mEBO);
        GLES20.glDrawElements(4, shortBuffer.remaining(), 5123, 0);
        GLES20.glBindBuffer(34963, 0);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i != 11000) {
            if (i != 11001) {
                return super.getStringOption(i);
            }
            int i2 = this.mVRModel;
            if (i2 == 2) {
                if (this.mViewSize == 180) {
                    return "#define PI 3.14159265359\nprecision highp float;\nvarying vec2 vTextureCoord;\nvarying vec3 verPosition;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvec2 EACTransFunc(vec2 oriCoord, float expand) {\n    vec2 resultCoord;\n    float xStep = -1.0 / 6.0 + step(1.0 / 6.0, oriCoord.x) / 3.0 + step(3.0 / 6.0, oriCoord.x) / 3.0 + step(2.0 / 3.0, oriCoord.x) / 6.0;\n    float yStep = 0.0;\n    resultCoord.x = (atan(((oriCoord.x - xStep) * 6.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 6.0 + xStep;\n    resultCoord.y = (atan(((oriCoord.y - yStep) * 2.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 2.0 + yStep;\n    return resultCoord;\n}\nvoid main() {\n    vec3 eacResult = vec3(EACTransFunc(vTextureCoord, expandCoef), 1.0) * texScale;\n    gl_FragColor = step(0.0, -verPosition.z) * texture2D(sTexture, eacResult.xy);\n}";
                }
                return "#define PI 3.14159265359\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvec2 EACTransFunc(vec2 oriCoord, float expand) {\n    vec2 resultCoord;\n    float xStep = 1.0 / 3.0 * clamp(floor(oriCoord.x * 3.0), 0.0, 2.0);\n    float yStep = 0.5 * step(0.5, oriCoord.y);\n    resultCoord.x = (atan(((oriCoord.x - xStep) * 6.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 6.0 + xStep;\n    resultCoord.y = (atan(((oriCoord.y - yStep) * 4.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 4.0 + yStep;\n    return resultCoord;\n}\nvoid main() {\n    vec3 eacResult = vec3(EACTransFunc(vTextureCoord, expandCoef), 1.0) * texScale;\n    gl_FragColor = texture2D(sTexture,  eacResult.xy);\n}";
            }
            if (i2 == 3) {
                return "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nvarying vec3 verPosition;\nuniform vec3 zOffset;\nuniform int cubemapMode;\nuniform vec2 texOffset[6];\nuniform mat2 rotates[6];\nuniform mat3 texScale;//one eye and two eye scale\nvec2 cubeToTexture(vec3 cubeCoord, float expand) {\n    vec2 result;\n    float absX = abs(cubeCoord.x);\n    float absY = abs(cubeCoord.y);\n    float absZ = abs(cubeCoord.z);\n    int index;//0:left 1:front 2:right 3:top 4:back 5:bottom\n    if (-cubeCoord.z >= absX && -cubeCoord.z >= absY) {\n        result = vec2(cubeCoord.x, cubeCoord.y);\n        index = 1;\n    } else if (cubeCoord.z >= absX && cubeCoord.z >= absY) {\n        result = vec2(-cubeCoord.x, cubeCoord.y);\n        index = 4;\n    } else if (cubeCoord.y >= absX && cubeCoord.y >= absZ) {\n        result = vec2(cubeCoord.x, cubeCoord.z);\n        index = 3;\n    } else if (-cubeCoord.y >= absX && -cubeCoord.y >= absZ) {\n        result = vec2(cubeCoord.x, -cubeCoord.z);\n        index = 5;\n    } else if (cubeCoord.x >= absY && cubeCoord.x >= absZ) {\n        result = vec2(cubeCoord.z, cubeCoord.y);\n        index = 2;\n    } else {\n        result = vec2(-cubeCoord.z, cubeCoord.y);\n        index = 0;\n    }\n    result = result * rotates[index] / expand;\n    result = vec2((result.x + 1.0) / 6.0, (result.y + 1.0) / 4.0) + texOffset[index];\n    return result;\n}\nvec2 offsetCubicTransFunc(vec3 inCubePosition) {\n    inCubePosition = inCubePosition - zOffset;\n    inCubePosition = inCubePosition / max(max(abs(inCubePosition.x),abs(inCubePosition.y)),abs(inCubePosition.z));\n    return cubeToTexture(inCubePosition, expandCoef);\n}\nvoid main() {\n    vec3 result = vec3(offsetCubicTransFunc(verPosition),1.0) * texScale;\n    gl_FragColor = texture2D(sTexture, result.xy);\n}";
            }
            if (i2 != 4 && i2 != 5) {
                return super.getStringOption(i);
            }
            return "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvoid main() {\n    vec3 result = vec3((vTextureCoord - 0.5) / expandCoef + 0.5, 1.0) * texScale;\n    gl_FragColor = texture2D(sTexture, result.xy);\n}";
        }
        return "attribute vec4 aPosition;\nuniform mat4 u_MVPMatrix;\nuniform mat4 rotateMatrix;attribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec3 verPosition;void main() {\n  gl_Position =  u_MVPMatrix * rotateMatrix * aPosition;\n  vTextureCoord = aTextureCoord.xy;\n  verPosition = aPosition.xyz;}\n";
    }

    private void renderDistortion(int i) {
        this.mDistortionTriangleBuffer[i].position(0);
        GLES20.glVertexAttribPointer(this.maPositionHandle, 2, 5126, false, 8, (Buffer) this.mDistortionTriangleBuffer[i]);
        GLES20.glEnableVertexAttribArray(this.maPositionHandle);
        this.mDistortionTextureBuffer[i].position(0);
        GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, 8, (Buffer) this.mDistortionTextureBuffer[i]);
        GLES20.glEnableVertexAttribArray(this.maTextureHandle);
        this.mDistortionIndexBuffer[i].position(0);
        GLES20.glDrawElements(5, this.mDistortionIndexBuffer[i].remaining(), 5123, this.mDistortionIndexBuffer[i]);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(Bundle bundle) {
        if (bundle != null && this.mEffectType == bundle.getInt("effect_type")) {
            int i = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setOption:");
            sb.append(bundle.toString());
            TextureRenderLog.i(i, str, StringBuilderCache.release(sb));
            if (bundle.getInt("action") == 134) {
                IDirector iDirector = this.mSensorDirector;
                if (iDirector != null) {
                    iDirector.stop();
                    this.mSensorDirector.reset();
                    startSensorDirector();
                }
                TouchDirector touchDirector = this.mTouchDirector;
                if (touchDirector != null) {
                    touchDirector.stop();
                    this.mTouchDirector.reset();
                    this.mTouchDirector.start();
                }
                TouchScaler touchScaler = this.mTouchScaler;
                if (touchScaler != null && this.mEnableTouchScaler) {
                    touchScaler.stop();
                    this.mTouchScaler.start();
                    return;
                }
                return;
            }
            return;
        }
        super.setOption(bundle);
    }

    public void updateOutTexSize(float f) {
        if (this.mVideoProjectModel == 2 && this.mViewSize == 180) {
            this.mOutTexHeight = (int) Math.ceil(((this.mPerspecView / this.mPerspecViewRatio) / 90.0f) * this.mSurfaceTexture.getTexHeight() * this.mOutTextureScale);
        } else {
            this.mOutTexHeight = (int) Math.ceil(((this.mPerspecView / this.mPerspecViewRatio) / 180.0f) * this.mSurfaceTexture.getTexHeight() * this.mOutTextureScale);
        }
        int i = this.mOutTexHeight;
        this.mOutTexHeight = ((4 - (i % 4)) % 4) + i;
        this.mOutTexWidth = (int) Math.ceil(r0 * 1.0f * f);
        int i2 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pano OutTex h:");
        sb.append(this.mOutTexHeight);
        sb.append(" w:");
        sb.append(this.mOutTexWidth);
        sb.append(",viewPortRatio:");
        sb.append(f);
        TextureRenderLog.d(i2, str, StringBuilderCache.release(sb));
    }

    public GLPanoramaFilter(int i) {
        super(i, 8);
        this.vertexDefaultShader = "attribute vec4 aPosition;\nuniform mat4 u_MVPMatrix;\nuniform mat4 rotateMatrix;attribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec3 verPosition;void main() {\n  gl_Position =  u_MVPMatrix * rotateMatrix * aPosition;\n  vTextureCoord = aTextureCoord.xy;\n  verPosition = aPosition.xyz;}\n";
        this.eacFragShader = "#define PI 3.14159265359\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvec2 EACTransFunc(vec2 oriCoord, float expand) {\n    vec2 resultCoord;\n    float xStep = 1.0 / 3.0 * clamp(floor(oriCoord.x * 3.0), 0.0, 2.0);\n    float yStep = 0.5 * step(0.5, oriCoord.y);\n    resultCoord.x = (atan(((oriCoord.x - xStep) * 6.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 6.0 + xStep;\n    resultCoord.y = (atan(((oriCoord.y - yStep) * 4.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 4.0 + yStep;\n    return resultCoord;\n}\nvoid main() {\n    vec3 eacResult = vec3(EACTransFunc(vTextureCoord, expandCoef), 1.0) * texScale;\n    gl_FragColor = texture2D(sTexture,  eacResult.xy);\n}";
        this.eac180FragShader = "#define PI 3.14159265359\nprecision highp float;\nvarying vec2 vTextureCoord;\nvarying vec3 verPosition;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvec2 EACTransFunc(vec2 oriCoord, float expand) {\n    vec2 resultCoord;\n    float xStep = -1.0 / 6.0 + step(1.0 / 6.0, oriCoord.x) / 3.0 + step(3.0 / 6.0, oriCoord.x) / 3.0 + step(2.0 / 3.0, oriCoord.x) / 6.0;\n    float yStep = 0.0;\n    resultCoord.x = (atan(((oriCoord.x - xStep) * 6.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 6.0 + xStep;\n    resultCoord.y = (atan(((oriCoord.y - yStep) * 2.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 2.0 + yStep;\n    return resultCoord;\n}\nvoid main() {\n    vec3 eacResult = vec3(EACTransFunc(vTextureCoord, expandCoef), 1.0) * texScale;\n    gl_FragColor = step(0.0, -verPosition.z) * texture2D(sTexture, eacResult.xy);\n}";
        this.offsetCubicFragShader = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nvarying vec3 verPosition;\nuniform vec3 zOffset;\nuniform int cubemapMode;\nuniform vec2 texOffset[6];\nuniform mat2 rotates[6];\nuniform mat3 texScale;//one eye and two eye scale\nvec2 cubeToTexture(vec3 cubeCoord, float expand) {\n    vec2 result;\n    float absX = abs(cubeCoord.x);\n    float absY = abs(cubeCoord.y);\n    float absZ = abs(cubeCoord.z);\n    int index;//0:left 1:front 2:right 3:top 4:back 5:bottom\n    if (-cubeCoord.z >= absX && -cubeCoord.z >= absY) {\n        result = vec2(cubeCoord.x, cubeCoord.y);\n        index = 1;\n    } else if (cubeCoord.z >= absX && cubeCoord.z >= absY) {\n        result = vec2(-cubeCoord.x, cubeCoord.y);\n        index = 4;\n    } else if (cubeCoord.y >= absX && cubeCoord.y >= absZ) {\n        result = vec2(cubeCoord.x, cubeCoord.z);\n        index = 3;\n    } else if (-cubeCoord.y >= absX && -cubeCoord.y >= absZ) {\n        result = vec2(cubeCoord.x, -cubeCoord.z);\n        index = 5;\n    } else if (cubeCoord.x >= absY && cubeCoord.x >= absZ) {\n        result = vec2(cubeCoord.z, cubeCoord.y);\n        index = 2;\n    } else {\n        result = vec2(-cubeCoord.z, cubeCoord.y);\n        index = 0;\n    }\n    result = result * rotates[index] / expand;\n    result = vec2((result.x + 1.0) / 6.0, (result.y + 1.0) / 4.0) + texOffset[index];\n    return result;\n}\nvec2 offsetCubicTransFunc(vec3 inCubePosition) {\n    inCubePosition = inCubePosition - zOffset;\n    inCubePosition = inCubePosition / max(max(abs(inCubePosition.x),abs(inCubePosition.y)),abs(inCubePosition.z));\n    return cubeToTexture(inCubePosition, expandCoef);\n}\nvoid main() {\n    vec3 result = vec3(offsetCubicTransFunc(verPosition),1.0) * texScale;\n    gl_FragColor = texture2D(sTexture, result.xy);\n}";
        this.mExpandCoef = 1.0f;
        this.mProjectionMatrix = new float[16];
        this.mModelMatrix = new float[16];
        this.mFreezeModelMatrix = new float[16];
        this.mInitialModelMatrixInvert = new float[16];
        this.mViewMatrix = new float[16];
        this.mRotateMatrix = new float[16];
        this.mSensorDirectorEnabled = true;
        this.mPanoMode = 2;
        this.mVideoStyle = 1;
        this.mVRModel = 1;
        this.mVideoProjectModel = 1;
        this.mViewSize = 360;
        this.mDesireViewSize = 360;
        this.mBackTextureSize = 180;
        this.mDirectMode = 1;
        this.DEFAULT_PERSPEC_VIEW = 100.0f;
        this.mPerspecView = 100.0f;
        this.mPerspecViewRatio = 1.0f;
        this.mFov = new float[]{100.0f / 2.0f, 100.0f / 2.0f, 100.0f / 2.0f, 100.0f / 2.0f};
        this.mHalfEyeDistance = 0.03f;
        this.mLensToScreenDistance = 0.042f;
        this.mDistortionCoeffs = new float[]{0.441f, 0.156f};
        this.mTrayToLensDis = 0.035f;
        this.mScreenW = -1;
        this.mScreenH = -1;
        this.DEFAULT_OUT_TEXTURE_SCALE = 1.1f;
        this.mOutTextureScale = 1.1f;
        this.mEBO = -1;
        this.mTexVBO = -1;
        this.mVerVBO = -1;
        construct();
    }

    private void updateDistortionParam(boolean z) {
        if (this.mPanoMode == 2 && !DeviceManager.isVRDevice()) {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Context context = TextureRenderManager.getManager().getContext();
            if (context != null) {
                ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
            }
            int i = displayMetrics.widthPixels;
            if (i == this.mScreenW && displayMetrics.heightPixels == this.mScreenH && !z) {
                return;
            }
            this.mScreenW = i;
            int i2 = displayMetrics.heightPixels;
            this.mScreenH = i2;
            float f = i / displayMetrics.xdpi;
            float f2 = METERS_PER_INCH;
            float f3 = f * f2;
            float f4 = (i2 / displayMetrics.ydpi) * f2;
            float[] fArrCalculateFov = calculateFov(f3, f4);
            this.mFovTan[LEFT][0] = (float) Math.tan(fArrCalculateFov[0]);
            this.mFovTan[LEFT][1] = (float) Math.tan(fArrCalculateFov[1]);
            this.mFovTan[LEFT][2] = (float) Math.tan(fArrCalculateFov[2]);
            this.mFovTan[LEFT][3] = (float) Math.tan(fArrCalculateFov[3]);
            this.mFovTan[RIGHT][0] = (float) Math.tan(fArrCalculateFov[1]);
            this.mFovTan[RIGHT][1] = (float) Math.tan(fArrCalculateFov[0]);
            this.mFovTan[RIGHT][2] = (float) Math.tan(fArrCalculateFov[2]);
            this.mFovTan[RIGHT][3] = (float) Math.tan(fArrCalculateFov[3]);
            int i3 = this.mTexType;
            String str = this.LOG_TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("realFov:");
            sb.append(Arrays.toString(fArrCalculateFov));
            sb.append("screenWInMeter:");
            sb.append(f3);
            sb.append(" screenHInMeter:");
            sb.append(f4);
            TextureRenderLog.i(i3, str, StringBuilderCache.release(sb));
            float f5 = this.mLensToScreenDistance;
            float f6 = f3 / f5;
            float f7 = f4 / f5;
            float f8 = f3 / 2.0f;
            float f9 = this.mHalfEyeDistance;
            float f10 = (this.mTrayToLensDis - 0.003f) / f5;
            float fTan = (float) (Math.tan(fArrCalculateFov[0]) + Math.tan(fArrCalculateFov[1]));
            float fTan2 = (float) (Math.tan(fArrCalculateFov[2]) + Math.tan(fArrCalculateFov[3]));
            float fTan3 = (float) Math.tan(fArrCalculateFov[0]);
            float fTan4 = (float) Math.tan(fArrCalculateFov[1]);
            float fTan5 = (float) Math.tan(fArrCalculateFov[2]);
            updateMesh(LEFT, f6, f7, (f8 - f9) / f5, f10, fTan, fTan2, fTan3, fTan5);
            updateMesh(RIGHT, f6, f7, (f8 + f9) / f5, f10, fTan, fTan2, fTan4, fTan5);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        boolean z;
        boolean z2;
        TouchScaler touchScaler;
        Context context;
        if (bundle.containsKey("vr_model")) {
            int i = bundle.getInt("vr_model");
            this.mVRModel = i;
            this.mVideoProjectModel = i;
        }
        if (bundle.containsKey("video_projection_model")) {
            this.mVideoProjectModel = bundle.getInt("video_projection_model");
        }
        this.mViewSize = bundle.getInt("view_size", 360);
        if (super.init(bundle) != 0) {
            VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
            if (videoSurfaceTexture != null) {
                videoSurfaceTexture.notifyInitError(10, this.mEffectType, "super.init(bundle) != TR_OK");
                return -1;
            }
            return -1;
        }
        this.mMVPMatrixHandle = GLES20.glGetUniformLocation(this.mProgram, "u_MVPMatrix");
        this.mExpandCoefHandle = GLES20.glGetUniformLocation(this.mProgram, "expandCoef");
        this.mZOffsetHandle = GLES20.glGetUniformLocation(this.mProgram, "zOffset");
        Matrix.setIdentityM(this.mModelMatrix, 0);
        Matrix.setIdentityM(this.mViewMatrix, 0);
        Matrix.setIdentityM(this.mProjectionMatrix, 0);
        this.mIsProcessed = false;
        this.mFreezeDirector = 0;
        this.mPanoMode = bundle.getInt("pano_mode", 2);
        boolean z3 = true;
        this.mVideoStyle = bundle.getInt("video_style", 1);
        this.mDirectMode = bundle.getInt("direct_mode", 1);
        if (bundle.getInt("use_initial_head_pose_as_front", 0) == 0) {
            z = false;
        } else {
            z = true;
        }
        this.mUseInitialHeadPoseAsFront = z;
        this.mPerspecView = bundle.getFloat("perspective_view", this.DEFAULT_PERSPEC_VIEW);
        this.mDesireViewSize = bundle.getInt("desire_view_size", this.mViewSize);
        this.mOutTextureScale = bundle.getFloat("vr_out_texture_scale", this.DEFAULT_OUT_TEXTURE_SCALE);
        if (bundle.containsKey("vr_background_texture_size")) {
            this.mBackTextureSize = bundle.getInt("vr_background_texture_size");
        }
        if (bundle.containsKey("expand_coef")) {
            this.mExpandCoef = bundle.getFloat("expand_coef");
        }
        this.mZOffset = bundle.getFloat("z_offset", 0.0f);
        this.mOffsetYaw = bundle.getInt("yaw");
        this.mOffsetPitch = bundle.getInt("pitch");
        if (bundle.containsKey("space_orientation_pitch")) {
            this.mSpaceOrientationPitch = bundle.getInt("space_orientation_pitch");
        }
        this.mCMPFaceInnerPadding = bundle.getFloat("cmp_face_inner_padding", 0.0f);
        if (this.mDisplay == null) {
            this.mDisplay = ((WindowManager) TextureRenderManager.getManager().getContext().getSystemService("window")).getDefaultDisplay();
        }
        int i2 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("display rotation:");
        sb.append(this.mDisplay.getRotation());
        sb.append(",perspec:");
        sb.append(this.mPerspecView);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        updateRenderParam(null, null);
        initGLData();
        TouchDirector touchDirector = new TouchDirector(this.mDisplay);
        this.mTouchDirector = touchDirector;
        touchDirector.start();
        this.mTouchDirector.setRadius(800.0f);
        if (this.mSensorDirector == null) {
            if (DeviceManager.isVRDevice()) {
                this.mSensorDirector = new PicoDirector(this.mDisplay);
            } else {
                Context context2 = TextureRenderManager.getManager().getContext();
                if (context2 != null) {
                    this.mSensorDirector = new SensorDirector(context2, this.mDisplay, bundle.getInt("sensor_start_pos", 1), bundle.getInt("sensor_reset_pos", 2), this.mTexType, bundle.getInt("sensor_smoother_enabled", 0), bundle.getFloat("sensor_smooth_factor", 1.0f), this);
                }
            }
        }
        IDirector iDirector = this.mSensorDirector;
        if (iDirector != null) {
            iDirector.setParam(bundle);
        }
        if (this.mOrientationEventHandler == null && bundle.getInt("handle_device_orientation_enabled", 0) != 0 && !DeviceManager.isVRDevice() && (context = TextureRenderManager.getManager().getContext()) != null) {
            this.mOrientationEventHandler = new OrientationEventHandler(context);
        }
        if (bundle.containsKey("fov")) {
            this.mFov = bundle.getFloatArray("fov");
            z2 = true;
        } else {
            z2 = false;
        }
        if (bundle.containsKey("distortion_coeffs")) {
            this.mDistortionCoeffs = bundle.getFloatArray("distortion_coeffs");
            z2 = true;
        }
        if (bundle.containsKey("screen_to_lens_distance")) {
            this.mLensToScreenDistance = bundle.getFloat("screen_to_lens_distance");
        } else {
            z3 = z2;
        }
        updateDistortionParam(z3);
        if (this.mEnableTouchScaler && (touchScaler = this.mTouchScaler) != null) {
            touchScaler.setMaxScale(bundle.getFloat("max_scale", 4.0f));
            this.mTouchScaler.setMinScale(bundle.getFloat("min_scale", 0.2f));
        }
        int i3 = this.mTexType;
        String str2 = this.LOG_TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("init, manu:");
        sb2.append(Build.MANUFACTURER);
        TextureRenderLog.i(i3, str2, StringBuilderCache.release(sb2));
        return 0;
    }

    @Override // com.ss.texturerender.effect.vr.director.IDirectorEventListener
    public void onDisplayRotationChanged(int i, boolean z) {
        if (z) {
            this.mSurfaceTexture.setOption(128, 1);
        }
    }

    public GLPanoramaFilter(int i, int i2) {
        super(i, i2);
        this.vertexDefaultShader = "attribute vec4 aPosition;\nuniform mat4 u_MVPMatrix;\nuniform mat4 rotateMatrix;attribute vec4 aTextureCoord;\nvarying vec2 vTextureCoord;\nvarying vec3 verPosition;void main() {\n  gl_Position =  u_MVPMatrix * rotateMatrix * aPosition;\n  vTextureCoord = aTextureCoord.xy;\n  verPosition = aPosition.xyz;}\n";
        this.eacFragShader = "#define PI 3.14159265359\nprecision highp float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvec2 EACTransFunc(vec2 oriCoord, float expand) {\n    vec2 resultCoord;\n    float xStep = 1.0 / 3.0 * clamp(floor(oriCoord.x * 3.0), 0.0, 2.0);\n    float yStep = 0.5 * step(0.5, oriCoord.y);\n    resultCoord.x = (atan(((oriCoord.x - xStep) * 6.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 6.0 + xStep;\n    resultCoord.y = (atan(((oriCoord.y - yStep) * 4.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 4.0 + yStep;\n    return resultCoord;\n}\nvoid main() {\n    vec3 eacResult = vec3(EACTransFunc(vTextureCoord, expandCoef), 1.0) * texScale;\n    gl_FragColor = texture2D(sTexture,  eacResult.xy);\n}";
        this.eac180FragShader = "#define PI 3.14159265359\nprecision highp float;\nvarying vec2 vTextureCoord;\nvarying vec3 verPosition;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nuniform vec3 zOffset;\nuniform mat3 texScale;//one eye and two eye scale\nvec2 EACTransFunc(vec2 oriCoord, float expand) {\n    vec2 resultCoord;\n    float xStep = -1.0 / 6.0 + step(1.0 / 6.0, oriCoord.x) / 3.0 + step(3.0 / 6.0, oriCoord.x) / 3.0 + step(2.0 / 3.0, oriCoord.x) / 6.0;\n    float yStep = 0.0;\n    resultCoord.x = (atan(((oriCoord.x - xStep) * 6.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 6.0 + xStep;\n    resultCoord.y = (atan(((oriCoord.y - yStep) * 2.0 - 1.0) / expand) / PI * 4.0 + 1.0) / 2.0 + yStep;\n    return resultCoord;\n}\nvoid main() {\n    vec3 eacResult = vec3(EACTransFunc(vTextureCoord, expandCoef), 1.0) * texScale;\n    gl_FragColor = step(0.0, -verPosition.z) * texture2D(sTexture, eacResult.xy);\n}";
        this.offsetCubicFragShader = "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float expandCoef;\nvarying vec3 verPosition;\nuniform vec3 zOffset;\nuniform int cubemapMode;\nuniform vec2 texOffset[6];\nuniform mat2 rotates[6];\nuniform mat3 texScale;//one eye and two eye scale\nvec2 cubeToTexture(vec3 cubeCoord, float expand) {\n    vec2 result;\n    float absX = abs(cubeCoord.x);\n    float absY = abs(cubeCoord.y);\n    float absZ = abs(cubeCoord.z);\n    int index;//0:left 1:front 2:right 3:top 4:back 5:bottom\n    if (-cubeCoord.z >= absX && -cubeCoord.z >= absY) {\n        result = vec2(cubeCoord.x, cubeCoord.y);\n        index = 1;\n    } else if (cubeCoord.z >= absX && cubeCoord.z >= absY) {\n        result = vec2(-cubeCoord.x, cubeCoord.y);\n        index = 4;\n    } else if (cubeCoord.y >= absX && cubeCoord.y >= absZ) {\n        result = vec2(cubeCoord.x, cubeCoord.z);\n        index = 3;\n    } else if (-cubeCoord.y >= absX && -cubeCoord.y >= absZ) {\n        result = vec2(cubeCoord.x, -cubeCoord.z);\n        index = 5;\n    } else if (cubeCoord.x >= absY && cubeCoord.x >= absZ) {\n        result = vec2(cubeCoord.z, cubeCoord.y);\n        index = 2;\n    } else {\n        result = vec2(-cubeCoord.z, cubeCoord.y);\n        index = 0;\n    }\n    result = result * rotates[index] / expand;\n    result = vec2((result.x + 1.0) / 6.0, (result.y + 1.0) / 4.0) + texOffset[index];\n    return result;\n}\nvec2 offsetCubicTransFunc(vec3 inCubePosition) {\n    inCubePosition = inCubePosition - zOffset;\n    inCubePosition = inCubePosition / max(max(abs(inCubePosition.x),abs(inCubePosition.y)),abs(inCubePosition.z));\n    return cubeToTexture(inCubePosition, expandCoef);\n}\nvoid main() {\n    vec3 result = vec3(offsetCubicTransFunc(verPosition),1.0) * texScale;\n    gl_FragColor = texture2D(sTexture, result.xy);\n}";
        this.mExpandCoef = 1.0f;
        this.mProjectionMatrix = new float[16];
        this.mModelMatrix = new float[16];
        this.mFreezeModelMatrix = new float[16];
        this.mInitialModelMatrixInvert = new float[16];
        this.mViewMatrix = new float[16];
        this.mRotateMatrix = new float[16];
        this.mSensorDirectorEnabled = true;
        this.mPanoMode = 2;
        this.mVideoStyle = 1;
        this.mVRModel = 1;
        this.mVideoProjectModel = 1;
        this.mViewSize = 360;
        this.mDesireViewSize = 360;
        this.mBackTextureSize = 180;
        this.mDirectMode = 1;
        this.DEFAULT_PERSPEC_VIEW = 100.0f;
        this.mPerspecView = 100.0f;
        this.mPerspecViewRatio = 1.0f;
        this.mFov = new float[]{100.0f / 2.0f, 100.0f / 2.0f, 100.0f / 2.0f, 100.0f / 2.0f};
        this.mHalfEyeDistance = 0.03f;
        this.mLensToScreenDistance = 0.042f;
        this.mDistortionCoeffs = new float[]{0.441f, 0.156f};
        this.mTrayToLensDis = 0.035f;
        this.mScreenW = -1;
        this.mScreenH = -1;
        this.DEFAULT_OUT_TEXTURE_SCALE = 1.1f;
        this.mOutTextureScale = 1.1f;
        this.mEBO = -1;
        this.mTexVBO = -1;
        this.mVerVBO = -1;
        construct();
    }

    private float[] calculateFov(float f, float f2) {
        float f3 = this.mHalfEyeDistance;
        float f4 = this.mTrayToLensDis - 0.003f;
        return new float[]{Math.min((float) Math.atan(this.mDistortion.distort(((f / 2.0f) - f3) / this.mLensToScreenDistance, 0.0f)[0]), (float) Math.toRadians(this.mFov[0])), Math.min((float) Math.atan(this.mDistortion.distort(f3 / this.mLensToScreenDistance, 0.0f)[0]), (float) Math.toRadians(this.mFov[1])), Math.min((float) Math.atan(this.mDistortion.distort(0.0f, f4 / this.mLensToScreenDistance)[1]), (float) Math.toRadians(this.mFov[2])), Math.min((float) Math.atan(this.mDistortion.distort(0.0f, (f2 - f4) / this.mLensToScreenDistance)[1]), (float) Math.toRadians(this.mFov[3]))};
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, float f) {
        if (i != 103) {
            if (i != 104) {
                if (i != 111) {
                    if (i != 164) {
                        super.setOption(i, f);
                        return;
                    }
                    this.mOutTextureScale = f;
                    int i2 = this.mTexType;
                    String str = this.LOG_TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("set textureScale:");
                    sb.append(f);
                    TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
                    return;
                }
                this.mZOffset = f;
                int i3 = this.mTexType;
                String str2 = this.LOG_TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("set zoffset:");
                sb2.append(f);
                TextureRenderLog.i(i3, str2, StringBuilderCache.release(sb2));
                return;
            }
            this.mHalfEyeDistance = f / 2.0f;
            int i4 = this.mTexType;
            String str3 = this.LOG_TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("eye disfance:");
            sb3.append(f);
            TextureRenderLog.i(i4, str3, StringBuilderCache.release(sb3));
            return;
        }
        this.mPerspecView = f;
        int i5 = this.mTexType;
        String str4 = this.LOG_TAG;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("perspective view:");
        sb4.append(f);
        TextureRenderLog.i(i5, str4, StringBuilderCache.release(sb4));
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public void setOption(int i, int i2) {
        TouchDirector touchDirector;
        VideoSurfaceTexture videoSurfaceTexture;
        boolean z = false;
        if (i != 1) {
            if (i != 101) {
                if (i != 102) {
                    if (i != 105) {
                        if (i != 106) {
                            if (i != 108) {
                                if (i != 109) {
                                    if (i != 128) {
                                        if (i != 129) {
                                            switch (i) {
                                                case 137:
                                                    this.mFreezeDirector = i2;
                                                    if (i2 == 0) {
                                                        handleDirectModeChange();
                                                        return;
                                                    }
                                                    if (i2 != 1 && i2 != 2) {
                                                        return;
                                                    }
                                                    IDirector iDirector = this.mSensorDirector;
                                                    if (iDirector != null) {
                                                        iDirector.stop();
                                                    }
                                                    if (i2 != 2 || (videoSurfaceTexture = this.mSurfaceTexture) == null) {
                                                        return;
                                                    }
                                                    videoSurfaceTexture.unRegisterTouchListener(this.mTouchDirector);
                                                    return;
                                                case 138:
                                                    this.mSpaceOrientationPitch = i2;
                                                    break;
                                                case 139:
                                                    TouchScaler touchScaler = this.mTouchScaler;
                                                    if (touchScaler != null && this.mEnableTouchScaler) {
                                                        touchScaler.stop();
                                                        this.mTouchScaler.start();
                                                        return;
                                                    }
                                                    return;
                                            }
                                        } else {
                                            if (i2 != 0) {
                                                z = true;
                                            }
                                            this.mSensorDirectorEnabled = z;
                                            if (!z) {
                                                this.mFreezeModelMatrix = this.mModelMatrix;
                                                return;
                                            }
                                            return;
                                        }
                                    } else {
                                        this.mDidGetInitialModelMatrix = false;
                                        if (i2 != 0 && (touchDirector = this.mTouchDirector) != null) {
                                            touchDirector.reset();
                                            return;
                                        }
                                        return;
                                    }
                                } else {
                                    this.mOffsetPitch = i2;
                                }
                            } else {
                                this.mOffsetYaw = i2;
                            }
                        } else if (this.mSensorDirector != null) {
                            if (i2 == 1) {
                                OrientationEventHandler orientationEventHandler = this.mOrientationEventHandler;
                                if (orientationEventHandler != null) {
                                    orientationEventHandler.disable();
                                }
                                this.mSensorDirector.stop();
                            } else {
                                OrientationEventHandler orientationEventHandler2 = this.mOrientationEventHandler;
                                if (orientationEventHandler2 != null) {
                                    orientationEventHandler2.enable();
                                }
                                startSensorDirector();
                            }
                        }
                    } else {
                        this.mDirectMode = i2;
                        handleDirectModeChange();
                        return;
                    }
                } else {
                    this.mVideoStyle = i2;
                    updateRenderParam(null, null);
                    return;
                }
            } else {
                this.mPanoMode = i2;
                return;
            }
        } else if (this.mSensorDirector != null) {
            if (i2 == 3) {
                OrientationEventHandler orientationEventHandler3 = this.mOrientationEventHandler;
                if (orientationEventHandler3 != null) {
                    orientationEventHandler3.disable();
                }
                this.mSensorDirector.stop();
                this.mSensorDirector.reset();
                this.mTouchDirector.stop();
                this.mTouchDirector.reset();
                this.mTouchScaler.stop();
                this.mFreezeDirector = 0;
            } else if (i2 == 1) {
                OrientationEventHandler orientationEventHandler4 = this.mOrientationEventHandler;
                if (orientationEventHandler4 != null) {
                    orientationEventHandler4.enable();
                }
                startSensorDirector();
                this.mTouchDirector.start();
                this.mTouchScaler.start();
            }
        }
        int i3 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOption key:");
        sb.append(i);
        sb.append(" value:");
        sb.append(i2);
        TextureRenderLog.d(i3, str, StringBuilderCache.release(sb));
        super.setOption(i, i2);
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public EffectTexture process(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        int intOption;
        float f;
        EffectTexture effectTextureGenTexture;
        float f2;
        float f3;
        float f4;
        float f5;
        EffectTexture effectTextureGenTexture2;
        VideoSurfaceTexture videoSurfaceTexture;
        Quaternion quaternion;
        float[] fArr;
        if (!this.mIsProcessed) {
            this.mIsProcessed = true;
            OrientationEventHandler orientationEventHandler = this.mOrientationEventHandler;
            if (orientationEventHandler != null) {
                orientationEventHandler.enable();
            }
            handleDirectModeChange();
            handleTouchScalerChange();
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
        VideoSurfaceTexture videoSurfaceTexture4 = this.mSurfaceTexture;
        if (videoSurfaceTexture4 != null) {
            videoSurfaceTexture4.currentEffectProcessBegin(this.mEffectType);
        }
        GLES20.glUseProgram(this.mProgram);
        this.mViewPortWidth = this.mSurfaceTexture.getViewportWidth();
        this.mViewPortHeight = this.mSurfaceTexture.getViewportHeight();
        if (this.mVideoStyle == 1) {
            updateRenderParam(effectTexture, frameBuffer);
        }
        GLES20.glBindBuffer(34962, this.mVerVBO);
        GLES20.glVertexAttribPointer(this.maPositionHandle, 3, 5126, false, this.TRIANGLE_VERTICES_DATA_STRIDE_BYTES, 0);
        GLES20.glEnableVertexAttribArray(this.maPositionHandle);
        GLES20.glBindBuffer(34962, 0);
        GLES20.glBindBuffer(34962, this.mTexVBO);
        GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, this.TEXTURE_VERTICES_DATA_STRIDE_BYTES, 0);
        GLES20.glEnableVertexAttribArray(this.maTextureHandle);
        GLES20.glBindBuffer(34962, 0);
        if (!this.mSensorDirectorEnabled && (fArr = this.mFreezeModelMatrix) != null) {
            this.mModelMatrix = fArr;
            if (!this.mDidGetInitialModelMatrix) {
                IDirector iDirector = this.mSensorDirector;
                if (iDirector != null && this.mDirectMode != 2) {
                    iDirector.getView(fArr, 0);
                }
                Matrix.invertM(this.mInitialModelMatrixInvert, 0, this.mModelMatrix, 0);
                float[] fArr2 = this.mModelMatrix;
                Matrix.multiplyMM(fArr2, 0, fArr2, 0, this.mInitialModelMatrixInvert, 0);
                this.mFreezeModelMatrix = this.mModelMatrix;
                this.mDidGetInitialModelMatrix = true;
            }
        } else {
            IDirector iDirector2 = this.mSensorDirector;
            if (iDirector2 != null && this.mDirectMode != 2) {
                iDirector2.getView(this.mModelMatrix, 0);
            }
            if (!this.mDidGetInitialModelMatrix) {
                Matrix.invertM(this.mInitialModelMatrixInvert, 0, this.mModelMatrix, 0);
                this.mDidGetInitialModelMatrix = true;
            }
            if (this.mDirectMode != 2 && this.mUseInitialHeadPoseAsFront) {
                float[] fArr3 = this.mModelMatrix;
                Matrix.multiplyMM(fArr3, 0, fArr3, 0, this.mInitialModelMatrixInvert, 0);
            }
        }
        Matrix.setIdentityM(this.mRotateMatrix, 0);
        if (!DeviceManager.isVRDevice() || this.mOffsetYaw != 0 || this.mOffsetPitch != 0) {
            Matrix.rotateM(this.mRotateMatrix, 0, this.mOffsetPitch + this.mTouchDirector.getDiffX(), 1.0f, 0.0f, 0.0f);
            Matrix.rotateM(this.mRotateMatrix, 0, this.mTouchDirector.getDiffY() - this.mOffsetYaw, 0.0f, 1.0f, 0.0f);
        }
        Matrix.rotateM(this.mRotateMatrix, 0, this.mSpaceOrientationPitch, 1.0f, 0.0f, 0.0f);
        float[] fArr4 = new float[16];
        Matrix.multiplyMM(fArr4, 0, this.mModelMatrix, 0, this.mRotateMatrix, 0);
        Matrix.invertM(fArr4, 0, fArr4, 0);
        Quaternion quaternion2 = new Quaternion(fArr4);
        this.mSurfaceTexture.setHeadPose(quaternion2);
        this.mHeadposeCallbackCounter++;
        VideoSurfaceTexture videoSurfaceTexture5 = this.mSurfaceTexture;
        if (videoSurfaceTexture5 != null) {
            intOption = videoSurfaceTexture5.getIntOption(135);
        } else {
            intOption = 1;
        }
        int i5 = this.mHeadposeCallbackCounter % intOption;
        this.mHeadposeCallbackCounter = i5;
        if (i5 == 0 && ((quaternion = this.mLastCallbackHeadpose) == null || Math.abs(quaternion.getX0() - quaternion2.getX0()) + Math.abs(this.mLastCallbackHeadpose.getX1() - quaternion2.getX1()) + Math.abs(this.mLastCallbackHeadpose.getX2() - quaternion2.getX2()) + Math.abs(this.mLastCallbackHeadpose.getX3() - quaternion2.getX3()) > 0.001d)) {
            VideoSurfaceTexture videoSurfaceTexture6 = this.mSurfaceTexture;
            if (videoSurfaceTexture6 != null) {
                videoSurfaceTexture6.onHeadposeChanged(quaternion2);
            }
            this.mLastCallbackHeadpose = quaternion2;
        }
        float scale = this.mTouchScaler.getScale();
        GLES20.glUniformMatrix4fv(GLES20.glGetUniformLocation(this.mProgram, "rotateMatrix"), 1, false, this.mRotateMatrix, 0);
        if (this.mVRModel == 3) {
            GLES20.glUniform2fv(GLES20.glGetUniformLocation(this.mProgram, "texOffset"), 6, this.mCubeTexOffsetPerFace, 0);
            GLES20.glUniformMatrix2fv(GLES20.glGetUniformLocation(this.mProgram, "rotates"), 6, false, this.mCubeRotatesPerFace, 0);
            GLES20.glUniform3f(this.mZOffsetHandle, 0.0f, 0.0f, this.mZOffset);
        }
        GLES20.glUniform1f(this.mExpandCoefHandle, this.mExpandCoef);
        float viewportWidth = (this.mSurfaceTexture.getViewportWidth() * 1.0f) / this.mSurfaceTexture.getViewportHeight();
        if (viewportWidth > 1.0f) {
            f = viewportWidth;
        } else {
            f = 1.0f;
        }
        this.mPerspecViewRatio = f;
        if (frameBuffer != null) {
            updateOutTexSize(viewportWidth);
            effectTextureGenTexture = genTexture();
            if (effectTextureGenTexture == null) {
                return effectTexture;
            }
            frameBuffer.bindTexture2D(effectTextureGenTexture.getTexID());
            this.mViewPortWidth = this.mOutTexWidth;
            this.mViewPortHeight = this.mOutTexHeight;
        } else {
            effectTextureGenTexture = null;
        }
        if (this.mNeedClear) {
            GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
            GLES20.glClear(16384);
        }
        GLES20.glActiveTexture(33984);
        GLES20.glBindTexture(this.mInTextureTarget, effectTexture.getTexID());
        GLES20.glUniform1i(this.mInputTextureHandle, 0);
        if (this.mPanoMode == 1) {
            GLES20.glUniformMatrix3fv(GLES20.glGetUniformLocation(this.mProgram, "texScale"), 1, false, TEXSCALE_2D, 0);
            Matrix.perspectiveM(this.mProjectionMatrix, 0, this.mPerspecView / this.mPerspecViewRatio, viewportWidth, 0.1f, 100.0f);
            Matrix.scaleM(this.mProjectionMatrix, 0, scale, scale, 1.0f);
            GLES20.glViewport(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
            Matrix.setLookAtM(this.mViewMatrix, 0, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f);
            draw(this.mIndexBuffers);
            effectTexture.giveBack();
        } else {
            if (!DeviceManager.isVRDevice()) {
                updateDistortionParam(false);
                float[] fArr5 = this.mProjectionMatrix;
                float[] fArr6 = this.mFovTan[LEFT];
                float f6 = -fArr6[0];
                float f7 = ZNEAR;
                Matrix.frustumM(fArr5, 0, f6 * f7, fArr6[1] * f7, (-fArr6[2]) * f7, fArr6[3] * f7, f7, ZFAR);
            } else {
                Matrix.perspectiveM(this.mProjectionMatrix, 0, this.mPerspecView, viewportWidth / 2.0f, 0.1f, 100.0f);
            }
            if (this.mVideoStyle == 4) {
                GLES20.glUniformMatrix3fv(GLES20.glGetUniformLocation(this.mProgram, "texScale"), 1, false, SIDE_BY_SIDE_TEXSCALE_LEFT, 0);
            } else {
                GLES20.glUniformMatrix3fv(GLES20.glGetUniformLocation(this.mProgram, "texScale"), 1, false, TOP_BOTTOM_TEXSCALE_LEFT, 0);
            }
            GLES20.glViewport(0, 0, this.mViewPortWidth / 2, this.mViewPortHeight);
            float[] fArr7 = this.mViewMatrix;
            if (DeviceManager.isVRDevice()) {
                f2 = 0.0f;
            } else {
                f2 = -this.mHalfEyeDistance;
            }
            if (DeviceManager.isVRDevice()) {
                f3 = 0.0f;
            } else {
                f3 = -this.mHalfEyeDistance;
            }
            Matrix.setLookAtM(fArr7, 0, f2, 0.0f, 0.0f, f3, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f);
            draw(this.mIndexBuffers);
            FloatBuffer floatBuffer = this.mTextureVerticesRight;
            if (floatBuffer != null) {
                floatBuffer.position(0);
                GLES20.glVertexAttribPointer(this.maTextureHandle, 2, 5126, false, this.TEXTURE_VERTICES_DATA_STRIDE_BYTES, (Buffer) this.mTextureVerticesRight);
                GLES20.glEnableVertexAttribArray(this.maTextureHandle);
            }
            if (!DeviceManager.isVRDevice()) {
                float[] fArr8 = this.mProjectionMatrix;
                float[] fArr9 = this.mFovTan[RIGHT];
                float f8 = -fArr9[0];
                float f9 = ZNEAR;
                Matrix.frustumM(fArr8, 0, f8 * f9, fArr9[1] * f9, (-fArr9[2]) * f9, fArr9[3] * f9, f9, ZFAR);
            }
            if (this.mVideoStyle == 4) {
                GLES20.glUniformMatrix3fv(GLES20.glGetUniformLocation(this.mProgram, "texScale"), 1, false, SIDE_BY_SIDE_TEXSCALE_RIGHT, 0);
            } else {
                GLES20.glUniformMatrix3fv(GLES20.glGetUniformLocation(this.mProgram, "texScale"), 1, false, TOP_BOTTOM_TEXSCALE_RIGHT, 0);
            }
            int i6 = this.mViewPortWidth;
            GLES20.glViewport(i6 / 2, 0, i6 / 2, this.mViewPortHeight);
            float[] fArr10 = this.mViewMatrix;
            if (DeviceManager.isVRDevice()) {
                f4 = 0.0f;
            } else {
                f4 = this.mHalfEyeDistance;
            }
            if (DeviceManager.isVRDevice()) {
                f5 = 0.0f;
            } else {
                f5 = this.mHalfEyeDistance;
            }
            Matrix.setLookAtM(fArr10, 0, f4, 0.0f, 0.0f, f5, 0.0f, -1.0f, 0.0f, 1.0f, 0.0f);
            draw(this.mIndexBuffers);
            effectTexture.giveBack();
            if (!DeviceManager.isVRDevice()) {
                if (frameBuffer != null) {
                    effectTextureGenTexture2 = genTexture();
                    if (effectTextureGenTexture2 != null) {
                        frameBuffer.bindTexture2D(effectTextureGenTexture2.getTexID());
                    }
                } else {
                    effectTextureGenTexture2 = null;
                }
                GLES20.glUseProgram(this.mProgram);
                GLES20.glClearColor(0.0f, 0.0f, 0.0f, 0.0f);
                GLES20.glClear(16384);
                GLES20.glViewport(this.mViewPortX, this.mViewPortY, this.mViewPortWidth, this.mViewPortHeight);
                GLES20.glActiveTexture(33984);
                GLES20.glBindTexture(this.mInTextureTarget, effectTextureGenTexture.getTexID());
                GLES20.glUniform1i(this.mInputTextureHandle, 0);
                GLES20.glUniformMatrix4fv(this.mMVPMatrixHandle, 1, false, this.mIdentityMat, 0);
                GLES20.glEnable(3089);
                GLES20.glScissor(this.mViewPortX, this.mViewPortY, this.mViewPortWidth / 2, this.mViewPortHeight);
                renderDistortion(LEFT);
                int i7 = this.mViewPortWidth;
                GLES20.glScissor((i7 / 2) + this.mViewPortX, this.mViewPortY, i7 / 2, this.mViewPortHeight);
                renderDistortion(RIGHT);
                GLES20.glDisable(3089);
                effectTextureGenTexture.giveBack();
                effectTextureGenTexture = effectTextureGenTexture2;
            }
        }
        GLES20.glBindTexture(this.mInTextureTarget, 0);
        GLES20.glDisableVertexAttribArray(this.maPositionHandle);
        GLES20.glDisableVertexAttribArray(this.maTextureHandle);
        this.mSurfaceTexture.setOption(19, this.mEffectType, 1);
        GLES20.glFinish();
        VideoSurfaceTexture videoSurfaceTexture7 = this.mSurfaceTexture;
        if (videoSurfaceTexture7 != null) {
            videoSurfaceTexture7.currentEffectProcessEnd(this.mEffectType);
        }
        int iCheckGLError = TexGLUtils.checkGLError(this.mTexType, "error pano draw");
        if (iCheckGLError != 0 && (videoSurfaceTexture = this.mSurfaceTexture) != null) {
            videoSurfaceTexture.notifyError(iCheckGLError, this.mEffectType, "error pano draw");
        }
        if (frameBuffer == null) {
            return null;
        }
        frameBuffer.unbindTexture2D();
        return effectTextureGenTexture;
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter
    public int updateRenderParam(EffectTexture effectTexture, FrameBuffer frameBuffer) {
        float[] fArr;
        float[][] fArr2;
        int i;
        short[] sArr;
        int i2 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleModlelChange mVideoStyle:");
        sb.append(this.mVideoStyle);
        TextureRenderLog.i(i2, str, StringBuilderCache.release(sb));
        float f = 2.0f;
        if (this.mVideoStyle != 1) {
            int i3 = this.mVRModel;
            if (i3 != 1 && i3 != 3 && i3 != 6) {
                if (i3 == 2 || i3 == 4 || i3 == 5) {
                    fArr = new float[]{-1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, 1.0f, 1.0f, -1.0f, 1.0f, 1.0f, -1.0f, -1.0f, 1.0f, 1.0f, -1.0f, 1.0f, -1.0f, -1.0f, -1.0f, 1.0f, -1.0f, -1.0f};
                    sArr = new short[]{0, 1, 2, 1, 2, 3, 4, 5, 6, 5, 6, 7, 8, 9, 10, 9, 10, 11, 12, 13, 14, 13, 14, 15, 16, 17, 18, 17, 18, 19, 20, 21, 22, 21, 22, 23};
                    fArr2 = new float[2][];
                    if (i3 == 5) {
                        float f2 = this.mCMPFaceInnerPadding;
                        float f3 = 0.16666667f;
                        float f4 = 0.16666667f - (0.33333334f * f2);
                        float f5 = 0.25f - (f2 * 0.5f);
                        fArr2[0] = new float[48];
                        int i4 = 0;
                        do {
                            int i5 = i4 * 8;
                            float f6 = (((i4 % 3) * 2) + 1) * f3;
                            float f7 = (((i4 / 3) * 2) + 1) * 0.25f;
                            float[] fArr3 = fArr2[0];
                            float f8 = f6 - f4;
                            fArr3[i5] = f8;
                            float f9 = f7 - f5;
                            fArr3[i5 + 1] = f9;
                            float f10 = f6 + f4;
                            fArr3[i5 + 2] = f10;
                            fArr3[i5 + 3] = f9;
                            fArr3[i5 + 4] = f8;
                            float f11 = f7 + f5;
                            fArr3[i5 + 5] = f11;
                            fArr3[i5 + 6] = f10;
                            fArr3[i5 + 7] = f11;
                            i4++;
                            f3 = 0.16666667f;
                        } while (i4 < 6);
                    } else if (i3 == 4) {
                        fArr2[0] = new float[]{0.0f, 0.0f, 0.33333334f, 0.0f, 0.0f, 0.5f, 0.33333334f, 0.5f, 0.33333334f, 0.0f, 0.6666667f, 0.0f, 0.33333334f, 0.5f, 0.6666667f, 0.5f, 0.6666667f, 0.0f, 1.0f, 0.0f, 0.6666667f, 0.5f, 1.0f, 0.5f, 0.0f, 1.0f, 0.0f, 0.5f, 0.33333334f, 1.0f, 0.33333334f, 0.5f, 0.6666667f, 0.5f, 0.6666667f, 1.0f, 0.33333334f, 0.5f, 0.33333334f, 1.0f, 0.6666667f, 1.0f, 0.6666667f, 0.5f, 1.0f, 1.0f, 1.0f, 0.5f};
                    } else if (this.mViewSize == 360) {
                        fArr2[0] = new float[]{0.0f, 0.5f, 0.33333334f, 0.5f, 0.0f, 1.0f, 0.33333334f, 1.0f, 0.33333334f, 0.5f, 0.6666667f, 0.5f, 0.33333334f, 1.0f, 0.6666667f, 1.0f, 0.6666667f, 0.5f, 1.0f, 0.5f, 0.6666667f, 1.0f, 1.0f, 1.0f, 1.0f, 0.0f, 1.0f, 0.5f, 0.6666667f, 0.0f, 0.6666667f, 0.5f, 0.33333334f, 0.5f, 0.33333334f, 0.0f, 0.6666667f, 0.5f, 0.6666667f, 0.0f, 0.33333334f, 0.0f, 0.33333334f, 0.5f, 0.0f, 0.0f, 0.0f, 0.5f};
                    } else {
                        fArr2[0] = new float[]{-0.16666667f, 0.0f, 0.16666667f, 0.0f, -0.16666667f, 1.0f, 0.16666667f, 1.0f, 0.16666667f, 0.0f, 0.5f, 0.0f, 0.16666667f, 1.0f, 0.5f, 1.0f, 0.5f, 0.0f, 0.8333333f, 0.0f, 0.5f, 1.0f, 0.8333333f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.6666667f, 0.0f, 0.6666667f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.6666667f, 0.0f, 0.6666667f, 1.0f, 1.0f, 0.0f, 1.0f, 1.0f, 0.6666667f, 0.0f, 0.6666667f, 1.0f};
                    }
                    i = 0;
                } else {
                    return 0;
                }
            } else {
                int i6 = (int) ((this.mDesireViewSize * 150.0d) / 360.0d);
                float f12 = (float) ((r4 / 180) * 3.141592653589793d);
                float f13 = 1.0f / 75;
                float f14 = 1.0f / i6;
                int i7 = i6 + 1;
                int i8 = i7 * 76;
                fArr = new float[i8 * 3];
                sArr = new short[i8 * 6];
                short s = 0;
                int i9 = 0;
                do {
                    double d = s * 3.1415927f * f13;
                    float fCos = (float) Math.cos(d);
                    float fSin = (float) Math.sin(d);
                    short s2 = 0;
                    while (s2 < i7) {
                        double d2 = (3.1415927f - (f12 / f)) + (s2 * f12 * f14);
                        double d3 = fSin;
                        float f15 = -((float) (Math.sin(d2) * d3));
                        float fCos2 = (float) (Math.cos(d2) * d3);
                        int i10 = i9 + 1;
                        float f16 = mRadius;
                        fArr[i9] = f15 * f16;
                        int i11 = i10 + 1;
                        fArr[i10] = fCos * f16;
                        i9 = i11 + 1;
                        fArr[i11] = fCos2 * f16;
                        s2 = (short) (s2 + 1);
                        f = 2.0f;
                    }
                    s = (short) (s + 1);
                } while (s < 76);
                int i12 = 2;
                int i13 = i8 * 2;
                fArr2 = new float[][]{new float[i13], null};
                short s3 = 0;
                int i14 = 0;
                int i15 = 0;
                do {
                    short s4 = 0;
                    while (s4 < i7) {
                        int i16 = this.mVideoStyle;
                        if (i16 != i12) {
                            if (i16 != 3) {
                                if (i16 == 4) {
                                    if (DeviceManager.isVRDevice()) {
                                        float[] fArr4 = fArr2[0];
                                        int i17 = i14 + 1;
                                        fArr4[i14] = s4 * f14;
                                        i14 = i17 + 1;
                                        fArr4[i17] = s3 * f13;
                                    } else {
                                        float[] fArr5 = fArr2[0];
                                        int i18 = i14 + 1;
                                        fArr5[i14] = s4 * f14 * 0.5f;
                                        i14 = i18 + 1;
                                        fArr5[i18] = 1.0f - (s3 * f13);
                                    }
                                    if (fArr2[1] == null) {
                                        fArr2[1] = new float[i13];
                                    }
                                    if (DeviceManager.isVRDevice()) {
                                        float[] fArr6 = fArr2[1];
                                        int i19 = i15 + 1;
                                        fArr6[i15] = s4 * f14;
                                        i15 = i19 + 1;
                                        fArr6[i19] = s3 * f13;
                                    } else {
                                        float[] fArr7 = fArr2[1];
                                        int i20 = i15 + 1;
                                        fArr7[i15] = (s4 * f14 * 0.5f) + 0.5f;
                                        i15 = i20 + 1;
                                        fArr7[i20] = 1.0f - (s3 * f13);
                                    }
                                }
                            } else {
                                int i21 = i14 + 1;
                                float f17 = s4 * f14;
                                fArr2[0][i14] = f17;
                                if (DeviceManager.isVRDevice()) {
                                    i14 = i21 + 1;
                                    fArr2[0][i21] = s3 * f13;
                                } else {
                                    i14 = i21 + 1;
                                    fArr2[0][i21] = 1.0f - ((s3 * f13) * 0.5f);
                                }
                                if (fArr2[1] == null) {
                                    fArr2[1] = new float[i13];
                                }
                                int i22 = i15 + 1;
                                fArr2[1][i15] = f17;
                                if (DeviceManager.isVRDevice()) {
                                    i15 = i22 + 1;
                                    fArr2[1][i22] = s3 * f13;
                                } else {
                                    i15 = i22 + 1;
                                    fArr2[1][i22] = 0.5f - ((s3 * f13) * 0.5f);
                                }
                            }
                        } else {
                            int i23 = i14 + 1;
                            fArr2[0][i14] = s4 * f14;
                            if (DeviceManager.isVRDevice()) {
                                i14 = i23 + 1;
                                fArr2[0][i23] = s3 * f13;
                            } else {
                                i14 = i23 + 1;
                                fArr2[0][i23] = 1.0f - (s3 * f13);
                            }
                        }
                        s4 = (short) (s4 + 1);
                        i12 = 2;
                    }
                    s3 = (short) (s3 + 1);
                } while (s3 < 76);
                short s5 = 0;
                int i24 = 0;
                do {
                    short s6 = 0;
                    while (s6 < i6) {
                        int i25 = i24 + 1;
                        int i26 = s5 * i7;
                        sArr[i24] = (short) (i26 + s6);
                        int i27 = i25 + 1;
                        int i28 = (s5 + 1) * i7;
                        short s7 = (short) (i28 + s6);
                        sArr[i25] = s7;
                        int i29 = i27 + 1;
                        int i30 = s6 + 1;
                        short s8 = (short) (i26 + i30);
                        sArr[i27] = s8;
                        int i31 = i29 + 1;
                        sArr[i29] = s8;
                        int i32 = i31 + 1;
                        sArr[i31] = s7;
                        i24 = i32 + 1;
                        sArr[i32] = (short) (i28 + i30);
                        s6 = (short) i30;
                    }
                    s5 = (short) (s5 + 1);
                } while (s5 < 75);
                if (this.mVRModel == 3) {
                    this.mCubeTexOffsetPerFace = new float[]{0.0f, 0.0f, 0.33333334f, 0.0f, 0.6666667f, 0.0f, 0.0f, 0.5f, 0.33333334f, 0.5f, 0.6666667f, 0.5f};
                    this.mCubeRotatesPerFace = new float[]{1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 0.0f, 0.0f, 1.0f, 0.0f, 1.0f, -1.0f, 0.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f, -1.0f, 0.0f};
                }
                i = 0;
            }
        } else {
            if (effectTexture == null) {
                return -1;
            }
            float fTan = (float) (mRadius * Math.tan((((this.mPerspecView - 15.0f) / 2.0f) / 180.0f) * 3.141592653589793d));
            float width = (effectTexture.getWidth() * fTan) / effectTexture.getHeight();
            float f18 = -width;
            float f19 = -fTan;
            float f20 = mRadius;
            fArr = new float[]{f18, f19, -f20, width, f19, -f20, f18, fTan, -f20, width, fTan, -f20};
            int i33 = this.mTexType;
            String str2 = this.LOG_TAG;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("triangle ver:");
            sb2.append(Arrays.toString(GLDefaultFilter.mTriangleVerticesData));
            TextureRenderLog.i(i33, str2, StringBuilderCache.release(sb2));
            fArr2 = new float[2][];
            i = 0;
            fArr2[0] = new float[]{0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 1.0f, 1.0f, 1.0f};
            sArr = new short[]{0, 1, 2, 1, 2, 3};
        }
        FloatBuffer floatBufferAsFloatBuffer = ByteBuffer.allocateDirect(fArr2[i].length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        this.mTextureVertices = floatBufferAsFloatBuffer;
        if (floatBufferAsFloatBuffer != null) {
            floatBufferAsFloatBuffer.put(fArr2[i]);
            floatBufferAsFloatBuffer.position(i);
        }
        float[] fArr8 = fArr2[1];
        if (fArr8 != null) {
            FloatBuffer floatBufferAsFloatBuffer2 = ByteBuffer.allocateDirect(fArr8.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.mTextureVerticesRight = floatBufferAsFloatBuffer2;
            if (floatBufferAsFloatBuffer2 != null) {
                floatBufferAsFloatBuffer2.put(fArr2[1]);
                floatBufferAsFloatBuffer2.position(0);
            }
        } else {
            this.mTextureVerticesRight = null;
        }
        if (fArr != null) {
            FloatBuffer floatBufferAsFloatBuffer3 = ByteBuffer.allocateDirect(fArr.length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
            this.mTriangleVertices = floatBufferAsFloatBuffer3;
            if (floatBufferAsFloatBuffer3 != null) {
                floatBufferAsFloatBuffer3.put(fArr);
                floatBufferAsFloatBuffer3.position(0);
            }
        }
        if (sArr != null) {
            ShortBuffer shortBufferAsShortBuffer = ByteBuffer.allocateDirect(sArr.length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
            this.mIndexBuffers = shortBufferAsShortBuffer;
            shortBufferAsShortBuffer.put(sArr);
            shortBufferAsShortBuffer.position(0);
            return 0;
        }
        return 0;
    }

    private void updateMesh(int i, float f, float f2, float f3, float f4, float f5, float f6, float f7, float f8) {
        float f9;
        int i2;
        if (i == LEFT) {
            f9 = 0.0f;
        } else {
            f9 = 0.5f;
        }
        int i3 = 0;
        while (true) {
            if (i3 >= RESOLUTION) {
                break;
            }
            float f10 = (i3 * 1.0f) / (r0 - 1);
            int i4 = 0;
            while (true) {
                if (i4 < RESOLUTION) {
                    float f11 = (i4 * 1.0f) / (r0 - 1);
                    float[] fArrDistortInverse = this.mDistortion.distortInverse((f11 * f5) - f7, (f10 * f6) - f8);
                    float f12 = (fArrDistortInverse[0] + f3) / f;
                    float f13 = (fArrDistortInverse[1] + f4) / f2;
                    int i5 = ((RESOLUTION * i3) + i4) * 2;
                    float[] fArr = this.mDistortionPos[i];
                    fArr[i5] = (f12 * 2.0f) - 1.0f;
                    int i6 = i5 + 1;
                    fArr[i6] = (f13 * 2.0f) - 1.0f;
                    float[] fArr2 = this.mDistortionTex[i];
                    fArr2[i5] = (f11 / 2.0f) + f9;
                    fArr2[i6] = f10;
                    i4++;
                }
            }
            i3++;
        }
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < RESOLUTION - 1; i9++) {
            if (i9 > 0) {
                short[] sArr = this.mDistortionIndex[i];
                sArr[i7] = sArr[i7 - 1];
                i7++;
            }
            int i10 = 0;
            while (true) {
                i2 = RESOLUTION;
                if (i10 < i2) {
                    if (i10 > 0) {
                        i8 = i9 % 2 == 0 ? i8 + 1 : i8 - 1;
                    }
                    short[] sArr2 = this.mDistortionIndex[i];
                    int i11 = i7 + 1;
                    sArr2[i7] = (short) i8;
                    i7 = i11 + 1;
                    sArr2[i11] = (short) (i2 + i8);
                    i10++;
                }
            }
            i8 += i2;
        }
        this.mDistortionTriangleBuffer[i] = ByteBuffer.allocateDirect(this.mDistortionPos[i].length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        FloatBuffer floatBuffer = this.mDistortionTriangleBuffer[i];
        floatBuffer.put(this.mDistortionPos[i]);
        floatBuffer.position(0);
        this.mDistortionTextureBuffer[i] = ByteBuffer.allocateDirect(this.mDistortionTex[i].length * 4).order(ByteOrder.nativeOrder()).asFloatBuffer();
        FloatBuffer floatBuffer2 = this.mDistortionTextureBuffer[i];
        floatBuffer2.put(this.mDistortionTex[i]);
        floatBuffer2.position(0);
        this.mDistortionIndexBuffer[i] = ByteBuffer.allocateDirect(this.mDistortionIndex[i].length * 2).order(ByteOrder.nativeOrder()).asShortBuffer();
        ShortBuffer shortBuffer = this.mDistortionIndexBuffer[i];
        shortBuffer.put(this.mDistortionIndex[i]);
        shortBuffer.position(0);
    }
}
