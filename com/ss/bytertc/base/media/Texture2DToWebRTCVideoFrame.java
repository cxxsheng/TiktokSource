package com.ss.bytertc.base.media;

import android.graphics.Matrix;
import android.os.Handler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.realx.base.ThreadUtils;
import com.bytedance.realx.video.TextureBufferImpl;
import com.bytedance.realx.video.VideoFrame;
import com.bytedance.realx.video.YuvConverter;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes30.dex */
public class Texture2DToWebRTCVideoFrame {
    public Handler mHandler;
    public Matrix mMat;
    public boolean needPendingRelease;
    public YuvConverter yuvConverter = new YuvConverter();
    public boolean isReleased = false;
    public boolean isFrameInUse = false;

    public boolean isFameInUse() {
        return this.isFrameInUse;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$release$1() {
        this.yuvConverter.release();
        ThreadMethodProxy.quit(this.mHandler.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$releaseFrame$0() {
        this.yuvConverter.release();
        ThreadMethodProxy.quit(this.mHandler.getLooper());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void releaseFrame() {
        this.isFrameInUse = false;
        if (this.needPendingRelease && !this.isReleased) {
            this.isReleased = true;
            ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: X.0wUe
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$releaseFrame$0();
                }
            });
        }
    }

    public void release() {
        if (this.isFrameInUse) {
            this.needPendingRelease = true;
        } else {
            this.isReleased = true;
            ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: X.0wUd
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$release$1();
                }
            });
        }
    }

    public Texture2DToWebRTCVideoFrame() {
        this.mHandler = null;
        this.needPendingRelease = false;
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("Texture2DToVideoFrame");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
        QmiHandler.setName2(transmitHandler, "Texture2DToWebRTCVideoFrame_<init>_mHandler");
        this.mHandler = transmitHandler;
        this.needPendingRelease = false;
        Matrix matrix = new Matrix();
        this.mMat = matrix;
        matrix.setValues(new float[]{1.0f, 0.0f, 0.0f, 0.0f, -1.0f, 1.0f, 0.0f, 0.0f, 1.0f});
    }

    public VideoFrame convertTexture2DToWebRTCVideoFrame(int i, int i2, int i3) {
        if (!this.needPendingRelease && !this.isReleased) {
            this.isFrameInUse = true;
            return new VideoFrame(new TextureBufferImpl(i2, i3, VideoFrame.TextureBuffer.Type.RGB, i, this.mMat, this.mHandler, this.yuvConverter, new Runnable() { // from class: X.0wUf
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.releaseFrame();
                }
            }), 0, 0L);
        }
        return null;
    }
}
