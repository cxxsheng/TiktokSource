package com.ss.avframework.livestreamv2.render;

import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.avframework.utils.AVLog;

/* loaded from: classes8.dex */
public class MixerRenderViewWithoutCallback extends MixerRenderView {
    public AsyncContext _async_context;
    public SurfaceHolder holder;
    public SurfaceView mSurfaceView;

    public static void android_view_SurfaceHolder_fork_by_transmit_addCallback(SurfaceHolder surfaceHolder, SurfaceHolder.Callback callback) {
        if (callback != null) {
            CallbackContextCarrier.captureAndSet(callback);
        }
        surfaceHolder.addCallback(callback);
    }

    public void addViewCallback() {
        SurfaceHolder surfaceHolder = this.holder;
        if (surfaceHolder != null) {
            android_view_SurfaceHolder_fork_by_transmit_addCallback(surfaceHolder, this);
            AVLog.ioi("SurfaceViewWithoutCallback", "callback is added");
        }
    }

    public void removeViewCallback() {
        SurfaceHolder surfaceHolder = this.holder;
        if (surfaceHolder != null) {
            surfaceHolder.removeCallback(this);
            AVLog.ioi("SurfaceViewWithoutCallback", "callback is removed");
        }
    }

    @Override // com.ss.avframework.opengl.GLRenderVideoSink
    public void initSurfaceView(SurfaceView surfaceView) {
        init();
        AVLog.ioi("SurfaceViewWithoutCallback", "SurfaceViewWithoutCallback is inited");
    }

    public MixerRenderViewWithoutCallback(View view, DirectVideoMixer directVideoMixer) {
        super(view, directVideoMixer, false, false, "MixerRenderViewWithoutCallback");
        if (view != null && (view instanceof SurfaceView)) {
            SurfaceView surfaceView = (SurfaceView) view;
            this.mSurfaceView = surfaceView;
            this.holder = surfaceView.getHolder();
        }
    }
}
