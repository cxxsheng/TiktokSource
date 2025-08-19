package com.ss.avframework.livestreamv2;

import android.graphics.Matrix;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.buffer.JavaI420Buffer;
import com.ss.avframework.buffer.RoiInfo;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.MatrixUtil;
import java.nio.ByteBuffer;
import javax.microedition.khronos.egl.EGL;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLContext;

/* loaded from: classes8.dex */
public class TextureFrameAvailableSink extends VideoSink {
    public EGLContext mEGLContext11;
    public ByteBuffer mExtraBuffer;
    public ByteBuffer mJavaI420ByteBuffer;
    public ILiveStream.ITextureFrameAvailableListener mListener;

    @Override // com.ss.avframework.engine.VideoSink
    public void OnDiscardedFrame() {
    }

    public ILiveStream.ITextureFrameAvailableListener getListener() {
        return this.mListener;
    }

    public void setListener(ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener) {
        this.mListener = iTextureFrameAvailableListener;
    }

    private ByteBuffer getFacePointsData(VideoFrame videoFrame) {
        RoiInfo rOIInfo = videoFrame.getBuffer().getROIInfo();
        if (rOIInfo != null) {
            rOIInfo.lockFacePointsData();
            ByteBuffer facePointsData = rOIInfo.getFacePointsData();
            rOIInfo.unlockFacePointsData();
            return facePointsData;
        }
        return null;
    }

    private ByteBuffer parseExtraData(VideoFrame videoFrame) {
        int parcel;
        VideoFrame.IExtraData extraData = videoFrame.getExtraData();
        if (extraData != null && (extraData.getExtraDataFlag() & 1) > 0) {
            ByteBuffer byteBuffer = this.mExtraBuffer;
            if (byteBuffer == null) {
                ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(extraData.peekParcelSize());
                this.mExtraBuffer = byteBufferAllocateDirect;
                parcel = extraData.readParcel(byteBufferAllocateDirect);
            } else {
                parcel = extraData.readParcel(byteBuffer);
                if (parcel < 0) {
                    int iPeekParcelSize = extraData.peekParcelSize();
                    if (this.mExtraBuffer.capacity() > iPeekParcelSize) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Read parcel error. extraBuffer ");
                        sb.append(iPeekParcelSize);
                        sb.append(" VS ");
                        sb.append(this.mExtraBuffer.capacity());
                        AVLog.ioe("TextureFrameAvailableSink", StringBuilderCache.release(sb));
                        return null;
                    }
                    ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(iPeekParcelSize);
                    this.mExtraBuffer = byteBufferAllocateDirect2;
                    parcel = extraData.readParcel(byteBufferAllocateDirect2);
                }
            }
            if (parcel > 0) {
                this.mExtraBuffer.position(0);
                this.mExtraBuffer.limit(parcel);
                return this.mExtraBuffer.slice();
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.avframework.engine.VideoSink
    public void onFrame(VideoFrame videoFrame) {
        boolean z;
        ILiveStream.ITextureFrameAvailableListener iTextureFrameAvailableListener = this.mListener;
        if (iTextureFrameAvailableListener != null && videoFrame != null) {
            if (this.mEGLContext11 == null) {
                EGL egl = EGLContext.getEGL();
                if (egl instanceof EGL10) {
                    this.mEGLContext11 = ((EGL10) egl).eglGetCurrentContext();
                }
            }
            int rotatedWidth = videoFrame.getRotatedWidth();
            int rotatedHeight = videoFrame.getRotatedHeight();
            if (videoFrame.getBuffer() instanceof VideoFrame.TextureBuffer) {
                VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) videoFrame.getBuffer();
                Matrix transformMatrix = textureBuffer.getTransformMatrix();
                if (videoFrame.getRotation() != 0) {
                    Matrix matrixObtainMatrix = MatrixUtil.obtainMatrix(false);
                    matrixObtainMatrix.reset();
                    matrixObtainMatrix.preTranslate(0.5f, 0.5f);
                    matrixObtainMatrix.preRotate(-videoFrame.getRotation());
                    matrixObtainMatrix.preTranslate(-0.5f, -0.5f);
                    if (transformMatrix != null) {
                        matrixObtainMatrix.preConcat(transformMatrix);
                    }
                    transformMatrix = matrixObtainMatrix;
                }
                EGLContext eGLContext = this.mEGLContext11;
                int textureId = textureBuffer.getTextureId();
                if (textureBuffer.getType() == VideoFrame.TextureBuffer.Type.OES) {
                    z = true;
                } else {
                    z = false;
                }
                iTextureFrameAvailableListener.onTextureFrameAvailable(eGLContext, textureId, z, rotatedWidth, rotatedHeight, videoFrame.getTimestampNs(), RendererCommon.convertMatrixFromAndroidGraphicsMatrix(transformMatrix), parseExtraData(videoFrame), getFacePointsData(videoFrame));
                return;
            }
            if (videoFrame.getBuffer() instanceof JavaI420Buffer) {
                if (!(iTextureFrameAvailableListener instanceof LiveCore.ILiveCoreVideoFrameAvailableListener)) {
                    return;
                }
                JavaI420Buffer javaI420Buffer = (JavaI420Buffer) videoFrame.getBuffer();
                ByteBuffer byteBuffer = this.mJavaI420ByteBuffer;
                if (byteBuffer == null || byteBuffer.capacity() < ((rotatedHeight * rotatedWidth) * 3) / 2) {
                    this.mJavaI420ByteBuffer = ByteBuffer.allocateDirect(((rotatedHeight * rotatedWidth) * 3) / 2);
                }
                this.mJavaI420ByteBuffer.position(0);
                int i = rotatedHeight * rotatedWidth;
                this.mJavaI420ByteBuffer.limit(i);
                this.mJavaI420ByteBuffer.put(javaI420Buffer.getDataY());
                this.mJavaI420ByteBuffer.position(i);
                int i2 = (i * 5) / 4;
                this.mJavaI420ByteBuffer.limit(i2);
                this.mJavaI420ByteBuffer.put(javaI420Buffer.getDataU());
                this.mJavaI420ByteBuffer.position(i2);
                this.mJavaI420ByteBuffer.limit((i * 3) / 2);
                this.mJavaI420ByteBuffer.put(javaI420Buffer.getDataV());
                this.mJavaI420ByteBuffer.rewind();
                ByteBuffer byteBuffer2 = this.mJavaI420ByteBuffer;
                byteBuffer2.limit(byteBuffer2.capacity());
                ((LiveCore.ILiveCoreVideoFrameAvailableListener) iTextureFrameAvailableListener).onI420FrameAvailable(this.mJavaI420ByteBuffer, rotatedWidth, rotatedHeight, videoFrame.getTimestampNs(), parseExtraData(videoFrame), getFacePointsData(videoFrame));
                return;
            }
            AVLog.e("TextureFrameAvailableSink", "Unsupport format");
        }
    }
}
