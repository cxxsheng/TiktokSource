package com.bytedance.codecx.video;

import X.C1HUE;
import android.view.SurfaceHolder;
import com.bytedance.codecx.base.CodecXLogging;
import com.bytedance.codecx.base.ThreadUtils;
import com.bytedance.codecx.video.EglBase;
import com.bytedance.codecx.video.RendererCommon;
import com.bytedance.codecx.video.memory.CodecXVideoFrameInterface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes48.dex */
public class SurfaceEglRenderer extends EglRenderer implements SurfaceHolder.Callback {
    public AsyncContext _async_context;
    public int frameRotation;
    public boolean isFirstFrameRendered;
    public boolean isRenderingPaused;
    public final Object layoutLock;
    public RendererCommon.RendererEvents rendererEvents;
    public int rotatedFrameHeight;
    public int rotatedFrameWidth;

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_bytedance_codecx_video_SurfaceEglRenderer_fork_by_transmit_surfaceCreated(surfaceHolder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // com.bytedance.codecx.video.EglRenderer
    public void disableFpsReduction() {
        synchronized (this.layoutLock) {
            this.isRenderingPaused = false;
        }
        super.disableFpsReduction();
    }

    @Override // com.bytedance.codecx.video.EglRenderer
    public void pauseVideo() {
        synchronized (this.layoutLock) {
            this.isRenderingPaused = true;
        }
        super.pauseVideo();
    }

    @Override // com.bytedance.codecx.video.EglRenderer
    public void release() {
        super.release();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        releaseEglSurface(new C1HUE(countDownLatch));
        ThreadUtils.awaitUninterruptibly(countDownLatch);
    }

    @Override // com.bytedance.codecx.video.EglRenderer, com.bytedance.codecx.video.VideoSink
    public void onFrame(CodecXVideoFrameInterface codecXVideoFrameInterface) {
        updateFrameDimensionsAndReportEvents(codecXVideoFrameInterface);
        super.onFrame(codecXVideoFrameInterface);
    }

    public SurfaceEglRenderer(String str) {
        super(str);
        this.layoutLock = new Object();
    }

    public void com_bytedance_codecx_video_SurfaceEglRenderer_fork_by_transmit_surfaceCreated(SurfaceHolder surfaceHolder) {
        ThreadUtils.checkIsOnMainThread();
        createEglSurface(surfaceHolder.getSurface());
    }

    private void logD(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.name);
        sb.append(": ");
        sb.append(str);
        CodecXLogging.i("SurfaceEglRenderer", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.codecx.video.EglRenderer
    public void setFpsReduction(float f) {
        boolean z;
        synchronized (this.layoutLock) {
            if (f == 0.0f) {
                z = true;
            } else {
                z = false;
            }
            this.isRenderingPaused = z;
        }
        super.setFpsReduction(f);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        ThreadUtils.checkIsOnMainThread();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        releaseEglSurface(new C1HUE(countDownLatch));
        ThreadUtils.awaitUninterruptibly(countDownLatch);
    }

    private void updateFrameDimensionsAndReportEvents(CodecXVideoFrameInterface codecXVideoFrameInterface) {
        synchronized (this.layoutLock) {
            if (this.isRenderingPaused) {
                return;
            }
            if (!this.isFirstFrameRendered) {
                this.isFirstFrameRendered = true;
                logD("Reporting first rendered frame.");
                RendererCommon.RendererEvents rendererEvents = this.rendererEvents;
                if (rendererEvents != null) {
                    rendererEvents.onFirstFrameRendered();
                }
            }
            if (this.rotatedFrameWidth != codecXVideoFrameInterface.getRotatedWidth() || this.rotatedFrameHeight != codecXVideoFrameInterface.getRotatedHeight() || this.frameRotation != codecXVideoFrameInterface.getRotation().value()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Reporting frame resolution changed to ");
                sb.append(codecXVideoFrameInterface.getRotatedWidth());
                sb.append("x");
                sb.append(codecXVideoFrameInterface.getHeight());
                sb.append(" with rotation ");
                sb.append(codecXVideoFrameInterface.getRotation());
                logD(StringBuilderCache.release(sb));
                RendererCommon.RendererEvents rendererEvents2 = this.rendererEvents;
                if (rendererEvents2 != null) {
                    rendererEvents2.onFrameResolutionChanged(codecXVideoFrameInterface.getWidth(), codecXVideoFrameInterface.getHeight(), codecXVideoFrameInterface.getRotation().value());
                }
                this.rotatedFrameWidth = codecXVideoFrameInterface.getRotatedWidth();
                this.rotatedFrameHeight = codecXVideoFrameInterface.getRotatedHeight();
                this.frameRotation = codecXVideoFrameInterface.getRotation().value();
            }
        }
    }

    @Override // com.bytedance.codecx.video.EglRenderer
    public void init(EglBase.Context context, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        init(context, (RendererCommon.RendererEvents) null, iArr, glDrawer);
    }

    public void init(EglBase.Context context, RendererCommon.RendererEvents rendererEvents, int[] iArr, RendererCommon.GlDrawer glDrawer) {
        ThreadUtils.checkIsOnMainThread();
        synchronized (this.layoutLock) {
            this.rendererEvents = rendererEvents;
            this.isFirstFrameRendered = false;
            this.rotatedFrameWidth = 0;
            this.rotatedFrameHeight = 0;
            this.frameRotation = 0;
        }
        super.init(context, iArr, glDrawer);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        ThreadUtils.checkIsOnMainThread();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("surfaceChanged: format: ");
        sb.append(i);
        sb.append(" size: ");
        sb.append(i2);
        sb.append("x");
        sb.append(i3);
        logD(StringBuilderCache.release(sb));
    }
}
