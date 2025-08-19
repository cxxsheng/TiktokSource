package com.ss.android.ugc.aweme.o.oplayer.client.render;

import X.C1683850toK;
import X.C878700YSj;
import X.InterfaceC1684120tol;
import X.InterfaceC20093313cu;
import X.InterfaceC20176913qO;
import android.graphics.Bitmap;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.internal.DBaseViewAbility;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DRenderAbility extends DBaseViewAbility<ViewGroup> implements InterfaceC1684120tol {
    public VideoSurfaceHolder g;

    @Override // X.InterfaceC1684120tol
    public final VideoSurfaceHolder getSurfaceHolder() {
        return this.g;
    }

    @Override // X.InterfaceC1684120tol
    public final void LJIIIZ() {
        VideoSurfaceHolder videoSurfaceHolder = this.g;
        if (videoSurfaceHolder != null) {
            videoSurfaceHolder.LJIIIZ();
        }
    }

    @Override // X.InterfaceC1684120tol
    public final void LIZJ() {
        LJLJJI(new ALambdaS917S0100000_33(this, 489));
    }

    @Override // X.InterfaceC1684120tol
    public final void LJJJJIZL() {
        LJLJJI(new ALambdaS917S0100000_33(this, 488));
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.internal.DBaseViewAbility, X.AbstractC1685710trK, X.InterfaceC1685690trI
    public final void LJJLJLI() {
        super.LJJLJLI();
        LJJIIZ();
        this.g = null;
    }

    @Override // X.InterfaceC1684120tol
    public final View getRenderView() {
        VideoSurfaceHolder videoSurfaceHolder = this.g;
        if (videoSurfaceHolder != null) {
            return videoSurfaceHolder.getView();
        }
        return null;
    }

    @Override // X.InterfaceC1684120tol
    public final Surface getSurface() {
        VideoSurfaceHolder videoSurfaceHolder = this.g;
        if (videoSurfaceHolder != null) {
            return videoSurfaceHolder.getSurface();
        }
        return null;
    }

    @Override // X.InterfaceC1684120tol
    public final boolean isTextureAvailable() {
        VideoSurfaceHolder videoSurfaceHolder = this.g;
        if (videoSurfaceHolder != null) {
            return videoSurfaceHolder.isTextureAvailable();
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.internal.DBaseViewAbility, X.AbstractC1685710trK, X.InterfaceC1685690trI
    public final void LJJIIZ() {
        View view;
        View view2;
        View view3;
        super.LJJIIZ();
        C1683850toK c1683850toK = this.a.LJIL;
        if (c1683850toK != null && c1683850toK.LIZ) {
            VideoSurfaceHolder videoSurfaceHolder = this.g;
            Object parent = null;
            if (videoSurfaceHolder != null && (view3 = videoSurfaceHolder.getView()) != null) {
                parent = view3.getParent();
            }
            if ((parent instanceof View) && (view2 = (View) parent) != null) {
                view2.setTag(520093697, Boolean.FALSE);
            }
        }
        VideoSurfaceHolder videoSurfaceHolder2 = this.g;
        if (videoSurfaceHolder2 != null && (view = videoSurfaceHolder2.getView()) != null) {
            ViewExtensionsKt.LJIIIZ(view);
        }
        VideoSurfaceHolder videoSurfaceHolder3 = this.g;
        if (videoSurfaceHolder3 != null) {
            videoSurfaceHolder3.release();
        }
    }

    @Override // X.InterfaceC1684120tol
    public final void LIZLLL(Function1<? super Bitmap, Unit> fetcher) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        LJLJJI(new ALambdaS506S0200000_33(this, (DRenderAbility) fetcher, (Function1<? super Bitmap, Unit>) 67));
    }

    @Override // X.InterfaceC1684120tol
    public final void LJIIIIZZ(InterfaceC20093313cu playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        LJLJJI(new ALambdaS506S0200000_33(this, playable, 66));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DRenderAbility(DClientConfig clientConfig) {
        super(clientConfig);
        Intrinsics.checkNotNullParameter(clientConfig, "clientConfig");
        C1683850toK c1683850toK = clientConfig.LJIL;
        if (c1683850toK != null && c1683850toK.LIZ) {
            LJJJJIZL();
        } else {
            LJLJJI(new ALambdaS917S0100000_33(this, 487));
        }
    }

    @Override // X.InterfaceC1684120tol
    public final void LJJIJIIJI(InterfaceC20176913qO interfaceC20176913qO) {
        if (interfaceC20176913qO == null) {
            DPlayerLogger.LIZJ(DPlayerLogger.LIZ, "removeSurfaceLifecycleListener = null", null, null, false, 14);
        } else {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DClientConfig dClientConfig = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("listener=");
            sb.append(C878700YSj.LIZIZ(interfaceC20176913qO.getClass()));
            DPlayerLogger.LJIIIIZZ(dClientConfig, "DRenderAbility", "removeSurfaceLifecycleListener", StringBuilderCache.release(sb), null, 48);
        }
        LJLJJI(new ALambdaS506S0200000_33(this, interfaceC20176913qO, 68));
    }

    @Override // X.InterfaceC1684120tol
    public final void LLIIJI(InterfaceC20176913qO interfaceC20176913qO) {
        if (interfaceC20176913qO == null) {
            DPlayerLogger.LIZJ(DPlayerLogger.LIZ, "addSurfaceLifecycleListener = null", null, null, false, 14);
        } else {
            DPlayerLogger dPlayerLogger = DPlayerLogger.LIZ;
            DClientConfig dClientConfig = this.a;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("listener=");
            sb.append(C878700YSj.LIZIZ(interfaceC20176913qO.getClass()));
            DPlayerLogger.LJIIIIZZ(dClientConfig, "DRenderAbility", "addSurfaceLifecycleListener", StringBuilderCache.release(sb), null, 48);
        }
        LJLJJI(new ALambdaS506S0200000_33(this, interfaceC20176913qO, 65));
    }

    @Override // com.ss.android.ugc.aweme.o.oplayer.internal.DBaseViewAbility, X.AbstractC1685710trK, X.InterfaceC1685690trI
    public final void LLIIJLIL(DClientConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        super.LLIIJLIL(config);
        C1683850toK c1683850toK = this.a.LJIL;
        if (c1683850toK != null && c1683850toK.LIZ) {
            LJJJJIZL();
        } else {
            LJLJJI(new ALambdaS917S0100000_33(this, 490));
        }
    }
}
