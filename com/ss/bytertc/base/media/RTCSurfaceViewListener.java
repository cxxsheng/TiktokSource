package com.ss.bytertc.base.media;

import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.realx.base.RXLogging;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes8.dex */
public class RTCSurfaceViewListener implements SurfaceHolder.Callback {
    public AsyncContext _async_context;
    public final String key;
    public long nativeSurfaceHelperHandle;
    public boolean needFristFrameRenderedCallback;
    public SurfaceView surfaceView;

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ss_bytertc_base_media_RTCSurfaceViewListener_fork_by_transmit_surfaceCreated(surfaceHolder);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public void resetCallback() {
        this.nativeSurfaceHelperHandle = 0L;
        SurfaceView surfaceView = this.surfaceView;
        if (surfaceView != null) {
            surfaceView.getHolder().removeCallback(this);
        }
    }

    public void com_ss_bytertc_base_media_RTCSurfaceViewListener_fork_by_transmit_surfaceCreated(SurfaceHolder surfaceHolder) {
        if (this.nativeSurfaceHelperHandle != 0 && surfaceHolder != null && surfaceHolder.getSurface() != null && surfaceHolder.getSurface().isValid()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surfaceCreated key:");
            sb.append(this.key);
            RXLogging.i("RTCSurfaceViewListener", StringBuilderCache.release(sb));
            RTCSurfaceHelper.nativeSetRenderTarget(this.nativeSurfaceHelperHandle, surfaceHolder.getSurface(), this.key, this.needFristFrameRenderedCallback);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        this.needFristFrameRenderedCallback = false;
        if (this.nativeSurfaceHelperHandle != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("surfaceDestroyed key:");
            sb.append(this.key);
            RXLogging.i("RTCSurfaceViewListener", StringBuilderCache.release(sb));
            RTCSurfaceHelper.nativeSetRenderTarget(this.nativeSurfaceHelperHandle, null, this.key, false);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i, int i2, int i3) {
        long j = this.nativeSurfaceHelperHandle;
        if (j != 0) {
            RTCSurfaceHelper.nativeNotifySurfaceSizeChanged(j, this.key, i2, i3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$new$0(Surface surface, long j, String str, boolean z) {
        Surface surface2 = this.surfaceView.getHolder().getSurface();
        if (surface2 != null && surface2.isValid() && surface2 == surface) {
            RTCSurfaceHelper.nativeSetRenderTarget(j, surface2, str, z);
        }
    }

    public RTCSurfaceViewListener(SurfaceView surfaceView, final long j, final String str, final boolean z) {
        SurfaceHolder holder;
        Surface surface;
        final Surface surface2;
        this.nativeSurfaceHelperHandle = j;
        this.surfaceView = surfaceView;
        this.key = str;
        this.needFristFrameRenderedCallback = z;
        if (surfaceView != null && surfaceView.getHolder() != null && (holder = this.surfaceView.getHolder()) != null && holder.getSurface() != null && (surface = holder.getSurface()) != null && surface.isValid() && (surface2 = holder.getSurface()) != null && this.nativeSurfaceHelperHandle != 0) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "RTCSurfaceViewListener_<init>");
            transmitHandler.post(new Runnable() { // from class: X.0Os1
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$new$0(surface2, j, str, z);
                }
            });
        }
    }
}
