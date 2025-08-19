package com.bytedance.realx.video;

import X.C1HUF;
import android.view.SurfaceHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.realx.base.RXLogging;
import com.bytedance.realx.base.ThreadUtils;
import com.bytedance.realx.video.EglBase;
import com.bytedance.realx.video.RendererCommon;
import com.bytedance.realx.video.memory.RXVideoFrameInterface;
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
            com_bytedance_realx_video_SurfaceEglRenderer_fork_by_transmit_surfaceCreated(surfaceHolder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // com.bytedance.realx.video.EglRenderer
    public void disableFpsReduction() {
        synchronized (this.layoutLock) {
            this.isRenderingPaused = false;
        }
        super.disableFpsReduction();
    }

    @Override // com.bytedance.realx.video.EglRenderer
    public void pauseVideo() {
        synchronized (this.layoutLock) {
            this.isRenderingPaused = true;
        }
        super.pauseVideo();
    }

    @Override // com.bytedance.realx.video.EglRenderer
    public void release() {
        super.release();
        CountDownLatch countDownLatch = new CountDownLatch(1);
        releaseEglSurface(new C1HUF(countDownLatch));
        ThreadUtils.awaitUninterruptibly(countDownLatch);
    }

    @Override // com.bytedance.realx.video.EglRenderer, com.bytedance.realx.video.VideoSink
    public void onFrame(RXVideoFrameInterface rXVideoFrameInterface) {
        updateFrameDimensionsAndReportEvents(rXVideoFrameInterface);
        super.onFrame(rXVideoFrameInterface);
    }

    public SurfaceEglRenderer(String str) {
        super(str);
        this.layoutLock = new Object();
    }

    public void com_bytedance_realx_video_SurfaceEglRenderer_fork_by_transmit_surfaceCreated(SurfaceHolder surfaceHolder) {
        ThreadUtils.checkIsOnMainThread();
        createEglSurface(surfaceHolder.getSurface());
    }

    private void logD(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.name);
        sb.append(": ");
        sb.append(str);
        RXLogging.i("SurfaceEglRenderer", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.realx.video.EglRenderer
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
        releaseEglSurface(new C1HUF(countDownLatch));
        ThreadUtils.awaitUninterruptibly(countDownLatch);
    }

    private void updateFrameDimensionsAndReportEvents(RXVideoFrameInterface rXVideoFrameInterface) {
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
            if (this.rotatedFrameWidth != rXVideoFrameInterface.getRotatedWidth() || this.rotatedFrameHeight != rXVideoFrameInterface.getRotatedHeight() || this.frameRotation != rXVideoFrameInterface.getRotation().value()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Reporting frame resolution changed to ");
                sb.append(rXVideoFrameInterface.getRotatedWidth());
                sb.append("x");
                sb.append(rXVideoFrameInterface.getHeight());
                sb.append(" with rotation ");
                sb.append(rXVideoFrameInterface.getRotation());
                logD(StringBuilderCache.release(sb));
                RendererCommon.RendererEvents rendererEvents2 = this.rendererEvents;
                if (rendererEvents2 != null) {
                    rendererEvents2.onFrameResolutionChanged(rXVideoFrameInterface.getWidth(), rXVideoFrameInterface.getHeight(), rXVideoFrameInterface.getRotation().value());
                }
                this.rotatedFrameWidth = rXVideoFrameInterface.getRotatedWidth();
                this.rotatedFrameHeight = rXVideoFrameInterface.getRotatedHeight();
                this.frameRotation = rXVideoFrameInterface.getRotation().value();
            }
        }
    }

    @Override // com.bytedance.realx.video.EglRenderer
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
