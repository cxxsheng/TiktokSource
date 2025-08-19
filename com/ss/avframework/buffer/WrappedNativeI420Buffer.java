package com.ss.avframework.buffer;

import android.util.AndroidRuntimeException;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.opengl.GlobalGLConverter;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.JniCommon;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;

/* loaded from: classes8.dex */
public class WrappedNativeI420Buffer implements VideoFrame.I420Buffer {
    public long captureMs;
    public final ByteBuffer dataU;
    public final ByteBuffer dataV;
    public final ByteBuffer dataY;
    public final int height;
    public Map<String, Object> mCameraInfo;
    public RoiInfo mROIInfo;
    public final long nativeBuffer;
    public final int strideU;
    public final int strideV;
    public final int strideY;
    public int texture;
    public ByteBuffer textureInfo;
    public final int width;

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public VideoFrame.IExtraData getExtData() {
        return null;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public boolean isTexture() {
        return false;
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
    public int getHeight() {
        return this.height;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public RoiInfo getROIInfo() {
        return this.mROIInfo;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.I420Buffer
    public int getStrideU() {
        return this.strideU;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.I420Buffer
    public int getStrideV() {
        return this.strideV;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.I420Buffer
    public int getStrideY() {
        return this.strideY;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public int getWidth() {
        return this.width;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public VideoFrame.I420Buffer toI420() {
        retain();
        return this;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.I420Buffer
    public ByteBuffer getDataU() {
        return this.dataU.slice();
    }

    @Override // com.ss.avframework.buffer.VideoFrame.I420Buffer
    public ByteBuffer getDataV() {
        return this.dataV.slice();
    }

    @Override // com.ss.avframework.buffer.VideoFrame.I420Buffer
    public ByteBuffer getDataY() {
        return this.dataY.slice();
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public void release() {
        JniCommon.nativeReleaseRef(this.nativeBuffer);
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public void retain() {
        JniCommon.nativeAddRef(this.nativeBuffer);
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public ByteBuffer getTextureInfo() {
        if (this.texture == 0) {
            int iConvertAndLockTexture = GlobalGLConverter.converter().convertAndLockTexture(this.dataY, this.dataU, this.dataV, 0, getWidth(), getHeight());
            this.texture = iConvertAndLockTexture;
            if (iConvertAndLockTexture <= 100) {
                ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(100).order(ByteOrder.nativeOrder());
                this.textureInfo = byteBufferOrder;
                byteBufferOrder.putInt(this.texture);
                this.textureInfo.putInt(1);
                float[] fArrIdentityMatrix = RendererCommon.identityMatrix();
                int i = 0;
                do {
                    this.textureInfo.putFloat(fArrIdentityMatrix[i]);
                    i++;
                } while (i < 16);
                this.textureInfo.flip();
            } else {
                throw new AndroidRuntimeException("BUG! why so big??@");
            }
        }
        return this.textureInfo;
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
        return VideoFrame.cropAndScaleI420(this, i, i2, i3, i4, i5, i6);
    }

    public WrappedNativeI420Buffer(int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i4, ByteBuffer byteBuffer3, int i5, long j) {
        this.width = i;
        this.height = i2;
        this.dataY = byteBuffer;
        this.strideY = i3;
        this.dataU = byteBuffer2;
        this.strideU = i4;
        this.dataV = byteBuffer3;
        this.strideV = i5;
        this.nativeBuffer = j;
        retain();
    }
}
