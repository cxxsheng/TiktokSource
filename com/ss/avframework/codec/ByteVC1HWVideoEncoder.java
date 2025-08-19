package com.ss.avframework.codec;

import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;

/* loaded from: classes8.dex */
public class ByteVC1HWVideoEncoder extends HardwareVideoEncoder {
    public Handler mHandler;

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

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        this.mSummary.summaryEncoder("ByteVC1HWVideoEncoder");
        Handler handler = this.mHandler;
        if (handler == null) {
            return;
        }
        ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: com.ss.avframework.codec.ByteVC1HWVideoEncoder.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ByteVC1HWVideoEncoder.this.superRelease();
            }
        });
        this.mHandler = null;
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder
    public /* bridge */ /* synthetic */ void SetBitrate(int i) {
        super.SetBitrate(i);
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder
    public /* bridge */ /* synthetic */ int getIntValue(String str) {
        return super.getIntValue(str);
    }

    public int superEncode(VideoFrame videoFrame) {
        return super.Encode(videoFrame);
    }

    public boolean superInitEncoder(TEBundle tEBundle) {
        return super.InitEncoder(tEBundle);
    }

    @Override // com.bytedance.velivepusher.engine.NativeObject
    public void setNativeObj(long j) {
        if (j == 0) {
            release();
        }
        super.setNativeObj(j);
    }

    public ByteVC1HWVideoEncoder(Handler handler) {
        this.mHandler = handler;
        this.codecType = MediaCodecUtils.ByteVC1Mime;
        this.mSummary.reportEncoderCreate("ByteVC1HWVideoEncoder");
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder
    public int Encode(final VideoFrame videoFrame) {
        videoFrame.retain();
        if (!this.mHandler.post(new Runnable() { // from class: com.ss.avframework.codec.ByteVC1HWVideoEncoder.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                ByteVC1HWVideoEncoder.this.superEncode(videoFrame);
                videoFrame.release();
            }
        })) {
            videoFrame.release();
            if (this.noDropFrame) {
                AVLog.iow("ByteVC1HWVideoEncoder", "drop frame!");
                return 0;
            }
            return 0;
        }
        return 0;
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder
    public boolean InitEncoder(final TEBundle tEBundle) {
        AVLog.iow("ByteVC1HWVideoEncoder", "InitEncoder");
        this.mSummary.onInitStep(21);
        if (this.mHandler == null) {
            this.mSummary.onInitFail(21);
            return false;
        }
        this.mSummary.onInitStep(22);
        final boolean[] zArr = {false};
        try {
            ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.codec.ByteVC1HWVideoEncoder.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AVLog.iow("ByteVC1HWVideoEncoder", "InitEncoder in GL Thread");
                    zArr[0] = ByteVC1HWVideoEncoder.this.superInitEncoder(tEBundle);
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.cod1.ByteVC1HWVideoEncoder", "InitEncoder", "java/lang/Throwable", ProfileManager.VERSION);
            this.mSummary.onInitFail(22, th);
        }
        return zArr[0];
    }
}
