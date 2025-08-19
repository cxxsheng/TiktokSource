package com.bytedance.android.window.shop.holder.presenter;

import X.C596670NLq;
import X.C611380Nrh;
import X.C611440Nrn;
import X.C611450Nro;
import X.C613160NuZ;
import X.C613200Nud;
import X.C613260Nuj;
import X.C613270Nuk;
import X.InterfaceC611420Nrl;
import X.InterfaceC611610Ns4;
import X.InterfaceC613340Nur;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.window.base.utils.playable.WindowPlayAbleType;
import com.bytedance.android.ec.window.base.view.ECWindowVideoView;
import com.bytedance.android.window.shop.holder.presenter.ECWindowHangingVideoElementPresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.Arrays;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes7.dex */
public final class ECWindowHangingVideoElementPresenter extends ECWindowHolderBasePresenter implements InterfaceC611420Nrl {
    public static final C613270Nuk k = new C613270Nuk(1.0f, "h,1:1");
    public static final C613270Nuk l = new C613270Nuk(0.75f, "h,3:4");
    public final C611380Nrh c;
    public final C613270Nuk d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final C613260Nuj i;
    public C613200Nud j;

    @Override // X.InterfaceC611420Nrl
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

    @Override // X.InterfaceC611420Nrl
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

    @Override // X.InterfaceC611420Nrl
    public final void stopPlay() {
        this.c.stopPlay();
    }

    @Override // X.InterfaceC611420Nrl
    public final WindowPlayAbleType LJLJJLL() {
        this.c.getClass();
        return WindowPlayAbleType.OTHER;
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIFFI() {
        C611380Nrh c611380Nrh = this.c;
        c611380Nrh.getClass();
        C611440Nrn.LIZ(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIIJIL() {
        C611380Nrh c611380Nrh = this.c;
        c611380Nrh.getClass();
        C611440Nrn.LIZLLL(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJIJIL() {
        C611380Nrh c611380Nrh = this.c;
        c611380Nrh.getClass();
        C611440Nrn.LIZIZ(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final void LJJLIIIJ() {
        C611380Nrh c611380Nrh = this.c;
        c611380Nrh.getClass();
        C611440Nrn.LIZJ(c611380Nrh);
    }

    public final C613160NuZ W() {
        return (C613160NuZ) this.h.getValue();
    }

    @Override // X.InterfaceC611420Nrl
    public final void pausePlay() {
        C611380Nrh c611380Nrh = this.c;
        c611380Nrh.getClass();
        C611440Nrn.LJ(c611380Nrh);
    }

    @Override // X.InterfaceC611420Nrl
    public final boolean resumePlay() {
        C611380Nrh c611380Nrh = this.c;
        c611380Nrh.getClass();
        return C611440Nrn.LJFF(c611380Nrh);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.j = null;
        C613160NuZ c613160NuZW = W();
        c613160NuZW.getClass();
        C611440Nrn.LJII(c613160NuZW);
        W().b = null;
        this.c.a = null;
    }

    public final void X() {
        long jCoerceIn;
        TextView textView = (TextView) this.e.getValue();
        C613200Nud c613200Nud = this.j;
        if (c613200Nud != null) {
            jCoerceIn = RangesKt___RangesKt.coerceIn(c613200Nud.c, 0L, 3599000L);
        } else {
            jCoerceIn = 0;
        }
        textView.setText(V(jCoerceIn));
    }

    public static String V(long j) {
        long jCoerceIn = RangesKt___RangesKt.coerceIn(j, 0L, 3599000L) / 1000;
        long j2 = 60;
        String str = String.format("%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(jCoerceIn / j2), Long.valueOf(jCoerceIn % j2)}, 2));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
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
        if (!C596670NLq.LIZIZ((View) this.g.getValue(), visibleArea, f)) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return CollectionsKt__CollectionsJVMKt.listOf(W());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C613200Nud c613200Nud;
        ECUrlModel eCUrlModel;
        ECUrlModel eCUrlModel2;
        String firstUrl;
        if (qModel instanceof C613200Nud) {
            c613200Nud = (C613200Nud) qModel;
        } else {
            c613200Nud = null;
        }
        this.j = c613200Nud;
        W().b = this.i;
        if (c613200Nud != null && (eCUrlModel2 = c613200Nud.a) != null && (firstUrl = eCUrlModel2.getFirstUrl()) != null) {
            C613160NuZ c613160NuZW = W();
            c613160NuZW.getClass();
            c613160NuZW.f = firstUrl;
        }
        C613200Nud c613200Nud2 = this.j;
        if (c613200Nud2 != null) {
            String firstUrl2 = c613200Nud2.b.getFirstUrl();
            if (firstUrl2 != null) {
                ((ECWindowVideoView) this.g.getValue()).setCoverUrl(firstUrl2);
            }
            View view = (View) this.f.getValue();
            ViewGroup.LayoutParams layoutParams = ((View) this.f.getValue()).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.LayoutParams layoutParams2 = (ConstraintLayout.LayoutParams) layoutParams;
            layoutParams2.dimensionRatio = this.d.LIZIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
            ECWindowVideoView eCWindowVideoView = (ECWindowVideoView) this.g.getValue();
            C613200Nud c613200Nud3 = this.j;
            if (c613200Nud3 != null && ((eCUrlModel = c613200Nud3.a) == null || eCUrlModel.getHeight() != 0)) {
                float fCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(c613200Nud3.LIZ(), 1.0f);
                if (fCoerceAtLeast > this.d.LIZJ) {
                    eCWindowVideoView.setScaleType(ECWindowVideoView.ScaleType.FIT_CENTER);
                }
                if (fCoerceAtLeast < this.d.LIZ) {
                    eCWindowVideoView.setScaleType(ECWindowVideoView.ScaleType.CENTER_CROP);
                }
            }
        }
        X();
        this.c.a = W();
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0Nuj] */
    public ECWindowHangingVideoElementPresenter(C611380Nrh playableProxy, boolean z) {
        C613270Nuk c613270Nuk;
        Intrinsics.checkNotNullParameter(playableProxy, "playableProxy");
        this.c = playableProxy;
        if (z) {
            c613270Nuk = k;
        } else {
            c613270Nuk = l;
        }
        this.d = c613270Nuk;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 578));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 580));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 579));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 577));
        this.i = new InterfaceC613340Nur() { // from class: X.0Nuj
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
            public final void LIZ(long j, long j2) {
                TextView textView = (TextView) this.LIZ.e.getValue();
                this.LIZ.getClass();
                textView.setText(ECWindowHangingVideoElementPresenter.V(j2 - j));
            }
        };
    }
}
