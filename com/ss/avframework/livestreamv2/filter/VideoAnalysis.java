package com.ss.avframework.livestreamv2.filter;

import android.opengl.GLES20;
import com.ss.avframework.buffer.GlTextureFrameBuffer;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.opengl.GlRenderDrawer;
import com.ss.avframework.opengl.GlUtil;
import com.ss.avframework.opengl.RendererCommon;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;

/* loaded from: classes8.dex */
public class VideoAnalysis {
    public int mAnalysisCycle = -1;
    public GlRenderDrawer mDrawer;
    public GlTextureFrameBuffer mFrameBuffer;
    public long mLastTime;
    public long mNativeVideoAnalysis;
    public int mSitiMaxFrameArea;
    public VideoAnalysisCallback mVideoAnalysisCallback;

    private native long nativeGetObject();

    private native void nativeReleaseObject(long j);

    private native void nativeVideoProcessAsync(long j, ByteBuffer byteBuffer, int i, int i2);

    public native void nativeCleanup();

    public native void nativeInitCallback(VideoAnalysis videoAnalysis);

    public class TimeMonitor {
        public long startTime;

        public void record() {
            System.nanoTime();
        }

        public void start() {
            this.startTime = System.nanoTime();
        }

        public TimeMonitor() {
        }
    }

    public void init() {
        this.mNativeVideoAnalysis = nativeGetObject();
        nativeInitCallback(this);
    }

    public void release() {
        long j = this.mNativeVideoAnalysis;
        if (j != 0) {
            nativeReleaseObject(j);
            this.mNativeVideoAnalysis = 0L;
        }
        nativeCleanup();
    }

    public void setSitiFrameCycle(int i) {
        this.mAnalysisCycle = i;
    }

    public void setSitiMaxFrameArea(int i) {
        this.mSitiMaxFrameArea = i;
    }

    public void setVideoAnalysisObserver(VideoAnalysisCallback videoAnalysisCallback) {
        this.mVideoAnalysisCallback = videoAnalysisCallback;
    }

    public void onVideoSiResult(float f) {
        VideoAnalysisCallback videoAnalysisCallback = this.mVideoAnalysisCallback;
        if (videoAnalysisCallback != null) {
            videoAnalysisCallback.onVideoSiResult(f);
        }
    }

    public void onVideoTiResult(float f) {
        VideoAnalysisCallback videoAnalysisCallback = this.mVideoAnalysisCallback;
        if (videoAnalysisCallback != null) {
            videoAnalysisCallback.onVideoTiResult(f);
        }
    }

    public void videoProcessAsync(VideoFrame videoFrame) {
        if (this.mAnalysisCycle < 0) {
            return;
        }
        if (this.mLastTime == 0) {
            this.mLastTime = System.currentTimeMillis();
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.mLastTime < this.mAnalysisCycle * 1000) {
            return;
        }
        this.mLastTime = jCurrentTimeMillis;
        VideoFrame.Buffer buffer = videoFrame.getBuffer();
        int width = buffer.getWidth();
        int height = buffer.getHeight();
        int i = width * height;
        if (i <= this.mSitiMaxFrameArea && (buffer instanceof VideoFrame.TextureBuffer)) {
            VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) buffer;
            float[] fArrConvertMatrixFromAndroidGraphicsMatrix = RendererCommon.convertMatrixFromAndroidGraphicsMatrix(textureBuffer.getTransformMatrix());
            if (textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES) {
                int textureId = textureBuffer.getTextureId();
                int[] iArr = new int[1];
                GLES20.glGetIntegerv(36006, IntBuffer.wrap(iArr));
                if (this.mFrameBuffer == null) {
                    GlTextureFrameBuffer glTextureFrameBuffer = new GlTextureFrameBuffer(6408);
                    this.mFrameBuffer = glTextureFrameBuffer;
                    GLES20.glBindTexture(3553, glTextureFrameBuffer.getTextureId());
                    GLES20.glTexParameterf(3553, 10241, GlUtil.getFilterType(9728));
                    GLES20.glTexParameterf(3553, 10240, GlUtil.getFilterType(9729));
                    GLES20.glTexParameterf(3553, 10242, 33071.0f);
                    GLES20.glTexParameterf(3553, 10243, 33071.0f);
                    GLES20.glBindTexture(3553, 0);
                }
                if (width != this.mFrameBuffer.getWidth() || height != this.mFrameBuffer.getHeight()) {
                    this.mFrameBuffer.setSize(width, height);
                }
                if (this.mDrawer == null) {
                    this.mDrawer = new GlRenderDrawer();
                }
                GLES20.glBindFramebuffer(36160, this.mFrameBuffer.getFrameBufferId());
                this.mDrawer.drawOes(textureId, null, fArrConvertMatrixFromAndroidGraphicsMatrix, 0, 0, width, height);
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i * 4);
                byteBufferAllocateDirect.clear();
                GLES20.glReadPixels(0, 0, width, height, 6408, 5121, byteBufferAllocateDirect);
                GLES20.glBindFramebuffer(36160, iArr[0]);
                long j = this.mNativeVideoAnalysis;
                if (j != 0) {
                    nativeVideoProcessAsync(j, byteBufferAllocateDirect, width, height);
                    return;
                }
                return;
            }
            if (textureBuffer.getType() != VideoFrame.TextureBuffer.Type.RGB) {
                return;
            }
            ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(i * 4);
            int textureId2 = textureBuffer.getTextureId();
            int[] iArr2 = new int[1];
            GLES20.glGetIntegerv(36006, IntBuffer.wrap(iArr2));
            int[] iArr3 = new int[1];
            GLES20.glGenFramebuffers(1, iArr3, 0);
            GLES20.glBindFramebuffer(36160, iArr3[0]);
            GLES20.glFramebufferTexture2D(36160, 36064, 3553, textureId2, 0);
            GLES20.glReadPixels(0, 0, width, height, 6408, 5121, byteBufferAllocateDirect2);
            GLES20.glBindFramebuffer(36160, iArr2[0]);
            GLES20.glDeleteFramebuffers(1, iArr3, 0);
            long j2 = this.mNativeVideoAnalysis;
            if (j2 == 0) {
                return;
            }
            nativeVideoProcessAsync(j2, byteBufferAllocateDirect2, width, height);
        }
    }
}
