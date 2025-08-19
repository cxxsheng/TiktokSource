package com.bytedance.android.window.shop.holder.presenter;

import X.AbstractC611480Nrr;
import X.C596670NLq;
import X.C611380Nrh;
import X.C611440Nrn;
import X.C611450Nro;
import X.C613160NuZ;
import X.C613190Nuc;
import X.C613290Num;
import X.InterfaceC611420Nrl;
import X.InterfaceC611610Ns4;
import X.InterfaceC613340Nur;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import com.bytedance.android.ec.window.base.view.ECWindowVideoView;
import com.bytedance.android.window.shop.repository.tab.entity.ProductVideoVO;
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
public final class ECWindowPlayableProductVideoElementPresenter extends AbstractC611480Nrr {
    public static final C613290Num i = new C613290Num(1.0f, "h,1:1");
    public static final C613290Num j = new C613290Num(0.75f, "h,3:4");
    public final C611380Nrh c;
    public final C613190Nuc d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public ProductVideoVO h;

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

    public final C613160NuZ W() {
        return (C613160NuZ) this.g.getValue();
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
        C613160NuZ c613160NuZW = W();
        if (c613160NuZW.isPlaying() && (l = c613160NuZW.g) != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final C613290Num X() {
        double d;
        ProductVideoVO productVideoVO = this.h;
        if (productVideoVO != null) {
            d = productVideoVO.f;
        } else {
            d = 1.0d;
        }
        if (Math.abs(d - 1.0d) < 1.0E-6d) {
            return i;
        }
        return j;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.h = null;
        C613160NuZ c613160NuZW = W();
        c613160NuZW.getClass();
        C611440Nrn.LJII(c613160NuZW);
        W().b = null;
        this.c.a = null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Nuc] */
    public ECWindowPlayableProductVideoElementPresenter(C611380Nrh playableProxy) {
        Intrinsics.checkNotNullParameter(playableProxy, "playableProxy");
        this.c = playableProxy;
        this.d = new InterfaceC613340Nur() { // from class: X.0Nuc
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
                ProductVideoVO productVideoVO = this.LIZ.h;
                if (productVideoVO != null && (l = productVideoVO.g) != null && j2 >= l.longValue()) {
                    this.LIZ.stopPlay();
                    InterfaceC611610Ns4 interfaceC611610Ns4LJLL = this.LIZ.LJLL();
                    if (interfaceC611610Ns4LJLL != null) {
                        interfaceC611610Ns4LJLL.LIZLLL(this.LIZ.W());
                    }
                }
            }
        };
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 591));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 590));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 589));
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

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        ProductVideoVO productVideoVO;
        ECUrlModel eCUrlModel;
        ECUrlModel eCUrlModel2;
        String firstUrl;
        boolean z;
        if (qModel instanceof ProductVideoVO) {
            productVideoVO = (ProductVideoVO) qModel;
        } else {
            productVideoVO = null;
        }
        this.h = productVideoVO;
        if (productVideoVO != null && (eCUrlModel2 = productVideoVO.a) != null && (firstUrl = eCUrlModel2.getFirstUrl()) != null) {
            C613160NuZ c613160NuZW = W();
            c613160NuZW.getClass();
            c613160NuZW.f = firstUrl;
            C613160NuZ c613160NuZW2 = W();
            ProductVideoVO productVideoVO2 = this.h;
            if (productVideoVO2 != null && productVideoVO2.g != null) {
                z = false;
            } else {
                z = true;
            }
            c613160NuZW2.e = z;
            c613160NuZW2.LIZ().LJIILL(z);
        }
        ProductVideoVO productVideoVO3 = this.h;
        if (productVideoVO3 != null) {
            String firstUrl2 = productVideoVO3.b.getFirstUrl();
            if (firstUrl2 != null) {
                ((ECWindowVideoView) this.f.getValue()).setCoverUrl(firstUrl2);
            }
            View view = (View) this.e.getValue();
            ViewGroup.LayoutParams layoutParams = ((View) this.e.getValue()).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.dimensionRatio = X().LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            ECWindowVideoView eCWindowVideoView = (ECWindowVideoView) this.f.getValue();
            ProductVideoVO productVideoVO4 = this.h;
            if (productVideoVO4 != null && ((eCUrlModel = productVideoVO4.a) == null || eCUrlModel.getHeight() != 0)) {
                float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(productVideoVO4.LIZ(), 1.0f);
                if (fCoerceAtLeast > X().LIZJ) {
                    eCWindowVideoView.setScaleType(ECWindowVideoView.ScaleType.FIT_CENTER);
                }
                if (fCoerceAtLeast < X().LIZ) {
                    eCWindowVideoView.setScaleType(ECWindowVideoView.ScaleType.CENTER_CROP);
                }
            }
        }
        this.c.a = W();
        W().b = this.d;
    }
}
