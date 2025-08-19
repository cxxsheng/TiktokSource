package com.ss.avframework.buffer;

import android.util.AndroidRuntimeException;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.opengl.GlobalGLConverter;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.JniCommon;
import com.ss.avframework.utils.TimeUtils;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.Map;

/* loaded from: classes8.dex */
public class JavaI420Buffer implements VideoFrame.I420Buffer {
    public final ByteBuffer dataU;
    public final ByteBuffer dataV;
    public final ByteBuffer dataY;
    public final int height;
    public Map<String, Object> mCameraInfo;
    public RoiInfo mROIInfo;
    public final Runnable releaseCallback;
    public final int strideU;
    public final int strideV;
    public final int strideY;
    public int texture;
    public ByteBuffer textureInfo;
    public final int width;
    public final Object refCountLock = new Object();
    public int mColorRange = 0;
    public long captureMs = TimeUtils.currentTimeMs();
    public int refCount = 1;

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

    public int getColorRange() {
        return this.mColorRange;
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
    public void retain() {
        synchronized (this.refCountLock) {
            this.refCount++;
        }
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public void release() {
        synchronized (this.refCountLock) {
            int i = this.refCount - 1;
            this.refCount = i;
            if (i == 0) {
                if (this.texture > 0) {
                    GlobalGLConverter.converter().unLockTexture(this.texture);
                }
                Runnable runnable = this.releaseCallback;
                if (runnable != null) {
                    runnable.run();
                }
            }
        }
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
                return this.textureInfo;
            }
            throw new AndroidRuntimeException("BUG! why so big??@");
        }
        throw new AndroidRuntimeException("BUG! getTextureInfo 0 ??@");
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public void setCameraInfo(Map<String, Object> map) {
        this.mCameraInfo = map;
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public void updateCaptureMs(long j) {
        this.captureMs = j;
    }

    public void setColorRange(int i) {
        if (i == 0 || i == 1) {
            this.mColorRange = i;
        }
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

    public static JavaI420Buffer allocate(int i, int i2) {
        return allocate(i, i2, null);
    }

    public static JavaI420Buffer allocate(int i, int i2, final Runnable runnable) {
        int i3 = (i + 1) / 2;
        int i4 = i * i2;
        int i5 = i3 * ((i2 + 1) / 2);
        int i6 = i4 + i5;
        final ByteBuffer byteBufferNativeAllocateByteBuffer = JniCommon.nativeAllocateByteBuffer((i3 * 2 * r1) + i4);
        byteBufferNativeAllocateByteBuffer.position(0);
        byteBufferNativeAllocateByteBuffer.limit(i4);
        ByteBuffer byteBufferSlice = byteBufferNativeAllocateByteBuffer.slice();
        byteBufferNativeAllocateByteBuffer.position(i4);
        byteBufferNativeAllocateByteBuffer.limit(i6);
        ByteBuffer byteBufferSlice2 = byteBufferNativeAllocateByteBuffer.slice();
        byteBufferNativeAllocateByteBuffer.position(i6);
        byteBufferNativeAllocateByteBuffer.limit(i6 + i5);
        return new JavaI420Buffer(i, i2, byteBufferSlice, i, byteBufferSlice2, i3, byteBufferNativeAllocateByteBuffer.slice(), i3, new Runnable() { // from class: com.ss.avframework.buffer.JavaI420Buffer.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                JniCommon.nativeFreeByteBuffer(byteBufferNativeAllocateByteBuffer);
                Runnable runnable2 = runnable;
                if (runnable2 != null) {
                    runnable2.run();
                }
            }
        });
    }

    @Override // com.ss.avframework.buffer.VideoFrame.Buffer
    public VideoFrame.Buffer cropAndScale(int i, int i2, int i3, int i4, int i5, int i6) {
        return VideoFrame.cropAndScaleI420(this, i, i2, i3, i4, i5, i6);
    }

    public JavaI420Buffer(int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i4, ByteBuffer byteBuffer3, int i5, Runnable runnable) {
        this.width = i;
        this.height = i2;
        this.dataY = byteBuffer;
        this.dataU = byteBuffer2;
        this.dataV = byteBuffer3;
        this.strideY = i3;
        this.strideU = i4;
        this.strideV = i5;
        this.releaseCallback = runnable;
    }

    public static JavaI420Buffer wrap(int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i4, ByteBuffer byteBuffer3, int i5, Runnable runnable) {
        if (byteBuffer != null && byteBuffer2 != null && byteBuffer3 != null) {
            if (byteBuffer.isDirect() && byteBuffer2.isDirect() && byteBuffer3.isDirect()) {
                ByteBuffer byteBufferSlice = byteBuffer.slice();
                ByteBuffer byteBufferSlice2 = byteBuffer2.slice();
                ByteBuffer byteBufferSlice3 = byteBuffer3.slice();
                int i6 = (i2 + 1) / 2;
                int i7 = i3 * i2;
                int i8 = i4 * i6;
                int i9 = i6 * i5;
                if (byteBufferSlice.capacity() >= i7) {
                    if (byteBufferSlice2.capacity() >= i8) {
                        if (byteBufferSlice3.capacity() >= i9) {
                            return new JavaI420Buffer(i, i2, byteBufferSlice, i3, byteBufferSlice2, i4, byteBufferSlice3, i5, runnable);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("V-buffer must be at least ");
                        sb.append(i9);
                        sb.append(" bytes.");
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("U-buffer must be at least ");
                    sb2.append(i8);
                    sb2.append(" bytes.");
                    throw new IllegalArgumentException(StringBuilderCache.release(sb2));
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Y-buffer must be at least ");
                sb3.append(i7);
                sb3.append(" bytes.");
                throw new IllegalArgumentException(StringBuilderCache.release(sb3));
            }
            throw new IllegalArgumentException("Data buffers must be direct byte buffers.");
        }
        throw new IllegalArgumentException("Data buffers cannot be null.");
    }

    public static JavaI420Buffer wrap(int i, int i2, ByteBuffer byteBuffer, int i3, ByteBuffer byteBuffer2, int i4, ByteBuffer byteBuffer3, int i5, long j, Runnable runnable) {
        JavaI420Buffer javaI420BufferWrap = wrap(i, i2, byteBuffer, i3, byteBuffer2, i4, byteBuffer3, i5, runnable);
        javaI420BufferWrap.captureMs = j;
        return javaI420BufferWrap;
    }
}
