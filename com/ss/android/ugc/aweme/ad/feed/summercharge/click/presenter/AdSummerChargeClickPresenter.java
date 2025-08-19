package com.ss.android.ugc.aweme.ad.feed.summercharge.click.presenter;

import X.C08OV;
import X.C1013950cNq;
import X.C1673740tY1;
import X.C1673830tYA;
import X.C1893720zGp;
import X.C21406318jC;
import X.C21407918jS;
import X.C21408218jV;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.views.BDLongClickContainerRelativeView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;

/* loaded from: classes40.dex */
public final class AdSummerChargeClickPresenter extends QPresenter {
    public C21407918jS a;
    public Fragment b;
    public BDLongClickContainerRelativeView c;
    public C1893720zGp d;
    public C1013950cNq e;
    public C21406318jC f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(157));
    public final int h = ScreenUtils.getScreenWidth(AppContextManager.INSTANCE.getApplicationContext());
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 139));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 138));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 143));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 140));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8502m = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 142));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 136));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 141));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 137));

    public final int T() {
        return ((Number) this.j.getValue()).intValue();
    }

    public final C21408218jV U() {
        return (C21408218jV) this.g.getValue();
    }

    public final int V() {
        return ((Number) this.i.getValue()).intValue();
    }

    public final void W() {
        C21408218jV c21408218jVU = U();
        c21408218jVU.LIZ(false);
        C1013950cNq c1013950cNq = c21408218jVU.LJFF;
        if (c1013950cNq != null) {
            c1013950cNq.LIZ();
        }
        C1893720zGp c1893720zGp = c21408218jVU.LJ;
        if (c1893720zGp != null) {
            c1893720zGp.LJIIL();
        }
        U().LIZ(false);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        C1673740tY1 c1673740tY1LIZ;
        C1673830tYA<Boolean> c1673830tYA;
        AdALogHelper.LIZIZ("AdSummerChargeClick", "onUnBind");
        Fragment fragment = this.b;
        if (fragment != null && (c1673740tY1LIZ = C08OV.LIZ(fragment, 6)) != null && (c1673830tYA = c1673740tY1LIZ.d) != null) {
            c1673830tYA.removeObserver((Observer) this.k.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onBind(QModel qModel) {
        C21407918jS c21407918jS;
        C1673740tY1 c1673740tY1LIZ;
        C1673830tYA<Boolean> c1673830tYA;
        AdALogHelper.LIZIZ("AdSummerChargeClick", "onBind");
        BDLongClickContainerRelativeView bDLongClickContainerRelativeView = null;
        if (qModel instanceof C21407918jS) {
            c21407918jS = (C21407918jS) qModel;
        } else {
            c21407918jS = null;
        }
        this.a = c21407918jS;
        if (c21407918jS == null) {
            return;
        }
        this.b = c21407918jS.b;
        View viewRootView = getQContext().getUiManager().rootView();
        if (viewRootView instanceof BDLongClickContainerRelativeView) {
            bDLongClickContainerRelativeView = (BDLongClickContainerRelativeView) viewRootView;
        }
        this.c = bDLongClickContainerRelativeView;
        Fragment fragment = this.b;
        if (fragment != null && (c1673740tY1LIZ = C08OV.LIZ(fragment, 6)) != null && (c1673830tYA = c1673740tY1LIZ.d) != null) {
            c1673830tYA.observe(fragment, (Observer) this.k.getValue(), false);
        }
    }
}
