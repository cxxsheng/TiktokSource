package com.bytedance.android.window.shop.holder.presenter;

import X.AbstractC611480Nrr;
import X.C596670NLq;
import X.C611380Nrh;
import X.C611440Nrn;
import X.C611450Nro;
import X.C613180Nub;
import X.C613250Nui;
import X.C613280Nul;
import X.InterfaceC611420Nrl;
import X.InterfaceC611610Ns4;
import X.InterfaceC613340Nur;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.imagex.ImageHelper;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import com.bytedance.android.shopping.api.video.ECVideoModel;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.api.video.IECVideoView;
import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.android.window.shop.repository.tab.entity.ProductVideoVO;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.view.DraweeView;
import com.facebook.drawee.view.GenericDraweeView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class ECWindowPlayableProductOptVideoElementPresenter extends AbstractC611480Nrr {
    public static final C613280Nul j = new C613280Nul(1.0f, "h,1:1");
    public static final C613280Nul k = new C613280Nul(0.75f, "h,3:4");
    public final C611380Nrh c;
    public final C613180Nub d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public ProductVideoVO i;

    @Override // X.AbstractC611480Nrr, X.InterfaceC611420Nrl
    public final void LIZLLL() {
        this.c.LIZLLL();
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJ() {
        this.c.LJJIJ();
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJJLL() {
        this.c.LJJJLL();
    }

    @Override // X.AbstractC611480Nrr, X.InterfaceC611420Nrl
    public final Rect LJJLIIIIJ() {
        this.c.getClass();
        return null;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJILLIZJL() {
        this.c.LJJLIIIJILLIZJL();
    }

    @Override // X.InterfaceC611420Nrl
    public final InterfaceC611610Ns4 LJLL() {
        return this.c.LJLL();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean LLF() {
        return this.c.LLF();
    }

    @Override // X.InterfaceC611420Nrl
    public final void g0(C611450Nro c611450Nro) {
        this.c.g0(c611450Nro);
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean isPlaying() {
        return this.c.isPlaying();
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean s() {
        return this.c.s();
    }

    @Override // X.AbstractC611480Nrr, X.InterfaceC611420Nrl
    public final void stopPlay() {
        this.c.stopPlay();
    }

    @Override // X.AbstractC611480Nrr, X.InterfaceC611420Nrl
    public final WindowPlayAbleType LJLJJLL() {
        this.c.getClass();
        return WindowPlayAbleType.OTHER;
    }

    @Override // X.AbstractC611480Nrr, X.InterfaceC611420Nrl
    public final void LJJIFFI() {
        C611380Nrh c611380Nrh = this.c;
        c611380Nrh.getClass();
        C611440Nrn.LIZ(c611380Nrh);
    }

    @Override // X.AbstractC611480Nrr, X.InterfaceC611420Nrl
    public final void LJJIJIIJIL() {
        C611380Nrh c611380Nrh = this.c;
        c611380Nrh.getClass();
        C611440Nrn.LIZLLL(c611380Nrh);
    }

    @Override // X.AbstractC611480Nrr, X.InterfaceC611420Nrl
    public final void LJJIJIL() {
        C611380Nrh c611380Nrh = this.c;
        c611380Nrh.getClass();
        C611440Nrn.LIZIZ(c611380Nrh);
    }

    @Override // X.AbstractC611480Nrr, X.InterfaceC611420Nrl
    public final void LJJLIIIJ() {
        C611380Nrh c611380Nrh = this.c;
        c611380Nrh.getClass();
        C611440Nrn.LIZJ(c611380Nrh);
    }

    public final C613250Nui W() {
        return (C613250Nui) this.h.getValue();
    }

    @Override // X.AbstractC611480Nrr, X.InterfaceC611420Nrl
    public final void pausePlay() {
        C611380Nrh c611380Nrh = this.c;
        c611380Nrh.getClass();
        C611440Nrn.LJ(c611380Nrh);
    }

    @Override // X.AbstractC611480Nrr, X.InterfaceC611420Nrl
    public final boolean resumePlay() {
        C611380Nrh c611380Nrh = this.c;
        c611380Nrh.getClass();
        return C611440Nrn.LJFF(c611380Nrh);
    }

    @Override // X.AbstractC611480Nrr
    public final long V() {
        Long l;
        C613250Nui c613250NuiW = W();
        if (c613250NuiW.isPlaying() && (l = c613250NuiW.g) != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final C613280Nul X() {
        double d;
        ProductVideoVO productVideoVO = this.i;
        if (productVideoVO != null) {
            d = productVideoVO.f;
        } else {
            d = 1.0d;
        }
        if (Math.abs(d - 1.0d) < 1.0E-6d) {
            return j;
        }
        return k;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.i = null;
        C613250Nui c613250NuiW = W();
        c613250NuiW.getClass();
        C611440Nrn.LJII(c613250NuiW);
        W().b = null;
        this.c.a = null;
    }

    @Override // X.InterfaceC611420Nrl
    public final List<InterfaceC611420Nrl> LJJJJIZL(Rect visibleArea) {
        float f;
        Intrinsics.checkNotNullParameter(visibleArea, "visibleArea");
        if (isPlaying()) {
            f = 0.5f;
        } else {
            f = 1.0f;
        }
        if (!C596670NLq.LIZIZ((View) this.f.getValue(), visibleArea, f)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsJVMKt.listOf(W());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Nub] */
    public ECWindowPlayableProductOptVideoElementPresenter(C611380Nrh playableProxy) {
        Intrinsics.checkNotNullParameter(playableProxy, "playableProxy");
        this.c = playableProxy;
        this.d = new InterfaceC613340Nur() { // from class: X.0Nub
            @Override // X.InterfaceC613340Nur
            public final void onPlayCompleted() {
            }

            @Override // X.InterfaceC613340Nur
            public final void onStartPlay() {
            }

            @Override // X.InterfaceC613340Nur
            public final void onStopPlay() {
            }

            @Override // X.InterfaceC613340Nur
            public final void LIZ(long j2, long j3) {
                Long l;
                ProductVideoVO productVideoVO = this.LIZ.i;
                if (productVideoVO != null && (l = productVideoVO.g) != null && j2 >= l.longValue()) {
                    this.LIZ.stopPlay();
                    InterfaceC611610Ns4 interfaceC611610Ns4LJLL = this.LIZ.LJLL();
                    if (interfaceC611610Ns4LJLL != null) {
                        interfaceC611610Ns4LJLL.LIZLLL(this.LIZ.W());
                    }
                }
            }
        };
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 588));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 587));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 586));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 585));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ProductVideoVO productVideoVO;
        ECUrlModel eCUrlModel;
        ECVideoModel eCVideoModel;
        boolean z;
        if (qModel instanceof ProductVideoVO) {
            productVideoVO = (ProductVideoVO) qModel;
        } else {
            productVideoVO = null;
        }
        this.i = productVideoVO;
        if (productVideoVO != null && (eCVideoModel = (ECVideoModel) productVideoVO.h.getValue()) != null) {
            C613250Nui c613250NuiW = W();
            c613250NuiW.getClass();
            c613250NuiW.f = eCVideoModel;
            eCVideoModel.getDuration();
            C613250Nui c613250NuiW2 = W();
            ProductVideoVO productVideoVO2 = this.i;
            if (productVideoVO2 != null && productVideoVO2.g != null) {
                z = false;
            } else {
                z = true;
            }
            c613250NuiW2.d = z;
            c613250NuiW2.c.loop(z);
        }
        ProductVideoVO productVideoVO3 = this.i;
        if (productVideoVO3 != null) {
            String firstUrl = productVideoVO3.b.getFirstUrl();
            if (firstUrl != null) {
                ImageHelper.LJ((GenericDraweeView) this.g.getValue(), firstUrl, T().bl1(), null, null, 120);
            }
            View view = (View) this.e.getValue();
            ViewGroup.LayoutParams layoutParams = ((View) this.e.getValue()).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.dimensionRatio = X().LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            ECVideoPlayerView eCVideoPlayerView = (ECVideoPlayerView) this.f.getValue();
            ProductVideoVO productVideoVO4 = this.i;
            if (productVideoVO4 != null && ((eCUrlModel = productVideoVO4.a) == null || eCUrlModel.getHeight() != 0)) {
                float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(productVideoVO4.LIZ(), 1.0f);
                if (fCoerceAtLeast > X().LIZJ) {
                    ((GenericDraweeHierarchy) ((DraweeView) this.g.getValue()).getHierarchy()).setActualImageScaleType(ScalingUtils.ScaleType.FIT_CENTER);
                    IECVideoView.DefaultImpls.setScaleType$default(eCVideoPlayerView, ScaleType.FIT_CENTER, null, 2, null);
                }
                if (fCoerceAtLeast < X().LIZ) {
                    ((GenericDraweeHierarchy) ((DraweeView) this.g.getValue()).getHierarchy()).setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                    IECVideoView.DefaultImpls.setScaleType$default(eCVideoPlayerView, ScaleType.CENTER_CROP, null, 2, null);
                }
            }
        }
        this.c.a = W();
        W().b = this.d;
    }
}
