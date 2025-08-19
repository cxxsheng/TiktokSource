package com.ss.android.ugc.aweme.commercialize.feed.photo.slide.horizon.holder;

import X.C0G0D;
import X.C1657820t8L;
import X.C1659900tBh;
import X.C1662890tGW;
import X.C509060Jr3;
import X.InterfaceC1659940tBl;
import X.ViewOnLayoutChangeListenerC1664330tIq;
import Y.AObjectS170S0100000_33;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.horizon.viewmodel.HorizonItemViewModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.feed.photo.slide.horizon.holder.HorizonAdPhotosDetailVHPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.presenter.photos.InteractTagViewGroup;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonParams;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HorizonAdPhotosDetailVHPresenter extends CommonVHPresenter {
    public final C1662890tGW p;
    public final InteractTagViewGroup q;
    public final Lazy r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9190t;
    public final AObjectS170S0100000_33 u;
    public final ViewOnLayoutChangeListenerC1664330tIq v;

    public final boolean LJIIJ() {
        return Intrinsics.areEqual(this.k.getEventType(), "other_homepage_more");
    }

    public final C1659900tBh LJIIIZ() {
        CommonHorizonParams commonHorizonParams = this.k;
        String str = C1659900tBh.LIZJ;
        String str2 = C1659900tBh.LIZJ;
        InterfaceC1659940tBl interfaceC1659940tBlLIZ = commonHorizonParams.LIZ(str2);
        if ((interfaceC1659940tBlLIZ instanceof C1659900tBh) && interfaceC1659940tBlLIZ != null) {
            InterfaceC1659940tBl interfaceC1659940tBlLIZ2 = this.k.LIZ(str2);
            if (!(interfaceC1659940tBlLIZ2 instanceof C1659900tBh)) {
                return null;
            }
            return (C1659900tBh) interfaceC1659940tBlLIZ2;
        }
        C1659900tBh c1659900tBh = new C1659900tBh();
        this.k.LJ(str2, c1659900tBh);
        return c1659900tBh;
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderUnSelected() {
        this.s = false;
        this.q.LIZIZ();
        if (Intrinsics.areEqual(this.k.getEventType(), "other_homepage_more") && this.k.LIZIZ().LJIILL == this.h) {
            this.q.setUseShowAnimation(true);
        }
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter, com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1663700tHp
    public final void LIZLLL(boolean z) {
        C1657820t8L<Boolean> c1657820t8L;
        super.LIZLLL(z);
        HorizonItemViewModel horizonItemViewModel = LJI().h;
        if (horizonItemViewModel != null && (c1657820t8L = horizonItemViewModel.e) != null) {
            c1657820t8L.LJFF(this.u);
        }
        InteractTagViewGroup interactTagViewGroup = this.q;
        if (interactTagViewGroup != null) {
            interactTagViewGroup.removeOnLayoutChangeListener(this.v);
        }
    }

    @Override // com.bytedance.android.horizon.holder.HorizonVHPresenter, X.InterfaceC1660690tCy
    public final void onViewHolderSelected(int i) {
        this.s = true;
        if (LJI().Zk1()) {
            this.q.LIZ();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0tIq] */
    public HorizonAdPhotosDetailVHPresenter(C1662890tGW vhContext) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
        this.p = vhContext;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.lq4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.q = (InteractTagViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 196));
        this.f9190t = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 195));
        this.u = new AObjectS170S0100000_33(this, 116);
        this.v = new View.OnLayoutChangeListener() { // from class: X.0tIq
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                C1659900tBh c1659900tBhLJIIIZ;
                Pair<String, Integer> pair;
                String aid;
                if ((i6 != i2 || i8 != i4 || i7 != i3 || i5 != i) && (c1659900tBhLJIIIZ = this.a.LJIIIZ()) != null && (pair = c1659900tBhLJIIIZ.LIZ) != null) {
                    HorizonAdPhotosDetailVHPresenter horizonAdPhotosDetailVHPresenter = this.a;
                    horizonAdPhotosDetailVHPresenter.getClass();
                    String first = pair.getFirst();
                    Aweme aweme = horizonAdPhotosDetailVHPresenter.k.getAweme();
                    if (aweme != null) {
                        aid = aweme.getAid();
                    } else {
                        aid = null;
                    }
                    if (TextUtils.equals(first, aid)) {
                        horizonAdPhotosDetailVHPresenter.q.requestLayout();
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        HorizonItemViewModel horizonItemViewModel;
        C1657820t8L<Boolean> c1657820t8L;
        Intrinsics.checkNotNullParameter(struct, "struct");
        Aweme aweme = this.k.getAweme();
        if (aweme != null && !C0G0D.LIZLLL(Boolean.valueOf(aweme.isAd()))) {
            return;
        }
        this.q.setOnTagViewShowSuccessCallback(new HorizonAdPhotosDetailVHPresenter$onBind$1(this));
        Fragment fragment = this.k.getFragment();
        if (fragment != null && (horizonItemViewModel = LJI().h) != null && (c1657820t8L = horizonItemViewModel.e) != null) {
            c1657820t8L.LIZJ(fragment, this.u);
        }
        this.q.addOnLayoutChangeListener(this.v);
        this.q.setAdjustAdTagViewToVisualizeDelegate(new HorizonAdPhotosDetailVHPresenter$onBind$3(this));
        if (LJIIJ() && this.k.LIZIZ().LJIILL == i) {
            this.q.setUseShowAnimation(false);
        }
        this.o.h.LIZJ(this.d, new C509060Jr3(new ALambdaS917S0100000_33(this, 192)));
    }
}
