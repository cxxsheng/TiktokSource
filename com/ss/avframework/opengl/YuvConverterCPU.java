package com.ss.avframework.opengl;

import android.graphics.Matrix;
import android.opengl.GLES20;
import com.ss.avframework.buffer.GlTextureFrameBuffer;
import com.ss.avframework.buffer.JavaI420Buffer;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.utils.JniCommon;
import com.ss.avframework.utils.MatrixUtil;
import java.nio.ByteBuffer;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public class YuvConverterCPU {
    public ByteBuffer mBuffer;
    public GlTextureFrameBuffer mFrameBuffer;
    public GlRenderDrawer mGlDrawer;
    public final float[] mIdentityMatrix = RendererCommon.identityMatrix();
    public final LinkedList<ByteBuffer> mI420IdleBuffers = new LinkedList<>();
    public final LinkedList<ByteBuffer> mI420InUseBuffers = new LinkedList<>();

    public static native void nativeTextureToI420(ByteBuffer byteBuffer, int i, int i2, ByteBuffer byteBuffer2, int i3);

    public void release() {
        GlTextureFrameBuffer glTextureFrameBuffer = this.mFrameBuffer;
        if (glTextureFrameBuffer != null) {
            glTextureFrameBuffer.release();
            this.mFrameBuffer = null;
        }
        GlRenderDrawer glRenderDrawer = this.mGlDrawer;
        if (glRenderDrawer != null) {
            glRenderDrawer.release();
            this.mGlDrawer = null;
        }
    }

    public static class Deprecated extends YuvConverterCPU {
        @Override // com.ss.avframework.opengl.YuvConverterCPU
        public VideoFrame.I420Buffer readPixel(VideoFrame.TextureBuffer textureBuffer) {
            Matrix matrix;
            if (this.mFrameBuffer == null) {
                GlTextureFrameBuffer glTextureFrameBuffer = new GlTextureFrameBuffer(6408);
                this.mFrameBuffer = glTextureFrameBuffer;
                glTextureFrameBuffer.setSize(textureBuffer.getWidth(), textureBuffer.getHeight());
            }
            if (this.mGlDrawer == null) {
                this.mGlDrawer = new GlRenderDrawer();
            }
            int width = textureBuffer.getWidth();
            int height = textureBuffer.getHeight();
            float[] fArr = new float[16];
            android.opengl.Matrix.setIdentityM(fArr, 0);
            float[] fArr2 = new float[16];
            android.opengl.Matrix.setIdentityM(fArr2, 0);
            float[] fArr3 = new float[16];
            android.opengl.Matrix.setIdentityM(fArr3, 0);
            if (MatrixUtil.getEnableMatrixOpt()) {
                matrix = MatrixUtil.obtainMatrix(textureBuffer.getTransformMatrix());
            } else {
                matrix = new Matrix(textureBuffer.getTransformMatrix());
            }
            matrix.preTranslate(0.5f, 0.5f);
            matrix.preScale(1.0f, -1.0f);
            matrix.preTranslate(-0.5f, -0.5f);
            android.opengl.Matrix.rotateM(fArr2, 0, 0.0f, 0.0f, 0.0f, 1.0f);
            android.opengl.Matrix.multiplyMM(fArr2, 0, fArr3, 0, RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrix), 0);
            GLES20.glBindFramebuffer(36160, this.mFrameBuffer.getFrameBufferId());
            if (textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES) {
                this.mGlDrawer.drawOes(textureBuffer.getTextureId(), fArr, fArr2, 0, 0, textureBuffer.getWidth(), textureBuffer.getHeight());
            } else {
                this.mGlDrawer.drawRgb(textureBuffer.getTextureId(), fArr, fArr2, 0, 0, textureBuffer.getWidth(), textureBuffer.getHeight());
            }
            GLES20.glFinish();
            int width2 = textureBuffer.getWidth() * textureBuffer.getHeight() * 4;
            ByteBuffer byteBuffer = this.mBuffer;
            if (byteBuffer == null || byteBuffer.capacity() < width2) {
                this.mBuffer = ByteBuffer.allocateDirect(width2);
            }
            this.mBuffer.rewind();
            GLES20.glReadPixels(0, 0, textureBuffer.getWidth(), textureBuffer.getHeight(), 6408, 5121, this.mBuffer);
            this.mBuffer.position(0);
            GLES20.glBindFramebuffer(36160, 0);
            byte[] bArr = new byte[this.mBuffer.limit()];
            this.mBuffer.get(bArr);
            int i = ((width + 7) / 8) * 8;
            int i2 = (height + 1) / 2;
            int i3 = (height + i2 + 1) * i;
            byte[] bArr2 = new byte[i3];
            YuvConverterCPU.RGBA2_YUV420P_I420_YU12(bArr, bArr2, width, height);
            final ByteBuffer byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer(i3);
            byteBufferNativeAllocateByteBuffer.clear();
            byteBufferNativeAllocateByteBuffer.put(bArr2);
            int i4 = i * height;
            int i5 = (i / 2) + i4;
            byteBufferNativeAllocateByteBuffer.position(0);
            byteBufferNativeAllocateByteBuffer.limit(i4);
            ByteBuffer byteBufferSlice = byteBufferNativeAllocateByteBuffer.slice();
            byteBufferNativeAllocateByteBuffer.position(i4);
            int i6 = i2 * i;
            byteBufferNativeAllocateByteBuffer.limit(i4 + i6);
            ByteBuffer byteBufferSlice2 = byteBufferNativeAllocateByteBuffer.slice();
            byteBufferNativeAllocateByteBuffer.position(i5);
            byteBufferNativeAllocateByteBuffer.limit(i5 + i6);
            return JavaI420Buffer.wrap(width, height, byteBufferSlice, i, byteBufferSlice2, i, byteBufferNativeAllocateByteBuffer.slice(), i, textureBuffer.getCaptureMs(), new Runnable() { // from class: X.0Obf
                @Override // java.lang.Runnable
                public final void run() {
                    JniCommon.nativeFreeByteBuffer(byteBufferNativeAllocateByteBuffer);
                }
            });
        }
    }

    public static int clamp(int i) {
        if (i < 0) {
            return 0;
        }
        return Math.min(i, 255);
    }

    private void pushI420Buffer(ByteBuffer byteBuffer) {
        synchronized (this.mI420IdleBuffers) {
            if (!this.mI420InUseBuffers.remove(byteBuffer)) {
                return;
            }
            this.mI420IdleBuffers.push(byteBuffer);
        }
    }

    private ByteBuffer popI420Buffer(int i) {
        ByteBuffer byteBufferAllocateDirect;
        synchronized (this.mI420IdleBuffers) {
            if (!this.mI420IdleBuffers.isEmpty()) {
                byteBufferAllocateDirect = this.mI420IdleBuffers.pop();
                if (byteBufferAllocateDirect.capacity() < i) {
                    byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
                }
                this.mI420InUseBuffers.push(byteBufferAllocateDirect);
                byteBufferAllocateDirect.position(0);
                byteBufferAllocateDirect.limit(i);
            } else if (this.mI420InUseBuffers.size() < 4) {
                byteBufferAllocateDirect = ByteBuffer.allocateDirect(i);
                this.mI420InUseBuffers.push(byteBufferAllocateDirect);
            } else {
                byteBufferAllocateDirect = null;
            }
        }
        return byteBufferAllocateDirect;
    }

    public VideoFrame.I420Buffer readPixel(VideoFrame.TextureBuffer textureBuffer) {
        Matrix matrix;
        int i;
        int width = textureBuffer.getWidth();
        int height = textureBuffer.getHeight();
        GlTextureFrameBuffer glTextureFrameBuffer = this.mFrameBuffer;
        if (glTextureFrameBuffer == null) {
            GlTextureFrameBuffer glTextureFrameBuffer2 = new GlTextureFrameBuffer(6408);
            this.mFrameBuffer = glTextureFrameBuffer2;
            glTextureFrameBuffer2.setSize(width, height);
        } else if (glTextureFrameBuffer.getWidth() != width || this.mFrameBuffer.getHeight() != height) {
            this.mFrameBuffer.setSize(width, height);
        }
        if (this.mGlDrawer == null) {
            this.mGlDrawer = new GlRenderDrawer();
        }
        if (MatrixUtil.getEnableMatrixOpt()) {
            matrix = MatrixUtil.obtainMatrix(textureBuffer.getTransformMatrix());
        } else {
            matrix = new Matrix(textureBuffer.getTransformMatrix());
        }
        matrix.preTranslate(0.5f, 0.5f);
        matrix.preScale(1.0f, -1.0f);
        matrix.preTranslate(-0.5f, -0.5f);
        float[] fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(matrix);
        float[] fArrIdentityMatrix = RendererCommon.identityMatrix();
        android.opengl.Matrix.rotateM(fArrIdentityMatrix, 0, 0.0f, 0.0f, 0.0f, 1.0f);
        final boolean z = false;
        android.opengl.Matrix.multiplyMM(fArrIdentityMatrix, 0, this.mIdentityMatrix, 0, fArrConvertMatrixFromAndroidGraphicsMatrix, 0);
        GLES20.glBindFramebuffer(36160, this.mFrameBuffer.getFrameBufferId());
        if (textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES) {
            i = 0;
            this.mGlDrawer.drawOes(textureBuffer.getTextureId(), this.mIdentityMatrix, fArrIdentityMatrix, 0, 0, width, height);
        } else {
            i = 0;
            this.mGlDrawer.drawRgb(textureBuffer.getTextureId(), this.mIdentityMatrix, fArrIdentityMatrix, 0, 0, width, height);
        }
        GLES20.glFinish();
        int i2 = width * height * 4;
        ByteBuffer byteBuffer = this.mBuffer;
        if (byteBuffer == null || byteBuffer.capacity() < i2) {
            this.mBuffer = ByteBuffer.allocateDirect(i2);
        }
        this.mBuffer.clear();
        int i3 = ((width + 7) / 8) * 8;
        int i4 = i3 * height;
        int i5 = (i4 * 3) / 2;
        final ByteBuffer byteBufferPopI420Buffer = popI420Buffer(i5);
        if (byteBufferPopI420Buffer == null) {
            z = true;
            byteBufferPopI420Buffer = JniCommon.nativeAllocateByteBuffer(i5);
        }
        nativeTextureToI420(this.mBuffer, width, height, byteBufferPopI420Buffer, i3);
        GLES20.glBindFramebuffer(36160, i);
        int i6 = i3 / 2;
        int i7 = (((height + 1) / 2) * i6) + i4;
        byteBufferPopI420Buffer.position(i);
        byteBufferPopI420Buffer.limit(i4);
        ByteBuffer byteBufferSlice = byteBufferPopI420Buffer.slice();
        byteBufferPopI420Buffer.position(i4);
        byteBufferPopI420Buffer.limit(i7);
        ByteBuffer byteBufferSlice2 = byteBufferPopI420Buffer.slice();
        byteBufferPopI420Buffer.position(i7);
        byteBufferPopI420Buffer.limit(i5);
        return JavaI420Buffer.wrap(width, height, byteBufferSlice, i3, byteBufferSlice2, i6, byteBufferPopI420Buffer.slice(), i6, textureBuffer.getCaptureMs(), new Runnable() { // from class: X.0Obg
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$readPixel$0(z, byteBufferPopI420Buffer);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$readPixel$0(boolean z, ByteBuffer byteBuffer) {
        if (z) {
            JniCommon.nativeFreeByteBuffer(byteBuffer);
        } else {
            pushI420Buffer(byteBuffer);
        }
    }

    public static void RGBA2_YUV420P_I420_YU12(byte[] bArr, byte[] bArr2, int i, int i2) {
        int i3 = i * i2;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        for (int i8 = 0; i8 < i2; i8++) {
            int i9 = 0;
            while (i9 < i) {
                int i10 = i5 + 1;
                int i11 = bArr[i5] & 255;
                int i12 = i10 + 1;
                int i13 = bArr[i10] & 255;
                int i14 = i12 + 1;
                int i15 = bArr[i12] & 255;
                i5 = i14 + 1;
                int i16 = (((((i11 * 66) + (i13 * 129)) + (i15 * 25)) + 128) >> 8) + 16;
                int i17 = (((((i11 * (-38)) - (i13 * 74)) + (i15 * 112)) + 128) >> 8) + 128;
                int i18 = (((((i11 * 112) - (i13 * 94)) - (i15 * 18)) + 128) >> 8) + 128;
                int i19 = i4 + 1;
                bArr2[i4] = (byte) clamp(i16);
                if (i8 % 2 == 0 && i6 % 2 == 0) {
                    int i20 = i3 + i7;
                    bArr2[i20] = (byte) clamp(i17);
                    int i21 = i / 2;
                    bArr2[i20 + i21] = (byte) clamp(i18);
                    i7++;
                    if (i7 == i21) {
                        i3 += i;
                        i7 = 0;
                    }
                }
                i6++;
                i9++;
                i4 = i19;
            }
        }
    }
}
