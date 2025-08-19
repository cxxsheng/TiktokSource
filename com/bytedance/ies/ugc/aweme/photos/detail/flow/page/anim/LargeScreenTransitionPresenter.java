package com.bytedance.ies.ugc.aweme.photos.detail.flow.page.anim;

import X.AbstractC1071370dsS;
import X.C1071660dsv;
import X.C1077820e2r;
import X.C14HE;
import X.C841830WtW;
import X.C920003bv;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.qcomponent.lifecycle.OwnerViewModelLazy;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.page.vm.LargeScreenPageVM;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.detail.experiment.PhotoAndVideoDetailExitAnimWithMaskExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes28.dex */
public final class LargeScreenTransitionPresenter extends AbstractC1071370dsS {
    public final FragmentActivity h;
    public final int i;
    public final OwnerViewModelLazy j;
    public final OwnerViewModelLazy k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f7763m;
    public final Lazy n;
    public final Lazy o;
    public boolean p;
    public final Lazy q;

    @Override // X.AbstractC1077990e38
    public final void LJJIIZ() {
        DuxWindowAdaptManager.INSTANCE.getClass();
        DuxWindowAdaptManager.LJI(null);
    }

    public final C1071660dsv LJJJ() {
        return (C1071660dsv) this.j.getValue();
    }

    public final int LJJJI() {
        return ((Number) this.q.getValue()).intValue();
    }

    public final void LJJJIL() {
        C1071660dsv c1071660dsvLJJJ = LJJJ();
        c1071660dsvLJJJ.f = false;
        c1071660dsvLJJJ.g.LJIIIIZZ(Unit.INSTANCE);
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIJ() {
        if (LJJJI() == 2) {
            ((C841830WtW) this.n.getValue()).LJJL(LJJIJL().getAwemeId());
        }
    }

    public final void LJJJJ() {
        if (!this.f7763m) {
            return;
        }
        this.f7763m = false;
        View viewFindViewById = this.h.findViewById(R.id.jje);
        if (viewFindViewById == null) {
            return;
        }
        viewFindViewById.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060004));
    }

    @Override // X.AbstractC1077990e38
    public final void LJJIIJZLJL() {
        int screenHeight;
        int iLJJJI = LJJJI();
        View viewFindViewById = null;
        if (iLJJJI != 0) {
            if (iLJJJI == 2) {
                ImageView imageView = (ImageView) this.h.findViewById(R.id.wuk);
                Intrinsics.checkNotNull(imageView);
                ViewExtensionsKt.LJIIIIZZ(imageView);
                View viewFindViewById2 = this.h.findViewById(R.id.hkp);
                ImageView imageView2 = (ImageView) this.h.findViewById(R.id.wul);
                if (PhotoAndVideoDetailExitAnimWithMaskExp.LIZ()) {
                    viewFindViewById = this.h.findViewById(R.id.giw);
                }
                Intrinsics.checkNotNull(imageView2);
                ViewExtensionsKt.LJIIIIZZ(imageView2);
                ((C841830WtW) this.n.getValue()).LIZLLL(LJJIJL().getAwemeId(), imageView, viewFindViewById2, imageView2, viewFindViewById);
            }
        } else if (!this.p) {
            Integer numValueOf = Integer.valueOf(LJJIJL().getImageHeight());
            if (numValueOf.intValue() > 0) {
                screenHeight = numValueOf.intValue();
            } else {
                int iLJIIJJI = C14HE.LJIIJJI();
                int i = C14HE.LJIJ;
                C14HE c14he = C920003bv.LIZ;
                FragmentActivity fragmentActivity = this.h;
                c14he.getClass();
                screenHeight = ((ScreenUtils.getScreenHeight(this.h) - i) - iLJIIJJI) - C14HE.LJ(fragmentActivity);
            }
            this.l = screenHeight;
        }
        LJJJ().b.LIZLLL(getOwner(), new C1077820e2r(new ALambdaS917S0100000_33(this, 81)));
        LJJJ().c.LIZLLL(getOwner(), new C1077820e2r(new ALambdaS917S0100000_33(this, 82)));
        LJJJ().h.LIZLLL(getOwner(), new C1077820e2r(new ALambdaS917S0100000_33(this, 83)));
    }

    public final void LJJIZ(int i) {
        int i2;
        int i3 = 0;
        if (i != 1) {
            if (i != 2) {
                i3 = R.anim.slide_in_right;
                i2 = R.anim.slide_out_right;
            } else {
                i2 = 0;
            }
        } else {
            i2 = R.anim.__res_0x7f0103b7;
        }
        this.h.finish();
        this.h.overridePendingTransition(i3, i2);
    }

    public LargeScreenTransitionPresenter(FragmentActivity activity, int i) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.h = activity;
        this.i = i;
        this.j = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(C1071660dsv.class), new ALambdaS864S0100000_33(this, 90), null);
        this.k = new OwnerViewModelLazy(Reflection.getOrCreateKotlinClass(LargeScreenPageVM.class), new ALambdaS864S0100000_33(this, 89), null);
        this.n = CommonUtilsKt.LJJIIZ(AFLambdaS331S0000000_33.get$arr$(47));
        this.o = CommonUtilsKt.LJJIIZ(AFLambdaS323S0000000_25.get$arr$(123));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 91));
    }
}
