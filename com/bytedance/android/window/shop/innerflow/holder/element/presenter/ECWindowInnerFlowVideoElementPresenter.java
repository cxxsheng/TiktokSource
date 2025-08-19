package com.bytedance.android.window.shop.innerflow.holder.element.presenter;

import X.AbstractC609060Nnx;
import X.C611380Nrh;
import X.C612990NuI;
import X.C613050NuO;
import X.C613160NuZ;
import X.C613210Nue;
import X.C613230Nug;
import Y.AObjectS152S0100000_14;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.android.window.shop.innerflow.widget.ControllerState;
import com.bytedance.android.window.shop.innerflow.widget.ECControllerViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECWindowInnerFlowVideoElementPresenter extends AbstractC609060Nnx<C612990NuI> {
    public static final C613230Nug n = new C613230Nug();
    public static final Map<ControllerState, Integer> o;
    public static final Map<ControllerState, Integer> p;
    public final C611380Nrh c;
    public final C611380Nrh d;
    public C612990NuI e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public final Lazy k;
    public final AObjectS152S0100000_14 l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS152S0100000_14 f7348m;

    public final ECControllerViewGroup V() {
        return (ECControllerViewGroup) this.i.getValue();
    }

    public final C613160NuZ W() {
        return (C613160NuZ) this.k.getValue();
    }

    @Override // X.AbstractC609060Nnx
    public final void U() {
        this.e = null;
        C613160NuZ c613160NuZW = W();
        c613160NuZW.getClass();
        c613160NuZW.LJJLIIIJILLIZJL();
        c613160NuZW.LJJIJIIJIL();
        ((QLiveData) this.g.getValue()).removeObserver(this.f7348m);
        ((QLiveData) this.h.getValue()).removeObserver(this.l);
    }

    static {
        ControllerState controllerState = ControllerState.ENABLED;
        ControllerState controllerState2 = ControllerState.DISABLED;
        o = MapsKt__MapsKt.mapOf(TuplesKt.to(controllerState, Integer.valueOf(R.drawable.__res_0x7f081a9c)), TuplesKt.to(controllerState2, Integer.valueOf(R.drawable.__res_0x7f081a9b)));
        p = MapsKt__MapsKt.mapOf(TuplesKt.to(controllerState, Integer.valueOf(R.drawable.__res_0x7f081a8b)), TuplesKt.to(controllerState2, Integer.valueOf(R.drawable.__res_0x7f081a8a)));
    }

    public final void X(ControllerState controllerState) {
        C611380Nrh c611380Nrh;
        if (controllerState == ControllerState.DISABLED) {
            C611380Nrh c611380Nrh2 = this.d;
            if (c611380Nrh2 != null) {
                c611380Nrh2.stopPlay();
                return;
            }
            return;
        }
        if (!W().isPlaying() || (c611380Nrh = this.d) == null) {
            return;
        }
        c611380Nrh.LIZLLL();
    }

    public final void Y(ControllerState controllerState) {
        int i = C613210Nue.LIZ[controllerState.ordinal()];
        if (i != 1) {
            if (i == 2) {
                ECVideoPlayer eCVideoPlayerLIZIZ = W().LIZIZ();
                if (eCVideoPlayerLIZIZ != null) {
                    eCVideoPlayerLIZIZ.LJIILLIIL(true);
                    return;
                }
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        ECVideoPlayer eCVideoPlayerLIZIZ2 = W().LIZIZ();
        if (eCVideoPlayerLIZIZ2 == null) {
            return;
        }
        eCVideoPlayerLIZIZ2.LJIILLIIL(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0173  */
    @Override // X.AbstractC609060Nnx
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T(X.C612990NuI r11) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.innerflow.holder.element.presenter.ECWindowInnerFlowVideoElementPresenter.T(java.lang.Object):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECWindowInnerFlowVideoElementPresenter(C611380Nrh videoPlayerProxy, C611380Nrh c611380Nrh) {
        super(C613050NuO.LIZ);
        Intrinsics.checkNotNullParameter(videoPlayerProxy, "videoPlayerProxy");
        this.c = videoPlayerProxy;
        this.d = c611380Nrh;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 789));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 790));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 783));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 784));
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 788));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 787));
        this.l = new AObjectS152S0100000_14(this, 346);
        this.f7348m = new AObjectS152S0100000_14(this, 347);
    }
}
