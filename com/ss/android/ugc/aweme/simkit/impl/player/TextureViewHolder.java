package com.ss.android.ugc.aweme.simkit.impl.player;

import X.C0XK2;
import X.C13XX;
import X.C20067713Xc;
import X.InterfaceC20067813Xd;
import X.InterfaceC20105613et;
import X.InterfaceC20177513qU;
import X.TextureViewSurfaceTextureListenerC20179313qm;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.util.SurfaceWrapper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;

/* loaded from: classes36.dex */
public class TextureViewHolder implements InterfaceC20105613et, InterfaceC20067813Xd {
    public final C0XK2 a;
    public final boolean b = true;
    public SurfaceTexture c;
    public boolean d;
    public volatile Surface e;
    public InterfaceC20177513qU f;

    @Override // X.InterfaceC20105613et
    public final void LIZLLL() {
        this.d = true;
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJIIJ() {
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJIILIIL(String str, boolean z) {
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJIJJ(C20067713Xc c20067713Xc) {
    }

    @Override // X.InterfaceC20105613et
    public final Surface getSurface() {
        return this.e;
    }

    @Override // X.InterfaceC20105613et
    public final View getView() {
        return this.a;
    }

    @Override // X.InterfaceC20105613et
    public final boolean LIZIZ() {
        if (this.e != null && this.e.isValid()) {
            return true;
        }
        return false;
    }

    public final void LJFF() {
        if (this.b && this.c != null) {
            SurfaceTexture surfaceTexture = this.a.getSurfaceTexture();
            SurfaceTexture surfaceTexture2 = this.c;
            if (surfaceTexture != surfaceTexture2) {
                this.a.setSurfaceTexture(surfaceTexture2);
            }
        }
    }

    @Override // X.InterfaceC20105613et
    public final void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release: Surface:");
        sb.append(this.e);
        sb.append(", SurfaceTexture:");
        sb.append(this.c);
        StringBuilderCache.release(sb);
        SurfaceTexture surfaceTexture = this.c;
        if (surfaceTexture != null) {
            surfaceTexture.release();
            this.c = null;
        }
        if (this.e != null) {
            this.e.release();
            this.e = null;
        }
        this.a.setSurfaceTextureListener(null);
    }

    @Override // X.InterfaceC20105613et
    public final void LIZJ() {
        if (LIZIZ() && this.d) {
            this.e.release();
            if (PlayerSettingCenter.isSupportRefreshSurfaceForWrappedVideoView()) {
                this.e = new SurfaceWrapper(this.c, this);
            } else {
                this.e = new Surface(this.c);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reCreateSurface: Surface:");
            sb.append(this.e);
            sb.append(", SurfaceTexture:");
            sb.append(this.c);
            StringBuilderCache.release(sb);
            this.d = false;
        }
    }

    @Override // X.InterfaceC20105613et
    public final void LJ(InterfaceC20177513qU interfaceC20177513qU) {
        this.f = interfaceC20177513qU;
    }

    public TextureViewHolder(C0XK2 c0xk2) {
        this.a = c0xk2;
        c0xk2.setRelatedSurfaceHolder(this);
        c0xk2.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: X.13qn
            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewAttachedToWindow(View view) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onViewAttachedToWindow:");
                sb.append(view);
                StringBuilderCache.release(sb);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public final void onViewDetachedFromWindow(View view) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onViewDetachedFromWindow:");
                sb.append(view);
                StringBuilderCache.release(sb);
                this.a.LJFF();
            }
        });
        c0xk2.setSurfaceTextureListener(new TextureViewSurfaceTextureListenerC20179313qm(this, c0xk2));
    }

    @Override // X.InterfaceC20105613et
    public final void LIZ(FrameLayout frameLayout) {
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        C0XK2 c0xk2 = this.a;
        if (c0xk2 != null) {
            ViewParent parent = c0xk2.getParent();
            if (parent instanceof ViewGroup) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, c0xk2);
            }
        }
        frameLayout.addView(this.a, layoutParams);
        LJFF();
    }

    @Override // X.InterfaceC20067813Xd
    public final void LJJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshSurface: Surface:");
        sb.append(this.e);
        sb.append(", SurfaceTexture:");
        sb.append(this.c);
        StringBuilderCache.release(sb);
        if (PlayerSettingCenter.isSupportRefreshSurfaceForWrappedVideoView() && this.a.isAttachedToWindow()) {
            if (this.e != null) {
                C13XX.LJFF(this.e);
                this.e.release();
                this.e = null;
            }
            if (this.c != null) {
                this.e = new SurfaceWrapper(this.c, this);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("refreshSurface: new surface:");
                sb2.append(this.e);
                sb2.append(", SurfaceTexture:");
                sb2.append(this.c);
                sb2.append(", mSurfaceCallback = ");
                sb2.append(this.f);
                StringBuilderCache.release(sb2);
                InterfaceC20177513qU interfaceC20177513qU = this.f;
                if (interfaceC20177513qU != null) {
                    interfaceC20177513qU.LIZIZ();
                }
            }
        }
    }
}
