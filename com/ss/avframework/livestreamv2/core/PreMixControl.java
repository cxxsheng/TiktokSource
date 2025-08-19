package com.ss.avframework.livestreamv2.core;

import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.avframework.buffer.TextureBufferImpl;
import com.ss.avframework.buffer.VideoFrame;
import com.ss.avframework.engine.VideoSink;
import com.ss.avframework.engine.VideoTrack;
import com.ss.avframework.livestreamv2.IPreMixControl;
import com.ss.avframework.livestreamv2.core.PreMixControl;
import com.ss.avframework.livestreamv2.filter.VideoFrameDispatcher;
import com.ss.avframework.mixer.VideoMixer;
import com.ss.avframework.opengl.GLThread;
import com.ss.avframework.opengl.RendererCommon;
import com.ss.avframework.opengl.YuvConverter;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.SafeHandlerThreadPoolExecutor;
import com.ss.avframework.utils.TEBundle;
import com.ss.avframework.utils.ThreadUtils;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class PreMixControl implements IPreMixControl, TextureBufferImpl.ToI420Interface {
    public boolean mEnableFrameDispatcher;
    public boolean mEnablePreMix;
    public VideoFrameDispatcher mFrameDispatcher;
    public volatile boolean mReleased;
    public final VideoTrack mVideoTrack;
    public Handler mYuvConvertHandler;
    public GLThread mYuvConvertThread;
    public YuvConverter mYuvConverter;
    public final InterLock mLock = new InterLock();
    public int mFixPreMixControlCrash = 0;

    public static /* synthetic */ void lambda$pushVideoFrame$0() {
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public int getPreMixOriginVideoTrack() {
        return 0;
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public void setPreMixOriginVideoTrack(int i) {
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public boolean isEnablePreMix() {
        return this.mEnablePreMix;
    }

    public class InterLock extends ReentrantLock {
        public boolean enable;

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void lock() {
            if (this.enable) {
                super.lock();
            }
        }

        @Override // java.util.concurrent.locks.ReentrantLock, java.util.concurrent.locks.Lock
        public void unlock() {
            if (this.enable) {
                super.unlock();
            }
        }

        public InterLock() {
        }
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public synchronized void release() {
        if (this.mFixPreMixControlCrash > 0) {
            this.mLock.lock();
            this.mReleased = true;
            this.mLock.unlock();
        }
    }

    public void fixPreMixControlCrash(int i) {
        boolean z;
        this.mFixPreMixControlCrash = i;
        InterLock interLock = this.mLock;
        if (i == 2) {
            z = true;
        } else {
            z = false;
        }
        interLock.enable = z;
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public void enablePreMixAlpha(boolean z) {
        if (!this.mReleased && this.mVideoTrack != null) {
            TEBundle tEBundle = new TEBundle();
            tEBundle.setBool("vmixer_planar_render", !z);
            this.mVideoTrack.setPreMixOpt(tEBundle);
            tEBundle.release();
        }
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public void removePreMixTrack(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"trackId\": +");
        sb.append(i);
        sb.append("}");
        AVLog.onLiveCoreAPI("PreMixControl.removePreMixTrack", StringBuilderCache.release(sb));
        this.mVideoTrack.removeAssistTrack(i);
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public int createPreMixTrack(VideoMixer.VideoMixerDescription videoMixerDescription) {
        if (this.mReleased) {
            return 0;
        }
        int iCreateAssistTrack = this.mVideoTrack.createAssistTrack(videoMixerDescription);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"trackId\": +");
        sb.append(iCreateAssistTrack);
        sb.append("}");
        AVLog.onLiveCoreAPI("PreMixControl.createPreMixTrack", StringBuilderCache.release(sb));
        return iCreateAssistTrack;
    }

    @Override // com.ss.avframework.buffer.TextureBufferImpl.ToI420Interface
    public VideoFrame.I420Buffer toI420(final VideoFrame.TextureBuffer textureBuffer) {
        final VideoFrame.I420Buffer[] i420BufferArr = new VideoFrame.I420Buffer[1];
        if (this.mYuvConvertHandler == null) {
            if (this.mYuvConvertThread == null) {
                GLThread gLThreadLockGLThread = SafeHandlerThreadPoolExecutor.lockGLThread("LSFilterYuvConvertThread");
                this.mYuvConvertThread = gLThreadLockGLThread;
                ThreadMethodProxy.start(gLThreadLockGLThread);
            }
            this.mYuvConvertHandler = this.mYuvConvertThread.getHandler();
        }
        Handler handler = this.mYuvConvertHandler;
        if (handler != null) {
            ThreadUtils.invokeAtFrontUninterruptibly(handler, new Runnable() { // from class: X.0OZf
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$toI420$1(i420BufferArr, textureBuffer);
                }
            });
        }
        return i420BufferArr[0];
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public void enablePreMix(boolean z) {
        if (!this.mReleased && this.mEnablePreMix != z) {
            if (z && this.mEnableFrameDispatcher) {
                for (Map.Entry<VideoFrameDispatcher.SinkType, VideoSink> entry : this.mFrameDispatcher.getSinksMap().entrySet()) {
                    VideoFrameDispatcher.SinkType key = entry.getKey();
                    VideoSink value = entry.getValue();
                    this.mFrameDispatcher.removeVideoSink(key);
                    if (!this.mVideoTrack.containVideoSink(value)) {
                        this.mVideoTrack.addVideoSink(value);
                    }
                }
            }
            this.mEnablePreMix = z;
            this.mVideoTrack.setEnablePreMix(z);
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enable", z);
                jSONObject.put("enableFrameDispatcher", this.mEnableFrameDispatcher);
                AVLog.onLiveCoreAPI("PreMixControl.enablePreMix", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.co.pre66", "enapre1mix", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public void setOutputSize(int i, int i2) {
        if (this.mReleased) {
            return;
        }
        this.mVideoTrack.setPreMixOutputSize(i, i2);
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public void updatePreMixTrackDescription(int i, VideoMixer.VideoMixerDescription videoMixerDescription) {
        if (this.mReleased) {
            return;
        }
        this.mVideoTrack.updateAssistTrackDescription(i, videoMixerDescription);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$toI420$1(VideoFrame.I420Buffer[] i420BufferArr, VideoFrame.TextureBuffer textureBuffer) {
        if (this.mYuvConverter == null) {
            this.mYuvConverter = new YuvConverter();
        }
        i420BufferArr[0] = this.mYuvConverter.convert(textureBuffer);
    }

    public PreMixControl(VideoTrack videoTrack, VideoFrameDispatcher videoFrameDispatcher, boolean z) {
        this.mVideoTrack = videoTrack;
        this.mFrameDispatcher = videoFrameDispatcher;
        this.mEnableFrameDispatcher = z;
    }

    @Override // com.ss.avframework.livestreamv2.IPreMixControl
    public void pushVideoFrame(int i, int i2, boolean z, int i3, int i4, int i5, float[] fArr, long j) {
        VideoFrame.TextureBuffer.Type type;
        this.mLock.lock();
        if (this.mReleased) {
            this.mLock.unlock();
            return;
        }
        if (this.mEnablePreMix) {
            if (z) {
                type = VideoFrame.TextureBuffer.Type.OES;
            } else {
                type = VideoFrame.TextureBuffer.Type.RGB;
            }
            this.mVideoTrack.onAssistFrame(i, new VideoFrame(new TextureBufferImpl(i3, i4, type, i2, RendererCommon.convertMatrixToAndroidGraphicsMatrix(fArr), this, new Runnable() { // from class: X.0OZg
                @Override // java.lang.Runnable
                public final void run() {
                    PreMixControl.lambda$pushVideoFrame$0();
                }
            }), i5, j));
        }
        this.mLock.unlock();
    }
}
