package com.ss.android.ugc.aweme.fund.redpacket.utils;

import X.C0M17;
import X.InterfaceC2351151Gty;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class VideoPlayHelper implements InterfaceC2351151Gty {
    public final String a;
    public final Lazy b;

    @Override // X.InterfaceC2351151Gty
    public final void LLD(boolean z) {
    }

    @Override // X.InterfaceC2351151Gty
    public final void m(boolean z) {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onError(String str) {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onPlayComplete() {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onPrepare() {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onPrepared() {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onProgressUpdate(int i, int i2) {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onVideoSizeChanged(int i, int i2) {
    }

    public final boolean LIZJ() {
        return LIZ().f;
    }

    public final void LIZLLL() {
        LIZ().LJIIJ();
    }

    public final void LJ() {
        LIZ().LJIIJJI();
    }

    public final TTVideoPlayerManager LIZ() {
        return (TTVideoPlayerManager) this.b.getValue();
    }

    public final void LJFF() {
        TTVideoPlayerManager tTVideoPlayerManagerLIZ = LIZ();
        tTVideoPlayerManagerLIZ.LJIJJ(true);
        tTVideoPlayerManagerLIZ.LJJII();
        tTVideoPlayerManagerLIZ.d = null;
        tTVideoPlayerManagerLIZ.LJIILJJIL();
    }

    public final void LJI(boolean z) {
        LIZ().LJIJJ(z);
    }

    public VideoPlayHelper(String videoKey) {
        Intrinsics.checkNotNullParameter(videoKey, "videoKey");
        this.a = videoKey;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 146));
    }

    public final void LIZIZ(final KeepSurfaceTextureView keepSurfaceTextureView, String str) {
        if (keepSurfaceTextureView != null) {
            keepSurfaceTextureView.setSurfaceTextureListener(new C0M17() { // from class: X.0vaC
                @Override // X.C0M17, android.view.TextureView.SurfaceTextureListener
                public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    this.a.LIZ().LJJII();
                    return true;
                }

                @Override // android.view.TextureView.SurfaceTextureListener
                public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                    Surface surface2;
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    TTVideoPlayerManager tTVideoPlayerManagerLIZ = this.a.LIZ();
                    KeepSurfaceTextureView keepSurfaceTextureView2 = keepSurfaceTextureView;
                    if (keepSurfaceTextureView2 != null) {
                        surface2 = keepSurfaceTextureView2.getSurface();
                    } else {
                        surface2 = null;
                    }
                    tTVideoPlayerManagerLIZ.LJJI(surface2);
                    this.a.LIZ().LJIIJJI();
                }
            });
        }
        TTVideoPlayerManager tTVideoPlayerManagerLIZ = LIZ();
        tTVideoPlayerManagerLIZ.d = this;
        tTVideoPlayerManagerLIZ.LJIJJLI(2);
        if (tTVideoPlayerManagerLIZ.k) {
            tTVideoPlayerManagerLIZ.LJIIJJI();
        } else if (StringUtilKt.isNotNullOrEmpty(str)) {
            tTVideoPlayerManagerLIZ.LJIL(this.a, "");
            tTVideoPlayerManagerLIZ.LJIJ(this.a, str);
        } else {
            tTVideoPlayerManagerLIZ.LJIJ(tTVideoPlayerManagerLIZ.h, "");
            tTVideoPlayerManagerLIZ.LJIL(tTVideoPlayerManagerLIZ.h, "");
        }
    }
}
