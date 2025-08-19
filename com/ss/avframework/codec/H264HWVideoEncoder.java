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
public class H264HWVideoEncoder extends HardwareVideoEncoder {
    public Handler mHandler;

    public void superRelease() {
        super.release();
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder, com.bytedance.velivepusher.engine.NativeObject
    public synchronized void release() {
        this.mSummary.summaryEncoder("H264HWVideoEncoder");
        Handler handler = this.mHandler;
        if (handler == null) {
            return;
        }
        ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: com.ss.avframework.codec.H264HWVideoEncoder.3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                H264HWVideoEncoder.this.superRelease();
            }
        });
        this.mHandler = null;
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

    public H264HWVideoEncoder(Handler handler) {
        this.mHandler = handler;
        this.codecType = "video/avc";
        this.mSummary.reportEncoderCreate("H264HWVideoEncoder");
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder
    public int Encode(final VideoFrame videoFrame) {
        videoFrame.retain();
        if (!this.mHandler.post(new Runnable() { // from class: com.ss.avframework.codec.H264HWVideoEncoder.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                H264HWVideoEncoder.this.superEncode(videoFrame);
                videoFrame.release();
            }
        })) {
            videoFrame.release();
            if (this.noDropFrame) {
                AVLog.iow("H264HWVideoEncoder", "drop frame!");
                return 0;
            }
            return 0;
        }
        return 0;
    }

    @Override // com.ss.avframework.codec.HardwareVideoEncoder, com.ss.avframework.engine.VideoEncoder
    public boolean InitEncoder(final TEBundle tEBundle) {
        AVLog.iow("H264HWVideoEncoder", "InitEncoder");
        this.mSummary.onInitStep(21);
        if (this.mHandler == null) {
            this.mSummary.onInitFail(21);
            return false;
        }
        this.mSummary.onInitStep(22);
        final boolean[] zArr = {false};
        try {
            ThreadUtils.invokeAtFrontUninterruptibly(this.mHandler, new Runnable() { // from class: com.ss.avframework.codec.H264HWVideoEncoder.2
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    AVLog.iow("H264HWVideoEncoder", "InitEncoder in GL Thread");
                    zArr[0] = H264HWVideoEncoder.this.superInitEncoder(tEBundle);
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.av.cod1.H264HWVideoEncoder", "InitEncoder", "java/lang/Throwable", ProfileManager.VERSION);
            this.mSummary.onInitFail(22, th);
        }
        return zArr[0];
    }
}
