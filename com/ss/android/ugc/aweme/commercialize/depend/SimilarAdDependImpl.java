package com.ss.android.ugc.aweme.commercialize.depend;

import X.C20027213Hn;
import X.C20083313bI;
import X.InterfaceC20026313He;
import X.InterfaceC20026413Hf;
import X.InterfaceC20176913qO;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SimilarAdDependImpl implements InterfaceC20026313He {
    public final Surface LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(236));

    @Override // X.InterfaceC20026313He
    public final void pausePlayer() {
        LIZIZ().pause();
    }

    @Override // X.InterfaceC20026313He
    public final void resumePlayer() {
        LIZIZ().resume();
    }

    public final ISimPlayer LIZIZ() {
        Object value = this.LIZIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ISimPlayer) value;
    }

    @Override // X.InterfaceC20026313He
    public final void seekTo(int i) {
        LIZIZ().seek(i);
    }

    @Override // X.InterfaceC20026313He
    public final void setSurface(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        LIZIZ().setSurface(surface, true);
    }

    public SimilarAdDependImpl(Surface surface) {
        this.LIZ = surface;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.13bI] */
    @Override // X.InterfaceC20026313He
    public final C20083313bI LIZ(C20027213Hn container, final C20027213Hn callback) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final VideoSurfaceHolderImpl videoSurfaceHolderImplLJIIJ = VideoSurfaceHolderImpl.LJIIJ(container, false);
        videoSurfaceHolderImplLJIIJ.LJ(new InterfaceC20176913qO() { // from class: X.13bR
            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed() {
                callback.LIZ();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                onSurfaceDestroyed();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(int i, int i2) {
                callback.LIZIZ();
            }

            @Override // X.InterfaceC20176913qO
            public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                onSurfaceAvailable(i, i2);
            }
        });
        return new InterfaceC20026413Hf() { // from class: X.13bI
            @Override // X.InterfaceC20026413Hf
            public final void LIZJ() {
                videoSurfaceHolderImplLJIIJ.LIZJ();
            }

            @Override // X.InterfaceC20026413Hf
            public final void LIZLLL() {
                videoSurfaceHolderImplLJIIJ.LIZLLL();
            }

            @Override // X.InterfaceC20026413Hf
            public final void release() {
                videoSurfaceHolderImplLJIIJ.release();
            }

            @Override // X.InterfaceC20026413Hf
            public final Surface getSurface() {
                Surface surface = videoSurfaceHolderImplLJIIJ.getSurface();
                Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
                return surface;
            }
        };
    }
}
