package com.ss.android.ttvecamera.provider;

import X.AbstractC1768330w0a;
import X.C1766350vxO;
import X.C1767700vzZ;
import X.C1768300w0X;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TEFrameSizei;

/* loaded from: classes30.dex */
public final class TECameraProviderManager {
    public AbstractC1768330w0a LIZ;
    public C1767700vzZ LIZIZ;

    public enum SURFACE_OPERATION {
        NONE,
        ADD_SURFACE,
        CHANGE_SURFACE,
        REMOVE_SURFACE,
        ADD_SURFACE_TEXTURE,
        REMOVE_SURFACE_TEXTURE,
        SURFACETEXTUREID
    }

    public final synchronized AbstractC1768330w0a LIZLLL() {
        return this.LIZ;
    }

    public final Surface LIZJ() {
        AbstractC1768330w0a abstractC1768330w0a = this.LIZ;
        if (abstractC1768330w0a != null) {
            return abstractC1768330w0a.LIZJ();
        }
        return null;
    }

    public final int LJ() {
        AbstractC1768330w0a abstractC1768330w0a = this.LIZ;
        if (abstractC1768330w0a != null) {
            return abstractC1768330w0a.LJIIL();
        }
        return 0;
    }

    public final SurfaceTexture LJFF() {
        AbstractC1768330w0a abstractC1768330w0a = this.LIZ;
        if (abstractC1768330w0a != null) {
            return abstractC1768330w0a.LJI();
        }
        return null;
    }

    public final TEFrameSizei LIZIZ() {
        AbstractC1768330w0a abstractC1768330w0a = this.LIZ;
        if (abstractC1768330w0a.LJFF) {
            TEFrameSizei tEFrameSizei = abstractC1768330w0a.LIZJ;
            return new TEFrameSizei(tEFrameSizei.a, tEFrameSizei.b);
        }
        return null;
    }

    public final void LJI() {
        AbstractC1768330w0a abstractC1768330w0a = this.LIZ;
        if (abstractC1768330w0a != null) {
            abstractC1768330w0a.LJIIZILJ();
            synchronized (this) {
                this.LIZ = null;
            }
        }
    }

    public final void LJII(boolean z) {
        if (this.LIZ == null) {
            C1766350vxO.LIZIZ("TECameraProviderManager", "setPreviewStoppedState: prodiver is null!");
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPreviewStoppedState ");
        sb.append(z);
        C1768300w0X.LIZ(StringBuilderCache.release(sb));
        this.LIZ.LJIIIIZZ = z;
        C1768300w0X.LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(final X.C1767700vzZ r5, final X.InterfaceC1767730vzc r6) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ttvecamera.provider.TECameraProviderManager.LIZ(X.0vzZ, X.0vzc):void");
    }
}
