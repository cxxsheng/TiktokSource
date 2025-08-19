package com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder;

import X.C0M17;
import X.C1748690vUu;
import X.InterfaceC2351151Gty;
import Y.ACListenerS43S0100000_6;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.IMMediaEditViewModel;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.gesture.ScaleGestureLayout;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.helper.IMEditVideoPlayHelper;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMEditVideoViewHolder;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.widget.KeepSurfaceTextureView;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class IMEditVideoViewHolder extends IMMediaEditBaseHolder implements InterfaceC2351151Gty {
    public static final /* synthetic */ int q = 0;
    public View i;
    public RemoteImageView j;
    public KeepSurfaceTextureView k;
    public DmtStatusView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10543m;
    public boolean n;
    public String o;
    public final Lazy p;

    @Override // X.InterfaceC2351151Gty
    public final void LLD(boolean z) {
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
    public final void onProgressUpdate(int i, int i2) {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onRenderStart() {
    }

    @Override // X.InterfaceC2351151Gty
    public final void onVideoSizeChanged(int i, int i2) {
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder, X.C574150MXa
    public final void j2() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.itemView, new ACListenerS43S0100000_6(this, 499));
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f10543m = true;
        u2();
    }

    @Override // X.InterfaceC2351151Gty
    public final void onPrepared() {
        DmtStatusView dmtStatusView = this.l;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            dmtStatusView = null;
        }
        dmtStatusView.reset();
    }

    public final IMEditVideoPlayHelper t2() {
        return (IMEditVideoPlayHelper) this.p.getValue();
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f10543m = false;
        MediaHelper mediaHelper = MediaHelper.INSTANCE;
        MediaModel mediaModel = this.b;
        mediaHelper.getClass();
        String strLJ = MediaHelper.LJ(mediaModel);
        if (strLJ != null) {
            t2().LIZIZ(strLJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder
    public final void q2() {
        this.f10543m = false;
        MediaHelper mediaHelper = MediaHelper.INSTANCE;
        MediaModel mediaModel = this.b;
        mediaHelper.getClass();
        String strLJ = MediaHelper.LJ(mediaModel);
        if (strLJ != null) {
            t2().LIZIZ(strLJ);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder
    public final void r2() {
        this.f10543m = true;
        MediaHelper mediaHelper = MediaHelper.INSTANCE;
        MediaModel mediaModel = this.b;
        mediaHelper.getClass();
        String strLJ = MediaHelper.LJ(mediaModel);
        if (strLJ != null) {
            t2().LIZJ(strLJ);
        }
    }

    public final void v2() {
        RemoteImageView remoteImageView = this.j;
        DmtStatusView dmtStatusView = null;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
            remoteImageView = null;
        }
        remoteImageView.setVisibility(0);
        DmtStatusView dmtStatusView2 = this.l;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        dmtStatusView.reset();
    }

    @Override // X.C574150MXa
    public final void k2() {
        Object objH2 = h2(R.id.cg);
        Intrinsics.checkNotNullExpressionValue(objH2, "findViewById(...)");
        this.i = (View) objH2;
        Object objH22 = h2(R.id.b3);
        Intrinsics.checkNotNullExpressionValue(objH22, "findViewById(...)");
        this.j = (RemoteImageView) objH22;
        Object objH23 = h2(R.id.zkf);
        Intrinsics.checkNotNullExpressionValue(objH23, "findViewById(...)");
        this.k = (KeepSurfaceTextureView) objH23;
        Object objH24 = h2(R.id._4o7_res_0x7f0ac70a);
        Intrinsics.checkNotNullExpressionValue(objH24, "findViewById(...)");
        this.l = (DmtStatusView) objH24;
        h2(R.id.iv_play);
        h2(R.id.naa);
        DmtStatusView dmtStatusView = this.l;
        KeepSurfaceTextureView keepSurfaceTextureView = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            dmtStatusView = null;
        }
        dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(this.itemView.getContext()));
        KeepSurfaceTextureView keepSurfaceTextureView2 = this.k;
        if (keepSurfaceTextureView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
        } else {
            keepSurfaceTextureView = keepSurfaceTextureView2;
        }
        keepSurfaceTextureView.setSurfaceTextureListener(new C0M17() { // from class: X.0M16
            @Override // X.C0M17, android.view.TextureView.SurfaceTextureListener
            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                this.a.v2();
                IMEditVideoViewHolder iMEditVideoViewHolder = this.a;
                iMEditVideoViewHolder.getClass();
                MediaHelper mediaHelper = MediaHelper.INSTANCE;
                MediaModel mediaModel = iMEditVideoViewHolder.b;
                mediaHelper.getClass();
                String strLJ = MediaHelper.LJ(mediaModel);
                if (strLJ != null) {
                    IMEditVideoPlayHelper iMEditVideoPlayHelperT2 = this.a.t2();
                    iMEditVideoPlayHelperT2.getClass();
                    if (Intrinsics.areEqual(iMEditVideoPlayHelperT2.LIZIZ, strLJ)) {
                        iMEditVideoPlayHelperT2.LIZIZ = null;
                        iMEditVideoPlayHelperT2.LIZ().LJJII();
                        return true;
                    }
                    return true;
                }
                return true;
            }

            @Override // android.view.TextureView.SurfaceTextureListener
            public final void onSurfaceTextureAvailable(SurfaceTexture surface, int i, int i2) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                IMEditVideoViewHolder iMEditVideoViewHolder = this.a;
                if (!iMEditVideoViewHolder.f10543m) {
                    return;
                }
                KeepSurfaceTextureView keepSurfaceTextureView3 = iMEditVideoViewHolder.k;
                if (keepSurfaceTextureView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
                    keepSurfaceTextureView3 = null;
                }
                if (keepSurfaceTextureView3.c) {
                    IMEditVideoViewHolder iMEditVideoViewHolder2 = this.a;
                    if (iMEditVideoViewHolder2.n) {
                        iMEditVideoViewHolder2.u2();
                        return;
                    }
                    return;
                }
                IMEditVideoViewHolder iMEditVideoViewHolder3 = this.a;
                String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114cb0);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                iMEditVideoViewHolder3.getClass();
                C1745020vOz.LIZJ(C1740710vI2.LIZJ(), string, 8);
                iMEditVideoViewHolder3.v2();
            }
        });
        this.e = (ScaleGestureLayout) h2(R.id.k8g);
    }

    public final void u2() {
        MediaHelper mediaHelper = MediaHelper.INSTANCE;
        MediaModel mediaModel = this.b;
        mediaHelper.getClass();
        String strLJ = MediaHelper.LJ(mediaModel);
        if (strLJ == null) {
            return;
        }
        t2().LIZ().LJJ(true);
        IMEditVideoPlayHelper iMEditVideoPlayHelperT2 = t2();
        iMEditVideoPlayHelperT2.getClass();
        iMEditVideoPlayHelperT2.LIZ().d = this;
        IMEditVideoPlayHelper iMEditVideoPlayHelperT22 = t2();
        iMEditVideoPlayHelperT22.getClass();
        if (Intrinsics.areEqual(iMEditVideoPlayHelperT22.LIZIZ, strLJ) && iMEditVideoPlayHelperT22.LIZ().LJIIIZ() && C1748690vUu.LIZ(this.o) && Intrinsics.areEqual(this.o, strLJ)) {
            t2().LIZIZ(strLJ);
            return;
        }
        this.o = strLJ;
        IMEditVideoPlayHelper iMEditVideoPlayHelperT23 = t2();
        iMEditVideoPlayHelperT23.getClass();
        if (Intrinsics.areEqual(iMEditVideoPlayHelperT23.LIZIZ, strLJ)) {
            t2().LIZJ(strLJ);
            return;
        }
        KeepSurfaceTextureView keepSurfaceTextureView = this.k;
        DmtStatusView dmtStatusView = null;
        KeepSurfaceTextureView keepSurfaceTextureView2 = null;
        if (keepSurfaceTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            keepSurfaceTextureView = null;
        }
        if (keepSurfaceTextureView.c) {
            IMEditVideoPlayHelper iMEditVideoPlayHelperT24 = t2();
            KeepSurfaceTextureView keepSurfaceTextureView3 = this.k;
            if (keepSurfaceTextureView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            } else {
                keepSurfaceTextureView2 = keepSurfaceTextureView3;
            }
            Surface surface = keepSurfaceTextureView2.getSurface();
            Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
            iMEditVideoPlayHelperT24.getClass();
            iMEditVideoPlayHelperT24.LIZ().LJJI(surface);
            t2().LIZJ(strLJ);
            return;
        }
        this.n = true;
        DmtStatusView dmtStatusView2 = this.l;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        dmtStatusView.showLoading();
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder
    public final void l2(MediaModel mediaModel) {
        if (mediaModel == null) {
            return;
        }
        super.l2(mediaModel);
        MediaHelper.LIZ(MediaHelper.INSTANCE, mediaModel, false, false, new ALambdaS486S0200000_13(this, mediaModel, 85), 4);
        v2();
        w2(getAdapterPosition(), "视频");
    }

    @Override // X.InterfaceC2351151Gty
    public final void m(boolean z) {
        DmtStatusView dmtStatusView = this.l;
        RemoteImageView remoteImageView = null;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("loadingView");
            dmtStatusView = null;
        }
        dmtStatusView.reset();
        RemoteImageView remoteImageView2 = this.j;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        } else {
            remoteImageView = remoteImageView2;
        }
        remoteImageView.setVisibility(8);
        if (z) {
            w2(getAdapterPosition(), "暂停视频");
        } else {
            w2(getAdapterPosition(), "播放视频");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMEditVideoViewHolder(View itemView, IMMediaEditViewModel viewModel) {
        super(itemView, viewModel);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(viewModel, 469));
    }

    @Override // com.ss.android.ugc.aweme.im.business.mediaselectpage.edit.viewholder.IMMediaEditBaseHolder
    public final void m2(MediaModel data, List<Object> payloads) {
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        super.m2(data, payloads);
        Iterator<T> it = payloads.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (!(next instanceof String)) {
                next = null;
            }
            if (Intrinsics.areEqual("edit", next)) {
                u2();
            }
        }
    }

    public final void w2(int i, String str) {
        KeepSurfaceTextureView keepSurfaceTextureView = this.k;
        RemoteImageView remoteImageView = null;
        if (keepSurfaceTextureView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("surfaceView");
            keepSurfaceTextureView = null;
        }
        RemoteImageView remoteImageView2 = this.j;
        if (remoteImageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ivCover");
        } else {
            remoteImageView = remoteImageView2;
        }
        keepSurfaceTextureView.setContentDescription(remoteImageView.getContext().getString(R.string.__res_0x7f11442f, str, Integer.valueOf(i + 1), Integer.valueOf(this.a.H)));
    }
}
