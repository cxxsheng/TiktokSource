package com.ss.avframework.buffer;

import android.graphics.Matrix;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.nio.ByteBuffer;
import java.util.Map;

/* loaded from: classes8.dex */
public class VideoFrame {
    public final Buffer buffer;
    public final int rotation;
    public long timestampNs;

    public interface Buffer {
        Buffer cropAndScale(int i, int i2, int i3, int i4, int i5, int i6);

        Map<String, Object> getCameraInfo();

        long getCaptureMs();

        IExtraData getExtData();

        int getHeight();

        RoiInfo getROIInfo();

        ByteBuffer getTextureInfo();

        int getWidth();

        boolean isTexture();

        void release();

        void retain();

        void setCameraInfo(Map<String, Object> map);

        void setROIInfo(RoiInfo roiInfo);

        I420Buffer toI420();

        void updateCaptureMs(long j);
    }

    public interface I420Buffer extends Buffer {
        ByteBuffer getDataU();

        ByteBuffer getDataV();

        ByteBuffer getDataY();

        int getStrideU();

        int getStrideV();

        int getStrideY();
    }

    public interface IExtraData {
        long getExtraDataFlag();

        int peekParcelSize();

        int readParcel(ByteBuffer byteBuffer);

        void releaseExtraData(Object obj);
    }

    public interface TextureBuffer extends Buffer {
        int getTextureId();

        Matrix getTransformMatrix();

        Type getType();

        public enum Type {
            OES(36197),
            RGB(3553);

            public final int glTarget;

            public int getGlTarget() {
                return this.glTarget;
            }

            Type(int i) {
                this.glTarget = i;
            }
        }
    }

    public static native void nativeCropAndScaleI420(ByteBuffer byteBuffer, int i, ByteBuffer byteBuffer2, int i2, ByteBuffer byteBuffer3, int i3, int i4, int i5, int i6, int i7, ByteBuffer byteBuffer4, int i8, ByteBuffer byteBuffer5, int i9, ByteBuffer byteBuffer6, int i10, int i11, int i12);

    public Buffer getBuffer() {
        return this.buffer;
    }

    public int getRotation() {
        return this.rotation;
    }

    public long getTimestampNs() {
        return this.timestampNs;
    }

    public IExtraData getExtraData() {
        return this.buffer.getExtData();
    }

    public boolean isTexture() {
        return this.buffer instanceof TextureBuffer;
    }

    public void release() {
        this.buffer.release();
    }

    public void retain() {
        this.buffer.retain();
    }

    public int getRotatedHeight() {
        if (this.rotation % 180 == 0) {
            return this.buffer.getHeight();
        }
        return this.buffer.getWidth();
    }

    public int getRotatedWidth() {
        if (this.rotation % 180 == 0) {
            return this.buffer.getWidth();
        }
        return this.buffer.getHeight();
    }

    public void setTimestampNs(long j) {
        this.timestampNs = j;
    }

    public VideoFrame(Buffer buffer, int i, long j) {
        if (buffer != null) {
            if (i % 90 == 0) {
                this.buffer = buffer;
                this.rotation = i;
                this.timestampNs = j;
                return;
            }
            throw new IllegalArgumentException("rotation must be a multiple of 90");
        }
        throw new IllegalArgumentException("buffer not allowed to be null");
    }

    public static Buffer cropAndScaleI420(final I420Buffer i420Buffer, int i, int i2, int i3, int i4, int i5, int i6) {
        if (i3 == i5 && i4 == i6 && i == 0 && i2 == 0) {
            ByteBuffer dataY = i420Buffer.getDataY();
            ByteBuffer dataU = i420Buffer.getDataU();
            ByteBuffer dataV = i420Buffer.getDataV();
            i420Buffer.getStrideY();
            dataY.position(0);
            i420Buffer.getStrideU();
            dataU.position(0);
            dataV.position(0 + (0 * i420Buffer.getStrideV()));
            i420Buffer.retain();
            JavaI420Buffer javaI420BufferWrap = JavaI420Buffer.wrap(i420Buffer.getWidth(), i420Buffer.getHeight(), dataY.slice(), i420Buffer.getStrideY(), dataU.slice(), i420Buffer.getStrideU(), dataV.slice(), i420Buffer.getStrideV(), i420Buffer.getCaptureMs(), new Runnable() { // from class: com.ss.avframework.buffer.VideoFrame.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    i420Buffer.release();
                }
            });
            if (i420Buffer instanceof JavaI420Buffer) {
                javaI420BufferWrap.setColorRange(((JavaI420Buffer) i420Buffer).getColorRange());
            }
            return javaI420BufferWrap;
        }
        JavaI420Buffer javaI420BufferAllocate = JavaI420Buffer.allocate(i5, i6);
        nativeCropAndScaleI420(i420Buffer.getDataY(), i420Buffer.getStrideY(), i420Buffer.getDataU(), i420Buffer.getStrideU(), i420Buffer.getDataV(), i420Buffer.getStrideV(), i, i2, i3, i4, javaI420BufferAllocate.getDataY(), javaI420BufferAllocate.getStrideY(), javaI420BufferAllocate.getDataU(), javaI420BufferAllocate.getStrideU(), javaI420BufferAllocate.getDataV(), javaI420BufferAllocate.getStrideV(), i5, i6);
        javaI420BufferAllocate.updateCaptureMs(i420Buffer.getCaptureMs());
        if (i420Buffer instanceof JavaI420Buffer) {
            javaI420BufferAllocate.setColorRange(((JavaI420Buffer) i420Buffer).getColorRange());
        }
        return javaI420BufferAllocate;
    }
}
