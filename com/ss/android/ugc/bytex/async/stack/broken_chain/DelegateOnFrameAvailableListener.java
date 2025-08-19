package com.ss.android.ugc.bytex.async.stack.broken_chain;

import android.graphics.SurfaceTexture;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes30.dex */
public final class DelegateOnFrameAvailableListener implements SurfaceTexture.OnFrameAvailableListener {
    public final AsyncContext asyncContext = CallbackContextCarrier.INSTANCE.capture();
    public final SurfaceTexture.OnFrameAvailableListener origin;

    public final AsyncContext getAsyncContext() {
        return this.asyncContext;
    }

    public DelegateOnFrameAvailableListener(SurfaceTexture.OnFrameAvailableListener onFrameAvailableListener) {
        this.origin = onFrameAvailableListener;
    }

    @Override // android.graphics.SurfaceTexture.OnFrameAvailableListener
    public void onFrameAvailable(SurfaceTexture surfaceTexture) {
        boolean zReplay = CallbackContextCarrier.replay(this.asyncContext);
        this.origin.onFrameAvailable(surfaceTexture);
        CallbackContextCarrier.restore(zReplay);
    }
}
