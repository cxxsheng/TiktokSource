package com.ss.avframework.codec;

import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThread;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;

/* loaded from: classes8.dex */
public class OesTextureHWEncoder extends HardwareVideoEncoder {
    public boolean mEnableResetThread;
    public Handler mHandler;
    public VideoFrame.TextureBuffer.Type mTexType;

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder
    public /* bridge */ /* synthetic */ void RequestIDRFrame() {
        super.RequestIDRFrame();
    }

    public void superRelease() {
        super.release();
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder
    public /* bridge */ /* synthetic */ String getEncoderInfo() {
        return super.getEncoderInfo();
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder
    public /* bridge */ /* synthetic */ byte[] getExtraData() {
        return super.getExtraData();
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder
    public boolean setupCodecType() {
        AVLog.iod("OesTextureHWEncoder", "using OesTextureHWEncoder!");
        return super.setupCodecType();
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        this.mSummary.summaryEncoder("OesTextureHWEncoder");
        Handler handler = this.mHandler;
        if (handler != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: com.ss.avframework.codec.OesTextureHWEncoder.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    OesTextureHWEncoder.this.superRelease();
                }
            });
        } else {
            superRelease();
        }
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder
    public /* bridge */ /* synthetic */ void SetBitrate(int i) {
        super.SetBitrate(i);
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder
    public /* bridge */ /* synthetic */ int getIntValue(String str) {
        return super.getIntValue(str);
    }

    public OesTextureHWEncoder(boolean z) {
        String str;
        if (z) {
            str = MediaCodecUtils.ByteVC1Mime;
        } else {
            str = "video/avc";
        }
        this.codecType = str;
        this.mSummary.reportEncoderCreate("OesTextureHWEncoder");
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public void setNativeObj(long j) {
        if (j == 0) {
            try {
                release();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.cod1.OesTextureHWEncoder", "setNativeObj", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        super.setNativeObj(j);
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder
    public int Encode(VideoFrame videoFrame) {
        if (videoFrame.getBuffer() instanceof VideoFrame.TextureBuffer) {
            VideoFrame.TextureBuffer textureBuffer = (VideoFrame.TextureBuffer) videoFrame.getBuffer();
            if (this.mTexType != textureBuffer.getType()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Texture type changed: ");
                sb.append(this.mTexType);
                sb.append(" -> ");
                sb.append(textureBuffer.getType());
                AVLog.iow("OesTextureHWEncoder", StringBuilderCache.release(sb));
                this.mTexType = textureBuffer.getType();
                if (this.mEnableResetThread) {
                    resetEncodeThread();
                }
            }
        }
        return super.Encode(videoFrame);
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder
    public boolean InitEncoder(TEBundle tEBundle) {
        boolean zInitEncoder;
        AVLog.iow("OesTextureHWEncoder", "InitEncoder");
        this.mSummary.onInitStep(21);
        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
        if (threadCurrentThread instanceof SafeHandlerThread) {
            this.mHandler = ((SafeHandlerThread) threadCurrentThread).getHandler();
        }
        this.mEnableResetThread = tEBundle.getBool("video_encoder_oes_reset_thread");
        this.mSummary.onInitStep(22);
        try {
            zInitEncoder = super.InitEncoder(tEBundle);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.cod1.OesTextureHWEncoder", "InitEncoder", "java/lang/Throwable", ProfileManager.VERSION);
            this.mSummary.onInitFail(22, th);
            zInitEncoder = false;
        }
        AVLog.iow("OesTextureHWEncoder", "OesTextureHWEncoder init " + zInitEncoder);
        return zInitEncoder;
    }
}
