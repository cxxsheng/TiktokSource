package com.ss.avframework.livestreamv2.core;

import X.InterfaceC627850OdA;
import android.graphics.SurfaceTexture;
import android.util.AndroidRuntimeException;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.buffer.SurfaceTextureHelper;
import com.ss.avframework.buffer.SurfaceTextureSharedHandler;
import com.ss.avframework.livestreamv2.RenderView;
import com.ss.avframework.livestreamv2.render.MixerRenderViewWithoutCallback;
import com.ss.avframework.utils.AVLog;

/* loaded from: classes8.dex */
public class LiveCorePushFrameAfterCapture implements IPushFrameAfterCapture {
    public int cameraCaptureHeight;
    public int cameraCaptureWidth;
    public InterfaceC627850OdA mListener;
    public final LiveCore mLiveCore;
    public final RenderView mRenderView;
    public boolean mStartPushFrameThroughLivecore;
    public Surface mSurface;
    public SurfaceTextureSharedHandler.SurfaceInternal mSurfaceShared;
    public SurfaceTextureHelper mSurfaceTextureHelper;
    public SurfaceTexture texture;

    @Override // com.ss.avframework.livestreamv2.core.IPushFrameAfterCapture
    public void stop() {
        this.mStartPushFrameThroughLivecore = false;
        this.mSurfaceShared = null;
        AVLog.iod("ControlIPushFrameAfterCapture", "mStartPushFrameThroughLivecore is set to false");
    }

    @Override // com.ss.avframework.livestreamv2.core.IPushFrameAfterCapture
    public void release() {
        Surface surface = this.mSurface;
        if (surface != null) {
            surface.release();
            AVLog.iod("ControlIPushFrameAfterCapture", "mSurface is released");
        }
        SurfaceTexture surfaceTexture = this.texture;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            AVLog.iod("ControlIPushFrameAfterCapture", "texture is released");
        }
        this.mSurfaceTextureHelper = null;
    }

    @Override // com.ss.avframework.livestreamv2.core.IPushFrameAfterCapture
    public void toAddSurfaceViewCallback() {
        AVLog.iod("ControlIPushFrameAfterCapture", "toAddSurfaceViewCallback");
        RenderView renderView = this.mRenderView;
        if (renderView instanceof MixerRenderViewWithoutCallback) {
            ((MixerRenderViewWithoutCallback) renderView).addViewCallback();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IPushFrameAfterCapture
    public void toRemoveSurfaceViewCallback() {
        AVLog.iod("ControlIPushFrameAfterCapture", "toRemoveSurfaceViewCallback");
        RenderView renderView = this.mRenderView;
        if (renderView instanceof MixerRenderViewWithoutCallback) {
            ((MixerRenderViewWithoutCallback) renderView).removeViewCallback();
        }
    }

    @Override // com.ss.avframework.livestreamv2.core.IPushFrameAfterCapture
    public void start(Surface surface) {
        if (surface instanceof SurfaceTextureSharedHandler.SurfaceInternal) {
            if (this.mSurfaceShared != null) {
                AVLog.logToIODevice(6, "ControlIPushFrameAfterCapture", "Bug memory leak!, Surface not release.", null);
                this.mSurfaceShared = null;
            }
            SurfaceTextureSharedHandler.SurfaceInternal surfaceInternal = (SurfaceTextureSharedHandler.SurfaceInternal) surface;
            this.mSurfaceShared = surfaceInternal;
            this.mSurfaceTextureHelper = surfaceInternal.c;
            surfaceInternal.d = new InterfaceC627850OdA() { // from class: com.ss.avframework.livestreamv2.core.LiveCorePushFrameAfterCapture.1
                @Override // X.InterfaceC627850OdA
                public void onTextureFrameAvailable(int i, float[] fArr, long j) {
                    LiveCorePushFrameAfterCapture liveCorePushFrameAfterCapture = LiveCorePushFrameAfterCapture.this;
                    SurfaceTextureSharedHandler.SurfaceInternal surfaceInternal2 = liveCorePushFrameAfterCapture.mSurfaceShared;
                    if (surfaceInternal2 != null) {
                        liveCorePushFrameAfterCapture.mLiveCore.pushVideoFrame(i, true, surfaceInternal2.a, surfaceInternal2.b, 0, fArr, j / 1000);
                    }
                }
            };
            this.mStartPushFrameThroughLivecore = true;
            AVLog.iod("ControlIPushFrameAfterCapture", "mStartPushFrameThoughLivecore is set to true");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BUG surface ");
        sb.append(surface);
        throw new AndroidRuntimeException(StringBuilderCache.release(sb));
    }

    public LiveCorePushFrameAfterCapture(LiveCore liveCore, RenderView renderView, int i, int i2) {
        this.mLiveCore = liveCore;
        this.mRenderView = renderView;
        this.cameraCaptureWidth = i;
        this.cameraCaptureHeight = i2;
    }
}
