package com.ss.bytertc.engine.video;

import android.opengl.EGLContext;
import com.ss.bytertc.engine.data.CameraId;
import com.ss.bytertc.engine.data.VideoBufferType;
import com.ss.bytertc.engine.data.VideoContentType;
import com.ss.bytertc.engine.data.VideoFrameData;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.data.VideoRotation;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class VideoFrameBridge implements IVideoFrame {
    public CameraId mCameraId;
    public long mNativePtr;
    public final AtomicInteger mRefCount = new AtomicInteger(1);
    public VideoFrameData mVfd;

    public static native void nativeAddRef(long j);

    public static native long nativeCreateIVideoFrame(IVideoFrame iVideoFrame, int i, int i2, int i3, int i4, int i5, int i6, int i7, ByteBuffer[] byteBufferArr, int[] iArr, ByteBuffer byteBuffer, int i8, float[] fArr, EGLContext eGLContext, int i9);

    public static native long nativeCreateVideoFrameData(int i, int i2, int i3, int i4, int i5, int i6, long j, int i7, ByteBuffer[] byteBufferArr, int[] iArr, ByteBuffer byteBuffer, ByteBuffer byteBuffer2, int i8, float[] fArr, EGLContext eGLContext);

    public static native long nativeReleaseRef(long j);

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public CameraId cameraId() {
        return this.mCameraId;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public VideoBufferType bufferType() {
        return this.mVfd.bufferType;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public VideoContentType contentType() {
        return this.mVfd.contentType;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public EGLContext eglContext() {
        return this.mVfd.eglContext;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public FovVideoFrameInfo fovTileInfo() {
        return this.mVfd.fovTileInfo;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public int height() {
        return this.mVfd.height;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public int numberOfPlanes() {
        return this.mVfd.numberOfPlanes;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public VideoPixelFormat pixelFormat() {
        return this.mVfd.pixelFormat;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public VideoRotation rotation() {
        return this.mVfd.rotation;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public ByteBuffer seiData() {
        return this.mVfd.seiData;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public int textureId() {
        return this.mVfd.textureId;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public float[] textureMatrix() {
        return this.mVfd.textureMatrix;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public long timestampUs() {
        return this.mVfd.timestampUs;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public int width() {
        return this.mVfd.width;
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public void addRef() {
        if (this.mRefCount.getAndIncrement() >= 1) {
            nativeAddRef(this.mNativePtr);
            return;
        }
        throw new ArithmeticException("addRef on an object that has already been destroyed.");
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public long releaseRef() {
        if (this.mRefCount.getAndDecrement() >= 1) {
            nativeReleaseRef(this.mNativePtr);
        }
        return this.mRefCount.get();
    }

    public static void addRefOfVideoFrame(IVideoFrame iVideoFrame) {
        iVideoFrame.addRef();
    }

    public static long releaseRefOfVideoFrame(IVideoFrame iVideoFrame) {
        return iVideoFrame.releaseRef();
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public ByteBuffer planeData(int i) {
        VideoFrameData videoFrameData = this.mVfd;
        if (i >= videoFrameData.numberOfPlanes) {
            return null;
        }
        return videoFrameData.planeData[i];
    }

    @Override // com.ss.bytertc.engine.video.IVideoFrame
    public int planeStride(int i) {
        VideoFrameData videoFrameData = this.mVfd;
        if (i >= videoFrameData.numberOfPlanes) {
            return 0;
        }
        return videoFrameData.planeStride[i];
    }

    public static ByteBuffer ensureDirectBuffer(ByteBuffer byteBuffer) {
        if (byteBuffer != null && !byteBuffer.isDirect()) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(byteBuffer.remaining());
            byteBufferAllocateDirect.position(0);
            byteBufferAllocateDirect.put(byteBuffer);
            byteBufferAllocateDirect.rewind();
            return byteBufferAllocateDirect;
        }
        return byteBuffer;
    }

    public static long ConvertJVideoFrameDataToVideoFrameData(VideoFrameData videoFrameData) {
        ByteBuffer[] byteBufferArr = new ByteBuffer[3];
        for (int i = 0; i < videoFrameData.numberOfPlanes; i++) {
            byteBufferArr[i] = ensureDirectBuffer(videoFrameData.planeData[i]);
        }
        return nativeCreateVideoFrameData(videoFrameData.bufferType.value(), videoFrameData.pixelFormat.value(), videoFrameData.contentType.value(), videoFrameData.width, videoFrameData.height, videoFrameData.rotation.value(), videoFrameData.timestampUs, videoFrameData.numberOfPlanes, byteBufferArr, videoFrameData.planeStride, ensureDirectBuffer(videoFrameData.seiData), ensureDirectBuffer(videoFrameData.roiData), videoFrameData.textureId, videoFrameData.textureMatrix, videoFrameData.eglContext);
    }

    public static long ConvertVideoFrameToIVideoFrame(IVideoFrame iVideoFrame) {
        ByteBuffer[] byteBufferArr = new ByteBuffer[3];
        int[] iArr = new int[3];
        for (int i = 0; i < iVideoFrame.numberOfPlanes(); i++) {
            byteBufferArr[i] = ensureDirectBuffer(iVideoFrame.planeData(i));
            iArr[i] = iVideoFrame.planeStride(i);
        }
        return nativeCreateIVideoFrame(iVideoFrame, iVideoFrame.bufferType().value(), iVideoFrame.pixelFormat().value(), iVideoFrame.contentType().value(), iVideoFrame.width(), iVideoFrame.height(), iVideoFrame.rotation().value(), iVideoFrame.numberOfPlanes(), byteBufferArr, iArr, ensureDirectBuffer(iVideoFrame.seiData()), iVideoFrame.textureId(), iVideoFrame.textureMatrix(), iVideoFrame.eglContext(), iVideoFrame.cameraId().value());
    }

    public VideoFrameBridge(long j, int i, int i2, int i3, int i4, int i5, int i6, long j2, int i7, ByteBuffer[] byteBufferArr, int[] iArr, ByteBuffer byteBuffer, int i8, float[] fArr, EGLContext eGLContext, FovVideoFrameInfo fovVideoFrameInfo, int i9) {
        this.mCameraId = CameraId.CAMERA_ID_FRONT;
        this.mNativePtr = j;
        VideoFrameData videoFrameData = new VideoFrameData();
        this.mVfd = videoFrameData;
        videoFrameData.bufferType = VideoBufferType.fromId(i);
        this.mVfd.pixelFormat = VideoPixelFormat.fromId(i2);
        this.mVfd.contentType = VideoContentType.fromId(i3);
        VideoFrameData videoFrameData2 = this.mVfd;
        videoFrameData2.width = i4;
        videoFrameData2.height = i5;
        videoFrameData2.rotation = VideoRotation.fromId(i6);
        VideoFrameData videoFrameData3 = this.mVfd;
        videoFrameData3.timestampUs = j2;
        videoFrameData3.numberOfPlanes = i7;
        videoFrameData3.planeData = byteBufferArr;
        videoFrameData3.planeStride = iArr;
        videoFrameData3.seiData = byteBuffer;
        videoFrameData3.textureId = i8;
        videoFrameData3.textureMatrix = fArr;
        videoFrameData3.eglContext = eGLContext;
        videoFrameData3.fovTileInfo = fovVideoFrameInfo;
        this.mCameraId = CameraId.fromId(i9);
        nativeAddRef(this.mNativePtr);
    }
}
