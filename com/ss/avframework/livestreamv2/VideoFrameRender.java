package com.ss.avframework.livestreamv2;

import android.graphics.Matrix;
import android.opengl.GLES20;
import android.opengl.GLES30;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.buffer.JavaI420Buffer;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.livestreamv2.utils.SladarBugReportUtils;
import com.ss.avframework.opengl.GLThreadManager;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.MatrixUtil;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class VideoFrameRender {
    public Matrix cachedMatrix;
    public int mRealGlVersion = -1;
    public int mYuvHeight;
    public int[] mYuvTexs;
    public int mYuvWidth;

    public void release() {
        int[] iArr = this.mYuvTexs;
        if (iArr != null) {
            GLES20.glDeleteTextures(iArr.length, iArr, 0);
            this.mYuvTexs = null;
        }
    }

    private void checkFrameRenderGLError(String str) {
        int iGlGetError;
        if (this.mRealGlVersion == -1) {
            this.mRealGlVersion = GLThreadManager.getConfigGLVersion(true);
        }
        int i = this.mRealGlVersion;
        if (i == 2) {
            iGlGetError = GLES20.glGetError();
        } else if (i != 3) {
            return;
        } else {
            iGlGetError = GLES30.glGetError();
        }
        if (iGlGetError != -1 && iGlGetError != 0) {
            SladarBugReportUtils.getInstance().report(iGlGetError);
        }
    }

    public boolean drawFrame(VideoFrame videoFrame, GlRenderDrawer glRenderDrawer, float[] fArr, float[] fArr2, int i, int i2, int i3, int i4, boolean z) {
        Matrix matrixObtainMatrix;
        boolean zDrawRgb;
        float[] fArrConvertMatrixFromAndroidGraphicsMatrix = fArr;
        Matrix matrixObtainMatrix2 = MatrixUtil.obtainMatrix(true);
        boolean z2 = videoFrame.getBuffer() instanceof VideoFrame.TextureBuffer;
        boolean z3 = videoFrame.getBuffer() instanceof JavaI420Buffer;
        if (z2) {
            matrixObtainMatrix = ((VideoFrame.TextureBuffer) videoFrame.getBuffer()).getTransformMatrix();
        } else if (z3) {
            matrixObtainMatrix = MatrixUtil.obtainMatrix(1, true);
            matrixObtainMatrix.preTranslate(0.5f, 0.5f);
            matrixObtainMatrix.preScale(1.0f, -1.0f);
            matrixObtainMatrix.preTranslate(-0.5f, -0.5f);
        } else {
            matrixObtainMatrix = null;
        }
        if (videoFrame.getRotation() != 0) {
            matrixObtainMatrix2.preTranslate(0.5f, 0.5f);
            matrixObtainMatrix2.preRotate(videoFrame.getRotation());
            matrixObtainMatrix2.preTranslate(-0.5f, -0.5f);
        }
        if (matrixObtainMatrix != null) {
            matrixObtainMatrix2.preConcat(matrixObtainMatrix);
        }
        if (fArr2 != null) {
            if (MatrixUtil.getEnableMatrixOpt()) {
                if (this.cachedMatrix == null) {
                    this.cachedMatrix = new Matrix();
                }
                RendererCommon.convertMatrixToAndroidGraphicsMatrix(this.cachedMatrix, fArr2);
            } else {
                matrixObtainMatrix2.preConcat(RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr2));
            }
        }
        if (z2) {
            VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) videoFrame.getBuffer();
            if (z) {
                GLES20.glClear(16640);
            }
            if (textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES) {
                zDrawRgb = glRenderDrawer.drawOes(textureBuffer.getTextureId(), fArrConvertMatrixFromAndroidGraphicsMatrix, RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrixObtainMatrix2), i, i2, i3, i4);
            } else {
                zDrawRgb = glRenderDrawer.drawRgb(textureBuffer.getTextureId(), fArrConvertMatrixFromAndroidGraphicsMatrix, RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrixObtainMatrix2), i, i2, i3, i4);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("draw texture, drawer: ");
            sb.append(glRenderDrawer);
            sb.append(", w: ");
            sb.append(i3);
            sb.append(", h: ");
            sb.append(i4);
            sb.append(", texture_type: ");
            sb.append(textureBuffer.getType());
            checkFrameRenderGLError(StringBuilderCache.release(sb));
            return zDrawRgb;
        }
        JavaI420Buffer javaI420Buffer = (JavaI420Buffer) videoFrame.getBuffer();
        int colorRange = javaI420Buffer.getColorRange();
        ByteBuffer[] byteBufferArr = {javaI420Buffer.getDataY(), javaI420Buffer.getDataU(), javaI420Buffer.getDataV()};
        int[] iArr = {javaI420Buffer.getStrideY(), javaI420Buffer.getStrideU(), javaI420Buffer.getStrideV()};
        int[] iArr2 = {javaI420Buffer.getHeight(), javaI420Buffer.getHeight() / 2, javaI420Buffer.getHeight() / 2};
        int[] iArr3 = {33984, 33985, 33986};
        if (this.mYuvTexs == null) {
            this.mYuvTexs = new int[3];
            int i5 = 0;
            do {
                GLES20.glActiveTexture(iArr3[i5]);
                this.mYuvTexs[i5] = GlUtil.generateTexture(3553);
                GLES20.glBindTexture(3553, 0);
                i5++;
            } while (i5 < 3);
        }
        if (this.mYuvWidth != javaI420Buffer.getWidth() || this.mYuvHeight != javaI420Buffer.getHeight()) {
            int i6 = 0;
            do {
                GLES20.glActiveTexture(iArr3[i6]);
                GLES20.glBindTexture(3553, this.mYuvTexs[i6]);
                GLES20.glTexImage2D(3553, 0, 6409, iArr[i6], iArr2[i6], 0, 6409, 5121, null);
                GLES20.glBindTexture(3553, 0);
                i6++;
            } while (i6 < 3);
            this.mYuvWidth = javaI420Buffer.getWidth();
            this.mYuvHeight = javaI420Buffer.getHeight();
        }
        int i7 = 0;
        do {
            GLES20.glActiveTexture(iArr3[i7]);
            GLES20.glBindTexture(3553, this.mYuvTexs[i7]);
            GLES20.glTexSubImage2D(3553, 0, 0, 0, iArr[i7], iArr2[i7], 6409, 5121, byteBufferArr[i7]);
            GLES20.glBindTexture(3553, 0);
            i7++;
        } while (i7 < 3);
        int[] iArr4 = this.mYuvTexs;
        if (fArrConvertMatrixFromAndroidGraphicsMatrix == null) {
            fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(new Matrix());
        }
        boolean zDrawYuv = glRenderDrawer.drawYuv(iArr4, fArrConvertMatrixFromAndroidGraphicsMatrix, RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrixObtainMatrix2), i, i2, i3, i4, colorRange);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("draw yuv, drawer: ");
        sb2.append(glRenderDrawer);
        sb2.append(", w: ");
        sb2.append(i3);
        sb2.append(", h: ");
        sb2.append(i4);
        checkFrameRenderGLError(StringBuilderCache.release(sb2));
        return zDrawYuv;
    }
}
