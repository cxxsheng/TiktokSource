package com.ss.android.ugc.aweme.ad.feed.summercharge.card.presenter;

import X.C08OV;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C21407818jR;
import Y.AObjectS170S0100000_33;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.feed.summercharge.card.AdSummerChargeCard;
import com.ss.android.ugc.aweme.feed.model.SummerChargeCardInfo;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class AdSummerChargeCardPresenter extends QPresenter {
    public C21407818jR a;
    public Fragment b;
    public AdSummerChargeCard c;
    public View d;
    public boolean i;
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 135));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 131));
    public boolean g = true;
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 132));
    public final AObjectS170S0100000_33 j = new AObjectS170S0100000_33(this, 38);

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1673740tY1 c1673740tY1LIZ;
        C1673830tYA<Boolean> c1673830tYA;
        AdALogHelper.LIZIZ("AdSummerChargeCard", "onUnBind");
        Fragment fragment = this.b;
        if (fragment != null && (c1673740tY1LIZ = C08OV.LIZ(fragment, 6)) != null && (c1673830tYA = c1673740tY1LIZ.d) != null) {
            c1673830tYA.removeObserver((Observer) this.e.getValue());
        }
        AdSummerChargeCard adSummerChargeCard = this.c;
        if (adSummerChargeCard != null) {
            adSummerChargeCard.setVisibility(8);
            adSummerChargeCard.LJIIIIZZ(true);
            adSummerChargeCard.h = null;
            adSummerChargeCard.f = null;
            adSummerChargeCard.getChargeIconQueue().clear();
            adSummerChargeCard.f8500m = false;
        }
        this.a = null;
        this.c = null;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C21407818jR c21407818jR;
        AdSummerChargeCard adSummerChargeCard;
        C1673740tY1 c1673740tY1LIZ;
        C1673830tYA<Integer> c1673830tYA;
        C1673740tY1 c1673740tY1LIZ2;
        C1673830tYA<Boolean> c1673830tYA2;
        AdALogHelper.LIZIZ("AdSummerChargeCard", "onBind");
        SummerChargeCardInfo summerChargeCardInfo = null;
        if (qModel instanceof C21407818jR) {
            c21407818jR = (C21407818jR) qModel;
        } else {
            c21407818jR = null;
        }
        this.a = c21407818jR;
        AdSummerChargeCard adSummerChargeCard2 = this.c;
        if (adSummerChargeCard2 != null) {
            adSummerChargeCard2.setVisibility(8);
        }
        C21407818jR c21407818jR2 = this.a;
        if (c21407818jR2 == null) {
            return;
        }
        this.b = c21407818jR2.b;
        this.d = c21407818jR2.e;
        View viewRootView = getQContext().getUiManager().rootView();
        if (viewRootView instanceof AdSummerChargeCard) {
            adSummerChargeCard = (AdSummerChargeCard) viewRootView;
        } else {
            adSummerChargeCard = null;
        }
        this.c = adSummerChargeCard;
        if (adSummerChargeCard != null) {
            View view = this.d;
            C21407818jR c21407818jR3 = this.a;
            if (c21407818jR3 != null) {
                summerChargeCardInfo = c21407818jR3.f;
            }
            adSummerChargeCard.g = view;
            adSummerChargeCard.f8501t = summerChargeCardInfo;
            adSummerChargeCard.setVisibility(8);
            adSummerChargeCard.LIZIZ(false);
        }
        Fragment fragment = this.b;
        if (fragment != null && (c1673740tY1LIZ2 = C08OV.LIZ(fragment, 6)) != null && (c1673830tYA2 = c1673740tY1LIZ2.d) != null) {
            c1673830tYA2.observe(fragment, (Observer) this.e.getValue(), false);
        }
        C21407818jR c21407818jR4 = this.a;
        if (c21407818jR4 != null && c21407818jR4.h && !c21407818jR4.i && (c1673740tY1LIZ = C08OV.LIZ(this.b, 6)) != null && (c1673830tYA = c1673740tY1LIZ.f3616m) != null) {
            Fragment fragment2 = this.b;
            Intrinsics.checkNotNull(fragment2, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            c1673830tYA.observe(fragment2, this.j, false);
        }
    }
}
