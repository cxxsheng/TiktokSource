package com.ss.bytertc.engine.video.converter;

import X.RunnableC643500P5t;
import android.graphics.Matrix;
import android.os.Looper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.realx.video.JavaI420Buffer;
import com.bytedance.realx.video.RendererCommon;
import com.bytedance.realx.video.TextureBufferImpl;
import com.bytedance.realx.video.VideoFrame;
import com.bytedance.realx.video.YuvConverter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.bytertc.engine.data.VideoBufferType;
import com.ss.bytertc.engine.data.VideoPixelFormat;
import com.ss.bytertc.engine.utils.ByteBufferUtils;
import com.ss.bytertc.engine.utils.LogUtil;
import com.ss.bytertc.engine.video.IVideoFrame;
import java.nio.ByteBuffer;

/* loaded from: classes8.dex */
public class WebRTCConverter {
    public static final String TAG = "WebRTCConverter";

    public static VideoFrame convertByteI420Frame2WebrtcI420Frame(IVideoFrame iVideoFrame) {
        if (iVideoFrame.bufferType() != VideoBufferType.RAW_MEMORY || iVideoFrame.pixelFormat() != VideoPixelFormat.I420) {
            return null;
        }
        iVideoFrame.addRef();
        int iWidth = iVideoFrame.width();
        int iHeight = iVideoFrame.height();
        ByteBuffer byteBufferPlaneData = iVideoFrame.planeData(0);
        ByteBuffer byteBufferPlaneData2 = iVideoFrame.planeData(1);
        ByteBuffer byteBufferPlaneData3 = iVideoFrame.planeData(2);
        try {
            return new VideoFrame(JavaI420Buffer.wrap(iWidth, iHeight, byteBufferPlaneData, iVideoFrame.planeStride(0), byteBufferPlaneData2, iVideoFrame.planeStride(1), byteBufferPlaneData3, iVideoFrame.planeStride(2), new RunnableC643500P5t(iVideoFrame)), iVideoFrame.rotation().value(), iVideoFrame.timestampUs());
        } catch (IllegalArgumentException e) {
            CatcherTrace.reportThrowable(e, "c.s.byt.eng.vi.con23.web53", "con1byti4fra7web3i4fra", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            iVideoFrame.releaseRef();
            String str = TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Frame convert failed: ");
            sb.append(e.getMessage());
            LogUtil.e(str, StringBuilderCache.release(sb));
            return null;
        }
    }

    public static VideoFrame convertByteRGBAFrame2WebrtcI420Frame(IVideoFrame iVideoFrame) {
        if (iVideoFrame.bufferType() != VideoBufferType.RAW_MEMORY || iVideoFrame.pixelFormat() != VideoPixelFormat.RGBA) {
            return null;
        }
        int iWidth = iVideoFrame.width();
        int iHeight = iVideoFrame.height();
        int iPlaneStride = iVideoFrame.planeStride(0);
        int i = ((iWidth + 63) / 64) * 64;
        int i2 = (((iWidth >> 1) + 63) / 64) * 64;
        ByteBuffer byteBufferPlaneData = iVideoFrame.planeData(0);
        if (byteBufferPlaneData == null) {
            return null;
        }
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(i * iHeight);
        int i3 = ((iHeight + 1) >> 1) * i2;
        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(i3);
        ByteBuffer byteBufferAllocateDirect3 = ByteBuffer.allocateDirect(i3);
        ByteBufferUtils.nativeRGBAToI420(byteBufferPlaneData, iPlaneStride, byteBufferAllocateDirect, i, byteBufferAllocateDirect2, i2, byteBufferAllocateDirect3, i2, iWidth, iHeight);
        return new VideoFrame(JavaI420Buffer.wrap(iWidth, iHeight, byteBufferAllocateDirect, i, byteBufferAllocateDirect2, i2, byteBufferAllocateDirect3, i2, new RunnableC643500P5t(iVideoFrame)), iVideoFrame.rotation().value(), iVideoFrame.timestampUs());
    }

    public static VideoFrame convertByteTexFrame2WebrtcTexFrame(IVideoFrame iVideoFrame, Looper looper) {
        VideoFrame.TextureBuffer.Type type;
        if (iVideoFrame.bufferType() != VideoBufferType.GL_TEXTURE || looper == null) {
            return null;
        }
        Matrix matrixConvertMatrixToAndroidGraphicsMatrix = RendererCommon.convertMatrixToAndroidGraphicsMatrix(iVideoFrame.textureMatrix());
        if (iVideoFrame.pixelFormat() == VideoPixelFormat.TEXTURE_2D) {
            type = VideoFrame.TextureBuffer.Type.RGB;
        } else {
            type = VideoFrame.TextureBuffer.Type.OES;
        }
        iVideoFrame.addRef();
        int iWidth = iVideoFrame.width();
        int iHeight = iVideoFrame.height();
        int iTextureId = iVideoFrame.textureId();
        TransmitHandler transmitHandler = new TransmitHandler(looper);
        QmiHandler.setName2(transmitHandler, "WebRTCConverter_convertByteTexFrame2WebrtcTexFrame");
        return new VideoFrame(new TextureBufferImpl(iWidth, iHeight, type, iTextureId, matrixConvertMatrixToAndroidGraphicsMatrix, transmitHandler, new YuvConverter(), new RunnableC643500P5t(iVideoFrame)), iVideoFrame.rotation().value(), iVideoFrame.timestampUs());
    }
}
