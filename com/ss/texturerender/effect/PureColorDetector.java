package com.ss.texturerender.effect;

import android.opengl.GLES20;
import android.os.Bundle;
import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.texturerender.TexGLUtils;
import com.ss.texturerender.TextureRenderLog;
import com.ss.texturerender.VideoSurfaceTexture;
import java.io.Serializable;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class PureColorDetector extends GLDefaultFilter {
    public int mFbTextureId;
    public FrameBuffer mFrameBuffer;
    public ByteBuffer mImageBuffer;
    public final int mImageHeight;
    public final int mImageWidth;
    public long mLastDetectTime;
    public Params mParams;
    public final int mTextureHeight;
    public final int mTextureWidth;
    public int mUOffsetHandle;

    /* loaded from: classes3.dex */
    public interface Callback extends Serializable {
        void onDetectPureColor(DetectResult detectResult);
    }

    /* loaded from: classes3.dex */
    public static class Params {
        public Callback callback;
        public double colorRangeRatioUV;
        public double colorRangeRatioY;
        public int detectOperate;
        public int enable;
        public int histogramStep;
        public int interval;
        public double maxFreqColorRatioUV;
        public double maxFreqColorRatioY;
        public final int minPixelCount;
        public int uploadAllInfo;

        public Params() {
            this.interval = 1000;
            this.histogramStep = 2;
            this.maxFreqColorRatioUV = 0.9d;
            this.maxFreqColorRatioY = 0.3d;
            this.colorRangeRatioUV = 0.06d;
            this.colorRangeRatioY = 0.1d;
            this.minPixelCount = 10;
        }

        public void setToBundle(Bundle bundle) {
            bundle.putInt("Enable", this.enable);
            bundle.putInt("Interval", this.interval);
            bundle.putInt("DetectOperate", this.detectOperate);
            bundle.putInt("HistogramStep", this.histogramStep);
            bundle.putDouble("MaxFreqColorRatioUV", this.maxFreqColorRatioUV);
            bundle.putDouble("MaxFreqColorRatioY", this.maxFreqColorRatioY);
            bundle.putDouble("ColorRangeRatioUV", this.colorRangeRatioUV);
            bundle.putDouble("ColorRangeRatioY", this.colorRangeRatioY);
            bundle.putInt("UploadAllInfo", this.uploadAllInfo);
            bundle.putSerializable("callback", this.callback);
        }

        public Params(Bundle bundle) {
            this.interval = 1000;
            this.histogramStep = 2;
            this.maxFreqColorRatioUV = 0.9d;
            this.maxFreqColorRatioY = 0.3d;
            this.colorRangeRatioUV = 0.06d;
            this.colorRangeRatioY = 0.1d;
            this.minPixelCount = 10;
            if (bundle == null) {
                return;
            }
            this.enable = bundle.getInt("Enable", this.enable);
            this.interval = bundle.getInt("Interval", this.interval);
            this.detectOperate = bundle.getInt("DetectOperate", this.detectOperate);
            this.histogramStep = bundle.getInt("HistogramStep", this.histogramStep);
            this.maxFreqColorRatioUV = bundle.getDouble("MaxFreqColorRatioUV", this.maxFreqColorRatioUV);
            this.maxFreqColorRatioY = bundle.getDouble("MaxFreqColorRatioY", this.maxFreqColorRatioY);
            this.colorRangeRatioUV = bundle.getDouble("ColorRangeRatioUV", this.colorRangeRatioUV);
            this.colorRangeRatioY = bundle.getDouble("ColorRangeRatioY", this.colorRangeRatioY);
            this.uploadAllInfo = bundle.getInt("UploadAllInfo", this.uploadAllInfo);
            this.callback = (Callback) bundle.getSerializable("callback");
        }

        public Params(JSONObject jSONObject, Callback callback) {
            this.interval = 1000;
            this.histogramStep = 2;
            this.maxFreqColorRatioUV = 0.9d;
            this.maxFreqColorRatioY = 0.3d;
            this.colorRangeRatioUV = 0.06d;
            this.colorRangeRatioY = 0.1d;
            this.minPixelCount = 10;
            if (jSONObject == null) {
                return;
            }
            this.callback = callback;
            this.enable = jSONObject.optInt("Enable", this.enable);
            this.interval = jSONObject.optInt("Interval", this.interval);
            this.detectOperate = jSONObject.optInt("DetectOperate", this.detectOperate);
            this.histogramStep = jSONObject.optInt("HistogramStep", this.histogramStep);
            this.maxFreqColorRatioUV = jSONObject.optDouble("MaxFreqColorRatioUV", this.maxFreqColorRatioUV);
            this.maxFreqColorRatioY = jSONObject.optDouble("MaxFreqColorRatioY", this.maxFreqColorRatioY);
            this.colorRangeRatioUV = jSONObject.optDouble("ColorRangeRatioUV", this.colorRangeRatioUV);
            this.colorRangeRatioY = jSONObject.optDouble("ColorRangeRatioY", this.colorRangeRatioY);
            this.uploadAllInfo = jSONObject.optInt("UploadAllInfo", this.uploadAllInfo);
        }
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public AbsEffect release() {
        int i = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PureColorDetector release, tex type: ");
        sb.append(this.mTexType);
        TextureRenderLog.d(i, str, StringBuilderCache.release(sb));
        if (this.mFrameBuffer != null) {
            TexGLUtils.deleteTexture(this.mFbTextureId);
            this.mFrameBuffer.release();
            this.mFrameBuffer = null;
        }
        return super.release();
    }

    private void detectPuleColor() {
        int i = 256 >> this.mParams.histogramStep;
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        int[] iArr3 = new int[i];
        byte[] bArrArray = this.mImageBuffer.array();
        boolean z = false;
        for (int i2 = 0; i2 < 160; i2++) {
            int i3 = 0;
            do {
                int i4 = (bArrArray[(i2 * BalanceExecutionNormalLow.ID) + i3] & 255) >> this.mParams.histogramStep;
                iArr[i4] = iArr[i4] + 1;
                i3++;
            } while (i3 < 160);
        }
        for (int i5 = BalanceExecutionNormalLow.ID; i5 < 240.0d; i5++) {
            int i6 = 0;
            do {
                int i7 = (i5 * BalanceExecutionNormalLow.ID) + i6;
                int i8 = bArrArray[i7] & 255;
                int i9 = this.mParams.histogramStep;
                int i10 = i8 >> i9;
                int i11 = (bArrArray[i7 + 1] & 255) >> i9;
                iArr2[i10] = iArr2[i10] + 1;
                iArr3[i11] = iArr3[i11] + 1;
                i6 += 2;
            } while (i6 < 160);
        }
        Pair<Double, Double> pairCalMaxFrequencyAndColorRange = calMaxFrequencyAndColorRange(iArr);
        Pair<Double, Double> pairCalMaxFrequencyAndColorRange2 = calMaxFrequencyAndColorRange(iArr2);
        Pair<Double, Double> pairCalMaxFrequencyAndColorRange3 = calMaxFrequencyAndColorRange(iArr3);
        int i12 = this.mParams.detectOperate;
        if (i12 != 0 ? !(i12 != 1 || ((((Double) pairCalMaxFrequencyAndColorRange.first).doubleValue() <= this.mParams.maxFreqColorRatioY && ((Double) pairCalMaxFrequencyAndColorRange.second).doubleValue() >= this.mParams.colorRangeRatioY) || ((((Double) pairCalMaxFrequencyAndColorRange2.first).doubleValue() <= this.mParams.maxFreqColorRatioUV && ((Double) pairCalMaxFrequencyAndColorRange2.second).doubleValue() >= this.mParams.colorRangeRatioUV) || (((Double) pairCalMaxFrequencyAndColorRange3.first).doubleValue() <= this.mParams.maxFreqColorRatioUV && ((Double) pairCalMaxFrequencyAndColorRange3.second).doubleValue() >= this.mParams.colorRangeRatioUV)))) : !(((Double) pairCalMaxFrequencyAndColorRange.first).doubleValue() <= this.mParams.maxFreqColorRatioY && ((Double) pairCalMaxFrequencyAndColorRange.second).doubleValue() >= this.mParams.colorRangeRatioY && ((Double) pairCalMaxFrequencyAndColorRange2.first).doubleValue() <= this.mParams.maxFreqColorRatioUV && ((Double) pairCalMaxFrequencyAndColorRange2.second).doubleValue() >= this.mParams.colorRangeRatioUV && ((Double) pairCalMaxFrequencyAndColorRange3.first).doubleValue() <= this.mParams.maxFreqColorRatioUV && ((Double) pairCalMaxFrequencyAndColorRange3.second).doubleValue() >= this.mParams.colorRangeRatioUV)) {
            z = true;
        }
        int i13 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PureColorDetector detected: ");
        sb.append(z);
        sb.append(", y max freq: ");
        sb.append(pairCalMaxFrequencyAndColorRange.first);
        sb.append(" color range: ");
        sb.append(pairCalMaxFrequencyAndColorRange.second);
        sb.append(", u max freq: ");
        sb.append(pairCalMaxFrequencyAndColorRange2.first);
        sb.append(" color range: ");
        sb.append(pairCalMaxFrequencyAndColorRange2.second);
        sb.append(", v max freq: ");
        sb.append(pairCalMaxFrequencyAndColorRange3.first);
        sb.append(" color range: ");
        sb.append(pairCalMaxFrequencyAndColorRange3.second);
        TextureRenderLog.d(i13, str, StringBuilderCache.release(sb));
        Callback callback = this.mParams.callback;
        if (callback == null) {
            return;
        }
        callback.onDetectPureColor(new DetectResult(this.mSurfaceTexture.getTimestamp(), z));
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public String getStringOption(int i) {
        if (i != 11001) {
            return super.getStringOption(i);
        }
        return "precision mediump float;\nvarying vec2 vTextureCoord;\nuniform sampler2D sTexture;\nuniform float uOffset;\nconst vec3 COEF_Y = vec3( 0.299,  0.587,  0.114);\nconst vec3 COEF_U = vec3(-0.147, -0.289,  0.436);\nconst vec3 COEF_V = vec3( 0.615, -0.515, -0.100);\nconst float UV_DIVIDE_LINE = 2.0 / 3.0;\nvoid main() {\n    vec2 texelOffset = vec2(uOffset, 0.0);\n    if(vTextureCoord.y <= UV_DIVIDE_LINE) {\n        vec2 texCoord = vec2(vTextureCoord.x, vTextureCoord.y * 3.0 / 2.0);\n        vec4 color0 = texture2D(sTexture, texCoord);\n        vec4 color1 = texture2D(sTexture, texCoord + texelOffset);\n        vec4 color2 = texture2D(sTexture, texCoord + texelOffset * 2.0);\n        vec4 color3 = texture2D(sTexture, texCoord + texelOffset * 3.0);\n\n        float y0 = dot(color0.rgb, COEF_Y);\n        float y1 = dot(color1.rgb, COEF_Y);\n        float y2 = dot(color2.rgb, COEF_Y);\n        float y3 = dot(color3.rgb, COEF_Y);\n        gl_FragColor = vec4(y0, y1, y2, y3);\n    } else {\n        vec2 texCoord = vec2(vTextureCoord.x, (vTextureCoord.y - UV_DIVIDE_LINE) * 3.0);\n        vec4 color0 = texture2D(sTexture, texCoord);\n        vec4 color1 = texture2D(sTexture, texCoord + texelOffset);\n        vec4 color2 = texture2D(sTexture, texCoord + texelOffset * 2.0);\n        vec4 color3 = texture2D(sTexture, texCoord + texelOffset * 3.0);\n\n        float v0 = dot(color0.rgb, COEF_V) + 0.5;\n        float u0 = dot(color1.rgb, COEF_U) + 0.5;\n        float v1 = dot(color2.rgb, COEF_V) + 0.5;\n        float u1 = dot(color3.rgb, COEF_U) + 0.5;\n        gl_FragColor = vec4(u0, v0, u1, v1);\n    }\n}";
    }

    private Pair<Double, Double> calMaxFrequencyAndColorRange(int[] iArr) {
        long j = 0;
        int iMax = 0;
        int i = 0;
        for (int i2 : iArr) {
            iMax = Math.max(iMax, i2);
            j += i2;
            this.mParams.getClass();
            if (i2 > 10) {
                i++;
            }
        }
        return new Pair<>(Double.valueOf(iMax / j), Double.valueOf(i / iArr.length));
    }

    @Override // com.ss.texturerender.effect.GLDefaultFilter, com.ss.texturerender.effect.AbsEffect
    public int init(Bundle bundle) {
        super.init(bundle);
        if (this.mFrameBuffer == null) {
            this.mFrameBuffer = new FrameBuffer();
            this.mFbTextureId = TexGLUtils.genTexture(3553);
            GLES20.glTexImage2D(3553, 0, 6408, 40, ReportExperiment.MASK_REPORT, 0, 6408, 5121, null);
        }
        this.mUOffsetHandle = GLES20.glGetUniformLocation(this.mProgram, "uOffset");
        this.mInTextureTarget = 3553;
        this.mLastDetectTime = -1L;
        return 0;
    }

    public PureColorDetector(int i) {
        super(i);
        this.mFbTextureId = -1;
        this.mImageWidth = BalanceExecutionNormalLow.ID;
        this.mImageHeight = BalanceExecutionNormalLow.ID;
        this.mTextureWidth = 40;
        this.mTextureHeight = ReportExperiment.MASK_REPORT;
        this.mImageBuffer = ByteBuffer.allocate(38400);
        this.mParams = new Params();
        this.mLastDetectTime = -1L;
        int i2 = this.mTexType;
        String str = this.LOG_TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PureColorDetector construct, tex type: ");
        sb.append(this.mTexType);
        TextureRenderLog.d(i2, str, StringBuilderCache.release(sb));
    }

    public void process(EffectTexture effectTexture) {
        long jNanoTime = System.nanoTime();
        VideoSurfaceTexture videoSurfaceTexture = this.mSurfaceTexture;
        if (videoSurfaceTexture == null) {
            return;
        }
        Params pureColorDetectorParams = videoSurfaceTexture.getPureColorDetectorParams();
        this.mParams = pureColorDetectorParams;
        if (pureColorDetectorParams == null || pureColorDetectorParams.enable != 1) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.mLastDetectTime;
        if (j == -1) {
            this.mLastDetectTime = jCurrentTimeMillis;
            return;
        }
        if (jCurrentTimeMillis - j < this.mParams.interval) {
            return;
        }
        this.mLastDetectTime = jCurrentTimeMillis;
        if (this.mSurfaceTexture.getIntOption(126, this.mEffectType) == -1) {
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
            int i2 = this.mEffectType;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("error, texture miss match, accept:");
            sb2.append(this.mInTextureTarget);
            sb2.append(",in:");
            sb2.append(effectTexture.getTexTarget());
            videoSurfaceTexture2.notifyError(12, i2, StringBuilderCache.release(sb2));
            return;
        }
        if (this.mProgram == 0) {
            int i3 = this.mTexType;
            String str2 = this.LOG_TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("program error,don't process,filter:");
            sb3.append(this.mEffectType);
            TextureRenderLog.e(i3, str2, StringBuilderCache.release(sb3));
            VideoSurfaceTexture videoSurfaceTexture3 = this.mSurfaceTexture;
            int i4 = this.mEffectType;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("program error,don't process,filter:");
            sb4.append(this.mEffectType);
            videoSurfaceTexture3.notifyError(13, i4, StringBuilderCache.release(sb4));
            return;
        }
        int i5 = this.mTexType;
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("filter process start,type:");
        sb5.append(this.mEffectType);
        int iCheckGLError = TexGLUtils.checkGLError(i5, StringBuilderCache.release(sb5));
        if (iCheckGLError != 0) {
            this.mGLError = -1;
            this.mSurfaceTexture.notifyError(iCheckGLError, this.mEffectType, "");
            return;
        }
        this.mViewPortWidth = 40;
        this.mViewPortHeight = ReportExperiment.MASK_REPORT;
        this.mViewPortX = 0;
        this.mViewPortY = 0;
        this.mFrameBuffer.bindTexture(this.mFbTextureId);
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
        GLES20.glTexParameteri(this.mInTextureTarget, 10241, this.mTextureMinFilter);
        GLES20.glTexParameteri(this.mInTextureTarget, 10240, this.mTextureMagFilter);
        GLES20.glUniform1i(this.mInputTextureHandle, 0);
        GLES20.glUniform1f(this.mUOffsetHandle, 1.0f / effectTexture.getWidth());
        this.mFrameBuffer.bindTexture2D(this.mFbTextureId);
        int i6 = this.mTexType;
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("filter glDrawArrays before,type:");
        sb6.append(this.mEffectType);
        int iCheckGLError2 = TexGLUtils.checkGLError(i6, StringBuilderCache.release(sb6));
        if (iCheckGLError2 == 0) {
            GLES20.glDrawArrays(5, 0, 4);
            this.mGLError = 0;
        } else {
            this.mGLError = -1;
            VideoSurfaceTexture videoSurfaceTexture4 = this.mSurfaceTexture;
            int i7 = this.mEffectType;
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("filter glDrawArrays before,type:");
            sb7.append(this.mEffectType);
            videoSurfaceTexture4.notifyError(iCheckGLError2, i7, StringBuilderCache.release(sb7));
        }
        GLES20.glBindTexture(this.mInTextureTarget, 0);
        GLES20.glDisableVertexAttribArray(this.maPositionHandle);
        GLES20.glDisableVertexAttribArray(this.maTextureHandle);
        GLES20.glFinish();
        this.mImageBuffer.rewind();
        GLES20.glReadPixels(0, 0, 40, ReportExperiment.MASK_REPORT, 6408, 5121, this.mImageBuffer);
        detectPuleColor();
        this.mFrameBuffer.unbindTexture2D();
        int i8 = this.mTexType;
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("filter glDrawArrays after,type:");
        sb8.append(this.mEffectType);
        int iCheckGLError3 = TexGLUtils.checkGLError(i8, StringBuilderCache.release(sb8));
        if (this.mGLError == 0 && iCheckGLError3 == 0) {
            this.mSurfaceTexture.setOption(19, this.mEffectType, 1);
            effectTexture.giveBack();
        } else {
            VideoSurfaceTexture videoSurfaceTexture5 = this.mSurfaceTexture;
            int i9 = this.mEffectType;
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("filter glDrawArrays after,type:");
            sb9.append(this.mEffectType);
            videoSurfaceTexture5.notifyError(iCheckGLError3, i9, StringBuilderCache.release(sb9));
            this.mGLError = -1;
        }
        long jNanoTime2 = System.nanoTime() - jNanoTime;
        int i10 = this.mTexType;
        String str3 = this.LOG_TAG;
        StringBuilder sb10 = StringBuilderCache.get();
        sb10.append("pure color detect cost: ");
        sb10.append(jNanoTime2 / 1000000.0f);
        sb10.append(" ms");
        TextureRenderLog.d(i10, str3, StringBuilderCache.release(sb10));
    }

    /* loaded from: classes3.dex */
    public class DetectResult {
        public boolean isPureColor;
        public long pts;

        public DetectResult(long j, boolean z) {
            this.pts = j;
            this.isPureColor = z;
        }
    }
}
