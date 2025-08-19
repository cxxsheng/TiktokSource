package com.ss.avframework.buffer;

import android.graphics.Matrix;
import android.util.AndroidRuntimeException;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.TimeUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;

/* loaded from: classes8.dex */
public class TextureBufferImpl implements VideoFrame.TextureBuffer {
    public long captureMs;
    public VideoFrame.IExtraData extData;
    public final int height;
    public final int id;
    public Map<String, Object> mCameraInfo;
    public RoiInfo mROIInfo;
    public ToI420Interface mToI420Interface;
    public int refCount;
    public final Object refCountLock;
    public final Runnable releaseCallback;
    public final SurfaceTextureHelper surfaceTextureHelper;
    public final Matrix transformMatrix;
    public final VideoFrame.TextureBuffer.Type type;
    public final int width;

    public interface ToI420Interface {
        VideoFrame.I420Buffer toI420(VideoFrame.TextureBuffer textureBuffer);
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public boolean isTexture() {
        return true;
    }

    public void recycle() {
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public Map<String, Object> getCameraInfo() {
        return this.mCameraInfo;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public long getCaptureMs() {
        return this.captureMs;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public VideoFrame.IExtraData getExtData() {
        return this.extData;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public int getHeight() {
        return this.height;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public RoiInfo getROIInfo() {
        return this.mROIInfo;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.TextureBuffer
    public int getTextureId() {
        return this.id;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.TextureBuffer
    public Matrix getTransformMatrix() {
        return this.transformMatrix;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.TextureBuffer
    public VideoFrame.TextureBuffer.Type getType() {
        return this.type;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public int getWidth() {
        return this.width;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public void retain() {
        synchronized (this.refCountLock) {
            this.refCount++;
        }
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        SurfaceTextureHelper surfaceTextureHelper = this.surfaceTextureHelper;
        if (surfaceTextureHelper != null) {
            return surfaceTextureHelper.textureToYuv(this);
        }
        ToI420Interface toI420Interface = this.mToI420Interface;
        if (toI420Interface != null) {
            return toI420Interface.toI420(this);
        }
        throw new AndroidRuntimeException("BUG, Fixed me");
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public void release() {
        synchronized (this.refCountLock) {
            int i = this.refCount - 1;
            this.refCount = i;
            if (i <= 0) {
                Runnable runnable = this.releaseCallback;
                if (runnable != null) {
                    runnable.run();
                } else {
                    recycle();
                }
                RoiInfo roiInfo = this.mROIInfo;
                if (roiInfo != null) {
                    roiInfo.release();
                    this.mROIInfo = null;
                }
            }
        }
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public ByteBuffer getTextureInfo() {
        int i;
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(100).order(ByteOrder.nativeOrder());
        byteBufferOrder.putInt(getTextureId());
        int i2 = 0;
        if (getType() == VideoFrame.TextureBuffer.Type.OES) {
            i = 0;
        } else {
            i = 1;
        }
        byteBufferOrder.putInt(i);
        float[] fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(getTransformMatrix());
        if (fArrConvertMatrixFromAndroidGraphicsMatrix == null) {
            fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.identityMatrix();
        }
        do {
            byteBufferOrder.putFloat(fArrConvertMatrixFromAndroidGraphicsMatrix[i2]);
            i2++;
        } while (i2 < 16);
        byteBufferOrder.flip();
        return byteBufferOrder;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public void setCameraInfo(Map<String, Object> map) {
        this.mCameraInfo = map;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public void updateCaptureMs(long j) {
        this.captureMs = j;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public void setROIInfo(RoiInfo roiInfo) {
        RoiInfo roiInfo2 = this.mROIInfo;
        if (roiInfo2 != roiInfo) {
            if (roiInfo2 != null) {
                roiInfo2.release();
            }
            this.mROIInfo = roiInfo;
        }
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int i, int i2, int i3, int i4, int i5, int i6) {
        retain();
        Matrix matrix = new Matrix(this.transformMatrix);
        matrix.preTranslate(i / this.width, i2 / this.height);
        matrix.preScale(i3 / this.width, i4 / this.height);
        TextureBufferImpl textureBufferImpl = new TextureBufferImpl(i5, i6, this.type, this.id, matrix, this.surfaceTextureHelper, new Runnable() { // from class: com.ss.avframework.buffer.TextureBufferImpl.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                TextureBufferImpl.this.release();
            }
        });
        textureBufferImpl.mToI420Interface = this.mToI420Interface;
        textureBufferImpl.setROIInfo(this.mROIInfo);
        this.mROIInfo = null;
        textureBufferImpl.captureMs = this.captureMs;
        textureBufferImpl.mCameraInfo = this.mCameraInfo;
        return textureBufferImpl;
    }

    public TextureBufferImpl(int i, int i2, VideoFrame.TextureBuffer.Type type, int i3, Matrix matrix, SurfaceTextureHelper surfaceTextureHelper, Runnable runnable) {
        this(i, i2, type, i3, matrix, null, surfaceTextureHelper, runnable, null);
    }

    public TextureBufferImpl(int i, int i2, VideoFrame.TextureBuffer.Type type, int i3, Matrix matrix, ToI420Interface toI420Interface, Runnable runnable) {
        this(i, i2, type, i3, matrix, toI420Interface, null, runnable, null);
    }

    public TextureBufferImpl(int i, int i2, VideoFrame.TextureBuffer.Type type, int i3, Matrix matrix, SurfaceTextureHelper surfaceTextureHelper, Runnable runnable, VideoFrame.IExtraData iExtraData) {
        this(i, i2, type, i3, matrix, null, surfaceTextureHelper, runnable, iExtraData);
    }

    public TextureBufferImpl(int i, int i2, VideoFrame.TextureBuffer.Type type, int i3, Matrix matrix, ToI420Interface toI420Interface, Runnable runnable, VideoFrame.IExtraData iExtraData) {
        this(i, i2, type, i3, matrix, toI420Interface, null, runnable, iExtraData);
    }

    public TextureBufferImpl(int i, int i2, VideoFrame.TextureBuffer.Type type, int i3, Matrix matrix, ToI420Interface toI420Interface, SurfaceTextureHelper surfaceTextureHelper, Runnable runnable, VideoFrame.IExtraData iExtraData) {
        this.refCountLock = new Object();
        this.width = i;
        this.height = i2;
        this.type = type;
        this.id = i3;
        this.transformMatrix = matrix;
        this.surfaceTextureHelper = surfaceTextureHelper;
        this.releaseCallback = runnable;
        this.mToI420Interface = toI420Interface;
        this.extData = iExtraData;
        this.captureMs = TimeUtils.currentTimeMs();
        this.refCount = 1;
    }
}
