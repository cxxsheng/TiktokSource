package com.ss.android.ugc.aweme.player.sdk.util;

import X.C20067713Xc;
import X.InterfaceC20067813Xd;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.ss.android.ugc.aweme.player.sdk.api.IVideoSurfaceListener;
import java.lang.ref.WeakReference;

/* loaded from: classes36.dex */
public final class SurfaceWrapper extends Surface implements InterfaceC20067813Xd {
    public WeakReference<IVideoSurfaceListener> a;
    public final WeakReference<InterfaceC20067813Xd> b;
    public int c;
    public int d;

    @Override // X.InterfaceC20067813Xd
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJIJJ(C20067713Xc c20067713Xc) {
    }

    public void setSurfaceLifeCycleListener(WeakReference<IVideoSurfaceListener> weakReference) {
        this.a = weakReference;
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJJI(String str) {
        InterfaceC20067813Xd interfaceC20067813Xd;
        WeakReference<InterfaceC20067813Xd> weakReference = this.b;
        if (weakReference != null && (interfaceC20067813Xd = weakReference.get()) != null) {
            interfaceC20067813Xd.LJJI(str);
        }
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJIILIIL(String str, boolean z) {
        InterfaceC20067813Xd interfaceC20067813Xd;
        WeakReference<InterfaceC20067813Xd> weakReference = this.b;
        if (weakReference != null && (interfaceC20067813Xd = weakReference.get()) != null) {
            interfaceC20067813Xd.LJIILIIL(str, z);
        }
    }

    public SurfaceWrapper(SurfaceTexture surfaceTexture, InterfaceC20067813Xd interfaceC20067813Xd) {
        super(surfaceTexture);
        if (interfaceC20067813Xd == null) {
            this.b = null;
        } else {
            this.b = new WeakReference<>(interfaceC20067813Xd);
        }
    }
}
