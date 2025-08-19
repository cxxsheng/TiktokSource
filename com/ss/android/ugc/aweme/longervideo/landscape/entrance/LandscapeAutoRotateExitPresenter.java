package com.ss.android.ugc.aweme.longervideo.landscape.entrance;

import X.C09AD;
import X.C2385309Ge;
import X.InterfaceC2385909Gk;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.longervideo.landscape.home.activity.LandscapeFeedActivity;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeAutoRotateExitPresenter extends LandscapeActivityBasePresenter {
    public final C2385309Ge g = new InterfaceC2385909Gk() { // from class: X.09Ge
        @Override // X.InterfaceC2385909Gk
        public final AbstractC2385609Gh LJIIIIZZ() {
            return null;
        }

        @Override // X.InterfaceC2385909Gk
        public final void LJIIIZ() {
        }

        @Override // X.InterfaceC2385909Gk
        public final String LJI() {
            return this.LIZ.V().g1;
        }

        @Override // X.InterfaceC2385909Gk
        public final Aweme LJII() {
            LandscapeFeedItem landscapeFeedItem = this.LIZ.V().A;
            if (landscapeFeedItem != null) {
                return landscapeFeedItem.getAweme();
            }
            return null;
        }

        @Override // X.InterfaceC2385909Gk
        public final AbstractC2385609Gh LJIIJ() {
            Configuration configuration;
            Integer numValueOf;
            Aweme aweme = null;
            if (!this.LIZ.b0()) {
                LandscapeFeedItem landscapeFeedItem = this.LIZ.V().A;
                if (landscapeFeedItem != null) {
                    aweme = landscapeFeedItem.getAweme();
                }
                return new C2385509Gg(aweme, this.LIZ.V().g1, "pop_up");
            }
            Context context = this.LIZ.getQContext().context();
            int i = C2297808sf.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            Resources resources = context.getResources();
            if (resources != null && (configuration = resources.getConfiguration()) != null && (numValueOf = Integer.valueOf(configuration.orientation)) != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 7 || numValueOf.intValue() == 9)) {
                LandscapeFeedItem landscapeFeedItem2 = this.LIZ.V().A;
                if (landscapeFeedItem2 != null) {
                    aweme = landscapeFeedItem2.getAweme();
                }
                return new C2385509Gg(aweme, this.LIZ.V().g1, "pop_up");
            }
            if (this.LIZ.V().OK()) {
                LandscapeFeedItem landscapeFeedItem3 = this.LIZ.V().A;
                if (landscapeFeedItem3 != null) {
                    aweme = landscapeFeedItem3.getAweme();
                }
                return new C2385509Gg(aweme, this.LIZ.V().g1, "pop_up");
            }
            LandscapeActivityVM landscapeActivityVMV = this.LIZ.V();
            landscapeActivityVMV.getClass();
            landscapeActivityVMV.H1 = "rotate";
            ((LandscapeFeedActivity) this.LIZ.getQContext().activity()).finish();
            LandscapeFeedItem landscapeFeedItem4 = this.LIZ.V().A;
            if (landscapeFeedItem4 != null) {
                aweme = landscapeFeedItem4.getAweme();
            }
            return new C2385409Gf(aweme, this.LIZ.V().g1);
        }
    };

    public final boolean b0() {
        Boolean value = U().i.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) && !V().Bl1() && !Intrinsics.areEqual(U().B.getValue(), bool) && !Intrinsics.areEqual(V().C.getValue(), bool)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
    public final void Z() {
        U().i.observe(getQContext().lifecycleOwner(), new C09AD(new ALambdaS888S0100000_4(this, 323)), true);
        U().B.observe(getQContext().lifecycleOwner(), new C09AD(new ALambdaS888S0100000_4(this, 324)));
        V().V0.observe(getQContext().lifecycleOwner(), new C09AD(new ALambdaS888S0100000_4(this, 325)), true);
        V().C.observe(getQContext().lifecycleOwner(), new C09AD(new ALambdaS888S0100000_4(this, 326)));
        U().q.observe(getQContext().lifecycleOwner(), new C09AD(AFLambdaS356S0000000_4.get$arr$(404)));
        LongerVideoProxyService.landscapeService().LJFF().LJIILL(true);
    }
}
