package com.ss.android.vesdk;

import X.InterfaceC1777640wFb;
import Y.ARunnableS371S0100000_35;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VESurfaceCallback implements SurfaceHolder.Callback {
    public AsyncContext _async_context;
    public final VEImage a;
    public final InterfaceC1777640wFb b;
    public final Handler c;
    public SurfaceState d;

    public enum SurfaceState {
        Created,
        Changed,
        Destroyed
    }

    public final void LIZ() {
        if (!this.a.LJIIIIZZ.isEmpty()) {
            Iterator<Runnable> it = this.a.LJIIIIZZ.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
        }
        ((ArrayList) this.a.LJIIIIZZ).clear();
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder holder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            Intrinsics.checkNotNullParameter(holder, "holder");
            this.d = SurfaceState.Created;
            InterfaceC1777640wFb interfaceC1777640wFb = this.b;
            if (interfaceC1777640wFb != null) {
                interfaceC1777640wFb.onSurfaceCreated(holder);
            }
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        VEImage vEImage = this.a;
        Surface surface = holder.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "holder!!.surface");
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.destorySurface(surface);
        }
        this.d = SurfaceState.Destroyed;
        InterfaceC1777640wFb interfaceC1777640wFb = this.b;
        if (interfaceC1777640wFb != null) {
            interfaceC1777640wFb.LLIIIL();
        }
    }

    public VESurfaceCallback(VEImage veImage, InterfaceC1777640wFb interfaceC1777640wFb, Handler handler) {
        Intrinsics.checkNotNullParameter(veImage, "veImage");
        this.a = veImage;
        this.b = interfaceC1777640wFb;
        this.c = handler;
        this.d = SurfaceState.Destroyed;
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        VEImage vEImage = this.a;
        Surface surface = holder.getSurface();
        Intrinsics.checkNotNullExpressionValue(surface, "holder.surface");
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.initPreviewSurface(surface);
        }
        this.d = SurfaceState.Changed;
        InterfaceC1777640wFb interfaceC1777640wFb = this.b;
        if (interfaceC1777640wFb != null) {
            interfaceC1777640wFb.onSurfaceChanged(i2, i3);
        }
        Handler handler = this.c;
        if (handler != null) {
            Intrinsics.checkNotNull(handler);
            handler.post(new ARunnableS371S0100000_35(this, 19));
        } else {
            LIZ();
        }
    }
}
